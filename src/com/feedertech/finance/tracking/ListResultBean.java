package com.feedertech.finance.tracking;


import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ListResultBean extends BasicResultBean implements Serializable{
	private static final long serialVersionUID = 1L;

	private List<ListBean> listBean;
	private List<ListBean> gllistBean;

	public List<ListBean> getGllistBean() {
		return gllistBean;
	}

	public void setGllistBean(List<ListBean> gllistBean) {
		this.gllistBean = gllistBean;
	}

	public List<ListBean> getListBean() {
		return listBean;
	}

	public void setListBean(List<ListBean> listBean) {
		this.listBean = listBean;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}

