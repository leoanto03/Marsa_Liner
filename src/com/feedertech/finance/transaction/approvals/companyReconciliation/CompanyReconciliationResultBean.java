package com.feedertech.finance.transaction.approvals.companyReconciliation;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public class CompanyReconciliationResultBean {
	
	private List<CompanyReconciliationBean> companyReconciliationList;
	
	private List<CommonUtilityBean> companyList;

	public List<CompanyReconciliationBean> getCompanyReconciliationList() {
		return companyReconciliationList;
	}

	public void setCompanyReconciliationList(List<CompanyReconciliationBean> companyReconciliationList) {
		this.companyReconciliationList = companyReconciliationList;
	}

	public List<CommonUtilityBean> getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List<CommonUtilityBean> companyList) {
		this.companyList = companyList;
	}

}
