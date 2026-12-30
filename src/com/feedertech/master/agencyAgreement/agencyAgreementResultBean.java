package com.feedertech.master.agencyAgreement;

import java.util.List;

public class agencyAgreementResultBean {
	
	private boolean success;

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	private List<agencyAgreementResultBean> agentBankList;

	private String id;
	private String text;

	public List<agencyAgreementResultBean> getAgentBankList() {
		return agentBankList;
	}

	public void setAgentBankList(List<agencyAgreementResultBean> agentBankList) {
		this.agentBankList = agentBankList;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}



}
