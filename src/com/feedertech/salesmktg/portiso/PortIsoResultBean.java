package com.feedertech.salesmktg.portiso;

import java.util.List;

public class PortIsoResultBean {
	private String message;
	private boolean success;
	private List<PortIsoBean> getTwoPortIsoBean;
	private List<PortIsoBean> getPortIsoBean;

	public String getMessage() {
		return message;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<PortIsoBean> getGetTwoPortIsoBean() {
		return getTwoPortIsoBean;
	}

	public void setGetTwoPortIsoBean(List<PortIsoBean> getTwoPortIsoBean) {
		this.getTwoPortIsoBean = getTwoPortIsoBean;
	}

	public List<PortIsoBean> getGetPortIsoBean() {
		return getPortIsoBean;
	}

	public void setGetPortIsoBean(List<PortIsoBean> getPortIsoBean) {
		this.getPortIsoBean = getPortIsoBean;
	}

}
