package com.feedertech.operations.vesselreport.weeklyperformance;

public class WeeklyPerfomanceExcelBean {

	private String mloCode;
	private String mloName;
	private String voyageId;
	private Double teus;
	
	
	public Double getTeus() {
		return teus;
	}
	public void setTeus(Double teus) {
		this.teus = teus;
	}
	public String getMloCode() {
		return mloCode;
	}
	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}
	public String getMloName() {
		return mloName;
	}
	public void setMloName(String mloName) {
		this.mloName = mloName;
	}
	public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}
	
	
}
