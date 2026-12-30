package com.feedertech.finance.invoice.provisionalinvoice;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ProvisionalInvoiceResulBean extends BasicResultBean{
	private List<ProvisionalInvoiceBean> lProvisionalInvoiceList;

	public List<ProvisionalInvoiceBean> getlProvisionalInvoiceList() {
		return lProvisionalInvoiceList;
	}

	public void setlProvisionalInvoiceList(List<ProvisionalInvoiceBean> lProvisionalInvoiceList) {
		this.lProvisionalInvoiceList = lProvisionalInvoiceList;
	}
	
	
	
}
