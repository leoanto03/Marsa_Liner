package com.feedertech.master.fileoverride;

import java.util.List;

public interface FileOverrideDAO {

	void logFileOverride(String fileName, String targetPath, String backupPath, long fileSize, Long previousFileSize,
			String ipAddress);

	/** size of the last override of the same target path, or null when this is the first one */
	Long getLastOverrideSize(String targetPath);

	List<FileOverrideBean> getFileOverrideLogList();

}
