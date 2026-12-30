package com.feedertech.common.serverlog;

import java.io.Serializable;

/** A log file available to view or download. */
public class ServerLogFileInfo implements Serializable {

	private static final long serialVersionUID = 1L;

	private String name;
	private String fullPath;
	private long sizeBytes;
	private String sizeText;
	private String modified;
	private long modifiedMillis;

	/** True for .gz / .zip, which can only be scanned front to back. */
	private boolean compressed;

	/** True when this is the log the Console Error screen reads by default. */
	private boolean current;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getFullPath() {
		return fullPath;
	}

	public void setFullPath(String fullPath) {
		this.fullPath = fullPath;
	}

	public long getSizeBytes() {
		return sizeBytes;
	}

	public void setSizeBytes(long sizeBytes) {
		this.sizeBytes = sizeBytes;
	}

	public String getSizeText() {
		return sizeText;
	}

	public void setSizeText(String sizeText) {
		this.sizeText = sizeText;
	}

	public String getModified() {
		return modified;
	}

	public void setModified(String modified) {
		this.modified = modified;
	}

	public long getModifiedMillis() {
		return modifiedMillis;
	}

	public void setModifiedMillis(long modifiedMillis) {
		this.modifiedMillis = modifiedMillis;
	}

	public boolean isCompressed() {
		return compressed;
	}

	public void setCompressed(boolean compressed) {
		this.compressed = compressed;
	}

	public boolean isCurrent() {
		return current;
	}

	public void setCurrent(boolean current) {
		this.current = current;
	}

}
