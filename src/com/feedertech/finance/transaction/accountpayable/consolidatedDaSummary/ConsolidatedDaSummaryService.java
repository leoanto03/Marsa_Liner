package com.feedertech.finance.transaction.accountpayable.consolidatedDaSummary;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface ConsolidatedDaSummaryService {

	List<SelectivityBean> getAgentList();

	List<SelectivityBean> getCompanyListHole();

	boolean exportConsolidatedExcel(String agentCode, String monthYear, String monthYearNew, String exportFilesPath, String companyCode, String expenseType);

}
