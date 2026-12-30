package com.feedertech.operations.agencyJobMaster;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class AgencyJobMasterResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<AgencyJobMasterBean> agencyJobMasterList;

	public List<AgencyJobMasterBean> getAgencyJobMasterList() {
		return agencyJobMasterList;
	}

	public void setAgencyJobMasterList(List<AgencyJobMasterBean> agencyJobMasterList) {
		this.agencyJobMasterList = agencyJobMasterList;
	}
	
	
}
