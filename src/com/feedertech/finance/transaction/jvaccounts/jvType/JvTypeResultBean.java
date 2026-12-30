package com.feedertech.finance.transaction.jvaccounts.jvType;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class JvTypeResultBean extends BasicResultBean {

	private List<JvTypeBean> lJvTypeList;

	private List<JvTypeBean> lJvTypeDefnList;
	
	public List<JvTypeBean> getlJvTypeList() {
		return lJvTypeList;
	}

	public void setlJvTypeList(List<JvTypeBean> lJvTypeList) {
		this.lJvTypeList = lJvTypeList;
	}

	public List<JvTypeBean> getlJvTypeDefnList() {
		return lJvTypeDefnList;
	}

	public void setlJvTypeDefnList(List<JvTypeBean> lJvTypeDefnList) {
		this.lJvTypeDefnList = lJvTypeDefnList;
	}

	
}
