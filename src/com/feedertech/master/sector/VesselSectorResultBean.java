package com.feedertech.master.sector;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class VesselSectorResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<VesselSectorBean> lVesselSectorBean;
	private List<VesselSectorAllocationBean> lVesselSectorAllocationBean;
	private List<VesselSectorPriorityBean> lVesselSectorPriorityBean;
	private List<SelectivityBean> vesselList;
	private List<SelectivityBean> sectorList;
	private List<SelectivityBean> polList;
	private List<SelectivityBean> capacityList;
	private List<VesselSectorBean> slotList;

	private List<VesselSectorDTOBean> vesselWholeList;

	private VesselSectorBean headerInfo;

	public List<VesselSectorBean> getlVesselSectorBean() {
		return lVesselSectorBean;
	}

	public void setlVesselSectorBean(List<VesselSectorBean> lVesselSectorBean) {
		this.lVesselSectorBean = lVesselSectorBean;
	}

	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<SelectivityBean> getSectorList() {
		return sectorList;
	}

	public void setSectorList(List<SelectivityBean> sectorList) {
		this.sectorList = sectorList;
	}

	public List<VesselSectorPriorityBean> getlVesselSectorPriorityBean() {
		return lVesselSectorPriorityBean;
	}

	public void setlVesselSectorPriorityBean(List<VesselSectorPriorityBean> lVesselSectorPriorityBean) {
		this.lVesselSectorPriorityBean = lVesselSectorPriorityBean;
	}

	public List<VesselSectorAllocationBean> getlVesselSectorAllocationBean() {
		return lVesselSectorAllocationBean;
	}

	public void setlVesselSectorAllocationBean(List<VesselSectorAllocationBean> lVesselSectorAllocationBean) {
		this.lVesselSectorAllocationBean = lVesselSectorAllocationBean;
	}

	public List<SelectivityBean> getPolList() {
		return polList;
	}

	public void setPolList(List<SelectivityBean> polList) {
		this.polList = polList;
	}

	public List<SelectivityBean> getCapacityList() {
		return capacityList;
	}

	public void setCapacityList(List<SelectivityBean> capacityList) {
		this.capacityList = capacityList;
	}

	public VesselSectorBean getHeaderInfo() {
		return headerInfo;
	}

	public void setHeaderInfo(VesselSectorBean headerInfo) {
		this.headerInfo = headerInfo;
	}

	public List<VesselSectorBean> getSlotList() {
		return slotList;
	}

	public void setSlotList(List<VesselSectorBean> slotList) {
		this.slotList = slotList;
	}

	public List getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List customerList) {
		this.customerList = customerList;
	}

	public List getSlotAccountList() {
		return slotAccountList;
	}

	public void setSlotAccountList(List slotAccountList) {
		this.slotAccountList = slotAccountList;
	}

	public List<VesselSectorDTOBean> getVesselWholeList() {
		return vesselWholeList;
	}

	public void setVesselWholeList(List<VesselSectorDTOBean> vesselWholeList) {
		this.vesselWholeList = vesselWholeList;
	}

	private List customerList;
	private List slotAccountList;

}