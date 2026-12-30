package com.feedertech.salesmktg.preliminaryanalysis;

import java.util.List;

public class AuditTrailReportBean {

	private String crrquotation;
	private String crrcreatedDt;
	private String quotation;
	private String quotcreateddt;
	private String approvedDate;
	private String crrcreatedby;
	private String quotecreatedby;
	private boolean isSuccess;
	private String lsfromdate;
	private String lstodate;
	private String crrcreatedByname;
	private String quotecreatedByname;
	private String totaldays;
	private String sector;

	public String getCrrcreatedByname() {
		return crrcreatedByname;
	}

	public void setCrrcreatedByname(String crrcreatedByname) {
		this.crrcreatedByname = crrcreatedByname;
	}

	public String getQuotecreatedByname() {
		return quotecreatedByname;
	}

	public void setQuotecreatedByname(String quotecreatedByname) {
		this.quotecreatedByname = quotecreatedByname;
	}

	public String getLsfromdate() {
		return lsfromdate;
	}

	public void setLsfromdate(String lsfromdate) {
		this.lsfromdate = lsfromdate;
	}

	public String getLstodate() {
		return lstodate;
	}

	public void setLstodate(String lstodate) {
		this.lstodate = lstodate;
	}

	private List<AuditTrailReportBean> auditreportbean;
	private List<AuditTrailReportBean> viewauditreportbean;

	public String getCrrquotation() {
		return crrquotation;
	}

	public void setCrrquotation(String crrquotation) {
		this.crrquotation = crrquotation;
	}

	public String getCrrcreatedDt() {
		return crrcreatedDt;
	}

	public void setCrrcreatedDt(String crrcreatedDt) {
		this.crrcreatedDt = crrcreatedDt;
	}

	public String getQuotation() {
		return quotation;
	}

	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}

	public String getQuotcreateddt() {
		return quotcreateddt;
	}

	public void setQuotcreateddt(String quotcreateddt) {
		this.quotcreateddt = quotcreateddt;
	}

	public String getApprovedDate() {
		return approvedDate;
	}

	public void setApprovedDate(String approvedDate) {
		this.approvedDate = approvedDate;
	}

	public String getCrrcreatedby() {
		return crrcreatedby;
	}

	public void setCrrcreatedby(String crrcreatedby) {
		this.crrcreatedby = crrcreatedby;
	}

	public String getQuotecreatedby() {
		return quotecreatedby;
	}

	public void setQuotecreatedby(String quotecreatedby) {
		this.quotecreatedby = quotecreatedby;
	}

	public boolean isSuccess() {
		return isSuccess;
	}

	public void setSuccess(boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public List<AuditTrailReportBean> getAuditreportbean() {
		return auditreportbean;
	}

	public void setAuditreportbean(List<AuditTrailReportBean> auditreportbean) {
		this.auditreportbean = auditreportbean;
	}

	public List<AuditTrailReportBean> getViewauditreportbean() {
		return viewauditreportbean;
	}

	public void setViewauditreportbean(List<AuditTrailReportBean> viewauditreportbean) {
		this.viewauditreportbean = viewauditreportbean;
	}

	public String getTotaldays() {
		return totaldays;
	}

	public void setTotaldays(String totaldays) {
		this.totaldays = totaldays;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	
}
