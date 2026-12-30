package com.feedertech.operation.report.ScheduleCheck;

import java.util.List;

public class ScheduleCheckResultBean {

	

	public Boolean Success;
	public String message;
	private List<ScheduleCheckBean> searchList;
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
	public List<ScheduleCheckBean> getSearchList() {
		return searchList;
	}
	public void setSearchList(List<ScheduleCheckBean> searchList) {
		this.searchList = searchList;
	}
	

	
	
}
