package com.feedertech.common.serverlog;

import java.io.Serializable;

/** One line of a log file, with the wall-clock time worked out for it. */
public class ServerLogLine implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 1-based line number within the file. */
	private long lineNo;

	private String text;

	/** Formatted timestamp, or blank when the line could not be placed. */
	private String timestamp;

	private long timestampMillis;

	/** EXACT, DERIVED, INHERITED or NONE - see LogTimestampResolver.Origin. */
	private String timeOrigin;

	public long getLineNo() {
		return lineNo;
	}

	public void setLineNo(long lineNo) {
		this.lineNo = lineNo;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

	public long getTimestampMillis() {
		return timestampMillis;
	}

	public void setTimestampMillis(long timestampMillis) {
		this.timestampMillis = timestampMillis;
	}

	public String getTimeOrigin() {
		return timeOrigin;
	}

	public void setTimeOrigin(String timeOrigin) {
		this.timeOrigin = timeOrigin;
	}

}
