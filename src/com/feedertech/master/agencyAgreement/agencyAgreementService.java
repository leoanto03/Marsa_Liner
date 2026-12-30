package com.feedertech.master.agencyAgreement;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

public interface agencyAgreementService {

	public agencyAgreementResultBean getagentCode(String agentCode);

	public agencyAgreementBean pdfExport(agencyAgreementBean bean, String pdfName, String pdfPath, HttpServletRequest request) throws Exception;

	public List<agencyAgreementBean> getagencyAgreementlist();

	public agencyAgreementBean agencyAgreementSave(agencyAgreementBean bean, HttpServletRequest request);

	public boolean delete(String agentAgreementId);

	public agencyAgreementBean getedit(String agentAgreementId);

	public agencyAgreementBean update(agencyAgreementBean agencyAgreementBean);

	public void agencyAgreementdraftPDF(agencyAgreementBean bean, String pdfName, String pdfPath,
			HttpServletRequest request);

	public List<agencyAgreementBean> getagencyAgreementlistNVO();

	public agencyAgreementBean agencyAgreementSaveNVO(agencyAgreementBean bean, HttpServletRequest request);

	public boolean deleteNVO(String agentAgreementId);

	public agencyAgreementBean geteditNVO(String agentAgreementId);

	public agencyAgreementBean updateNVO(agencyAgreementBean agencyAgreementBean);
	
	public List<agencyAgreementResultBean> getAgentList();

}
