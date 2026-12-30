package com.feedertech.operations.loading.tsslotMessage;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class TsSlotMessageResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<TsSlotMessageDtl> slotMessageList;

	private List<SelectivityBean> serviceList;

	private List<SelectivityBean> vesselNameList;

	private List<SelectivityBean> mloList;

	private List<SelectivityBean> voyageList;

	private List<SelectivityBean> polList;

	private List<SelectivityBean> podList;

	private List<ReportHeaderBean> reportList;

	public List<TsSlotMessageDtl> getSlotMessageList() {
		return slotMessageList;
	}

	public void setSlotMessageList(List<TsSlotMessageDtl> slotMessageList) {
		this.slotMessageList = slotMessageList;
	}

	public List<SelectivityBean> getServiceList() {
		return serviceList;
	}

	public void setServiceList(List<SelectivityBean> serviceList) {
		this.serviceList = serviceList;
	}

	public List<SelectivityBean> getVesselNameList() {
		return vesselNameList;
	}

	public void setVesselNameList(List<SelectivityBean> vesselNameList) {
		this.vesselNameList = vesselNameList;
	}

	public List<SelectivityBean> getMloList() {
		return mloList;
	}

	public void setMloList(List<SelectivityBean> mloList) {
		this.mloList = mloList;
	}

	public List<SelectivityBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<SelectivityBean> voyageList) {
		this.voyageList = voyageList;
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

	public List<ReportHeaderBean> getReportList() {
		return reportList;
	}

	public void setReportList(List<ReportHeaderBean> reportList) {
		this.reportList = reportList;
	}

}
