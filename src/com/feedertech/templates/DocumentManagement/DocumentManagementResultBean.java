package com.feedertech.templates.DocumentManagement;

import java.util.List;


public class DocumentManagementResultBean {
	public List<DocumentManagementBean> fileList;
	public DocumentManagementBean headerFile;
	private boolean success;
	private String message;
	public List<DocumentManagementBean> folderLibraryList;
	public DocumentManagementBean feedBackDetails;
	public List<DocumentManagementBean> feedBackList;
	private boolean isManagement;
	
	private String userDeptHeadId;
	private String userDeptId;
	
	

	
	
	public String getUserDeptHeadId() {
		return userDeptHeadId;
	}
	public void setUserDeptHeadId(String userDeptHeadId) {
		this.userDeptHeadId = userDeptHeadId;
	}
	public String getUserDeptId() {
		return userDeptId;
	}
	public void setUserDeptId(String userDeptId) {
		this.userDeptId = userDeptId;
	}
	
	private boolean hasAccess;
	
	public boolean isHasAccess() {
		return hasAccess;
	}
	public void setHasAccess(boolean hasAccess) {
		this.hasAccess = hasAccess;
	}
	
	public boolean isManagement() {
		return isManagement;
	}
	public void setManagement(boolean isManagement) {
		this.isManagement = isManagement;
	}
	public DocumentManagementBean getFeedBackDetails() {
		return feedBackDetails;
	}
	public void setFeedBackDetails(DocumentManagementBean feedBackDetails) {
		this.feedBackDetails = feedBackDetails;
	}
	public List<DocumentManagementBean> getFeedBackList() {
		return feedBackList;
	}
	public void setFeedBackList(List<DocumentManagementBean> feedBackList) {
		this.feedBackList = feedBackList;
	}
	public List<DocumentManagementBean> getFolderLibraryList() {
		return folderLibraryList;
	}
	public void setFolderLibraryList(List<DocumentManagementBean> folderLibraryList) {
		this.folderLibraryList = folderLibraryList;
	}
	public DocumentManagementBean getHeaderFile() {
		return headerFile;
	}
	public void setHeaderFile(DocumentManagementBean headerFile) {
		this.headerFile = headerFile;
	}
	public List<DocumentManagementBean> getFileList() {
		return fileList;
	}
	public void setFileList(List<DocumentManagementBean> fileList) {
		this.fileList = fileList;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	
}
