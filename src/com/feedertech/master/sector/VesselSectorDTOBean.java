package com.feedertech.master.sector;

import java.util.List;

public class VesselSectorDTOBean {

	private String sector;
	private String vesselCode;
	private String vesselCapacity;
	private String oogCapacity;
	private String totalCapacity;
	private String totalImcoCapacity;
	private String totalReferCapacity;
	private String totalWeight;
	private String priFromDate;
	private String priToDate;
	private boolean isEdit;
	private String serviceId;

	public String getSlNo() {
		return slNo;
	}

	public void setSlNo(String slNo) {
		this.slNo = slNo;
	}

	public String getSelect() {
		return select;
	}

	public void setSelect(String select) {
		this.select = select;
	}

	private String vesFromDate;
	private String vesToDate;
	private String slNo;
	private String select;

	private List<VesselSectorBean> vesselTab;
	private List<VesselSectorBean> priorityTab;
	private List<VesselSectorDTOBean> vesselWholeList;

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselCapacity() {
		return vesselCapacity;
	}

	public void setVesselCapacity(String vesselCapacity) {
		this.vesselCapacity = vesselCapacity;
	}

	public String getOogCapacity() {
		return oogCapacity;
	}

	public void setOogCapacity(String oogCapacity) {
		this.oogCapacity = oogCapacity;
	}

	public String getTotalCapacity() {
		return totalCapacity;
	}

	public void setTotalCapacity(String totalCapacity) {
		this.totalCapacity = totalCapacity;
	}

	public String getTotalImcoCapacity() {
		return totalImcoCapacity;
	}

	public void setTotalImcoCapacity(String totalImcoCapacity) {
		this.totalImcoCapacity = totalImcoCapacity;
	}

	public String getTotalReferCapacity() {
		return totalReferCapacity;
	}

	public void setTotalReferCapacity(String totalReferCapacity) {
		this.totalReferCapacity = totalReferCapacity;
	}

	public String getTotalWeight() {
		return totalWeight;
	}

	public void setTotalWeight(String totalWeight) {
		this.totalWeight = totalWeight;
	}

	public String getPriFromDate() {
		return priFromDate;
	}

	public void setPriFromDate(String priFromDate) {
		this.priFromDate = priFromDate;
	}

	public String getPriToDate() {
		return priToDate;
	}

	public void setPriToDate(String priToDate) {
		this.priToDate = priToDate;
	}

	public String getVesFromDate() {
		return vesFromDate;
	}

	public void setVesFromDate(String vesFromDate) {
		this.vesFromDate = vesFromDate;
	}

	public String getVesToDate() {
		return vesToDate;
	}

	public void setVesToDate(String vesToDate) {
		this.vesToDate = vesToDate;
	}

	public List<VesselSectorBean> getVesselTab() {
		return vesselTab;
	}

	public void setVesselTab(List<VesselSectorBean> vesselTab) {
		this.vesselTab = vesselTab;
	}

	public List<VesselSectorBean> getPriorityTab() {
		return priorityTab;
	}

	public void setPriorityTab(List<VesselSectorBean> priorityTab) {
		this.priorityTab = priorityTab;
	}

	public List<VesselSectorDTOBean> getVesselWholeList() {
		return vesselWholeList;
	}

	public void setVesselWholeList(List<VesselSectorDTOBean> vesselWholeList) {
		this.vesselWholeList = vesselWholeList;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setIsEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getServiceId() {
		return serviceId;
	}

	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

}
