package com.feedertech.finance.transaction.accountpayable.consolidatedMsaSummary;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface ConsolidatedMsaSummaryService {

	List<SelectivityBean> getAgentList();

	List<SelectivityBean> getCompanyListHole();
	
	boolean exportConsolidatedExcel(String agentCode, String monthYear, String monthYearNew, String exportFilesPath,String companyCode);

}
