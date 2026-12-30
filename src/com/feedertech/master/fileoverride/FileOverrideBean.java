package com.feedertech.master.fileoverride;

import java.io.Serializable;

/**
 * One row of file_override_log - a single JS/JSP file that was pushed over the copy already deployed under the
 * webapps base. backupPath is where the file that was replaced was kept, so it can be restored by hand if needed.
 */
public class FileOverrideBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private String fileOverrideLogId;
	private String fileName;
	private String targetPath;
	private String backupPath;
	private long fileSize;
	private Long previousFileSize;
	private String uploadedBy;
	private String uploadedOn;
	private String ipAddress;

	public String getFileOverrideLogId() {
		return fileOverrideLogId;
	}

	public void setFileOverrideLogId(String fileOverrideLogId) {
		this.fileOverrideLogId = fileOverrideLogId;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getTargetPath() {
		return targetPath;
	}

	public void setTargetPath(String targetPath) {
		this.targetPath = targetPath;
	}

	public String getBackupPath() {
		return backupPath;
	}

	public void setBackupPath(String backupPath) {
		this.backupPath = backupPath;
	}

	public long getFileSize() {
		return fileSize;
	}

	public void setFileSize(long fileSize) {
		this.fileSize = fileSize;
	}

	public Long getPreviousFileSize() {
		return previousFileSize;
	}

	public void setPreviousFileSize(Long previousFileSize) {
		this.previousFileSize = previousFileSize;
	}

	public String getUploadedBy() {
		return uploadedBy;
	}

	public void setUploadedBy(String uploadedBy) {
		this.uploadedBy = uploadedBy;
	}

	public String getUploadedOn() {
		return uploadedOn;
	}

	public void setUploadedOn(String uploadedOn) {
		this.uploadedOn = uploadedOn;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

}
