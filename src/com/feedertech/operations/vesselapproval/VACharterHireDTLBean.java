package com.feedertech.operations.vesselapproval;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VESSEL_APPROVAL_CHRTRHIRE_DTL", formCode = "F0007")

public class VACharterHireDTLBean {

	private String charterHireCode;
	private String fromDate;
	private String toDate;
	private double charterHireAmount;
	private double jvCharterHireAmount;
	private String status;
	private double ownersExpenses;
	private double cevll;
	private String cevLL;
	private int srNo;
	private String vessel;
	private String tabNo;
	
	private double communication;
	private double entertainment;
	private double lashing;
	private double victualing;
	private double others;

	private String title;
	private Double addComm;
	private String formulateCheck;
	private double comEvr;
	private double comEvrLash;
	
	public String getCharterHireCode() {
		return charterHireCode;
	}

	public void setCharterHireCode(String charterHireCode) {
		this.charterHireCode = charterHireCode;
	}

	@AuditLoggable(fieldName = "from_date", displayName = "From Date")
	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	@AuditLoggable(fieldName = "to_date", displayName = "To Date")
	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	@AuditLoggable(fieldName = "charter_hire_amount", displayName = "Charter Hire Amount")
	public double getCharterHireAmount() {
		return charterHireAmount;
	}

	public void setCharterHireAmount(double charterHireAmount) {
		this.charterHireAmount = charterHireAmount;
	}

	@AuditLoggable(fieldName = "jv_charter_hire_amount", displayName = "JV Charter Hire Amount")
	public double getJvCharterHireAmount() {
		return jvCharterHireAmount;
	}

	public void setJvCharterHireAmount(double jvCharterHireAmount) {
		this.jvCharterHireAmount = jvCharterHireAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public double getOwnersExpenses() {
		return ownersExpenses;
	}

	public void setOwnersExpenses(double ownersExpenses) {
		this.ownersExpenses = ownersExpenses;
	}

	@AuditLoggable(fieldName = "cev_ll", displayName = "Cevll")
	public String getCevLL() {
		return cevLL;
	}

	public void setCevLL(String cevLL) {
		this.cevLL = cevLL;
	}

	public int getSrNo() {
		return srNo;
	}

	public void setSrNo(int srNo) {
		this.srNo = srNo;
	}

	public double getCevll() {
		return cevll;
	}

	public void setCevll(double cevll) {
		this.cevll = cevll;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTabNo() {
		return tabNo;
	}

	public void setTabNo(String tabNo) {
		this.tabNo = tabNo;
	}

	public double getCommunication() {
		return communication;
	}

	public void setCommunication(double communication) {
		this.communication = communication;
	}

	public double getEntertainment() {
		return entertainment;
	}

	public void setEntertainment(double entertainment) {
		this.entertainment = entertainment;
	}

	public double getLashing() {
		return lashing;
	}

	public void setLashing(double lashing) {
		this.lashing = lashing;
	}

	public double getVictualing() {
		return victualing;
	}

	public void setVictualing(double victualing) {
		this.victualing = victualing;
	}

	public double getOthers() {
		return others;
	}

	public void setOthers(double others) {
		this.others = others;
	}

	public Double getAddComm() {
		return addComm;
	}

	public void setAddComm(Double addComm) {
		this.addComm = addComm;
	}

	public String getFormulateCheck() {
		return formulateCheck;
	}

	public void setFormulateCheck(String formulateCheck) {
		this.formulateCheck = formulateCheck;
	}

	public double getComEvr() {
		return comEvr;
	}

	public void setComEvr(double comEvr) {
		this.comEvr = comEvr;
	}

	public double getComEvrLash() {
		return comEvrLash;
	}

	public void setComEvrLash(double comEvrLash) {
		this.comEvrLash = comEvrLash;
	}

	
}
