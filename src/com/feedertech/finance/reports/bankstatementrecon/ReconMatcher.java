package com.feedertech.finance.reports.bankstatementrecon;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Automatic matching by date and amount, first in first out.
 * A statement debit is matched with a payment (CBP), a statement credit with a receipt (CBR).
 */
public final class ReconMatcher {

	/** Days allowed between the bank date and the voucher date. 0 = same date only. */
	public static final int DATE_TOLERANCE_DAYS = 0;

	private static final Pattern CHARGE = Pattern.compile("CHARGE|CHGS|\\bFEE\\b|VALUE ADDED TAX|\\bVAT\\b", Pattern.CASE_INSENSITIVE);
	/** Bank reference inside a narration, e.g. VO26012090059941 or EPHCOP02708VT0LP. */
	private static final Pattern REFERENCE = Pattern.compile("\\b(?=[A-Z0-9]*[0-9])[A-Z0-9]{10,}\\b");

	private ReconMatcher() {
	}

	public static List<ReconMatch> match(List<StatementLine> statementLines, List<BookEntry> bookEntries) {
		List<StatementLine> lines = new ArrayList<StatementLine>(statementLines);
		List<BookEntry> entries = new ArrayList<BookEntry>(bookEntries);
		Collections.sort(lines, new Comparator<StatementLine>() {
			@Override
			public int compare(StatementLine a, StatementLine b) {
				int byDate = a.getTxnDate().compareTo(b.getTxnDate());
				return byDate != 0 ? byDate : Integer.compare(a.getSeq(), b.getSeq());
			}
		});
		Collections.sort(entries, new Comparator<BookEntry>() {
			@Override
			public int compare(BookEntry a, BookEntry b) {
				int byDate = a.getVoucherDate().compareTo(b.getVoucherDate());
				return byDate != 0 ? byDate : a.getVoucherNo().compareTo(b.getVoucherNo());
			}
		});

		List<ReconMatch> matches = new ArrayList<ReconMatch>();
		Set<StatementLine> usedLines = new HashSet<StatementLine>();
		Set<BookEntry> usedEntries = new HashSet<BookEntry>();

		// 1. one line to one voucher, nearest date first
		for (int gap = 0; gap <= DATE_TOLERANCE_DAYS; gap++) {
			for (StatementLine line : lines) {
				if (usedLines.contains(line)) {
					continue;
				}
				for (BookEntry entry : entries) {
					if (!usedEntries.contains(entry) && entry.isMoneyOut() == line.isMoneyOut()
							&& entry.getAmount().compareTo(line.getAmount()) == 0
							&& daysBetween(line.getTxnDate(), entry.getVoucherDate()) == gap) {
						matches.add(build(Collections.singletonList(line), entry));
						usedLines.add(line);
						usedEntries.add(entry);
						break;
					}
				}
			}
		}

		// 2. a transfer plus its charge (and VAT) booked as one payment voucher
		for (BookEntry entry : entries) {
			if (usedEntries.contains(entry) || !entry.isMoneyOut()) {
				continue;
			}
			for (StatementLine main : lines) {
				if (usedLines.contains(main) || !main.isMoneyOut() || isCharge(main)
						|| main.getAmount().compareTo(entry.getAmount()) >= 0
						|| daysBetween(main.getTxnDate(), entry.getVoucherDate()) > DATE_TOLERANCE_DAYS) {
					continue;
				}
				List<StatementLine> group = withCharges(main, entry.getAmount().subtract(main.getAmount()), lines, usedLines);
				if (group != null) {
					matches.add(build(group, entry));
					usedLines.addAll(group);
					usedEntries.add(entry);
					break;
				}
			}
		}
		return matches;
	}

	/** The main line with one or two charge lines of the same day adding up to the difference, or null. */
	private static List<StatementLine> withCharges(StatementLine main, BigDecimal difference, List<StatementLine> lines,
			Set<StatementLine> used) {
		List<StatementLine> charges = new ArrayList<StatementLine>();
		List<StatementLine> others = new ArrayList<StatementLine>();
		for (StatementLine line : lines) {
			if (line != main && !used.contains(line) && line.isMoneyOut() && isCharge(line)
					&& line.getTxnDate().equals(main.getTxnDate())) {
				(shareReference(main, line) ? charges : others).add(line);
			}
		}
		// charges quoting the transfer's reference are tried first
		charges.addAll(others);

		for (StatementLine first : charges) {
			if (first.getAmount().compareTo(difference) == 0) {
				List<StatementLine> group = new ArrayList<StatementLine>();
				group.add(main);
				group.add(first);
				return group;
			}
		}
		for (int i = 0; i < charges.size(); i++) {
			for (int j = i + 1; j < charges.size(); j++) {
				if (charges.get(i).getAmount().add(charges.get(j).getAmount()).compareTo(difference) == 0) {
					List<StatementLine> group = new ArrayList<StatementLine>();
					group.add(main);
					group.add(charges.get(i));
					group.add(charges.get(j));
					return group;
				}
			}
		}
		return null;
	}

	private static ReconMatch build(List<StatementLine> lines, BookEntry entry) {
		ReconMatch match = new ReconMatch();
		match.getLines().addAll(lines);
		match.getEntries().add(entry);
		return match;
	}

	private static boolean isCharge(StatementLine line) {
		return line.getNarration() != null && CHARGE.matcher(line.getNarration()).find();
	}

	private static boolean shareReference(StatementLine a, StatementLine b) {
		if (a.getNarration() == null || b.getNarration() == null) {
			return false;
		}
		Matcher reference = REFERENCE.matcher(a.getNarration().replace('_', ' '));
		while (reference.find()) {
			if (b.getNarration().contains(reference.group())) {
				return true;
			}
		}
		return false;
	}

	private static long daysBetween(String first, String second) {
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
		format.setTimeZone(TimeZone.getTimeZone("UTC"));
		try {
			return Math.abs(format.parse(first).getTime() - format.parse(second).getTime()) / 86400000L;
		} catch (ParseException e) {
			throw new IllegalArgumentException("Invalid date " + first + " / " + second, e);
		}
	}
}
