package com.feedertech.master.agencyAgreement;

import java.util.List;

public interface agencyAgreementDao {
	

	agencyAgreementResultBean getagentCode(String agentCode);

	List<agencyAgreementBean> getagencyAgreementlist();

	agencyAgreementBean agencyAgreementSave(agencyAgreementBean bean);

	boolean delete(String agentAgreementId);

	agencyAgreementBean getedit(String agentAgreementId);

	agencyAgreementBean update(agencyAgreementBean agencyAgreementBean);

	List<agencyAgreementBean> getagencyAgreementlistNVO();

	agencyAgreementBean agencyAgreementSaveNVO(agencyAgreementBean bean);

	boolean deleteNVO(String agentAgreementId);

	agencyAgreementBean geteditNVO(String agentAgreementId);

	agencyAgreementBean updateNVO(agencyAgreementBean agencyAgreementBean);


	List<agencyAgreementResultBean> getAgentList();


}
