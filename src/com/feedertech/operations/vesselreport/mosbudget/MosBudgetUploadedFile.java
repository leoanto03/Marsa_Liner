package com.feedertech.operations.vesselreport.mosbudget;

public class MosBudgetUploadedFile {

	private final String fileName;
	private final byte[] content;
	private final boolean rebuilt;

	public MosBudgetUploadedFile(String fileName, byte[] content, boolean rebuilt) {
		this.fileName = fileName;
		this.content = content;
		this.rebuilt = rebuilt;
	}

	public String getFileName() {
		return fileName;
	}

	public byte[] getContent() {
		return content;
	}

	/** True when the original file was not stored (uploads made before it was kept) and this one was rebuilt from the saved rows. */
	public boolean isRebuilt() {
		return rebuilt;
	}
}
