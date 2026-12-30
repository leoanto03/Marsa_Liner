package com.feedertech.finance.tax.einvoice;

/** Marsa company details as printed on its invoices. */
public class EInvoiceIssuerBean {

	private String profileCode;

	private String issuerName;

	private String taxRegistrationNo;

	private String headerAddress;

	private boolean agentProfile;

	private String beneficiaryName;

	private String aedAccount;

	private String usdAccount;

	private String inrAccount;

	private String tradeLicenceNo;

	private String tradeLicenceAuthority;

	public String getProfileCode() {
		return profileCode;
	}

	public void setProfileCode(String profileCode) {
		this.profileCode = profileCode;
	}

	public String getIssuerName() {
		return issuerName;
	}

	public void setIssuerName(String issuerName) {
		this.issuerName = issuerName;
	}

	public String getTaxRegistrationNo() {
		return taxRegistrationNo;
	}

	public void setTaxRegistrationNo(String taxRegistrationNo) {
		this.taxRegistrationNo = taxRegistrationNo;
	}

	public String getHeaderAddress() {
		return headerAddress;
	}

	public void setHeaderAddress(String headerAddress) {
		this.headerAddress = headerAddress;
	}

	public boolean isAgentProfile() {
		return agentProfile;
	}

	public void setAgentProfile(boolean agentProfile) {
		this.agentProfile = agentProfile;
	}

	public String getBeneficiaryName() {
		return beneficiaryName;
	}

	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}

	public String getAedAccount() {
		return aedAccount;
	}

	public void setAedAccount(String aedAccount) {
		this.aedAccount = aedAccount;
	}

	public String getUsdAccount() {
		return usdAccount;
	}

	public void setUsdAccount(String usdAccount) {
		this.usdAccount = usdAccount;
	}

	public String getInrAccount() {
		return inrAccount;
	}

	public void setInrAccount(String inrAccount) {
		this.inrAccount = inrAccount;
	}

	public String getTradeLicenceNo() {
		return tradeLicenceNo;
	}

	public void setTradeLicenceNo(String tradeLicenceNo) {
		this.tradeLicenceNo = tradeLicenceNo;
	}

	public String getTradeLicenceAuthority() {
		return tradeLicenceAuthority;
	}

	public void setTradeLicenceAuthority(String tradeLicenceAuthority) {
		this.tradeLicenceAuthority = tradeLicenceAuthority;
	}
}
