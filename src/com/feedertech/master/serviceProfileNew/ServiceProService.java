package com.feedertech.master.serviceProfileNew;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface ServiceProService {

	public List<ServiceProBean> getserviceList(int limit, int offset);

	public String uploadFile(MultipartFile file, String actionFlag) throws CustomException, IOException, Exception;

	public void SaveuploadFile(MultipartFile file, String path);

	public ServiceProBean getServiceProfileBySlNo(int slno);

	public ServiceProfileResultBean updateServiceProfile(ServiceProBean bean);

	public ServiceProfileResultBean insertServiceProfile(ServiceProBean serviceProBean);

	public ServiceProfileResultBean saveImageBlob(String sectorCode, String originalFilename, String extension,
			byte[] imageBlob, String filepath);

	public boolean deleteFile(ServiceProBean bean);

}
