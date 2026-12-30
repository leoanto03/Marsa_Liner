package com.feedertech.finance.transaction.approvals.interestCalculation;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class InterestCalculationResultBean extends BasicResultBean {

	private List<InterestCalculationBean> lLoanList;
	private String approvalDate;
	
	private String filename;


	public List<InterestCalculationBean> getlLoanList() {
		return lLoanList;
	}

	public void setlLoanList(List<InterestCalculationBean> lLoanList) {
		this.lLoanList = lLoanList;
	}

	public String getApprovalDate() {
		return approvalDate;
	}

	public void setApprovalDate(String approvalDate) {
		this.approvalDate = approvalDate;
	}

	

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}
	
	
	
}
