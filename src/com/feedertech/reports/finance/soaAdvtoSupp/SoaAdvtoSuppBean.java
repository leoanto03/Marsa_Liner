package com.feedertech.reports.finance.soaAdvtoSupp;

import java.math.BigDecimal;

public class SoaAdvtoSuppBean {

    private String     companyCode;
    private String     supplier;
    private String     fromDate;
    private String     toDate;

    private BigDecimal days0to7;
    private BigDecimal days8to15;
    private BigDecimal days16to30;
    private BigDecimal days31to60;
    private BigDecimal days61to90;
    private BigDecimal days91to120;
    private BigDecimal days121andabove;
    private BigDecimal unAdjusted;
    private BigDecimal totalAmount;
    private BigDecimal ledgerAmount;
    private BigDecimal overDue;
    private BigDecimal notYetDue;
    private String     currency;
    private BigDecimal exchangeRate;
    private String     supplierName;

    // ── Getters & Setters ──────────────────────────────────────────────────

    public String getCompanyCode() { return companyCode; }
    public void setCompanyCode(String companyCode) { this.companyCode = companyCode; }

    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }

    public String getFromDate() { return fromDate; }
    public void setFromDate(String fromDate) { this.fromDate = fromDate; }

    public String getToDate() { return toDate; }
    public void setToDate(String toDate) { this.toDate = toDate; }

    public BigDecimal getDays0to7() { return days0to7; }
    public void setDays0to7(BigDecimal days0to7) { this.days0to7 = days0to7; }

    public BigDecimal getDays8to15() { return days8to15; }
    public void setDays8to15(BigDecimal days8to15) { this.days8to15 = days8to15; }

    public BigDecimal getDays16to30() { return days16to30; }
    public void setDays16to30(BigDecimal days16to30) { this.days16to30 = days16to30; }

    public BigDecimal getDays31to60() { return days31to60; }
    public void setDays31to60(BigDecimal days31to60) { this.days31to60 = days31to60; }

    public BigDecimal getDays61to90() { return days61to90; }
    public void setDays61to90(BigDecimal days61to90) { this.days61to90 = days61to90; }

    public BigDecimal getDays91to120() { return days91to120; }
    public void setDays91to120(BigDecimal days91to120) { this.days91to120 = days91to120; }

    public BigDecimal getDays121andabove() { return days121andabove; }
    public void setDays121andabove(BigDecimal days121andabove) { this.days121andabove = days121andabove; }

    public BigDecimal getUnAdjusted() { return unAdjusted; }
    public void setUnAdjusted(BigDecimal unAdjusted) { this.unAdjusted = unAdjusted; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public BigDecimal getLedgerAmount() { return ledgerAmount; }
    public void setLedgerAmount(BigDecimal ledgerAmount) { this.ledgerAmount = ledgerAmount; }

    public BigDecimal getOverDue() { return overDue; }
    public void setOverDue(BigDecimal overDue) { this.overDue = overDue; }

    public BigDecimal getNotYetDue() { return notYetDue; }
    public void setNotYetDue(BigDecimal notYetDue) { this.notYetDue = notYetDue; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public BigDecimal getExchangeRate() { return exchangeRate; }
    public void setExchangeRate(BigDecimal exchangeRate) { this.exchangeRate = exchangeRate; }

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }
    
    
    
 // ── New fields to add ─────────────────────────────────────────────────────
    private String     invoiceNo;
    private String     invoiceDate;
    private BigDecimal invoiceAmt;
    private BigDecimal days0to30;
    private BigDecimal days121to150;
    private BigDecimal days151andabove;
    private String     sourceType;

    // ── Getters & Setters ─────────────────────────────────────────────────────
    public String getInvoiceNo() { return invoiceNo; }
    public void setInvoiceNo(String invoiceNo) { this.invoiceNo = invoiceNo; }

    public String getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(String invoiceDate) { this.invoiceDate = invoiceDate; }

    public BigDecimal getInvoiceAmt() { return invoiceAmt; }
    public void setInvoiceAmt(BigDecimal invoiceAmt) { this.invoiceAmt = invoiceAmt; }

    public BigDecimal getDays0to30() { return days0to30; }
    public void setDays0to30(BigDecimal days0to30) { this.days0to30 = days0to30; }

    public BigDecimal getDays121to150() { return days121to150; }
    public void setDays121to150(BigDecimal days121to150) { this.days121to150 = days121to150; }

    public BigDecimal getDays151andabove() { return days151andabove; }
    public void setDays151andabove(BigDecimal days151andabove) { this.days151andabove = days151andabove; }

    public String getSourceType() { return sourceType; }
    public void setSourceType(String sourceType) { this.sourceType = sourceType; }
}