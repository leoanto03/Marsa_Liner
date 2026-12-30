package com.feedertech.danaos.crewsallocation;

import java.util.List;


public class CrewsAllocationBean {
	private String ALLOT_PERSON;
	private String vessel;
	private String asOfDate;
	private String dateCrew;
	private String dateCrew1;
	private String dateCrew2;
	private String dateCrew3;
	private String crewAllocDate;
	private String period;
	private String vesselCode;
	private String yearCrew;
	private double totalAmt;
	private String status;
	private String jvNo;
	private String fName;
	private String lName;
	private String personCode;
	private String designation;
	private String currency;
	private String bank;
	private String branch;
	private String beneficiary;
	private String accNo;
	private String iBan;
	private String payingBank;
	private String allotType;
	private double amount;
	private String country;
	private String allocationDate;
	private String intermediary;
	private boolean sucessMsg;
	
	private String month;

	private String custname;
	private String crewname;
	private String acHolderName;
	private String physicalAddress;	
	private String physicalAddress1;

	private String identity;
	
	private String identity1;

	private String DOB;
	private String DOB1;

	
	
	private String bankIban;
	private String bankName;
	private String bankSwift;
	
	List<CrewAllocationDetailBean> lCrewAllocationDetailBean;
	List<CrewRemittanceBean> lCrewRemittanceBean;

	public List<CrewRemittanceBean> getlCrewRemittanceBean() {
		return lCrewRemittanceBean;
	}

	public void setlCrewRemittanceBean(List<CrewRemittanceBean> lCrewRemittanceBean) {
		this.lCrewRemittanceBean = lCrewRemittanceBean;
	}

	public double getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(double totalAmt) {
		this.totalAmt = totalAmt;
	}

	public List<CrewAllocationDetailBean> getlCrewAllocationDetailBean() {
		return lCrewAllocationDetailBean;
	}

	public void setlCrewAllocationDetailBean(List<CrewAllocationDetailBean> lCrewAllocationDetailBean) {
		this.lCrewAllocationDetailBean = lCrewAllocationDetailBean;
	}

	public String getYearCrew() {
		return yearCrew;
	}

	public void setYearCrew(String yearCrew) {
		this.yearCrew = yearCrew;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getDateCrew() {
		return dateCrew;
	}

	public void setDateCrew(String dateCrew) {
		this.dateCrew = dateCrew;
	}

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getJvNo() {
		return jvNo;
	}

	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
	}

	public String getCrewAllocDate() {
		return crewAllocDate;
	}

	public void setCrewAllocDate(String crewAllocDate) {
		this.crewAllocDate = crewAllocDate;
	}

	public String getfName() {
		return fName;
	}

	public void setfName(String fName) {
		this.fName = fName;
	}

	public String getlName() {
		return lName;
	}

	public void setlName(String lName) {
		this.lName = lName;
	}

	public String getPersonCode() {
		return personCode;
	}

	public void setPersonCode(String personCode) {
		this.personCode = personCode;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getBank() {
		return bank;
	}

	public void setBank(String bank) {
		this.bank = bank;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getBeneficiary() {
		return beneficiary;
	}

	public void setBeneficiary(String beneficiary) {
		this.beneficiary = beneficiary;
	}

	public String getiBan() {
		return iBan;
	}

	public void setiBan(String iBan) {
		this.iBan = iBan;
	}

	public String getPayingBank() {
		return payingBank;
	}

	public void setPayingBank(String payingBank) {
		this.payingBank = payingBank;
	}

	public String getAccNo() {
		return accNo;
	}

	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getAllotType() {
		return allotType;
	}

	public void setAllotType(String allotType) {
		this.allotType = allotType;
	}

	public String getAllocationDate() {
		return allocationDate;
	}

	public void setAllocationDate(String allocationDate) {
		this.allocationDate = allocationDate;
	}

	public String getBankIban() {
		return bankIban;
	}

	public void setBankIban(String bankIban) {
		this.bankIban = bankIban;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getBankSwift() {
		return bankSwift;
	}

	public void setBankSwift(String bankSwift) {
		this.bankSwift = bankSwift;
	}

	public String getCustname() {
		return custname;
	}

	public void setCustname(String custname) {
		this.custname = custname;
	}

	public String getCrewname() {
		return crewname;
	}

	public void setCrewname(String crewname) {
		this.crewname = crewname;
	}

	public String getPhysicalAddress() {
		return physicalAddress;
	}

	public void setPhysicalAddress(String physicalAddress) {
		this.physicalAddress = physicalAddress;
	}

	public String getAcHolderName() {
		return acHolderName;
	}

	public void setAcHolderName(String acHolderName) {
		this.acHolderName = acHolderName;
	}

	public String getIdentity() {
		return identity;
	}

	public void setIdentity(String identity) {
		this.identity = identity;
	}

	public String getDOB() {
		return DOB;
	}

	public void setDOB(String dOB) {
		DOB = dOB;
	}

	public String getIntermediary() {
		return intermediary;
	}

	public void setIntermediary(String intermediary) {
		this.intermediary = intermediary;
	}

	public boolean isSucessMsg() {
		return sucessMsg;
	}

	public void setSucessMsg(boolean sucessMsg) {
		this.sucessMsg = sucessMsg;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getALLOT_PERSON() {
		return ALLOT_PERSON;
	}

	public void setALLOT_PERSON(String aLLOT_PERSON) {
		ALLOT_PERSON = aLLOT_PERSON;
	}

	public String getAsOfDate() {
		return asOfDate;
	}

	public void setAsOfDate(String asOfDate) {
		this.asOfDate = asOfDate;
	}

	public String getPhysicalAddress1() {
		return physicalAddress1;
	}

	public void setPhysicalAddress1(String physicalAddress1) {
		this.physicalAddress1 = physicalAddress1;
	}

	public String getIdentity1() {
		return identity1;
	}

	public void setIdentity1(String identity1) {
		this.identity1 = identity1;
	}

	public String getDOB1() {
		return DOB1;
	}

	public void setDOB1(String dOB1) {
		DOB1 = dOB1;
	}

	public String getDateCrew1() {
		return dateCrew1;
	}

	public void setDateCrew1(String dateCrew1) {
		this.dateCrew1 = dateCrew1;
	}

	public String getDateCrew2() {
		return dateCrew2;
	}

	public void setDateCrew2(String dateCrew2) {
		this.dateCrew2 = dateCrew2;
	}

	public String getDateCrew3() {
		return dateCrew3;
	}

	public void setDateCrew3(String dateCrew3) {
		this.dateCrew3 = dateCrew3;
	}

	
	
}
