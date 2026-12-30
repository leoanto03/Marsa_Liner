package com.feedertech.finance.transaction.approvals.prepaidexpenses;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PrepaidExpensesResultBean extends BasicResultBean {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private PrepaidExpensesBean prepaidExpensesBean;
	private List<PrepaidExpensesBean> lPrepaidExpensesBean;
	private String approvalDate;
	private String filename;
	
	public PrepaidExpensesBean getPrepaidExpensesBean() {
		return prepaidExpensesBean;
	}
	public void setPrepaidExpensesBean(PrepaidExpensesBean prepaidExpensesBean) {
		this.prepaidExpensesBean = prepaidExpensesBean;
	}
	public List<PrepaidExpensesBean> getlPrepaidExpensesBean() {
		return lPrepaidExpensesBean;
	}
	public void setlPrepaidExpensesBean(List<PrepaidExpensesBean> lPrepaidExpensesBean) {
		this.lPrepaidExpensesBean = lPrepaidExpensesBean;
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
