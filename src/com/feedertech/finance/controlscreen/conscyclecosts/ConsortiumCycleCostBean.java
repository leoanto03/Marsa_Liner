package com.feedertech.finance.controlscreen.conscyclecosts;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Consortium Cycle Costs", formCode = "F3556")
public class ConsortiumCycleCostBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private String service;
	private int number;
	private String commenceMent;
	private String allocatedDt;
	private double charterhire;
	private double bunker;
	private double portcharges;
	private String mainvoyage;
	private int id;
	private List<ConsortiumCycleCostDtlBean> allocation;
	private double totalCost;
	private double dtlCost;

	private String vesselOptr;
	private String jounalNo;
	private String narration;

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	public String getJounalNo() {
		return jounalNo;
	}

	public void setJounalNo(String jounalNo) {
		this.jounalNo = jounalNo;
	}

	public String getVesselOptr() {
		return vesselOptr;
	}

	public void setVesselOptr(String vesselOptr) {
		this.vesselOptr = vesselOptr;
	}

	public double getTotalCost() {
		return totalCost;
	}

	public void setTotalCost(double totalCost) {
		this.totalCost = totalCost;
	}

	public double getDtlCost() {
		return dtlCost;
	}

	public void setDtlCost(double dtlCost) {
		this.dtlCost = dtlCost;
	}

	private String savestatus;
	private String allocationstatus;

	@AuditLoggable(fieldName = "service", displayName = "service")
	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	@AuditLoggable(fieldName = "number", displayName = "number")
	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	@AuditLoggable(fieldName = "commenceMent", displayName = "commenceMent")
	public String getCommenceMent() {
		return commenceMent;
	}

	public void setCommenceMent(String commenceMent) {
		this.commenceMent = commenceMent;
	}

	@AuditLoggable(fieldName = "allocatedDt", displayName = "allocatedDt")
	public String getAllocatedDt() {
		return allocatedDt;
	}

	public void setAllocatedDt(String allocatedDt) {
		this.allocatedDt = allocatedDt;
	}

	@AuditLoggable(fieldName = "charterhire", displayName = "charterhire")
	public double getCharterhire() {
		return charterhire;
	}

	public void setCharterhire(double charterhire) {
		this.charterhire = charterhire;
	}

	@AuditLoggable(fieldName = "bunker", displayName = "bunker")
	public double getBunker() {
		return bunker;
	}

	public void setBunker(double bunker) {
		this.bunker = bunker;
	}

	@AuditLoggable(fieldName = "portcharges", displayName = "portcharges")
	public double getPortcharges() {
		return portcharges;
	}

	public void setPortcharges(double portcharges) {
		this.portcharges = portcharges;
	}

	@AuditLoggable(fieldName = "mainvoyage", displayName = "mainvoyage")
	public String getMainvoyage() {
		return mainvoyage;
	}

	public void setMainvoyage(String mainvoyage) {
		this.mainvoyage = mainvoyage;
	}

	public List<ConsortiumCycleCostDtlBean> getAllocation() {
		return allocation;
	}

	public void setAllocation(List<ConsortiumCycleCostDtlBean> allocation) {
		this.allocation = allocation;
	}

	@AuditLoggable(fieldName = "savestatus", displayName = "savestatus")
	public String getSavestatus() {
		return savestatus;
	}

	public void setSavestatus(String savestatus) {
		this.savestatus = savestatus;
	}

	@AuditLoggable(fieldName = "allocationstatus", displayName = "allocationstatus")
	public String getAllocationstatus() {
		return allocationstatus;
	}

	public void setAllocationstatus(String allocationstatus) {
		this.allocationstatus = allocationstatus;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

}
