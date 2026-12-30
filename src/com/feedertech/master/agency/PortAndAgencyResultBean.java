package com.feedertech.master.agency;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PortAndAgencyResultBean extends BasicResultBean {
	private static final long serialVersionUID = 1L;

	private List<PortAndAgency> lPortAndAgency;
	private List<PortAndAgency> vesselInfo;
	private List<PortAndAgency> portInfo;

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<PortAndAgency> getlPortAndAgency() {
		return lPortAndAgency;
	}

	public void setlPortAndAgency(List<PortAndAgency> lPortAndAgency) {
		this.lPortAndAgency = lPortAndAgency;
	}

	public List<PortAndAgency> getVesselInfo() {
		return vesselInfo;
	}

	public void setVesselInfo(List<PortAndAgency> vesselInfo) {
		this.vesselInfo = vesselInfo;
	}

	public List<PortAndAgency> getPortInfo() {
		return portInfo;
	}

	public void setPortInfo(List<PortAndAgency> portInfo) {
		this.portInfo = portInfo;
	}

}
