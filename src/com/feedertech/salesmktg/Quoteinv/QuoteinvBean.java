package com.feedertech.salesmktg.Quoteinv;

public class QuoteinvBean {
	
	private String id;
	private String text;
	private String quoteno;
	private String general;
	private Boolean isSuccess;
	private String invoiceno;
	
	public String getInvoiceno() {
		return invoiceno;
	}
	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}
	public Boolean getIsSuccess() {
		return isSuccess;
	}
	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}
	public String getQuoteno() {
		return quoteno;
	}
	public void setQuoteno(String quoteno) {
		this.quoteno = quoteno;
	}
	public String getGeneral() {
		return general;
	}
	public void setGeneral(String general) {
		this.general = general;
	}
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
	
	
	

}
