package com.feedertech.master.employee.empmaster;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class EmpmasterResultBean extends BasicResultBean implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private EmpmasterBean empmasterBean;

	private List<EmpmasterBean> lEmpmasterBean;
	private List<EmpmasterBean> lEmpmasterBeanExcel;

	public List<EmpmasterBean> getlEmpmasterBean() {
		return lEmpmasterBean;
	}

	public List getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List companyList) {
		this.companyList = companyList;
	}

	public List getDepartmentList() {
		return departmentList;
	}

	public void setDepartmentList(List departmentList) {
		this.departmentList = departmentList;
	}

	public void setlEmpmasterBean(List<EmpmasterBean> lEmpmasterBean) {
		this.lEmpmasterBean = lEmpmasterBean;
	}

	public List getDesignationList() {
		return designationList;
	}

	public void setDesignationList(List designationList) {
		this.designationList = designationList;
	}

	/**
	 * @return the empmasterBean
	 */
	public EmpmasterBean getEmpmasterBean() {
		return empmasterBean;
	}

	/**
	 * @param empmasterBean
	 *            the empmasterBean to set
	 */
	public void setEmpmasterBean(EmpmasterBean empmasterBean) {
		this.empmasterBean = empmasterBean;
	}

	public List<EmpmasterBean> getlEmpmasterBeanExcel() {
		return lEmpmasterBeanExcel;
	}

	public void setlEmpmasterBeanExcel(List<EmpmasterBean> lEmpmasterBeanExcel) {
		this.lEmpmasterBeanExcel = lEmpmasterBeanExcel;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	private List companyList;
	private List departmentList;
	private List designationList;
	
	
	
	private boolean success;
	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<EmpmasterBean> getSupportTeamUserList() {
		return supportTeamUserList;
	}

	public void setSupportTeamUserList(List<EmpmasterBean> supportTeamUserList) {
		this.supportTeamUserList = supportTeamUserList;
	}

	private String empId;
	
	
	private List<EmpmasterBean> supportTeamUserList;
	
	
	

}
