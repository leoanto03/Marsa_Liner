package com.feedertech.master.deploymentAlert;

/**
 * SQL for the Deployment Alert screen.
 *
 * Times are stored as timestamps but exchanged with the client as
 * "yyyy-MM-ddTHH:mm" strings, so every read formats with to_char and every
 * write casts the incoming string with CAST(... AS timestamp).
 */
public class DeploymentAlertQueryUtil {

	/** Present only after the setup script has run; guards every read/write. */
	public static final String CHECK_TABLE_READY =
			"SELECT EXISTS (SELECT 1 FROM information_schema.tables WHERE table_name = 'system_notice')";

	private static final String SELECT_COLS =
			" notice_id, message, severity, "
			+ " to_char(start_time,'YYYY-MM-DD\"T\"HH24:MI') AS start_time, "
			+ " to_char(end_time,'YYYY-MM-DD\"T\"HH24:MI')   AS end_time, "
			+ " active, created_by, "
			+ " to_char(created_dt,'YYYY-MM-DD HH24:MI')      AS created_dt, "
			+ " modified_by, "
			+ " to_char(modified_dt,'YYYY-MM-DD HH24:MI')     AS modified_dt ";

	/** Poller: the one notice that should be on screen right now. */
	public static final String GET_ACTIVE =
			"SELECT" + SELECT_COLS + ", "
			+ " 'Active' AS status_label "
			+ " FROM system_notice "
			+ " WHERE active = 'Y' AND now() BETWEEN start_time AND end_time "
			+ " ORDER BY notice_id DESC LIMIT 1";

	/** Admin screen: the latest enabled notice, whether or not its window is open yet. */
	public static final String GET_CURRENT =
			"SELECT" + SELECT_COLS
			+ " FROM system_notice "
			+ " WHERE active = 'Y' "
			+ " ORDER BY notice_id DESC LIMIT 1";

	/** Admin screen history, with a friendly status for each row. */
	public static final String GET_HISTORY =
			"SELECT" + SELECT_COLS + ", "
			+ " CASE WHEN active = 'N' THEN 'Disabled' "
			+ "      WHEN now() < start_time THEN 'Scheduled' "
			+ "      WHEN now() > end_time   THEN 'Expired' "
			+ "      ELSE 'Active' END AS status_label "
			+ " FROM system_notice "
			+ " ORDER BY notice_id DESC LIMIT 20";

	public static final String GET_BY_ID =
			"SELECT" + SELECT_COLS
			+ " FROM system_notice WHERE notice_id = :noticeId";

	/** Only one notice is ever active; enabling a new one retires the rest. */
	public static final String DEACTIVATE_ALL_ACTIVE =
			"UPDATE system_notice SET active = 'N', modified_by = :modifiedBy, modified_dt = now() "
			+ " WHERE active = 'Y'";

	public static final String INSERT =
			"INSERT INTO system_notice (message, severity, start_time, end_time, active, created_by, created_dt) "
			+ " VALUES (:message, :severity, CAST(:startTime AS timestamp), CAST(:endTime AS timestamp), 'Y', :createdBy, now()) "
			+ " RETURNING notice_id";

	public static final String DISABLE_ONE =
			"UPDATE system_notice SET active = 'N', modified_by = :modifiedBy, modified_dt = now() "
			+ " WHERE notice_id = :noticeId";
}
