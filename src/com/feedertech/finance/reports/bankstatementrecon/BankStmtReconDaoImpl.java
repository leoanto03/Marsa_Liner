package com.feedertech.finance.reports.bankstatementrecon;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Repository;

@Repository
public class BankStmtReconDaoImpl implements BankStmtReconDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<Map<String, Object>> getBanks() {
		return jdbcTemplate.queryForList(BankStmtReconQueryUtil.GET_BANKS);
	}

	@Override
	public List<String> getAccounts(String currency) {
		return jdbcTemplate.queryForList(BankStmtReconQueryUtil.GET_CURRENCY_ACCOUNTS, String.class, currency);
	}

	@Override
	public String getBankAccountNo(String bankAcct) {
		List<String> numbers = jdbcTemplate.queryForList(BankStmtReconQueryUtil.GET_BANK_ACCOUNT_NO, String.class, bankAcct);
		return numbers.isEmpty() ? null : numbers.get(0);
	}

	@Override
	public void lockBank(String bankAcct) {
		jdbcTemplate.query(BankStmtReconQueryUtil.LOCK_BANK, new Object[] { bankAcct }, new RowCallbackHandler() {
			@Override
			public void processRow(ResultSet rs) throws SQLException {
				// only the lock is wanted
			}
		});
	}

	@Override
	public List<StatementLine> getLines(String bankAcct, String fromDate, String toDate) {
		return queryLines(BankStmtReconQueryUtil.GET_TXNS, bankAcct, bankAcct, fromDate, toDate);
	}

	@Override
	public List<StatementLine> getLinesOfMatch(int matchId) {
		return queryLines(BankStmtReconQueryUtil.GET_TXNS_BY_MATCH, matchId);
	}

	@Override
	public StatementLine getLine(String bankAcct, int txnId) {
		List<StatementLine> lines = queryLines(BankStmtReconQueryUtil.GET_TXN, bankAcct, txnId);
		return lines.isEmpty() ? null : lines.get(0);
	}

	private List<StatementLine> queryLines(String sql, Object... args) {
		return jdbcTemplate.query(sql, args, new BeanPropertyRowMapper<StatementLine>(StatementLine.class));
	}

	@Override
	public List<BookEntry> getBookEntries(String bankAcct, String fromDate, String toDate) {
		return jdbcTemplate.query(BankStmtReconQueryUtil.GET_BOOK_ENTRIES, new Object[] { bankAcct, bankAcct, fromDate, toDate },
				new BeanPropertyRowMapper<BookEntry>(BookEntry.class));
	}

	@Override
	public BookEntry getBookEntry(String bankAcct, String voucherNo) {
		List<BookEntry> entries = jdbcTemplate.query(BankStmtReconQueryUtil.GET_BOOK_ENTRY, new Object[] { bankAcct, voucherNo },
				new BeanPropertyRowMapper<BookEntry>(BookEntry.class));
		return entries.isEmpty() ? null : entries.get(0);
	}

	@Override
	public List<ReconMatch> getMatches(String bankAcct, String fromDate, String toDate) {
		List<ReconMatch> matches = new ArrayList<ReconMatch>();
		List<Integer> ids = jdbcTemplate.queryForList(BankStmtReconQueryUtil.GET_MATCH_IDS, Integer.class, bankAcct, bankAcct,
				fromDate, toDate, bankAcct, bankAcct, fromDate, toDate);
		for (Integer id : ids) {
			final ReconMatch match = new ReconMatch();
			match.setMatchId(id);
			jdbcTemplate.query(BankStmtReconQueryUtil.GET_MATCH, new Object[] { id }, new RowCallbackHandler() {
				@Override
				public void processRow(ResultSet rs) throws SQLException {
					match.setBankAcct(rs.getString("bank_acct"));
					match.setMatchType(rs.getString("match_type"));
					match.setMatchedBy(rs.getString("matched_by"));
					match.setMatchedDate(rs.getString("matched_date"));
				}
			});
			match.getLines().addAll(getLinesOfMatch(id));
			addVouchers(match);
			matches.add(match);
		}
		return matches;
	}

	private void addVouchers(final ReconMatch match) {
		final BeanPropertyRowMapper<BookEntry> mapper = new BeanPropertyRowMapper<BookEntry>(BookEntry.class);
		jdbcTemplate.query(BankStmtReconQueryUtil.GET_MATCH_VOUCHERS, new Object[] { match.getMatchId() }, new RowCallbackHandler() {
			@Override
			public void processRow(ResultSet rs) throws SQLException {
				BookEntry entry = mapper.mapRow(rs, 0);
				match.getEntries().add(entry);
				String problem = null;
				if (rs.getBoolean("missing")) {
					problem = " no longer exists";
				} else if (entry.isReversed()) {
					problem = " was reversed";
				} else if (rs.getBoolean("moved")) {
					problem = " was moved to another bank account";
				} else if (entry.getAmount().compareTo(rs.getBigDecimal("matched_amount")) != 0) {
					problem = " changed its amount";
				}
				if (problem != null) {
					match.setWarning(entry.getVoucherNo() + problem + " after it was matched. Undo this match and reconcile again.");
				}
			}
		});
	}

	@Override
	public void insertMatch(String bankAcct, String matchType, String userId, ReconMatch match) {
		int matchId = jdbcTemplate.queryForObject(BankStmtReconQueryUtil.NEXT_MATCH_ID, Integer.class);
		jdbcTemplate.update(BankStmtReconQueryUtil.INSERT_MATCH, matchId, bankAcct, matchType, userId);
		for (StatementLine line : match.getLines()) {
			jdbcTemplate.update(BankStmtReconQueryUtil.INSERT_TXN_ITEM, matchId, line.getTxnId(), line.getAmount());
		}
		for (BookEntry entry : match.getEntries()) {
			jdbcTemplate.update(BankStmtReconQueryUtil.INSERT_VOUCHER_ITEM, matchId, entry.getVoucherNo(), entry.getVoucherType(),
					entry.getAmount());
		}
	}

	@Override
	public int deleteMatch(String bankAcct, int matchId) {
		return jdbcTemplate.update(BankStmtReconQueryUtil.DELETE_MATCH, matchId, bankAcct);
	}

	@Override
	public int insertUpload(String bankAcct, String fromDate, String toDate, StatementParser.Statement statement,
			BigDecimal debit, BigDecimal credit, String fileName, int linesAdded, String userId) {
		return jdbcTemplate.queryForObject(BankStmtReconQueryUtil.INSERT_UPLOAD, Integer.class, bankAcct, fromDate, toDate,
				debit, credit, fileName,
				statement.getLines().size(), linesAdded, userId);
	}

	@Override
	public void insertLines(int uploadId, String bankAcct, List<StatementLine> lines) {
		for (StatementLine line : lines) {
			jdbcTemplate.update(BankStmtReconQueryUtil.INSERT_TXN, uploadId, bankAcct, line.getTxnDate(), line.getValueDate(),
					line.getNarration(), line.getDebit(), line.getCredit(), line.getRunningBalance(), line.getSeq());
		}
	}

	@Override
	public List<Map<String, Object>> getUploads(String bankAcct) {
		return jdbcTemplate.queryForList(BankStmtReconQueryUtil.GET_UPLOADS, bankAcct);
	}

	@Override
	public Integer getMatchedCount(String bankAcct, int uploadId) {
		List<Integer> counts = jdbcTemplate.queryForList(BankStmtReconQueryUtil.GET_UPLOAD_MATCHED_COUNT, Integer.class,
				uploadId, bankAcct);
		return counts.isEmpty() ? null : counts.get(0);
	}

	@Override
	public void deleteUpload(int uploadId) {
		jdbcTemplate.update(BankStmtReconQueryUtil.DELETE_UPLOAD_TXNS, uploadId);
		jdbcTemplate.update(BankStmtReconQueryUtil.DELETE_UPLOAD, uploadId);
	}

	@Override
	public List<String> getGaps(String bankAcct, String fromDate, String toDate) {
		return jdbcTemplate.queryForList(BankStmtReconQueryUtil.GET_GAPS, String.class, bankAcct, fromDate, toDate);
	}
}
