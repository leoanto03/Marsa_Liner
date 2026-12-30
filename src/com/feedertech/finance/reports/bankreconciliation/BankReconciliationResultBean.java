package com.feedertech.finance.reports.bankreconciliation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BankReconciliationResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<BankReconciliationBean> lDifferenceResultList;
	private List<BankReconciliationBean> lBookStatementList;
	private List<BankReconciliationBean> lBankStatementList;

	public List<BankReconciliationBean> getlDifferenceResultList() {
		return lDifferenceResultList;
	}

	public void setlDifferenceResultList(List<BankReconciliationBean> lDifferenceResultList) {
		this.lDifferenceResultList = lDifferenceResultList;
	}

	public List<BankReconciliationBean> getlBookStatementList() {
		return lBookStatementList;
	}

	public void setlBookStatementList(List<BankReconciliationBean> lBookStatementList) {
		this.lBookStatementList = lBookStatementList;
	}

	public List<BankReconciliationBean> getlBankStatementList() {
		return lBankStatementList;
	}

	public void setlBankStatementList(List<BankReconciliationBean> lBankStatementList) {
		this.lBankStatementList = lBankStatementList;
	}

}
