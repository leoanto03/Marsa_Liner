package com.feedertech.finance.invoice.generalInvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class GeneralInvoiceResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<GeneralInvoiceBean> lGeneralInvoiceList;
	private List<GeneralInvoiceBean> lEInvoiceList;
	private PrintGeneralInvoiceBean printGLInvoice;
	private List<GeneralInvoiceBean> payerList;
	private String fullPath;
	private double invAmount;
	
	
	
	public double getInvAmount() {
		return invAmount;
	}

	public void setInvAmount(double invAmount) {
		this.invAmount = invAmount;
	}

	public String getFullPath() {
		return fullPath;
	}

	public void setFullPath(String fullPath) {
		this.fullPath = fullPath;
	}

	private List<PrintGeneralInvoiceBean> lBulkInvBean;
	
	private GeneralInvoiceBean bGeneralInvoice;


	public PrintGeneralInvoiceBean getPrintGLInvoice() {
		return printGLInvoice;
	}

	public void setPrintGLInvoice(PrintGeneralInvoiceBean printGLInvoice) {
		this.printGLInvoice = printGLInvoice;
	}

	public List<GeneralInvoiceBean> getlGeneralInvoiceList() {
		return lGeneralInvoiceList;
	}

	public void setlGeneralInvoiceList(List<GeneralInvoiceBean> lGeneralInvoiceList) {
		this.lGeneralInvoiceList = lGeneralInvoiceList;
	}

	public List<PrintGeneralInvoiceBean> getlBulkInvBean() {
		return lBulkInvBean;
	}

	public void setlBulkInvBean(List<PrintGeneralInvoiceBean> lBulkInvBean) {
		this.lBulkInvBean = lBulkInvBean;
	}

	public GeneralInvoiceBean getbGeneralInvoice() {
		return bGeneralInvoice;
	}

	public void setbGeneralInvoice(GeneralInvoiceBean bGeneralInvoice) {
		this.bGeneralInvoice = bGeneralInvoice;
	}

	public List<GeneralInvoiceBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<GeneralInvoiceBean> payerList) {
		this.payerList = payerList;
	}

	public List<GeneralInvoiceBean> getlEInvoiceList() {
		return lEInvoiceList;
	}

	public void setlEInvoiceList(List<GeneralInvoiceBean> lEInvoiceList) {
		this.lEInvoiceList = lEInvoiceList;
	}
	
	

}
