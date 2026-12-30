package com.feedertech.finance.invoice.DirectBillingmiscinvoicerequest;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DirectMiscInvoiceResultBean extends BasicResultBean implements Serializable {

		
	private List<DirectMiscInvoiceBean> lCountryBean;
	
	private List<String> errorList;

	public List<DirectMiscInvoiceBean> getlCountryBean() {
		return lCountryBean;
	}

	public void setlCountryBean(List<DirectMiscInvoiceBean> lCountryBean) {
		this.lCountryBean = lCountryBean;
	}

	public List<String> getErrorList() {
		return errorList;
	}

	public void setErrorList(List<String> errorList) {
		this.errorList = errorList;
	}

	
	
	
	
	
}
