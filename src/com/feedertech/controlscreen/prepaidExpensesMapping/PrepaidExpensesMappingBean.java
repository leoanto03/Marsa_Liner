package com.feedertech.controlscreen.prepaidExpensesMapping;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "prepaid_expenses_mapping", formCode = "F0344")
public class PrepaidExpensesMappingBean {
	private String preExpCode;
	private String expCode;
	private String preExpName;
	private String expName;
	private String id;
	private String text;
	 
	@AuditLoggable(fieldName = "prepaid_exp_code", displayName = "Prepaid EXp Code")
	public String getPreExpCode() {
		return preExpCode;
	}
	public String getPreExpName() {
		return preExpName;
	}
	public void setPreExpName(String preExpName) {
		this.preExpName = preExpName;
	}
	public String getExpName() {
		return expName;
	}
	public void setExpName(String expName) {
		this.expName = expName;
	}
	@AuditLoggable(fieldName = "expense_code", displayName = "Pre Exp Code")
	public void setPreExpCode(String preExpCode) {
		this.preExpCode = preExpCode;
	}
	public String getExpCode() {
		return expCode;
	}
	public void setExpCode(String expCode) {
		this.expCode = expCode;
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
