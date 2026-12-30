package com.feedertech.finance.invoice.splitInvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SplitInvoiceResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<SplitInvoiceBean> customerList;

	private List<SplitInvoiceBean> surchargeList;

	private List<SplitInvoiceBean> invoiceList;

	private List<SplitInvoiceBean> portList;

	private List<SplitInvoiceBean> voyageList;

	private List<SplitInvoiceBean> containerList;

	public List<SplitInvoiceBean> getSurchargeList() {
		return surchargeList;
	}

	public void setSurchargeList(List<SplitInvoiceBean> surchargeList) {
		this.surchargeList = surchargeList;
	}

	public List<SplitInvoiceBean> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<SplitInvoiceBean> invoiceList) {
		this.invoiceList = invoiceList;
	}

	public List<SplitInvoiceBean> getPortList() {
		return portList;
	}

	public void setPortList(List<SplitInvoiceBean> portList) {
		this.portList = portList;
	}

	public List<SplitInvoiceBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<SplitInvoiceBean> voyageList) {
		this.voyageList = voyageList;
	}

	public List<SplitInvoiceBean> getContainerList() {
		return containerList;
	}

	public void setContainerList(List<SplitInvoiceBean> containerList) {
		this.containerList = containerList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<SplitInvoiceBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<SplitInvoiceBean> customerList) {
		this.customerList = customerList;
	}

}
