package com.feedertech.commercial.chartering.charterReport;

import java.util.List;

import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class CharterHireReportBean {

	private String id;
	private String text;
	private String chartercode;
	private String vesselType;
	private String vesselCode;
	private String aVesselCode;
	private String fromDate;
	private String toDate;
	private String methodName;

	private String charterPeriodfromdate;
	private String charterperiodtodate;
	private String onHiredate;
	private double hireCharges;
	private double otherCharges;
	private double totalCharges;

	private double ownersExpenses;
	private double addComm;
	private double communication;
	private double lashin;
	private double repOrvictual;
	private double charterExpenses;
	private double netDueAmount;

	private String vesselName;
	private String charterPerDay;
	private String charterFrom;
	private String charterTo;
	private String owner;
	private String operator;
	private String delayDays;
	private String drafts;
	private String voucher;
	private double paymentMade;
	private String status;
	
	private List<ReportHeaderBean> headerList;
	private List<ReportHeaderBean> groupHeaderList;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getChartercode() {
		return chartercode;
	}

	public void setChartercode(String chartercode) {
		this.chartercode = chartercode;
	}

	public String getVesselType() {
		return vesselType;
	}

	public void setVesselType(String vesselType) {
		this.vesselType = vesselType;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getaVesselCode() {
		return aVesselCode;
	}

	public void setaVesselCode(String aVesselCode) {
		this.aVesselCode = aVesselCode;
	}

	public String getCharterPeriodfromdate() {
		return charterPeriodfromdate;
	}

	public void setCharterPeriodfromdate(String charterPeriodfromdate) {
		this.charterPeriodfromdate = charterPeriodfromdate;
	}

	public String getCharterperiodtodate() {
		return charterperiodtodate;
	}

	public void setCharterperiodtodate(String charterperiodtodate) {
		this.charterperiodtodate = charterperiodtodate;
	}

	public String getOnHiredate() {
		return onHiredate;
	}

	public void setOnHiredate(String onHiredate) {
		this.onHiredate = onHiredate;
	}

	public double getHireCharges() {
		return hireCharges;
	}

	public void setHireCharges(double hireCharges) {
		this.hireCharges = hireCharges;
	}

	public double getOtherCharges() {
		return otherCharges;
	}

	public void setOtherCharges(double otherCharges) {
		this.otherCharges = otherCharges;
	}

	public double getTotalCharges() {
		return totalCharges;
	}

	public void setTotalCharges(double totalCharges) {
		this.totalCharges = totalCharges;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public List<ReportHeaderBean> getGroupHeaderList() {
		return groupHeaderList;
	}

	public void setGroupHeaderList(List<ReportHeaderBean> groupHeaderList) {
		this.groupHeaderList = groupHeaderList;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public double getOwnersExpenses() {
		return ownersExpenses;
	}

	public void setOwnersExpenses(double ownersExpenses) {
		this.ownersExpenses = ownersExpenses;
	}

	public double getAddComm() {
		return addComm;
	}

	public void setAddComm(double addComm) {
		this.addComm = addComm;
	}

	public double getCommunication() {
		return communication;
	}

	public void setCommunication(double communication) {
		this.communication = communication;
	}

	public double getLashin() {
		return lashin;
	}

	public void setLashin(double lashin) {
		this.lashin = lashin;
	}

	public double getRepOrvictual() {
		return repOrvictual;
	}

	public void setRepOrvictual(double repOrvictual) {
		this.repOrvictual = repOrvictual;
	}

	public double getCharterExpenses() {
		return charterExpenses;
	}

	public void setCharterExpenses(double charterExpenses) {
		this.charterExpenses = charterExpenses;
	}

	public String getMethodName() {
		return methodName;
	}

	public void setMethodName(String methodName) {
		this.methodName = methodName;
	}

	public double getNetDueAmount() {
		return netDueAmount;
	}

	public void setNetDueAmount(double netDueAmount) {
		this.netDueAmount = netDueAmount;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getCharterPerDay() {
		return charterPerDay;
	}

	public void setCharterPerDay(String charterPerDay) {
		this.charterPerDay = charterPerDay;
	}

	public String getCharterFrom() {
		return charterFrom;
	}

	public void setCharterFrom(String charterFrom) {
		this.charterFrom = charterFrom;
	}

	public String getCharterTo() {
		return charterTo;
	}

	public void setCharterTo(String charterTo) {
		this.charterTo = charterTo;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	public String getDelayDays() {
		return delayDays;
	}

	public void setDelayDays(String delayDays) {
		this.delayDays = delayDays;
	}

	public String getDrafts() {
		return drafts;
	}

	public void setDrafts(String drafts) {
		this.drafts = drafts;
	}

	public String getVoucher() {
		return voucher;
	}

	public void setVoucher(String voucher) {
		this.voucher = voucher;
	}

	public double getPaymentMade() {
		return paymentMade;
	}

	public void setPaymentMade(double paymentMade) {
		this.paymentMade = paymentMade;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
