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
    public static final String SHEET4 =
        "SELECT main_order, vessel_order, sub_order, rev_type, " +
        "       vessel_name, particulars, usd, aed " +
        "FROM   fn_mis_vessel_voyage_report_4th_sheet_new(?, ?, ?)";

    /* ------------------------------------------------------------------ */
    /*  Sheet 5 — fn_mis_vessel_voyage_report_5th_sheet                    */
    /* ------------------------------------------------------------------ */
    public static final String SHEET5 =
        "SELECT main_order, vessel_order, sub_order, vessel_name, particulars, usd, aed " +
        "FROM   fn_mis_vessel_voyage_report_5th_sheet(?, ?, ?)";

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