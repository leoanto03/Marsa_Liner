package com.feedertech.dashboardscreen;

import java.util.ArrayList;
import java.util.List;

public class VesselUtilizationReport {
	private List<PortService> portlist;
	private List<VesselUtilizedSum> vesselUtilizedList = new ArrayList<VesselUtilizedSum>();
	private String id;
	private String text;

	public List<PortService> getPortlist() {
		return portlist;
	}

	public void setPortlist(List<PortService> portlist) {
		this.portlist = portlist;
	}

	public List<VesselUtilizedSum> getVesselUtilizedList() {
		return vesselUtilizedList;
	}

	public void setVesselUtilizedList(List<VesselUtilizedSum> vesselUtilizedList) {
		this.vesselUtilizedList = vesselUtilizedList;
	}

	public void addVesselUtilizedList(VesselUtilizedSum utilizedSum) {
		vesselUtilizedList.add(utilizedSum);
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

}
