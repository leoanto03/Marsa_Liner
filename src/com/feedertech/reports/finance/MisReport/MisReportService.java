package com.feedertech.reports.finance.MisReport;

import java.util.List;
import java.util.Map;

public interface MisReportService {

    List<Map<String, Object>> getCompanyList();

    byte[] generateExcel(String companyCode, String fromDate, String toDate) throws Exception;

    byte[] generatePdf(String companyCode, String fromDate, String toDate) throws Exception;

    /* ------------------------------------------------------------------
     * On-screen tabs — client requirement 1 ("View" option, each sheet a tab)
     * ------------------------------------------------------------------ */

    /**
     * One of the six fixed MIS sheets as data rather than POI cells.
     * Returns title / columns / rows, each row tagged with the _style the Excel
     * builder would apply, so the screen and the workbook agree.
     *
     * @param sheet 1..6
     */
    Map<String, Object> getSheetData(int sheet, String companyCode,
                                     String fromDate, String toDate);

    /**
     * Vessel/Voyage list for the 7th tab and the status grid, bucketed by
     * sailing month, with Port Calls TDR / Invoice / Cost status.
     * Client requirements 10, 11, 12, 14, 15, 16.
     */
    List<Map<String, Object>> getVesselVoyageStatus(String companyCode,
                                                    String fromDate, String toDate);

    /**
     * Sheet 1 drill-down: the voyages behind each vessel line of the Monthly
     * profit & Loss Statement, for the popup that opens when a vessel line is
     * clicked. Keyed by main_order (1 = Revenue - Voyage, 2 = Less :Cost of
     * Revenue) and vessel_order, which is the vessel line's own sub_order.
     *
     * Screen only. The sheet itself, the workbook and the PDF still show one
     * line per vessel, driven by fn_mis_pl_single, which is untouched.
     */
    List<Map<String, Object>> getPlVoyages(String companyCode, String fromDate, String toDate);

    /**
     * The bills of lading behind one row's Invoice Status count, for the
     * "View BLs" link on the Vessel/Voyage list: which are invoiced, with the
     * invoice number, and which are still pending. Covers the whole IMR cycle
     * when the row is one, exactly as the count does.
     */
    Map<String, Object> getVoyageBls(String voyageCode);

    /** Month filter options — client requirement 10. */
    List<Map<String, Object>> getSailingMonths(String companyCode);

    /**
     * Voyage Profitability for one voyage (the 7th tab), with credit notes
     * already netted into their invoice line — client requirement 8.
     */
    Map<String, Object> getVoyageProfitability(String companyCode, String vesselCode,
                                               String voyageCode, String fromDate,
                                               String toDate);
}