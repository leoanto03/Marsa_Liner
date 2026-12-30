package com.feedertech.finance.controlscreen.charterhiremaster;

import java.util.List;

import com.feedertech.operations.vesselapproval.VesselMasterBean;

public class CharterHireMasterDTO {

	public String charterHireCode;
	public String vesselCode;
	public String owner;
	public String chartereCode;
	public String accountheadCode;
	public String currencyCode;
	public String periodOfagreement;
	public String agreementDays;
	public String exchangeRate;
	public String remarks;
	public String charterTerms;
	public String chartertermsFromDate;
	public String chartertermsToDate;
	public String charterTermsVoyage;

	public List<CharterHireMasterBean> lcharterhiremaster;
	private List<VesselMasterBean> linsurancemaster;

	// Added for vessel Approval

	private int approvalId;

	/**
	 * @return the vesselCode
	 */
	public String getVesselCode() {
		return vesselCode;
	}

	/**
	 * @param vesselCode
	 *            the vesselCode to set
	 */
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	/**
	 * @return the owner
	 */
	public String getOwner() {
		return owner;
	}

	/**
	 * @param owner
	 *            the owner to set
	 */
	public void setOwner(String owner) {
		this.owner = owner;
	}

	/**
	 * @return the chartereCode
	 */
	public String getChartereCode() {
		return chartereCode;
	}

	/**
	 * @param chartereCode
	 *            the chartereCode to set
	 */
	public void setChartereCode(String chartereCode) {
		this.chartereCode = chartereCode;
	}

	/**
	 * @return the accountheadCode
	 */
	public String getAccountheadCode() {
		return accountheadCode;
	}

	/**
	 * @param accountheadCode
	 *            the accountheadCode to set
	 */
	public void setAccountheadCode(String accountheadCode) {
		this.accountheadCode = accountheadCode;
	}

	/**
	 * @return the currencyCode
	 */
	public String getCurrencyCode() {
		return currencyCode;
	}

	/**
	 * @param currencyCode
	 *            the currencyCode to set
	 */
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	/**
	 * @return the periodOfagreement
	 */
	public String getPeriodOfagreement() {
		return periodOfagreement;
	}

	/**
	 * @param periodOfagreement
	 *            the periodOfagreement to set
	 */
	public void setPeriodOfagreement(String periodOfagreement) {
		this.periodOfagreement = periodOfagreement;
	}

	/**
	 * @return the exchangeRate
	 */
	public String getExchangeRate() {
		return exchangeRate;
	}

	/**
	 * @param exchangeRate
	 *            the exchangeRate to set
	 */
	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	/**
	 * @return the remarks
	 */
	public String getRemarks() {
		return remarks;
	}

	/**
	 * @param remarks
	 *            the remarks to set
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	/**
	 * @return the charterTerms
	 */
	public String getCharterTerms() {
		return charterTerms;
	}

	/**
	 * @return the chartertermsFromDate
	 */
	public String getChartertermsFromDate() {
		return chartertermsFromDate;
	}

	/**
	 * @param chartertermsFromDate
	 *            the chartertermsFromDate to set
	 */
	public void setChartertermsFromDate(String chartertermsFromDate) {
		this.chartertermsFromDate = chartertermsFromDate;
	}

	/**
	 * @return the chartertermsToDate
	 */
	public String getChartertermsToDate() {
		return chartertermsToDate;
	}

	/**
	 * @param chartertermsToDate
	 *            the chartertermsToDate to set
	 */
	public void setChartertermsToDate(String chartertermsToDate) {
		this.chartertermsToDate = chartertermsToDate;
	}

	/**
	 * @return the charterTermsVoyage
	 */
	public String getCharterTermsVoyage() {
		return charterTermsVoyage;
	}

	/**
	 * @param charterTermsVoyage
	 *            the charterTermsVoyage to set
	 */
	public void setCharterTermsVoyage(String charterTermsVoyage) {
		this.charterTermsVoyage = charterTermsVoyage;
	}

	/**
	 * @param charterTerms
	 *            the charterTerms to set
	 */
	public void setCharterTerms(String charterTerms) {
		this.charterTerms = charterTerms;
	}

	/**
	 * @return the lcharterhiremaster
	 */
	public List<CharterHireMasterBean> getLcharterhiremaster() {
		return lcharterhiremaster;
	}

	/**
	 * @param lcharterhiremaster
	 *            the lcharterhiremaster to set
	 */
	public void setLcharterhiremaster(List<CharterHireMasterBean> lcharterhiremaster) {
		this.lcharterhiremaster = lcharterhiremaster;
	}

	/**
	 * @return the charterHireCode
	 */
	public String getCharterHireCode() {
		return charterHireCode;
	}

	/**
	 * @param charterHireCode
	 *            the charterHireCode to set
	 */
	public void setCharterHireCode(String charterHireCode) {
		this.charterHireCode = charterHireCode;
	}

	/**
	 * @return the agreementDays
	 */
	public String getAgreementDays() {
		return agreementDays;
	}

	/**
	 * @param agreementDays
	 *            the agreementDays to set
	 */
	public void setAgreementDays(String agreementDays) {
		this.agreementDays = agreementDays;
	}

	public List<VesselMasterBean> getLinsurancemaster() {
		return linsurancemaster;
	}

	public void setLinsurancemaster(List<VesselMasterBean> linsurancemaster) {
		this.linsurancemaster = linsurancemaster;
	}

	public int getApprovalId() {
		return approvalId;
	}

	public void setApprovalId(int approvalId) {
		this.approvalId = approvalId;
	}

}
