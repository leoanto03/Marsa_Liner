package com.feedertech.finance.controlscreen.tariff.pdatariff;

import java.math.BigDecimal;
import java.util.List;

public class PdaTariffMasterBean {

	private Integer pdaTariffId;
	private String vesselCode;
	private String vesselName;
	private String portCode;
	private String terminalCode;
	private String validityFrom;
	private String validityTo;
	private String currencyCode;
	private BigDecimal grandTotal;
	private String portTariffFileName;
	private String calcExcelFileName;
	private String changesFileName;
	private List<PdaTariffCostDetailBean> costDetails;

	public Integer getPdaTariffId() {
		return pdaTariffId;
	}

	public void setPdaTariffId(Integer pdaTariffId) {
		this.pdaTariffId = pdaTariffId;
	}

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

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getTerminalCode() {
		return terminalCode;
	}

	public void setTerminalCode(String terminalCode) {
		this.terminalCode = terminalCode;
	}

	public String getValidityFrom() {
		return validityFrom;
	}

	public void setValidityFrom(String validityFrom) {
		this.validityFrom = validityFrom;
	}

	public String getValidityTo() {
		return validityTo;
	}

	public void setValidityTo(String validityTo) {
		this.validityTo = validityTo;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public BigDecimal getGrandTotal() {
		return grandTotal;
	}

	public void setGrandTotal(BigDecimal grandTotal) {
		this.grandTotal = grandTotal;
	}

	public String getPortTariffFileName() {
		return portTariffFileName;
	}

	public void setPortTariffFileName(String portTariffFileName) {
		this.portTariffFileName = portTariffFileName;
	}

	public String getCalcExcelFileName() {
		return calcExcelFileName;
	}

	public void setCalcExcelFileName(String calcExcelFileName) {
		this.calcExcelFileName = calcExcelFileName;
	}

	public String getChangesFileName() {
		return changesFileName;
	}

	public void setChangesFileName(String changesFileName) {
		this.changesFileName = changesFileName;
	}

	public List<PdaTariffCostDetailBean> getCostDetails() {
		return costDetails;
	}

	public void setCostDetails(List<PdaTariffCostDetailBean> costDetails) {
		this.costDetails = costDetails;
	}
}
