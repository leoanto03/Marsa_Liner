package com.feedertech.finance.invoice.dfPurchaseLoad;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DFPurchaseLoadResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<DFPurchaseLoadBean> tfList;
	private List<DFPurchaseLoadBean> invList;
	private String fileName;
	private String filePath;
	private String number;
	private double provamt;
	private String journalNo;
	private String exc_jv_number;

	
	public String getJournalNo() {
		return journalNo;
	}

	public void setJournalNo(String journalNo) {
		this.journalNo = journalNo;
	}

	public String getExc_jv_number() {
		return exc_jv_number;
	}

	public void setExc_jv_number(String exc_jv_number) {
		this.exc_jv_number = exc_jv_number;
	}

	public double getProvamt() {
		return provamt;
	}

	public void setProvamt(double provamt) {
		this.provamt = provamt;
	}

	public List<DFPurchaseLoadBean> getInvList() {
		return invList;
	}

	public void setInvList(List<DFPurchaseLoadBean> invList) {
		this.invList = invList;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public List<DFPurchaseLoadBean> getTfList() {
		return tfList;
	}

	public void setTfList(List<DFPurchaseLoadBean> tfList) {
		this.tfList = tfList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
