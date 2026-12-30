package com.feedertech.reports.finance.generalLedger;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class GeneralLedgerResultBean extends BasicResultBean {
	
	
	private String filePath;
	private GeneralLedgerBean amt;
	private List<GeneralLedgerBean> lGeneralLedgerList;
	private List<GeneralLedgerBean> lGeneralLedgerAHList;
	private List<GeneralLedgerBean> lGeneralLedgerTransactionList;
	private GeneralLedgerBean objLedger1;
	private GeneralLedgerBean objLedger;
	private String filename;
	
	
	
	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public List<GeneralLedgerBean> getlGeneralLedgerList() {
		return lGeneralLedgerList;
	}

	public void setlGeneralLedgerList(List<GeneralLedgerBean> lGeneralLedgerList) {
		this.lGeneralLedgerList = lGeneralLedgerList;
	}

	public List<GeneralLedgerBean> getlGeneralLedgerAHList() {
		return lGeneralLedgerAHList;
	}

	public void setlGeneralLedgerAHList(List<GeneralLedgerBean> lGeneralLedgerAHList) {
		this.lGeneralLedgerAHList = lGeneralLedgerAHList;
	}

	public List<GeneralLedgerBean> getlGeneralLedgerTransactionList() {
		return lGeneralLedgerTransactionList;
	}

	public void setlGeneralLedgerTransactionList(List<GeneralLedgerBean> lGeneralLedgerTransactionList) {
		this.lGeneralLedgerTransactionList = lGeneralLedgerTransactionList;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public GeneralLedgerBean getAmt() {
		return amt;
	}

	public void setAmt(GeneralLedgerBean amt) {
		this.amt = amt;
	}

	public GeneralLedgerBean getObjLedger() {
		return objLedger;
	}

	public void setObjLedger(GeneralLedgerBean objLedger) {
		this.objLedger = objLedger;
	}

	public GeneralLedgerBean getObjLedger1() {
		return objLedger1;
	}

	public void setObjLedger1(GeneralLedgerBean objLedger1) {
		this.objLedger1 = objLedger1;
	}

}
