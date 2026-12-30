package com.feedertech.salesmktg.btlreports;

import java.util.List;

public class VesselDetailsBean {
	
	private String vesselName;
	private String vesselCode;
	private String serviceCode;
	private String remarks;
	//private String voyage;
	private String instruction;
	private String headerBsa;
	
	private List<String> voyage;

	public String getInstruction() {
		return instruction;
	}

	public void setInstruction(String instruction) {
		this.instruction = instruction;
	}

	
	private List<String> voyageNo;
	
	
	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public List<String> getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(List<String> voyageNo) {
		this.voyageNo = voyageNo;
	}
//
//	public String getVoyage() {
//		return voyage;
//	}
//
//	public void setVoyage(String voyage) {
//		this.voyage = voyage;
//	}

	public List<String> getVoyage() {
		return voyage;
	}

	public void setVoyage(List<String> voyage) {
		this.voyage = voyage;
	}

	public String getHeaderBsa() {
		return headerBsa;
	}

	public void setHeaderBsa(String headerBsa) {
		this.headerBsa = headerBsa;
	}

	
	

}
