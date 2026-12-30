package com.feedertech.master.consignee;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ConsigneeResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<ConsigneeBean> lConsigneeBean;

	public List<ConsigneeBean> getlConsigneeBean() {
		return lConsigneeBean;
	}

	public void setlConsigneeBean(List<ConsigneeBean> lConsigneeBean) {
		this.lConsigneeBean = lConsigneeBean;
	}

}
