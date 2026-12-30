package com.feedertech.reports.leaseDocReg;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface leaseDocRegService {

	List<leaseDocRegBean> getList()throws Exception;

	leaseDocRegBean Save(leaseDocRegBean bean, List<MultipartFile> fileList)throws Exception;

	boolean delete(String documentId)throws Exception;

	leaseDocRegBean getedit(String documentId)throws Exception;

	leaseDocRegBean update(leaseDocRegBean agencyAgreementBean, List<MultipartFile> fileList)throws Exception;



}
