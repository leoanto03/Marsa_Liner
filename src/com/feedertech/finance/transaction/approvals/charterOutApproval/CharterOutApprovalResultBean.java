package com.feedertech.finance.transaction.approvals.charterOutApproval;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;



public class CharterOutApprovalResultBean extends BasicResultBean implements Serializable{
	
	private List<CharterOutApproval> invoiceList;
	private PrintCharterOutApprovalBean printInvoice;
	private List<PrintCharterOutApprovalBean> lBulkInvBean;

	public List<CharterOutApproval> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<CharterOutApproval> invoiceList) {
		this.invoiceList = invoiceList;
	}

	

	public PrintCharterOutApprovalBean getPrintInvoice() {
		return printInvoice;
	}

	public void setPrintInvoice(PrintCharterOutApprovalBean printInvoice) {
		this.printInvoice = printInvoice;
	}

	public List<PrintCharterOutApprovalBean> getlBulkInvBean() {
		return lBulkInvBean;
	}

	public void setlBulkInvBean(List<PrintCharterOutApprovalBean> lBulkInvBean) {
		this.lBulkInvBean = lBulkInvBean;
	}
	
	
	
}