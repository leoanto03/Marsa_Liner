package com.feedertech.finance.controlscreen.creditgroup;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "credit_group_dtl", formCode = "F0213")

public class CreditGroupDetailBean {

	private String select;
	// private String mloCode;
	private String mloName;
	private String mloShortName;
	private String mloId;

	@AuditLoggable(fieldName = "cust_code", displayName = "MLO")
	public String getMloId() {
		return mloId;
	}

	public void setMloId(String mloId) {
		this.mloId = mloId;
	}

	public String getSelect() {
		return select;
	}

	public void setSelect(String select) {
		this.select = select;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}

}
