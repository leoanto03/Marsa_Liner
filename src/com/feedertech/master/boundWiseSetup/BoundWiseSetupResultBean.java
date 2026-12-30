package com.feedertech.master.boundWiseSetup;

import java.util.List;


public class BoundWiseSetupResultBean {

	private String message;
	private boolean success;
	 private List<BoundWiseSetupBean> List;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean getSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<BoundWiseSetupBean> getList() {
		return List;
	}

	public void setList(List<BoundWiseSetupBean> list) {
		List = list;
	}
}
