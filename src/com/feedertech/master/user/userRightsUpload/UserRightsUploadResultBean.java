package com.feedertech.master.user.userRightsUpload;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class UserRightsUploadResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<UserRightsUploadBean> userList;
	private List<UserRightsUploadBean> companyList;
	private boolean success;
	private String message = "";
	private String errorMsg;
	private boolean value;
	private List<String> propertyCode;
	private List<String> formProperetyId;

	public List<String> getPropertyCode() {
		return propertyCode;
	}

	public void setPropertyCode(List<String> propertyCode) {
		this.propertyCode = propertyCode;
	}

	public List<String> getFormProperetyId() {
		return formProperetyId;
	}

	public void setFormProperetyId(List<String> formProperetyId) {
		this.formProperetyId = formProperetyId;
	}

	public boolean isValue() {
		return value;
	}

	public void setValue(boolean value) {
		this.value = value;
	}

	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	@Override
	public boolean isSuccess() {
		return success;
	}

	@Override
	public void setSuccess(boolean success) {
		this.success = success;
	}

	@Override
	public String getMessage() {
		return message;
	}

	@Override
	public void setMessage(String message) {
		this.message = message;
	}

	public List<UserRightsUploadBean> getUserList() {
		return userList;
	}

	public void setUserList(List<UserRightsUploadBean> userList) {
		this.userList = userList;
	}

	public List<UserRightsUploadBean> getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List<UserRightsUploadBean> companyList) {
		this.companyList = companyList;
	}

}
