package com.feedertech.reports.finance.voyageprofitability;


public interface VoyageProfitabilityDAO {

	VoyageProfitabilityResultBean getVoyageProfitabilityReport(VoyageProfitabilityBean voyageProfitabilityBean);
	
	VoyageProfitabilityResultBean viewSummary(VoyageProfitabilityBean voyageProfitabilityBean);
}
