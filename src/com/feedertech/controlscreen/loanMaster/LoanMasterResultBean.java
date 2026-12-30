package com.feedertech.controlscreen.loanMaster;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.BasicResultBean;

public class LoanMasterResultBean extends BasicResultBean{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<LoanMasterBean> loanMasterList;

	private List<CommonUtilityBean> companyList;
	
	private LoanHeaderBean loanHeader;
	
	private List<RepaymentBean> lRepaymentDtl;
	
	private List<InterestBean> lInterestDtl;
	
	private String saveFlag;

	public List<CommonUtilityBean> getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List<CommonUtilityBean> companyList) {
		this.companyList = companyList;
	}

	public LoanHeaderBean getLoanHeader() {
		return loanHeader;
	}

	public void setLoanHeader(LoanHeaderBean headerBean) {
		this.loanHeader = headerBean;
	}

	public List<RepaymentBean> getlRepaymentDtl() {
		return lRepaymentDtl;
	}

	public void setlRepaymentDtl(List<RepaymentBean> lRepaymentDtl) {
		this.lRepaymentDtl = lRepaymentDtl;
	}

	public List<InterestBean> getlInterestDtl() {
		return lInterestDtl;
	}

	public void setlInterestDtl(List<InterestBean> lInterestDtl) {
		this.lInterestDtl = lInterestDtl;
	}

	public String getSaveFlag() {
		return saveFlag;
	}

	public void setSaveFlag(String saveFlag) {
		this.saveFlag = saveFlag;
	}

	public List<LoanMasterBean> getLoanMasterList() {
		return loanMasterList;
	}

	public void setLoanMasterList(List<LoanMasterBean> loanMasterList) {
		this.loanMasterList = loanMasterList;
	}

}
