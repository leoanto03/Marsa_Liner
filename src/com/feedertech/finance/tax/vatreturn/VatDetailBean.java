package com.feedertech.finance.tax.vatreturn;

import java.math.BigDecimal;

public class VatDetailBean {

    private String     docNo;
    private String     section;       // OUTPUT | INPUT | NET
    private String     rowRef;        // 1a, 1b, 2 ... 15
    private String     description;
    private BigDecimal amountAed;
    private BigDecimal vatAmount;
    private BigDecimal adjustment;

    public VatDetailBean() {
        this.amountAed  = BigDecimal.ZERO;
        this.vatAmount  = BigDecimal.ZERO;
        this.adjustment = BigDecimal.ZERO;
    }

    // ── Getters & Setters ──

    public String getDocNo()                        { return docNo; }
    public void   setDocNo(String docNo)            { this.docNo = docNo; }

    public String getSection()                      { return section; }
    public void   setSection(String section)        { this.section = section; }

    public String getRowRef()                       { return rowRef; }
    public void   setRowRef(String rowRef)          { this.rowRef = rowRef; }

    public String getDescription()                  { return description; }
    public void   setDescription(String description){ this.description = description; }

    public BigDecimal getAmountAed()                { return amountAed; }
    public void       setAmountAed(BigDecimal v)    { this.amountAed = v; }

    public BigDecimal getVatAmount()                { return vatAmount; }
    public void       setVatAmount(BigDecimal v)    { this.vatAmount = v; }

    public BigDecimal getAdjustment()               { return adjustment; }
    public void       setAdjustment(BigDecimal v)   { this.adjustment = v; }
}
