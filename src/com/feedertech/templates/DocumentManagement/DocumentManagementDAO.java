package com.feedertech.templates.DocumentManagement;

import java.util.List;

public interface DocumentManagementDAO {
	
  	public DocumentManagementResultBean addNewFolder(String folderName,Integer parentCode,List<String> folderPath, String deptCode);
  	
  	public DocumentManagementResultBean addNewFolder(String protectedFolderName,String protectedPassword,Integer parentCode,List<String> folderPath);
  	
  	public DocumentManagementResultBean getUserDeptHead(String userId) throws Exception;

  	public DocumentManagementResultBean hasRightsToOpenFolder(Integer fileId);
  	
  	public DocumentManagementResultBean changeAccessModification(Integer fileId, String department);
  	
  	public DocumentManagementResultBean changeAccessModificationUserwise(Integer fileId, String userId, boolean editAccess, boolean viewAccess);
  	
    public DocumentManagementResultBean getFileList(Integer parentCode) throws Exception;
    
  	public DocumentManagementResultBean renameFile(String folderName,String oldName,Integer fileId,Integer parentCode, List<String> folderPath);

  	public DocumentManagementResultBean deleteFile(Integer fileId,boolean parent,String name,List<String> filePath);
  	
  	public DocumentManagementResultBean uploadFiles(DocumentManagementBean bean);
  	
    public DocumentManagementResultBean getFolderTheme() throws Exception;
    
   

    public DocumentManagementResultBean updateFolder(Integer updateFolder) throws Exception;

  	
  	public DocumentManagementResultBean resetPassword(String password,Integer fileId,String parentId);
  	

}
