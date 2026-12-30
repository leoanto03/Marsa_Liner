package com.feedertech.finance.controlscreen.controltower;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ControlTowerDAOImpl implements ControlTowerDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<Map<String, Object>> wrongLines(String company, String fromDate, String toDate) {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.WRONG_LINES, company, fromDate, toDate);
	}

	@Override
	public List<Map<String, Object>> unbalancedVouchers(String company, String fromDate, String toDate) {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.UNBALANCED_VOUCHERS, company, fromDate, toDate);
	}

	@Override
	public List<Map<String, Object>> trialBalance(String company, String toDate) {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.TRIAL_BALANCE, company, toDate, company, company, toDate,
				company);
	}

	@Override
	public List<Map<String, Object>> voucherDifferences(String company, String fromDate, String toDate) {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.VOUCHER_VS_LEDGER, company, fromDate, toDate, company, fromDate,
				toDate);
	}

	@Override
	public List<Map<String, Object>> voucherLines(String voucherNo) {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.VOUCHER_LINES, voucherNo);
	}

	@Override
	public Map<String, Object> line(long ledgerNo, String voucherNo, String accountHead, String company) {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ControlTowerQueryUtil.ONE_LINE, ledgerNo, voucherNo,
				accountHead, company);
		return rows.size() == 1 ? rows.get(0) : null;
	}

	@Override
	public void lockVoucher(String voucherNo) {
		jdbcTemplate.queryForList(ControlTowerQueryUtil.LOCK_VOUCHER, voucherNo);
	}

	@Override
	public int updateAed(BigDecimal debit, BigDecimal credit, long ledgerNo, String voucherNo, String accountHead,
			String company) {
		return jdbcTemplate.update(ControlTowerQueryUtil.UPDATE_AED, debit, credit, ledgerNo, voucherNo, accountHead,
				company);
	}

	@Override
	public int updateTc(BigDecimal debit, BigDecimal credit, long ledgerNo, String voucherNo, String accountHead,
			String company) {
		return jdbcTemplate.update(ControlTowerQueryUtil.UPDATE_TC, debit, credit, ledgerNo, voucherNo, accountHead,
				company);
	}

	@Override
	public void log(String batchId, String company, long ledgerNo, String voucherNo, String accountHead, String fixType,
			BigDecimal oldDebit, BigDecimal oldCredit, BigDecimal newDebit, BigDecimal newCredit, String oldValue,
			String newValue, String reason, String user) {
		jdbcTemplate.update(ControlTowerQueryUtil.INSERT_LOG, batchId, company, ledgerNo, voucherNo, accountHead,
				fixType, oldDebit, oldCredit, newDebit, newCredit, oldValue, newValue, reason, user);
	}

	@Override
	public List<Map<String, Object>> voucherRows(String company, String fromDate, String toDate, String voucherNo,
			String field) {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.VOUCHER_ROWS, company, fromDate, toDate, company,
				fromDate, toDate, voucherNo, field);
	}

	@Override
	public Map<String, Object> ledgerLine(long ledgerNo, String voucherNo, String company) {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ControlTowerQueryUtil.LEDGER_LINE, ledgerNo,
				voucherNo, company);
		return rows.size() == 1 ? rows.get(0) : null;
	}

	@Override
	public BigDecimal voucherBalance(String voucherNo) {
		return jdbcTemplate.queryForObject(ControlTowerQueryUtil.VOUCHER_BALANCE, BigDecimal.class, voucherNo);
	}

	@Override
	public String subGroup(String accountHead) {
		List<String> found = jdbcTemplate.queryForList(ControlTowerQueryUtil.SUB_GROUP, String.class, accountHead);
		return found.isEmpty() ? null : found.get(0);
	}

	@Override
	public int updateBc(BigDecimal debit, BigDecimal credit, long ledgerNo, String voucherNo, String accountHead,
			String company) {
		return jdbcTemplate.update(ControlTowerQueryUtil.UPDATE_BC, debit, credit, ledgerNo, voucherNo, accountHead,
				company);
	}

	@Override
	public int updateValue(String type, String value, long ledgerNo, String voucherNo, String accountHead,
			String company) {
		if ("ACC".equals(type)) {
			int bar = value.indexOf('|');
			String subGroup = value.substring(bar + 1);
			return jdbcTemplate.update(ControlTowerQueryUtil.UPDATE_ACCOUNT, value.substring(0, bar),
					subGroup.isEmpty() ? null : subGroup, ledgerNo, voucherNo, accountHead, company);
		}
		String sql;
		switch (type) {
		case "SUB":
			sql = ControlTowerQueryUtil.UPDATE_SUB_ACCOUNT;
			break;
		case "CUR":
			sql = ControlTowerQueryUtil.UPDATE_CURRENCY;
			break;
		case "RAT":
			sql = ControlTowerQueryUtil.UPDATE_RATE;
			break;
		case "DAT":
			sql = ControlTowerQueryUtil.UPDATE_DATE;
			break;
		case "NAR":
			sql = ControlTowerQueryUtil.UPDATE_NARRATION;
			break;
		case "PIN":
			sql = ControlTowerQueryUtil.UPDATE_SUPPLIER_INV;
			break;
		default:
			throw new IllegalArgumentException(type);
		}
		return jdbcTemplate.update(sql, value, ledgerNo, voucherNo, accountHead, company);
	}

	@Override
	public List<String> ledgerSnapshot(String voucherNo) {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.LEDGER_SNAPSHOT, String.class, voucherNo);
	}

	@Override
	public void restoreLedger(String voucherNo, List<String> lines) {
		jdbcTemplate.update(ControlTowerQueryUtil.LEDGER_DELETE, voucherNo);
		for (String line : lines) {
			jdbcTemplate.update(ControlTowerQueryUtil.LEDGER_INSERT, line);
		}
	}

	@Override
	public Map<String, Object> ledgerTotals(String voucherNo, long line) {
		return jdbcTemplate.queryForMap(ControlTowerQueryUtil.LEDGER_TOTALS, voucherNo, line);
	}

	@Override
	public List<Map<String, Object>> allocationMismatches(String company, String fromDate, String toDate) {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.ALLOCATION_MISMATCH, company, fromDate, toDate);
	}

	@Override
	public String voucherKind(String voucherNo) {
		List<String> found = jdbcTemplate.queryForList(ControlTowerQueryUtil.VOUCHER_KIND, String.class, voucherNo);
		return found.isEmpty() ? null : found.get(0);
	}

	@Override
	public List<Map<String, Object>> partyLines(String company, String fromDate, String toDate) {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.PARTY_LINES, company, fromDate, toDate);
	}

	@Override
	public Map<String, Object> partyLine(long ledgerNo, String voucherNo, String accountHead, String company) {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ControlTowerQueryUtil.PARTY_LINE, company, ledgerNo,
				voucherNo, accountHead);
		return rows.size() == 1 ? rows.get(0) : null;
	}

	@Override
	public List<Map<String, Object>> voucherPairs(String company, String fromDate, String toDate, Set<String> vouchers) {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.VOUCHER_PAIRS, company, fromDate, toDate,
				String.join("|", vouchers), company, fromDate, toDate);
	}

	@Override
	public String accountCurrency(String accountHead) {
		List<String> found = jdbcTemplate.queryForList(ControlTowerQueryUtil.ACCOUNT_CURRENCY, String.class, accountHead);
		return found.isEmpty() ? "" : found.get(0);
	}

	@Override
	public void savepoint() {
		jdbcTemplate.execute(ControlTowerQueryUtil.SAVEPOINT);
	}

	@Override
	public void rollbackToSavepoint() {
		jdbcTemplate.execute(ControlTowerQueryUtil.ROLLBACK_TO_SAVEPOINT);
	}

	@Override
	public List<Map<String, Object>> suppliers() {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.SUPPLIERS);
	}

	@Override
	public String closedUpTo(String company) {
		return jdbcTemplate.queryForObject(ControlTowerQueryUtil.CLOSED_UP_TO, String.class, company);
	}

	@Override
	public Map<String, String> voucherKinds(Set<String> voucherNos) {
		return byVoucher(ControlTowerQueryUtil.VOUCHER_KINDS, voucherNos, "kind");
	}

	@Override
	public Map<String, String> voucherCurrencies(Set<String> voucherNos) {
		return byVoucher(ControlTowerQueryUtil.VOUCHER_CURRENCIES, voucherNos, "currencies");
	}

	/** Voucher number to one column of a query that takes the list of numbers. */
	private Map<String, String> byVoucher(String sql, Set<String> voucherNos, String column) {
		Map<String, String> found = new HashMap<>();
		if (voucherNos.isEmpty()) {
			return found;
		}
		for (Map<String, Object> row : new NamedParameterJdbcTemplate(jdbcTemplate)
				.queryForList(sql, Collections.singletonMap("vouchers", voucherNos))) {
			found.put((String) row.get("no"), (String) row.get(column));
		}
		return found;
	}

	@Override
	public List<Map<String, Object>> documentRows(ControlTowerDocument document, String[] columns, String voucherNo,
			long line) {
		return jdbcTemplate.queryForList(document.select(columns), document.lineColumn == null
				? new Object[] { voucherNo } : new Object[] { voucherNo, line });
	}

	@Override
	public int updateDocument(ControlTowerDocument document, String[] columns, Object[] values, String voucherNo,
			long line) {
		List<Object> arguments = new ArrayList<Object>(Arrays.asList(values));
		arguments.add(voucherNo);
		if (document.lineColumn != null) {
			arguments.add(line);
		}
		return jdbcTemplate.update(document.update(columns), arguments.toArray());
	}

	@Override
	public Map<String, Object> screenTcFix(String voucherNo, long line, String company) {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ControlTowerQueryUtil.SCREEN_TC_FIX, voucherNo, line,
				company);
		return rows.isEmpty() ? null : rows.get(0);
	}

	@Override
	public List<Map<String, Object>> history(String company) {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.HISTORY, company);
	}

	@Override
	public List<Map<String, Object>> batchToUndo(String batchId, String company) {
		return jdbcTemplate.queryForList(ControlTowerQueryUtil.BATCH_TO_UNDO, batchId, company);
	}

	@Override
	public void markUndone(String user, long fixId) {
		jdbcTemplate.update(ControlTowerQueryUtil.MARK_UNDONE, user, fixId);
	}
}
