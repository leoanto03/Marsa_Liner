package com.feedertech.master.salescallreport;

import java.util.List;

public class SalesCallReportsResultBean {
	
	public Boolean Success;
	public String message;
	private List<SalesCallReportsBean> searchList;
	
	private List<SalesCallReportsBean> companyList;
	private List<SalesCallReportsBean> departmentList;
	private List<SalesCallReportsBean> empList;
	private List<SalesCallReportsBean> positionList;
	
	private List<SalesCallReportsBean> regionList;
	
	
	
	public List<SalesCallReportsBean> getRegionList() {
		return regionList;
	}
	public void setRegionList(List<SalesCallReportsBean> regionList) {
		this.regionList = regionList;
	}
	public List<SalesCallReportsBean> getPositionList() {
		return positionList;
	}
	public void setPositionList(List<SalesCallReportsBean> positionList) {
		this.positionList = positionList;
	}
	public List<SalesCallReportsBean> getCompanyList() {
		return companyList;
	}
	public void setCompanyList(List<SalesCallReportsBean> companyList) {
		this.companyList = companyList;
	}
	public List<SalesCallReportsBean> getDepartmentList() {
		return departmentList;
	}
	public void setDepartmentList(List<SalesCallReportsBean> departmentList) {
		this.departmentList = departmentList;
	}
	public List<SalesCallReportsBean> getEmpList() {
		return empList;
	}
	public void setEmpList(List<SalesCallReportsBean> empList) {
		this.empList = empList;
	}
	public Boolean getSuccess() {
		return Success;
	}
	public void setSuccess(Boolean success) {
		Success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public List<SalesCallReportsBean> getSearchList() {
		return searchList;
	}
	public void setSearchList(List<SalesCallReportsBean> searchList) {
		this.searchList = searchList;
	}

}
