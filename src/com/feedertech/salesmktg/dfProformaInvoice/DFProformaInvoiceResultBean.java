package com.feedertech.salesmktg.dfProformaInvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;


public class DFProformaInvoiceResultBean extends BasicResultBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private List<DFProformaInvoiceBean> lProformaInvoiceList;
	private List<DFProformaInvoiceBean> lGeneralInvoiceList;
	
	private DFProformaInvoiceBean bGeneralInvoice;

	public List<DFProformaInvoiceBean> getlProformaInvoiceList() {
		return lProformaInvoiceList;
	}

	public void setlProformaInvoiceList(List<DFProformaInvoiceBean> lProformaInvoiceList) {
		this.lProformaInvoiceList = lProformaInvoiceList;
	}

	public List<DFProformaInvoiceBean> getlGeneralInvoiceList() {
		return lGeneralInvoiceList;
	}

	public void setlGeneralInvoiceList(List<DFProformaInvoiceBean> lGeneralInvoiceList) {
		this.lGeneralInvoiceList = lGeneralInvoiceList;
	}

	public DFProformaInvoiceBean getbGeneralInvoice() {
		return bGeneralInvoice;
	}

	public void setbGeneralInvoice(DFProformaInvoiceBean bGeneralInvoice) {
		this.bGeneralInvoice = bGeneralInvoice;
	}

}
