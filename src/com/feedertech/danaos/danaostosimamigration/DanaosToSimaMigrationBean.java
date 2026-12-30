package com.feedertech.danaos.danaostosimamigration;

public class DanaosToSimaMigrationBean {

	// Lpo List
	private String lpoCode;
	private String lpoDate;
	private String documentNo;
	private String orderCode;
	private String orderPort;
	private String department;
	private String supplier;
	private String currency;
	private double exchangeRate;
	private String documentDate;
	private String vesselCode;
	private String vesselName;
	private String departmentName;
	private String supplierCode;
	private boolean lpoCheck = false;
	private String jvNo;
	private String status;

	// Invoice List
	private String invoiceCode;
	private String invoiceDate;
	private String invoiceDocumentNo;
	private String invoiceOrderCode;
	private String invoiceVessel;
	private String deliveryPort;
	private String invoiceDepartment;
	private String invoiceSupplier;
	private String invoiceCurrency;
	private String invoiceExchangeRate;
	private boolean invoiceCheck = false;

	private String id;
	private String text;
	private String migratedLpoDate;
	private String migratedPINDate;
	private String referenceCode;

	public String getLpoCode() {
		return lpoCode;
	}

	public void setLpoCode(String lpoCode) {
		this.lpoCode = lpoCode;
	}

	public String getLpoDate() {
		return lpoDate;
	}

	public void setLpoDate(String lpoDate) {
		this.lpoDate = lpoDate;
	}

	public String getDocumentNo() {
		return documentNo;
	}

	public void setDocumentNo(String documentNo) {
		this.documentNo = documentNo;
	}

	public String getOrderCode() {
		return orderCode;
	}

	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}

	public String getOrderPort() {
		return orderPort;
	}

	public void setOrderPort(String orderPort) {
		this.orderPort = orderPort;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getInvoiceCode() {
		return invoiceCode;
	}

	public void setInvoiceCode(String invoiceCode) {
		this.invoiceCode = invoiceCode;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public String getInvoiceDocumentNo() {
		return invoiceDocumentNo;
	}

	public void setInvoiceDocumentNo(String invoiceDocumentNo) {
		this.invoiceDocumentNo = invoiceDocumentNo;
	}

	public String getInvoiceOrderCode() {
		return invoiceOrderCode;
	}

	public void setInvoiceOrderCode(String invoiceOrderCode) {
		this.invoiceOrderCode = invoiceOrderCode;
	}

	public String getInvoiceVessel() {
		return invoiceVessel;
	}

	public void setInvoiceVessel(String invoiceVessel) {
		this.invoiceVessel = invoiceVessel;
	}

	public String getDeliveryPort() {
		return deliveryPort;
	}

	public void setDeliveryPort(String deliveryPort) {
		this.deliveryPort = deliveryPort;
	}

	public String getInvoiceDepartment() {
		return invoiceDepartment;
	}

	public void setInvoiceDepartment(String invoiceDepartment) {
		this.invoiceDepartment = invoiceDepartment;
	}

	public String getInvoiceSupplier() {
		return invoiceSupplier;
	}

	public void setInvoiceSupplier(String invoiceSupplier) {
		this.invoiceSupplier = invoiceSupplier;
	}

	public String getInvoiceCurrency() {
		return invoiceCurrency;
	}

	public void setInvoiceCurrency(String invoiceCurrency) {
		this.invoiceCurrency = invoiceCurrency;
	}

	public String getInvoiceExchangeRate() {
		return invoiceExchangeRate;
	}

	public void setInvoiceExchangeRate(String invoiceExchangeRate) {
		this.invoiceExchangeRate = invoiceExchangeRate;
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

	public String getDocumentDate() {
		return documentDate;
	}

	public void setDocumentDate(String documentDate) {
		this.documentDate = documentDate;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public boolean isLpoCheck() {
		return lpoCheck;
	}

	public void setLpoCheck(boolean lpoCheck) {
		this.lpoCheck = lpoCheck;
	}

	public boolean isInvoiceCheck() {
		return invoiceCheck;
	}

	public void setInvoiceCheck(boolean invoiceCheck) {
		this.invoiceCheck = invoiceCheck;
	}

	public String getJvNo() {
		return jvNo;
	}

	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMigratedLpoDate() {
		return migratedLpoDate;
	}

	public void setMigratedLpoDate(String migratedLpoDate) {
		this.migratedLpoDate = migratedLpoDate;
	}

	public String getMigratedPINDate() {
		return migratedPINDate;
	}

	public void setMigratedPINDate(String migratedPINDate) {
		this.migratedPINDate = migratedPINDate;
	}

	public String getReferenceCode() {
		return referenceCode;
	}

	public void setReferenceCode(String referenceCode) {
		this.referenceCode = referenceCode;
	}

}
