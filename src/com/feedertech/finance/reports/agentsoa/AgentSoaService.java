package com.feedertech.finance.reports.agentsoa;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface AgentSoaService {

	List<SelectivityBean> getAgentList() throws CustomException;

	/** Consolidated payer + supplier rows, each carrying its breakup, plus the net block. */
	AgentSoaResultBean getAgentSoaReport(AgentSoaBean objAgentSoaBean) throws CustomException;

	/** Statement Of Account popup : lines + ageing buckets for one party. */
	AgentSoaResultBean getPartyStatement(AgentSoaBean objAgentSoaBean) throws CustomException;

	/** Consolidated table with every breakup expanded; returns the file name. */
	String exportAgentSoaExcel(String sFilePath, AgentSoaBean objAgentSoaBean) throws CustomException;

	/** One party's Statement Of Account; returns the file name. */
	String exportPartyStatement(String sFilePath, AgentSoaBean objAgentSoaBean) throws CustomException;
}
