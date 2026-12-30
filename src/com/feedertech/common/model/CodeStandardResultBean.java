package com.feedertech.common.model;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CodeStandardResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<CodeStandardBean> lCodeStandardBean;

	public List<CodeStandardBean> getCodeStandardBean() {
		return lCodeStandardBean;
	}

	public void setCodeStandardBean(List<CodeStandardBean> lCodeStandardBean) {
		this.lCodeStandardBean = lCodeStandardBean;
	}
}
