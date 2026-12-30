package com.feedertech.mis.chairmanDashboard;

/**
 * Chairman's Dashboard constants.
 *
 * No form code on purpose: db/setup-2026-10-02-chairman-dashboard.sql finds the
 * menu row (MIS > Management) by its URL, app.mis.chairmanDashboard.view, and gives
 * it whatever code is free on that database.
 */
public final class ChairmanDashboardConstants {

	private ChairmanDashboardConstants() {
	}

	/* Where a vessel's map pin comes from -- the newest of the three wins. */
	public static final String SRC_NOON = "NOON";
	public static final String SRC_REPORT = "REPORT";
	public static final String SRC_SCHEDULE = "SCHEDULE";
	public static final String SRC_NONE = "NONE";

	/* What the vessel is doing at that pin. */
	public static final String STATE_AT_SEA = "AT_SEA";
	public static final String STATE_AT_ANCHOR = "AT_ANCHOR";
	public static final String STATE_IN_PORT = "IN_PORT";
	public static final String STATE_SAILED = "SAILED";
	public static final String STATE_UNKNOWN = "UNKNOWN";

	/* Port call status, one per voyage_port row of the current voyage. */
	public static final String CALL_DONE = "DONE";
	public static final String CALL_DONE_NO_REPORT = "DONE_NR";
	public static final String CALL_ANCHORAGE = "ANCHORAGE";
	public static final String CALL_IN_PORT = "IN_PORT";
	public static final String CALL_SCHED_IN = "SCHED_IN";
	public static final String CALL_SCHED_OUT = "SCHED_OUT";
	public static final String CALL_NEXT = "NEXT";
	public static final String CALL_UPCOMING = "UPCOMING";

	/* Pill tones used by the screen. */
	public static final String TONE_OK = "ok";
	public static final String TONE_WARN = "warn";
	public static final String TONE_BAD = "bad";
	public static final String TONE_INFO = "info";

	/** A noon report older than this is overdue (vessels report once a day). */
	public static final int NOON_OVERDUE_HOURS = 48;
	/** No noon report for this long counts as "no noon reports". */
	public static final int NOON_MISSING_DAYS = 7;
	/** A vessel at anchor / in port within this many degrees (about 36 nm) of a call is at that call. */
	public static final double NEAR_PORT_DEG = 0.6;
	/** Waiting at anchorage this long raises an attention item. */
	public static final int WAIT_ALERT_DAYS = 2;
	/** A completed call that waited this long before berthing is listed for information. */
	public static final int WAIT_INFO_DAYS = 3;
	/** Master's ETA later than the schedule by more than this is "behind schedule". */
	public static final int BEHIND_SCHEDULE_HOURS = 6;
	/** Window of the fleet "next port calls" list. */
	public static final int UPCOMING_DAYS = 7;
	/** A voyage whose first call is older than this is no longer anyone's current voyage. */
	public static final int CURRENT_VOYAGE_MAX_AGE_DAYS = 120;
}
