package com.feedertech.master.sector;

import java.math.BigDecimal;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "service_allocation", formCode = "F0047")

public class VesselSectorPriorityBean {

	private int slNo;
	private String select;
	private String polCode;
	private BigDecimal capacity;
	private Integer totalTeus;
	private BigDecimal percentage;
	private Integer weight;
	private String mloShortName;
	private String mloShortCode;
	private String mloCode;
	private String priFromDate;
	private String priToDate;

	public String getPriFromDate() {
		return priFromDate;
	}

	public void setPriFromDate(String priFromDate) {
		this.priFromDate = priFromDate;
	}

	public String getPriToDate() {
		return priToDate;
	}

	public void setPriToDate(String priToDate) {
		this.priToDate = priToDate;
	}

	public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}

	@AuditLoggable(fieldName = "pol_code", displayName = "POL")
	public String getPolCode() {
		return polCode;
	}

	public void setPolCode(String polCode) {
		this.polCode = polCode;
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


	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}

	public String getMloShortCode() {
		return mloShortCode;
	}

	public void setMloShortCode(String mloShortCode) {
		this.mloShortCode = mloShortCode;
	}

	public String getSelect() {
		return select;
	}

	public void setSelect(String select) {
		this.select = select;
	}

	@AuditLoggable(fieldName = "mlo_code", displayName = "Customer")
	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	@AuditLoggable(fieldName = "weight", displayName = "Weight")
	public Integer getWeight() {
		return weight;
	}

	public void setWeight(Integer weight) {
		this.weight = weight;
	}

	@AuditLoggable(fieldName = "tues", displayName = "Total Tues")
	public Integer getTotalTeus() {
		return totalTeus;
	}

	public void setTotalTeus(Integer totalTeus) {
		this.totalTeus = totalTeus;
	}

}
