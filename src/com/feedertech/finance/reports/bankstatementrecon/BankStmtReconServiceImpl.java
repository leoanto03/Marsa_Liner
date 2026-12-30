package com.feedertech.finance.reports.bankstatementrecon;

import java.io.InputStream;
import java.math.BigDecimal;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionTemplate;

@Service
public class BankStmtReconServiceImpl implements BankStmtReconService {

	@Autowired
	BankStmtReconDao dao;

	@Autowired
	PlatformTransactionManager transactionManager;

	private interface Work {
		String run();
	}

	/** Runs the work in one transaction, one user at a time per bank. */
	private String inTransaction(final String bankAcct, final Work work) {
		return new TransactionTemplate(transactionManager).execute(new TransactionCallback<String>() {
			@Override
			public String doInTransaction(TransactionStatus status) {
				dao.lockBank(bankAcct);
				return work.run();
			}
		});
	}

	@Override
	public List<Map<String, Object>> getBanks() {
		return dao.getBanks();
	}

	@Override
	public Map<String, Object> load(String bankAcct, String fromDate, String toDate, String currency) {
		// no bank = look at every bank; balances, gaps and uploads belong to one bank
		boolean oneBank = !bankAcct.isEmpty();
		if (oneBank) {
			requireBank(bankAcct);
		}
		requirePeriod(fromDate, toDate);

		List<StatementLine> lines = dao.getLines(bankAcct, fromDate, toDate);
		List<BookEntry> entries = dao.getBookEntries(bankAcct, fromDate, toDate);
		List<ReconMatch> matches = dao.getMatches(bankAcct, fromDate, toDate);
		if (!oneBank && !currency.isEmpty()) {
			// all banks of one currency, so that different currencies are not totalled together
			keepAccounts(dao.getAccounts(currency), lines, entries, matches);
		}
		List<StatementLine> bankOnly = new ArrayList<StatementLine>();
		List<BookEntry> bookOnly = new ArrayList<BookEntry>();
		for (StatementLine line : lines) {
			if (line.getMatchId() == null) {
				bankOnly.add(line);
			}
		}
		for (BookEntry entry : entries) {
			if (entry.getMatchId() == null) {
				bookOnly.add(entry);
			}
		}

		Map<String, Object> result = new HashMap<String, Object>();
		if (oneBank) {
			result.put("pairCount", markPairs(bankOnly, bookOnly));
		}
		result.put("success", true);
		result.put("matches", matches);
		result.put("bankOnly", bankOnly);
		result.put("bookOnly", bookOnly);
		result.put("lineCount", lines.size());
		result.put("entryCount", entries.size());
		if (oneBank) {
			result.put("gaps", dao.getGaps(bankAcct, fromDate, toDate));
			result.put("uploads", dao.getUploads(bankAcct));
		}
		return result;
	}

	private static void keepAccounts(List<String> accounts, List<StatementLine> lines, List<BookEntry> entries,
			List<ReconMatch> matches) {
		for (Iterator<StatementLine> i = lines.iterator(); i.hasNext();) {
			if (!accounts.contains(i.next().getBankAcct())) {
				i.remove();
			}
		}
		for (Iterator<BookEntry> i = entries.iterator(); i.hasNext();) {
			if (!accounts.contains(i.next().getBankAcct())) {
				i.remove();
			}
		}
		for (Iterator<ReconMatch> i = matches.iterator(); i.hasNext();) {
			if (!accounts.contains(i.next().getBankAcct())) {
				i.remove();
			}
		}
	}

	private static boolean isTicked(ReconMatch match, List<Integer> txnIds, List<String> voucherNos) {
		for (StatementLine line : match.getLines()) {
			if (!txnIds.contains(line.getTxnId())) {
				return false;
			}
		}
		for (BookEntry entry : match.getEntries()) {
			if (!voucherNos.contains(entry.getVoucherNo())) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Preview of Reconcile, nothing is saved: numbers the lines and vouchers that would match
	 * and moves them to the top of both lists in the same order.
	 */
	private int markPairs(List<StatementLine> lines, List<BookEntry> entries) {
		List<ReconMatch> pairs = ReconMatcher.match(lines, entries);
		Collections.sort(pairs, new Comparator<ReconMatch>() {
			@Override
			public int compare(ReconMatch a, ReconMatch b) {
				return a.getLines().get(0).getTxnDate().compareTo(b.getLines().get(0).getTxnDate());
			}
		});
		int no = 0;
		for (ReconMatch pair : pairs) {
			no++;
			for (StatementLine line : pair.getLines()) {
				line.setPairNo(no);
			}
			for (BookEntry entry : pair.getEntries()) {
				entry.setPairNo(no);
			}
		}
		// stable sort, so unmatched rows keep their order below the pairs
		Collections.sort(lines, new Comparator<StatementLine>() {
			@Override
			public int compare(StatementLine a, StatementLine b) {
				return Integer.compare(order(a.getPairNo()), order(b.getPairNo()));
			}
		});
		Collections.sort(entries, new Comparator<BookEntry>() {
			@Override
			public int compare(BookEntry a, BookEntry b) {
				return Integer.compare(order(a.getPairNo()), order(b.getPairNo()));
			}
		});
		return no;
	}

	private static int order(Integer pairNo) {
		return pairNo == null ? Integer.MAX_VALUE : pairNo;
	}

	@Override
	public String upload(final String bankAcct, final String fromDate, final String toDate, final String fileType,
			final String fileName, InputStream file, final String userId) {
		String accountNo = requireBank(bankAcct);
		requirePeriod(fromDate, toDate);
		boolean pdf = requireFileType(fileType, fileName);
		final StatementParser.Statement statement = pdf ? new PdfStatementParser().parse(file)
				: new StatementParser().parse(file);
		if (statement.getAccountNumber() != null && !accountNo.trim().isEmpty()
				&& !statement.getAccountNumber().equals(accountNo.trim())) {
			throw new ReconException("This statement is for account " + statement.getAccountNumber()
					+ ", but the selected bank's account number is " + accountNo.trim() + ".");
		}
		int inPeriod = 0;
		for (StatementLine line : statement.getLines()) {
			if (line.getTxnDate().compareTo(fromDate) >= 0 && line.getTxnDate().compareTo(toDate) <= 0) {
				inPeriod++;
			}
		}
		if (inPeriod == 0) {
			throw new ReconException("No line of this file falls between the From and To dates selected.");
		}
		final int outside = statement.getLines().size() - inPeriod;

		return inTransaction(bankAcct, new Work() {
			@Override
			public String run() {
				return save(bankAcct, fileName, statement, outside, userId);
			}
		});
	}

	/** The file must be of the type chosen on the screen. Returns true for PDF. */
	private boolean requireFileType(String fileType, String fileName) {
		boolean pdf = "PDF".equals(fileType);
		if (!pdf && !"EXCEL".equals(fileType)) {
			throw new ReconException("Choose the file type, Excel or PDF.");
		}
		String name = fileName == null ? "" : fileName.toLowerCase();
		if (!name.matches(pdf ? ".*\\.pdf$" : ".*\\.xlsx?$")) {
			throw new ReconException("File type " + (pdf ? "PDF" : "Excel") + " is selected, but \"" + fileName
					+ "\" is not " + (pdf ? "a .pdf" : "an .xls or .xlsx") + " file.");
		}
		return pdf;
	}

	/** Saves the lines of the file that are not stored yet. */
	private String save(String bankAcct, String fileName, StatementParser.Statement statement, int outside, String userId) {
		List<StatementLine> lines = statement.getLines();
		String first = lines.get(0).getTxnDate();
		String last = lines.get(lines.size() - 1).getTxnDate();

		// Counted, not just looked up: two lines can be alike even in their balance
		// (a payment, its reversal and the payment again).
		Map<String, Integer> stored = new HashMap<String, Integer>();
		for (StatementLine line : dao.getLines(bankAcct, first, last)) {
			String key = key(line);
			stored.put(key, stored.containsKey(key) ? stored.get(key) + 1 : 1);
		}
		List<StatementLine> added = new ArrayList<StatementLine>();
		BigDecimal debit = BigDecimal.ZERO;
		BigDecimal credit = BigDecimal.ZERO;
		for (StatementLine line : lines) {
			debit = debit.add(line.getDebit());
			credit = credit.add(line.getCredit());
			String key = key(line);
			Integer count = stored.get(key);
			if (count != null && count > 0) {
				stored.put(key, count - 1);
			} else {
				added.add(line);
			}
		}
		if (added.isEmpty()) {
			return "All " + lines.size() + " lines of this file were already uploaded. Nothing was added.";
		}
		int uploadId = dao.insertUpload(bankAcct, first, last, statement, debit, credit, fileName, added.size(), userId);
		dao.insertLines(uploadId, bankAcct, added);

		StringBuilder message = new StringBuilder(added.size() + " new lines uploaded");
		if (added.size() < lines.size()) {
			message.append(", ").append(lines.size() - added.size()).append(" already uploaded and skipped");
		}
		message.append('.');
		if (outside > 0) {
			message.append(' ').append(outside).append(" lines of the file are outside the selected dates; change the dates to see them.");
		}
		return message.toString();
	}

	private String key(StatementLine line) {
		return line.getTxnDate() + '|' + line.getDebit().stripTrailingZeros().toPlainString() + '|'
				+ line.getCredit().stripTrailingZeros().toPlainString() + '|'
				+ line.getRunningBalance().stripTrailingZeros().toPlainString();
	}

	@Override
	public String reconcile(final String bankAcct, final String fromDate, final String toDate, final List<Integer> txnIds,
			final List<String> voucherNos, final String userId) {
		requireBank(bankAcct);
		requirePeriod(fromDate, toDate);
		return inTransaction(bankAcct, new Work() {
			@Override
			public String run() {
				List<StatementLine> lines = new ArrayList<StatementLine>();
				for (StatementLine line : dao.getLines(bankAcct, fromDate, toDate)) {
					if (line.getMatchId() == null) {
						lines.add(line);
					}
				}
				if (lines.isEmpty()) {
					throw new ReconException("There are no unreconciled bank lines in this period. Upload the statement first.");
				}
				List<BookEntry> entries = new ArrayList<BookEntry>();
				for (BookEntry entry : dao.getBookEntries(bankAcct, fromDate, toDate)) {
					if (entry.getMatchId() == null) {
						entries.add(entry);
					}
				}
				List<ReconMatch> matches = ReconMatcher.match(lines, entries);
				int matched = 0;
				for (ReconMatch match : matches) {
					// only the pairs the user left ticked
					if (isTicked(match, txnIds, voucherNos)) {
						dao.insertMatch(bankAcct, "AUTO", userId, match);
						matched += match.getLines().size();
					}
				}
				return matched + " of " + lines.size() + " bank lines reconciled.";
			}
		});
	}

	@Override
	public String manualMatch(final String bankAcct, final List<Integer> txnIds, final List<String> voucherNos,
			final String userId) {
		requireBank(bankAcct);
		if (txnIds == null || txnIds.isEmpty() || voucherNos == null || voucherNos.isEmpty()) {
			throw new ReconException("Tick at least one bank line and one book entry.");
		}
		return inTransaction(bankAcct, new Work() {
			@Override
			public String run() {
				ReconMatch match = new ReconMatch();
				Boolean moneyOut = null;
				BigDecimal bankTotal = BigDecimal.ZERO;
				BigDecimal bookTotal = BigDecimal.ZERO;
				for (Integer txnId : new LinkedHashSet<Integer>(txnIds)) {
					StatementLine line = dao.getLine(bankAcct, txnId);
					if (line == null || line.getMatchId() != null) {
						throw new ReconException("A selected bank line is already reconciled or was removed. Please reload.");
					}
					moneyOut = sameSide(moneyOut, line.isMoneyOut());
					bankTotal = bankTotal.add(line.getAmount());
					match.getLines().add(line);
				}
				for (String voucherNo : new LinkedHashSet<String>(voucherNos)) {
					BookEntry entry = dao.getBookEntry(bankAcct, voucherNo);
					if (entry == null || entry.getMatchId() != null || entry.isReversed()) {
						throw new ReconException(voucherNo + " is already reconciled, reversed or not on this bank. Please reload.");
					}
					moneyOut = sameSide(moneyOut, entry.isMoneyOut());
					bookTotal = bookTotal.add(entry.getAmount());
					match.getEntries().add(entry);
				}
				if (bankTotal.compareTo(bookTotal) != 0) {
					throw new ReconException("The totals differ: bank " + bankTotal.toPlainString() + ", book "
							+ bookTotal.toPlainString() + ".");
				}
				dao.insertMatch(bankAcct, "MANUAL", userId, match);
				return "Matched.";
			}
		});
	}

	private Boolean sameSide(Boolean moneyOut, boolean next) {
		if (moneyOut != null && moneyOut != next) {
			throw new ReconException("Bank debits go with payments (CBP) and bank credits with receipts (CBR). "
					+ "Do not mix the two in one match.");
		}
		return next;
	}

	@Override
	public String unmatch(final String bankAcct, final int matchId) {
		return inTransaction(bankAcct, new Work() {
			@Override
			public String run() {
				if (dao.deleteMatch(bankAcct, matchId) == 0) {
					throw new ReconException("This match was already removed. Please reload.");
				}
				return "Match removed.";
			}
		});
	}

	@Override
	public String deleteUpload(final String bankAcct, final int uploadId) {
		return inTransaction(bankAcct, new Work() {
			@Override
			public String run() {
				Integer matched = dao.getMatchedCount(bankAcct, uploadId);
				if (matched == null) {
					throw new ReconException("This upload was already removed. Please reload.");
				}
				if (matched > 0) {
					throw new ReconException(matched + " lines of this upload are reconciled. Undo those matches first.");
				}
				dao.deleteUpload(uploadId);
				return "Upload removed.";
			}
		});
	}

	/** Returns the bank's account number. */
	private String requireBank(String bankAcct) {
		String accountNo = bankAcct == null || bankAcct.trim().isEmpty() ? null : dao.getBankAccountNo(bankAcct);
		if (accountNo == null) {
			throw new ReconException("Please select the bank.");
		}
		return accountNo;
	}

	private void requirePeriod(String fromDate, String toDate) {
		if (!isDate(fromDate) || !isDate(toDate)) {
			throw new ReconException("Please enter the From and To dates.");
		}
		if (fromDate.compareTo(toDate) > 0) {
			throw new ReconException("The From date is after the To date.");
		}
	}

	private boolean isDate(String value) {
		if (value == null || !value.matches("\\d{4}-\\d{2}-\\d{2}")) {
			return false;
		}
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
		format.setLenient(false);
		return format.parse(value, new ParsePosition(0)) != null;
	}

	static Map<String, Object> result(boolean success, String message) {
		Map<String, Object> result = new LinkedHashMap<String, Object>();
		result.put("success", success);
		result.put("message", message);
		return result;
	}
}
