package com.feedertech.salesmktg.vesselallocation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VesselAllocationResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List listVesselAllocationBean;

	private List vesselList;

	private List voyageList;

	private List slotList;

	private List portList;

	private List<VesselAllocationBean> lVesselAllocationBean;

	private List<VesselAllocationBean> vesselallocationBean;

	public List getListVesselAllocationBean() {
		return listVesselAllocationBean;
	}

	public void setListVesselAllocationBean(List listVesselAllocationBean) {
		this.listVesselAllocationBean = listVesselAllocationBean;
	}

	public List<VesselAllocationBean> getlVesselAllocationBean() {
		return lVesselAllocationBean;
	}

	public void setlVesselAllocationBean(List<VesselAllocationBean> lVesselAllocationBean) {
		this.lVesselAllocationBean = lVesselAllocationBean;
	}

	public List<VesselAllocationBean> getVesselallocationBean() {
		return vesselallocationBean;
	}

	public void setVesselallocationBean(List<VesselAllocationBean> vesselallocationBean) {
		this.vesselallocationBean = vesselallocationBean;
	}

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public List getSlotList() {
		return slotList;
	}

	public void setSlotList(List slotList) {
		this.slotList = slotList;
	}

	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
	}

}
