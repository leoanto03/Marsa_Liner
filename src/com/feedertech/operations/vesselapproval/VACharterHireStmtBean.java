package com.feedertech.operations.vesselapproval;

import java.util.List;

public class VACharterHireStmtBean {

	private List<VACharterHireStmtBean> lCharterHireStmtBean;

	private String srno;
	private String charterHireCode;
	private String charterHireStmtCode;
	private String charter_From_Period;
	private String charter_To_Period;
	private double charter_Amount;
	private double Comm_Lash;
	private double other;
	private double Gross_amount;
	private double add_comm;
	private double survey;
	private double offhire_bunker;
	private double misc_agency;
	private double net_amount;
	private double csComEvr;
	private double csComEvrLash;
	
	public Double getLashing() {
		return lashing;
	}

	public void setLashing(Double lashing) {
		this.lashing = lashing;
	}

	public Double getCommunication() {
		return communication;
	}

	public void setCommunication(Double communication) {
		this.communication = communication;
	}

	public Double getEntertainment() {
		return entertainment;
	}

	public void setEntertainment(Double entertainment) {
		this.entertainment = entertainment;
	}

	private Double lashing;
	private Double  communication;
	private Double  entertainment;
	private String remitted_amount;
	private String remitted_date;
	private String othersUsed;
	private String split;
	private String number;
	private String fileName;
	private String vessel;
	private double charterAmt;
	private double days;
	private String tabNo;
	private int vesselApprovalId;
	private String vesselcode;
	private String vesselName;
	private String flag;
	private String chartererName;
	private double  communicationS;
	private double entertainmentS ;
	private double lashingS ;
	private double  victualingS;
	private double  foAmt;
	private double  goAmt;
	private String remittanceDate;
	private String voucherNo;
	private String formulateCheck;

	public List<VACharterHireStmtBean> getlCharterHireStmtBean() {
		return lCharterHireStmtBean;
	}

	public void setlCharterHireStmtBean(List<VACharterHireStmtBean> lCharterHireStmtBean) {
		this.lCharterHireStmtBean = lCharterHireStmtBean;
	}

	public String getCharterHireCode() {
		return charterHireCode;
	}

	public void setCharterHireCode(String charterHireCode) {
		this.charterHireCode = charterHireCode;
	}

	public String getCharterHireStmtCode() {
		return charterHireStmtCode;
	}

	public void setCharterHireStmtCode(String charterHireStmtCode) {
		this.charterHireStmtCode = charterHireStmtCode;
	}

	public String getCharter_From_Period() {
		return charter_From_Period;
	}

	public void setCharter_From_Period(String charter_From_Period) {
		this.charter_From_Period = charter_From_Period;
	}

	public String getCharter_To_Period() {
		return charter_To_Period;
	}

	public void setCharter_To_Period(String charter_To_Period) {
		this.charter_To_Period = charter_To_Period;
	}

	public double getCharter_Amount() {
		return charter_Amount;
	}

	public void setCharter_Amount(double charter_Amount) {
		this.charter_Amount = charter_Amount;
	}

	public double getComm_Lash() {
		return Comm_Lash;
	}

	public void setComm_Lash(double comm_Lash) {
		Comm_Lash = comm_Lash;
	}

	public double getOther() {
		return other;
	}

	public void setOther(double other) {
		this.other = other;
	}

	public double getGross_amount() {
		return Gross_amount;
	}

	public void setGross_amount(double gross_amount) {
		Gross_amount = gross_amount;
	}

	public double getAdd_comm() {
		return add_comm;
	}

	public void setAdd_comm(double add_comm) {
		this.add_comm = add_comm;
	}

	public double getSurvey() {
		return survey;
	}

	public void setSurvey(double survey) {
		this.survey = survey;
	}

	public double getOffhire_bunker() {
		return offhire_bunker;
	}

	public void setOffhire_bunker(double offhire_bunker) {
		this.offhire_bunker = offhire_bunker;
	}

	public double getMisc_agency() {
		return misc_agency;
	}

	public void setMisc_agency(double misc_agency) {
		this.misc_agency = misc_agency;
	}

	public double getNet_amount() {
		return net_amount;
	}

	public void setNet_amount(double net_amount) {
		this.net_amount = net_amount;
	}

	 

	public String getRemitted_amount() {
		return remitted_amount;
	}

	public void setRemitted_amount(String remitted_amount) {
		this.remitted_amount = remitted_amount;
	}

	public String getRemitted_date() {
		return remitted_date;
	}

	public void setRemitted_date(String remitted_date) {
		this.remitted_date = remitted_date;
	}

	

	public String getSrno() {
		return srno;
	}

	public void setSrno(String srno) {
		this.srno = srno;
	}

	public String getOthersUsed() {
		return othersUsed;
	}

	public void setOthersUsed(String othersUsed) {
		this.othersUsed = othersUsed;
	}

	public String getSplit() {
		return split;
	}

	public void setSplit(String split) {
		this.split = split;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public double getCharterAmt() {
		return charterAmt;
	}

	public void setCharterAmt(double charterAmt) {
		this.charterAmt = charterAmt;
	}

	public double getDays() {
		return days;
	}

	public void setDays(double days) {
		this.days = days;
	}

	public String getTabNo() {
		return tabNo;
	}

	public void setTabNo(String tabNo) {
		this.tabNo = tabNo;
	}

	public int getVesselApprovalId() {
		return vesselApprovalId;
	}

	public void setVesselApprovalId(int vesselApprovalId) {
		this.vesselApprovalId = vesselApprovalId;
	}

	public String getVesselcode() {
		return vesselcode;
	}

	public void setVesselcode(String vesselcode) {
		this.vesselcode = vesselcode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getChartererName() {
		return chartererName;
	}

	public void setChartererName(String chartererName) {
		this.chartererName = chartererName;
	}

	public double getCommunicationS() {
		return communicationS;
	}

	public void setCommunicationS(double communicationS) {
		this.communicationS = communicationS;
	}

	public double getEntertainmentS() {
		return entertainmentS;
	}

	public void setEntertainmentS(double entertainmentS) {
		this.entertainmentS = entertainmentS;
	}

	public double getLashingS() {
		return lashingS;
	}

	public void setLashingS(double lashingS) {
		this.lashingS = lashingS;
	}

	public double getVictualingS() {
		return victualingS;
	}

	public void setVictualingS(double victualingS) {
		this.victualingS = victualingS;
	}

	public String getRemittanceDate() {
		return remittanceDate;
	}

	public void setRemittanceDate(String remittanceDate) {
		this.remittanceDate = remittanceDate;
	}

	public double getFoAmt() {
		return foAmt;
	}

	public void setFoAmt(double foAmt) {
		this.foAmt = foAmt;
	}

	public double getGoAmt() {
		return goAmt;
	}

	public void setGoAmt(double goAmt) {
		this.goAmt = goAmt;
	}

	public String getVoucherNo() {
		return voucherNo;
	}

	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}

	public String getFormulateCheck() {
		return formulateCheck;
	}

	public void setFormulateCheck(String formulateCheck) {
		this.formulateCheck = formulateCheck;
	}

	public double getCsComEvr() {
		return csComEvr;
	}

	public void setCsComEvr(double csComEvr) {
		this.csComEvr = csComEvr;
	}

	public double getCsComEvrLash() {
		return csComEvrLash;
	}

	public void setCsComEvrLash(double csComEvrLash) {
		this.csComEvrLash = csComEvrLash;
	}

}
