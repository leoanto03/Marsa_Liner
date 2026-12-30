package com.feedertech.finance.invoice.lpo;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class LpoResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<LpoListBean> lpoList;
	private String lpoNo;
	private List<LpoListBean> lBean;
	
	
	

	
	public List<LpoListBean> getlBean() {
		return lBean;
	}

	public void setlBean(List<LpoListBean> lBean) {
		this.lBean = lBean;
	}

	private String sErrorMessage;

	public List<LpoListBean> getLpoList() {
		return lpoList;
	}

	public void setLpoList(List<LpoListBean> lpoList) {
		this.lpoList = lpoList;
	}

	public String getLpoNo() {
		return lpoNo;
	}

	public void setLpoNo(String lpoNo) {
		this.lpoNo = lpoNo;
	}

	public String getsErrorMessage() {
		return sErrorMessage;
	}

	public void setsErrorMessage(String sErrorMessage) {
		this.sErrorMessage = sErrorMessage;
	}
	
	

}