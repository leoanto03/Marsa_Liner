package com.feedertech.salesmktg.managestack;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ManageStackResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<ManageStackBean> list;
	
	public List<ManageStackBean> getList() {
		return list;
	}
	public void setList(List<ManageStackBean> list) {
		this.list = list;
	}
	
	
}
