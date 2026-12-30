package com.feedertech.finance.controlscreen.accountingyearclose;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Accounts_Year_Closed", formCode = "F0005")
public class AccountingYearCloseBean {

	private String previousClosedYear;
	private String yearToBeClosed;
	private String location;
	private String fromdate;
	private String todate;
	private String fromdate1;
	private String todate1;
	private String companyCode;
	private String shortname;
	 

	public String getShortname() {
		return shortname;
	}

	public void setShortname(String shortname) {
		this.shortname = shortname;
	}

	@AuditLoggable(fieldName = "YEAR_END_DATE", displayName = "Previous Closed Year")
	public String getPreviousClosedYear() {
		return previousClosedYear;
	}

	public void setPreviousClosedYear(String previousClosedYear) {
		this.previousClosedYear = previousClosedYear;
	}

	@AuditLoggable(fieldName = "CLOSED_DATE", displayName = "Year to be closed")
	public String getYearToBeClosed() {
		return yearToBeClosed;
	}

	public void setYearToBeClosed(String yearToBeClosed) {
		this.yearToBeClosed = yearToBeClosed;
	}

	@AuditLoggable(fieldName = "ACCT_COMPANY_CODE", displayName = "Location")
	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}
	@AuditLoggable(fieldName = "FROM DATE", displayName = "From Date")
	public String getFromdate() {
		return fromdate;
	}

	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}

	public String getTodate() {
		return todate;
	}
	@AuditLoggable(fieldName = "To Date", displayName = "TO Date")
	public void setTodate(String todate) {
		this.todate = todate;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getFromdate1() {
		return fromdate1;
	}

	public void setFromdate1(String fromdate1) {
		this.fromdate1 = fromdate1;
	}

	public String getTodate1() {
		return todate1;
	}

	public void setTodate1(String todate1) {
		this.todate1 = todate1;
	}

}
