package com.feedertech.finance.reports.auditTrial.quotation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class QuotationAuditTrialResultBean extends BasicResultBean implements Serializable {

	private List<SelectivityBean> employeeList;

	private List<QuotationAuditTrialBean> quotationList;

	public List<QuotationAuditTrialBean> getQuotationList() {
		return quotationList;
	}

	public void setQuotationList(List<QuotationAuditTrialBean> quotationList) {
		this.quotationList = quotationList;
	}

	public List<SelectivityBean> getEmployeeList() {
		return employeeList;
	}

	public void setEmployeeList(List<SelectivityBean> employeeList) {
		this.employeeList = employeeList;
	}

}
