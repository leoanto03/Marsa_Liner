package com.feedertech.templates.DocumentManagement;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;

import java.nio.file.*;
import java.io.File;
import java.io.IOException;

@Repository
public class DocumentManagementDAOImpl implements DocumentManagementDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public DocumentManagementResultBean addNewFolder(String folderName, Integer parentCode,List<String> folderPath, String deptCode) {
		// TODO Auto-generated method stub
		DocumentManagementResultBean bean = new DocumentManagementResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		System.out.println("Department Code is :"+ deptCode);
		
		try {
			
			boolean isAccessible = true;
			
			if(deptCode.equals("ALL")) {
				isAccessible = false;
			}
			if(deptCode.equals("MY")) {
				deptCode = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_USER_DEPT_ID, new Object[] { userDetails.getUserId() }, String.class);
			}
			
			
			Integer FolderCnt = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_FOLDER_CNT,
					new Object[] { folderName, parentCode }, Integer.class);
			if (FolderCnt == 0) {
				
				String dirPath = "/";
				for (String i : folderPath) {
				    dirPath += i + "/";
				}

				dirPath += folderName + "/";

				String fullPath = ConfigurationProps.documentaryFilesPath + dirPath;
	
				Integer fileId = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.CREATE_FOLDER, 
                        new Object[] { folderName, userDetails.getUserId(), 
                                       parentCode, "img/dm/folder.png", 
                                       userDetails.getUserId(), fullPath, isAccessible, deptCode }, 
                        Integer.class);

				
				System.out.println("File Id is :" + fileId);
				
				if(isAccessible) {
					jdbcTemplate.update(DocumentManagementQueryUtil.INSERT_DOCUMENT_ACCESS, deptCode, fileId, true);
				}
				


				File folder = new File(fullPath);

				if (folder.mkdirs()) {
				    System.out.println("Folder created successfully at " + fullPath);
				} else {
				    System.err.println("An error occurred or the folder already exists.");
				}

				// for if changes made in any folder this function will change the modified date of their parent folder 
				UpdateModify(parentCode, userDetails.getUserId());
				
				bean.setSuccess(true);
				bean.setMessage("Folder Added Successfully");
			} else {
				bean.setSuccess(false);
				bean.setMessage("Folder Name Already Exist");
			}

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			bean.setMessage("Error While Add Folder :" + e.getMessage());
		}

		return bean;
	}
	
	
	@Override
	public DocumentManagementResultBean addNewFolder(String protectedFolderName,String protectedPassword, Integer parentCode,List<String> folderPath) {
		// TODO Auto-generated method stub
		DocumentManagementResultBean bean = new DocumentManagementResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		

		try {
			Integer FolderCnt = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_FOLDER_CNT,new Object[] { protectedFolderName, parentCode }, Integer.class);
			if (FolderCnt == 0) {
				
				String dirPath = "/";
				for (String i : folderPath) {
				    dirPath += i + "/";
				}

				
				dirPath += protectedFolderName + "/"; 

				String fullPath = ConfigurationProps.documentaryFilesPath + dirPath;
				
				jdbcTemplate.update(DocumentManagementQueryUtil.CREATE_PROTECTED_FOLDER, protectedFolderName,protectedPassword, userDetails.getUserId(),parentCode, "img/dm/folder.png",userDetails.getUserId(),fullPath);
				
				

				File folder = new File(fullPath);


				if (folder.mkdirs()) {
				    System.out.println("Folder created successfully at " + fullPath);
				} else {
				    System.err.println("An error occurred or the folder already exists.");
				}


				// end
				
				// for if changes made in any folder this function will change the modified date of their parent folder 
				UpdateModify(parentCode, userDetails.getUserId());
				
				bean.setSuccess(true);
				bean.setMessage("Folder Added Successfully");
			} else {
				bean.setSuccess(false);
				bean.setMessage("Folder Name Already Exist");
			}

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			bean.setMessage("Error While Add Folder :" + e.getMessage());
		}

		return bean;
	}
	
	
	@Override
	public DocumentManagementResultBean getUserDeptHead(String userId) throws Exception {
		DocumentManagementResultBean bean = new DocumentManagementResultBean();
		
		try {
			System.out.println("DEPARTMENT ID");
			
			String deptId = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_USER_DEPT_ID, new Object[] { userId }, String.class);
			
			String deptHeadId = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_USER_DEPT_HEAD_ID,
					new Object[] { deptId }, String.class);
//			userDeptHeadId
//			userDeptId
			
			
			bean.setUserDeptId(deptId);
			bean.setUserDeptHeadId(deptHeadId);

			bean.setSuccess(true);
			bean.setMessage("DepartmentId Fetched successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			bean.setSuccess(false);
			bean.setMessage("Error in Fetch :" + e.getMessage());
		}
		return bean;
	}

	
	
	@Override
	public DocumentManagementResultBean hasRightsToOpenFolder(Integer fileId) {
		// TODO Auto-generated method stub
		DocumentManagementResultBean bean = new DocumentManagementResultBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			Boolean isAccesible = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.HAS_RIGHTS_TO_OPEN,
					new Object[] { fileId}, Boolean.class);
			
			if(isAccesible) {
				// write the logic for document_management_access table here
					Boolean DEPT_ID = null;
	
					try {
						DEPT_ID = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_USER_ACCESS_DEPT_WISE, new Object[] {fileId, userDetails.getUserId()}, Boolean.class);
					} 
					catch (EmptyResultDataAccessException e) {
						DEPT_ID = false;  
					}
				
				
//					Boolean DEPT_ID = jdbcTemplate.queryForObject(
//						    DocumentManagementQueryUtil.GET_USER_ACCESS_DEPT_WISE, 
//						    new Object[] {fileId,userDetails.getUserId()}, 
//						    Boolean.class
//						);
					
					Boolean USER_ID = null;
					try {
						// for get user view access user wise
//						USER_ID = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_USER_ACCESS_USER_WISE, new Object[] {fileId,userDetails.getUserId()}, Boolean.class);
						
						// for user edit access user wise
						USER_ID = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_USER_EDIT_ACCESS_USER_WISE, new Object[] {fileId,userDetails.getUserId()}, Boolean.class);
					}
					catch (EmptyResultDataAccessException e) {
						USER_ID = false;  
					}
					
				

				bean.setHasAccess(DEPT_ID || USER_ID);
				bean.setSuccess(true);
				bean.setMessage("You don't have access to Open this Folder");
				
			}
			else {
				System.out.println("You can Access this Folder");
				bean.setHasAccess(true);
				bean.setSuccess(true);
				bean.setMessage("You can Access this Folder");
			}
			
			
			
			
		} catch (DataAccessException e) {
			bean.setHasAccess(false);
			bean.setSuccess(false);
			bean.setMessage("Error While Open Folder :" + e.getMessage());
		}

		return bean;
	}
	
	@Override
	public DocumentManagementResultBean changeAccessModification(Integer fileId, String department) {
		// TODO Auto-generated method stub
		DocumentManagementResultBean bean = new DocumentManagementResultBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			if(department != null && department != "" && department != "null" && !department.equals("")) {
				
				
				jdbcTemplate.update(DocumentManagementQueryUtil.UPDATE_ACCESS, fileId);
				
				jdbcTemplate.update(DocumentManagementQueryUtil.INSERT_DOCUMENT_ACCESS, department, fileId, true);
				
				
				
				
				System.out.println("Access Changed Successfully");

				
				bean.setSuccess(true);
				bean.setMessage("Access Changed Successfully");
				
			}
			
			
			
			
			
		} catch (DataAccessException e) {
			bean.setHasAccess(false);
			bean.setSuccess(false);
			bean.setMessage("Error While Changing Access Modification :" + e.getMessage());
		}

		return bean;
	}
	
	
	@Override
	public DocumentManagementResultBean changeAccessModificationUserwise(Integer fileId, String userId, boolean editAccess, boolean viewAccess) {
		// TODO Auto-generated method stub
		DocumentManagementResultBean bean = new DocumentManagementResultBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			if(userId != null && userId != "" && userId != "null" && !userId.equals("")) {
				
				
				Integer parentId = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.UPDATE_ACCESS, new Object[] { fileId }, Integer.class);
				Boolean alreadyExists = null;
				try {
					alreadyExists = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.IF_USER_ACCESS_ALREADY_EXISTS, new Object[] { fileId, userId}, Boolean.class);
					
					if(alreadyExists) {
						jdbcTemplate.update(DocumentManagementQueryUtil.UPATE_DOCUMENT_ACCESS_USER_WISE, viewAccess, editAccess,fileId, userId);
						System.out.println("Access Changed Successfully");
						bean.setSuccess(true);
						bean.setMessage("Access Changed Successfully");
						
					}
					else {
						jdbcTemplate.update(DocumentManagementQueryUtil.UPATE_DOCUMENT_ACCESS_USER_WISE, viewAccess, editAccess,fileId, userId);
						System.out.println("Access Changed Successfully");
						bean.setSuccess(true);
						bean.setMessage("Access Changed Successfully");
					}
				}
				catch (EmptyResultDataAccessException e) {
					jdbcTemplate.update(DocumentManagementQueryUtil.INSERT_DOCUMENT_ACCESS_USER_WISE, userId, fileId, viewAccess, parentId, editAccess);
					
					System.out.println("Access Changed Successfully");
					bean.setSuccess(true);
					bean.setMessage("Access Changed Successfully");
				}

//				jdbcTemplate.update(DocumentManagementQueryUtil.INSERT_DOCUMENT_ACCESS_USER_WISE, userId, fileId, true, parentId);
				
				
				
				
				
				
			}
			else {
				bean.setHasAccess(false);
				bean.setSuccess(false);
				bean.setMessage("Please Select One User");
			}
			
			
			
			
			
		} catch (DataAccessException e) {
			bean.setHasAccess(false);
			bean.setSuccess(false);
			bean.setMessage("Error While Changing Access Modification :" + e.getMessage());
		}

		return bean;
	}
	
	private void UpdateModify(int parentCode, String userId) {
		if(parentCode != 0) {
			while(parentCode != 0) {
				parentCode = jdbcTemplate.queryForObject(
					    DocumentManagementQueryUtil.UPDATE_MODIFIED, 
					    new Object[] {userId, parentCode}, 
					    Integer.class
					);
				
				
			}
		}
	}

	@Override
	public DocumentManagementResultBean getFileList(Integer parentCode) throws Exception {
		DocumentManagementResultBean bean = new DocumentManagementResultBean();
		List<DocumentManagementBean> fileList = new ArrayList<>();
		DocumentManagementBean headerFile = new DocumentManagementBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		Boolean isSuccess = false;
		try {
			
			if (parentCode > 0) {
				headerFile = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_HEADER_FILE_LIST,
						new Object[] { parentCode },
						new BeanPropertyRowMapper<>(DocumentManagementBean.class));
			}
			
			String deptId = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_USER_DEPT_ID,
					new Object[] { userDetails.getUserId() }, String.class);
			
			
			String whereCode = " AND uda.parent_file_id = " + parentCode + " where dm.parent_file_id = " + parentCode;

			if(!(userDetails.getUserId().equals("M001"))) {
				whereCode += " and (dept_code = '"+ deptId +"' OR dept_code = 'ALL') OR (uda.user_id = '"+ userDetails.getUserId() +"' AND uda.access = true )";
			}
			
//			String orderBy = " ORDER BY created_on DESC";
			String orderBy = " ORDER BY dm.created_on ASC ";
			
			String query = DocumentManagementQueryUtil.GET_FILE_LIST + whereCode + orderBy;
					
			fileList = jdbcTemplate.query(query,
					new BeanPropertyRowMapper<>(DocumentManagementBean.class));
			bean.setFileList(fileList);
			bean.setHeaderFile(headerFile);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in save :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public DocumentManagementResultBean renameFile(String folderName,String oldName, Integer fileId, Integer parentCode, List<String> folderPath) {
		// TODO Auto-generated method stub
		DocumentManagementResultBean bean = new DocumentManagementResultBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		boolean isFile = false;

		try {
			isFile = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.IS_FILE,
					new Object[] { fileId }, Boolean.class);
			
			String fileType = isFile ? "File" : "Folder";

			Integer FolderCnt = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_FOLDER_CNT,
					new Object[] { folderName, parentCode }, Integer.class);
			if (FolderCnt == 0) {
				jdbcTemplate.update(DocumentManagementQueryUtil.RENAME_FOLDER, folderName, userDetails.getUserId(), fileId);
				
				String dirPath = "/";
				for (String i : folderPath) {
				    dirPath += i + "/";
				}

				

				
				String fullPath = ConfigurationProps.documentaryFilesPath + dirPath;
				
				
				
		        File oldFile = new File(fullPath + "/" + oldName);

		        
		        File newFile = new File(fullPath + "/" + folderName);

		        
		        if (oldFile.renameTo(newFile)) {
		            System.out.println("File or folder renamed successfully.");
		        } else {
		            System.err.println("Failed to rename the file or folder.");
		        }
				
				
				// for if changes made in any folder this function will change the modified date of their parent folder 
				UpdateModify(parentCode, userDetails.getUserId());
				
				bean.setSuccess(true);
				bean.setMessage(fileType + " Renamed Successfully");
			} else {
				bean.setSuccess(false);
				bean.setMessage(fileType + " Name Already Exist");
			}

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			bean.setMessage("Error While Renamed :" + e.getMessage());
		}

		return bean;
	}

	@Override
	public DocumentManagementResultBean deleteFile(Integer fileId, boolean parent,String name,List<String> filePath) {
		// TODO Auto-generated method stub
		DocumentManagementResultBean bean = new DocumentManagementResultBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		

		try {
			
		
	        
			if (parent == false) {
					
				String file_Path = null;
				try {
					file_Path = jdbcTemplate.queryForObject(
				        DocumentManagementQueryUtil.SELECT_PATH,
				        new Object[] { fileId },
				        String.class
				    );
				} catch (EmptyResultDataAccessException e) {
					bean.setSuccess(false);
					bean.setMessage("Error While Delete File :" + e.getMessage());
				}


				Integer parentCode = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.DELETE_FILE,
						new Object[] { fileId }, Integer.class);
				
				file_Path = file_Path.replace("docLibPath", "");
				
				try
			    { 
					 String path = ConfigurationProps.documentaryFilesPath + file_Path;
					 
					 if (path.startsWith("/")) {
						 path = path.substring(1);
				     }
					 
			         Files.deleteIfExists(Paths.get(path)); 
			            
			            
			            
		        } 
		        catch(NoSuchFileException e) 
		        { 
		            System.out.println("No such file/directory exists"); 
		        } 
		        catch(DirectoryNotEmptyException e) 
		        { 
		            System.out.println("Directory is not empty."); 
		        } 
		        catch(IOException e) 
		        { 
		            System.out.println("Invalid permissions."); 
		        } 
			          
			        System.out.println("Deletion successful."); 
				
				// for if changes made in any folder this function will change the modified date of their parent folder 
				UpdateModify(parentCode, userDetails.getUserId());
				
				bean.setSuccess(true);
				bean.setMessage("File Deleted Successfully");
			} else {
				Integer childCnt = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_CHILD_CNT,
						new Object[] { fileId }, Integer.class);
				if (childCnt == 0) {
//					jdbcTemplate.update(DocumentManagementQueryUtil.DELETE_FILE, fileId);
					Integer parentCode = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.DELETE_FILE,
							new Object[] { fileId }, Integer.class);
		
					
					StringBuilder dirPathBuilder = new StringBuilder();
			        dirPathBuilder.append(File.separator);

			        for (String part : filePath) {
			            dirPathBuilder.append(part).append(File.separator);
			        }

			        dirPathBuilder.append(name);
			        
			        String localPath = ConfigurationProps.documentaryFilesPath;
			        
			        if (localPath.startsWith("/")) {
			            localPath = localPath.substring(1);
			        }
			        
			        
			        localPath = localPath.replace("/", "\\");
			         
			        Path folderPath = Paths.get(localPath + dirPathBuilder.toString());

			        try {
			            deleteFolderRecursively(folderPath);
			            System.out.println("Folder deleted successfully.");
			        } catch (Exception e) {
			            e.printStackTrace();
			        }


					// for if changes made in any folder this function will change the modified date of their parent folder 
					UpdateModify(parentCode, userDetails.getUserId());
					
					bean.setSuccess(true);
					bean.setMessage("Folder Deleted Successfully");
				} else {
					bean.setSuccess(false);
					bean.setMessage("Please delete files before deleting the parent folder");
				}
			}

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			bean.setMessage("Error While Delete Folder :" + e.getMessage());
		}

		return bean;
	}
	
	public static void deleteFolderRecursively(Path folderPath) throws Exception {
        // If the folder exists
        if (Files.exists(folderPath)) {
            // Recursively delete files and subfolders
            Files.walk(folderPath)
                 .sorted((path1, path2) -> path2.compareTo(path1)) // Sort in reverse order to delete subfolders before their parents
                 .forEach(path -> {
                     try {
                         Files.delete(path);
                     } catch (Exception e) {
                         e.printStackTrace();
                     }
                 });
        } else {
            System.out.println("Folder does not exist.");
        }
    }

	@Override
	public DocumentManagementResultBean uploadFiles(DocumentManagementBean bean) {
		// TODO Auto-generated method stub
		DocumentManagementResultBean resultbean = new DocumentManagementResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		System.out.println(bean.getFileSize());
		System.out.println(bean.getFileSize());
		
//		String numericPart = bean.getFileSize().replaceAll("[^0-9.]", "");
//		double fileSize = Double.parseDouble(numericPart);
//		if(fileSize > 29.5) {
//			resultbean.setSuccess(false);
//			resultbean.setMessage("File Size Exceeds Above 28 MB");
//			return resultbean;
//		}
		
		String fileSizeStr = bean.getFileSize().replaceAll("[^0-9.KBMB]", ""); // Keep KB/MB
		String numericPart = fileSizeStr.replaceAll("[^0-9.]", ""); // Extract number
		double fileSize = Double.parseDouble(numericPart);

		boolean isMB = fileSizeStr.toUpperCase().contains("MB");
		boolean isKB = fileSizeStr.toUpperCase().contains("KB");
		boolean isGB = fileSizeStr.toUpperCase().contains("GB");

		// Convert KB to MB (1 KB = 0.001 MB)
		if (isKB) {
		    fileSize = fileSize / 1024; // Convert KB to MB
		}

		if (fileSize > 29.5 || isGB) {
		    resultbean.setSuccess(false);
		    resultbean.setMessage("Please Insert a File Size below 28 MB");
		    return resultbean;
		}



		try {
			Integer FolderCnt = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_FOLDER_CNT,
					new Object[] { bean.getFileName(), bean.getParentFileId() }, Integer.class);
			if (FolderCnt == 0) {
				jdbcTemplate.update(DocumentManagementQueryUtil.UPLOAD_FILE, bean.getFileName(), bean.getFileSize(),
						bean.getFile_type(), userDetails.getUserId(), bean.getParentFileId(), bean.getFilePath(),
						bean.getFileIcon(), userDetails.getUserId());
				
				// for if changes made in any folder this function will change the modified date of their parent folder 
				UpdateModify(bean.getParentFileId(), userDetails.getUserId());
				
				resultbean.setSuccess(true);
				resultbean.setMessage("File Uploaded Successfully");

			} else {
				resultbean.setSuccess(false);
				resultbean.setMessage("File Name Already Exist");
			}

		} catch (DataAccessException e) {
			resultbean.setSuccess(false);
			resultbean.setMessage("Error While Upload File :" + e.getMessage());
		}

		return resultbean;
	}

	@Override
	public DocumentManagementResultBean getFolderTheme() throws Exception {
		DocumentManagementResultBean bean = new DocumentManagementResultBean();
		List<DocumentManagementBean> fileList = new ArrayList<>();

		Boolean isSuccess = false;
		try {
			
			fileList = jdbcTemplate.query(DocumentManagementQueryUtil.GET_FOLDER_LIST,
					new BeanPropertyRowMapper<>(DocumentManagementBean.class));
			bean.setFolderLibraryList(fileList);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in save :" + e.getMessage());
		}
		return bean;
	}

	

	@Override
	public DocumentManagementResultBean updateFolder(Integer fileId) throws Exception {
		DocumentManagementResultBean bean = new DocumentManagementResultBean();
		Boolean isSuccess = false;
		try {
			
			jdbcTemplate.update(DocumentManagementQueryUtil.SET_FALSE);

			jdbcTemplate.update(DocumentManagementQueryUtil.SET_DEFAULT_FILE, fileId);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Folder Icon Changed Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in update :" + e.getMessage());
		}
		return bean;
	}

	
	@Override
	public DocumentManagementResultBean resetPassword(String password,Integer fileId,String parentId) {
		// TODO Auto-generated method stub
		DocumentManagementResultBean bean = new DocumentManagementResultBean();

		try {
							
				String UserId = jdbcTemplate.queryForObject(
					    DocumentManagementQueryUtil.SAVE_RESET_PWD, 
					    new Object[] {password,fileId}, 
					    String.class
					);
				
				// for if changes made in any folder this function will change the modified date of their parent folder 
				UpdateModify(Integer.parseInt(parentId), UserId);
				
				bean.setSuccess(true);
				bean.setMessage("Password Reset Successful");
			

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			
		}

		return bean;
	}
}
