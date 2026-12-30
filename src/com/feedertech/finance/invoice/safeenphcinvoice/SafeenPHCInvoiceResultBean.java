package com.feedertech.finance.invoice.safeenphcinvoice;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SafeenPHCInvoiceResultBean extends BasicResultBean {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<SafeenPHCInvoiceBean> lPHCInvoiceBean;

	private SafeenPHCInvoiceBean phcInvoice;
	
	private List<SafeenPHCInvoiceBean> lBulkInvBean;

	private String activity;
	
	private String service;
	
	private String company;
	
	private String status;
	private List<SafeenPHCInvoiceBean> searchList;

	public String getActivity() {
		return activity;
	}

	public void setActivity(String activity) {
		this.activity = activity;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	public List<SafeenPHCInvoiceBean> getlPHCInvoiceBean() {
		return lPHCInvoiceBean;
	}

	public void setlPHCInvoiceBean(List<SafeenPHCInvoiceBean> lPHCInvoiceBean) {
		this.lPHCInvoiceBean = lPHCInvoiceBean;
	}

	public SafeenPHCInvoiceBean getPhcInvoice() {
		return phcInvoice;
	}

	public void setPhcInvoice(SafeenPHCInvoiceBean phcInvoice) {
		this.phcInvoice = phcInvoice;
	}

	public List<SafeenPHCInvoiceBean> getlBulkInvBean() {
		return lBulkInvBean;
	}

	public void setlBulkInvBean(List<SafeenPHCInvoiceBean> lBulkInvBean) {
		this.lBulkInvBean = lBulkInvBean;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<SafeenPHCInvoiceBean> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<SafeenPHCInvoiceBean> searchList) {
		this.searchList = searchList;
	}
}
