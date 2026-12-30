package com.feedertech.mis.chairmanDashboard;

import java.util.Date;

/** One row of the fleet Schedule tab: a planned port call in the next few days. */
public class DashboardUpcomingBean {

	private String eta;
	private String vesselCode;
	private String vesselName;
	private String portCode;
	private String portName;
	private String stay;
	private Integer discharge;

	Date etaDt;

	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public String getStay() {
		return stay;
	}

	public void setStay(String stay) {
		this.stay = stay;
	}

	public Integer getDischarge() {
		return discharge;
	}

	public void setDischarge(Integer discharge) {
		this.discharge = discharge;
	}
}
