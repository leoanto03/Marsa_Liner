package com.feedertech.reports.companyDocReg;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface companyDocRegService {



	public List<companyDocRegBean> getagencyAgreementlist();

	public companyDocRegBean agencyAgreementSave(companyDocRegBean bean, List<MultipartFile> fileList);

	public boolean delete(String agentAgreementId);

	public companyDocRegBean getedit(String agentAgreementId);

	public companyDocRegBean update(companyDocRegBean agencyAgreementBean, List<MultipartFile> fileList);

	


}
