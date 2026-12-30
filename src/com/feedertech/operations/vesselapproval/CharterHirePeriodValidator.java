package com.feedertech.operations.vesselapproval;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

/**
 * Save-time checks for the charter hire period grid on Vessel Approval.
 *
 * Periods are half-open [from_date, to_date): a period ends at the exact instant
 * the next one begins. Entering 30/06 23:59 followed by 01/07 00:00 leaves one
 * minute of the charter unpriced. The port-wise cost split runs arrival to
 * arrival straight through and never loses it, so the voyage total and the
 * port-wise/JV total cannot agree on any voyage crossing that boundary.
 *
 * Two rules, both server-side so neither save endpoint can bypass them:
 *
 *   1. periods must not overlap  - two periods covering the same instant is
 *                                  always wrong, and blends the daily rate
 *   2. no gap under an hour      - a one minute or one second gap can only be a
 *                                  typo. Genuine off-charter breaks are longer
 *                                  than an hour and stay allowed
 *
 * Returns a message rather than correcting the date: silently rewriting what the
 * user typed on a financial record leaves no trace of the original entry.
 */
public final class CharterHirePeriodValidator {

	/** Matches CommonUtil.DISPLAY_DATE_TIME_FORMAT, but 24-hour explicitly. */
	private static final String DATE_FORMAT = "dd/MM/yyyy HH:mm";

	/** Below this, a gap between consecutive periods can only be a data-entry artefact. */
	private static final long MIN_REAL_GAP_MILLIS = 60L * 60L * 1000L;

	private static final String STATUS_DELETED = "D";

	private CharterHirePeriodValidator() {
	}

	/**
	 * @return null when the grid is valid, otherwise the message to show the user.
	 */
	public static String validate(List<VACharterHireDTLBean> lChaterHireDTLBean) {

		if (lChaterHireDTLBean == null || lChaterHireDTLBean.isEmpty()) {
			return null;
		}

		List<Period> periods = new ArrayList<>();

		for (VACharterHireDTLBean row : lChaterHireDTLBean) {

			if (row == null || STATUS_DELETED.equalsIgnoreCase(StringUtils.trimToEmpty(row.getStatus()))) {
				continue;
			}

			String fromText = StringUtils.trimToEmpty(row.getFromDate());
			String toText = StringUtils.trimToEmpty(row.getToDate());

			if (StringUtils.isEmpty(fromText) || StringUtils.isEmpty(toText)) {
				return "Charter period is incomplete. Both From Date and To Date are required on every row.";
			}

			Date from = parse(fromText);
			Date to = parse(toText);

			if (from == null || to == null) {
				return "Charter period date '" + (from == null ? fromText : toText)
						+ "' is not a valid date and time. Expected dd/MM/yyyy HH:mm.";
			}

			if (!to.after(from)) {
				return "Charter period To Date (" + toText + ") must be later than From Date (" + fromText + ").";
			}

			periods.add(new Period(from, to, fromText, toText));
		}

		if (periods.size() < 2) {
			return null;
		}

		Collections.sort(periods, new Comparator<Period>() {
			@Override
			public int compare(Period a, Period b) {
				return a.from.compareTo(b.from);
			}
		});

		for (int i = 0; i < periods.size() - 1; i++) {

			Period current = periods.get(i);
			Period next = periods.get(i + 1);

			// half-open: next starting exactly at current.to is contiguous, not an overlap
			if (next.from.before(current.to)) {
				return "Charter periods overlap: " + current.fromText + " - " + current.toText + " and "
						+ next.fromText + " - " + next.toText
						+ ". Two periods cannot cover the same time; the earlier one must end when the next begins.";
			}

			long gapMillis = next.from.getTime() - current.to.getTime();

			if (gapMillis > 0 && gapMillis < MIN_REAL_GAP_MILLIS) {
				return "Charter period ending " + current.toText + " leaves a gap of " + describe(gapMillis)
						+ " before the next period starts " + next.fromText
						+ ". A period must end exactly when the next begins - set the To Date to " + next.fromText
						+ ". (If the vessel really was off charter in between, the break must be at least an hour.)";
			}
		}

		return null;
	}

	private static Date parse(String value) {
		try {
			SimpleDateFormat formatter = new SimpleDateFormat(DATE_FORMAT);
			formatter.setLenient(false);
			return formatter.parse(value);
		} catch (ParseException e) {
			return null;
		}
	}

	private static String describe(long millis) {
		long seconds = millis / 1000L;
		if (seconds < 60L) {
			return seconds + (seconds == 1L ? " second" : " seconds");
		}
		long minutes = seconds / 60L;
		return minutes + (minutes == 1L ? " minute" : " minutes");
	}

	private static final class Period {

		private final Date from;
		private final Date to;
		private final String fromText;
		private final String toText;

		private Period(Date from, Date to, String fromText, String toText) {
			this.from = from;
			this.to = to;
			this.fromText = fromText;
			this.toText = toText;
		}
	}
}
