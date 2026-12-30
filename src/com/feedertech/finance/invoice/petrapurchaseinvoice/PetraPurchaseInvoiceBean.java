package com.feedertech.finance.invoice.petrapurchaseinvoice;

import java.math.BigDecimal;
import java.util.List;

public class PetraPurchaseInvoiceBean {

	   private String petraInv;
	    private String invoiceDate;
	    private String company;
	    private String currency;
	    private BigDecimal exchangeRate;
	    private BigDecimal totalTc;
	    private BigDecimal totalBc;
	    private String supplierInvoiceNo;
	    private String supplierInvoiceDate;
	    private String marsaVendorName;
	    private String linkedInvoiceNo;

	    private PetraPurchaseInvoiceBean header;
	    private List<PetraPurchaseInvoiceDetailBean> details;

	    public PetraPurchaseInvoiceBean getHeader() { return header; }
	    public void setHeader(PetraPurchaseInvoiceBean header) { this.header = header; }

	    public List<PetraPurchaseInvoiceDetailBean> getDetails() { return details; }
	    public void setDetails(List<PetraPurchaseInvoiceDetailBean> details) { this.details = details; }
	    
	    public String getPetraInv() { return petraInv; }
	    public void setPetraInv(String petraInv) { this.petraInv = petraInv; }

	    public String getInvoiceDate() { return invoiceDate; }
	    public void setInvoiceDate(String invoiceDate) { this.invoiceDate = invoiceDate; }

	    public String getCompany() { return company; }
	    public void setCompany(String company) { this.company = company; }

	    public String getCurrency() { return currency; }
	    public void setCurrency(String currency) { this.currency = currency; }

	    public BigDecimal getExchangeRate() { return exchangeRate; }
	    public void setExchangeRate(BigDecimal exchangeRate) { this.exchangeRate = exchangeRate; }

	    public BigDecimal getTotalTc() { return totalTc; }
	    public void setTotalTc(BigDecimal totalTc) { this.totalTc = totalTc; }

	    public BigDecimal getTotalBc() { return totalBc; }
	    public void setTotalBc(BigDecimal totalBc) { this.totalBc = totalBc; }

	    public String getSupplierInvoiceNo() { return supplierInvoiceNo; }
	    public void setSupplierInvoiceNo(String supplierInvoiceNo) { this.supplierInvoiceNo = supplierInvoiceNo; }

	    public String getSupplierInvoiceDate() { return supplierInvoiceDate; }
	    public void setSupplierInvoiceDate(String supplierInvoiceDate) { this.supplierInvoiceDate = supplierInvoiceDate; }

	    public String getMarsaVendorName() { return marsaVendorName; }
	    public void setMarsaVendorName(String marsaVendorName) { this.marsaVendorName = marsaVendorName; }

	    public String getLinkedInvoiceNo() { return linkedInvoiceNo; }
	    public void setLinkedInvoiceNo(String linkedInvoiceNo) { this.linkedInvoiceNo = linkedInvoiceNo; }
}
