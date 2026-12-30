package com.feedertech.common.serverlog;

public interface ServerLogDAO {

	/**
	 * Records that a user listed, read or downloaded a log.
	 *
	 * @param userId the acting user's employee id
	 * @param description what was accessed
	 * @param userIp the caller's address, or null when unavailable
	 */
	void logLookup(String userId, String description, String userIp);

}
