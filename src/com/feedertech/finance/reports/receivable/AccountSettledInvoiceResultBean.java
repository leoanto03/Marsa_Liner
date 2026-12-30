package com.feedertech.finance.reports.receivable;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class AccountSettledInvoiceResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
	

	private List<AccountSettledInvoiceReportBean> accountSettledInvoiceList;

	private List<AccountSettledInvoiceReportBean> accountSettledInvoiceListAg;

	private List<AccountSettledInvoiceReportBean> companyList;
	private List<AccountSettledInvoiceReportBean> invoiceList;
	private List<AccountSettledInvoiceReportBean> mloList;

	public List<AccountSettledInvoiceReportBean> getAccountSettledInvoiceList() {
		return accountSettledInvoiceList;
	}

	public void setAccountSettledInvoiceList(List<AccountSettledInvoiceReportBean> accountSettledInvoiceList) {
		this.accountSettledInvoiceList = accountSettledInvoiceList;
	}

	public List<AccountSettledInvoiceReportBean> getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List<AccountSettledInvoiceReportBean> companyList) {
		this.companyList = companyList;
	}

	public List<AccountSettledInvoiceReportBean> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<AccountSettledInvoiceReportBean> invoiceList) {
		this.invoiceList = invoiceList;
	}

	public List<AccountSettledInvoiceReportBean> getMloList() {
		return mloList;
	}

	public void setMloList(List<AccountSettledInvoiceReportBean> mloList) {
		this.mloList = mloList;
	}

	public List<AccountSettledInvoiceReportBean> getAccountSettledInvoiceListAg() {
		return accountSettledInvoiceListAg;
	}

	public void setAccountSettledInvoiceListAg(List<AccountSettledInvoiceReportBean> accountSettledInvoiceListAg) {
		this.accountSettledInvoiceListAg = accountSettledInvoiceListAg;
	}

}
