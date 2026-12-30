package com.feedertech.finance.controlscreen.controltower;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface ControlTowerDAO {

	List<Map<String, Object>> wrongLines(String company, String fromDate, String toDate);

	List<Map<String, Object>> unbalancedVouchers(String company, String fromDate, String toDate);

	/** The vouchers that make up the company's Trial Balance difference in USD as at the date. */
	List<Map<String, Object>> trialBalance(String company, String toDate);

	List<Map<String, Object>> voucherDifferences(String company, String fromDate, String toDate);

	List<Map<String, Object>> voucherLines(String voucherNo);

	/** Null when the line does not exist. */
	Map<String, Object> line(long ledgerNo, String voucherNo, String accountHead, String company);

	void lockVoucher(String voucherNo);

	/** Both return the number of ledger lines changed. */
	int updateAed(BigDecimal debit, BigDecimal credit, long ledgerNo, String voucherNo, String accountHead, String company);

	int updateTc(BigDecimal debit, BigDecimal credit, long ledgerNo, String voucherNo, String accountHead, String company);

	void log(String batchId, String company, long ledgerNo, String voucherNo, String accountHead, String fixType,
			BigDecimal oldDebit, BigDecimal oldCredit, BigDecimal newDebit, BigDecimal newCredit, String oldValue,
			String newValue, String reason, String user);

	/** The lines of one voucher that differ in one field, with the voucher's values. */
	List<Map<String, Object>> voucherRows(String company, String fromDate, String toDate, String voucherNo, String field);

	/** The stored line, locked until the transaction ends; null when it does not exist. */
	Map<String, Object> ledgerLine(long ledgerNo, String voucherNo, String company);

	BigDecimal voucherBalance(String voucherNo);

	/** Null when the account is not in the account master. */
	String subGroup(String accountHead);

	int updateBc(BigDecimal debit, BigDecimal credit, long ledgerNo, String voucherNo, String accountHead, String company);

	/** For the fields that hold one value: ACC (account|sub group), SUB, CUR, RAT, DAT, NAR and PIN. */
	int updateValue(String type, String value, long ledgerNo, String voucherNo, String accountHead, String company);

	/** Every ledger line of the voucher as JSON, to put back with restoreLedger. */
	List<String> ledgerSnapshot(String voucherNo);

	/** Replaces whatever the ledger now holds for the voucher with the saved lines. */
	void restoreLedger(String voucherNo, List<String> lines);

	/** TC and AED debit and credit of one ledger line number of the voucher. */
	Map<String, Object> ledgerTotals(String voucherNo, long line);

	/** Null when the number belongs to no voucher. */
	String voucherKind(String voucherNo);

	/** Receipts and payments whose allocated invoices do not add up to the lines. */
	List<Map<String, Object>> allocationMismatches(String company, String fromDate, String toDate);

	/** Voucher number to kind, for the numbers that belong to a voucher. */
	Map<String, String> voucherKinds(Set<String> voucherNos);

	/** Voucher number to the currencies of its ledger lines. */
	Map<String, String> voucherCurrencies(Set<String> voucherNos);

	/** Lines with no supplier or in the wrong bank currency. */
	List<Map<String, Object>> partyLines(String company, String fromDate, String toDate);

	/** Null once the line has neither problem. */
	Map<String, Object> partyLine(long ledgerNo, String voucherNo, String accountHead, String company);

	List<Map<String, Object>> suppliers();

	void savepoint();

	/** Takes back everything since the savepoint, and nothing before it. */
	void rollbackToSavepoint();

	/** Voucher and ledger lines of the vouchers, side by side. */
	List<Map<String, Object>> voucherPairs(String company, String fromDate, String toDate, Set<String> vouchers);

	/** Empty when the account has none. */
	String accountCurrency(String accountHead);

	String closedUpTo(String company);

	/** The voucher's own columns as text, locked; empty when it has no such line. */
	List<Map<String, Object>> documentRows(ControlTowerDocument document, String[] columns, String voucherNo, long line);

	int updateDocument(ControlTowerDocument document, String[] columns, Object[] values, String voucherNo, long line);

	/** Null when that line's TC was not corrected on this screen. */
	Map<String, Object> screenTcFix(String voucherNo, long line, String company);

	List<Map<String, Object>> history(String company);

	List<Map<String, Object>> batchToUndo(String batchId, String company);

	void markUndone(String user, long fixId);
}
