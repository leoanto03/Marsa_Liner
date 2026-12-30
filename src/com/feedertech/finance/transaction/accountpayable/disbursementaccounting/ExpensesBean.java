package com.feedertech.finance.transaction.accountpayable.disbursementaccounting;

public class ExpensesBean {
	private String exType;
	private String exDesc;
	private String exDescCode;
	private String exTypeName;
	public String id;
	public String text;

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

	public String getExType() {
		return exType;
	}

	public void setExType(String exType) {
		this.exType = exType;
	}

	public String getExDesc() {
		return exDesc;
	}

	public void setExDesc(String exDesc) {
		this.exDesc = exDesc;
	}

	public String getExTypeName() {
		return exTypeName;
	}

	public void setExTypeName(String exTypeName) {
		this.exTypeName = exTypeName;
	}

	public String getExDescCode() {
		return exDescCode;
	}

	public void setExDescCode(String exDescCode) {
		this.exDescCode = exDescCode;
	}

}
