package com.feedertech.operation.report.bunkerReportCosting;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BunkerReportCostingResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private BunkerReportCosting objVoyageCosting;

	private List vesselList;
	private List voyageList;
	private List serviceList;
	private String fileName;
	private String tdrApproveStatus;
	private boolean status;

	
	public List getServiceList() {
		return serviceList;
	}

	public void setServiceList(List serviceList) {
		this.serviceList = serviceList;
	}

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public String getTdrApproveStatus() {
		return tdrApproveStatus;
	}

	public void setTdrApproveStatus(String tdrApproveStatus) {
		this.tdrApproveStatus = tdrApproveStatus;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	 

}
