package com.feedertech.salesmktg.reports.loadingUnitReport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class LoadingUnitReportResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private LoadingUnitReportBean objVoyageCosting;

	private List vesselList;
	private List voyageList;
	private List serviceList;
	private String fileName;
	private String tdrApproveStatus;
	private boolean status;
	private List<LoadingUnitReportBean> rowList;
	private String generatedQuote;
	
	
	
	public String getGeneratedQuote() {
		return generatedQuote;
	}

	public void setGeneratedQuote(String generatedQuote) {
		this.generatedQuote = generatedQuote;
	}

	public LoadingUnitReportBean getObjVoyageCosting() {
		return objVoyageCosting;
	}

	public void setObjVoyageCosting(LoadingUnitReportBean objVoyageCosting) {
		this.objVoyageCosting = objVoyageCosting;
	}

	public List<LoadingUnitReportBean> getRowList() {
		return rowList;
	}

	public void setRowList(List<LoadingUnitReportBean> rowList) {
		this.rowList = rowList;
	}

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
