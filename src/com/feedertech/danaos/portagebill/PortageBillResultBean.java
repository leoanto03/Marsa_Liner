package com.feedertech.danaos.portagebill;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.danaos.danaostosimamigration.DanaosToSimaMigrationBean;

public class PortageBillResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	List<DanaosToSimaMigrationBean> lpoList;

	public List<DanaosToSimaMigrationBean> getLpoList() {
		return lpoList;
	}

	public void setLpoList(List<DanaosToSimaMigrationBean> lpoList) {
		this.lpoList = lpoList;
	}
}
