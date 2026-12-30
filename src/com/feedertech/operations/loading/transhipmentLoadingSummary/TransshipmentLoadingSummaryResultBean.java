package com.feedertech.operations.loading.transhipmentLoadingSummary;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TransshipmentLoadingSummaryResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<TransshipmentLoadingSummaryBean> vesselList;
	private List<TransshipmentLoadingSummaryBean> voyageList;
	private List<TransshipmentLoadingSummaryBean> portList;
	private List<TransshipmentLoadingSummaryBean> customerList;

	private String fileName;

	public List<TransshipmentLoadingSummaryBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<TransshipmentLoadingSummaryBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<TransshipmentLoadingSummaryBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<TransshipmentLoadingSummaryBean> voyageList) {
		this.voyageList = voyageList;
	}

	public List<TransshipmentLoadingSummaryBean> getPortList() {
		return portList;
	}

	public void setPortList(List<TransshipmentLoadingSummaryBean> portList) {
		this.portList = portList;
	}

	public List<TransshipmentLoadingSummaryBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<TransshipmentLoadingSummaryBean> customerList) {
		this.customerList = customerList;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

}
