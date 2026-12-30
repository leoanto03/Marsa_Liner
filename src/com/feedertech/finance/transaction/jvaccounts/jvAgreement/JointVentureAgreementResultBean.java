package com.feedertech.finance.transaction.jvaccounts.jvAgreement;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class JointVentureAgreementResultBean extends BasicResultBean {

	private List<JointVentureAgreementBean> lJointVentureAgreementBean;

	public List<JointVentureAgreementBean> getlJointVentureAgreementBean() {
		return lJointVentureAgreementBean;
	}

	public void setlJointVentureAgreementBean(List<JointVentureAgreementBean> lJointVentureAgreementBean) {
		this.lJointVentureAgreementBean = lJointVentureAgreementBean;
	}

}
