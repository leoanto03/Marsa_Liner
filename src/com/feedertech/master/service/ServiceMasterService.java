package com.feedertech.master.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface ServiceMasterService {

	List<ServiceMasterBean> getServiceMasterList() throws Exception;

	ServiceMasterResultBean getCompanyLocation();

	ServiceMasterResultBean getportforEdit(String sectorCode);

	ServiceMasterBean addServiceMaster(ServiceMasterResultBean objServiceMasterResultBean,String userId) throws Exception;

	ServiceMasterBean updateServiceMaster(ServiceMasterResultBean objServiceMasterResultBean,String userId) throws Exception;

	ServiceMasterResultBean editServiceMaster(String sectorCode) throws Exception;

	boolean deleteServiceMaster(String sectorCode) throws Exception;

	List getService() throws Exception;

	String uploadFile(MultipartFile file, String sector);

	List<ServiceMasterBean> getproformaSchedule();

	boolean deleteproformaSchedule(String id);

	boolean exportExcel(String exportFilesPath, String id);

	String saveproformaSchedule(String id, String validfrom, String validtill, Integer versionNo);

	boolean uploadfileNew(ServiceMasterBean objSurveyorNotificationBean, String sector, String id);

	public void insertFiles(String id, String fileName, String filepath);

}