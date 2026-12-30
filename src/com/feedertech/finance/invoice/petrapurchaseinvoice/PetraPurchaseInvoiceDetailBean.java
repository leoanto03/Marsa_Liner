package com.feedertech.finance.invoice.petrapurchaseinvoice;

import java.math.BigDecimal;

public class PetraPurchaseInvoiceDetailBean {

	 private String purchaseOrderNo;
	    private String item;
	    private String description;
	    private BigDecimal poQty;
	    private BigDecimal recQty;
	    private BigDecimal invoiceQty;
	    private BigDecimal unitPrice;
	    private BigDecimal totalPrice;
	    private BigDecimal disPer;
	    private BigDecimal discountAmount;
	    private BigDecimal taxPer;
	    private BigDecimal taxAmount;
	    private BigDecimal totalAmt;
	    private String department;
	    private String budget;

	    public String getPurchaseOrderNo() { return purchaseOrderNo; }
	    public void setPurchaseOrderNo(String purchaseOrderNo) { this.purchaseOrderNo = purchaseOrderNo; }

	    public String getItem() { return item; }
	    public void setItem(String item) { this.item = item; }

	    public String getDescription() { return description; }
	    public void setDescription(String description) { this.description = description; }

	    public BigDecimal getPoQty() { return poQty; }
	    public void setPoQty(BigDecimal poQty) { this.poQty = poQty; }

	    public BigDecimal getRecQty() { return recQty; }
	    public void setRecQty(BigDecimal recQty) { this.recQty = recQty; }

	    public BigDecimal getInvoiceQty() { return invoiceQty; }
	    public void setInvoiceQty(BigDecimal invoiceQty) { this.invoiceQty = invoiceQty; }

	    public BigDecimal getUnitPrice() { return unitPrice; }
	    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

	    public BigDecimal getTotalPrice() { return totalPrice; }
	    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

	    public BigDecimal getDisPer() { return disPer; }
	    public void setDisPer(BigDecimal disPer) { this.disPer = disPer; }

	    public BigDecimal getDiscountAmount() { return discountAmount; }
	    public void setDiscountAmount(BigDecimal discountAmount) { this.discountAmount = discountAmount; }

	    public BigDecimal getTaxPer() { return taxPer; }
	    public void setTaxPer(BigDecimal taxPer) { this.taxPer = taxPer; }

	    public BigDecimal getTaxAmount() { return taxAmount; }
	    public void setTaxAmount(BigDecimal taxAmount) { this.taxAmount = taxAmount; }

	    public BigDecimal getTotalAmt() { return totalAmt; }
	    public void setTotalAmt(BigDecimal totalAmt) { this.totalAmt = totalAmt; }

	    public String getDepartment() { return department; }
	    public void setDepartment(String department) { this.department = department; }

	    public String getBudget() { return budget; }
	    public void setBudget(String budget) { this.budget = budget; }
}
