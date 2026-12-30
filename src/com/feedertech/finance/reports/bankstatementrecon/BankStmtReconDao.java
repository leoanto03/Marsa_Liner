package com.feedertech.finance.reports.bankstatementrecon;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface BankStmtReconDao {

	List<Map<String, Object>> getBanks();

	/** Account heads kept in the currency. */
	List<String> getAccounts(String currency);

	/** The bank's account number from Cash and Bank, or null when the account head is unknown. */
	String getBankAccountNo(String bankAcct);

	void lockBank(String bankAcct);

	List<StatementLine> getLines(String bankAcct, String fromDate, String toDate);

	List<StatementLine> getLinesOfMatch(int matchId);

	StatementLine getLine(String bankAcct, int txnId);

	List<BookEntry> getBookEntries(String bankAcct, String fromDate, String toDate);

	BookEntry getBookEntry(String bankAcct, String voucherNo);

	/** Matches with a bank line or a voucher in the period, with their lines and vouchers. */
	List<ReconMatch> getMatches(String bankAcct, String fromDate, String toDate);

	void insertMatch(String bankAcct, String matchType, String userId, ReconMatch match);

	int deleteMatch(String bankAcct, int matchId);

	int insertUpload(String bankAcct, String fromDate, String toDate, StatementParser.Statement statement, BigDecimal debit,
			BigDecimal credit, String fileName, int linesAdded, String userId);

	void insertLines(int uploadId, String bankAcct, List<StatementLine> lines);

	List<Map<String, Object>> getUploads(String bankAcct);

	/** Matched lines of the upload, or null when the upload does not exist. */
	Integer getMatchedCount(String bankAcct, int uploadId);

	void deleteUpload(int uploadId);

	List<String> getGaps(String bankAcct, String fromDate, String toDate);
}
