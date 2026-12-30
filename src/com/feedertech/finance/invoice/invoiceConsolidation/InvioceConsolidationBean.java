package com.feedertech.finance.invoice.invoiceConsolidation;

public class InvioceConsolidationBean {

	private String id;

	private String text;

	private String invoiceNo;

	private String invoiceDate;

	private String voyageId;

	private String vesselName;

	private String customerName;

	private String customerId;

	private String fromDate;

	private String toDate;

	private String pol;

	private String pod;

	private String currency;

	private Double rate;

	private Double amountAED;

	private Double amountUSD;

	private Double totAmountAED;

	private Double totAountUSD;

	private String billNo;

	private String currentDate;

	private boolean checked;

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	public Double getAmountAED() {
		return amountAED;
	}

	public void setAmountAED(Double amountAED) {
		this.amountAED = amountAED;
	}

	public Double getAmountUSD() {
		return amountUSD;
	}

	public void setAmountUSD(Double amountUSD) {
		this.amountUSD = amountUSD;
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

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	private String month;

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

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getGroupInvoiceDate() {
		return groupInvoiceDate;
	}

	public void setGroupInvoiceDate(String groupInvoiceDate) {
		this.groupInvoiceDate = groupInvoiceDate;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getBillNo() {
		return billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public Double getTotAmountAED() {
		return totAmountAED;
	}

	public void setTotAmountAED(Double totAmountAED) {
		this.totAmountAED = totAmountAED;
	}

	public Double getTotAountUSD() {
		return totAountUSD;
	}

	public void setTotAountUSD(Double totAountUSD) {
		this.totAountUSD = totAountUSD;
	}

	public String getCurrentDate() {
		return currentDate;
	}

	public void setCurrentDate(String currentDate) {
		this.currentDate = currentDate;
	}

	public boolean isChecked() {
		return checked;
	}

	public void setChecked(boolean checked) {
		this.checked = checked;
	}

	private String groupInvoiceDate;

}
