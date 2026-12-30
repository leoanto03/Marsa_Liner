package com.feedertech.reports.finance.MisReport;

import java.util.List;
import java.util.Map;

public interface MisReportDao {

    List<Map<String, Object>> getCompanyList();

    /** Sheet 1 & Sheet 6 – fn_mis_pl_single */
    List<Map<String, Object>> getPlSingle(String companyCode, String fromDate, String toDate);

    /** Vessel/Voyage list – the BLs behind a row's Invoice Status count */
    List<Map<String, Object>> getVoyageBlStatus(String voyageCode);

    /** Tab 7 – every voyage the clicked Vessel/Voyage row covers (its IMR cycle) */
    List<Map<String, Object>> getCycleVoyages(String voyageCode);

    /** Sheet 1 – fn_mis_pl_single_voyage: the voyages under each vessel line */
    List<Map<String, Object>> getPlSingleVoyage(String companyCode, String fromDate, String toDate);

    /** Sheet 2 & Sheet 3 – fn_mis_pl_monthly (PostgreSQL cursor) */
    List<Map<String, Object>> getPlMonthly(String companyCode, String fromDate, String toDate);

    /** Sheet 3 – vessel monthly voyage counts */
    List<Map<String, Object>> getVesselMonthly(String fromDate, String toDate);

    /** Sheet 4 – fn_mis_vessel_voyage_report_4th_sheet_new */
    List<Map<String, Object>> getSheet4(String companyCode, String fromDate, String toDate);

    /** Sheet 5 – fn_mis_vessel_voyage_report_5th_sheet */
    List<Map<String, Object>> getSheet5(String companyCode, String fromDate, String toDate);

    /** Sheet 7 & 8 – distinct voyages from general_ledger */
    List<Map<String, Object>> getVoyageList(String companyCode, String fromDate, String toDate);

    /** Sheet 7 & 8 – profitability lines per voyage */
    List<Map<String, Object>> getProfitabilitySummaryWithoutDaterange(String companyCode, String vesselCode,
            String voyageCode);

    /** Sheet 7 & 8 – voyage detail header */
    List<Map<String, Object>> getVoyageInfo(String vesselCode, String voyageCode,
            String fromDate, String toDate);

    /**
     * Vessel/Voyage list for the MIS screen, bucketed by sailing month, with
     * Port Calls TDR / Invoice / Cost status per voyage.
     * Client requirements 10, 11, 12, 14, 15, 16.
     */
    List<Map<String, Object>> getVesselVoyageStatus(String companyCode,
            String fromDate, String toDate);

    /** Month filter options – the sailing months that have voyages. */
    List<Map<String, Object>> getSailingMonths(String companyCode);

    /**
     * Credit note number -> the invoice number it was raised against, used to
     * net CNs into their invoice line instead of showing them separately
     * (client requirement 8). Standalone CNs are not in this map.
     */
    Map<String, String> getCreditNoteInvoiceMap();
}