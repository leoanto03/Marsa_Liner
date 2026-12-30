package com.feedertech.master.govtstatutory;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class GovtstatutoryResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<GovtstatutoryBean> lGovtstatutoryBean;

	public List<GovtstatutoryBean> getlGovtstatutoryBean() {
		return lGovtstatutoryBean;
	}

	public void setlGovtstatutoryBean(List<GovtstatutoryBean> lGovtstatutoryBean) {
		this.lGovtstatutoryBean = lGovtstatutoryBean;
	}

	private List natureList;
	private List departmentList;
	private List countryList;

	public List getNatureList() {
		return natureList;
	}

	public void setNatureList(List natureList) {
		this.natureList = natureList;
	}

	public List getDepartmentList() {
		return departmentList;
	}

	public void setDepartmentList(List departmentList) {
		this.departmentList = departmentList;
	}

	public List getCountryList() {
		return countryList;
	}

	public void setCountryList(List countryList) {
		this.countryList = countryList;
	}

}
