package com.feedertech.finance.invoice.rfooginvoice;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PrintRfOOGInvoiceBean extends BasicResultBean {
	
	private static final long serialVersionUID = 1L;
	private String chargetype;
	private String tariffid;
	private String currency;
	private Double exchangerate;
	private Double bcamount;
	private Double tcamount;
	private List<RfoogInvoiceBean> chargeDtlList;
	private List<RfoogInvoiceBean> conDtlList;
	private String invoiceno;
	private String invoicedt;
	private String id;
	private String text;
	private String rotationno;
	private String customer;
	private String customername;
	private String customeraddress;
	private String disloadid;
	private String containerno;
	private String loaddttm;
	private String dischargedttm;
	private int noofdays;
	private String size;
	private String full_empty;
	private String invoiceDate;
	private String payer;
	private String payername;
	private String payeraddress;
	private String payeraddress1;
	private String payerphoneno;
	private String payerfaxno;
	private String payeremail;
	private String payementcenter;
	private String invoicedby;
	private String companycode;
	private String companyname;
	private String companyaddress;
	private String companyphoneno;
	private String companyfaxno;
	private String companyemail;
	private String companycurrency;
	private String companylocation;
	private String tcAmountInWords;
	private String bcAmountInWords;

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
	public String getDisloadid() {
		return disloadid;
	}
	public void setDisloadid(String disloadid) {
		this.disloadid = disloadid;
	}
	public String getContainerno() {
		return containerno;
	}
	public void setContainerno(String containerno) {
		this.containerno = containerno;
	}
	public String getLoaddttm() {
		return loaddttm;
	}
	public void setLoaddttm(String loaddttm) {
		this.loaddttm = loaddttm;
	}
	public String getDischargedttm() {
		return dischargedttm;
	}
	public void setDischargedttm(String dischargedttm) {
		this.dischargedttm = dischargedttm;
	}
	public int getNoofdays() {
		return noofdays;
	}
	public void setNoofdays(int noofdays) {
		this.noofdays = noofdays;
	}
	public String getSize() {
		return size;
	}
	public void setSize(String size) {
		this.size = size;
	}
	public String getFull_empty() {
		return full_empty;
	}
	public void setFull_empty(String full_empty) {
		this.full_empty = full_empty;
	}
	public String getInvoiceno() {
		return invoiceno;
	}
	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}
	public String getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public String getRotationno() {
		return rotationno;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	public String getChargetype() {
		return chargetype;
	}
	public void setChargetype(String chargetype) {
		this.chargetype = chargetype;
	}
	public String getTariffid() {
		return tariffid;
	}
	public void setTariffid(String tariffid) {
		this.tariffid = tariffid;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Double getExchangerate() {
		return exchangerate;
	}
	public void setExchangerate(Double exchangerate) {
		this.exchangerate = exchangerate;
	}
	public Double getBcamount() {
		return bcamount;
	}
	public void setBcamount(Double bcamount) {
		this.bcamount = bcamount;
	}
	public Double getTcamount() {
		return tcamount;
	}
	public void setTcamount(Double tcamount) {
		this.tcamount = tcamount;
	}
	public void setRotationno(String rotationno) {
		this.rotationno = rotationno;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getInvoicedt() {
		return invoicedt;
	}
	public void setInvoicedt(String invoicedt) {
		this.invoicedt = invoicedt;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public String getCustomeraddress() {
		return customeraddress;
	}
	public void setCustomeraddress(String customeraddress) {
		this.customeraddress = customeraddress;
	}
	public String getPayeraddress() {
		return payeraddress;
	}
	public void setPayeraddress(String payeraddress) {
		this.payeraddress = payeraddress;
	}
	public String getPayeraddress1() {
		return payeraddress1;
	}
	public void setPayeraddress1(String payeraddress1) {
		this.payeraddress1 = payeraddress1;
	}
	public String getPayerphoneno() {
		return payerphoneno;
	}
	public void setPayerphoneno(String payerphoneno) {
		this.payerphoneno = payerphoneno;
	}
	public String getPayerfaxno() {
		return payerfaxno;
	}
	public void setPayerfaxno(String payerfaxno) {
		this.payerfaxno = payerfaxno;
	}
	public String getPayeremail() {
		return payeremail;
	}
	public void setPayeremail(String payeremail) {
		this.payeremail = payeremail;
	}
	public String getPayementcenter() {
		return payementcenter;
	}
	public void setPayementcenter(String payementcenter) {
		this.payementcenter = payementcenter;
	}
	public String getInvoicedby() {
		return invoicedby;
	}
	public void setInvoicedby(String invoicedby) {
		this.invoicedby = invoicedby;
	}
	public String getPayername() {
		return payername;
	}
	public void setPayername(String payername) {
		this.payername = payername;
	}
	public String getCompanycode() {
		return companycode;
	}
	public void setCompanycode(String companycode) {
		this.companycode = companycode;
	}
	public String getCompanyname() {
		return companyname;
	}
	public void setCompanyname(String companyname) {
		this.companyname = companyname;
	}
	public String getCompanyaddress() {
		return companyaddress;
	}
	public void setCompanyaddress(String companyaddress) {
		this.companyaddress = companyaddress;
	}
	public String getCompanyphoneno() {
		return companyphoneno;
	}
	public void setCompanyphoneno(String companyphoneno) {
		this.companyphoneno = companyphoneno;
	}
	public String getCompanyfaxno() {
		return companyfaxno;
	}
	public void setCompanyfaxno(String companyfaxno) {
		this.companyfaxno = companyfaxno;
	}
	public String getCompanyemail() {
		return companyemail;
	}
	public void setCompanyemail(String companyemail) {
		this.companyemail = companyemail;
	}
	public String getCompanycurrency() {
		return companycurrency;
	}
	public void setCompanycurrency(String companycurrency) {
		this.companycurrency = companycurrency;
	}
	public String getCompanylocation() {
		return companylocation;
	}
	public void setCompanylocation(String companylocation) {
		this.companylocation = companylocation;
	}
	public String getTcAmountInWords() {
		return tcAmountInWords;
	}
	public void setTcAmountInWords(String tcAmountInWords) {
		this.tcAmountInWords = tcAmountInWords;
	}
	public String getBcAmountInWords() {
		return bcAmountInWords;
	}
	public void setBcAmountInWords(String bcAmountInWords) {
		this.bcAmountInWords = bcAmountInWords;
	}
	public List<RfoogInvoiceBean> getChargeDtlList() {
		return chargeDtlList;
	}
	public void setChargeDtlList(List<RfoogInvoiceBean> chargeDtlList) {
		this.chargeDtlList = chargeDtlList;
	}
	public List<RfoogInvoiceBean> getConDtlList() {
		return conDtlList;
	}
	public void setConDtlList(List<RfoogInvoiceBean> conDtlList) {
		this.conDtlList = conDtlList;
	}
}
