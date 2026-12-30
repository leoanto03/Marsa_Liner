package com.feedertech.master.crmCustomer;

import java.util.List;

public class CRMCustomerResultBean {
	
	private String filePath;
	private String file;
	public Boolean Success;
	public String message;
	public String invoiceType;
	
	private List<CRMCustomer> searchList;
	private List<CRMcustomerListBean> searchListNew;

	private List<CRMCustomer> headerList;

	private List<CRMCustomer> detailList;


	
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public String getFile() {
		return file;
	}
	public void setFile(String file) {
		this.file = file;
	}
	public Boolean getSuccess() {
		return Success;
	}
	public void setSuccess(Boolean success) {
		Success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public List<CRMCustomer> getSearchList() {
		return searchList;
	}
	public void setSearchList(List<CRMCustomer> searchList) {
		this.searchList = searchList;
	}
	public List<CRMCustomer> getHeaderList() {
		return headerList;
	}
	public void setHeaderList(List<CRMCustomer> headerList) {
		this.headerList = headerList;
	}
	public List<CRMCustomer> getDetailList() {
		return detailList;
	}
	public void setDetailList(List<CRMCustomer> detailList) {
		this.detailList = detailList;
	}
	public String getInvoiceType() {
		return invoiceType;
	}
	public void setInvoiceType(String invoiceType) {
		this.invoiceType = invoiceType;
	}
	public List<CRMcustomerListBean> getSearchListNew() {
		return searchListNew;
	}
	public void setSearchListNew(List<CRMcustomerListBean> searchListNew) {
		this.searchListNew = searchListNew;
	}
	

	

}
