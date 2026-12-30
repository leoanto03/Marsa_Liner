package com.feedertech.operations.report.voyagefinancialreport;

import java.util.List;

public interface VoyageFinancialReportDAO {

    // 🔹 BASIC HEADER
    VoyageFinancialReportBean getVoyageSummary(String voyage);

    // 🔹 SECTION 1 - Statement of Facts
    StatementFactsBean getStatementFacts(String voyage);

    // 🔹 SECTION 2 - RV Days
    RvDaysBean getRvDays(String voyage);

   
}

