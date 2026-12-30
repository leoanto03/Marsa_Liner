package com.feedertech.master.agencyAgreement;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "agency_agreement_NVO", formCode = "F3862")

public class agencyAgreementNVOBean {

	
	private String agentNumber;
	private String agent;
	private String regOffice;
	private String disDate;
	private String incorporatedIn;
	private String registeredOffice;
	private String agentActivities;
	private String localCurrency;
	private String principalActivities;
	private String containerDamage;
	private String inlandPorts;	
	private String agentAgreementId;

	  @AuditLoggable(fieldName = "agentNumber", displayName = "Agent Number")
	    public String getAgentNumber() {
	        return agentNumber;
	    }

	    public void setAgentNumber(String agentNumber) {
	        this.agentNumber = agentNumber;
	    }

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

	    @AuditLoggable(fieldName = "disDate", displayName = "Agreement Date")
	    public String getDisDate() {
	        return disDate;
	    }

	    public void setDisDate(String disDate) {
	        this.disDate = disDate;
	    }

	    @AuditLoggable(fieldName = "incorporatedIn", displayName = "Incorporated In")
	    public String getIncorporatedIn() {
	        return incorporatedIn;
	    }

	    public void setIncorporatedIn(String incorporatedIn) {
	        this.incorporatedIn = incorporatedIn;
	    }

	    @AuditLoggable(fieldName = "registeredOffice", displayName = "Registered Office Address")
	    public String getRegisteredOffice() {
	        return registeredOffice;
	    }

	    public void setRegisteredOffice(String registeredOffice) {
	        this.registeredOffice = registeredOffice;
	    }

	    @AuditLoggable(fieldName = "agentActivities", displayName = "Agent Activities")
	    public String getAgentActivities() {
	        return agentActivities;
	    }

	    public void setAgentActivities(String agentActivities) {
	        this.agentActivities = agentActivities;
	    }

	    @AuditLoggable(fieldName = "localCurrency", displayName = "Local Currency")
	    public String getLocalCurrency() {
	        return localCurrency;
	    }

	    public void setLocalCurrency(String localCurrency) {
	        this.localCurrency = localCurrency;
	    }

	    @AuditLoggable(fieldName = "principalActivities", displayName = "Principal Activities")
	    public String getPrincipalActivities() {
	        return principalActivities;
	    }

	    public void setPrincipalActivities(String principalActivities) {
	        this.principalActivities = principalActivities;
	    }

	    @AuditLoggable(fieldName = "containerDamage", displayName = "Container Damage")
	    public String getContainerDamage() {
	        return containerDamage;
	    }

	    public void setContainerDamage(String containerDamage) {
	        this.containerDamage = containerDamage;
	    }

	    @AuditLoggable(fieldName = "inlandPorts", displayName = "Inland Ports")
	    public String getInlandPorts() {
	        return inlandPorts;
	    }

	    public void setInlandPorts(String inlandPorts) {
	        this.inlandPorts = inlandPorts;
	    }

	    @AuditLoggable(fieldName = "agentAgreementId", displayName = "Agent Agreement ID")
	    public String getAgentAgreementId() {
	        return agentAgreementId;
	    }

	    public void setAgentAgreementId(String agentAgreementId) {
	        this.agentAgreementId = agentAgreementId;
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

		// Remuneration schedule (Option A — matches the template's fee block)
		private String agencyFee;
		private String ladenExports;
		private String ladenImports;
		private String emptyExports;
		private String emptyImports;
		private String agencyCommunication;
		private String conveyance;
		private String serviceCharge;

		public String getAgencyFee() { return agencyFee; }
		public void setAgencyFee(String agencyFee) { this.agencyFee = agencyFee; }
		public String getLadenExports() { return ladenExports; }
		public void setLadenExports(String ladenExports) { this.ladenExports = ladenExports; }
		public String getLadenImports() { return ladenImports; }
		public void setLadenImports(String ladenImports) { this.ladenImports = ladenImports; }
		public String getEmptyExports() { return emptyExports; }
		public void setEmptyExports(String emptyExports) { this.emptyExports = emptyExports; }
		public String getEmptyImports() { return emptyImports; }
		public void setEmptyImports(String emptyImports) { this.emptyImports = emptyImports; }
		public String getAgencyCommunication() { return agencyCommunication; }
		public void setAgencyCommunication(String agencyCommunication) { this.agencyCommunication = agencyCommunication; }
		public String getConveyance() { return conveyance; }
		public void setConveyance(String conveyance) { this.conveyance = conveyance; }
		public String getServiceCharge() { return serviceCharge; }
		public void setServiceCharge(String serviceCharge) { this.serviceCharge = serviceCharge; }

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

		// Excel-import fields (bank / territory / CTM / signatory) — fed into the
		// generated Word agreement.
		private String territory;
		private String ctm;
		private String signatoryName;
		private String bankName;
		private String accountNo;
		private String swiftCode;
		private String bankAddress;

		public String getTerritory() { return territory; }
		public void setTerritory(String territory) { this.territory = territory; }
		public String getCtm() { return ctm; }
		public void setCtm(String ctm) { this.ctm = ctm; }
		public String getSignatoryName() { return signatoryName; }
		public void setSignatoryName(String signatoryName) { this.signatoryName = signatoryName; }
		public String getBankName() { return bankName; }
		public void setBankName(String bankName) { this.bankName = bankName; }
		public String getAccountNo() { return accountNo; }
		public void setAccountNo(String accountNo) { this.accountNo = accountNo; }
		public String getSwiftCode() { return swiftCode; }
		public void setSwiftCode(String swiftCode) { this.swiftCode = swiftCode; }
		public String getBankAddress() { return bankAddress; }
		public void setBankAddress(String bankAddress) { this.bankAddress = bankAddress; }

}
