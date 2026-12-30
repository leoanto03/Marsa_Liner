package com.feedertech.master.employee.staffmaster;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class StaffmasterResultBean extends BasicResultBean implements Serializable{

	private List<StaffmasterBean> ListBean;
	
	private List<StaffmasterBean> companyCode;
	
	private List departmentList;
	private List designationList;
	
	
	
	public List getDepartmentList() {
		return departmentList;
	}

	public void setDepartmentList(List departmentList) {
		this.departmentList = departmentList;
	}

	public List getDesignationList() {
		return designationList;
	}

	public void setDesignationList(List designationList) {
		this.designationList = designationList;
	}

	public List<StaffmasterBean> getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(List<StaffmasterBean> companyCode) {
		this.companyCode = companyCode;
	}

	public List<StaffmasterBean> getListBean() {
		return ListBean;
	}

	public void setListBean(List<StaffmasterBean> listBean) {
		ListBean = listBean;
	}
}
