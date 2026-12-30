package com.feedertech.reports.finance.cashBook;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CashBookResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private CashBook objCashBook = new CashBook();

	private List<CashBook> lCashBook;
	private List<CashBook> lAccountList;

	public CashBook getObjCashBook() {
		return objCashBook;
	}

	public void setObjCashBook(CashBook objCashBook) {
		this.objCashBook = objCashBook;
	}

	public List<CashBook> getlCashBook() {
		return lCashBook;
	}

	public void setlCashBook(List<CashBook> lCashBook) {
		this.lCashBook = lCashBook;
	}

	public List<CashBook> getlAccountList() {
		return lAccountList;
	}

	public void setlAccountList(List<CashBook> lAccountList) {
		this.lAccountList = lAccountList;
	}

}