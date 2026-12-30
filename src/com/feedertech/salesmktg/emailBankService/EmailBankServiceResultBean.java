package com.feedertech.salesmktg.emailBankService;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class EmailBankServiceResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<EmailBankServiceBean> emailBankServiceList;

	private List<EmailBankServiceBean> emailBankServiceData;

	private List<EmailBankServiceBean> serviceList;

	public List<EmailBankServiceBean> getServiceList() {
		return serviceList;
	}

	public void setServiceList(List<EmailBankServiceBean> serviceList) {
		this.serviceList = serviceList;
	}

	public List<EmailBankServiceBean> getEmailBankServiceList() {
		return emailBankServiceList;
	}

	public void setEmailBankServiceList(List<EmailBankServiceBean> emailBankServiceList) {
		this.emailBankServiceList = emailBankServiceList;
	}

	public List<EmailBankServiceBean> getEmailBankServiceData() {
		return emailBankServiceData;
	}

	public void setEmailBankServiceData(List<EmailBankServiceBean> emailBankServiceData) {
		this.emailBankServiceData = emailBankServiceData;
	}

}
