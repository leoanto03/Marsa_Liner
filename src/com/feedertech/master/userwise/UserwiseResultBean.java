package com.feedertech.master.userwise;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class UserwiseResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<UserwiseBean> luserwiseBean;

	public List<UserwiseBean> getluserwiseBean() {
		return luserwiseBean;
	}

	public void setluserwiseBean(List<UserwiseBean> luserwiseBean) {
		this.luserwiseBean = luserwiseBean;
	}

	private List<UserwiseBean> luserwiseViewBean;

	public List<UserwiseBean> getLuserwiseViewBean() {
		return luserwiseViewBean;
	}

	public void setLuserwiseViewBean(List<UserwiseBean> luserwiseViewBean) {
		this.luserwiseViewBean = luserwiseViewBean;
	}

	public List<UserwiseBean> getLuserwiseDeleteBean() {
		return luserwiseDeleteBean;
	}

	public void setLuserwiseDeleteBean(List<UserwiseBean> luserwiseDeleteBean) {
		this.luserwiseDeleteBean = luserwiseDeleteBean;
	}

	public List getEmployeeList() {
		return employeeList;
	}

	public void setEmployeeList(List employeeList) {
		this.employeeList = employeeList;
	}

	public List getSectorList() {
		return sectorList;
	}

	public void setSectorList(List sectorList) {
		this.sectorList = sectorList;
	}

	private List<UserwiseBean> luserwiseDeleteBean;

	private List employeeList;
	private List sectorList;
}