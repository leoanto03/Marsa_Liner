package com.feedertech.master.ownershipDocReg;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface ownershipDocRegService {

	ownershipDocRegBean update(ownershipDocRegBean bean, List<MultipartFile> fileList)throws Exception;

	ownershipDocRegBean getedit(String documentId)throws Exception ;

	boolean delete(String documentId)throws Exception;

	ownershipDocRegBean Save(ownershipDocRegBean bean, List<MultipartFile> fileList)throws Exception;

	List<ownershipDocRegBean> getList()throws Exception;

	boolean uploadSigned(String documentId, MultipartFile file)throws Exception;



}
