package com.feedertech.finance.invoice.invoiceConsolidation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class InvoiceConsolidationResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<InvioceConsolidationBean> invoiceDtlList;

	private List<InvioceConsolidationBean> voyageList;

	private List<InvioceConsolidationBean> invoiceNumbers;

	private List<InvioceConsolidationBean> customerList;

	private List<InvioceConsolidationBean> portList;

	private List<InvioceConsolidationBean> invoiceConsList;

	private InvioceConsolidationBean totalInvoiceConsBean;

	private List<InvoiceContainerBean> invoiceContainerDtl;

	public List<InvioceConsolidationBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<InvioceConsolidationBean> voyageList) {
		this.voyageList = voyageList;
	}

	public List<InvioceConsolidationBean> getInvoiceNumbers() {
		return invoiceNumbers;
	}

	public void setInvoiceNumbers(List<InvioceConsolidationBean> invoiceNumbers) {
		this.invoiceNumbers = invoiceNumbers;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<InvioceConsolidationBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<InvioceConsolidationBean> customerList) {
		this.customerList = customerList;
	}

	public List<InvioceConsolidationBean> getPortList() {
		return portList;
	}

	public void setPortList(List<InvioceConsolidationBean> portList) {
		this.portList = portList;
	}

	public List<InvioceConsolidationBean> getInvoiceDtlList() {
		return invoiceDtlList;
	}

	public void setInvoiceDtlList(List<InvioceConsolidationBean> invoiceDtlList) {
		this.invoiceDtlList = invoiceDtlList;
	}

	public List<InvioceConsolidationBean> getInvoiceConsList() {
		return invoiceConsList;
	}

	public void setInvoiceConsList(List<InvioceConsolidationBean> invoiceConsList) {
		this.invoiceConsList = invoiceConsList;
	}

	public InvioceConsolidationBean getTotalInvoiceConsBean() {
		return totalInvoiceConsBean;
	}

	public void setTotalInvoiceConsBean(InvioceConsolidationBean totalInvoiceConsBean) {
		this.totalInvoiceConsBean = totalInvoiceConsBean;
	}

	public List<InvoiceContainerBean> getInvoiceContainerDtl() {
		return invoiceContainerDtl;
	}

	public void setInvoiceContainerDtl(List<InvoiceContainerBean> invoiceContainerDtl) {
		this.invoiceContainerDtl = invoiceContainerDtl;
	}

}
