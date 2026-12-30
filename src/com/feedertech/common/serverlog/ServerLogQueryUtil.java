package com.feedertech.common.serverlog;

/**
 * SQL used by the console log module.
 *
 * The module reads no business data - the only statement here writes the audit
 * trail of who looked at which log.
 */
public class ServerLogQueryUtil {

	/** Follows the audit convention already used elsewhere for user_log. */
	public static final String INSERT_LOOKUP_LOG =
			"insert into user_log(employee_id, log_date, log_description, action_type, userip) "
			+ "values (?, now(), ?, 'VIEW', ?)";

	/**
	 * Fallback for installations whose user_log has only the three original
	 * columns. Used automatically if the full insert fails.
	 */
	public static final String INSERT_LOOKUP_LOG_MINIMAL =
			"insert into user_log(employee_id, log_date, log_description) values (?, now(), ?)";

}
