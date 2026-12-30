package com.feedertech.templates.DocumentManagement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class DocumentManagementServiceImpl implements DocumentManagementService{
	@Autowired
	DocumentManagementDAO documentManagementDAO;
	
	@Override
	public DocumentManagementResultBean addNewFolder(String folderName,Integer parentCode,List<String> path, String deptCode) {
		return documentManagementDAO.addNewFolder(folderName,parentCode,path,deptCode);
	}
	
	@Override
	public DocumentManagementResultBean addNewFolder(String protectedFolderName,String protectedPassword,Integer parentCode,List<String> path) {
		return documentManagementDAO.addNewFolder(protectedFolderName,protectedPassword,parentCode,path);
	}
	
	@Override
	public DocumentManagementResultBean getUserDeptHead(String userId) throws Exception {
		// TODO Auto-generated method stub
		return documentManagementDAO.getUserDeptHead(userId);
	}
	
	@Override
	public DocumentManagementResultBean hasRightsToOpenFolder(Integer fileId) {
		return documentManagementDAO.hasRightsToOpenFolder(fileId);
	}
	
	@Override
	public DocumentManagementResultBean changeAccessModification(Integer fileId, String department) {
		return documentManagementDAO.changeAccessModification(fileId, department);
	}
	
	@Override
	public DocumentManagementResultBean changeAccessModificationUserwise(Integer fileId, String userId, boolean editAccess, boolean viewAccess) {
		return documentManagementDAO.changeAccessModificationUserwise(fileId, userId, editAccess, viewAccess);
	}
	
	@Override
	public DocumentManagementResultBean getFileList(Integer parentCode) throws Exception {
		// TODO Auto-generated method stub
		return documentManagementDAO.getFileList(parentCode);
	}
	
	@Override
	public DocumentManagementResultBean renameFile(String folderName, String oldName, Integer fileId,Integer parentCode, List<String> folderPath) {
		return documentManagementDAO.renameFile(folderName,oldName,fileId,parentCode,folderPath);
	}
	
	@Override
	public DocumentManagementResultBean deleteFile(Integer fileId,boolean parent,String name,List<String> filePath) {
		return documentManagementDAO.deleteFile(fileId,parent, name, filePath);
	}
	
	@Override
	public DocumentManagementResultBean uploadFiles(DocumentManagementBean bean) {
		return documentManagementDAO.uploadFiles(bean);
	}
	
	@Override
	public DocumentManagementResultBean getFolderTheme() throws Exception {
		// TODO Auto-generated method stub
		return documentManagementDAO.getFolderTheme();
	}
	

	@Override
	public DocumentManagementResultBean updateFolder(Integer fileId) throws Exception {
		// TODO Auto-generated method stub
		return documentManagementDAO.updateFolder(fileId);
	}
	
	@Override
	public DocumentManagementResultBean resetPassword(String password,Integer fileId,String parentId) {
		return documentManagementDAO.resetPassword(password,fileId,parentId);
	}
	
}
