package com.feedertech.operation.report.VesselReport;

import java.util.List;

public class VesselReportResultBean {

	

	public Boolean Success;
	public String message;
	private List<VesselReportBean> searchList;
	public Boolean getSuccess() {
		return Success;
	}
	public void setSuccess(Boolean success) {
		Success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public List<VesselReportBean> getSearchList() {
		return searchList;
	}
	public void setSearchList(List<VesselReportBean> searchList) {
		this.searchList = searchList;
	}
	

	
	
}
