package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import java.io.Serializable;

/** One Marsa attachment (a quotation_files row) that still has to be sent to Petra. */
@SuppressWarnings("serial")
public class PetraFileBean implements Serializable {

	private int seqNo;
	private String fileName;
	private String filePath;

	public int getSeqNo() { return seqNo; }
	public void setSeqNo(int seqNo) { this.seqNo = seqNo; }
	public String getFileName() { return fileName; }
	public void setFileName(String fileName) { this.fileName = fileName; }
	public String getFilePath() { return filePath; }
	public void setFilePath(String filePath) { this.filePath = filePath; }
}
