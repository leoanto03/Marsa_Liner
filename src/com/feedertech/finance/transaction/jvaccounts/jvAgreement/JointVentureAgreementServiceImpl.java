package com.feedertech.finance.transaction.jvaccounts.jvAgreement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;

@Transactional
@Service
public class JointVentureAgreementServiceImpl implements JointVentureAgreementService {

	@Autowired
	JointVentureAgreementDAO objJointVentureAgreementDAO;

	@Override
	public List<JointVentureAgreementBean> getJointVentureAgreementHdrList(int limit, int offset) {
		return objJointVentureAgreementDAO.getJointVentureAgreementHdrList(limit, offset);
	}

	@Override
	public List<JointVentureAgreementBean> getJVPartnerList() {
		return objJointVentureAgreementDAO.getJVPartnerList();
	}

	@Override
	public List<SelectivityBean> getVoyageList(String vesselCode) {
		return objJointVentureAgreementDAO.getVoyageList(vesselCode);
	}

	@Override
	public List getContainer() {
		return objJointVentureAgreementDAO.getContainer();
	}

	@Override
	public List<JointVentureAgreementBean> saveJVAgreeData(JointVentureAgreementBean objJointVentureAgreementBean, String userId) {
		return objJointVentureAgreementDAO.saveJVAgreeData(objJointVentureAgreementBean, userId);
	}

	@Override
	public JointVentureAgreementBean getJointVentureAgreementViewDatas(String jvAgreementNo) {
		return objJointVentureAgreementDAO.getJointVentureAgreementViewDatas(jvAgreementNo);
	}

	@Override
	public List<JointVentureAgreementBean> getVesselList() {
		return objJointVentureAgreementDAO.getVesselList();
	}
}
