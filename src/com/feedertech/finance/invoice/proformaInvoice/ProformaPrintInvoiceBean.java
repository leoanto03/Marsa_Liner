package com.feedertech.finance.invoice.proformaInvoice;

import java.util.List;


public class ProformaPrintInvoiceBean {
	private ProformaInvoiceResultBean objBulkInvoiceBean;

	public ProformaInvoiceResultBean getObjBulkInvoiceBean() {
		return objBulkInvoiceBean;
	}

	public void setObjBulkInvoiceBean(ProformaInvoiceResultBean objBulkInvoiceBean) {
		this.objBulkInvoiceBean = objBulkInvoiceBean;
	}

	private List<ProformaInvoiceResultBean> lBulkInvBean;

	public List<ProformaInvoiceResultBean> getlBulkInvBean() {
		return lBulkInvBean;
	}

	public void setlBulkInvBean(List<ProformaInvoiceResultBean> lBulkInvBean) {
		this.lBulkInvBean = lBulkInvBean;
	}

	
	
	
}
