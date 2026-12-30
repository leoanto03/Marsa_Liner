package com.feedertech.reports.finance.voyageprofitability;

public interface VoyageProfitabilityService {
	VoyageProfitabilityResultBean getVoyageProfitabilityReport(VoyageProfitabilityBean voyageProfitabilityBean);

	VoyageProfitabilityResultBean viewSummary(VoyageProfitabilityBean voyageProfitabilityBean);
	
	public String exportExcel(String sFilePath, VoyageProfitabilityBean voyageProfitabilityBean);
}
