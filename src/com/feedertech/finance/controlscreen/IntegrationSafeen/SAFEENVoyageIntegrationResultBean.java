package com.feedertech.finance.controlscreen.IntegrationSafeen;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SAFEENVoyageIntegrationResultBean extends BasicResultBean implements Serializable {

	private String errormessage;
	
	private List<SAFEENVoyageIntegrationListBean> smtpbean;

	public String getErrormessage() {
		return errormessage;
	}

	public void setErrormessage(String errormessage) {
		this.errormessage = errormessage;
	}

	public List<SAFEENVoyageIntegrationListBean> getSmtpbean() {
		return smtpbean;
	}

	public void setSmtpbean(List<SAFEENVoyageIntegrationListBean> smtpbean) {
		this.smtpbean = smtpbean;
	}

}
