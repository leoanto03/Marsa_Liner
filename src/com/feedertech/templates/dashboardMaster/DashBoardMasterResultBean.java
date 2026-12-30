package com.feedertech.templates.dashboardMaster;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;


public class DashBoardMasterResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean isSuccess;
	private String imgPath;
	
	private List<DashBoardMasterBean> CorporateList = new ArrayList<DashBoardMasterBean>();
	private List<DashBoardMasterBean> employeeHandBookList = new ArrayList<DashBoardMasterBean>();
    private List<DashBoardMasterBean> eventsList = new ArrayList<DashBoardMasterBean>();
    private List<DashBoardMasterBean> insuranceList = new ArrayList<DashBoardMasterBean>();
	private List<DashBoardMasterBean> vacanciesList = new ArrayList<DashBoardMasterBean>();
	private List<DashBoardMasterBean> complianceList = new ArrayList<DashBoardMasterBean>();
	private List<DashBoardMasterBean> gcmTokenList = new ArrayList<DashBoardMasterBean>();
	private List<DashBoardMasterBean> empBdayList = new ArrayList<DashBoardMasterBean>();

	private List<DashBoardMasterBean> requestList= new ArrayList<DashBoardMasterBean>();
	
	private List<DashBoardMasterBean> probationList= new ArrayList<DashBoardMasterBean>();
	
	

	public List<DashBoardMasterBean> getProbationList() {
		return probationList;
	}

	public void setProbationList(List<DashBoardMasterBean> probationList) {
		this.probationList = probationList;
	}

	public List<DashBoardMasterBean> getRequestList() {
		return requestList;
	}

	public void setRequestList(List<DashBoardMasterBean> requestList) {
		this.requestList = requestList;
	}

	public List<DashBoardMasterBean> getEmpBdayList() {
		return empBdayList;
	}

	public void setEmpBdayList(List<DashBoardMasterBean> empBdayList) {
		this.empBdayList = empBdayList;
	}

	public List<DashBoardMasterBean> getGcmTokenList() {
		return gcmTokenList;
	}

	public void setGcmTokenList(List<DashBoardMasterBean> gcmTokenList) {
		this.gcmTokenList = gcmTokenList;
	}

	public List<DashBoardMasterBean> getCorporateList() {
		return CorporateList;
	}

	public void setCorporateList(List<DashBoardMasterBean> corporateList) {
		CorporateList = corporateList;
	}

	public List<DashBoardMasterBean> getEmployeeHandBookList() {
		return employeeHandBookList;
	}

	public void setEmployeeHandBookList(List<DashBoardMasterBean> employeeHandBookList) {
		this.employeeHandBookList = employeeHandBookList;
	}

	public List<DashBoardMasterBean> getEventsList() {
		return eventsList;
	}

	public void setEventsList(List<DashBoardMasterBean> eventsList) {
		this.eventsList = eventsList;
	}

	public List<DashBoardMasterBean> getInsuranceList() {
		return insuranceList;
	}

	public void setInsuranceList(List<DashBoardMasterBean> insuranceList) {
		this.insuranceList = insuranceList;
	}

	public List<DashBoardMasterBean> getVacanciesList() {
		return vacanciesList;
	}

	public void setVacanciesList(List<DashBoardMasterBean> vacanciesList) {
		this.vacanciesList = vacanciesList;
	}

	public List<DashBoardMasterBean> getComplianceList() {
		return complianceList;
	}

	public void setComplianceList(List<DashBoardMasterBean> complianceList) {
		this.complianceList = complianceList;
	}

	public boolean isSuccess() {
		return isSuccess;
	}

	public void setSuccess(boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public String getImgPath() {
		return imgPath;
	}

	public void setImgPath(String imgPath) {
		this.imgPath = imgPath;
	}

	 
	
	 
}
