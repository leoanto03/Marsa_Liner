package com.feedertech.commercial.awrapproval;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class AWRApprovalResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<AWRApprovalBean> awrApprovalList ;
	private List<AWRApprovalBean> awrDtlApprovalList ;
	private String totPremValue;
	private String grandTot;
	private String vesselName;
	public List<AWRApprovalBean> getAwrApprovalList() {
		return awrApprovalList;
	}
	public void setAwrApprovalList(List<AWRApprovalBean> awrApprovalList) {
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
	public List<AWRApprovalBean> getAwrDtlApprovalList() {
		return awrDtlApprovalList;
	}
	public void setAwrDtlApprovalList(List<AWRApprovalBean> awrDtlApprovalList) {
		this.awrDtlApprovalList = awrDtlApprovalList;
	}
	
	
}
