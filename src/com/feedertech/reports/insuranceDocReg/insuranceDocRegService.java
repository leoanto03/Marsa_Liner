package com.feedertech.reports.insuranceDocReg;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;

public interface insuranceDocRegService {

	List<insuranceDocRegBean> getList()throws Exception;

	insuranceDocRegBean Save(insuranceDocRegBean bean, List<MultipartFile> fileList)throws Exception;

	boolean delete(String documentId)throws Exception;

	insuranceDocRegBean getedit(String documentId)throws Exception;

	insuranceDocRegBean update(insuranceDocRegBean agencyAgreementBean, List<MultipartFile> fileList)throws Exception;

	// 2026-05-22 (UAT review): dropdowns for the merged deductible-detail grid
	List<SelectivityBean> getRiskTypeDropDown();
	List<SelectivityBean> getRiskReferenceDropDown();
	List<SelectivityBean> getClaimTypeDropDown();

}
