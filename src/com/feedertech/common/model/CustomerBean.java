package com.feedertech.common.model;

public class CustomerBean {

	// 1st tab
	private String mlocode;
	private String mloname;
	private String mloaddress;

	public String getMlocode() {
		return mlocode;
	}

	public void setMlocode(String mlocode) {
		this.mlocode = mlocode;
	}

	public String getMloname() {
		return mloname;
	}

	public void setMloname(String mloname) {
		this.mloname = mloname;
	}

	public String getMloaddress() {
		return mloaddress;
	}

	public void setMloaddress(String mloaddress) {
		this.mloaddress = mloaddress;
	}

	// 2nd tab

	private String tariffcode;
	private String portcode;
	private String amount;

	public String getTariffcode() {
		return tariffcode;
	}

	public void setTariffcode(String tariffcode) {
		this.tariffcode = tariffcode;
	}

	public String getPortcode() {
		return portcode;
	}

	public void setPortcode(String portcode) {
		this.portcode = portcode;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	// 3rd tab

	private String loadingdate;
	private String totalweight;

	public String getLoadingdate() {
		return loadingdate;
	}

	public void setLoadingdate(String loadingdate) {
		this.loadingdate = loadingdate;
	}

	public String getTotalweight() {
		return totalweight;
	}

	public void setTotalweight(String totalweight) {
		this.totalweight = totalweight;
	}

	// 4 th tab

	private String invoiceno;
	private int paymentamount;
	private int credit;

	public String getInvoiceno() {
		return invoiceno;
	}

	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}

	public int getPaymentamount() {
		return paymentamount;
	}

	public void setPaymentamount(int paymentamount) {
		this.paymentamount = paymentamount;
	}

	public int getCredit() {
		return credit;
	}

	public void setCredit(int credit) {
		this.credit = credit;
	}

}
