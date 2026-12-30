package com.feedertech.master.financialYear;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "FINYEAR_DEFN", formCode = "F0034")
public class FinancialyearBean {

	private String fyFrom;
	private String fyTo;
	private String iscurrent;
	private String fyId;
	private String fyShortId;
	private String companyCode;
	private String companyName;
	private String remarks;

	@AuditLoggable(fieldName = "REMARKS", displayName = "REMARKS")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}


	@AuditLoggable(fieldName = "FINYEAR_START_DT", displayName = "FINANCIAL YEAR START DATE")
	public String getFyFrom() {
		return fyFrom;
	}

	public void setFyFrom(String fyFrom) {
		this.fyFrom = fyFrom;
	}

	public String getFyTo() {
		return fyTo;
	}

	public void setFyTo(String fyTo) {
		this.fyTo = fyTo;
	}

	public String getIscurrent() {
		return iscurrent;
	}

	public void setIscurrent(String iscurrent) {
		this.iscurrent = iscurrent;
	}

	public String getFyId() {
		return fyId;
	}

	public void setFyId(String fyId) {
		this.fyId = fyId;
	}

	public String getFyShortId() {
		return fyShortId;
	}

	public void setFyShortId(String fyShortId) {
		this.fyShortId = fyShortId;
	}

}
