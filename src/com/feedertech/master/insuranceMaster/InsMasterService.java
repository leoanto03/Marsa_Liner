package com.feedertech.master.insuranceMaster;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;

public interface InsMasterService {

	List<InsMasterBean> getList()throws Exception;

	InsMasterBean Save(InsMasterBean bean, List<MultipartFile> fileList)throws Exception;

	boolean delete(String documentId)throws Exception;

	InsMasterBean getedit(String documentId)throws Exception;

	InsMasterBean update(InsMasterBean agencyAgreementBean, List<MultipartFile> fileList)throws Exception;

	List<SelectivityBean> getRiskTypeDropDown() throws Exception;

	List<SelectivityBean> getRiskReferenceDropDown() throws Exception;



}
