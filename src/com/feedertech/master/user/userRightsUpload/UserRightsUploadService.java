package com.feedertech.master.user.userRightsUpload;

import org.springframework.web.multipart.MultipartFile;

public interface UserRightsUploadService {

	public UserRightsUploadResultBean getUserCompanyList();

	public UserRightsUploadResultBean getUploadFile(MultipartFile file, String user, String company);

	public boolean checkPropertyRights(MultipartFile file, String user, String company);

}
