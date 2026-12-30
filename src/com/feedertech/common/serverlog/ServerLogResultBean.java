package com.feedertech.common.serverlog;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

/** Response for a log listing or a log read. */
public class ServerLogResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	/** Populated by the list call. */
	private List<ServerLogFileInfo> files = new ArrayList<ServerLogFileInfo>();

	/** Populated by the read call. */
	private List<ServerLogLine> lines = new ArrayList<ServerLogLine>();

	private String path;
	private String mode;

	private long fileSizeBytes;
	private String fileSizeText;

	/** Lines scanned to build this response. */
	private long linesScanned;

	/** Lines returned. */
	private int lineCount;

	/** True when the scan stopped at its budget before reaching the end. */
	private boolean scanTruncated;

	/** Derived time of the first and last returned line. */
	private String firstTimestamp;
	private String lastTimestamp;

	/** Exact start time of the currently running JVM, for reference. */
	private String serverStarted;

	/** How many returned lines got an exact vs a derived timestamp. */
	private int exactCount;
	private int derivedCount;
	private int undatedCount;

	private long elapsedMs;

	public List<ServerLogFileInfo> getFiles() {
		return files;
	}

	public void setFiles(List<ServerLogFileInfo> files) {
		this.files = files;
	}

	public List<ServerLogLine> getLines() {
		return lines;
	}

	public void setLines(List<ServerLogLine> lines) {
		this.lines = lines;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public long getFileSizeBytes() {
		return fileSizeBytes;
	}

	public void setFileSizeBytes(long fileSizeBytes) {
		this.fileSizeBytes = fileSizeBytes;
	}

	public String getFileSizeText() {
		return fileSizeText;
	}

	public void setFileSizeText(String fileSizeText) {
		this.fileSizeText = fileSizeText;
	}

	public long getLinesScanned() {
		return linesScanned;
	}

	public void setLinesScanned(long linesScanned) {
		this.linesScanned = linesScanned;
	}

	public int getLineCount() {
		return lineCount;
	}

	public void setLineCount(int lineCount) {
		this.lineCount = lineCount;
	}

	public boolean isScanTruncated() {
		return scanTruncated;
	}

	public void setScanTruncated(boolean scanTruncated) {
		this.scanTruncated = scanTruncated;
	}

	public String getFirstTimestamp() {
		return firstTimestamp;
	}

	public void setFirstTimestamp(String firstTimestamp) {
		this.firstTimestamp = firstTimestamp;
	}

	public String getLastTimestamp() {
		return lastTimestamp;
	}

	public void setLastTimestamp(String lastTimestamp) {
		this.lastTimestamp = lastTimestamp;
	}

	public String getServerStarted() {
		return serverStarted;
	}

	public void setServerStarted(String serverStarted) {
		this.serverStarted = serverStarted;
	}

	public int getExactCount() {
		return exactCount;
	}

	public void setExactCount(int exactCount) {
		this.exactCount = exactCount;
	}

	public int getDerivedCount() {
		return derivedCount;
	}

	public void setDerivedCount(int derivedCount) {
		this.derivedCount = derivedCount;
	}

	public int getUndatedCount() {
		return undatedCount;
	}

	public void setUndatedCount(int undatedCount) {
		this.undatedCount = undatedCount;
	}

	public long getElapsedMs() {
		return elapsedMs;
	}

	public void setElapsedMs(long elapsedMs) {
		this.elapsedMs = elapsedMs;
	}

}
