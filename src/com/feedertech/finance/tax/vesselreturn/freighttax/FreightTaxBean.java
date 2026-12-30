package com.feedertech.finance.tax.vesselreturn.freighttax;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "FREIGHT_TAX", formCode = "F0262")
public class FreightTaxBean {
	private String freightTaxCode;
	private String vesselCode;
	private String vesselName;
	private String voyageNo;
	private String portCode;
	private String portName;
	private String portSequence;
	private String tdsNatureType;
	private String arrivalDate;
	private String departureDate;
	private String userId;
	private String id;
	private String text;
	private String currencyCode;
	private double exchangeRate;

	private double prepaidAmtLocal;
	private double prepaidAmtUsd;
	private double payableAtDestAmtLocal;
	private double payableAtDestAmtUsd;
	private double collectedOnImportAmtLocal;
	private double collectedOnImportAmtUsd;
	private double thcAmtLocal;
	private double thcAmtUsd;
	private double haulageAmtLocal;
	private double haulageAmtUsd;
	private double bunkerAdjustAmtLocal;
	private double bunkerAdjustAmtUsd;
	private double totalAmtLocal;
	private double totalAmtUsd;
	private double incomePercOfGrosRate;
	private double taxPayablePercRate;
	private double surchargePercRate;
	private double educationalCessPercRate;
	private double taxPayablePercAmtLocal;
	private double taxPayablePercAmtUsd;
	private double incomePercOfGrosAmtLocal;
	private double incomePercOfGrosAmtUsd;
	private double surchargePercAmtLocal;
	private double surchargePercAmtUsd;
	private double educationalCessLocal;
	private double educationalCessUsd;
	private double grossTaxAmtLocal;
	private double grossTaxAmtUsd;
	private double netTaxPayableAmtLocal;
	private double netTaxPayableAmtUsd;
	private double advanceTaxPaidAmtLocal;
	private double advanceTaxPaidAmtUsd;
	private double finalTaxPaidAmtLocal;
	private double finalTaxPaidAmtUsd;
	private double refundAmtLocal;
	private double refundAmtUsd;

	public String getFreightTaxCode() {
		return freightTaxCode;
	}

	public void setFreightTaxCode(String freightTaxCode) {
		this.freightTaxCode = freightTaxCode;
	}

	@AuditLoggable(fieldName = "vessel_id", displayName = "Vessel")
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

	@AuditLoggable(fieldName = "voyage_id", displayName = "Voyage")
	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	@AuditLoggable(fieldName = "port", displayName = "Port")
	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public String getTdsNatureType() {
		return tdsNatureType;
	}

	public void setTdsNatureType(String tdsNatureType) {
		this.tdsNatureType = tdsNatureType;
	}

	public String getArrivalDate() {
		return arrivalDate;
	}

	public void setArrivalDate(String arrivalDate) {
		this.arrivalDate = arrivalDate;
	}

	public String getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(String departureDate) {
		this.departureDate = departureDate;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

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

	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	@AuditLoggable(fieldName = "ex_rate", displayName = "Exchange Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "freight_prepaid", displayName = "Prepaid Amount Local")
	public double getPrepaidAmtLocal() {
		return prepaidAmtLocal;
	}

	public void setPrepaidAmtLocal(double prepaidAmtLocal) {
		this.prepaidAmtLocal = prepaidAmtLocal;
	}

	public double getPrepaidAmtUsd() {
		return prepaidAmtUsd;
	}

	public void setPrepaidAmtUsd(double prepaidAmtUsd) {
		this.prepaidAmtUsd = prepaidAmtUsd;
	}

	@AuditLoggable(fieldName = "FREIGHT_COLLECT_EXPORT", displayName = "Payable At Destination Local")
	public double getPayableAtDestAmtLocal() {
		return payableAtDestAmtLocal;
	}

	public void setPayableAtDestAmtLocal(double payableAtDestAmtLocal) {
		this.payableAtDestAmtLocal = payableAtDestAmtLocal;
	}

	public double getPayableAtDestAmtUsd() {
		return payableAtDestAmtUsd;
	}

	public void setPayableAtDestAmtUsd(double payableAtDestAmtUsd) {
		this.payableAtDestAmtUsd = payableAtDestAmtUsd;
	}

	@AuditLoggable(fieldName = "FREIGHT_COLLECT_IMPORT", displayName = "Collected On Imports Local")
	public double getCollectedOnImportAmtLocal() {
		return collectedOnImportAmtLocal;
	}

	public void setCollectedOnImportAmtLocal(double collectedOnImportAmtLocal) {
		this.collectedOnImportAmtLocal = collectedOnImportAmtLocal;
	}

	public double getCollectedOnImportAmtUsd() {
		return collectedOnImportAmtUsd;
	}

	public void setCollectedOnImportAmtUsd(double collectedOnImportAmtUsd) {
		this.collectedOnImportAmtUsd = collectedOnImportAmtUsd;
	}

	@AuditLoggable(fieldName = "THC_AMT", displayName = "THC Collection Local")
	public double getThcAmtLocal() {
		return thcAmtLocal;
	}

	public void setThcAmtLocal(double thcAmtLocal) {
		this.thcAmtLocal = thcAmtLocal;
	}

	public double getThcAmtUsd() {
		return thcAmtUsd;
	}

	public void setThcAmtUsd(double thcAmtUsd) {
		this.thcAmtUsd = thcAmtUsd;
	}

	@AuditLoggable(fieldName = "HAULAGE_AMT", displayName = "Haulage Collection Local")
	public double getHaulageAmtLocal() {
		return haulageAmtLocal;
	}

	public void setHaulageAmtLocal(double haulageAmtLocal) {
		this.haulageAmtLocal = haulageAmtLocal;
	}

	public double getHaulageAmtUsd() {
		return haulageAmtUsd;
	}

	public void setHaulageAmtUsd(double haulageAmtUsd) {
		this.haulageAmtUsd = haulageAmtUsd;
	}

	@AuditLoggable(fieldName = "BUNKER_COLLECTION", displayName = "Bunker Adjustment Local")
	public double getBunkerAdjustAmtLocal() {
		return bunkerAdjustAmtLocal;
	}

	public void setBunkerAdjustAmtLocal(double bunkerAdjustAmtLocal) {
		this.bunkerAdjustAmtLocal = bunkerAdjustAmtLocal;
	}

	public double getBunkerAdjustAmtUsd() {
		return bunkerAdjustAmtUsd;
	}

	public void setBunkerAdjustAmtUsd(double bunkerAdjustAmtUsd) {
		this.bunkerAdjustAmtUsd = bunkerAdjustAmtUsd;
	}

	public double getTotalAmtLocal() {
		return totalAmtLocal;
	}

	public void setTotalAmtLocal(double totalAmtLocal) {
		this.totalAmtLocal = totalAmtLocal;
	}

	public double getTotalAmtUsd() {
		return totalAmtUsd;
	}

	public void setTotalAmtUsd(double totalAmtUsd) {
		this.totalAmtUsd = totalAmtUsd;
	}

	public double getIncomePercOfGrosRate() {
		return incomePercOfGrosRate;
	}

	public void setIncomePercOfGrosRate(double incomePercOfGrosRate) {
		this.incomePercOfGrosRate = incomePercOfGrosRate;
	}

	@AuditLoggable(fieldName = "TAX_PAYABLE", displayName = "Tax Payable Per Rate")
	public double getTaxPayablePercRate() {
		return taxPayablePercRate;
	}

	public void setTaxPayablePercRate(double taxPayablePercRate) {
		this.taxPayablePercRate = taxPayablePercRate;
	}

	@AuditLoggable(fieldName = "SURCHARGE", displayName = "Surcharge Per Rate")
	public double getSurchargePercRate() {
		return surchargePercRate;
	}

	public void setSurchargePercRate(double surchargePercRate) {
		this.surchargePercRate = surchargePercRate;
	}

	@AuditLoggable(fieldName = "EDU_CESS", displayName = "Educational Cess Per Rate")
	public double getEducationalCessPercRate() {
		return educationalCessPercRate;
	}

	public void setEducationalCessPercRate(double educationalCessPercRate) {
		this.educationalCessPercRate = educationalCessPercRate;
	}

	public double getTaxPayablePercAmtLocal() {
		return taxPayablePercAmtLocal;
	}

	public void setTaxPayablePercAmtLocal(double taxPayablePercAmtLocal) {
		this.taxPayablePercAmtLocal = taxPayablePercAmtLocal;
	}

	public double getTaxPayablePercAmtUsd() {
		return taxPayablePercAmtUsd;
	}

	public void setTaxPayablePercAmtUsd(double taxPayablePercAmtUsd) {
		this.taxPayablePercAmtUsd = taxPayablePercAmtUsd;
	}

	@AuditLoggable(fieldName = "INCOME_PERCENT", displayName = "Income of the gross amount")
	public double getIncomePercOfGrosAmtLocal() {
		return incomePercOfGrosAmtLocal;
	}

	public void setIncomePercOfGrosAmtLocal(double incomePercOfGrosAmtLocal) {
		this.incomePercOfGrosAmtLocal = incomePercOfGrosAmtLocal;
	}

	public double getIncomePercOfGrosAmtUsd() {
		return incomePercOfGrosAmtUsd;
	}

	public void setIncomePercOfGrosAmtUsd(double incomePercOfGrosAmtUsd) {
		this.incomePercOfGrosAmtUsd = incomePercOfGrosAmtUsd;
	}

	public double getSurchargePercAmtLocal() {
		return surchargePercAmtLocal;
	}

	public void setSurchargePercAmtLocal(double surchargePercAmtLocal) {
		this.surchargePercAmtLocal = surchargePercAmtLocal;
	}

	public double getSurchargePercAmtUsd() {
		return surchargePercAmtUsd;
	}

	public void setSurchargePercAmtUsd(double surchargePercAmtUsd) {
		this.surchargePercAmtUsd = surchargePercAmtUsd;
	}

	public double getEducationalCessLocal() {
		return educationalCessLocal;
	}

	public void setEducationalCessLocal(double educationalCessLocal) {
		this.educationalCessLocal = educationalCessLocal;
	}

	public double getEducationalCessUsd() {
		return educationalCessUsd;
	}

	public void setEducationalCessUsd(double educationalCessUsd) {
		this.educationalCessUsd = educationalCessUsd;
	}

	@AuditLoggable(fieldName = "GROSS_AMT_LOCAL", displayName = "Gross Tax Amount Local")
	public double getGrossTaxAmtLocal() {
		return grossTaxAmtLocal;
	}

	public void setGrossTaxAmtLocal(double grossTaxAmtLocal) {
		this.grossTaxAmtLocal = grossTaxAmtLocal;
	}

	@AuditLoggable(fieldName = "GROSS_AMT_USD", displayName = "Gross Tax Amount USD")
	public double getGrossTaxAmtUsd() {
		return grossTaxAmtUsd;
	}

	public void setGrossTaxAmtUsd(double grossTaxAmtUsd) {
		this.grossTaxAmtUsd = grossTaxAmtUsd;
	}

	@AuditLoggable(fieldName = "NET_TAX_AMT_LOCAL", displayName = "Net Tax payable Amount Local")
	public double getNetTaxPayableAmtLocal() {
		return netTaxPayableAmtLocal;
	}

	public void setNetTaxPayableAmtLocal(double netTaxPayableAmtLocal) {
		this.netTaxPayableAmtLocal = netTaxPayableAmtLocal;
	}

	@AuditLoggable(fieldName = "NET_TAX_AMT_USD", displayName = "Net Tax payable Amount USD")
	public double getNetTaxPayableAmtUsd() {
		return netTaxPayableAmtUsd;
	}

	public void setNetTaxPayableAmtUsd(double netTaxPayableAmtUsd) {
		this.netTaxPayableAmtUsd = netTaxPayableAmtUsd;
	}

	@AuditLoggable(fieldName = "ADVANCE_TAX_PAID_AMT", displayName = "Advance Tax Paid Local")
	public double getAdvanceTaxPaidAmtLocal() {
		return advanceTaxPaidAmtLocal;
	}

	public void setAdvanceTaxPaidAmtLocal(double advanceTaxPaidAmtLocal) {
		this.advanceTaxPaidAmtLocal = advanceTaxPaidAmtLocal;
	}

	public double getAdvanceTaxPaidAmtUsd() {
		return advanceTaxPaidAmtUsd;
	}

	public void setAdvanceTaxPaidAmtUsd(double advanceTaxPaidAmtUsd) {
		this.advanceTaxPaidAmtUsd = advanceTaxPaidAmtUsd;
	}

	public double getFinalTaxPaidAmtLocal() {
		return finalTaxPaidAmtLocal;
	}

	public void setFinalTaxPaidAmtLocal(double finalTaxPaidAmtLocal) {
		this.finalTaxPaidAmtLocal = finalTaxPaidAmtLocal;
	}

	public double getFinalTaxPaidAmtUsd() {
		return finalTaxPaidAmtUsd;
	}

	public void setFinalTaxPaidAmtUsd(double finalTaxPaidAmtUsd) {
		this.finalTaxPaidAmtUsd = finalTaxPaidAmtUsd;
	}

	public double getRefundAmtLocal() {
		return refundAmtLocal;
	}

	public void setRefundAmtLocal(double refundAmtLocal) {
		this.refundAmtLocal = refundAmtLocal;
	}

	public double getRefundAmtUsd() {
		return refundAmtUsd;
	}

	public void setRefundAmtUsd(double refundAmtUsd) {
		this.refundAmtUsd = refundAmtUsd;
	}

	@AuditLoggable(fieldName = "port_sequence", displayName = "Port Sequence")
	public String getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

}
