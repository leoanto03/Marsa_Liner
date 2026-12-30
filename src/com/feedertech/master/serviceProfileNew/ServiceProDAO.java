package com.feedertech.master.serviceProfileNew;

import java.util.List;

public interface ServiceProDAO {

	public List<ServiceProBean> serviceList(int limit, int offset);

	public ServiceProfileResultBean insertServiceProfile(ServiceProBean bean);

	public void saveServiceProfiles(List<ServiceProBean> serviceList);

	public String getServiceProfileExists(List<ServiceProBean> serviceList);

	public String updateServiceProfiles(List<ServiceProBean> serviceList);

	public String checkAndInsertProfiles(List<ServiceProBean> profileList);

	public String updateProfiles(List<ServiceProBean> profileList);

	public ServiceProBean getServiceProfileBySlNo(int slno);

	public ServiceProfileResultBean updateServiceProfile(ServiceProBean bean);

	public ServiceProfileResultBean saveImageBlob(String sectorCode, String originalFilename, String extension,
			byte[] imageBlob, String filepath);

	public byte[] fetchImageBlob(String sectorCode);

	public boolean deleteFile(ServiceProBean bean);

}
