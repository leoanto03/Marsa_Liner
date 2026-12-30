package com.feedertech.master.agencyAgreement;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "agency_agreement", formCode = "F3862")
public class agencyAgreementBean {

	private String agentNumber;
	private String agent;
	private String regOffice;
	private String disDate;
	private String fromLineNo;
	private String toLineNo;
	private String territory;
	private String agencyFee;
	private String ladenExports;
	private String ladenImports;
	private String emptyExports;
	private String emptyImports;
	private String bank;
	private String agentAddress;
	private String conveyance;
	private String serviceCharge;
	private String agencyCommunication;
	private String agentAgreementId;
    private String agreementDate;
    private String incorporatedIn;
    private String registeredOffice;
    private String agentActivities;
    private String localCurrency;
    private String principalActivities;
    private String containerDamage;
    private String inlandPorts;
    
    

	public String getAgreementDate() {
		return agreementDate;
	}

	public void setAgreementDate(String agreementDate) {
		this.agreementDate = agreementDate;
	}

	public String getIncorporatedIn() {
		return incorporatedIn;
	}

	public void setIncorporatedIn(String incorporatedIn) {
		this.incorporatedIn = incorporatedIn;
	}

	public String getRegisteredOffice() {
		return registeredOffice;
	}

	public void setRegisteredOffice(String registeredOffice) {
		this.registeredOffice = registeredOffice;
	}

	public String getAgentActivities() {
		return agentActivities;
	}

	public void setAgentActivities(String agentActivities) {
		this.agentActivities = agentActivities;
	}

	public String getLocalCurrency() {
		return localCurrency;
	}

	public void setLocalCurrency(String localCurrency) {
		this.localCurrency = localCurrency;
	}

	public String getPrincipalActivities() {
		return principalActivities;
	}

	public void setPrincipalActivities(String principalActivities) {
		this.principalActivities = principalActivities;
	}

	public String getContainerDamage() {
		return containerDamage;
	}

	public void setContainerDamage(String containerDamage) {
		this.containerDamage = containerDamage;
	}

	public String getInlandPorts() {
		return inlandPorts;
	}

	public void setInlandPorts(String inlandPorts) {
		this.inlandPorts = inlandPorts;
	}

	public String getAgentAgreementId() {
		return agentAgreementId;
	}

	public void setAgentAgreementId(String agentAgreementId) {
		this.agentAgreementId = agentAgreementId;
	}

	@AuditLoggable(fieldName = "agentNumber", displayName = "Agent Number")
	public String getAgentNumber() {
		return agentNumber;
	}

	public void setAgentNumber(String agentNumber) {
		this.agentNumber = agentNumber;
	}

	@AuditLoggable(fieldName = "conveyance", displayName = "Conveyance")
	public String getConveyance() {
		return conveyance;
	}

	public void setConveyance(String conveyance) {
		this.conveyance = conveyance;
	}

	@AuditLoggable(fieldName = "serviceCharge", displayName = "Service Charge")
	public String getServiceCharge() {
		return serviceCharge;
	}

	public void setServiceCharge(String serviceCharge) {
		this.serviceCharge = serviceCharge;
	}

	@AuditLoggable(fieldName = "agencyCommunication", displayName = "Agency Communication")
	public String getAgencyCommunication() {
		return agencyCommunication;
	}

	public void setAgencyCommunication(String agencyCommunication) {
		this.agencyCommunication = agencyCommunication;
	}

	@AuditLoggable(fieldName = "agentAddress", displayName = "Agent Address")
	public String getAgentAddress() {
		return agentAddress;
	}

	public void setAgentAddress(String agentAddress) {
		this.agentAddress = agentAddress;
	}

	private boolean success;

	@AuditLoggable(fieldName = "agent", displayName = "Agent")
	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	@AuditLoggable(fieldName = "regOffice", displayName = "Registered Office")
	public String getRegOffice() {
		return regOffice;
	}

	public void setRegOffice(String regOffice) {
		this.regOffice = regOffice;
	}

	@AuditLoggable(fieldName = "disDate", displayName = "Discharge Date")
	public String getDisDate() {
		return disDate;
	}

	public void setDisDate(String disDate) {
		this.disDate = disDate;
	}

	@AuditLoggable(fieldName = "fromLineNo", displayName = "From Line No")
	public String getFromLineNo() {
		return fromLineNo;
	}

	public void setFromLineNo(String fromLineNo) {
		this.fromLineNo = fromLineNo;
	}

	@AuditLoggable(fieldName = "toLineNo", displayName = "To Line No")
	public String getToLineNo() {
		return toLineNo;
	}

	public void setToLineNo(String toLineNo) {
		this.toLineNo = toLineNo;
	}

	@AuditLoggable(fieldName = "territory", displayName = "Territory")
	public String getTerritory() {
		return territory;
	}

	public void setTerritory(String territory) {
		this.territory = territory;
	}

	@AuditLoggable(fieldName = "agencyFee", displayName = "Agency Fee")
	public String getAgencyFee() {
		return agencyFee;
	}

	public void setAgencyFee(String agencyFee) {
		this.agencyFee = agencyFee;
	}

	@AuditLoggable(fieldName = "ladenExports", displayName = "Laden Exports")
	public String getLadenExports() {
		return ladenExports;
	}

	public void setLadenExports(String ladenExports) {
		this.ladenExports = ladenExports;
	}

	@AuditLoggable(fieldName = "ladenImports", displayName = "Laden Imports")
	public String getLadenImports() {
		return ladenImports;
	}

	public void setLadenImports(String ladenImports) {
		this.ladenImports = ladenImports;
	}

	@AuditLoggable(fieldName = "emptyExports", displayName = "Empty Exports")
	public String getEmptyExports() {
		return emptyExports;
	}

	public void setEmptyExports(String emptyExports) {
		this.emptyExports = emptyExports;
	}

	@AuditLoggable(fieldName = "emptyImports", displayName = "Empty Imports")
	public String getEmptyImports() {
		return emptyImports;
	}

	public void setEmptyImports(String emptyImports) {
		this.emptyImports = emptyImports;
	}

	@AuditLoggable(fieldName = "bank", displayName = "Bank")
	public String getBank() {
		return bank;
	}

	public void setBank(String bank) {
		this.bank = bank;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	private String bankName;
	private String bankAddress;
	private String bankNo;
	private String swiftCode;
	private String accountNo;

	@AuditLoggable(fieldName = "accountNo", displayName = "Account Number")
	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	@AuditLoggable(fieldName = "bankName", displayName = "Bank Name")
	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	@AuditLoggable(fieldName = "bankAddress", displayName = "Bank Address")
	public String getBankAddress() {
		return bankAddress;
	}

	public void setBankAddress(String bankAddress) {
		this.bankAddress = bankAddress;
	}

	@AuditLoggable(fieldName = "bankNo", displayName = "Bank Number")
	public String getBankNo() {
		return bankNo;
	}

	public void setBankNo(String bankNo) {
		this.bankNo = bankNo;
	}

	@AuditLoggable(fieldName = "swiftCode", displayName = "SWIFT Code")
	public String getSwiftCode() {
		return swiftCode;
	}

	public void setSwiftCode(String swiftCode) {
		this.swiftCode = swiftCode;
	}

	// Resolved vendor name for read-only display (View screen). The "agent" field
	// stays the vendor_code so the Add/Edit <selectivity> dropdown can reselect it.
	private String agentName;
	private String ctm;
	private String signatoryName;

	@AuditLoggable(fieldName = "agentName", displayName = "Agent")
	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	@AuditLoggable(fieldName = "ctm", displayName = "CTM")
	public String getCtm() {
		return ctm;
	}

	public void setCtm(String ctm) {
		this.ctm = ctm;
	}

	@AuditLoggable(fieldName = "signatoryName", displayName = "Signatory Name")
	public String getSignatoryName() {
		return signatoryName;
	}

	public void setSignatoryName(String signatoryName) {
		this.signatoryName = signatoryName;
	}

	private List<agencyAgreementBean> mainList;
	private List<agencyAgreementBean> bankList;

	public List<agencyAgreementBean> getMainList() {
		return mainList;
	}

	public void setMainList(List<agencyAgreementBean> mainList) {
		this.mainList = mainList;
	}

	public List<agencyAgreementBean> getBankList() {
		return bankList;
	}

	public void setBankList(List<agencyAgreementBean> bankList) {
		this.bankList = bankList;
	}
	
	@AuditLoggable(fieldName = "mainListData", displayName = "Main List Details")
	public String getMainListData() {

	    if (mainList == null || mainList.isEmpty()) {
	        return "";
	    }

	    StringBuilder sb = new StringBuilder();

	    for (agencyAgreementBean b : mainList) {
	        sb.append("AgentNumber: ").append(b.getAgentNumber())
	          .append(", Agent: ").append(b.getAgent())
	          .append(", RegOffice: ").append(b.getRegOffice())
	          .append(", DisDate: ").append(b.getDisDate())
	          .append(", FromLineNo: ").append(b.getFromLineNo())
	          .append(", ToLineNo: ").append(b.getToLineNo())
	          .append(", Territory: ").append(b.getTerritory())
	          .append(", AgencyFee: ").append(b.getAgencyFee())
	          .append(", LadenExports: ").append(b.getLadenExports())
	          .append(", LadenImports: ").append(b.getLadenImports())
	          .append(", EmptyExports: ").append(b.getEmptyExports())
	          .append(", EmptyImports: ").append(b.getEmptyImports())
	          .append(", AgentAddress: ").append(b.getAgentAddress())
	          .append(", Conveyance: ").append(b.getConveyance())
	          .append(", ServiceCharge: ").append(b.getServiceCharge())
	          .append(", AgencyCommunication: ").append(b.getAgencyCommunication())
	          .append(" | ");
	    }

	    return sb.toString();
	}


	@AuditLoggable(fieldName = "bankListData", displayName = "Bank List")
	public String getBankListData() {
	    if (bankList == null || bankList.isEmpty()) {
	        return "";
	    }
	    StringBuilder sb = new StringBuilder();
	    for (agencyAgreementBean b : bankList) {
	        sb.append("BankName: ").append(b.getBankName())
	          .append(", AccountNo: ").append(b.getAccountNo())
	          .append(", Swift: ").append(b.getSwiftCode())
	          .append(", BankNumber: ").append(b.getBankNo())
	          .append(", BankAddress: ").append(b.getBankAddress())

	          .append(" | ");
	    }
	    return sb.toString();
	}

	
	private String contactPerson;
	private String designation;
	private String address;
	private String email;
	private String phone;

	private String importCommission;
	private String exportCommission;
	private String crossTrade;
	private String transshipment;
	private String demurrageCommission;

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getImportCommission() {
		return importCommission;
	}

	public void setImportCommission(String importCommission) {
		this.importCommission = importCommission;
	}

	public String getExportCommission() {
		return exportCommission;
	}

	public void setExportCommission(String exportCommission) {
		this.exportCommission = exportCommission;
	}

	public String getCrossTrade() {
		return crossTrade;
	}

	public void setCrossTrade(String crossTrade) {
		this.crossTrade = crossTrade;
	}

	public String getTransshipment() {
		return transshipment;
	}

	public void setTransshipment(String transshipment) {
		this.transshipment = transshipment;
	}

	public String getDemurrageCommission() {
		return demurrageCommission;
	}

	public void setDemurrageCommission(String demurrageCommission) {
		this.demurrageCommission = demurrageCommission;
	}
	
	private String reducedDetentionCommission;

	public String getReducedDetentionCommission() {
		return reducedDetentionCommission;
	}

	public void setReducedDetentionCommission(String reducedDetentionCommission) {
		this.reducedDetentionCommission = reducedDetentionCommission;
	}

	// 2026-05-22 (UAT review): Upload Signed Copy + Add Addendum + Generate Full Agreement.
	// signedDocPath holds the server path of the final signed agreement file.
	// addendums is the list of attached addendum docs (read-only — managed via dedicated endpoints).
	private String signedDocPath;
	private List<agencyAgreementAddendumBean> addendums;

	public String getSignedDocPath() {
		return signedDocPath;
	}
	public void setSignedDocPath(String signedDocPath) {
		this.signedDocPath = signedDocPath;
	}
	public List<agencyAgreementAddendumBean> getAddendums() {
		return addendums;
	}
	public void setAddendums(List<agencyAgreementAddendumBean> addendums) {
		this.addendums = addendums;
	}


}
