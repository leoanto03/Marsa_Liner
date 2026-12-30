package com.feedertech.common.model;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.flsSlotVariance.FlsSlotVarianceSlotBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;
import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;

public class SlotMessageResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<SlotMessageDTO> slotMessageList;

	private List<SlotMessageFileUploadBean> slotList;

	private List<SelectivityBean> serviceList;

	private List<SelectivityBean> vesselNameList;

	private List<SelectivityBean> mloList;

	private List<SelectivityBean> voyageList;

	private List<SelectivityBean> polList;

	private List<SelectivityBean> podList;

	private List<ReportHeaderBean> reportList;
	
	public boolean isHasVariance() {
		return hasVariance;
	}

	public void setHasVariance(boolean hasVariance) {
		this.hasVariance = hasVariance;
	}

	public List<FlsSlotVarianceSlotBean> getVarianceList() {
		return varianceList;
	}

	public void setVarianceList(List<FlsSlotVarianceSlotBean> varianceList) {
		this.varianceList = varianceList;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	private boolean hasVariance;
	private List<FlsSlotVarianceSlotBean> varianceList;
	private String vessel;
	private String voyage;

	public List<SlotMessageDTO> getSlotMessageList() {
		return slotMessageList;
	}

	public void setSlotMessageList(List<SlotMessageDTO> slotMessageList) {
		this.slotMessageList = slotMessageList;
	}

	public List<SelectivityBean> getVesselNameList() {
		return vesselNameList;
	}

	public void setVesselNameList(List<SelectivityBean> vesselNameList) {
		this.vesselNameList = vesselNameList;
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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<SelectivityBean> getPodList() {
		return podList;
	}

	public void setPodList(List<SelectivityBean> podList) {
		this.podList = podList;
	}

	public List<SelectivityBean> getServiceList() {
		return serviceList;
	}

	public void setServiceList(List<SelectivityBean> serviceList) {
		this.serviceList = serviceList;
	}

	public List<SelectivityBean> getMloList() {
		return mloList;
	}

	public void setMloList(List<SelectivityBean> mloList) {
		this.mloList = mloList;
	}

	public List<ReportHeaderBean> getReportList() {
		return reportList;
	}

	public void setReportList(List<ReportHeaderBean> reportList) {
		this.reportList = reportList;
	}

	public List<SlotMessageFileUploadBean> getSlotList() {
		return slotList;
	}

	public void setSlotList(List<SlotMessageFileUploadBean> slotList) {
		this.slotList = slotList;
	}

}
