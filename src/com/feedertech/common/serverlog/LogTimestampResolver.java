package com.feedertech.common.serverlog;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Works out a wall-clock time for each line of a Tomcat console log.
 *
 * catalina.out mixes three kinds of line:
 *
 *   1. Tomcat's own lines, which carry a real date:
 *        03-Aug-2026 10:15:22.123 INFO [main] org.apache.catalina...
 *   2. Application lines written through the logback STDOUT appender, whose
 *      pattern is "%-4relative [%thread] %-5level %class - %msg" - the leading
 *      number is milliseconds since the JVM started, not a date:
 *        45231 [http-nio-8082-exec-3] ERROR com.feedertech.Foo - failed
 *   3. Bare System.out.println output and stack traces, with nothing at all.
 *
 * Because both kinds are appended to one stream in chronological order, a dated
 * line sitting next to a relative line pins the JVM start:
 *
 *        jvmStart = (wall clock of the dated line) - (relative of the nearby line)
 *
 * Once jvmStart is known, every relative line in that run converts exactly.
 * Lines of the third kind inherit the time of the line above them, which is
 * correct for stack traces since they are emitted with their header.
 *
 * A restart shows up as the relative counter jumping backwards; that begins a
 * new run and the anchor is re-established from the next dated line.
 *
 * This class is not thread safe - one instance per read pass.
 */
public class LogTimestampResolver {

	/** Leading "12345 [thread-name]" produced by %relative followed by %thread. */
	private static final Pattern RELATIVE = Pattern.compile("^\\s*(\\d{1,12})\\s+\\[");

	/** Tomcat's own format, e.g. 03-Aug-2026 10:15:22.123 */
	private static final Pattern TOMCAT_DATE =
			Pattern.compile("^\\s*(\\d{2}-[A-Za-z]{3}-\\d{4} \\d{2}:\\d{2}:\\d{2}[.,]\\d{3})");

	/** Logback %d default, e.g. 2026-08-03 10:15:22,123 */
	private static final Pattern ISO_DATE =
			Pattern.compile("^\\s*(\\d{4}-\\d{2}-\\d{2}[ T]\\d{2}:\\d{2}:\\d{2}(?:[.,]\\d{1,3})?)");

	/** Older Tomcat/JULI format, e.g. Aug 03, 2026 10:15:22 AM */
	private static final Pattern JULI_DATE =
			Pattern.compile("^\\s*([A-Za-z]{3} \\d{2}, \\d{4} \\d{1,2}:\\d{2}:\\d{2} [AP]M)");

	/**
	 * Time with no date, produced by the common logback pattern
	 * "%d{HH:mm:ss.SSS}", e.g. 14:23:45.123
	 *
	 * The calendar date has to come from elsewhere - see currentDayMillis.
	 */
	private static final Pattern TIME_ONLY =
			Pattern.compile("^\\s*(\\d{2}):(\\d{2}):(\\d{2})(?:[.,](\\d{1,3}))?\\b");

	/**
	 * A relative value this much lower than the previous one means the JVM
	 * restarted rather than the log simply jumping about.
	 */
	private static final long RESTART_DROP_MS = 60_000L;

	/**
	 * How many lines a dated line stays usable as an anchor. Tomcat emits dated
	 * and relative lines close together at startup, so a short window keeps the
	 * estimate tight.
	 */
	private static final int ANCHOR_WINDOW_LINES = 40;

	/** Estimated JVM start for the run currently being read; 0 when unknown. */
	private long jvmStartMillis = 0L;

	/** Most recent real date seen, and how many lines back it was. */
	private long pendingDateMillis = 0L;
	private int linesSincePendingDate = Integer.MAX_VALUE;

	/** Previous relative value, used to spot a restart. */
	private long previousRelative = -1L;

	/** Timestamp carried down to continuation lines that have none of their own. */
	private long lastResolvedMillis = 0L;

	/**
	 * Midnight of the day the log is currently on, used to place lines that
	 * carry a time but no date. Established from the first fully dated line and
	 * rolled forward whenever the clock goes backwards.
	 */
	private long currentDayMillis = 0L;

	/** Time of day, in millis, of the last time-only line seen. */
	private long lastTimeOfDay = -1L;

	/**
	 * A clock going backwards by more than this is treated as midnight having
	 * passed rather than as lines arriving out of order.
	 */
	private static final long MIDNIGHT_TOLERANCE_MS = 60_000L;

	/** How the timestamp on the most recent line was obtained. */
	private Origin lastOrigin = Origin.NONE;

	public enum Origin {
		/** Read directly from a date printed on the line. */
		EXACT,
		/** Computed from %relative plus the estimated JVM start. */
		DERIVED,
		/** Inherited from the preceding line, e.g. a stack trace body. */
		INHERITED,
		/** No basis for a timestamp. */
		NONE
	}

	/**
	 * Resolves the wall-clock time of one line, in stream order.
	 *
	 * Must be called for every line in sequence - the resolver carries state
	 * between calls.
	 *
	 * @return epoch millis, or 0 when the line cannot be placed in time
	 */
	public long resolve(String line) {

		if (line == null) {
			lastOrigin = Origin.NONE;
			return 0L;
		}

		// 1. A full date on the line wins outright, and anchors what follows.
		long exact = parseExactDate(line);
		if (exact > 0L) {
			pendingDateMillis = exact;
			linesSincePendingDate = 0;
			currentDayMillis = startOfDay(exact);
			lastTimeOfDay = exact - currentDayMillis;
			lastResolvedMillis = exact;
			lastOrigin = Origin.EXACT;
			return exact;
		}

		linesSincePendingDate++;

		// 2. A time with no date, from a "%d{HH:mm:ss.SSS}" pattern. The day
		//    comes from the last fully dated line; if the clock has gone
		//    backwards the log has crossed midnight, so roll the day forward.
		long timeOfDay = parseTimeOnly(line);
		if (timeOfDay >= 0L) {
			if (currentDayMillis <= 0L) {
				// Nothing has established which day this is yet.
				lastOrigin = Origin.NONE;
				return 0L;
			}
			if (lastTimeOfDay >= 0L && timeOfDay + MIDNIGHT_TOLERANCE_MS < lastTimeOfDay) {
				currentDayMillis += 86_400_000L;
			}
			lastTimeOfDay = timeOfDay;
			lastResolvedMillis = currentDayMillis + timeOfDay;
			lastOrigin = Origin.EXACT;
			return lastResolvedMillis;
		}

		// 3. A %relative line: convert it, and use it to pin the JVM start
		//    if a dated line was seen nearby.
		Matcher rel = RELATIVE.matcher(line);
		if (rel.find()) {
			long relative = Long.parseLong(rel.group(1));

			boolean restarted = previousRelative >= 0
					&& relative + RESTART_DROP_MS < previousRelative;
			if (restarted) {
				jvmStartMillis = 0L;
			}
			previousRelative = relative;

			if (pendingDateMillis > 0L && linesSincePendingDate <= ANCHOR_WINDOW_LINES) {
				// The dated line and this one are adjacent in the stream, so
				// they happened at essentially the same moment.
				jvmStartMillis = pendingDateMillis - relative;

				// Consume the anchor. Without this, every later relative line
				// would re-derive jvmStart from the same dated line using its
				// own relative value, which collapses all of them onto that
				// one timestamp instead of spacing them out. Each dated line
				// anchors exactly once, from the relative line nearest to it.
				pendingDateMillis = 0L;
			}

			if (jvmStartMillis > 0L) {
				lastResolvedMillis = jvmStartMillis + relative;
				lastOrigin = Origin.DERIVED;
				return lastResolvedMillis;
			}

			lastOrigin = Origin.NONE;
			return 0L;
		}

		// 4. Continuation line - stack trace body, bare println, wrapped text.
		if (lastResolvedMillis > 0L) {
			lastOrigin = Origin.INHERITED;
			return lastResolvedMillis;
		}

		lastOrigin = Origin.NONE;
		return 0L;
	}

	/** How the last resolved timestamp was arrived at. */
	public Origin getLastOrigin() {
		return lastOrigin;
	}

	/** Estimated JVM start for the run being read, or 0 when not yet known. */
	public long getJvmStartMillis() {
		return jvmStartMillis;
	}

	/**
	 * Seeds the resolver with a known JVM start time. Useful when reading the
	 * tail of a live log, where the running server's start time is known
	 * exactly and no dated anchor may appear in the slice being read.
	 */
	public void seedJvmStart(long millis) {
		if (millis > 0L && jvmStartMillis == 0L) {
			jvmStartMillis = millis;
		}
	}

	/* ── Date parsing ───────────────────────────────────────────────── */

	private long parseExactDate(String line) {

		Matcher m = TOMCAT_DATE.matcher(line);
		if (m.find()) {
			return parse(m.group(1).replace(',', '.'), "dd-MMM-yyyy HH:mm:ss.SSS");
		}

		m = ISO_DATE.matcher(line);
		if (m.find()) {
			String text = m.group(1).replace('T', ' ').replace(',', '.');
			return text.indexOf('.') > 0
					? parse(text, "yyyy-MM-dd HH:mm:ss.SSS")
					: parse(text, "yyyy-MM-dd HH:mm:ss");
		}

		m = JULI_DATE.matcher(line);
		if (m.find()) {
			return parse(m.group(1), "MMM dd, yyyy hh:mm:ss a");
		}

		return 0L;
	}

	/**
	 * Reads a leading "HH:mm:ss" or "HH:mm:ss.SSS" as milliseconds into the
	 * day, or -1 when the line does not start with one.
	 *
	 * Guards against matching things that merely look like a clock, such as a
	 * duration or a bare number sequence, by rejecting impossible values.
	 */
	private long parseTimeOnly(String line) {
		Matcher m = TIME_ONLY.matcher(line);
		if (!m.find()) {
			return -1L;
		}
		int hour = Integer.parseInt(m.group(1));
		int minute = Integer.parseInt(m.group(2));
		int second = Integer.parseInt(m.group(3));
		if (hour > 23 || minute > 59 || second > 59) {
			return -1L;
		}
		long millis = 0L;
		if (m.group(4) != null) {
			// Pad so "5" reads as 500ms rather than 5ms.
			String frac = (m.group(4) + "00").substring(0, 3);
			millis = Integer.parseInt(frac);
		}
		return ((hour * 60L + minute) * 60L + second) * 1000L + millis;
	}

	/** Midnight of the day the given instant falls on, in the server's zone. */
	private long startOfDay(long millis) {
		java.util.Calendar cal = java.util.Calendar.getInstance();
		cal.setTimeInMillis(millis);
		cal.set(java.util.Calendar.HOUR_OF_DAY, 0);
		cal.set(java.util.Calendar.MINUTE, 0);
		cal.set(java.util.Calendar.SECOND, 0);
		cal.set(java.util.Calendar.MILLISECOND, 0);
		return cal.getTimeInMillis();
	}

	/**
	 * Seeds the calendar day for logs whose lines carry a time but no date.
	 * The log file's own last-modified date is a reasonable starting point when
	 * the slice being read contains no fully dated line.
	 */
	public void seedDay(long millis) {
		if (millis > 0L && currentDayMillis == 0L) {
			currentDayMillis = startOfDay(millis);
		}
	}

	/**
	 * Parses with an explicit English locale: month abbreviations in Tomcat's
	 * output are always English regardless of the server's default locale.
	 */
	private long parse(String text, String pattern) {
		try {
			SimpleDateFormat fmt = new SimpleDateFormat(pattern, Locale.ENGLISH);
			fmt.setLenient(false);
			return fmt.parse(text).getTime();
		} catch (ParseException e) {
			return 0L;
		} catch (NumberFormatException e) {
			return 0L;
		}
	}

}
