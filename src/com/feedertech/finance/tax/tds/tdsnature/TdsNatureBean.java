package com.feedertech.finance.tax.tds.tdsnature;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "TDS_NATURE_MASTER", formCode = "F0248")

public class TdsNatureBean {
	private String natureCode;
	private String nature;
	private String section;
	private String companyTax;
	private String companySurcharge;
	private String companyEduCess;
	private String individualTax;
	private String individualSurcharge;
	private String individualEduCess;
	private String userId;

	public String getNatureCode() {
		return natureCode;
	}

	public void setNatureCode(String natureCode) {
		this.natureCode = natureCode;
	}

	@AuditLoggable(fieldName = "tds_nature", displayName = "Nature")
	public String getNature() {
		return nature;
	}

	public void setNature(String nature) {
		this.nature = nature;
	}

	@AuditLoggable(fieldName = "tds_section", displayName = "Section")
	public String getSection() {
		return section;
	}

	public void setSection(String section) {
		this.section = section;
	}

	@AuditLoggable(fieldName = "tds_tax_cmpy", displayName = "Company Tax")
	public String getCompanyTax() {
		return companyTax;
	}

	public void setCompanyTax(String companyTax) {
		this.companyTax = companyTax;
	}

	@AuditLoggable(fieldName = "tds_sur_cmpy", displayName = "Company Surcharge")
	public String getCompanySurcharge() {
		return companySurcharge;
	}

	public void setCompanySurcharge(String companySurcharge) {
		this.companySurcharge = companySurcharge;
	}

	@AuditLoggable(fieldName = "tds_tax_indiv", displayName = "Individual Tax")
	public String getIndividualTax() {
		return individualTax;
	}

	public void setIndividualTax(String individualTax) {
		this.individualTax = individualTax;
	}

	@AuditLoggable(fieldName = "tds_sur_indiv", displayName = "Individual Surcharge")
	public String getIndividualSurcharge() {
		return individualSurcharge;
	}

	public void setIndividualSurcharge(String individualSurcharge) {
		this.individualSurcharge = individualSurcharge;
	}

	@AuditLoggable(fieldName = "tds_tax_cmpy", displayName = "Edu Cess for Company")
	public String getCompanyEduCess() {
		return companyEduCess;
	}

	public void setCompanyEduCess(String companyEduCess) {
		this.companyEduCess = companyEduCess;
	}

	@AuditLoggable(fieldName = "tds_tax_indiv", displayName = "Edu Cess for Individual")
	public String getIndividualEduCess() {
		return individualEduCess;
	}

	public void setIndividualEduCess(String individualEduCess) {
		this.individualEduCess = individualEduCess;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

}
