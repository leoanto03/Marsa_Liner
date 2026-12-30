package com.feedertech.operations.loading.transModify;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TransModifyResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	// private List<TransloadingBean> lpopupList;
	private List<TransModifyBean> transModifyBean;
	private List<Object> list;
	private TransModifyBean bean;

	public List<TransModifyBean> getTransModifyBean() {
		return transModifyBean;
	}

	public void setTransModifyBean(List<TransModifyBean> transModifyBean) {
		this.transModifyBean = transModifyBean;
	}

	public List<Object> getList() {
		return list;
	}

	public void setList(List<Object> list) {
		this.list = list;
	}

	public TransModifyBean getBean() {
		return bean;
	}

	public void setBean(TransModifyBean bean) {
		this.bean = bean;
	}

}