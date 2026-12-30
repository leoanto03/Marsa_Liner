package com.feedertech.finance.controlscreen.charterhirepopupservice;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Charter_statement", formCode = "F3617")
public class CharterHirePopUpBean {
	public Boolean isSuccess;
	public String message;
	public String fromDate;
	public String toDate;
	public int daydiff;
	public String miscAmount;
	public String srno;
	public String flag;
	public String vesselcode;
	public int days;
	public Double add_comm;
	public Double net_amount;
	public Double netAmount;
	public Double lashing;
	public Double communication;
	public Double entertainment;
	public String tabNo;
	public String grossAmount;
	private String formulate;
	private List<CharterHirePopUpBean> dataList;
	private List<CharterHirePopUpBean> files;
	public String ownerdetails;
	public String ownerexpenses;
	public String owneramount;
	public String charterAmount;
	public String expenses;
	public String details;
	public String chartersmtCode;
	public String newamount;
	private double offhire_bunker;
	private double communicationS;
	private double entertainmentS;
	private double lashingS;
	private String amount;
	private String fileNames;
	private List<CharterHirePopUpBean> chDtl;
	private List<CharterHirePopUpBean> chDtl1;
	private String charterHireCode;
	private String charterstmtcode;
	private String formulateCheck;
	private String filename;
	private String filepath;
	private double csComEvr;
	private double csComEvrLash;
	private String csBunkerRemarks;
	
	@AuditLoggable(fieldName = "daydiff", displayName = "Day")
	public int getDaydiff() {
		return daydiff;
	}

	public void setDaydiff(int daydiff) {
		this.daydiff = daydiff;
	}

	@AuditLoggable(fieldName = "netamount", displayName = "Net Amount")
	public Double getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(Double netAmount) {
		this.netAmount = netAmount;
	}

	public String getGrossAmount() {
		return grossAmount;
	}

	public void setGrossAmount(String grossAmount) {
		this.grossAmount = grossAmount;
	}

	public Boolean getIsSuccess() {
		return isSuccess;
	}

	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@AuditLoggable(fieldName = "From_Date", displayName = "From date")
	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	@AuditLoggable(fieldName = "TO_date", displayName = "To Date")
	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	@AuditLoggable(fieldName = "daydiff", displayName = "Day")
	public String getSrno() {
		return srno;
	}

	public void setSrno(String srno) {
		this.srno = srno;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	@AuditLoggable(fieldName = "vesselcode", displayName = "Vessel Code")
	public String getVesselcode() {
		return vesselcode;
	}

	public void setVesselcode(String vesselcode) {
		this.vesselcode = vesselcode;
	}

	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}

	public Double getAdd_comm() {
		return add_comm;
	}

	public void setAdd_comm(Double add_comm) {
		this.add_comm = add_comm;
	}

	public Double getNet_amount() {
		return net_amount;
	}

	public void setNet_amount(Double net_amount) {
		this.net_amount = net_amount;
	}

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

	public String getTabNo() {
		return tabNo;
	}

	public void setTabNo(String tabNo) {
		this.tabNo = tabNo;
	}

	public String getFormulate() {
		return formulate;
	}

	public void setFormulate(String formulate) {
		this.formulate = formulate;
	}

	public List<CharterHirePopUpBean> getDataList() {
		return dataList;
	}

	public void setDataList(List<CharterHirePopUpBean> dataList) {
		this.dataList = dataList;
	}

	public List<CharterHirePopUpBean> getFiles() {
		return files;
	}

	public void setFiles(List<CharterHirePopUpBean> files) {
		this.files = files;
	}

	public String getOwnerdetails() {
		return ownerdetails;
	}

	public void setOwnerdetails(String ownerdetails) {
		this.ownerdetails = ownerdetails;
	}

	public String getOwnerexpenses() {
		return ownerexpenses;
	}

	public void setOwnerexpenses(String ownerexpenses) {
		this.ownerexpenses = ownerexpenses;
	}

	public String getOwneramount() {
		return owneramount;
	}

	public void setOwneramount(String owneramount) {
		this.owneramount = owneramount;
	}

	@AuditLoggable(fieldName = "CharterAmount", displayName = "Charter Amount")
	public String getCharterAmount() {
		return charterAmount;
	}

	public void setCharterAmount(String charterAmount) {
		this.charterAmount = charterAmount;
	}

	public String getExpenses() {
		return expenses;
	}

	public void setExpenses(String expenses) {
		this.expenses = expenses;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	public String getChartersmtCode() {
		return chartersmtCode;
	}

	public void setChartersmtCode(String chartersmtCode) {
		this.chartersmtCode = chartersmtCode;
	}

	public String getNewamount() {
		return newamount;
	}

	public void setNewamount(String newamount) {
		this.newamount = newamount;
	}

	public double getOffhire_bunker() {
		return offhire_bunker;
	}

	public void setOffhire_bunker(double offhire_bunker) {
		this.offhire_bunker = offhire_bunker;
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

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getFileNames() {
		return fileNames;
	}

	public void setFileNames(String fileNames) {
		this.fileNames = fileNames;
	}

	public List<CharterHirePopUpBean> getChDtl() {
		return chDtl;
	}

	public void setChDtl(List<CharterHirePopUpBean> chDtl) {
		this.chDtl = chDtl;
	}

	public List<CharterHirePopUpBean> getChDtl1() {
		return chDtl1;
	}

	public void setChDtl1(List<CharterHirePopUpBean> chDtl1) {
		this.chDtl1 = chDtl1;
	}

	@AuditLoggable(fieldName = "hirecode", displayName = "Charter Hire Code")
	public String getCharterHireCode() {
		return charterHireCode;
	}

	public void setCharterHireCode(String charterHireCode) {
		this.charterHireCode = charterHireCode;
	}

	@AuditLoggable(fieldName = "charterstmtcode", displayName = "CharterStmtCode")
	public String getCharterstmtcode() {
		return charterstmtcode;
	}

	public void setCharterstmtcode(String charterstmtcode) {
		this.charterstmtcode = charterstmtcode;
	}

	public String getFormulateCheck() {
		return formulateCheck;
	}

	public void setFormulateCheck(String formulateCheck) {
		this.formulateCheck = formulateCheck;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getMiscAmount() {
		return miscAmount;
	}

	public void setMiscAmount(String miscAmount) {
		this.miscAmount = miscAmount;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	public double getCsComEvr() {
		return csComEvr;
	}

	public void setCsComEvr(double csComEvr) {
		this.csComEvr = csComEvr;
	}

	@AuditLoggable(fieldName = "evrlash", displayName = "EvrLash")
	public double getCsComEvrLash() {
		return csComEvrLash;
	}

	public void setCsComEvrLash(double csComEvrLash) {
		this.csComEvrLash = csComEvrLash;
	}

	public String getCsBunkerRemarks() {
		return csBunkerRemarks;
	}

	public void setCsBunkerRemarks(String csBunkerRemarks) {
		this.csBunkerRemarks = csBunkerRemarks;
	}

}
