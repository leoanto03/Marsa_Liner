package com.feedertech.reports.finance.voyageprofitability;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;



public class VoyageProfitabilityResultBean extends BasicResultBean implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private List<VoyageProfitabilityBean> voyageProfitabilityList;
	private VoyageProfitabilityBean voyageDetails; 
	private List<VoyageProfitabilityBean> voyageList;

	public List<VoyageProfitabilityBean> getVoyageProfitabilityList() {
		return voyageProfitabilityList;
	}

	public void setVoyageProfitabilityList(List<VoyageProfitabilityBean> voyageProfitabilityList) {
		this.voyageProfitabilityList = voyageProfitabilityList;
	}

	public VoyageProfitabilityBean getVoyageDetails() {
		return voyageDetails;
	}

	public void setVoyageDetails(VoyageProfitabilityBean voyageDetails) {
		this.voyageDetails = voyageDetails;
	}

	public List<VoyageProfitabilityBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<VoyageProfitabilityBean> voyageList) {
		this.voyageList = voyageList;
	}

}
