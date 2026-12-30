package com.feedertech.finance.invoice.storageinvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class StorageInvoiceResultBean  extends BasicResultBean implements Serializable{
	
	private List<StorageInvoiceBean> lCountryBean;
	
	private List<String> errorList;

	public List<String> getErrorList() {
		return errorList;
	}

	public void setErrorList(List<String> errorList) {
		this.errorList = errorList;
	}

	public List<StorageInvoiceBean> getlCountryBean() {
		return lCountryBean;
	}

	public void setlCountryBean(List<StorageInvoiceBean> lCountryBean) {
		this.lCountryBean = lCountryBean;
	}

}
