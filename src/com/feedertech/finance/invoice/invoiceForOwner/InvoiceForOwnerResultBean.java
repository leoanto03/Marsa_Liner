package com.feedertech.finance.invoice.invoiceForOwner;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;



public class InvoiceForOwnerResultBean extends BasicResultBean implements Serializable{
	
	private List<InvoiceForOwner> invoiceList;
	private PrintInvoiceForOwnerBean printInvoice;
	private List<PrintInvoiceForOwnerBean> lBulkInvBean;

	public List<InvoiceForOwner> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<InvoiceForOwner> invoiceList) {
		this.invoiceList = invoiceList;
	}

	

	public PrintInvoiceForOwnerBean getPrintInvoice() {
		return printInvoice;
	}

	public void setPrintInvoice(PrintInvoiceForOwnerBean printInvoice) {
		this.printInvoice = printInvoice;
	}

	public List<PrintInvoiceForOwnerBean> getlBulkInvBean() {
		return lBulkInvBean;
	}

	public void setlBulkInvBean(List<PrintInvoiceForOwnerBean> lBulkInvBean) {
		this.lBulkInvBean = lBulkInvBean;
	}
	
	
	
}