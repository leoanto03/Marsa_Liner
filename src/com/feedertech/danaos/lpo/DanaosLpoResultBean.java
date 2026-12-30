package com.feedertech.danaos.lpo;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DanaosLpoResultBean extends BasicResultBean implements Serializable {

	List<DanaosLpoBean> lpoList;

	public List<DanaosLpoBean> getLpoList() {
		return lpoList;
	}

	public void setLpoList(List<DanaosLpoBean> lpoList) {
		this.lpoList = lpoList;
	}

}
