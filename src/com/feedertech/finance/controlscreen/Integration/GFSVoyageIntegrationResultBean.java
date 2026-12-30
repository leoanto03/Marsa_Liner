package com.feedertech.finance.controlscreen.Integration;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class GFSVoyageIntegrationResultBean extends BasicResultBean implements Serializable {

	private String errormessage;
	
	private List<GFSVoyageIntegrationListBean> smtpbean;

	public String getErrormessage() {
		return errormessage;
	}

	public void setErrormessage(String errormessage) {
		this.errormessage = errormessage;
	}

	public List<GFSVoyageIntegrationListBean> getSmtpbean() {
		return smtpbean;
	}

	public void setSmtpbean(List<GFSVoyageIntegrationListBean> smtpbean) {
		this.smtpbean = smtpbean;
	}

}
