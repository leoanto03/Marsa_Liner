package com.feedertech.operation.voyage.offHireClaimReport;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;


public class offHireClaimReportResultBean extends BasicResultBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	
	private List vesselList;
	
	private List<offHireClaimReportBean> getVoyageList;
	
	private List<offHireClaimReportBean> getPortList;
	
	private offHireClaimReportBean voyagePortDetails;
	
	private List<offHireClaimReportBean> lOffHireClaimReportBean;

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public List<offHireClaimReportBean> getGetVoyageList() {
		return getVoyageList;
	}

	public void setGetVoyageList(List<offHireClaimReportBean> getVoyageList) {
		this.getVoyageList = getVoyageList;
	}

	public List<offHireClaimReportBean> getGetPortList() {
		return getPortList;
	}

	public void setGetPortList(List<offHireClaimReportBean> getPortList) {
		this.getPortList = getPortList;
	}

	public offHireClaimReportBean getVoyagePortDetails() {
		return voyagePortDetails;
	}

	public void setVoyagePortDetails(offHireClaimReportBean voyagePortDetails) {
		this.voyagePortDetails = voyagePortDetails;
	}

	public List<offHireClaimReportBean> getlOffHireClaimReportBean() {
		return lOffHireClaimReportBean;
	}

	public void setlOffHireClaimReportBean(List<offHireClaimReportBean> lOffHireClaimReportBean) {
		this.lOffHireClaimReportBean = lOffHireClaimReportBean;
	}

	public List<offHireClaimReportBean> getGetoffhireList() {
		return getoffhireList;
	}

	public void setGetoffhireList(List<offHireClaimReportBean> getoffhireList) {
		this.getoffhireList = getoffhireList;
	}

	private List<offHireClaimReportBean> getoffhireList;
}
