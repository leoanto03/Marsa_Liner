package com.feedertech.operation.report.longTermScheduleReport;

import java.util.List;
import java.util.Map;

public class LongTermScheduleReportResultBean {

	public Boolean Success;
	public String message;
	private List<LongTermScheduleReportBean> searchList;

	private String sector;
	public List<Map<String, Object>> resultBean;

	
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	public List<Map<String, Object>> getResultBean() {
		return resultBean;
	}
	public void setResultBean(List<Map<String, Object>> resultBean) {
		this.resultBean = resultBean;
	}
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
	public List<LongTermScheduleReportBean> getSearchList() {
		return searchList;
	}
	public void setSearchList(List<LongTermScheduleReportBean> list) {
		this.searchList = list;
	}
	

	
	
}
