package com.feedertech.common.audit;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

/**
 * 2-Nov-2026 (Audit Log / Error Log): the date format of the screens ({@code dd/MM/yyyy}, what the application's date picker sends) and the half-open
 * range [from 00:00, day after "to" 00:00) the queries use - a range test on the raw timestamp column keeps the date index usable.
 */
final class AuditDates {

	private static final DateTimeFormatter IN = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
	private static final DateTimeFormatter OUT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
	static final int MAX_DAYS = 366;

	private AuditDates() {
	}

	/**
	 * @param from dd/MM/yyyy or empty, @param to dd/MM/yyyy or empty; both empty = today; one empty = the other day only
	 * @return {start, endExclusive}
	 */
	static Timestamp[] range(String from, String to) {
		LocalDate f = parse(from);
		LocalDate t = parse(to);
		if (f == null && t == null) {
			f = LocalDate.now();
			t = f;
		} else if (f == null) {
			f = t;
		} else if (t == null) {
			t = f;
		}
		if (t.isBefore(f)) {
			LocalDate swap = f;
			f = t;
			t = swap;
		}
		if (f.plusDays(MAX_DAYS).isBefore(t)) {
			throw new AuditApi.BadRequest("The date range is limited to one year - narrow From / To.");
		}
		return new Timestamp[] { Timestamp.valueOf(f.atStartOfDay()), Timestamp.valueOf(t.plusDays(1).atStartOfDay()) };
	}

	/** [today - days + 1 .. today] for the lists that default to the last N days */
	static Timestamp[] lastDays(int days) {
		LocalDate today = LocalDate.now();
		return new Timestamp[] { Timestamp.valueOf(today.minusDays(days - 1L).atStartOfDay()), Timestamp.valueOf(today.plusDays(1).atStartOfDay()) };
	}

	private static LocalDate parse(String s) {
		if (AuditText.isBlank(s)) {
			return null;
		}
		try {
			return LocalDate.parse(s.trim(), IN);
		} catch (Exception e) {
			throw new AuditApi.BadRequest("Date '" + AuditText.clean(s, 20) + "' is not valid - use dd/MM/yyyy.");
		}
	}

	static String format(Timestamp t) {
		return t == null ? null : LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(t.getTime()), java.time.ZoneId.systemDefault()).format(OUT);
	}
}
