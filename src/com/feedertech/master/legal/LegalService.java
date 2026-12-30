package com.feedertech.master.legal;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;

public interface LegalService {

	public LegalResultBean getBlDetails(LegalBean bean);
	
	public List<SelectivityBean> getVoyageDropDown(String blNo, String vessel);

	public LegalResultBean getDetails(LegalBean bean);

	public List<SelectivityBean> claimTypeDropDown();

	public List<SelectivityBean> getTerminalList();

	public LegalResultBean saveTariff(LegalTariffBean bean);

	public LegalResultBean saveDocumentType(LegalTariffBean bean);

	public LegalResultBean updateTariff(LegalTariffBean bean);

	public LegalResultBean updateDocumentType(LegalTariffBean bean);

	public LegalResultBean save(LegalBean bean, List<MultipartFile> fileList);

	public LegalResultBean update(LegalBean bean, List<MultipartFile> fileList);

	public LegalResultBean edit(String legalClaimId);
	
	public LegalResultBean deleteDocumentType(String legalClaimId);

	public LegalResultBean zipCovert(String legalClaimId) throws IOException;

	public List<LegalBean> list(LegalBean bean);

	public List<LegalBean> evidenceReadinessTrackerList(LegalBean bean);

	public List<LegalTariffBean> tariffList(LegalTariffBean bean);

	public List<LegalTariffBean> documentTypeList(LegalTariffBean bean);

	public LegalTariffBean editTariff(String lctcCode);
	
	public LegalTariffBean editdocumentType(String lctcCode);

	public LegalContainerBean getContainerCost(String containerType, String claimType, String stcDate, String terminal, String agent);


	public List<SelectivityBean> getlegalStageList();

	public LegalResultBean getBlDetailsfromcd(String claimingcode);

	public boolean exportExcel(String exportFilesPath, LegalBean legalBean) throws Exception;

	public LegalResultBean getBlDetailsByBlNo(String blNo, String containerNo);

	List<SelectivityBean> getBlList(String blNo);

	List<SelectivityBean> getAgentList();
	
	List<SelectivityBean> getCurrencyList();
	
	List<SelectivityBean> getContainerTypeList();

	// Item 12: lookup container info (type, owner) by container number for the manual + Add flow
	LegalContainerBean getContainerInfo(String containerNo);

	// Item 10 (Option A): Insurance policy dropdown + deductible lookup
	List<SelectivityBean> getInsurancePolicyList();
	Double getDeductibleByPolicyAndClaimType(String policyNumber, String claimType);

	// Manager approval routing (2026-05-08)
	List<SelectivityBean> getEmployeeList();
	LegalResultBean approveClaim(String claimCode, String remarks);
	LegalResultBean rejectClaim(String claimCode, String remarks);

}
