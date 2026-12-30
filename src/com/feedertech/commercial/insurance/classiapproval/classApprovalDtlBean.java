package com.feedertech.commercial.insurance.classiapproval;

import java.util.List;

public class classApprovalDtlBean {


	private List<ClassiApproval> classPeriodList;
	
	private String year;
	private int period;
	private String approvedBy;
	
	private String insuranceType;
	private String quarter;
	private String dueDate;
	private String invoiceNo;
	private double calcAmount;
	private double classamountI;
	private double classamountII;
	private double totalAmount;
	private String remarks;
	private String isApprove;
	private String vesselName;
	private String purchaseInvNO;
	private int id;
	private String insType;
	
	public List<ClassiApproval> getClassPeriodList() {
		return classPeriodList;
	}
	public void setClassPeriodList(List<ClassiApproval> classPeriodList) {
		this.classPeriodList = classPeriodList;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public int getPeriod() {
		return period;
	}
	public void setPeriod(int period) {
		this.period = period;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public String getInsuranceType() {
		return insuranceType;
	}
	public void setInsuranceType(String insuranceType) {
		this.insuranceType = insuranceType;
	}
	public String getQuarter() {
		return quarter;
	}
	public void setQuarter(String quarter) {
		this.quarter = quarter;
	}
	public String getDueDate() {
		return dueDate;
	}
	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public double getCalcAmount() {
		return calcAmount;
	}
	public void setCalcAmount(double calcAmount) {
		this.calcAmount = calcAmount;
	}
	public double getClassamountI() {
		return classamountI;
	}
	public void setClassamountI(double classamountI) {
		this.classamountI = classamountI;
	}
	public double getClassamountII() {
		return classamountII;
	}
	public void setClassamountII(double classamountII) {
		this.classamountII = classamountII;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getIsApprove() {
		return isApprove;
	}
	public void setIsApprove(String isApprove) {
		this.isApprove = isApprove;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getPurchaseInvNO() {
		return purchaseInvNO;
	}
	public void setPurchaseInvNO(String purchaseInvNO) {
		this.purchaseInvNO = purchaseInvNO;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getInsType() {
		return insType;
	}
	public void setInsType(String insType) {
		this.insType = insType;
	}
	
	
}
