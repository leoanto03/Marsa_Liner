package com.feedertech.finance.transaction.jvaccounts.jvAccounting;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface JointVentureAccountingDao {

	public List<JointVentureAccountingBean> getJVAccountsList(int limit, int offset) throws CustomException;

	public List<JointVentureAccountingBean> getVoyageList(String sVesselCode);

	public List<JointVentureAccountingBean> getVesselList();

	public List<JointVentureAccountingBean> getPartnerList(String sVesselCode);

	public List<JointVentureAccountingBean> getJVAgreementList(String sVesselCode, String sPartnerCode);

	public List<JointVentureAccountingBean> getCurrencyList();

	public List<JointVentureAccountingBean> getVesselOperatorList();

	public List<JointVentureAccountingBean> getJVAgreementDetail(String sAgreementNo);

	public List<JointVentureAccountingBean> getPortList(String svoyageCode);

	public List<JointVentureAccountingBean> getSlotList();

	public List<JointVentureAccountingBean> getPoolQuoteList(JointVentureAccountingBean objJointVentureAccountingBean);

	public List<JointVentureAccountingBean> getSectorList(String sVoyageCode);

	public List<JointVentureAccountingBean> getPoolingMatrixRate(JointVentureAccountingBean objJointVentureAccountingBean);

	public boolean saveJVAccounting(JointVentureAccountingBean objJointVentureAccountingBean);

	public JointVentureAccountingBean getJvAccountDetail(String sJvAccountNo);

	public boolean deleteJVAccounting(String sJvAccountNo);

	public JointVentureAccountingBean getJvAccountDetailforEdit(String sJvAccountNo);

	public boolean updateJVAccounting(JointVentureAccountingBean objJointVentureAccountingBean);

}
