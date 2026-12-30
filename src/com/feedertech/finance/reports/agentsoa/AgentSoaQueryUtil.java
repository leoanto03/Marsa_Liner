package com.feedertech.finance.reports.agentsoa;

/**
 * Agent SOA : SQL.
 *
 * <p>Every statement is a call into a dedicated fn_agent_soa_* function. The
 * outstanding figures, the company filter and the sign convention all live in
 * those functions, so this class stays a thin set of call sites.</p>
 */
public class AgentSoaQueryUtil {

	/**
	 * Agent drop-down. The agent is identified by agent_soa_mapping.supplier;
	 * DISTINCT because one supplier can be mapped to several payers.
	 */
	public static final String GET_AGENT_LIST = "select distinct "
			+ "supplier as id, "
			+ "get_supplier_name(supplier) as text "
			+ "from agent_soa_mapping "
			+ "where supplier is not null "
			+ "and btrim(supplier) <> '' "
			+ "order by 1";

	/** ONE row for the agent, both sides side by side. */
	public static final String GET_CONSOLIDATED = "select * "
			+ "from fn_agent_soa_consolidated(:companyCode, :agentCode, :fromDate, :toDate)";

	/**
	 * Every transaction for every mapped party in one call; the service groups
	 * them by party so expanding a row on screen costs no round trip.
	 *
	 * <p>transactiondate is a DD-MM-YYYY string, so it is converted before
	 * sorting; rows without a parseable date sort last.</p>
	 */
	public static final String GET_BREAKUP = "select * "
			+ "from fn_agent_soa_breakup(:companyCode, :agentCode, :fromDate, :toDate) r "
			+ "order by r.partytype desc, "
			+ "r.partycode, "
			+ "case when r.transactiondate ~ '^[0-9]{2}-[0-9]{2}-[0-9]{4}$' "
			+ "then to_date(r.transactiondate, 'DD-MM-YYYY') end nulls last, "
			+ "r.transactionno";

	public static final String GET_PAYER_STATEMENT = "select * "
			+ "from fn_agent_soa_payer_statement(:companyCode, :partyCode, :toDate)";

	public static final String GET_SUPPLIER_STATEMENT = "select * "
			+ "from fn_agent_soa_supplier_statement(:companyCode, :partyCode, :toDate)";

	public static final String GET_PAYER_AGEING = "select * "
			+ "from fn_agent_soa_payer_ageing(:companyCode, :partyCode, :toDate)";

	public static final String GET_SUPPLIER_AGEING = "select * "
			+ "from fn_agent_soa_supplier_ageing(:companyCode, :partyCode, :toDate)";

	public static final String GET_AGENT_NAME = "select coalesce(vendor_name, :agentCode) "
			+ "from vendor_master "
			+ "where acct_head_code = :agentCode";

	public static final String SET_DATESTYLE_DMY = "set datestyle to DMY";

	private AgentSoaQueryUtil() {
	}
}
