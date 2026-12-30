package com.feedertech.finance.jvoucher;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "jv_revenue_inv_dtl", formCode = "F0015")
public class JvRevenueInvDtlBean {

    private String jvno;
    private int jvSeqNo;
    private String acctHead;
    private String invoice;
    private double invoiceAmt;
    private double rcdAmtLocal;
    private double rcdAmtUsd;
    private String acctHeadCode;
    private String allotedDt;
    private String allotedBy;
    private double rcdAmtAed;
    private String currency;
    private double exchangeRate;

    @AuditLoggable(displayName = "JV No")
    public String getJvno() { return jvno; }
    public void setJvno(String jvno) { this.jvno = jvno; }

    @AuditLoggable(displayName = "JV Seq No")
    public int getJvSeqNo() { return jvSeqNo; }
    public void setJvSeqNo(int jvSeqNo) { this.jvSeqNo = jvSeqNo; }

    @AuditLoggable(displayName = "Account Head")
    public String getAcctHead() { return acctHead; }
    public void setAcctHead(String acctHead) { this.acctHead = acctHead; }

    @AuditLoggable(displayName = "Invoice")
    public String getInvoice() { return invoice; }
    public void setInvoice(String invoice) { this.invoice = invoice; }

    @AuditLoggable(displayName = "Invoice Amount")
    public double getInvoiceAmt() { return invoiceAmt; }
    public void setInvoiceAmt(double invoiceAmt) { this.invoiceAmt = invoiceAmt; }

    @AuditLoggable(displayName = "Received Amount TC")
    public double getRcdAmtLocal() { return rcdAmtLocal; }
    public void setRcdAmtLocal(double rcdAmtLocal) { this.rcdAmtLocal = rcdAmtLocal; }

    @AuditLoggable(displayName = "Received Amount USD")
    public double getRcdAmtUsd() { return rcdAmtUsd; }
    public void setRcdAmtUsd(double rcdAmtUsd) { this.rcdAmtUsd = rcdAmtUsd; }

    @AuditLoggable(displayName = "Account Head Code")
    public String getAcctHeadCode() { return acctHeadCode; }
    public void setAcctHeadCode(String acctHeadCode) { this.acctHeadCode = acctHeadCode; }

    @AuditLoggable(displayName = "Allotted Date")
    public String getAllotedDt() { return allotedDt; }
    public void setAllotedDt(String allotedDt) { this.allotedDt = allotedDt; }

    @AuditLoggable(displayName = "Allotted By")
    public String getAllotedBy() { return allotedBy; }
    public void setAllotedBy(String allotedBy) { this.allotedBy = allotedBy; }

    @AuditLoggable(displayName = "Received Amount AED")
    public double getRcdAmtAed() { return rcdAmtAed; }
    public void setRcdAmtAed(double rcdAmtAed) { this.rcdAmtAed = rcdAmtAed; }

    @AuditLoggable(displayName = "Currency")
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    @AuditLoggable(displayName = "Exchange Rate")
    public double getExchangeRate() { return exchangeRate; }
    public void setExchangeRate(double exchangeRate) { this.exchangeRate = exchangeRate; }
}
