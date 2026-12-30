package com.feedertech.master.employee.empdetails;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class EmpdetailsResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<EmpdetailsBean> lEmpdetailsBean;

	public List<EmpdetailsBean> getlEmpdetailsBean() {
		return lEmpdetailsBean;
	}

	public void setlEmpdetailsBean(List<EmpdetailsBean> lEmpdetailsBean) {
		this.lEmpdetailsBean = lEmpdetailsBean;
	}

}
