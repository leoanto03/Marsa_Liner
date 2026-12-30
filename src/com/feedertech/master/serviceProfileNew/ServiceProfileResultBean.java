package com.feedertech.master.serviceProfileNew;

import java.util.List;

public class ServiceProfileResultBean {
	
	private List<ServiceProBean> servicelist;

	private boolean success;
    private String message;

    private String serviceCode;

	public List<ServiceProBean> getServicelist() {
		return servicelist;
	}

	public void setServicelist(List<ServiceProBean> servicelist) {
		this.servicelist = servicelist;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

}
