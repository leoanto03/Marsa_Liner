package com.feedertech.finance.invoice.phcinvoicenew;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PHCInvoiceNewResultBean extends BasicResultBean {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<PHCInvoiceNewBean> lPHCInvoiceBean;

	private PHCInvoiceNewBean phcInvoice;
	
	private List<PHCInvoiceNewBean> lBulkInvBean;

	private String activity;
	
	private String service;
	
	private String company;
	
	private String status;
	private List<PHCInvoiceNewBean> searchList;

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
	
	public List<PHCInvoiceNewBean> getlPHCInvoiceBean() {
		return lPHCInvoiceBean;
	}

	public void setlPHCInvoiceBean(List<PHCInvoiceNewBean> lPHCInvoiceBean) {
		this.lPHCInvoiceBean = lPHCInvoiceBean;
	}

	public PHCInvoiceNewBean getPhcInvoice() {
		return phcInvoice;
	}

	public void setPhcInvoice(PHCInvoiceNewBean phcInvoice) {
		this.phcInvoice = phcInvoice;
	}

	public List<PHCInvoiceNewBean> getlBulkInvBean() {
		return lBulkInvBean;
	}

	public void setlBulkInvBean(List<PHCInvoiceNewBean> lBulkInvBean) {
		this.lBulkInvBean = lBulkInvBean;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<PHCInvoiceNewBean> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<PHCInvoiceNewBean> searchList) {
		this.searchList = searchList;
	}
}
