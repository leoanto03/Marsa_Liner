package com.feedertech.finance.invoice;

import java.util.ArrayList;
import java.util.List;

public class InvoiceIssuerProfile {

	private String profileCode;
	private String issuerName;
	private String taxRegistrationNo;
	private String headerAddress;
	private String headerSubTitle;
	private String footerAddress;
	private String footerTelephone;
	private String footerFax;
	private String footerEmail;
	private String website;
	private String issuerDeclaration;
	private String displayCompanyCode;
	private boolean agentProfile;
	private List<InvoiceIssuerBankDetail> bankDetails = new ArrayList<InvoiceIssuerBankDetail>();

	public String getProfileCode() { return profileCode; }
	public void setProfileCode(String profileCode) { this.profileCode = profileCode; }
	public String getIssuerName() { return issuerName; }
	public void setIssuerName(String issuerName) { this.issuerName = issuerName; }
	public String getTaxRegistrationNo() { return taxRegistrationNo; }
	public void setTaxRegistrationNo(String taxRegistrationNo) { this.taxRegistrationNo = taxRegistrationNo; }
	public String getHeaderAddress() { return headerAddress; }
	public void setHeaderAddress(String headerAddress) { this.headerAddress = headerAddress; }
	public String getHeaderSubTitle() { return headerSubTitle; }
	public void setHeaderSubTitle(String headerSubTitle) { this.headerSubTitle = headerSubTitle; }
	public String getFooterAddress() { return footerAddress; }
	public void setFooterAddress(String footerAddress) { this.footerAddress = footerAddress; }
	public String getFooterTelephone() { return footerTelephone; }
	public void setFooterTelephone(String footerTelephone) { this.footerTelephone = footerTelephone; }
	public String getFooterFax() { return footerFax; }
	public void setFooterFax(String footerFax) { this.footerFax = footerFax; }
	public String getFooterEmail() { return footerEmail; }
	public void setFooterEmail(String footerEmail) { this.footerEmail = footerEmail; }
	public String getWebsite() { return website; }
	public void setWebsite(String website) { this.website = website; }
	public String getIssuerDeclaration() { return issuerDeclaration; }
	public void setIssuerDeclaration(String issuerDeclaration) { this.issuerDeclaration = issuerDeclaration; }
	public String getDisplayCompanyCode() { return displayCompanyCode; }
	public void setDisplayCompanyCode(String displayCompanyCode) { this.displayCompanyCode = displayCompanyCode; }
	public boolean isAgentProfile() { return agentProfile; }
	public void setAgentProfile(boolean agentProfile) { this.agentProfile = agentProfile; }
	public List<InvoiceIssuerBankDetail> getBankDetails() { return bankDetails; }
	public void setBankDetails(List<InvoiceIssuerBankDetail> bankDetails) { this.bankDetails = bankDetails; }
}
