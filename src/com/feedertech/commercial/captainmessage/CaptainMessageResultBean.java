package com.feedertech.commercial.captainmessage;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CaptainMessageResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<CaptainMessageBean> captainMessageBeanList;

	public List<CaptainMessageBean> getCaptainMessageBeanList() {
		return captainMessageBeanList;
	}

	public void setCaptainMessageBeanList(List<CaptainMessageBean> captainMessageBeanList) {
		this.captainMessageBeanList = captainMessageBeanList;
	}

}
