package com.feedertech.master.costcentre;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CostcentreResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<CostcentreBean> lCostcentreBean;

	public List<CostcentreBean> getlCostcentreBean() {
		return lCostcentreBean;
	}

	public void setlCostcentreBean(List<CostcentreBean> lCostcentreBean) {
		this.lCostcentreBean = lCostcentreBean;
	}

	public List getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List companyList) {
		this.companyList = companyList;
	}

	private List companyList;

	private List typeList;
	private List projectList;

	public List getTypeList() {
		return typeList;
	}

	public void setTypeList(List typeList) {
		this.typeList = typeList;
	}

	public List getProjectList() {
		return projectList;
	}

	public void setProjectList(List projectList) {
		this.projectList = projectList;
	}

}
