package com.feedertech.master.containerphcrates;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class containerphcratesResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<containerphcratesBean> lcontainerphcratesBean;

	public List<containerphcratesBean> getlcontainerphcratesBean() {
		return lcontainerphcratesBean;
	}

	public void setlcontainerphcratesBean(List<containerphcratesBean> lcontainerphcratesBean) {
		this.lcontainerphcratesBean = lcontainerphcratesBean;
	}

}
