package com.feedertech.finance.reports.receivable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;

/**
 * Agent Groups for SOA Customer: a named set of agents (employee_master.sa_right = 'Y'),
 * kept in soa_agent_group / soa_agent_group_member (dbscripts/2026_11_11_soa_agent_group.sql).
 *
 * Reading is open to every SOA Customer user; the callers (SoaCustomerController) only allow
 * changes for principal finance users, never for an agent login.
 */
@Service
public class SoaAgentGroupService {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private AuditLogDAO auditLogDao;

	/** Every group with its members: [{id, text, members:[{id, text}]}], sorted by name. */
	public List<Map<String, Object>> getGroups() {
		List<Map<String, Object>> groups = new ArrayList<Map<String, Object>>();
		Map<String, Map<String, Object>> byId = new LinkedHashMap<String, Map<String, Object>>();
		for (Map<String, Object> row : jdbcTemplate.queryForList(SoaCustomerQueryUtil.SOA_GROUP_LIST)) {
			Map<String, Object> g = new LinkedHashMap<String, Object>();
			g.put("id", String.valueOf(row.get("id")));
			g.put("text", row.get("text"));
			g.put("members", new ArrayList<Map<String, String>>());
			byId.put(String.valueOf(row.get("id")), g);
			groups.add(g);
		}
		for (Map<String, Object> row : jdbcTemplate.queryForList(SoaCustomerQueryUtil.SOA_GROUP_MEMBER_LIST)) {
			Map<String, Object> g = byId.get(String.valueOf(row.get("group_id")));
			if (g == null) {
				continue;
			}
			Map<String, String> m = new LinkedHashMap<String, String>();
			m.put("id", String.valueOf(row.get("id")));
			m.put("text", String.valueOf(row.get("text")));
			@SuppressWarnings("unchecked")
			List<Map<String, String>> members = (List<Map<String, String>>) g.get("members");
			members.add(m);
		}
		return groups;
	}

	/** Employee codes in a group, or an empty list when the group does not exist. */
	public List<String> getMemberCodes(String groupId) {
		Integer id = parseId(groupId);
		if (id == null) {
			return new ArrayList<String>();
		}
		return jdbcTemplate.queryForList(SoaCustomerQueryUtil.SOA_GROUP_MEMBER_CODES, String.class, id);
	}

	public boolean groupExists(String groupId) {
		Integer id = parseId(groupId);
		return id != null && jdbcTemplate.queryForObject(SoaCustomerQueryUtil.SOA_GROUP_EXISTS, Integer.class, id) > 0;
	}

	public void createGroup(String name) {
		String clean = name == null ? "" : name.trim().replaceAll("\\s+", " ");
		if (clean.isEmpty() || clean.length() > 100) {
			throw new IllegalArgumentException("Enter a group name (up to 100 characters)");
		}
		if (jdbcTemplate.queryForObject(SoaCustomerQueryUtil.SOA_GROUP_NAME_EXISTS, Integer.class, clean) > 0) {
			throw new IllegalArgumentException("A group named '" + clean + "' already exists");
		}
		jdbcTemplate.update(SoaCustomerQueryUtil.SOA_GROUP_INSERT, clean);
		audit("AGENT GROUP ADDED: " + clean);
	}

	public void deleteGroup(String groupId) {
		requireGroup(groupId);
		// members go with it (ON DELETE CASCADE)
		jdbcTemplate.update(SoaCustomerQueryUtil.SOA_GROUP_DELETE, parseId(groupId));
		audit("AGENT GROUP DELETED: " + groupId);
	}

	public void addMember(String groupId, String empId) {
		requireGroup(groupId);
		String emp = empId == null ? "" : empId.trim();
		if (jdbcTemplate.queryForObject(SoaCustomerQueryUtil.SOA_GROUP_IS_AGENT, Integer.class, emp) == 0) {
			throw new IllegalArgumentException("Not an agent: " + emp);
		}
		jdbcTemplate.update(SoaCustomerQueryUtil.SOA_GROUP_MEMBER_INSERT, parseId(groupId), emp, parseId(groupId), emp);
		audit("AGENT GROUP MEMBER ADDED: group " + groupId + ", " + emp);
	}

	public void removeMember(String groupId, String empId) {
		requireGroup(groupId);
		jdbcTemplate.update(SoaCustomerQueryUtil.SOA_GROUP_MEMBER_DELETE, parseId(groupId), empId == null ? "" : empId.trim());
		audit("AGENT GROUP MEMBER REMOVED: group " + groupId + ", " + empId);
	}

	private void requireGroup(String groupId) {
		if (!groupExists(groupId)) {
			throw new IllegalArgumentException("Unknown agent group: " + groupId);
		}
	}

	private Integer parseId(String groupId) {
		try {
			return groupId == null || groupId.trim().isEmpty() ? null : Integer.valueOf(groupId.trim());
		} catch (NumberFormatException e) {
			return null;
		}
	}

	private void audit(String action) {
		try {
			auditLogDao.auditLogForInsertList(new SOACustomerBean(), "F0024", "soa_agent_group", action);
		} catch (Exception e) {
			e.printStackTrace();   // the change is made; a failed audit write must not undo it
		}
	}
}
