package com.feedertech.finance.jvoucher;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

/**
 * One invoice allocated by a Trade Creditors (20010001) row of a Journal Voucher.
 * Persisted in jv_creditor_inv_dtl (approved) / jv_creditor_inv_dtl_temp (draft).
 * Creditors counterpart of {@link JvRevenueInvDtlBean}.
 */
@AuditLoggableType(tableName = "jv_creditor_inv_dtl", formCode = "F0015")
public class JvCreditorInvDtlBean {

    private String jvno;
    private int jvSeqNo;
    private String acctHead;
    private String invoice;
    private double invoiceAmt;
    private double payAmtLocal;
    private double payAmtUsd;
    private String acctHeadCode;
    private String allotedDt;
    private String allotedBy;
    private double payAmtAed;
    private String currency;
    private double exchangeRate;
    private String companyCode;

    @AuditLoggable(displayName = "JV No")
    public String getJvno() { return jvno; }
    public void setJvno(String jvno) { this.jvno = jvno; }

    @AuditLoggable(displayName = "JV Seq No")
    public int getJvSeqNo() { return jvSeqNo; }
    public void setJvSeqNo(int jvSeqNo) { this.jvSeqNo = jvSeqNo; }

    @AuditLoggable(displayName = "Supplier")
    public String getAcctHead() { return acctHead; }
    public void setAcctHead(String acctHead) { this.acctHead = acctHead; }

    @AuditLoggable(displayName = "Invoice")
    public String getInvoice() { return invoice; }
    public void setInvoice(String invoice) { this.invoice = invoice; }

    @AuditLoggable(displayName = "Invoice Amount")
    public double getInvoiceAmt() { return invoiceAmt; }
    public void setInvoiceAmt(double invoiceAmt) { this.invoiceAmt = invoiceAmt; }

    @AuditLoggable(displayName = "Paid Amount TC")
    public double getPayAmtLocal() { return payAmtLocal; }
    public void setPayAmtLocal(double payAmtLocal) { this.payAmtLocal = payAmtLocal; }

    @AuditLoggable(displayName = "Paid Amount BC")
    public double getPayAmtUsd() { return payAmtUsd; }
    public void setPayAmtUsd(double payAmtUsd) { this.payAmtUsd = payAmtUsd; }

    @AuditLoggable(displayName = "Account Head Code")
    public String getAcctHeadCode() { return acctHeadCode; }
    public void setAcctHeadCode(String acctHeadCode) { this.acctHeadCode = acctHeadCode; }

    @AuditLoggable(displayName = "Allotted Date")
    public String getAllotedDt() { return allotedDt; }
    public void setAllotedDt(String allotedDt) { this.allotedDt = allotedDt; }

    @AuditLoggable(displayName = "Allotted By")
    public String getAllotedBy() { return allotedBy; }
    public void setAllotedBy(String allotedBy) { this.allotedBy = allotedBy; }

    @AuditLoggable(displayName = "Paid Amount AED")
    public double getPayAmtAed() { return payAmtAed; }
    public void setPayAmtAed(double payAmtAed) { this.payAmtAed = payAmtAed; }

    @AuditLoggable(displayName = "Currency")
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    @AuditLoggable(displayName = "Exchange Rate")
    public double getExchangeRate() { return exchangeRate; }
    public void setExchangeRate(double exchangeRate) { this.exchangeRate = exchangeRate; }

    @AuditLoggable(displayName = "Company Code")
    public String getCompanyCode() { return companyCode; }
    public void setCompanyCode(String companyCode) { this.companyCode = companyCode; }
}
