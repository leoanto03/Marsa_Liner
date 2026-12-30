package com.feedertech.finance.transaction.jvaccounts.swapAccounting;

import java.util.ArrayList;

public class JVSwapAccountingBean {

	private String swapCode;
	private String customerCode;
	private String customerName;
	private String payerCode;
	private String payerName;
	private String swapDate;
	private String voyageCode;
	private String voyageName;
	private String currencyCode;
	private String currencyName;
	private double exRate;
	private ArrayList jvSwapDetail;
	private String code;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public ArrayList getJvSwapDetail() {
		return jvSwapDetail;
	}

	public void setJvSwapDetail(ArrayList jvSwapDetail) {
		this.jvSwapDetail = jvSwapDetail;
	}

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public String getSwapCode() {
		return swapCode;
	}

	public void setSwapCode(String swapCode) {
		this.swapCode = swapCode;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getSwapDate() {
		return swapDate;
	}

	public void setSwapDate(String swapDate) {
		this.swapDate = swapDate;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getVoyageName() {
		return voyageName;
	}

	public void setVoyageName(String voyageName) {
		this.voyageName = voyageName;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public double getExRate() {
		return exRate;
	}

	public void setExRate(double exRate) {
		this.exRate = exRate;
	}

	/* Added for swapvoyage Dropdown */

	private String lswapVoyage;

	public String getLswapVoyage() {
		return lswapVoyage;
	}

	public void setLswapVoyage(String lswapVoyage) {
		this.lswapVoyage = lswapVoyage;
	}

	/* Added for swapPort Dropdown */

	private String lswapPort;

	public String getLswapPort() {
		return lswapPort;
	}

	public void setLswapPort(String lswapPort) {
		this.lswapPort = lswapPort;
	}

	/* Added for swapSlot Dropdown */

	private String lswapSlotCode;
	private String lswapSlotName;

	public String getLswapSlotCode() {
		return lswapSlotCode;
	}

	public void setLswapSlotCode(String lswapSlotCode) {
		this.lswapSlotCode = lswapSlotCode;
	}

	public String getLswapSlotName() {
		return lswapSlotName;
	}

	public void setLswapSlotName(String lswapSlotName) {
		this.lswapSlotName = lswapSlotName;
	}

	/* Added for swapBLCode Dropdown */

	private String lswapBl;

	public String getLswapBl() {
		return lswapBl;
	}

	public void setLswapBl(String lswapBl) {
		this.lswapBl = lswapBl;
	}

	public String getCurrencyName() {
		return currencyName;
	}

	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

}
