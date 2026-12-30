package com.feedertech.reports.finance.MisReport;

import java.util.List;
import java.util.Map;

public interface MisReportService {

    List<Map<String, Object>> getCompanyList();

    byte[] generateExcel(String companyCode, String fromDate, String toDate) throws Exception;

    byte[] generatePdf(String companyCode, String fromDate, String toDate) throws Exception;
}