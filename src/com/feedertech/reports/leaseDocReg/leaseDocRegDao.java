package com.feedertech.reports.leaseDocReg;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface leaseDocRegDao {

	List<leaseDocRegBean> getList()throws Exception;

	leaseDocRegBean Save(leaseDocRegBean bean, List<MultipartFile> fileList);

	boolean delete(String documentId)throws Exception;

	leaseDocRegBean getedit(String documentId)throws Exception;

	leaseDocRegBean update(leaseDocRegBean agencyAgreementBean, List<MultipartFile> fileList)throws Exception;



}
