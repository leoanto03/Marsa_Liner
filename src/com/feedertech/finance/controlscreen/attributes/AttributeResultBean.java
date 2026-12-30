package com.feedertech.finance.controlscreen.attributes;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class AttributeResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;
	private List<AttributeBean> lAttributeList;

	public List<AttributeBean> getlAttributeList() {
		return lAttributeList;
	}

	public void setlAttributeList(List<AttributeBean> lAttributeList) {
		this.lAttributeList = lAttributeList;
	}

}
