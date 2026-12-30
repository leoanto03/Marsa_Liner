package com.feedertech.finance.invoice.expresssync;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;

/** Reads the one invoice being synced (and its credit notes) from Ocean, and keeps the Ocean side request log. */
@Repository
public class ExpressSyncOceanDAO {

	private static final Logger LOGGER = LoggerFactory.getLogger(ExpressSyncOceanDAO.class);

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	Map<String, Object> invoice(String invoiceNo) throws CustomException {
		List<Map<String, Object>> rows = list(ExpressSyncQueryUtil.INVOICE_HDR, byInvoice(invoiceNo));
		return rows.isEmpty() ? null : rows.get(0);
	}

	List<Map<String, Object>> invoiceLines(String invoiceNo) throws CustomException {
		return list(ExpressSyncQueryUtil.INVOICE_DTL, byInvoice(invoiceNo));
	}

	List<Map<String, Object>> containerLines(String invoiceNo) throws CustomException {
		return list(ExpressSyncQueryUtil.CONTAINER_LINES, byInvoice(invoiceNo));
	}

	List<Map<String, Object>> blLines(String invoiceNo) throws CustomException {
		return list(ExpressSyncQueryUtil.BL_LINES, byInvoice(invoiceNo));
	}

	List<Map<String, Object>> ledger(String invoiceNo) throws CustomException {
		return list(ExpressSyncQueryUtil.LEDGER, byInvoice(invoiceNo));
	}

	List<Map<String, Object>> creditNotes(String invoiceNo) throws CustomException {
		return list(ExpressSyncQueryUtil.CREDIT_NOTES, byInvoice(invoiceNo));
	}

	List<Map<String, Object>> creditNoteLines(String creditNoteNo) throws CustomException {
		return list(ExpressSyncQueryUtil.CREDIT_NOTE_LINES, new MapSqlParameterSource("creditNoteNo", creditNoteNo));
	}

	/** The single invoice a credit note was raised against (from its approval copy), or null. Used by ExpressAutoSync. */
	String creditNoteInvoice(String creditNoteNo) throws CustomException {
		return value("select creditnote_invoice_no from creditnote_temp_hdr where creditnote_no = :creditNoteNo",
				new MapSqlParameterSource("creditNoteNo", creditNoteNo), String.class);
	}

	String agentGroupName(int groupId) throws CustomException {
		return value(ExpressSyncQueryUtil.AGENT_GROUP_NAME, new MapSqlParameterSource("groupId", groupId), String.class);
	}

	boolean inAgentGroup(int groupId, String empId) throws CustomException {
		Integer n = value(ExpressSyncQueryUtil.IN_AGENT_GROUP, new MapSqlParameterSource("groupId", groupId).addValue("empId", empId), Integer.class);
		return n != null && n > 0;
	}

	String agentGroupsOf(String empId) throws CustomException {
		return value(ExpressSyncQueryUtil.AGENT_GROUPS_OF, new MapSqlParameterSource("empId", empId), String.class);
	}

	String employeeName(String empId) throws CustomException {
		return value(ExpressSyncQueryUtil.EMPLOYEE_NAME, new MapSqlParameterSource("empId", empId), String.class);
	}

	String databaseName() throws CustomException {
		return value(ExpressSyncQueryUtil.SOURCE_DB, new MapSqlParameterSource(), String.class);
	}

	/**
	 * The Ocean record of a check or sync. A failure to write it is only logged: it must never undo or hide a document that
	 * Express has already saved (Express keeps its own attempt log as well).
	 */
	void log(String invoiceNo, String action, String docType, String docNo, String status, String expressNo, String message,
			String userId, String userName, String sourceDb, String targetDb, Timestamp startedAt) {
		try {
			MapSqlParameterSource p = new MapSqlParameterSource();
			p.addValue("invoiceNo", invoiceNo).addValue("action", action).addValue("docType", docType).addValue("docNo", docNo);
			p.addValue("status", status).addValue("expressNo", expressNo).addValue("message", message);
			p.addValue("userId", userId).addValue("userName", userName).addValue("sourceDb", sourceDb).addValue("targetDb", targetDb);
			p.addValue("startedAt", startedAt).addValue("finishedAt", new Timestamp(System.currentTimeMillis()));
			namedParameterJdbcTemplate.update(ExpressSyncQueryUtil.INSERT_LOG, p);
		} catch (DataAccessException e) {
			LOGGER.warn("Express sync log not written for {} {}: {}", docType, docNo, e.getMostSpecificCause().getMessage());
		}
	}

	private static MapSqlParameterSource byInvoice(String invoiceNo) {
		return new MapSqlParameterSource("invoiceNo", invoiceNo);
	}

	private List<Map<String, Object>> list(String sql, MapSqlParameterSource params) throws CustomException {
		try {
			return namedParameterJdbcTemplate.queryForList(sql, params);
		} catch (DataAccessException e) {
			throw failed(e);
		}
	}

	private <T> T value(String sql, MapSqlParameterSource params, Class<T> type) throws CustomException {
		try {
			List<T> rows = namedParameterJdbcTemplate.queryForList(sql, params, type);
			return rows.isEmpty() ? null : rows.get(0);
		} catch (DataAccessException e) {
			throw failed(e);
		}
	}

	private static CustomException failed(DataAccessException e) {
		LOGGER.error("Express sync: Ocean query failed", e);
		return new CustomException("Ocean database error: " + e.getMostSpecificCause().getMessage());
	}
}
