package com.feedertech.finance.invoice.eInvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.controlscreen.vendormaster.VendorMasterDTOBean;

public class EInvoiceResultBean extends BasicResultBean implements Serializable {

	private List listCountryCodeList;

	private EInvoiceBean objEInvoiceBean;

	public List getListCountryCodeList() {
		return listCountryCodeList;
	}

	public void setListCountryCodeList(List listCountryCodeList) {
		this.listCountryCodeList = listCountryCodeList;
	}

	public EInvoiceBean getObjEInvoiceBean() {
		return objEInvoiceBean;
	}

	public void setObjEInvoiceBean(EInvoiceBean objEInvoiceBean) {
		this.objEInvoiceBean = objEInvoiceBean;
	}
	
	
	
}
