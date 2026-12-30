package com.feedertech.finance.invoice.df;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DFResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<DFBean> tfList;
	private List<DFBean> tfList1;
	private List<DFBean> tfList2;
	private List<DFBean> tfList3;
	private List<DFBean> invList;
	private List<DFBean> invList1;
	private List<DFBean> invList2;
	private List<DFBean> invList3;
	private List<DFBean> exinvList;
	private List<DFBean> exinvList1;
	private List<DFBean> exinvList2;
	private List<DFBean> exinvList3;
	private String fileName;
	private String filePath;
	private String number;
	private double provamt;
	private String journalNo;
	private String exc_jv_number;
	private List<DFBean> tfBoxList;
	private String exc_quot;
	private String updatedSailingDate;

	
	
	public String getUpdatedSailingDate() {
		return updatedSailingDate;
	}

	public void setUpdatedSailingDate(String updatedSailingDate) {
		this.updatedSailingDate = updatedSailingDate;
	}

	public String getExc_quot() {
		return exc_quot;
	}

	public void setExc_quot(String exc_quot) {
		this.exc_quot = exc_quot;
	}

	public List<DFBean> getExinvList() {
		return exinvList;
	}

	public void setExinvList(List<DFBean> exinvList) {
		this.exinvList = exinvList;
	}

	public List<DFBean> getExinvList1() {
		return exinvList1;
	}

	public void setExinvList1(List<DFBean> exinvList1) {
		this.exinvList1 = exinvList1;
	}

	public List<DFBean> getExinvList2() {
		return exinvList2;
	}

	public void setExinvList2(List<DFBean> exinvList2) {
		this.exinvList2 = exinvList2;
	}

	public List<DFBean> getExinvList3() {
		return exinvList3;
	}

	public void setExinvList3(List<DFBean> exinvList3) {
		this.exinvList3 = exinvList3;
	}

	public List<DFBean> getInvList3() {
		return invList3;
	}

	public void setInvList3(List<DFBean> invList3) {
		this.invList3 = invList3;
	}

	public List<DFBean> getTfList2() {
		return tfList2;
	}

	public void setTfList2(List<DFBean> tfList2) {
		this.tfList2 = tfList2;
	}

	public List<DFBean> getTfList3() {
		return tfList3;
	}

	public void setTfList3(List<DFBean> tfList3) {
		this.tfList3 = tfList3;
	}

	public List<DFBean> getInvList1() {
		return invList1;
	}

	public void setInvList1(List<DFBean> invList1) {
		this.invList1 = invList1;
	}

	public List<DFBean> getTfList1() {
		return tfList1;
	}

	public void setTfList1(List<DFBean> tfList1) {
		this.tfList1 = tfList1;
	}

	public List<DFBean> getTfBoxList() {
		return tfBoxList;
	}

	public void setTfBoxList(List<DFBean> tfBoxList) {
		this.tfBoxList = tfBoxList;
	}

	public String getExc_jv_number() {
		return exc_jv_number;
	}

	public void setExc_jv_number(String exc_jv_number) {
		this.exc_jv_number = exc_jv_number;
	}

	public String getJournalNo() {
		return journalNo;
	}

	public void setJournalNo(String journalNo) {
		this.journalNo = journalNo;
	}

	public double getProvamt() {
		return provamt;
	}

	public void setProvamt(double provamt) {
		this.provamt = provamt;
	}

	public List<DFBean> getInvList() {
		return invList;
	}

	public void setInvList(List<DFBean> invList) {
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

	public List<DFBean> getTfList() {
		return tfList;
	}

	public void setTfList(List<DFBean> tfList) {
		this.tfList = tfList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<DFBean> getInvList2() {
		return invList2;
	}

	public void setInvList2(List<DFBean> invList2) {
		this.invList2 = invList2;
	}

}
