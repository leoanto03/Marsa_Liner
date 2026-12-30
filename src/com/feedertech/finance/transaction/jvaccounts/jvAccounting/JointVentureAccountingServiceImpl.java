package com.feedertech.finance.transaction.jvaccounts.jvAccounting;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JointVentureAccountingServiceImpl implements JointVentureAccountingService {

	@Autowired
	JointVentureAccountingDao objJointVentureAccountingDao;

	@Override
	public List<JointVentureAccountingBean> getJVAccountsList(int limit, int offset) throws Exception {

		return objJointVentureAccountingDao.getJVAccountsList(limit, offset);
	}

	@Override
	public List<JointVentureAccountingBean> getVoyageList(String sVesselCode) {

		return objJointVentureAccountingDao.getVoyageList(sVesselCode);
	}

	@Override
	public List<JointVentureAccountingBean> getVesselList() {

		return objJointVentureAccountingDao.getVesselList();
	}

	@Override
	public List<JointVentureAccountingBean> getPartnerList(String sVesselCode) {

		return objJointVentureAccountingDao.getPartnerList(sVesselCode);
	}

	@Override
	public List<JointVentureAccountingBean> getJVAgreementList(String sVesselCode, String sPartnerCode) {

		return objJointVentureAccountingDao.getJVAgreementList(sVesselCode, sPartnerCode);
	}

	@Override
	public List<JointVentureAccountingBean> getCurrencyList() {

		return objJointVentureAccountingDao.getCurrencyList();
	}

	@Override
	public List<JointVentureAccountingBean> getVesselOperatorList() {

		return objJointVentureAccountingDao.getVesselOperatorList();
	}

	@Override
	public List<JointVentureAccountingBean> getJVAgreementDetail(String sAgreementNo) {

		return objJointVentureAccountingDao.getJVAgreementDetail(sAgreementNo);
	}

	@Override
	public List<JointVentureAccountingBean> getPortList(String svoyageCode) {

		return objJointVentureAccountingDao.getPortList(svoyageCode);
	}

	@Override
	public List<JointVentureAccountingBean> getSlotList() {

		return objJointVentureAccountingDao.getSlotList();
	}

	@Override
	public List<JointVentureAccountingBean> getPoolQuoteList(JointVentureAccountingBean objJointVentureAccountingBean) {

		return objJointVentureAccountingDao.getPoolQuoteList(objJointVentureAccountingBean);
	}

	@Override
	public List<JointVentureAccountingBean> getSectorList(String sVoyageCode) {

		return objJointVentureAccountingDao.getSectorList(sVoyageCode);
	}

	@Override
	public List<JointVentureAccountingBean> getPoolingMatrixRate(JointVentureAccountingBean objJointVentureAccountingBean) {

		return objJointVentureAccountingDao.getPoolingMatrixRate(objJointVentureAccountingBean);
	}

	@Override
	public boolean saveJVAccounting(JointVentureAccountingBean objJointVentureAccountingBean) {

		return objJointVentureAccountingDao.saveJVAccounting(objJointVentureAccountingBean);
	}

	@Override
	public JointVentureAccountingBean getJvAccountDetail(String sJvAccountNo) {

		return objJointVentureAccountingDao.getJvAccountDetail(sJvAccountNo);
	}

	@Override
	public boolean deleteJVAccounting(String sJvAccountNo) {

		return objJointVentureAccountingDao.deleteJVAccounting(sJvAccountNo);
	}

	@Override
	public JointVentureAccountingBean getJvAccountDetailforEdit(String sJvAccountNo) {

		return objJointVentureAccountingDao.getJvAccountDetailforEdit(sJvAccountNo);
	}

	@Override
	public boolean updateJVAccounting(JointVentureAccountingBean objJointVentureAccountingBean) {

		return objJointVentureAccountingDao.updateJVAccounting(objJointVentureAccountingBean);
	}

}
