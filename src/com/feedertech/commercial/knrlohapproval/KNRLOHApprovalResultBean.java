package com.feedertech.commercial.knrlohapproval;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class KNRLOHApprovalResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<KNRLOHApprovalBean> awrApprovalList ;
	private List<KNRLOHApprovalBean> awrDtlApprovalList ;
	private String totPremValue;
	private String grandTot;
	private String vesselName;
	public List<KNRLOHApprovalBean> getAwrApprovalList() {
		return awrApprovalList;
	}
	public void setAwrApprovalList(List<KNRLOHApprovalBean> awrApprovalList) {
		this.awrApprovalList = awrApprovalList;
	}
	public String getTotPremValue() {
		return totPremValue;
	}
	public void setTotPremValue(String totPremValue) {
		this.totPremValue = totPremValue;
	}
	public String getGrandTot() {
		return grandTot;
	}
	public void setGrandTot(String grandTot) {
		this.grandTot = grandTot;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public List<KNRLOHApprovalBean> getAwrDtlApprovalList() {
		return awrDtlApprovalList;
	}
	public void setAwrDtlApprovalList(List<KNRLOHApprovalBean> awrDtlApprovalList) {
		this.awrDtlApprovalList = awrDtlApprovalList;
	}
	
	
}
