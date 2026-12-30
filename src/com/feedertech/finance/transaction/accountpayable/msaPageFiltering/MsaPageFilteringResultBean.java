package com.feedertech.finance.transaction.accountpayable.msaPageFiltering;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class MsaPageFilteringResultBean extends BasicResultBean implements Serializable {
	
	private List<SelectivityBean> companyList;

	public List<SelectivityBean> getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List<SelectivityBean> companyList) {
		this.companyList = companyList;
	}

}
