package com.feedertech.finance.reports.soaToBank;

import java.util.List;

public class SoaToBankDTO {

	private String company;

	private String mlo;

	private String fromDate;

	private String toDate;

	private String invoiceNo;

	private String invoiceDt;

	private String customer;

	private String pol;

	private String pod;

	private String localTotal;

	private String otherTotal;

	private String mloName;

	private String mloAddress;

	private String mloBookingContactPerson;

	private String mloOffTelNo;

	private String mloFaxNo;

	private String mloCurrCode;

	private String voyage;

	private String companyId;

	private String mloCity;

	private String category;

	private String sectorName;
	private List<SoaToBankBean> tables;

	public List<SoaToBankBean> getTables() {
		return tables;
	}

	public void setTables(List<SoaToBankBean> tables) {
		this.tables = tables;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoiceDt() {
		return invoiceDt;
	}

	public void setInvoiceDt(String invoiceDt) {
		this.invoiceDt = invoiceDt;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getLocalTotal() {
		return localTotal;
	}

	public void setLocalTotal(String localTotal) {
		this.localTotal = localTotal;
	}

	public String getOtherTotal() {
		return otherTotal;
	}

	public void setOtherTotal(String otherTotal) {
		this.otherTotal = otherTotal;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getMloAddress() {
		return mloAddress;
	}

	public void setMloAddress(String mloAddress) {
		this.mloAddress = mloAddress;
	}

	public String getMloBookingContactPerson() {
		return mloBookingContactPerson;
	}

	public void setMloBookingContactPerson(String mloBookingContactPerson) {
		this.mloBookingContactPerson = mloBookingContactPerson;
	}

	public String getMloOffTelNo() {
		return mloOffTelNo;
	}

	public void setMloOffTelNo(String mloOffTelNo) {
		this.mloOffTelNo = mloOffTelNo;
	}

	public String getMloFaxNo() {
		return mloFaxNo;
	}

	public void setMloFaxNo(String mloFaxNo) {
		this.mloFaxNo = mloFaxNo;
	}

	public String getMloCurrCode() {
		return mloCurrCode;
	}

	public void setMloCurrCode(String mloCurrCode) {
		this.mloCurrCode = mloCurrCode;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}

	public String getMloCity() {
		return mloCity;
	}

	public void setMloCity(String mloCity) {
		this.mloCity = mloCity;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
}
