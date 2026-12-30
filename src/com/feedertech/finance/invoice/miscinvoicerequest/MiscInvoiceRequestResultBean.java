package com.feedertech.finance.invoice.miscinvoicerequest;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class MiscInvoiceRequestResultBean  extends BasicResultBean implements Serializable{
	
	private List<MiscInvoiceRequestBean> lCountryBean;
	
	private List<String> errorList;

	public List<String> getErrorList() {
		return errorList;
	}

	public void setErrorList(List<String> errorList) {
		this.errorList = errorList;
	}

	public List<MiscInvoiceRequestBean> getlCountryBean() {
		return lCountryBean;
	}

	public void setlCountryBean(List<MiscInvoiceRequestBean> lCountryBean) {
		this.lCountryBean = lCountryBean;
	}

}
