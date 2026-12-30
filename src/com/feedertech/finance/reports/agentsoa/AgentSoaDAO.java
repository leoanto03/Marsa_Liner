package com.feedertech.finance.reports.agentsoa;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

/**
 * Agent SOA : read-only data access.
 *
 * <p>Every method is backed by a dedicated fn_agent_soa_* function so the sign
 * convention and the company filter are owned in SQL, not here.</p>
 */
public interface AgentSoaDAO {

	List<SelectivityBean> getAgentList() throws CustomException;

	/** ONE row for the agent, both sides side by side. */
	List<AgentSoaRowBean> getConsolidated(AgentSoaBean objAgentSoaBean) throws CustomException;

	/** Every transaction for every mapped party; the service groups them by party. */
	List<AgentSoaBean> getBreakup(AgentSoaBean objAgentSoaBean) throws CustomException;

	/** Statement Of Account lines for one payer or one supplier. */
	List<AgentSoaStatementBean> getPartyStatement(AgentSoaBean objAgentSoaBean) throws CustomException;

	/** Ageing bucket footer for that same party. */
	AgentSoaAgeingBean getPartyAgeing(AgentSoaBean objAgentSoaBean) throws CustomException;

	String getAgentName(String agentCode);
}
