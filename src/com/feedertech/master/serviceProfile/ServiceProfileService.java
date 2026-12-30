package com.feedertech.master.serviceProfile;

import java.util.List;

public interface ServiceProfileService {

	List<ServiceProfileBean> getServiceMasterList(int limit, int offset) throws Exception;

	ServiceProfileResultBean getCompanyLocation();

	ServiceProfileResultBean getportforEdit(String sectorCode);

	ServiceProfileBean addServiceMaster(ServiceProfileResultBean objServiceMasterResultBean,String userId) throws Exception;

	ServiceProfileBean addServiceDetail(ServiceProfileResultBean objServiceMasterResultBean ) throws Exception;
	
	ServiceProfileBean updateServiceMaster(ServiceProfileResultBean objServiceMasterResultBean,String userId) throws Exception;

	ServiceProfileBean updateServiceMasterDetail(ServiceProfileResultBean objServiceMasterResultBean ) throws Exception;
	
	ServiceProfileResultBean editServiceMaster(String sectorCode) throws Exception;

	boolean deleteServiceMaster(String sectorCode) throws Exception;

	List getService() throws Exception;

	void excelExportSecProf(String filepath, String fileName, String imgPath );
}