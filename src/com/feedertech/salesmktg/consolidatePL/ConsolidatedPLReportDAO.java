package com.feedertech.salesmktg.consolidatePL;

import java.util.Map;

import com.feedertech.reports.finance.profitandloss.ProfitAndLossBean;

public interface ConsolidatedPLReportDAO {

	ConsolidatedPLResultBean getDropDown();

	public Map<String, ProfitAndLossBean> getProfitLossReportList(String companyCode, String month, String year, String db);

}
