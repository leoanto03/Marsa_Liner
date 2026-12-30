package com.feedertech.common.exportLogDetails;

import java.util.List;

public class ExportLogDtlBean {

	private boolean success;
	private List<ExportLogDtlBean> lExportLogListBean;
	private String formlist;
	private String validFromDate;
	private String validToDate;
	private String userlist;
	private String formname;
	private String empname;
	private String exportname;
	private String exporttype;
	private String exportdate;

	private String explogid;
	private String logid;
	private String formcode;
	private String empId;
	private String exportDate;
	private String exportName;

	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

	public String getDateTo() {
		return dateTo;
	}

	public void setDateTo(String dateTo) {
		this.dateTo = dateTo;
	}

	private String dateFrom;
	private String dateTo;

	public String getFormname() {
		return formname;
	}

	public void setFormname(String formname) {
		this.formname = formname;
	}

	public String getEmpname() {
		return empname;
	}

	public void setEmpname(String empname) {
		this.empname = empname;
	}

	public String getExportname() {
		return exportname;
	}

	public void setExportname(String exportname) {
		this.exportname = exportname;
	}

	public String getExporttype() {
		return exporttype;
	}

	public void setExporttype(String exporttype) {
		this.exporttype = exporttype;
	}

	public String getExportdate() {
		return exportdate;
	}

	public void setExportdate(String exportdate) {
		this.exportdate = exportdate;
	}

	public String getFormlist() {
		return formlist;
	}

	public void setFormlist(String formlist) {
		this.formlist = formlist;
	}

	public String getValidFromDate() {
		return validFromDate;
	}

	public void setValidFromDate(String validFromDate) {
		this.validFromDate = validFromDate;
	}

	public String getUserlist() {
		return userlist;
	}

	public void setUserlist(String userlist) {
		this.userlist = userlist;
	}

	public String getValidToDate() {
		return validToDate;
	}

	public void setValidToDate(String validToDate) {
		this.validToDate = validToDate;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<ExportLogDtlBean> getlExportLogListBean() {
		return lExportLogListBean;
	}

	public void setlExportLogListBean(List<ExportLogDtlBean> lExportLogListBean) {
		this.lExportLogListBean = lExportLogListBean;
	}

	public String getExplogid() {
		return explogid;
	}

	public void setExplogid(String explogid) {
		this.explogid = explogid;
	}

	public String getFormcode() {
		return formcode;
	}

	public void setFormcode(String formcode) {
		this.formcode = formcode;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getExportDate() {
		return exportDate;
	}

	public void setExportDate(String exportDate) {
		this.exportDate = exportDate;
	}

	public String getExportName() {
		return exportName;
	}

	public void setExportName(String exportName) {
		this.exportName = exportName;
	}

	public String getLogid() {
		return logid;
	}

	public void setLogid(String logid) {
		this.logid = logid;
	}

}
