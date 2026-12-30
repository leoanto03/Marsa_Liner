package com.feedertech.master.user.userRightsUpload;

import java.util.List;

public interface UserRightsUploadDAO {

	public UserRightsUploadResultBean getUserCompanyList();

	public UserRightsUploadResultBean getformCode(String formName);

	public UserRightsUploadResultBean insertintoTable(List<Integer> uploadBeanList, int companyUserId);

	public boolean getformCodeCheck(List<String> formNames, String company, String user);

}
