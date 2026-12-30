package com.feedertech.salesmktg.deadFreightProvision;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.salesmktg.deadFreightQuotation.DeadFreightQuotationBean;

public class DeadFreightProvisionResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<DeadFreightProvisionBean> lQuotationBean;
	private List<DeadFreightProvisionBean> customerList;
	private List ldata;
	private List<SelectivityBean> polList;
	private List<SelectivityBean> podList;
	private List<SelectivityBean> payerList;
	private List<DeadFreightQuotationBean> lQuotationPendingExcessBean;
	private List<DeadFreightQuotationBean> lQuotationExcessBuildBean;
	private List<DeadFreightQuotationBean> lQuotationInactiveQuotesBean;
	private double provAmt;
	private List<DeadFreightProvisionBean> invoiceList;
	
	private String fileName;
	private String filePath;

	
	public List<DeadFreightProvisionBean> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<DeadFreightProvisionBean> invoiceList) {
		this.invoiceList = invoiceList;
	}

	public double getProvAmt() {
		return provAmt;
	}

	public void setProvAmt(double provAmt) {
		this.provAmt = provAmt;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List<DeadFreightProvisionBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<DeadFreightProvisionBean> customerList) {
		this.customerList = customerList;
	}

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public List<SelectivityBean> getPolList() {
		return polList;
	}

	public void setPolList(List<SelectivityBean> polList) {
		this.polList = polList;
	}

	public List<SelectivityBean> getPodList() {
		return podList;
	}

	public void setPodList(List<SelectivityBean> podList) {
		this.podList = podList;
	}

	public List<SelectivityBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<SelectivityBean> payerList) {
		this.payerList = payerList;
	}

	public List<DeadFreightQuotationBean> getlQuotationPendingExcessBean() {
		return lQuotationPendingExcessBean;
	}

	public void setlQuotationPendingExcessBean(List<DeadFreightQuotationBean> lQuotationPendingExcessBean) {
		this.lQuotationPendingExcessBean = lQuotationPendingExcessBean;
	}

	public List<DeadFreightQuotationBean> getlQuotationExcessBuildBean() {
		return lQuotationExcessBuildBean;
	}

	public void setlQuotationExcessBuildBean(List<DeadFreightQuotationBean> lQuotationExcessBuildBean) {
		this.lQuotationExcessBuildBean = lQuotationExcessBuildBean;
	}

	public List<DeadFreightQuotationBean> getlQuotationInactiveQuotesBean() {
		return lQuotationInactiveQuotesBean;
	}

	public void setlQuotationInactiveQuotesBean(List<DeadFreightQuotationBean> lQuotationInactiveQuotesBean) {
		this.lQuotationInactiveQuotesBean = lQuotationInactiveQuotesBean;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<DeadFreightProvisionBean> getlQuotationBean() {
		return lQuotationBean;
	}

	public void setlQuotationBean(List<DeadFreightProvisionBean> lQuotationBean) {
		this.lQuotationBean = lQuotationBean;
	}
}
