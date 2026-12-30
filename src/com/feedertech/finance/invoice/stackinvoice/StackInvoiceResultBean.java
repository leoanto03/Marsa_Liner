package com.feedertech.finance.invoice.stackinvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class StackInvoiceResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<StackInvoiceBean> lStackInvoiceBean;
	private PrintStackInvoiceBean printStackInvoiceBean;
	private List<StackInvoiceBean> lBean;

	
	

	public List<StackInvoiceBean> getlBean() {
		return lBean;
	}

	public void setlBean(List<StackInvoiceBean> lBean) {
		this.lBean = lBean;
	}

	public List<StackInvoiceBean> getlStackInvoiceBean() {
		return lStackInvoiceBean;
	}

	public void setlStackInvoiceBean(List<StackInvoiceBean> lStackInvoiceBean) {
		this.lStackInvoiceBean = lStackInvoiceBean;
	}

	public PrintStackInvoiceBean getPrintStackInvoiceBean() {
		return printStackInvoiceBean;
	}

	public void setPrintStackInvoiceBean(PrintStackInvoiceBean printStackInvoiceBean) {
		this.printStackInvoiceBean = printStackInvoiceBean;
	}

}
