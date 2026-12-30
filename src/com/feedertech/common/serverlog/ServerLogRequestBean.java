package com.feedertech.common.serverlog;

import java.io.Serializable;

/** What to read out of a log file. */
public class ServerLogRequestBean implements Serializable {

	private static final long serialVersionUID = 1L;

	/** Log file to read. Blank means the default console log. */
	private String path;

	/** Directory to enumerate when listing available logs. */
	private String directory;

	/**
	 * TAIL   - the last maxLines lines (default)
	 * HEAD   - the first maxLines lines
	 * RANGE  - lines whose derived time falls between fromDate and toDate
	 * AROUND - maxLines lines starting at the first line at or after fromDate
	 */
	private String mode;

	/** yyyy-MM-dd HH:mm:ss, or yyyy-MM-dd for a whole day. */
	private String fromDate;
	private String toDate;

	private int maxLines;

	/** Case-insensitive substring the line must contain. */
	private String search;

	/** Skip this many matching lines before collecting - used for paging back. */
	private long skip;

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getDirectory() {
		return directory;
	}

	public void setDirectory(String directory) {
		this.directory = directory;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public int getMaxLines() {
		return maxLines;
	}

	public void setMaxLines(int maxLines) {
		this.maxLines = maxLines;
	}

	public String getSearch() {
		return search;
	}

	public void setSearch(String search) {
		this.search = search;
	}

	public long getSkip() {
		return skip;
	}

	public void setSkip(long skip) {
		this.skip = skip;
	}

}
