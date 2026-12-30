package com.feedertech.master.fileoverride;

import java.io.Serializable;

/**
 * The outcome of a single uploaded file within one upload request. A request can carry several files and each one
 * succeeds or fails on its own, so the screen can show a line per file rather than one all-or-nothing message.
 */
public class FileOverrideResultItem implements Serializable {

	private static final long serialVersionUID = 1L;

	private String fileName;
	private boolean success;
	private String message;
	private String targetPath;
	private String backupPath;
	private long fileSize;
	private String warning;

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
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

	public String getWarning() {
		return warning;
	}

	public void setWarning(String warning) {
		this.warning = warning;
	}

}
