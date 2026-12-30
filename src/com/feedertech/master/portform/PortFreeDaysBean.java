package com.feedertech.master.portform;

import java.util.List;
import java.util.Map;

public class PortFreeDaysBean {

	public String portcode;
	public String fromDate;
	public String toDate;
	public Integer freeDays;
	public boolean isSuccess;
	public String message;

	
	private  List<Map<String, Object>>  lgllist;

	public List<Map<String, Object>> getLgllist() {
		return lgllist;
	}

	public void setLgllist(List<Map<String, Object>> lgllist) {
		this.lgllist = lgllist;
	}

	public Boolean getSuccess() {
		return isSuccess;
	}
	public void setSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}
	
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	
	public String getPortcode() {
		return portcode;
	}
	public void setPortcode(String portcode) {
		this.portcode = portcode;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public Integer getFreeDays() {
		return freeDays;
	}
	public void setFreeDays(Integer freeDays) {
		this.freeDays = freeDays;
	}
	 
	
}
