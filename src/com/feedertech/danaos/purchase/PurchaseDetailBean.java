package com.feedertech.danaos.purchase;

public class PurchaseDetailBean {

	private String item;
	private String product;
	private double deliveryQuantity;
	private double invoiceQuantity;
	private double discountPercent;
	private double discountAmount;
	private double unitPrice;
	private double amount;
	private double actualAmt;
	private double total;
	private double totalDiscount;
	private double netTotal;
	private double netdiscountToal;

	public String getItem() {
		return item;
	}

	public void setItem(String item) {
		this.item = item;
	}

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public double getDeliveryQuantity() {
		return deliveryQuantity;
	}

	public void setDeliveryQuantity(double deliveryQuantity) {
		this.deliveryQuantity = deliveryQuantity;
	}

	public double getInvoiceQuantity() {
		return invoiceQuantity;
	}

	public void setInvoiceQuantity(double invoiceQuantity) {
		this.invoiceQuantity = invoiceQuantity;
	}

	public double getDiscountPercent() {
		return discountPercent;
	}

	public void setDiscountPercent(double discountPercent) {
		this.discountPercent = discountPercent;
	}

	public double getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(double discountAmount) {
		this.discountAmount = discountAmount;
	}

	public double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public double getActualAmt() {
		return actualAmt;
	}

	public void setActualAmt(double actualAmt) {
		this.actualAmt = actualAmt;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public double getTotalDiscount() {
		return totalDiscount;
	}

	public void setTotalDiscount(double totalDiscount) {
		this.totalDiscount = totalDiscount;
	}

	public double getNetTotal() {
		return netTotal;
	}

	public void setNetTotal(double netTotal) {
		this.netTotal = netTotal;
	}

	public double getNetdiscountToal() {
		return netdiscountToal;
	}

	public void setNetdiscountToal(double netdiscountToal) {
		this.netdiscountToal = netdiscountToal;
	}

}
