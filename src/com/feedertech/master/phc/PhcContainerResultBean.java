package com.feedertech.master.phc;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PhcContainerResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private List<ContainerBean> lContainerBean;

	public List<ContainerBean> getlContainerBean() {
		return lContainerBean;
	}

	public void setlContainerBean(List<ContainerBean> lContainerBean) {
		this.lContainerBean = lContainerBean;
	}

}
