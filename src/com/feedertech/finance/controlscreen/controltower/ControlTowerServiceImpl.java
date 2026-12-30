package com.feedertech.finance.controlscreen.controltower;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.TreeSet;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Comparator;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Every fix works out the right figure again on the server and records the old and new values so that it can be
 * undone. TC and AED fixes change the ledger line and the voucher it was posted from; "use voucher value"
 * changes the ledger only, because the voucher already holds the value.
 */
@Service
public class ControlTowerServiceImpl implements ControlTowerService {

	static final String AED = "AED";
	static final String TC = "TC";
	/** A voucher's exchange rate, logged beside the ledger's "RAT". */
	private static final String VOUCHER_RATE = "VRT";
	/** The voucher columns changed with a supplier or bank currency fix. */
	private static final String VOUCHER_COLUMNS = "VCH";
	private static final List<String> TEXT_COLUMNS = Arrays.asList("sub_account_code", "sub_acct_code", "supplier",
			"sub_group_code", "journal_currency", "currency", "creditnote_currency", "debitnote_currency",
			"pur_creditnote_currency", "journal_account_head", "acct_head", "bank_acct", "particulars", "act_name",
			"main_account_code", "creditnote_account_head", "debitnote_account_head", "main_acct_head_code",
			"pur_creditnote_acct_head", "acct_code", "journal_narration", "narration", "partyinvoice_no");

	private static final BigDecimal ONE = BigDecimal.ONE;
	private static final BigDecimal AED_RATE = new BigDecimal("3.6725");

	/** The differences whose voucher value can be copied into the ledger, and their code in the fix log. */
	private static final Map<String, String> FIELDS = new HashMap<>();
	static {
		FIELDS.put("TC amount", TC);
		FIELDS.put("USD amount", "BC");
		FIELDS.put("AED amount", AED);
		FIELDS.put("Account", "ACC");
		FIELDS.put("Sub account", "SUB");
		FIELDS.put("Currency", "CUR");
		FIELDS.put("Exchange rate", "RAT");
		FIELDS.put("Date", "DAT");
		FIELDS.put("Narration", "NAR");
		FIELDS.put("Supplier invoice no", "PIN");
	}

	@Autowired
	ControlTowerDAO controlTowerDAO;

	@Override
	public Map<String, Object> scan(String company, ControlTowerBean request) {
		Map<String, Object> found = new LinkedHashMap<>();
		List<Map<String, Object>> trialBalance = controlTowerDAO.trialBalance(company, request.getToDate());
		List<Map<String, Object>> lines = controlTowerDAO.wrongLines(company, request.getFromDate(), request.getToDate());
		List<Map<String, Object>> vouchers = controlTowerDAO.unbalancedVouchers(company, request.getFromDate(), request.getToDate());
		List<Map<String, Object>> differences = controlTowerDAO.voucherDifferences(company, request.getFromDate(), request.getToDate());
		List<Map<String, Object>> allocations = controlTowerDAO.allocationMismatches(company, request.getFromDate(), request.getToDate());
		List<Map<String, Object>> party = controlTowerDAO.partyLines(company, request.getFromDate(), request.getToDate());
		addKinds(trialBalance, lines, vouchers, differences, allocations, party);
		addChoices(differences);
		found.put("trialBalance", trialBalance);
		found.put("lines", lines);
		found.put("vouchers", vouchers);
		found.put("allocations", allocations);
		found.put("differences", differences);
		found.put("party", party);
		found.put("closedUpTo", controlTowerDAO.closedUpTo(company));
		return found;
	}

	@Override
	public List<Map<String, Object>> voucherLines(String company, String voucherNo) {
		List<Map<String, Object>> lines = controlTowerDAO.voucherLines(voucherNo);
		for (Map<String, Object> line : lines) {
			if (company.equals(line.get("company_code"))) {
				return lines;
			}
		}
		return new ArrayList<>();
	}

	@Override
	@Transactional
	public String fixLineAed(String company, String user, ControlTowerBean request) {
		controlTowerDAO.lockVoucher(request.getVoucherNo());
		Map<String, Object> line = find(company, request);
		if (!Boolean.TRUE.equals(line.get("aed_wrong"))) {
			throw new IllegalStateException("The AED amount of this line is already correct. Refresh the list.");
		}
		return changeAed(newBatch(), line, user, request.getReason());
	}

	@Override
	@Transactional
	public int fixVoucherAed(String company, String user, ControlTowerBean request) {
		controlTowerDAO.lockVoucher(request.getVoucherNo());
		List<Map<String, Object>> lines = controlTowerDAO.voucherLines(request.getVoucherNo());
		BigDecimal wrongOnly = BigDecimal.ZERO;
		BigDecimal everyLine = BigDecimal.ZERO;
		boolean mine = false;
		for (Map<String, Object> line : lines) {
			mine = mine || company.equals(line.get("company_code"));
			if (Boolean.TRUE.equals(line.get("myr"))) {
				continue;
			}
			String side = Boolean.TRUE.equals(line.get("aed_wrong")) ? "exp" : "aed";
			wrongOnly = wrongOnly.add(number(line, side + "_dr")).subtract(number(line, side + "_cr"));
			everyLine = everyLine.add(number(line, "exp_dr")).subtract(number(line, "exp_cr"));
		}
		if (!mine) {
			throw new IllegalStateException("This voucher does not belong to your company.");
		}
		// lines that are already right are left alone, unless the voucher cannot balance without them
		boolean onlyWrong = wrongOnly.abs().compareTo(ONE) <= 0;
		if (!onlyWrong && everyLine.abs().compareTo(ONE) > 0) {
			throw new IllegalStateException("Recalculating AED would still leave a difference of "
					+ everyLine.setScale(2, RoundingMode.HALF_UP).toPlainString() + ". Check the voucher itself.");
		}
		String batch = newBatch();
		int changed = 0;
		for (Map<String, Object> line : lines) {
			boolean differs = number(line, "aed_dr").compareTo(number(line, "exp_dr")) != 0
					|| number(line, "aed_cr").compareTo(number(line, "exp_cr")) != 0;
			if (differs && (!onlyWrong || Boolean.TRUE.equals(line.get("aed_wrong")))) {
				changeAed(batch, line, user, request.getReason());
				changed++;
			}
		}
		if (changed == 0) {
			throw new IllegalStateException("Nothing to change on this voucher. Refresh the list.");
		}
		return changed;
	}

	@Override
	@Transactional
	public String fixLineTc(String company, String user, ControlTowerBean request) {
		if (request.getReason() == null || request.getReason().trim().isEmpty()) {
			throw new IllegalStateException("Enter where the correct amount comes from, for example the bank statement.");
		}
		if (!(request.getAmount() > 0)) {
			throw new IllegalStateException("Enter the correct TC amount.");
		}
		controlTowerDAO.lockVoucher(request.getVoucherNo());
		Map<String, Object> line = find(company, request);
		if (line.get("tc_issue") == null) {
			throw new IllegalStateException("The TC amount of this line is already correct. Refresh the list.");
		}
		BigDecimal debit = number(line, "tc_dr");
		BigDecimal credit = number(line, "tc_cr");
		boolean isDebit = debit.signum() != 0;
		if (isDebit == (credit.signum() != 0)) {
			throw new IllegalStateException("This line has amounts on both sides or on neither. Correct the voucher itself.");
		}
		// the side and its sign stay; only the size changes
		BigDecimal amount = BigDecimal.valueOf(request.getAmount()).setScale(3, RoundingMode.HALF_UP);
		if (amount.compareTo((isDebit ? debit : credit).abs()) == 0) {
			throw new IllegalStateException("That is already the TC amount of this line.");
		}
		BigDecimal newDebit = isDebit ? amount.multiply(BigDecimal.valueOf(debit.signum())) : debit;
		BigDecimal newCredit = isDebit ? credit : amount.multiply(BigDecimal.valueOf(credit.signum()));
		long ledgerNo = longValue(line, "ledger_no");
		String voucher = (String) line.get("voucher_no");
		String account = (String) line.get("account_head");
		requireOne(controlTowerDAO.updateTc(newDebit, newCredit, ledgerNo, voucher, account, company));
		String[] document = updateDocument(voucher, longValue(controlTowerDAO.ledgerLine(ledgerNo, voucher, company), "sl"), TC);
		controlTowerDAO.log(newBatch(), company, ledgerNo, voucher, account, TC, debit, credit, newDebit, newCredit,
				document == null ? null : document[0], document == null ? null : document[1], request.getReason().trim(), user);
		return where(document);
	}

	@Override
	@Transactional
	public String fixLineRate(String company, String user, ControlTowerBean request) {
		if (!(request.getRate() > 0)) {
			throw new IllegalStateException("Enter the exchange rate.");
		}
		controlTowerDAO.lockVoucher(request.getVoucherNo());
		Map<String, Object> line = find(company, request);
		Object issue = line.get("tc_issue");
		if (!"norate".equals(issue) && !"oddrate".equals(issue)) {
			throw new IllegalStateException("The exchange rate of this line is already in order. Refresh the list.");
		}
		BigDecimal rate = BigDecimal.valueOf(request.getRate()).setScale(6, RoundingMode.HALF_UP).stripTrailingZeros();
		// the same limits the list uses, so that a saved rate is not reported again
		if ("USD".equals(line.get("currency")) && rate.subtract(ONE).abs().compareTo(new BigDecimal("0.001")) > 0) {
			throw new IllegalStateException("The exchange rate of a USD line is 1.");
		}
		if ("AED".equals(line.get("currency")) && rate.subtract(AED_RATE).abs().compareTo(new BigDecimal("0.05")) > 0) {
			throw new IllegalStateException("The exchange rate of an AED line is about 3.6725.");
		}
		long ledgerNo = longValue(line, "ledger_no");
		String voucher = (String) line.get("voucher_no");
		String account = (String) line.get("account_head");
		Map<String, Object> before = controlTowerDAO.ledgerLine(ledgerNo, voucher, company);
		requireOne(controlTowerDAO.updateValue("RAT", rate.toPlainString(), ledgerNo, voucher, account, company));
		Map<String, Object> saved = controlTowerDAO.ledgerLine(ledgerNo, voucher, company);
		String batch = newBatch();
		String reason = request.getReason() == null || request.getReason().trim().isEmpty()
				? "Ex-rate " + rate.toPlainString() : request.getReason().trim();
		controlTowerDAO.log(batch, company, ledgerNo, voucher, account, "RAT", BigDecimal.ZERO, BigDecimal.ZERO,
				BigDecimal.ZERO, BigDecimal.ZERO, value("RAT", before), value("RAT", saved), reason, user);
		String[] document = updateDocumentRate(voucher, longValue(saved, "sl"), rate);
		if (document == null) {
			return " in the ledger (the voucher needed no change)";
		}
		if (document.length == 1) {
			return document[0];
		}
		// its own row, so that Undo puts the voucher back as well
		controlTowerDAO.log(batch, company, ledgerNo, voucher, account, VOUCHER_RATE, BigDecimal.ZERO, BigDecimal.ZERO,
				BigDecimal.ZERO, BigDecimal.ZERO, document[0], document[1], reason, user);
		return " in the voucher and the ledger";
	}

	/**
	 * The voucher's rate before and after, or null where it keeps none or already holds this one. A single text when
	 * the voucher was left alone: why, for the message.
	 */
	private String[] updateDocumentRate(String voucher, long line, BigDecimal rate) {
		ControlTowerDocument document = documentOf(voucher, line);
		if (document == null || document.rate == null) {
			return null;
		}
		String[] columns = { document.rate };
		List<Map<String, Object>> rows = controlTowerDAO.documentRows(document, columns, voucher, line);
		if (rows.isEmpty()) {
			return null;
		}
		if (rows.size() > 1) {
			throw new IllegalStateException(voucher + " has several lines numbered " + line + ". Correct it in the voucher.");
		}
		String before = encode(columns, rows.get(0));
		BigDecimal[] values = { rate };
		if (same(values, decode(columns, before))) {
			return null;
		}
		BigDecimal[] aed = amounts(document, document.aed, voucher, line);
		// some voucher tables work the AED amount out again on any change: a rate must not move money by the back door,
		// so then only the ledger gets it
		controlTowerDAO.savepoint();
		writeDocument(document, columns, values, voucher, line);
		BigDecimal[] moved = movedAed(document, aed, voucher, line);
		if (moved != null) {
			controlTowerDAO.rollbackToSavepoint();
			return new String[] { " in the ledger only: saving it on the voucher would make the database change its AED from "
					+ money(moved[0]) + " to " + money(moved[1]) };
		}
		return new String[] { before, encode(columns, controlTowerDAO.documentRows(document, columns, voucher, line).get(0)) };
	}

	private BigDecimal[] amounts(ControlTowerDocument document, String[] columns, String voucher, long line) {
		return decode(columns, encode(columns, controlTowerDAO.documentRows(document, columns, voucher, line).get(0)));
	}

	/* ---------- voucher against ledger: the user picks the side that is right ---------- */

	private static final String FROM_VOUCHER = "voucher";
	private static final String FROM_LEDGER = "ledger";
	private static final String GENERIC = "generic";
	/** A calculated TC needs the line's currency, rate and USD, so those are settled first. */
	private static final List<String> FIELD_ORDER = Arrays.asList("CUR", "RAT", "BC", "TC", "AED", "ACC", "SUB", "DAT", "NAR", "PIN");

	/** What has to be copied from one ledger line into its voucher. */
	private static final class Pending {
		long ledgerNo;
		/** field type to whether the user asked for the ledger's value (false: written along with a calculated one) */
		final Map<String, Boolean> types = new LinkedHashMap<>();
	}

	@Override
	@Transactional
	public int fixDifferences(String company, String user, ControlTowerBean request) {
		List<ControlTowerBean> wanted = request.getLines();
		if (wanted == null || wanted.isEmpty()) {
			throw new IllegalStateException("Choose a side on at least one row.");
		}
		if (wanted.size() > 2000) {
			throw new IllegalStateException("Save at most 2,000 rows at a time.");
		}
		Set<String> vouchers = new TreeSet<>();
		for (ControlTowerBean item : wanted) {
			if (FIELDS.get(item.getField()) == null) {
				throw new IllegalStateException(item.getVoucherNo() + ": this cannot be fixed here. Correct it in the voucher.");
			}
			vouchers.add(item.getVoucherNo());
		}
		for (String voucher : vouchers) {
			controlTowerDAO.lockVoucher(voucher);
		}
		// the voucher's values are read here, never taken from the screen
		Map<String, Map<String, Object>> found = new HashMap<>();
		for (Map<String, Object> row : controlTowerDAO.voucherPairs(company, request.getFromDate(), request.getToDate(),
				vouchers)) {
			found.put(row.get("voucher_no") + "|" + row.get("sl"), row);
		}
		List<ControlTowerBean> ordered = new ArrayList<>(wanted);
		Collections.sort(ordered, new Comparator<ControlTowerBean>() {
			@Override
			public int compare(ControlTowerBean a, ControlTowerBean b) {
				return FIELD_ORDER.indexOf(FIELDS.get(a.getField())) - FIELD_ORDER.indexOf(FIELDS.get(b.getField()));
			}
		});
		String batch = newBatch();
		Map<String, BigDecimal> balances = new LinkedHashMap<>();
		Map<String, Map<Long, Pending>> pending = new LinkedHashMap<>();
		for (ControlTowerBean item : ordered) {
			String type = FIELDS.get(item.getField());
			Map<String, Object> row = found.get(item.getVoucherNo() + "|" + item.getSl());
			// both a voucher line and a ledger line have to be there
			if (row == null || row.get("d_n") == null || row.get("g_n") == null) {
				throw new IllegalStateException(item.getVoucherNo() + ": that difference is no longer there. Refresh the list.");
			}
			String voucher = (String) row.get("voucher_no");
			if (longValue(row, "d_n") != 1 || longValue(row, "g_n") != 1) {
				throw new IllegalStateException(voucher + " line " + row.get("sl") + " is split over several lines. Correct it in the voucher.");
			}
			if ("BC".equals(type) && !balances.containsKey(voucher)) {
				balances.put(voucher, controlTowerDAO.voucherBalance(voucher));
			}
			if (FROM_VOUCHER.equals(item.getSide())) {
				copyToLedger(batch, type, voucher, row, user);
				continue;
			}
			boolean fromLedger = FROM_LEDGER.equals(item.getSide());
			if (!fromLedger && !GENERIC.equals(item.getSide())) {
				throw new IllegalStateException(voucher + ": choose Voucher, Ledger or Generic.");
			}
			if ("DAT".equals(type)) {
				throw new IllegalStateException(voucher + ": a date can only be taken from the voucher. Change the voucher's date in its own screen.");
			}
			long ledgerNo = longValue(row, "ledger_no");
			if (!fromLedger) {
				setStandard(batch, type, voucher, ledgerNo, (String) row.get("g_co"), item.getAmount(), user);
			}
			if (!pending.containsKey(voucher)) {
				pending.put(voucher, new LinkedHashMap<Long, Pending>());
			}
			long sl = longValue(row, "sl");
			if (!pending.get(voucher).containsKey(sl)) {
				Pending line = new Pending();
				line.ledgerNo = ledgerNo;
				pending.get(voucher).put(sl, line);
			}
			pending.get(voucher).get(sl).types.put(type, fromLedger);
		}
		for (Map.Entry<String, BigDecimal> voucher : balances.entrySet()) {
			BigDecimal after = controlTowerDAO.voucherBalance(voucher.getKey());
			if (after.abs().compareTo(voucher.getValue().abs().max(new BigDecimal("0.05"))) > 0) {
				throw new IllegalStateException("Nothing was saved: " + voucher.getKey() + " would no longer balance in USD (difference "
						+ after.setScale(2, RoundingMode.HALF_UP).toPlainString() + ").");
			}
		}
		for (Map.Entry<String, Map<Long, Pending>> voucher : pending.entrySet()) {
			writeFromLedger(batch, company, user, voucher.getKey(), voucher.getValue());
		}
		return wanted.size();
	}

	/** Gives the ledger line the standard value of a field, or the figure the user typed instead. */
	private void setStandard(String batch, String type, String voucher, long ledgerNo, String company, double typed,
			String user) {
		Map<String, Object> now = controlTowerDAO.ledgerLine(ledgerNo, voucher, company);
		if (now == null) {
			throw new IllegalStateException("That ledger line was not found. Refresh the list.");
		}
		String side = side(type);
		if ("Y".equals(now.get("reconciliation_state")) && side != null) {
			throw new IllegalStateException(voucher + " is bank reconciled. Remove the reconciliation first.");
		}
		String account = (String) now.get("account_head");
		Object standard = standard(type, now, controlTowerDAO.accountCurrency(account), account);
		if (typed > 0 && ("TC".equals(type) || "BC".equals(type))) {
			standard = typedAmount(type, now, BigDecimal.valueOf(typed), voucher);
		} else if (typed > 0 && "RAT".equals(type)) {
			standard = BigDecimal.valueOf(typed).stripTrailingZeros().toPlainString();
		}
		if (standard == null) {
			throw new IllegalStateException(voucher + ": there is no standard value for this. Take the voucher's or the ledger's.");
		}
		if (side == null) {
			if (standard.equals(value(type, now))) {
				return;
			}
			requireOne(controlTowerDAO.updateValue(type, (String) standard, ledgerNo, voucher, account, company));
			Map<String, Object> saved = controlTowerDAO.ledgerLine(ledgerNo, voucher, company);
			controlTowerDAO.log(batch, company, ledgerNo, voucher, account, type, BigDecimal.ZERO, BigDecimal.ZERO,
					BigDecimal.ZERO, BigDecimal.ZERO, value(type, now), value(type, saved), "standard value", user);
			return;
		}
		BigDecimal[] amount = (BigDecimal[]) standard;
		if (amount[0].compareTo(number(now, side + "_dr")) == 0 && amount[1].compareTo(number(now, side + "_cr")) == 0) {
			return;
		}
		requireOne(updateAmount(type, amount[0], amount[1], ledgerNo, voucher, account, company));
		Map<String, Object> saved = controlTowerDAO.ledgerLine(ledgerNo, voucher, company);
		controlTowerDAO.log(batch, company, ledgerNo, voucher, account, type, number(now, side + "_dr"),
				number(now, side + "_cr"), number(saved, side + "_dr"), number(saved, side + "_cr"), null, null,
				"standard value", user);
	}

	/**
	 * The standard value of a field of a ledger line: {debit, credit} for an amount, text for a rate or currency, null
	 * where there is none. TC = USD x rate, USD = TC / rate, AED = USD x 3.6725 (on an AED line the TC when it agrees).
	 */
	private static Object standard(String type, Map<String, Object> line, String accountCurrency, String account) {
		BigDecimal bcDebit = number(line, "bc_dr");
		BigDecimal bcCredit = number(line, "bc_cr");
		BigDecimal tcDebit = number(line, "tc_dr");
		BigDecimal tcCredit = number(line, "tc_cr");
		boolean hasBc = bcDebit.signum() != 0 || bcCredit.signum() != 0;
		boolean hasTc = tcDebit.signum() != 0 || tcCredit.signum() != 0;
		String posted = line.get("currency_code") == null ? "" : line.get("currency_code").toString().trim().toUpperCase();
		String currency = posted.isEmpty() && accountCurrency != null ? accountCurrency : posted;
		BigDecimal rate = null;
		Object held = line.get("rate");
		if (held != null && !"NaN".equals(held.toString())) {
			rate = new BigDecimal(held.toString());
		}
		if ("USD".equals(currency)) {
			rate = ONE;
		} else if ("AED".equals(currency)) {
			if (rate == null || rate.subtract(AED_RATE).abs().compareTo(new BigDecimal("0.05")) > 0) {
				rate = AED_RATE;
			}
		} else if (rate != null && rate.signum() <= 0) {
			rate = null;
		}
		switch (type) {
		case "TC":
			return rate == null || !hasBc ? null : new BigDecimal[] { amount(bcDebit.multiply(rate)), amount(bcCredit.multiply(rate)) };
		case "BC":
			return rate == null || !hasTc ? null : new BigDecimal[] { tcDebit.divide(rate, 3, RoundingMode.HALF_UP),
					tcCredit.divide(rate, 3, RoundingMode.HALF_UP) };
		case "AED":
			if (!hasBc) {
				return null;
			}
			BigDecimal[] aed = { bcDebit.multiply(AED_RATE), bcCredit.multiply(AED_RATE) };
			BigDecimal byRate = aed[0].add(aed[1]);
			BigDecimal byTc = tcDebit.add(tcCredit);
			if ("AED".equals(currency) && byTc.subtract(byRate).abs()
					.compareTo(byRate.abs().multiply(new BigDecimal("0.01")).max(ONE)) <= 0) {
				return new BigDecimal[] { amount(tcDebit), amount(tcCredit) };
			}
			return new BigDecimal[] { amount(aed[0]), amount(aed[1]) };
		case "RAT":
			if ("USD".equals(currency) || "AED".equals(currency)) {
				return ("USD".equals(currency) ? ONE : AED_RATE).toPlainString();
			}
			return hasBc && hasTc ? tcDebit.add(tcCredit).divide(bcDebit.add(bcCredit), 6, RoundingMode.HALF_UP).abs()
					.stripTrailingZeros().toPlainString() : null;
		case "CUR":
			// only a bank or cash account fixes the currency of what is posted to it
			boolean money = account != null && (account.startsWith("1002") || account.startsWith("1003"));
			return money && accountCurrency != null && !accountCurrency.isEmpty() ? accountCurrency : null;
		default:
			return null;
		}
	}

	private static BigDecimal amount(BigDecimal value) {
		return value.setScale(3, RoundingMode.HALF_UP);
	}

	/** A typed TC or USD figure goes to the side the line already uses, with its sign. */
	private static BigDecimal[] typedAmount(String type, Map<String, Object> line, BigDecimal typed, String voucher) {
		String known = "TC".equals(type) ? "bc" : "tc";
		BigDecimal debit = number(line, known + "_dr");
		BigDecimal credit = number(line, known + "_cr");
		if (debit.signum() != 0 == (credit.signum() != 0)) {
			throw new IllegalStateException(voucher + ": the line has amounts on both sides or on neither. Correct it in the voucher.");
		}
		boolean isDebit = debit.signum() != 0;
		BigDecimal value = amount((isDebit ? debit : credit).signum() < 0 ? typed.negate() : typed);
		return isDebit ? new BigDecimal[] { value, BigDecimal.ZERO } : new BigDecimal[] { BigDecimal.ZERO, value };
	}

	/**
	 * Copies the chosen fields of one voucher's ledger lines into the voucher. All columns of a line are written
	 * together, and the ledger is put back once, after the last line.
	 */
	private void writeFromLedger(String batch, String company, String user, String voucher, Map<Long, Pending> lines) {
		String kind = controlTowerDAO.voucherKind(voucher);
		List<String> ledger = controlTowerDAO.ledgerSnapshot(voucher);
		for (Map.Entry<Long, Pending> entry : lines.entrySet()) {
			long sl = entry.getKey();
			Pending line = entry.getValue();
			ControlTowerDocument document = kind == null ? null : ControlTowerDocument.of(kind, sl);
			if (document == null) {
				if (line.types.containsValue(true)) {
					throw new IllegalStateException(voucher + " has no voucher line " + sl + " to update.");
				}
				continue;
			}
			Map<String, Object> posted = controlTowerDAO.ledgerLine(line.ledgerNo, voucher, company);
			Map<String, Object> wanted = ledgerColumns(document, voucher, sl, posted, line);
			if (wanted.isEmpty()) {
				continue;
			}
			String[] columns = wanted.keySet().toArray(new String[0]);
			List<Map<String, Object>> rows = controlTowerDAO.documentRows(document, columns, voucher, sl);
			if (rows.size() != 1) {
				throw new IllegalStateException(voucher + " has " + rows.size() + " voucher lines numbered " + sl + ". Correct it in the voucher.");
			}
			String[] logged = withAed(document, columns);
			String before = encode(logged, controlTowerDAO.documentRows(document, logged, voucher, sl).get(0));
			boolean writesAed = wanted.containsKey(document.aed[0]);
			BigDecimal[] aed = writesAed ? null : amounts(document, document.aed, voucher, sl);
			requireOne(controlTowerDAO.updateDocument(document, columns, wanted.values().toArray(), voucher, sl));
			Map<String, Object> saved = controlTowerDAO.documentRows(document, columns, voucher, sl).get(0);
			for (Map.Entry<String, Object> column : wanted.entrySet()) {
				if (!holds(saved.get(column.getKey()), column.getValue(), Arrays.asList(document.aed).contains(column.getKey()))) {
					throw new IllegalStateException("Nothing was saved: the database works out " + column.getKey() + " of "
							+ voucher + " itself and keeps " + saved.get(column.getKey()) + ". Settle the TC or USD amount first.");
				}
			}
			if (!writesAed) {
				keepAed(document, aed, voucher, sl, "the database", "Correct the voucher itself.");
			}
			logValue(batch, company, change(line.ledgerNo, (String) posted.get("account_head")), voucher, VOUCHER_COLUMNS,
					before, encode(logged, controlTowerDAO.documentRows(document, logged, voucher, sl).get(0)), "copied from ledger", user);
		}
		if (!ledger.equals(controlTowerDAO.ledgerSnapshot(voucher))) {
			controlTowerDAO.restoreLedger(voucher, ledger);
		}
	}

	private static Change change(long ledgerNo, String account) {
		Change change = new Change();
		change.ledgerNo = ledgerNo;
		change.account = account;
		return change;
	}

	/** Column to ledger value, for the columns that do not hold it yet. */
	private Map<String, Object> ledgerColumns(ControlTowerDocument document, String voucher, long sl,
			Map<String, Object> posted, Pending line) {
		Map<String, Object> wanted = new LinkedHashMap<>();
		for (Map.Entry<String, Boolean> type : line.types.entrySet()) {
			String[] columns = document.columns(type.getKey());
			if (columns == null) {
				if (type.getValue()) {
					throw new IllegalStateException(voucher + " keeps no " + type.getKey() + " value on this line, so it cannot take the ledger's.");
				}
				continue;
			}
			String side = "BC".equals(type.getKey()) ? "bc" : side(type.getKey());
			if (side != null) {
				BigDecimal debit = number(posted, side + "_dr");
				BigDecimal credit = number(posted, side + "_cr");
				if (columns.length == 2) {
					wanted.put(columns[0], debit);
					wanted.put(columns[1], credit);
				} else if (debit.signum() != 0 && credit.signum() != 0) {
					throw new IllegalStateException(voucher + " line " + sl + " is posted as both debit and credit. Correct it in the voucher.");
				} else {
					wanted.put(columns[0], debit.add(credit));
				}
				continue;
			}
			String text = "ACC".equals(type.getKey()) ? (String) posted.get("account_head") : value(type.getKey(), posted);
			if (text == null || text.trim().isEmpty()) {
				throw new IllegalStateException(voucher + ": the ledger is blank there, so the voucher is left as it is.");
			}
			wanted.put(columns[0], "RAT".equals(type.getKey()) ? new BigDecimal(text) : text);
			if ("ACC".equals(type.getKey()) && document.keepsSubAccount() && posted.get("sub_group_code") != null) {
				wanted.put("sub_group_code", posted.get("sub_group_code"));
			}
		}
		return wanted;
	}

	/** Whether the voucher column now holds what was written to it. */
	private static boolean holds(Object held, Object wanted, boolean isAed) {
		if (wanted instanceof BigDecimal) {
			return held != null && !"NaN".equals(held.toString()) && new BigDecimal(held.toString()).subtract((BigDecimal) wanted)
					.abs().compareTo(isAed ? ONE : new BigDecimal("0.05")) <= 0;
		}
		return held != null && held.toString().trim().equals(wanted.toString().trim());
	}

	/** Says on each difference which sides can be taken, and what the standard value would be. */
	private static void addChoices(List<Map<String, Object>> differences) {
		for (Map<String, Object> row : differences) {
			String type = FIELDS.get(row.get("field"));
			if (type == null || !Boolean.TRUE.equals(row.get("paired"))) {
				continue;
			}
			long sl = longValue(row, "sl");
			ControlTowerDocument document = ControlTowerDocument.of(String.valueOf(row.get("kind")), sl);
			Object ledger = row.get("gl_value");
			row.put("can_ledger", !"DAT".equals(type) && document != null && document.columns(type) != null
					&& !"(blank)".equals(ledger));
			Object standard;
			try {
				standard = standard(type, row, row.get("account_currency") == null ? ""
						: row.get("account_currency").toString().trim().toUpperCase(), (String) row.get("account_head"));
			} catch (NumberFormatException e) {
				standard = null;
			}
			if (standard instanceof BigDecimal[]) {
				BigDecimal[] amounts = (BigDecimal[]) standard;
				if ("AED".equals(type)) {
					row.put("generic", amounts[0].add(amounts[1]).abs().setScale(2, RoundingMode.HALF_UP).toPlainString());
				} else {
					row.put("generic", amounts[0].setScale(2, RoundingMode.HALF_UP).toPlainString() + " Dr / "
							+ amounts[1].setScale(2, RoundingMode.HALF_UP).toPlainString() + " Cr");
				}
				if (!"AED".equals(type)) {
					row.put("generic_amount", amounts[0].add(amounts[1]).abs().setScale(2, RoundingMode.HALF_UP));
				}
			} else if (standard != null) {
				row.put("generic", standard);
				if ("RAT".equals(type)) {
					row.put("generic_amount", new BigDecimal((String) standard));
				}
			}
		}
	}

	@Override
	public List<Map<String, Object>> suppliers() {
		return controlTowerDAO.suppliers();
	}

	/** What one line of a party fix wants written to its voucher. */
	private static final class Change {
		long ledgerNo;
		long sl;
		String account;
		String supplier;
		String currency;
		BigDecimal rate;
	}

	@Override
	@Transactional
	public int fixParty(String company, String user, ControlTowerBean request) {
		List<ControlTowerBean> wanted = request.getLines();
		if (wanted == null || wanted.isEmpty()) {
			throw new IllegalStateException("Tick the lines to correct.");
		}
		if (wanted.size() > 2000) {
			throw new IllegalStateException("Save at most 2,000 lines at a time.");
		}
		Set<String> vouchers = new TreeSet<>();
		for (ControlTowerBean item : wanted) {
			vouchers.add(item.getVoucherNo());
		}
		// always in the same order, so that two users cannot wait on each other
		for (String voucher : vouchers) {
			controlTowerDAO.lockVoucher(voucher);
		}
		Set<String> codes = new HashSet<>();
		for (Map<String, Object> supplier : controlTowerDAO.suppliers()) {
			codes.add(((String) supplier.get("code")).toUpperCase());
		}
		String batch = newBatch();
		Map<String, List<Change>> changes = new LinkedHashMap<>();
		for (ControlTowerBean item : wanted) {
			Map<String, Object> line = controlTowerDAO.partyLine(item.getLedgerNo(), item.getVoucherNo(),
					item.getAccountHead(), company);
			if (line == null) {
				throw new IllegalStateException(item.getVoucherNo() + ": a line is already corrected or was not found. Refresh the list.");
			}
			Change change = "supplier".equals(line.get("party_issue")) ? setSupplier(batch, company, user, item, line, codes)
					: setBankCurrency(batch, company, user, item, line);
			String voucher = (String) line.get("voucher_no");
			if (!changes.containsKey(voucher)) {
				changes.put(voucher, new ArrayList<Change>());
			}
			changes.get(voucher).add(change);
		}
		for (Map.Entry<String, List<Change>> voucher : changes.entrySet()) {
			writeParty(batch, company, user, voucher.getKey(), voucher.getValue());
		}
		return wanted.size();
	}

	private Change setSupplier(String batch, String company, String user, ControlTowerBean item, Map<String, Object> line,
			Set<String> codes) {
		String voucher = (String) line.get("voucher_no");
		String code = item.getSupplier() == null ? "" : item.getSupplier().trim().toUpperCase();
		if (!codes.contains(code)) {
			throw new IllegalStateException(code.isEmpty() ? "Choose a supplier for " + voucher + "."
					: code + " is not in the supplier master.");
		}
		Change change = change(line);
		change.supplier = code;
		Map<String, Object> before = controlTowerDAO.ledgerLine(change.ledgerNo, voucher, company);
		requireOne(controlTowerDAO.updateValue("SUB", code, change.ledgerNo, voucher, change.account, company));
		Map<String, Object> saved = controlTowerDAO.ledgerLine(change.ledgerNo, voucher, company);
		logValue(batch, company, change, voucher, "SUB", value("SUB", before), value("SUB", saved), "Supplier " + code, user);
		return change;
	}

	/** Moves a bank or cash line into its account's currency. The USD and AED amounts stay as they are. */
	private Change setBankCurrency(String batch, String company, String user, ControlTowerBean item,
			Map<String, Object> line) {
		String voucher = (String) line.get("voucher_no");
		String currency = (String) line.get("account_currency");
		BigDecimal bcDebit = number(line, "bc_dr");
		BigDecimal bcCredit = number(line, "bc_cr");
		boolean isDebit = bcDebit.signum() != 0;
		if (isDebit == (bcCredit.signum() != 0)) {
			throw new IllegalStateException(voucher + " has a line with amounts on both sides or on neither. Correct it in the voucher.");
		}
		BigDecimal bc = isDebit ? bcDebit : bcCredit;
		BigDecimal size;
		BigDecimal rate;
		if ("USD".equals(currency)) {
			size = bc.abs();
			rate = ONE;
		} else if ("AED".equals(currency)) {
			BigDecimal aed = number(line, isDebit ? "aed_dr" : "aed_cr").abs();
			BigDecimal byRate = bc.abs().multiply(AED_RATE);
			size = aed.subtract(byRate).abs().compareTo(byRate.multiply(new BigDecimal("0.01")).max(ONE)) <= 0 ? aed : byRate;
			rate = AED_RATE;
		} else {
			if (!(item.getAmount() > 0)) {
				throw new IllegalStateException("Enter the " + currency + " amount for " + voucher + ".");
			}
			size = BigDecimal.valueOf(item.getAmount());
			rate = size.divide(bc.abs(), 6, RoundingMode.HALF_UP).stripTrailingZeros();
		}
		size = size.setScale(3, RoundingMode.HALF_UP);
		// a reversal keeps its minus sign
		BigDecimal signed = bc.signum() < 0 ? size.negate() : size;
		Change change = change(line);
		change.currency = currency;
		change.rate = rate;
		Map<String, Object> before = controlTowerDAO.ledgerLine(change.ledgerNo, voucher, company);
		requireOne(controlTowerDAO.updateValue("CUR", currency, change.ledgerNo, voucher, change.account, company));
		requireOne(controlTowerDAO.updateValue("RAT", rate.toPlainString(), change.ledgerNo, voucher, change.account, company));
		requireOne(controlTowerDAO.updateTc(isDebit ? signed : BigDecimal.ZERO, isDebit ? BigDecimal.ZERO : signed,
				change.ledgerNo, voucher, change.account, company));
		Map<String, Object> saved = controlTowerDAO.ledgerLine(change.ledgerNo, voucher, company);
		String reason = "Account currency is " + currency;
		logValue(batch, company, change, voucher, "CUR", value("CUR", before), value("CUR", saved), reason, user);
		logValue(batch, company, change, voucher, "RAT", value("RAT", before), value("RAT", saved), reason, user);
		controlTowerDAO.log(batch, company, change.ledgerNo, voucher, change.account, TC, number(before, "tc_dr"),
				number(before, "tc_cr"), number(saved, "tc_dr"), number(saved, "tc_cr"), null, null, reason, user);
		return change;
	}

	private static Change change(Map<String, Object> line) {
		Change change = new Change();
		change.ledgerNo = longValue(line, "ledger_no");
		change.sl = longValue(line, "sl");
		change.account = (String) line.get("account_head");
		return change;
	}

	private void logValue(String batch, String company, Change change, String voucher, String type, String before,
			String after, String reason, String user) {
		controlTowerDAO.log(batch, company, change.ledgerNo, voucher, change.account, type, BigDecimal.ZERO,
				BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, before, after, reason, user);
	}

	/**
	 * Writes the changes of one voucher. Its triggers repost the lines touched; the ledger is put back once, after the
	 * last one, so a voucher with many lines is not copied out and back for every line.
	 */
	private void writeParty(String batch, String company, String user, String voucher, List<Change> changes) {
		String kind = controlTowerDAO.voucherKind(voucher);
		if (kind == null) {
			return;
		}
		List<String> ledger = controlTowerDAO.ledgerSnapshot(voucher);
		for (Change change : changes) {
			ControlTowerDocument document = ControlTowerDocument.of(kind, change.sl);
			if (document == null) {
				continue;
			}
			Map<String, Object> wanted = wantedColumns(document, voucher, change);
			if (wanted.isEmpty()) {
				continue;
			}
			String[] columns = wanted.keySet().toArray(new String[0]);
			List<Map<String, Object>> rows = controlTowerDAO.documentRows(document, columns, voucher, change.sl);
			if (rows.isEmpty()) {
				continue;
			}
			if (rows.size() > 1) {
				throw new IllegalStateException(voucher + " has several lines numbered " + change.sl + ". Correct it in the voucher.");
			}
			if (change.currency != null && document.accountColumn() != null) {
				requireSameAccount(document, voucher, change);
			}
			String[] logged = withAed(document, columns);
			String before = encode(logged, controlTowerDAO.documentRows(document, logged, voucher, change.sl).get(0));
			BigDecimal[] aed = amounts(document, document.aed, voucher, change.sl);
			requireOne(controlTowerDAO.updateDocument(document, columns, wanted.values().toArray(), voucher, change.sl));
			keepAed(document, aed, voucher, change.sl, "the database", "Correct the voucher itself.");
			String after = encode(logged, controlTowerDAO.documentRows(document, logged, voucher, change.sl).get(0));
			logValue(batch, company, change, voucher, VOUCHER_COLUMNS, before, after,
					change.supplier != null ? "Supplier " + change.supplier : "Account currency is " + change.currency, user);
		}
		if (!ledger.equals(controlTowerDAO.ledgerSnapshot(voucher))) {
			controlTowerDAO.restoreLedger(voucher, ledger);
		}
	}

	/** The voucher's figures must not be rewritten for one account when the voucher itself names another. */
	private void requireSameAccount(ControlTowerDocument document, String voucher, Change change) {
		String column = document.accountColumn();
		Object named = controlTowerDAO.documentRows(document, new String[] { column }, voucher, change.sl).get(0).get(column);
		if (named != null && !change.account.equals(String.valueOf(named).trim())) {
			throw new IllegalStateException("Nothing was saved: " + voucher + " was posted to account " + change.account
					+ " but the voucher names " + String.valueOf(named).trim() + ". Settle which account is right first.");
		}
	}

	/** The written columns and the AED ones, so that Undo can put the AED back exactly. */
	private static String[] withAed(ControlTowerDocument document, String[] columns) {
		List<String> all = new ArrayList<>(Arrays.asList(columns));
		for (String column : document.aed) {
			if (!all.contains(column)) {
				all.add(column);
			}
		}
		return all.toArray(new String[0]);
	}

	/** Column to value, in the order they are written. */
	private Map<String, Object> wantedColumns(ControlTowerDocument document, String voucher, Change change) {
		Map<String, Object> wanted = new LinkedHashMap<>();
		if (change.supplier != null) {
			if (document.keepsSubAccount()) {
				wanted.put("sub_account_code", change.supplier);
			}
			return wanted;
		}
		if (document.currencyColumn() != null) {
			wanted.put(document.currencyColumn(), change.currency);
		}
		if (document.rate != null) {
			wanted.put(document.rate, change.rate);
		}
		Map<String, Object> totals = controlTowerDAO.ledgerTotals(voucher, change.sl);
		BigDecimal debit = number(totals, "tc_dr");
		BigDecimal credit = number(totals, "tc_cr");
		if (document.tc.length == 2) {
			wanted.put(document.tc[0], debit);
			wanted.put(document.tc[1], credit);
		} else {
			wanted.put(document.tc[0], debit.add(credit));
		}
		return wanted;
	}

	/**
	 * Some voucher tables work the AED amount out again on every change: that must not move money. It may bring the
	 * voucher in line with what the ledger already has, as on reversals that hold it with a plus sign against a minus
	 * in the ledger, or with the line's USD amount at 3.6725.
	 */
	private void keepAed(ControlTowerDocument document, BigDecimal[] before, String voucher, long line, String who,
			String advice) {
		BigDecimal[] moved = movedAed(document, before, voucher, line);
		if (moved != null) {
			Map<String, Object> ledger = controlTowerDAO.ledgerTotals(voucher, line);
			throw new IllegalStateException("Nothing was saved: " + who + " would change the voucher's AED amount from "
					+ money(moved[0]) + " to " + money(moved[1]) + ", but the ledger has "
					+ money(number(ledger, "aed_dr").add(number(ledger, "aed_cr"))) + ". " + advice);
		}
	}

	/** {before, now} of a voucher AED figure that changed to something the ledger does not bear out; null if none did. */
	private BigDecimal[] movedAed(ControlTowerDocument document, BigDecimal[] before, String voucher, long line) {
		BigDecimal[] after = amounts(document, document.aed, voucher, line);
		for (int i = 0; i < before.length; i++) {
			BigDecimal was = before[i] == null ? BigDecimal.ZERO : before[i];
			BigDecimal is = after[i] == null ? BigDecimal.ZERO : after[i];
			if (was.subtract(is).abs().compareTo(ONE) > 0 && !agreesWithLedger(voucher, line, is)) {
				return new BigDecimal[] { was, is };
			}
		}
		return null;
	}

	private static String money(BigDecimal value) {
		return value.setScale(2, RoundingMode.HALF_UP).toPlainString();
	}

	/** Whether an AED figure is the ledger line's own, or its USD amount at 3.6725. */
	private boolean agreesWithLedger(String voucher, long line, BigDecimal aed) {
		Map<String, Object> ledger = controlTowerDAO.ledgerTotals(voucher, line);
		BigDecimal posted = number(ledger, "aed_dr").add(number(ledger, "aed_cr"));
		BigDecimal byUsd = number(ledger, "bc_dr").add(number(ledger, "bc_cr")).multiply(AED_RATE);
		return posted.subtract(aed).abs().compareTo(ONE) <= 0 || byUsd.subtract(aed).abs().compareTo(ONE) <= 0;
	}

	/** Puts back the voucher columns of a party fix, again restoring the ledger only once per voucher. */
	private void restoreParty(String voucher, List<Map<String, Object>> entries) {
		String kind = controlTowerDAO.voucherKind(voucher);
		List<String> ledger = controlTowerDAO.ledgerSnapshot(voucher);
		for (Map<String, Object> entry : entries) {
			long sl = longValue(entry, "sl");
			ControlTowerDocument document = kind == null ? null : ControlTowerDocument.of(kind, sl);
			String[] columns = columnsOf((String) entry.get("old_value"));
			Object[] old = values(columns, (String) entry.get("old_value"));
			Object[] made = values(columns, (String) entry.get("new_value"));
			List<Map<String, Object>> rows = document == null ? null
					: controlTowerDAO.documentRows(document, columns, voucher, sl);
			if (rows == null || rows.size() != 1 || !sameValues(made, values(columns, encode(columns, rows.get(0))))) {
				throw new IllegalStateException(voucher + " has been changed in the voucher since this fix, so it was not undone.");
			}
			boolean restoresAed = Arrays.asList(columns).contains(document.aed[0]);
			BigDecimal[] aed = restoresAed ? null : amounts(document, document.aed, voucher, sl);
			requireOne(controlTowerDAO.updateDocument(document, columns, old, voucher, sl));
			if (!restoresAed) {
				keepAed(document, aed, voucher, sl, "the database", "Correct the voucher itself.");
				continue;
			}
			Map<String, Object> restored = controlTowerDAO.documentRows(document, columns, voucher, sl).get(0);
			for (int i = 0; i < columns.length; i++) {
				if (old[i] instanceof BigDecimal && Arrays.asList(document.aed).contains(columns[i])
						&& !holds(restored.get(columns[i]), old[i], true)
						&& !agreesWithLedger(voucher, sl, number(restored, columns[i]))) {
					throw new IllegalStateException("Not undone: the database would set the voucher's AED amount of " + voucher
							+ " to " + restored.get(columns[i]) + " instead of the " + old[i] + " it had.");
				}
			}
		}
		if (!ledger.equals(controlTowerDAO.ledgerSnapshot(voucher))) {
			controlTowerDAO.restoreLedger(voucher, ledger);
		}
	}

	/** The column names of "column=value;column=value", each checked before it goes near SQL. */
	private static String[] columnsOf(String text) {
		String[] parts = text.split(";", -1);
		String[] columns = new String[parts.length];
		for (int i = 0; i < parts.length; i++) {
			columns[i] = parts[i].substring(0, Math.max(0, parts[i].indexOf('=')));
			if (!columns[i].matches("[a-z_]+")) {
				throw new IllegalStateException("The fix log does not match the voucher, so nothing was undone.");
			}
		}
		return columns;
	}

	private static Object[] values(String[] columns, String text) {
		String[] parts = text.split(";", -1);
		Object[] values = new Object[columns.length];
		for (int i = 0; i < columns.length; i++) {
			if (parts.length != columns.length || !parts[i].startsWith(columns[i] + "=")) {
				throw new IllegalStateException("The fix log does not match the voucher, so nothing was undone.");
			}
			String value = parts[i].substring(columns[i].length() + 1);
			if (value.isEmpty()) {
				values[i] = null;
			} else if (TEXT_COLUMNS.contains(columns[i])) {
				values[i] = value.replace("%3B", ";").replace("%25", "%");
			} else {
				values[i] = "NaN".equals(value) ? (Object) Double.NaN : new BigDecimal(value);
			}
		}
		return values;
	}

	private static boolean sameValues(Object[] a, Object[] b) {
		for (int i = 0; i < a.length; i++) {
			boolean same = a[i] instanceof BigDecimal && b[i] instanceof BigDecimal
					? ((BigDecimal) a[i]).compareTo((BigDecimal) b[i]) == 0 : Objects.equals(a[i], b[i]);
			if (!same) {
				return false;
			}
		}
		return true;
	}

	@Override
	@Transactional
	public void updateVoucher(String company, String user, ControlTowerBean request) {
		String voucher = request.getVoucherNo();
		controlTowerDAO.lockVoucher(voucher);
		Map<String, Object> fixed = controlTowerDAO.screenTcFix(voucher, request.getSl(), company);
		if (fixed == null) {
			throw new IllegalStateException("The TC of this line was not corrected on this screen.");
		}
		long ledgerNo = longValue(fixed, "ledger_no");
		Map<String, Object> now = controlTowerDAO.ledgerLine(ledgerNo, voucher, company);
		String[] document = updateDocument(voucher, request.getSl(), TC);
		if (document == null) {
			throw new IllegalStateException("There is nothing to update on the voucher. Refresh the list.");
		}
		controlTowerDAO.log(newBatch(), company, ledgerNo, voucher, (String) fixed.get("account_head"), TC,
				number(now, "tc_dr"), number(now, "tc_cr"), number(now, "tc_dr"), number(now, "tc_cr"), document[0],
				document[1], "voucher updated from the ledger", user);
	}

	/** For the message after a fix. */
	private static String where(String[] document) {
		if (document == null) {
			return " in the ledger (the voucher needed no change)";
		}
		return document[2] == null ? " in the voucher and the ledger" : document[2];
	}

	/**
	 * Makes the voucher's TC or AED amount equal to its ledger line. Returns the voucher's old and new values and,
	 * when the database kept a different figure, a note saying so; null when the voucher had nothing to change.
	 */
	private String[] updateDocument(String voucher, long line, String type) {
		ControlTowerDocument document = documentOf(voucher, line);
		if (document == null) {
			return null;
		}
		String[] columns = TC.equals(type) ? document.tc : document.aed;
		List<Map<String, Object>> rows = controlTowerDAO.documentRows(document, columns, voucher, line);
		if (rows.isEmpty()) {
			return null;
		}
		if (rows.size() > 1) {
			throw new IllegalStateException(voucher + " has several lines numbered " + line + ". Correct it in the voucher.");
		}
		Map<String, Object> totals = controlTowerDAO.ledgerTotals(voucher, line);
		String side = TC.equals(type) ? "tc" : "aed";
		BigDecimal debit = number(totals, side + "_dr");
		BigDecimal credit = number(totals, side + "_cr");
		// a journal line has a debit and a credit column; the other vouchers have one amount
		BigDecimal[] values = columns.length == 2 ? new BigDecimal[] { debit, credit }
				: new BigDecimal[] { debit.add(credit) };
		if (columns.length == 1 && debit.signum() != 0 && credit.signum() != 0) {
			throw new IllegalStateException(voucher + " line " + line + " is posted as both debit and credit. Correct it in the voucher.");
		}
		String before = encode(columns, rows.get(0));
		// updating a voucher line makes the database recalculate it, so leave a right one alone
		if (same(values, decode(columns, before))) {
			return null;
		}
		writeDocument(document, columns, values, voucher, line);
		String after = encode(columns, controlTowerDAO.documentRows(document, columns, voucher, line).get(0));
		String note = same(values, decode(columns, after)) ? null
				: " in the ledger. The database works out the voucher's own " + type + " figure and holds "
						+ after.substring(after.indexOf('=') + 1) + ", so check the voucher's TC amount";
		return new String[] { before, after, note };
	}

	/** Puts the voucher's own values back when a fix is undone, unless the voucher changed since. */
	private void restoreDocument(String voucher, long line, String type, String oldValue, String newValue) {
		ControlTowerDocument document = documentOf(voucher, line);
		String[] columns = document == null ? null : VOUCHER_RATE.equals(type) ? new String[] { document.rate }
				: TC.equals(type) ? document.tc : document.aed;
		List<Map<String, Object>> rows = document == null ? null
				: controlTowerDAO.documentRows(document, columns, voucher, line);
		if (rows == null || rows.size() != 1 || !same(decode(columns, newValue), decode(columns, encode(columns, rows.get(0))))) {
			throw new IllegalStateException(voucher + " has been changed in the voucher since this fix, so it was not undone.");
		}
		writeDocument(document, columns, decode(columns, oldValue), voucher, line);
	}

	private ControlTowerDocument documentOf(String voucher, long line) {
		String kind = controlTowerDAO.voucherKind(voucher);
		return kind == null ? null : ControlTowerDocument.of(kind, line);
	}

	/** Changes the voucher and leaves the ledger exactly as it was, whatever the voucher's triggers do to it. */
	private void writeDocument(ControlTowerDocument document, String[] columns, BigDecimal[] values, String voucher,
			long line) {
		List<String> ledger = controlTowerDAO.ledgerSnapshot(voucher);
		requireOne(controlTowerDAO.updateDocument(document, columns, values, voucher, line));
		if (!ledger.equals(controlTowerDAO.ledgerSnapshot(voucher))) {
			controlTowerDAO.restoreLedger(voucher, ledger);
		}
	}

	/** "column=value;column=value", as kept in the fix log. */
	private static String encode(String[] columns, Map<String, Object> row) {
		StringBuilder text = new StringBuilder();
		for (String column : columns) {
			Object value = row.get(column);
			String held = value == null ? "" : value.toString().replace("%", "%25").replace(";", "%3B");
			text.append(text.length() == 0 ? "" : ";").append(column).append('=').append(held);
		}
		return text.toString();
	}

	private static BigDecimal[] decode(String[] columns, String text) {
		BigDecimal[] values = new BigDecimal[columns.length];
		String[] parts = text.split(";", -1);
		for (int i = 0; i < columns.length; i++) {
			if (parts.length != columns.length || !parts[i].startsWith(columns[i] + "=")) {
				throw new IllegalStateException("The fix log does not match the voucher, so nothing was undone.");
			}
			String value = parts[i].substring(columns[i].length() + 1);
			try {
				values[i] = value.isEmpty() ? null : new BigDecimal(value);
			} catch (NumberFormatException e) {
				throw new IllegalStateException("The voucher holds an amount that is not a number. Correct it in the voucher.");
			}
		}
		return values;
	}

	private static boolean same(BigDecimal[] a, BigDecimal[] b) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] == null ? b[i] != null : b[i] == null || a[i].compareTo(b[i]) != 0) {
				return false;
			}
		}
		return true;
	}

	@Override
	public List<Map<String, Object>> history(String company) {
		List<Map<String, Object>> history = controlTowerDAO.history(company);
		addKinds(history);
		return history;
	}

	/** Puts on every row its voucher's screen and ledger currencies, so the lists can be filtered by them. */
	@SafeVarargs
	private final void addKinds(List<Map<String, Object>>... lists) {
		Set<String> voucherNos = new HashSet<>();
		for (List<Map<String, Object>> rows : lists) {
			for (Map<String, Object> row : rows) {
				voucherNos.add((String) row.get("voucher_no"));
			}
		}
		Map<String, String> kinds = controlTowerDAO.voucherKinds(voucherNos);
		Map<String, String> currencies = controlTowerDAO.voucherCurrencies(voucherNos);
		for (List<Map<String, Object>> rows : lists) {
			for (Map<String, Object> row : rows) {
				String kind = kinds.get(row.get("voucher_no"));
				row.put("kind", kind == null ? "Ledger entry" : kind);
				row.put("currencies", currencies.get(row.get("voucher_no")));
			}
		}
	}

	@Override
	@Transactional
	public void undo(String company, String user, ControlTowerBean request) {
		List<Map<String, Object>> changes = controlTowerDAO.batchToUndo(request.getBatchId(), company);
		if (changes.isEmpty()) {
			throw new IllegalStateException("This fix has already been undone.");
		}
		Map<String, List<Map<String, Object>>> columns = new LinkedHashMap<>();
		for (Map<String, Object> change : changes) {
			String type = (String) change.get("fix_type");
			long ledgerNo = longValue(change, "ledger_no");
			String voucher = (String) change.get("voucher_no");
			String lineCompany = (String) change.get("company_code");
			controlTowerDAO.lockVoucher(voucher);
			Map<String, Object> now = controlTowerDAO.ledgerLine(ledgerNo, voucher, lineCompany);
			if (VOUCHER_COLUMNS.equals(type) && now != null) {
				change.put("sl", now.get("sl"));
				if (!columns.containsKey(voucher)) {
					columns.put(voucher, new ArrayList<Map<String, Object>>());
				}
				columns.get(voucher).add(change);
				controlTowerDAO.markUndone(user, longValue(change, "fix_id"));
				continue;
			}
			if (VOUCHER_RATE.equals(type) && now != null) {
				restoreDocument(voucher, longValue(now, "sl"), type, (String) change.get("old_value"),
						(String) change.get("new_value"));
				controlTowerDAO.markUndone(user, longValue(change, "fix_id"));
				continue;
			}
			String side = side(type);
			boolean unchanged = now != null && (side == null
					? Objects.equals(value(type, now), change.get("new_value"))
					: number(now, side + "_dr").compareTo(number(change, "new_debit")) == 0
							&& number(now, side + "_cr").compareTo(number(change, "new_credit")) == 0);
			if (!unchanged) {
				throw new IllegalStateException(voucher + " has changed since this fix, so it was not undone.");
			}
			String account = (String) now.get("account_head");
			if (side == null) {
				requireOne(controlTowerDAO.updateValue(type, (String) change.get("old_value"), ledgerNo, voucher, account,
						lineCompany));
			} else {
				requireOne(updateAmount(type, number(change, "old_debit"), number(change, "old_credit"), ledgerNo,
						voucher, account, lineCompany));
				if (change.get("old_value") != null) {
					restoreDocument(voucher, longValue(now, "sl"), type, (String) change.get("old_value"),
							(String) change.get("new_value"));
				}
			}
			controlTowerDAO.markUndone(user, longValue(change, "fix_id"));
		}
		for (Map.Entry<String, List<Map<String, Object>>> voucher : columns.entrySet()) {
			restoreParty(voucher.getKey(), voucher.getValue());
		}
	}

	@Override
	@Transactional
	public int useVoucherValue(String company, String user, ControlTowerBean request) {
		String type = FIELDS.get(request.getField());
		if (type == null) {
			throw new IllegalStateException("This cannot be fixed here. Correct it in the voucher.");
		}
		String voucher = request.getVoucherNo();
		controlTowerDAO.lockVoucher(voucher);
		// read again from the voucher: nothing the screen sends is written to the ledger
		List<Map<String, Object>> rows = controlTowerDAO.voucherRows(company, request.getFromDate(),
				request.getToDate(), voucher, request.getField());
		if (rows.isEmpty()) {
			throw new IllegalStateException("That difference is no longer there. Refresh the list.");
		}
		BigDecimal before = controlTowerDAO.voucherBalance(voucher);
		String batch = newBatch();
		for (Map<String, Object> row : rows) {
			copyToLedger(batch, type, voucher, row, user);
		}
		if ("BC".equals(type)) {
			BigDecimal after = controlTowerDAO.voucherBalance(voucher);
			if (after.abs().compareTo(before.abs().max(new BigDecimal("0.05"))) > 0) {
				throw new IllegalStateException("The voucher would no longer balance in USD (difference "
						+ after.setScale(2, RoundingMode.HALF_UP).toPlainString() + "). Correct it in the voucher.");
			}
		}
		return rows.size();
	}

	private void copyToLedger(String batch, String type, String voucher, Map<String, Object> row, String user) {
		if (longValue(row, "d_n") != 1 || longValue(row, "g_n") != 1) {
			throw new IllegalStateException("Line " + row.get("sl") + " is split over several lines. Correct it in the voucher.");
		}
		long ledgerNo = longValue(row, "ledger_no");
		String company = (String) row.get("g_co");
		Map<String, Object> now = controlTowerDAO.ledgerLine(ledgerNo, voucher, company);
		if (now == null) {
			throw new IllegalStateException("That ledger line was not found. Refresh the list.");
		}
		String side = side(type);
		if ("Y".equals(now.get("reconciliation_state")) && (side != null || "DAT".equals(type) || "ACC".equals(type))) {
			throw new IllegalStateException(voucher + " is bank reconciled. Remove the reconciliation first.");
		}
		String account = (String) now.get("account_head");
		if (side != null) {
			BigDecimal debit;
			BigDecimal credit;
			if (AED.equals(type)) {
				boolean isDebit = "D".equals(row.get("side"));
				BigDecimal aed = voucherAmount(row, "d_aed").abs();
				checkAed(aed, now, isDebit);
				// the voucher holds AED without a sign; it takes the sign of the USD amount, so reversals stay negative
				BigDecimal usd = voucherAmount(row, isDebit ? "d_bdr" : "d_bcr");
				BigDecimal signed = usd.signum() < 0 ? aed.negate() : aed;
				debit = isDebit ? signed : BigDecimal.ZERO;
				credit = isDebit ? BigDecimal.ZERO : signed;
			} else {
				debit = voucherAmount(row, TC.equals(type) ? "d_tdr" : "d_bdr");
				credit = voucherAmount(row, TC.equals(type) ? "d_tcr" : "d_bcr");
			}
			requireOne(updateAmount(type, debit, credit, ledgerNo, voucher, account, company));
			Map<String, Object> saved = controlTowerDAO.ledgerLine(ledgerNo, voucher, company);
			controlTowerDAO.log(batch, company, ledgerNo, voucher, account, type, number(now, side + "_dr"),
					number(now, side + "_cr"), number(saved, side + "_dr"), number(saved, side + "_cr"), null, null,
					"copied from voucher", user);
			return;
		}
		String wanted = voucherValue(type, row, now);
		requireOne(controlTowerDAO.updateValue(type, wanted, ledgerNo, voucher, account, company));
		Map<String, Object> saved = controlTowerDAO.ledgerLine(ledgerNo, voucher, company);
		controlTowerDAO.log(batch, company, ledgerNo, voucher, account, type, BigDecimal.ZERO, BigDecimal.ZERO,
				BigDecimal.ZERO, BigDecimal.ZERO, value(type, now), value(type, saved), "copied from voucher", user);
	}

	/** What the voucher holds for a one-value field, ready for updateValue. */
	private String voucherValue(String type, Map<String, Object> row, Map<String, Object> now) {
		switch (type) {
		case "ACC":
			String account = (String) row.get("d_acct");
			String subGroup = controlTowerDAO.subGroup(account);
			if (subGroup == null) {
				throw new IllegalStateException("Account " + account + " has no sub group in the account master.");
			}
			return account + "|" + subGroup;
		case "SUB":
			return (String) row.get("d_sub");
		case "CUR":
			return (String) row.get("d_cur");
		case "RAT":
			return (String) row.get("d_rate");
		case "DAT":
			String date = (String) row.get("d_dt");
			if (now.get("dt") != null && !((String) now.get("dt")).startsWith(date.substring(0, 4))) {
				throw new IllegalStateException("The voucher's date is in another year. Correct it in the voucher.");
			}
			return date;
		case "NAR":
			return (String) row.get("d_narr");
		default:
			return (String) row.get("d_pinv");
		}
	}

	private static void checkAed(BigDecimal aed, Map<String, Object> line, boolean isDebit) {
		BigDecimal expected = number(line, isDebit ? "bc_dr" : "bc_cr").abs().multiply(AED_RATE);
		boolean fromUsd = aed.subtract(expected).abs().compareTo(expected.multiply(new BigDecimal("0.01")).max(ONE)) <= 0;
		boolean fromTc = "AED".equalsIgnoreCase(String.valueOf(line.get("currency_code")).trim())
				&& aed.subtract(number(line, isDebit ? "tc_dr" : "tc_cr").abs()).abs().compareTo(ONE) <= 0;
		if (!fromUsd && !fromTc) {
			throw new IllegalStateException("The voucher's AED figure does not match the USD amount at 3.6725. "
					+ "Use the \"AED amount wrong\" tab instead.");
		}
	}

	/** tc, bc or aed for the amount fixes; null for the fields that hold one value. */
	private static String side(String type) {
		return TC.equals(type) ? "tc" : AED.equals(type) ? "aed" : "BC".equals(type) ? "bc" : null;
	}

	private int updateAmount(String type, BigDecimal debit, BigDecimal credit, long ledgerNo, String voucher,
			String account, String company) {
		if (AED.equals(type)) {
			return controlTowerDAO.updateAed(debit, credit, ledgerNo, voucher, account, company);
		}
		return TC.equals(type) ? controlTowerDAO.updateTc(debit, credit, ledgerNo, voucher, account, company)
				: controlTowerDAO.updateBc(debit, credit, ledgerNo, voucher, account, company);
	}

	/** The stored value of a one-value field, as kept in the fix log. */
	private static String value(String type, Map<String, Object> line) {
		switch (type) {
		case "ACC":
			Object subGroup = line.get("sub_group_code");
			return line.get("account_head") + "|" + (subGroup == null ? "" : subGroup);
		case "SUB":
			return (String) line.get("sub_account_code");
		case "CUR":
			return (String) line.get("currency_code");
		case "RAT":
			return (String) line.get("rate");
		case "DAT":
			return (String) line.get("dt");
		case "NAR":
			return (String) line.get("narration");
		default:
			return (String) line.get("party_inv_no");
		}
	}

	private static BigDecimal voucherAmount(Map<String, Object> row, String column) {
		try {
			return number(row, column);
		} catch (NumberFormatException e) {
			throw new IllegalStateException("The voucher holds an amount that is not a number. Correct it in the voucher.");
		}
	}

	private String changeAed(String batch, Map<String, Object> line, String user, String reason) {
		long ledgerNo = longValue(line, "ledger_no");
		String voucher = (String) line.get("voucher_no");
		String account = (String) line.get("account_head");
		String company = (String) line.get("company_code");
		requireOne(controlTowerDAO.updateAed(number(line, "exp_dr"), number(line, "exp_cr"), ledgerNo, voucher, account,
				company));
		String[] document = updateDocument(voucher, longValue(controlTowerDAO.ledgerLine(ledgerNo, voucher, company), "sl"), AED);
		controlTowerDAO.log(batch, company, ledgerNo, voucher, account, AED, number(line, "aed_dr"),
				number(line, "aed_cr"), number(line, "exp_dr"), number(line, "exp_cr"),
				document == null ? null : document[0], document == null ? null : document[1], reason, user);
		return where(document);
	}

	private Map<String, Object> find(String company, ControlTowerBean request) {
		Map<String, Object> line = controlTowerDAO.line(request.getLedgerNo(), request.getVoucherNo(),
				request.getAccountHead(), company);
		if (line == null) {
			throw new IllegalStateException("That ledger line was not found. Refresh the list.");
		}
		return line;
	}

	private static void requireOne(int changed) {
		if (changed != 1) {
			throw new IllegalStateException("Expected to change one ledger line but matched " + changed + ". Nothing was saved.");
		}
	}

	private static String newBatch() {
		return UUID.randomUUID().toString();
	}

	private static BigDecimal number(Map<String, Object> row, String column) {
		Object value = row.get(column);
		return value == null ? BigDecimal.ZERO : new BigDecimal(value.toString());
	}

	private static long longValue(Map<String, Object> row, String column) {
		return ((Number) row.get(column)).longValue();
	}
}
