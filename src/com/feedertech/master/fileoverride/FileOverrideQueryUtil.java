package com.feedertech.master.fileoverride;

public class FileOverrideQueryUtil {

	public static final String INSERT_FILE_OVERRIDE_LOG = "INSERT INTO file_override_log "
			+ "(file_name, target_path, backup_path, file_size, previous_file_size, uploaded_by, uploaded_on, ip_address) "
			+ "VALUES (:fileName, :targetPath, :backupPath, :fileSize, :previousFileSize, :uploadedBy, now(), :ipAddress)";

	/** size of the last override of the same target file, used to warn when a file suddenly shrinks */
	public static final String GET_LAST_OVERRIDE_SIZE = "SELECT file_size "
			+ "FROM   file_override_log "
			+ "WHERE  lower(target_path) = lower(:targetPath) "
			+ "ORDER  BY uploaded_on DESC, file_override_log_id DESC "
			+ "LIMIT  1";

	public static final String GET_FILE_OVERRIDE_LOG_LIST = "SELECT file_override_log_id, "
			+ "       file_name, "
			+ "       target_path, "
			+ "       backup_path, "
			+ "       file_size, "
			+ "       previous_file_size, "
			+ "       uploaded_by, "
			+ "       to_char(uploaded_on, 'DD-MM-YYYY HH24:MI:SS') AS uploaded_on, "
			+ "       ip_address "
			+ "FROM   file_override_log "
			+ "ORDER  BY uploaded_on DESC, file_override_log_id DESC "
			+ "LIMIT  100";

}
