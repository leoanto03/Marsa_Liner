package com.feedertech.master.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface ServiceMasterDAO {

	public List<ServiceMasterBean> getServiceMasterList() throws CustomException;

	public ServiceMasterResultBean getCompanyLocation();
	
	public ServiceMasterResultBean getportforEdit(String sectorCode);

	public ServiceMasterBean addServiceMaster(ServiceMasterResultBean objServiceMasterResultBean,String userId) throws CustomException, Exception;

	public ServiceMasterResultBean editServiceMaster(String sectorCode) throws CustomException, Exception;

	public ServiceMasterBean updateServiceMaster(ServiceMasterResultBean objServiceMasterResultBean,String userId) throws CustomException, Exception;

	public boolean deleteServiceMaster(String sectorCode) throws CustomException, Exception;

	public List getService() throws Exception;

	public String uploadFile(MultipartFile file, String sector);

	public List<ServiceMasterBean> getproformaSchedule();

	public boolean deleteproformaSchedule(String sectorCode);

	public ServiceMasterResultBean search(String id);

	public ServiceMasterBean getCalculationValues(String id);

	public String saveproformaSchedule(String id, String validfrom, String validtill, Integer versionNo);

	public boolean uploadfileNew(ServiceMasterBean bean, String sector, String id);

	public void insertFiles(String id, String filename, String path);

}