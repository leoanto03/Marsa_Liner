package com.feedertech.finance.transaction.jvaccounts.jvAgreement;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface JointVentureAgreementService {

	List<JointVentureAgreementBean> getJointVentureAgreementHdrList(int limit, int offset);

	List<JointVentureAgreementBean> getJVPartnerList();

	List<SelectivityBean> getVoyageList(String vesselCode);

	List getContainer();

	List<JointVentureAgreementBean> saveJVAgreeData(JointVentureAgreementBean objJointVentureAgreementBean, String userId);

	public JointVentureAgreementBean getJointVentureAgreementViewDatas(String jvAgreementNo);

	List<JointVentureAgreementBean> getVesselList();

}
