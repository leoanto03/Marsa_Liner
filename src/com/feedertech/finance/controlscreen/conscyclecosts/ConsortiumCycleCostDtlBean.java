package com.feedertech.finance.controlscreen.conscyclecosts;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Consortium Cycle Costs", formCode = "F3556")

public class ConsortiumCycleCostDtlBean {
	private String vesselOptr;
	private String vessel;
	private String voyage;
	private double percentage;
	private double dtlCost;
	
	@AuditLoggable(fieldName = "vesselOptr", displayName = "vesselOptr")
	
	
	public String getVesselOptr() {
		return vesselOptr;
	}
	public double getDtlCost() {
		return dtlCost;
	}
	public void setDtlCost(double dtlCost) {
		this.dtlCost = dtlCost;
	}
	public void setVesselOptr(String vesselOptr) {
		this.vesselOptr = vesselOptr;
	}
	@AuditLoggable(fieldName = "vessel", displayName = "vessel")
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	@AuditLoggable(fieldName = "voyage", displayName = "voyage")
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	@AuditLoggable(fieldName = "percentage", displayName = "percentage")
	public double getPercentage() {
		return percentage;
	}
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	
	
}
