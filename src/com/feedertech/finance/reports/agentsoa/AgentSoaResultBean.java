package com.feedertech.finance.reports.agentsoa;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class AgentSoaResultBean extends BasicResultBean implements Serializable {

	/** Consolidated table - one row for the agent, carrying both breakups. */
	private List<AgentSoaRowBean> lAgentRows;

	/** Net Agent Position block. */
	private AgentSoaSummaryBean objSummary;

	/** Statement Of Account popup : the transaction lines. */
	private List<AgentSoaStatementBean> lStatementList;

	/** Statement Of Account popup : the ageing bucket footer. */
	private AgentSoaAgeingBean objAgeing;

	public List<AgentSoaRowBean> getlAgentRows() {
		return lAgentRows;
	}

	public void setlAgentRows(List<AgentSoaRowBean> lAgentRows) {
		this.lAgentRows = lAgentRows;
	}

	public AgentSoaSummaryBean getObjSummary() {
		return objSummary;
	}

	public void setObjSummary(AgentSoaSummaryBean objSummary) {
		this.objSummary = objSummary;
	}

	public List<AgentSoaStatementBean> getlStatementList() {
		return lStatementList;
	}

	public void setlStatementList(List<AgentSoaStatementBean> lStatementList) {
		this.lStatementList = lStatementList;
	}

	public AgentSoaAgeingBean getObjAgeing() {
		return objAgeing;
	}

	public void setObjAgeing(AgentSoaAgeingBean objAgeing) {
		this.objAgeing = objAgeing;
	}
}
