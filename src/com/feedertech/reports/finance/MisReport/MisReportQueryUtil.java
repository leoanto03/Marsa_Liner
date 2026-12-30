package com.feedertech.reports.finance.MisReport;

/**
 * Central SQL query repository for MIS Report.
 * All SQL is defined here; DAO implementation references only these constants.
 */
public final class MisReportQueryUtil {

    private MisReportQueryUtil() {}

    /* ------------------------------------------------------------------ */
    /*  Company master                                                      */
    /* ------------------------------------------------------------------ */
    public static final String COMPANY_LIST =
        "SELECT company_code, company_name " +
        "FROM   company_master " +
        "ORDER  BY company_name";

	public static String GET_COMPANY_LIST = "  select CU.COMPANY_CODE as id,CM.company_name as text,IS_PRIMARY as baseCompany "
			+ " from COMPANY_USER CU inner join COMPANY_MASTER CM on CM.COMPANY_CODE = CU.COMPANY_CODE " + " WHERE USER_ID=? ";

    /* ------------------------------------------------------------------ */
    /*  Sheet 1 & Sheet 6 — fn_mis_pl_single                               */
    /* ------------------------------------------------------------------ */
    /**
     * Params: companyCode, fromDate (DD/MM/YYYY), toDate (DD/MM/YYYY)
     */
    public static final String PL_SINGLE =
        "SELECT main_order, sub_order, particulars, notes, aed, usd " +
        "FROM   fn_mis_pl_single(?, ?, ?)";

    /* ------------------------------------------------------------------ */
    /*  Vessel/Voyage list — fn_mis_voyage_bl_status                       */
    /* ------------------------------------------------------------------ */
    /**
     * The bills of lading behind the Invoice Status count on a row, one each,
     * with the invoice number when there is one. Expanded over the whole IMR
     * cycle by the function, so it reconciles with the count it explains.
     *
     * Param: voyageCode
     */
    public static final String VOYAGE_BL_STATUS =
        "SELECT voyage_id, bl_no, bl_date, pol, pod, invoice_no, status, is_pending " +
        "FROM   fn_mis_voyage_bl_status(?)";

    /* ------------------------------------------------------------------ */
    /*  Tab 7 — fn_mis_cycle_voyages                                       */
    /* ------------------------------------------------------------------ */
    /**
     * Every voyage reported under the same Vessel/Voyage row as the given one:
     * the main (own/GFS) voyage of its IMR cycle plus the third-party voyages
     * combined into it, or just the voyage itself when it is not on a cycle.
     *
     * Param: voyageCode
     */
    public static final String CYCLE_VOYAGES =
        "SELECT voyage_id, vessel_id, is_main, cycle " +
        "FROM   fn_mis_cycle_voyages(?)";

    /* ------------------------------------------------------------------ */
    /*  Sheet 1 — fn_mis_pl_single_voyage                                  */
    /* ------------------------------------------------------------------ */
    /**
     * The voyages behind each vessel line of sheet 1, under Revenue - Voyage
     * (main_order 1) and Less :Cost of Revenue (main_order 2). Additive: it
     * does not replace PL_SINGLE, whose vessel and total lines still drive the
     * sheet. The function copies fn_mis_pl_single's own filters and signing, so
     * these lines re-sum to its vessel lines exactly.
     *
     * Params: companyCode, fromDate (DD/MM/YYYY), toDate (DD/MM/YYYY)
     */
    public static final String PL_SINGLE_VOYAGE =
        "SELECT main_order, vessel, vessel_order, voyage_code, particulars, aed, usd " +
        "FROM   fn_mis_pl_single_voyage(?, ?, ?)";

    /* ------------------------------------------------------------------ */
    /*  Sheet 2 & Sheet 3 — fn_mis_pl_monthly  (PostgreSQL refcursor)      */
    /* ------------------------------------------------------------------ */
    /**
     * Step 1: call the function inside a transaction to open the cursor.
     * Params: companyCode, fromDate, toDate
     */
    public static final String PL_MONTHLY_CALL =
        "SELECT fn_mis_pl_monthly(?, ?, ?)";

    /** Step 2: fetch all rows from the named cursor. */
    public static final String PL_MONTHLY_FETCH =
        "FETCH ALL FROM pl_monthly";

    /* ------------------------------------------------------------------ */
    /*  Sheet 3 — Vessel monthly voyage information                         */
    /* ------------------------------------------------------------------ */
    /**
     * Params: fromDate, toDate
     */
    public static final String VESSEL_MONTHLY =
        "SELECT * FROM get_mis_vessel_monthly_report(?, ?)";

    /* ------------------------------------------------------------------ */
    /*  Sheet 4 — fn_mis_vessel_voyage_report_4th_sheet_new                */
    /* ------------------------------------------------------------------ */
    /**
     * Since 2026-10-09 this function groups by SAILING MONTH (client requirements
     * 4 and 7) and returns the cost-of-revenue section that the old 'IN (4,7)'
     * account-group filter silently dropped, so it carries two extra columns:
     * sailing_month and sailing_month_label.
     */
    public static final String SHEET4 =
        "SELECT main_order, vessel_order, sub_order, rev_type, " +
        "       vessel_name, particulars, usd, aed, " +
        "       sailing_month, sailing_month_label " +
        "FROM   fn_mis_vessel_voyage_report_4th_sheet_new(?, ?, ?)";

    /* ------------------------------------------------------------------ */
    /*  Sheet 5 — fn_mis_vessel_voyage_report_5th_sheet                    */
    /* ------------------------------------------------------------------ */
    /** Sailing-month grouped since 2026-10-09; see the note on SHEET4. */
    public static final String SHEET5 =
        "SELECT main_order, vessel_order, sub_order, vessel_name, particulars, usd, aed, " +
        "       sailing_month, sailing_month_label " +
        "FROM   fn_mis_vessel_voyage_report_5th_sheet(?, ?, ?)";

    /* ------------------------------------------------------------------ */
    /*  Vessel/Voyage list + TDR / Invoice / Cost status                   */
    /*  Client requirements 10, 11, 12, 14, 15, 16                         */
    /* ------------------------------------------------------------------ */
    /** Params: companyCode, fromDate (DD/MM/YYYY), toDate (DD/MM/YYYY) */
    public static final String VESSEL_VOYAGE_STATUS =
        "SELECT * FROM fn_mis_vessel_voyage_status(?, ?, ?)";

    /** Month filter options. Params: companyCode */
    public static final String SAILING_MONTHS =
        "SELECT * FROM fn_mis_sailing_months(?)";

    /* ------------------------------------------------------------------ */
    /*  Credit note -> invoice map, for client requirement 8               */
    /* ------------------------------------------------------------------ */
    /**
     * Netting a credit note into the invoice it was raised against is done in
     * Java rather than inside fn_vye_profitability_summary_inv_wise_without_daterange,
     * because that function is shared with the Voyage Profitability report
     * (VoyageProfitabilityQueryUtil.VIEW_SUMMARY uses its dated sibling) and that
     * report must keep reporting exactly as before.
     *
     * Standalone credit notes (without_inv_no = 'Y') are excluded: they have no
     * invoice to net into, so they keep their own line.
     *
     * Tiny result set (tens of rows), fetched once per export rather than per voyage.
     */
    public static final String CN_INVOICE_MAP =
        "SELECT creditnote_no, creditnote_invoice_no " +
        "FROM   creditnote_hdr " +
        "WHERE  COALESCE(without_inv_no,'N') <> 'Y' " +
        "  AND  creditnote_invoice_no IS NOT NULL " +
        "  AND  TRIM(creditnote_invoice_no) <> ''";

    /* ------------------------------------------------------------------ */
    /*  Sheet 7 & 8 — voyage list from general_ledger                      */
    /* ------------------------------------------------------------------ */
    public static final String VOYAGE_LIST =
        "SELECT DISTINCT vessel_code, voyage_code, sector_code " +
        "FROM   general_ledger " +
        "WHERE  company_code = ? " +
        "  AND  ledger_dt BETWEEN TO_DATE(?, 'DD/MM/YYYY') " +
        "                       AND TO_DATE(?, 'DD/MM/YYYY') " +
        " AND vessel_code IS NOT NULL AND TRIM(vessel_code) <> '' " +
        " AND voyage_code IS NOT NULL AND TRIM(voyage_code) <> '' " +
        " AND sector_code IS NOT NULL AND TRIM(sector_code) <> '' " +
        "ORDER  BY vessel_code, voyage_code";

    /* ------------------------------------------------------------------ */
    /*  Sheet 7 & 8 — profitability summary per voyage                     */
    /* ------------------------------------------------------------------ */
    /** Params: companyCode, vesselCode, voyageCode, fromDate, toDate */
    public static final String PROFITABILITY_SUMMARY_WITHOUT_DATERANGE =
        "SELECT serial_no                              AS sl_no, " +
        "       invoice_no                             AS voucher_no, " +
        "       ledger_date                            AS voucher_dt, " +
        "       payer_code    || '-' || payer_name     AS customer, " +
        "       supplier_code || '-' || supplier_name  AS supplier, " +
        "       vessel_code, voyage_code, " +
        "       income_usd, income_aed, expense_usd, expense_aed " +
        "FROM   fn_vye_profitability_summary_inv_wise_without_daterange(?, ?, ?)";

    /* ------------------------------------------------------------------ */
    /*  Sheet 7 & 8 — voyage info header per voyage                        */
    /* ------------------------------------------------------------------ */
    /** Params: vesselCode, voyageCode, fromDate, toDate */
    public static final String VOYAGE_INFO =
        "SELECT vessel_code, vessel_name, voyage_id, sector_name, " +
        "       port_rotation                                           AS voyage_route, " +
        "       completion_date                                         AS sailing_date, " +
        "       proformadays                                            AS voyage_total_days, " +
        "       total_full                                              AS full, " +
        "       total_empty                                             AS empty, " +
        "       total_teus                                              AS total_teus_loaded, " +
        "       SUM(total_focons + total_folscons + " +
        "           total_fohscons + total_fovlscons)                   AS bunker_consumption_fo, " +
        "       SUM(total_docon  + total_domgocons)                     AS bunker_consumption_do " +
        "FROM   fn_rvc_report_temp(?, ?, ?, ?) GROUP BY " + 
        "    vessel_code, " + 
        "    vessel_name, " + 
        "    voyage_id, " + 
        "    sector_name,        " + 
        "    port_rotation,        " + 
        "    completion_date,        " + 
        "    proformadays,        " + 
        "    total_full,        " + 
        "    total_empty,        " + 
        "    total_teus ";
}