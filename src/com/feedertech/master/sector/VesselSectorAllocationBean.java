package com.feedertech.master.sector;

import java.math.BigDecimal;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "service_allocation", formCode = "F0047")

public class VesselSectorAllocationBean {

	private int slNo;
	private String select;
	private String mloCode;
	private String mloName;
	private BigDecimal capacity;
	private Integer totalTeus;
	private BigDecimal percentage;
	private Integer weight;
	private String vesFromDate;
	private String vesToDate;
	private Integer nhsmoves;
	public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}

	public BigDecimal getCapacity() {
		return capacity;
	}

	public void setCapacity(BigDecimal capacity) {
		this.capacity = capacity;
	}

	@AuditLoggable(fieldName = "percentage", displayName = "Percentage")
	public BigDecimal getPercentage() {
		return percentage;
	}

	public void setPercentage(BigDecimal percentage) {
		this.percentage = percentage;
	}

	@AuditLoggable(fieldName = "mlo_code", displayName = "JV Partner Account")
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

	public String getSelect() {
		return select;
	}

	public void setSelect(String select) {
		this.select = select;
	}

	@AuditLoggable(fieldName = "from_date", displayName = "From Date")
	public String getVesFromDate() {
		return vesFromDate;
	}

	public void setVesFromDate(String vesFromDate) {
		this.vesFromDate = vesFromDate;
	}

	@AuditLoggable(fieldName = "to_Date", displayName = "To Date")
	public String getVesToDate() {
		return vesToDate;
	}

	public void setVesToDate(String vesToDate) {
		this.vesToDate = vesToDate;
	}

	@AuditLoggable(fieldName = "teus", displayName = "Total Tues")
	public Integer getTotalTeus() {
		return totalTeus;
	}

	public void setTotalTeus(Integer totalTeus) {
		this.totalTeus = totalTeus;
	}

	@AuditLoggable(fieldName = "weight", displayName = "Weight")
	public Integer getWeight() {
		return weight;
	}

	public void setWeight(Integer weight) {
		this.weight = weight;
	}
	@AuditLoggable(fieldName = "nhsmoves", displayName = "NHS MOves")
	public Integer getNhsmoves() {
		return nhsmoves;
	}

	public void setNhsmoves(Integer nhsmoves) {
		this.nhsmoves = nhsmoves;
	}
	

}
