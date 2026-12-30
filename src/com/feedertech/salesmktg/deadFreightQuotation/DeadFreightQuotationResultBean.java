package com.feedertech.salesmktg.deadFreightQuotation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class DeadFreightQuotationResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<DeadFreightQuotationBean> lQuotationBean;
	private List<DeadFreightQuotationBean> customerList;
	private List<DeadFreightQuotationBean> voyageList;
	private List ldata;
	private List<SelectivityBean> polList;
	private List<SelectivityBean> podList;
	private List<SelectivityBean> payerList;
	private String sector;
	
	

	public List<DeadFreightQuotationBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<DeadFreightQuotationBean> voyageList) {
		this.voyageList = voyageList;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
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

	public List<DeadFreightQuotationBean> getlQuotationBean() {
		return lQuotationBean;
	}

	public void setlQuotationBean(List<DeadFreightQuotationBean> lQuotationBean) {
		this.lQuotationBean = lQuotationBean;
	}

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public List<DeadFreightQuotationBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<DeadFreightQuotationBean> customerList) {
		this.customerList = customerList;
	}

	public List<SelectivityBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<SelectivityBean> payerList) {
		this.payerList = payerList;
	}

	private List<DeadFreightQuotationBean> lQuotationPendingExcessBean;
	private List<DeadFreightQuotationBean> lQuotationExcessBuildBean;
	private List<DeadFreightQuotationBean>lQuotationInactiveQuotesBean;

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

	
	

}
