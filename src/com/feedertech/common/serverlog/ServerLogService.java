package com.feedertech.common.serverlog;

import java.io.File;

public interface ServerLogService {

	/** Lists the log files in a directory, newest first. */
	ServerLogResultBean listLogs(ServerLogRequestBean bean, String userId, String userIp);

	/** Reads a slice of a log file, resolving a wall-clock time for each line. */
	ServerLogResultBean read(ServerLogRequestBean bean, String userId, String userIp);

	/**
	 * Validates a path for download and returns the file.
	 *
	 * @return the file, or null when the path is missing or not a readable file
	 */
	File resolveForDownload(String path, String userId, String userIp);

}
