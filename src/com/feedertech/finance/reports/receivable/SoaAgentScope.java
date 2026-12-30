package com.feedertech.finance.reports.receivable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionTemplate;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

/**
 * User Type scope for the SOA Customer screen: AGENT, PRINCIPAL or BOTH.
 *
 * An employee is an Agent when employee_master.sa_right = 'Y'.
 *
 *   Agent login            : always scoped to the documents they created. The only option is Agent
 *                            and whatever the request says is ignored.
 *   Everybody else         : principal finance users, who choose
 *                              BOTH      - no scope, the full report exactly as before (the default)
 *                              PRINCIPAL - documents not created by an agent
 *                              AGENT     - documents created by the members of the chosen Agent Group,
 *                                          or by any agent when no group is chosen
 *
 * The scope is passed to the database as the transaction-local setting marsa.soa_created_by,
 * written here and nowhere else (see dbscripts/2026_11_07_soa_customer_agent_created_by.sql and
 * 2026_11_11_soa_agent_group.sql, which define how vw_soa / vw_soa_temp read it). The Agent Group
 * arrives as an id and is resolved to its members here, on the server. A transaction is opened only
 * when there is a scope; BOTH runs the work exactly as it always did.
 *
 * Fails closed: if the agent flag cannot be read, an unknown group is requested, or the setting
 * cannot be applied, an exception is thrown and the report does not run.
 */
@Component
public class SoaAgentScope {

	public static final String TYPE_AGENT = "AGENT";
	public static final String TYPE_PRINCIPAL = "PRINCIPAL";
	public static final String TYPE_BOTH = "BOTH";

	// Values of marsa.soa_created_by that are not an employee code (employee ids never start with '*')
	private static final String SCOPE_ALL_AGENTS = "*AGENT";
	private static final String SCOPE_PRINCIPAL = "*PRINCIPAL";
	private static final String SCOPE_NOBODY = "-";   // an empty group: matches no document

	/** The work to run inside the scope (a checked-exception-free Callable). */
	public interface Work<T> {
		T call();
	}

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private PlatformTransactionManager transactionManager;

	@Autowired
	private SoaAgentGroupService groupService;

	private String loggedInEmpCode() {
		UserDetail user = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String empCode = user.getUserId();
		return (empCode == null || empCode.trim().isEmpty()) ? null : empCode;
	}

	/** Employee code of the logged-in user when that user is an Agent, else null. */
	public String currentAgentCode() {
		String empCode = loggedInEmpCode();
		if (empCode == null) {
			return null;
		}
		List<String> flags = jdbcTemplate.queryForList(SoaCustomerQueryUtil.SOA_EMPLOYEE_AGENT_FLAG, String.class, empCode);
		return (!flags.isEmpty() && "Y".equalsIgnoreCase(flags.get(0))) ? empCode : null;
	}

	/** True for a principal finance user (anybody who is not an agent): the only ones who may edit groups. */
	public boolean isPrincipalUser() {
		return currentAgentCode() == null;
	}

	/** The value for marsa.soa_created_by, or null for no scope (BOTH). */
	private String resolveScope(String requestedType, String requestedGroup) {
		String ownAgentCode = currentAgentCode();
		if (ownAgentCode != null) {
			return ownAgentCode;   // an agent never chooses
		}
		String type = requestedType == null ? TYPE_BOTH : requestedType.trim().toUpperCase();
		if (TYPE_PRINCIPAL.equals(type)) {
			return SCOPE_PRINCIPAL;
		}
		if (TYPE_AGENT.equals(type)) {
			if (requestedGroup == null || requestedGroup.trim().isEmpty()) {
				return SCOPE_ALL_AGENTS;
			}
			if (!groupService.groupExists(requestedGroup)) {
				throw new IllegalArgumentException("Unknown agent group: " + requestedGroup);
			}
			List<String> members = groupService.getMemberCodes(requestedGroup);
			if (members.isEmpty()) {
				return SCOPE_NOBODY;
			}
			StringBuilder sb = new StringBuilder();
			for (String m : members) {
				sb.append(sb.length() == 0 ? "" : ",").append(m);
			}
			return sb.toString();
		}
		return null;   // BOTH, or anything unrecognised: the unscoped report
	}

	/** requestedType / requestedGroup come from the request and are only honoured for non-agent users. */
	public <T> T run(String requestedType, String requestedGroup, final Work<T> work) {
		final String scope = resolveScope(requestedType, requestedGroup);
		if (scope == null) {
			return work.call();
		}
		return new TransactionTemplate(transactionManager).execute(new TransactionCallback<T>() {
			@Override
			public T doInTransaction(TransactionStatus status) {
				// is_local = true: the setting dies with this transaction
				jdbcTemplate.queryForObject(SoaCustomerQueryUtil.SOA_SET_CREATED_BY_SCOPE, String.class, scope);
				return work.call();
			}
		});
	}

	/** What the screen needs to draw the User Type selector, the Agent Group drop-down and its member label. */
	public Map<String, Object> getContext() {
		String agentCode = currentAgentCode();
		boolean isAgent = agentCode != null;

		List<Map<String, String>> options = new ArrayList<Map<String, String>>();
		options.add(option(TYPE_AGENT, "Agent"));
		if (!isAgent) {
			options.add(option(TYPE_PRINCIPAL, "Principal"));
			options.add(option(TYPE_BOTH, "Both"));
		}

		// An agent only ever sees the group(s) they belong to
		List<Map<String, Object>> groups = new ArrayList<Map<String, Object>>();
		String ownGroup = "";
		try {
			for (Map<String, Object> g : groupService.getGroups()) {
				if (!isAgent || hasMember(g, agentCode)) {
					groups.add(g);
					if (isAgent && ownGroup.isEmpty()) {
						ownGroup = String.valueOf(g.get("id"));
					}
				}
			}
		} catch (Exception e) {
			// the group tables are not there yet (dbscripts/2026_11_11_soa_agent_group.sql not run):
			// User Type must still load, just without groups
			e.printStackTrace();
		}

		Map<String, Object> ctx = new HashMap<String, Object>();
		ctx.put("agent", isAgent);
		ctx.put("agentCode", isAgent ? agentCode : "");
		ctx.put("agentGroup", ownGroup);
		ctx.put("canSwitch", !isAgent);
		ctx.put("canEditGroups", !isAgent);
		ctx.put("userType", isAgent ? TYPE_AGENT : TYPE_BOTH);
		ctx.put("userTypeOptions", options);
		ctx.put("agentGroups", groups);
		ctx.put("agentList", isAgent ? new ArrayList<SelectivityBean>() : getAgentList());
		return ctx;
	}

	@SuppressWarnings("unchecked")
	private boolean hasMember(Map<String, Object> group, String empCode) {
		for (Map<String, String> m : (List<Map<String, String>>) group.get("members")) {
			if (empCode.equals(m.get("id"))) {
				return true;
			}
		}
		return false;
	}

	private Map<String, String> option(String id, String text) {
		Map<String, String> o = new HashMap<String, String>();
		o.put("id", id);
		o.put("text", text);
		return o;
	}

	// Active agents, for choosing who to add to a group
	private List<SelectivityBean> getAgentList() {
		return jdbcTemplate.query(SoaCustomerQueryUtil.SOA_AGENT_LIST, new Object[] { "" },
				new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
	}
}
