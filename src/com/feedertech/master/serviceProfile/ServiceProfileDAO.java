package com.feedertech.master.serviceProfile;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface ServiceProfileDAO {

	public List<ServiceProfileBean> getServiceMasterList(int limit, int offset) throws CustomException;

	public ServiceProfileResultBean getCompanyLocation();
	
	public ServiceProfileResultBean getportforEdit(String sectorCode);

	public ServiceProfileBean addServiceMaster(ServiceProfileResultBean objServiceMasterResultBean,String userId) throws CustomException, Exception;

	public ServiceProfileBean addServiceDetail(ServiceProfileResultBean objServiceMasterResultBean ) throws CustomException, Exception;
	
	public ServiceProfileResultBean editServiceMaster(String sectorCode) throws CustomException, Exception;

	public ServiceProfileBean updateServiceMaster(ServiceProfileResultBean objServiceMasterResultBean,String userId) throws CustomException, Exception;

//	public ServiceProfileBean updateServiceMasterDetail(ServiceProfileResultBean objServiceMasterResultBean ) throws CustomException, Exception;
	
	public boolean deleteServiceMaster(String sectorCode) throws CustomException, Exception;

	public List getService() throws Exception;

	public List<ServiceProfileDetail> getServicePortReportList();
}