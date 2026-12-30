package com.feedertech.salesmktg.porttariffDetailsOptimized;

import java.math.BigDecimal;

public class OtherCostOptimizedBean {
	
	private String tariffCode;
	private String port;
	private String vesselName;
	private String voyage;
	private String currency;
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	private String portSequence;
	private Double calctariff;
	private Double calcUsd;
	private BigDecimal calctariffBD;
	private BigDecimal calcUsdBD;
	private String chargeType;
	private double chargeLocal;
	private double chargeUsd;
	private BigDecimal chargeLocalBD;
	private BigDecimal chargeUsdBD;
	private double chargeUnitPrice;
	private String chargeDetails;
	private boolean serviceTaxFlag;
	private String expenseType;
	
	private String voyageclose;
	private boolean pendingWPRClosed;
	
	

	public boolean isServiceTaxFlag() {
		return serviceTaxFlag;
	}

	public void setServiceTaxFlag(boolean serviceTaxFlag) {
		this.serviceTaxFlag = serviceTaxFlag;
	}

	public String getExpenseType() {
		return expenseType;
	}

	public void setExpenseType(String expenseType) {
		this.expenseType = expenseType;
	}

	public String getTariffCode() {
		return tariffCode;
	}

	public void setTariffCode(String tariffCode) {
		this.tariffCode = tariffCode;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

	public Double getCalctariff() {
		return calctariff;
	}

	public void setCalctariff(Double calctariff) {
		this.calctariff = calctariff;
	}

	public Double getCalcUsd() {
		return calcUsd;
	}

	public void setCalcUsd(Double calcUsd) {
		this.calcUsd = calcUsd;
	}

	public BigDecimal getCalctariffBD() {
		return calctariffBD;
	}

	public void setCalctariffBD(BigDecimal calctariffBD) {
		this.calctariffBD = calctariffBD;
	}

	public BigDecimal getCalcUsdBD() {
		return calcUsdBD;
	}

	public void setCalcUsdBD(BigDecimal calcUsdBD) {
		this.calcUsdBD = calcUsdBD;
	}

	public String getChargeType() {
		return chargeType;
	}

	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}

	public double getChargeLocal() {
		return chargeLocal;
	}

	public void setChargeLocal(double chargeLocal) {
		this.chargeLocal = chargeLocal;
	}

	public double getChargeUsd() {
		return chargeUsd;
	}

	public void setChargeUsd(double chargeUsd) {
		this.chargeUsd = chargeUsd;
	}

	public BigDecimal getChargeLocalBD() {
		return chargeLocalBD;
	}

	public void setChargeLocalBD(BigDecimal chargeLocalBD) {
		this.chargeLocalBD = chargeLocalBD;
	}

	public BigDecimal getChargeUsdBD() {
		return chargeUsdBD;
	}

	public void setChargeUsdBD(BigDecimal chargeUsdBD) {
		this.chargeUsdBD = chargeUsdBD;
	}

	public double getChargeUnitPrice() {
		return chargeUnitPrice;
	}

	public void setChargeUnitPrice(double chargeUnitPrice) {
		this.chargeUnitPrice = chargeUnitPrice;
	}

	public String getChargeDetails() {
		return chargeDetails;
	}

	public void setChargeDetails(String chargeDetails) {
		this.chargeDetails = chargeDetails;
	}

	private int portSeq;
	public int getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(int portSeq) {
		this.portSeq = portSeq;
	}
	
	private String jvCreatedDate;
	public String getJvCreatedDate() {
		return jvCreatedDate;
	}

	public void setJvCreatedDate(String jvCreatedDate) {
		this.jvCreatedDate = jvCreatedDate;
	}

	public String getVoyageclose() {
		return voyageclose;
	}

	public void setVoyageclose(String voyageclose) {
		this.voyageclose = voyageclose;
	}

	public boolean getPendingWPRClosed() {
		return pendingWPRClosed;
	}

	public void setPendingWPRClosed(boolean pendingWPRClosed) {
		this.pendingWPRClosed = pendingWPRClosed;
	}

}
