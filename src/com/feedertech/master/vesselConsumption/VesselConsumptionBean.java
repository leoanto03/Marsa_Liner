package com.feedertech.master.vesselConsumption;

import java.util.List;

public class VesselConsumptionBean {

	private double minSPeed;
	private String spdId;
	private double maxSPeed;
	private double speed;
	private double meCons;
	private double auxCons;
	private List<VesselConsumptionBean> vesselConsumptionDet;
	private boolean success;
	private String message;
	private String vesselCode;
	private String vesselName;
	
	
	
	
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public double getMinSPeed() {
		return minSPeed;
	}
	public void setMinSPeed(double minSPeed) {
		this.minSPeed = minSPeed;
	}
	public double getMaxSPeed() {
		return maxSPeed;
	}
	public void setMaxSPeed(double maxSPeed) {
		this.maxSPeed = maxSPeed;
	}
	public double getSpeed() {
		return speed;
	}
	public void setSpeed(double speed) {
		this.speed = speed;
	}
	public double getMeCons() {
		return meCons;
	}
	public void setMeCons(double meCons) {
		this.meCons = meCons;
	}
	public double getAuxCons() {
		return auxCons;
	}
	public void setAuxCons(double auxCons) {
		this.auxCons = auxCons;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getSpdId() {
		return spdId;
	}
	public void setSpdId(String spdId) {
		this.spdId = spdId;
	}
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	public List<VesselConsumptionBean> getVesselConsumptionDet() {
		return vesselConsumptionDet;
	}
	public void setVesselConsumptionDet(List<VesselConsumptionBean> vesselConsumptionDet) {
		this.vesselConsumptionDet = vesselConsumptionDet;
	}
	
}
