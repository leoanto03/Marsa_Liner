package com.feedertech.master.serviceProfile;

import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "sector_profile_detail", formCode = "F0043")
public class ServiceProfileDetail {

	private String frequency;
	private String ownJv;
	private String vessel;
	private String sectorCode;
	private String nominalCapacity;
	private long slNo;
	private int sectorProfileDetailId;
	private int sectorProfilePortId;
	private String effectiveCapacity;
	private String portRotation;
	private String vesselOpt;
	private int vesselCount;
	
 
	
	public String getFrequency() {
		return frequency;
	}
	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}
	public String getOwnJv() {
		return ownJv;
	}
	public void setOwnJv(String ownJv) {
		this.ownJv = ownJv;
	}
	public String getNominalCapacity() {
		return nominalCapacity;
	}
	public void setNominalCapacity(String nominalCapacity) {
		this.nominalCapacity = nominalCapacity;
	}
	public long getSlNo() {
		return slNo;
	}
	public void setSlNo(long slNo) {
		this.slNo = slNo;
	}
	public String getEffectiveCapacity() {
		return effectiveCapacity;
	}
	public void setEffectiveCapacity(String effectiveCapacity) {
		this.effectiveCapacity = effectiveCapacity;
	}
	public int getSectorProfileDetailId() {
		return sectorProfileDetailId;
	}
	public void setSectorProfileDetailId(int sectorProfileDetailId) {
		this.sectorProfileDetailId = sectorProfileDetailId;
	}
	public int getSectorProfilePortId() {
		return sectorProfilePortId;
	}
	public void setSectorProfilePortId(int sectorProfilePortId) {
		this.sectorProfilePortId = sectorProfilePortId;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getSectorCode() {
		return sectorCode;
	}
	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}
	public String getPortRotation() {
		return portRotation;
	}
	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}
	public String getVesselOpt() {
		return vesselOpt;
	}
	public void setVesselOpt(String vesselOpt) {
		this.vesselOpt = vesselOpt;
	}
	public int getVesselCount() {
		return vesselCount;
	}
	public void setVesselcount(int vesselCount) {
		this.vesselCount = vesselCount;
	}

	

}