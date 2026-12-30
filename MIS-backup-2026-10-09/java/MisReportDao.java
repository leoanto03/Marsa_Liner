package com.feedertech.reports.finance.MisReport;

import java.util.List;
import java.util.Map;

public interface MisReportDao {

    List<Map<String, Object>> getCompanyList();

    /** Sheet 1 & Sheet 6 – fn_mis_pl_single */
    List<Map<String, Object>> getPlSingle(String companyCode, String fromDate, String toDate);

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
}