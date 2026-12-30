package com.feedertech.common.serverlog;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * Audit trail for console log access.
 *
 * Deliberately self-contained: this package must be deployable on its own,
 * without the Server File Check module, so it carries its own audit write
 * rather than borrowing one.
 */
@Repository
public class ServerLogDAOImpl implements ServerLogDAO {

	private static final Logger LOGGER = LoggerFactory.getLogger(ServerLogDAOImpl.class);

	/** Set once the full insert is found to be unsupported on this database. */
	private volatile boolean useMinimalInsert = false;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	/**
	 * Writes the audit row. A failure is logged but never propagated - the
	 * audit trail must not be able to break the action it is recording.
	 *
	 * Older installations of this schema have only employee_id, log_date and
	 * log_description on user_log, so a failed full insert falls back to the
	 * minimal form once and remembers the choice.
	 */
	@Override
	public void logLookup(String userId, String description, String userIp) {

		if (!useMinimalInsert) {
			try {
				jdbcTemplate.update(ServerLogQueryUtil.INSERT_LOOKUP_LOG,
						new Object[] { userId, description, userIp });
				return;
			} catch (DataAccessException e) {
				LOGGER.warn("Full user_log insert failed; falling back to the minimal column set", e);
				useMinimalInsert = true;
			}
		}

		try {
			jdbcTemplate.update(ServerLogQueryUtil.INSERT_LOOKUP_LOG_MINIMAL,
					new Object[] { userId, description });
		} catch (DataAccessException e) {
			LOGGER.warn("Could not write console log audit row for user {}: {}", userId, description, e);
		}
	}

}
