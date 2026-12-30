package com.feedertech.finance.transaction.accountpayable.consolidatedMsaSummary;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class ConsolidatedMsaSummaryResultBean extends BasicResultBean implements Serializable {

	private List<SelectivityBean> agentList;
	private List<SelectivityBean> companyList;

	public List<SelectivityBean> getAgentList() {
		return agentList;
	}

	public void setAgentList(List<SelectivityBean> agentList) {
		this.agentList = agentList;
	}

	public List<SelectivityBean> getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List<SelectivityBean> companyList) {
		this.companyList = companyList;
	}

}
