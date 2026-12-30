package com.feedertech.operations.vesselapproval;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VesselApprovalPrintBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String date;
	private String Address1;
	private String Address2;
	private String Address3;
	private String billto;
	private String vesselName;
	private Integer srNo;

	private String fromDate;
	private String toDate;
	private String days;
	private double perDayUSD;
	
	private double charterAmount;

	private double addCommission;
	private double communication;
	private double entertainment;
	private double victualing;
	private double lashing;
	private double ls1;
	private double ls2;
	private double survey;
	private double offhireBunker;
	private double miscAgency;
	
	private String otherExpensesType;
	private String otherExpensesTypePart;
	private double otherExpensesAmount;
	private double otherExpensesAmountPart;

	private List<VesselApprovalPrintBean> otherExpensesList;

	private String ownerExpensesType;
	private String ownerExpensesTypePart;
	private double ownerExpensesAmount;
	private double ownerExpensesAmountPart;

	private List<VesselApprovalPrintBean> ownerExpensesList;

	private String insuranceType;
	private double insuranceTotal;
	
	private String foType;
	private double foTotal;
	private String goType;
	private double goTotal;
	private String otherType;
	private double other;
	
	private double total;

	private String bankDetails;
	private String[] bankDetailList;

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getAddress1() {
		return Address1;
	}

	public void setAddress1(String address1) {
		Address1 = address1;
	}

	public String getAddress2() {
		return Address2;
	}

	public void setAddress2(String address2) {
		Address2 = address2;
	}

	public String getAddress3() {
		return Address3;
	}

	public void setAddress3(String address3) {
		Address3 = address3;
	}

	public String getBillto() {
		return billto;
	}

	public void setBillto(String billto) {
		this.billto = billto;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public Integer getSrNo() {
		return srNo;
	}

	public void setSrNo(Integer srNo) {
		this.srNo = srNo;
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

	public String getDays() {
		return days;
	}

	public void setDays(String days) {
		this.days = days;
	}

	public double getPerDayUSD() {
		return perDayUSD;
	}

	public void setPerDayUSD(double perDayUSD) {
		this.perDayUSD = perDayUSD;
	}

	public double getCharterAmount() {
		return charterAmount;
	}

	public void setCharterAmount(double charterAmount) {
		this.charterAmount = charterAmount;
	}

	public double getAddCommission() {
		return addCommission;
	}

	public void setAddCommission(double addCommission) {
		this.addCommission = addCommission;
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

	public double getVictualing() {
		return victualing;
	}

	public void setVictualing(double victualing) {
		this.victualing = victualing;
	}

	public double getLashing() {
		return lashing;
	}

	public void setLashing(double lashing) {
		this.lashing = lashing;
	}

	public double getLs1() {
		return ls1;
	}

	public void setLs1(double ls1) {
		this.ls1 = ls1;
	}

	public double getLs2() {
		return ls2;
	}

	public void setLs2(double ls2) {
		this.ls2 = ls2;
	}

	public double getSurvey() {
		return survey;
	}

	public void setSurvey(double survey) {
		this.survey = survey;
	}

	public double getOffhireBunker() {
		return offhireBunker;
	}

	public void setOffhireBunker(double offhireBunker) {
		this.offhireBunker = offhireBunker;
	}

	public double getMiscAgency() {
		return miscAgency;
	}

	public void setMiscAgency(double miscAgency) {
		this.miscAgency = miscAgency;
	}

	public String getOtherExpensesType() {
		return otherExpensesType;
	}

	public void setOtherExpensesType(String otherExpensesType) {
		this.otherExpensesType = otherExpensesType;
	}

	public double getOtherExpensesAmount() {
		return otherExpensesAmount;
	}

	public void setOtherExpensesAmount(double otherExpensesAmount) {
		this.otherExpensesAmount = otherExpensesAmount;
	}

	public String getOwnerExpensesType() {
		return ownerExpensesType;
	}

	public void setOwnerExpensesType(String ownerExpensesType) {
		this.ownerExpensesType = ownerExpensesType;
	}

	public double getOwnerExpensesAmount() {
		return ownerExpensesAmount;
	}

	public void setOwnerExpensesAmount(double ownerExpensesAmount) {
		this.ownerExpensesAmount = ownerExpensesAmount;
	}

	public String getOtherExpensesTypePart() {
		return otherExpensesTypePart;
	}

	public void setOtherExpensesTypePart(String otherExpensesTypePart) {
		this.otherExpensesTypePart = otherExpensesTypePart;
	}

	public double getOtherExpensesAmountPart() {
		return otherExpensesAmountPart;
	}

	public void setOtherExpensesAmountPart(double otherExpensesAmountPart) {
		this.otherExpensesAmountPart = otherExpensesAmountPart;
	}

	public List<VesselApprovalPrintBean> getOtherExpensesList() {
		return otherExpensesList;
	}

	public void setOtherExpensesList(List<VesselApprovalPrintBean> otherExpensesList) {
		this.otherExpensesList = otherExpensesList;
	}

	public String getOwnerExpensesTypePart() {
		return ownerExpensesTypePart;
	}

	public void setOwnerExpensesTypePart(String ownerExpensesTypePart) {
		this.ownerExpensesTypePart = ownerExpensesTypePart;
	}

	public double getOwnerExpensesAmountPart() {
		return ownerExpensesAmountPart;
	}

	public void setOwnerExpensesAmountPart(double ownerExpensesAmountPart) {
		this.ownerExpensesAmountPart = ownerExpensesAmountPart;
	}

	public List<VesselApprovalPrintBean> getOwnerExpensesList() {
		return ownerExpensesList;
	}

	public void setOwnerExpensesList(List<VesselApprovalPrintBean> ownerExpensesList) {
		this.ownerExpensesList = ownerExpensesList;
	}

	public String getInsuranceType() {
		return insuranceType;
	}

	public void setInsuranceType(String insuranceType) {
		this.insuranceType = insuranceType;
	}

	public double getInsuranceTotal() {
		return insuranceTotal;
	}

	public void setInsuranceTotal(double insuranceTotal) {
		this.insuranceTotal = insuranceTotal;
	}

	public String getFoType() {
		return foType;
	}

	public void setFoType(String foType) {
		this.foType = foType;
	}

	public double getFoTotal() {
		return foTotal;
	}

	public void setFoTotal(double foTotal) {
		this.foTotal = foTotal;
	}

	public String getGoType() {
		return goType;
	}

	public void setGoType(String goType) {
		this.goType = goType;
	}

	public double getGoTotal() {
		return goTotal;
	}

	public void setGoTotal(double goTotal) {
		this.goTotal = goTotal;
	}

	public String getOtherType() {
		return otherType;
	}

	public void setOtherType(String otherType) {
		this.otherType = otherType;
	}

	public double getOther() {
		return other;
	}

	public void setOther(double other) {
		this.other = other;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public String getBankDetails() {
		return bankDetails;
	}

	public void setBankDetails(String bankDetails) {
		this.bankDetails = bankDetails;
	}

	public String[] getBankDetailList() {
		return bankDetailList;
	}

	public void setBankDetailList(String[] bankDt) {
		this.bankDetailList = bankDt;
	}
	
	
}
