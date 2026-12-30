package com.feedertech.finance.transaction.approvals.ownerExpense;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class OwnersExpenseResultBean extends BasicResultBean {
	
	private List<OwnersExpenseBean> lOwnerExpenseList ;
	private List<OwnersExpenseBean> lDAAccountList;
	private OwnersExpenseBean agencyCommision;
	private String filename;
	
	
	public OwnersExpenseBean getAgencyCommision() {
		return agencyCommision;
	}

	public void setAgencyCommision(OwnersExpenseBean agencyCommision) {
		this.agencyCommision = agencyCommision;
	}

	public List<OwnersExpenseBean> getlOwnerExpenseList() {
		return lOwnerExpenseList;
	}

	public void setlOwnerExpenseList(List<OwnersExpenseBean> lOwnerExpenseList) {
		this.lOwnerExpenseList = lOwnerExpenseList;
	}

	public List<OwnersExpenseBean> getlDAAccountList() {
		return lDAAccountList;
	}

	public void setlDAAccountList(List<OwnersExpenseBean> lDAAccountList) {
		this.lDAAccountList = lDAAccountList;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}
	
	

}
