package com.feedertech.reports.companyDocReg;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface companyDocRegDao {
	

	List<companyDocRegBean> getagencyAgreementlist();

	companyDocRegBean agencyAgreementSave(companyDocRegBean bean, List<MultipartFile> fileList);

	boolean delete(String agentAgreementId);

	companyDocRegBean getedit(String agentAgreementId);

	companyDocRegBean update(companyDocRegBean agencyAgreementBean, List<MultipartFile> fileList);




}
