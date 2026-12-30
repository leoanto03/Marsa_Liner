package com.feedertech.operations.vesselapproval;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VESSEL_APPROVAL_CHRTRHIRE_HDR", formCode = "F0007")

public class VACharterHireHDRBean {

	private List<VACharterHireDTLBean> lChaterHireDTLBean;
	private String charterHireCode;
	private Long vesselApprovalId;
	private String vesselCode;
	private String vesselName;
	private String owner;
	private String flag;
	private String chartererCode;
	private String accountHeadCode;
	private String currencyCode;
	private double exchangeRate;
	private String offHireDate;
	private double offHireHfoQty;
	private double offHireMgoQty;
	private double offHireHfoPrice;
	private double offHireMgoPrice;
	private String onHireDate;
	private double onHireHfoQty;
	private double onHireMgoQty;
	private double onHireHfoPrice;
	private double onHireMgoPrice;
	private String addComm;
	private String charterFromDate;
	private String charterToDate;
	private double charterLiability;
	private String bunkerRemarks;
	private String ownerBankDetails;
	private String generalRemarks;
	private String charterPeriodMinType;
	private String charterPeriodMaxType;
	private int charterPeriodMinCount;
	private int charterPeriodMaxCount;
	private double communication;
	private double lashin;
	private String repOrVictual;

	private int dateDiffDays;
	private double charterHireUsdAmount;
	private double totalAmount;
	private double commissionPercent;
	private double netAmount;
	private String vesselMainCode;

	private String title;
	private boolean active;
	private String tabNo;  
	private String laycanDate;
	
	private Double addCommBox;
	private String message;
	private boolean success;

	private double lashing;
	private double victualing;
	private double entertainment;
	private double others;
	
	private List<VACharterHireStmtBean> lCharterHireStmtBean;
	private List<VAInsuranceBean> lVAInsuranceBean;
	private String eStatus;
	
	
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

	public double getEntertainment() {
		return entertainment;
	}

	public void setEntertainment(double entertainment) {
		this.entertainment = entertainment;
	}

	public double getOthers() {
		return others;
	}

	public void setOthers(double others) {
		this.others = others;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<VACharterHireDTLBean> getlChaterHireDTLBean() {
		return lChaterHireDTLBean;
	}

	public void setlChaterHireDTLBean(List<VACharterHireDTLBean> lChaterHireDTLBean) {
		this.lChaterHireDTLBean = lChaterHireDTLBean;
	}

	public String getCharterHireCode() {
		return charterHireCode;
	}

	public void setCharterHireCode(String charterHireCode) {
		this.charterHireCode = charterHireCode;
	}

	public Long getVesselApprovalId() {
		return vesselApprovalId;
	}

	public void setVesselApprovalId(Long vesselApprovalId) {
		this.vesselApprovalId = vesselApprovalId;
	}

	@AuditLoggable(fieldName = "vessel_code", displayName = "Vessel")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getChartererCode() {
		return chartererCode;
	}

	public void setChartererCode(String chartererCode) {
		this.chartererCode = chartererCode;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	@AuditLoggable(fieldName = "currency_code", displayName = "Currency")
	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	@AuditLoggable(fieldName = "exchange_rate", displayName = "Exchage Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public String getOffHireDate() {
		return offHireDate;
	}

	public void setOffHireDate(String offHireDate) {
		this.offHireDate = offHireDate;
	}

	@AuditLoggable(fieldName = "off_hire_hfo_qty", displayName = "Off Hire HFO Qty")
	public double getOffHireHfoQty() {
		return offHireHfoQty;
	}

	public void setOffHireHfoQty(double offHireHfoQty) {
		this.offHireHfoQty = offHireHfoQty;
	}

	@AuditLoggable(fieldName = "off_hire_mgo_qty", displayName = "Off Hire MGO Qty")
	public double getOffHireMgoQty() {
		return offHireMgoQty;
	}

	public void setOffHireMgoQty(double offHireMgoQty) {
		this.offHireMgoQty = offHireMgoQty;
	}

	@AuditLoggable(fieldName = "off_hire_hfo_price", displayName = "Off Hire HFO Price")
	public double getOffHireHfoPrice() {
		return offHireHfoPrice;
	}

	public void setOffHireHfoPrice(double offHireHfoPrice) {
		this.offHireHfoPrice = offHireHfoPrice;
	}

	@AuditLoggable(fieldName = "off_hire_mgo_price", displayName = "Off Hire MGO Price")
	public double getOffHireMgoPrice() {
		return offHireMgoPrice;
	}

	public void setOffHireMgoPrice(double offHireMgoPrice) {
		this.offHireMgoPrice = offHireMgoPrice;
	}

	@AuditLoggable(fieldName = "off_hire_date", displayName = "Off Hire Date")
	public String getOnHireDate() {
		return onHireDate;
	}

	public void setOnHireDate(String onHireDate) {
		this.onHireDate = onHireDate;
	}

	@AuditLoggable(fieldName = "on_hire_hfo_qty", displayName = "On Hire HFO Qty")
	public double getOnHireHfoQty() {
		return onHireHfoQty;
	}

	public void setOnHireHfoQty(double onHireHfoQty) {
		this.onHireHfoQty = onHireHfoQty;
	}

	@AuditLoggable(fieldName = "on_hire_mgo_qty", displayName = "On Hire MGO Qty")
	public double getOnHireMgoQty() {
		return onHireMgoQty;
	}

	public void setOnHireMgoQty(double onHireMgoQty) {
		this.onHireMgoQty = onHireMgoQty;
	}

	@AuditLoggable(fieldName = "on_hire_hfo_price", displayName = "On Hire HFO Price")
	public double getOnHireHfoPrice() {
		return onHireHfoPrice;
	}

	public void setOnHireHfoPrice(double onHireHfoPrice) {
		this.onHireHfoPrice = onHireHfoPrice;
	}

	@AuditLoggable(fieldName = "on_hire_mgo_price", displayName = "On Hire MGO Price")
	public double getOnHireMgoPrice() {
		return onHireMgoPrice;
	}

	public void setOnHireMgoPrice(double onHireMgoPrice) {
		this.onHireMgoPrice = onHireMgoPrice;
	}

	@AuditLoggable(fieldName = "add_comm", displayName = "Add Comm 2.5%")
	public String getAddComm() {
		return addComm;
	}

	public void setAddComm(String addComm) {
		this.addComm = addComm;
	}

	public String getCharterFromDate() {
		return charterFromDate;
	}

	public void setCharterFromDate(String charterFromDate) {
		this.charterFromDate = charterFromDate;
	}

	public String getCharterToDate() {
		return charterToDate;
	}

	public void setCharterToDate(String charterToDate) {
		this.charterToDate = charterToDate;
	}

	public double getCharterLiability() {
		return charterLiability;
	}

	public void setCharterLiability(double charterLiability) {
		this.charterLiability = charterLiability;
	}

	@AuditLoggable(fieldName = "bunker_remarks", displayName = "Bunker Remarks")
	public String getBunkerRemarks() {
		return bunkerRemarks;
	}

	public void setBunkerRemarks(String bunkerRemarks) {
		this.bunkerRemarks = bunkerRemarks;
	}

	@AuditLoggable(fieldName = "ownr_bank_details", displayName = "Owner Bank Details")
	public String getOwnerBankDetails() {
		return ownerBankDetails;
	}

	public void setOwnerBankDetails(String ownerBankDetails) {
		this.ownerBankDetails = ownerBankDetails;
	}

	@AuditLoggable(fieldName = "general_remarks", displayName = "General Remarks")
	public String getGeneralRemarks() {
		return generalRemarks;
	}

	public void setGeneralRemarks(String generalRemarks) {
		this.generalRemarks = generalRemarks;
	}

	@AuditLoggable(fieldName = "charter_period_min_type", displayName = "Charter Period(Min)")
	public String getCharterPeriodMinType() {
		return charterPeriodMinType;
	}

	public void setCharterPeriodMinType(String charterPeriodMinType) {
		this.charterPeriodMinType = charterPeriodMinType;
	}

	@AuditLoggable(fieldName = "charter_period_max_type", displayName = "Charter Period(Max)")
	public String getCharterPeriodMaxType() {
		return charterPeriodMaxType;
	}

	public void setCharterPeriodMaxType(String charterPeriodMaxType) {
		this.charterPeriodMaxType = charterPeriodMaxType;
	}

	public int getCharterPeriodMinCount() {
		return charterPeriodMinCount;
	}

	public void setCharterPeriodMinCount(int charterPeriodMinCount) {
		this.charterPeriodMinCount = charterPeriodMinCount;
	}

	public int getCharterPeriodMaxCount() {
		return charterPeriodMaxCount;
	}

	public void setCharterPeriodMaxCount(int charterPeriodMaxCount) {
		this.charterPeriodMaxCount = charterPeriodMaxCount;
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

	public String getRepOrVictual() {
		return repOrVictual;
	}

	public void setRepOrVictual(String repOrVictual) {
		this.repOrVictual = repOrVictual;
	}

	public int getDateDiffDays() {
		return dateDiffDays;
	}

	public void setDateDiffDays(int dateDiffDays) {
		this.dateDiffDays = dateDiffDays;
	}

	public double getCharterHireUsdAmount() {
		return charterHireUsdAmount;
	}

	public void setCharterHireUsdAmount(double charterHireUsdAmount) {
		this.charterHireUsdAmount = charterHireUsdAmount;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public double getCommissionPercent() {
		return commissionPercent;
	}

	public void setCommissionPercent(double commissionPercent) {
		this.commissionPercent = commissionPercent;
	}

	public double getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(double netAmount) {
		this.netAmount = netAmount;
	}

	public String getVesselMainCode() {
		return vesselMainCode;
	}

	public void setVesselMainCode(String vesselMainCode) {
		this.vesselMainCode = vesselMainCode;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public String getTabNo() {
		return tabNo;
	}

	public void setTabNo(String tabNo) {
		this.tabNo = tabNo;
	}

	public List<VACharterHireStmtBean> getlCharterHireStmtBean() {
		return lCharterHireStmtBean;
	}

	public void setlCharterHireStmtBean(List<VACharterHireStmtBean> lCharterHireStmtBean) {
		this.lCharterHireStmtBean = lCharterHireStmtBean;
	}

	public List<VAInsuranceBean> getlVAInsuranceBean() {
		return lVAInsuranceBean;
	}

	public void setlVAInsuranceBean(List<VAInsuranceBean> lVAInsuranceBean) {
		this.lVAInsuranceBean = lVAInsuranceBean;
	}

	public String getLaycanDate() {
		return laycanDate;
	}

	public void setLaycanDate(String laycanDate) {
		this.laycanDate = laycanDate;
	}

	public Double getAddCommBox() {
		return addCommBox;
	}

	public void setAddCommBox(Double addCommBox) {
		this.addCommBox = addCommBox;
	}

	public String geteStatus() {
		return eStatus;
	}

	public void seteStatus(String eStatus) {
		this.eStatus = eStatus;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	
}
