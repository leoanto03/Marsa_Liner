package com.feedertech.templates.DocumentManagement;

public class DocumentManagementQueryUtil {
	
	public static final String GET_USER_ACCESS_DEPT_WISE = "select dda.access from department_document_access dda  left join employee_master em  on em.dept = dda.dept_code where dda.file_id = ? and em.emp_id = ?";
	
	public static final String GET_USER_ACCESS_USER_WISE = "select uda.access from document_management dm left join user_document_access uda ON uda.file_id = dm.file_id where dm.file_id = ? and uda.user_id = ?";
	
	public static final String GET_USER_EDIT_ACCESS_USER_WISE = "select uda.is_edit AS isEdit from document_management dm left join user_document_access uda ON uda.file_id = dm.file_id where dm.file_id = ? and uda.user_id = ? and uda.access = true";
	
	public static final String IF_USER_ACCESS_ALREADY_EXISTS = "select access from user_document_access where file_id = ? and user_id = ? ";
	
	public static final String INSERT_DOCUMENT_ACCESS = "insert into department_document_access(dept_code, file_id, access) values (?, ?, ?)";
	
	public static final String INSERT_DOCUMENT_ACCESS_USER_WISE = "insert into user_document_access(user_id, file_id, access,parent_file_id,is_edit) values (?, ?, ?, ?,?)";
	
	public static final String UPATE_DOCUMENT_ACCESS_USER_WISE = "update user_document_access set access = ? , is_edit = ? where file_id = ? and user_id = ? ";
	
	public static final String HAS_RIGHTS_TO_OPEN = "select is_accessible from document_management where file_id = ?";
	
	public static final String UPDATE_MODIFIED = "update document_management set modified_on = now(), modified_by = ? where file_id = ? returning parent_file_id";
	
	public static final String UPDATE_ACCESS = "Update document_management set is_accessible = true where file_id = ?  returning parent_file_id";
	
	public static final String GET_USER_DEPT_HEAD_ID = "select dept_head from department_master where dept_code = ?";
	
	public static final String GET_USER_DEPT_ID = "select dept from employee_master where emp_id = ?";

	
//	public static final String CREATE_FOLDER="insert into document_management (file_name,file_type,created_on,created_by,is_parent,parent_file_id,file_icon,modified_by,modified_on,file_path) values (?,'Folder',now(),?,true,?,?,?,now(),?)";
	
	public static final String CREATE_FOLDER = "insert into document_management " +
            "(file_name, file_type, created_on, created_by, is_parent, " +
            "parent_file_id, file_icon, modified_by, modified_on, file_path, is_accessible, dept_code) " +
            "values (?, 'Folder', now(), ?, true, ?, ?, ?, now(), ?, ?, ?) " +
            "RETURNING file_id";

	
	public static final String CREATE_PROTECTED_FOLDER="insert into document_management (file_name,password,protected,file_type,created_on,created_by,is_parent,parent_file_id,file_icon,modified_by,modified_on,file_path,dept_code) values (?,?,true,'Folder',now(),?,true,?,?,?,now(),?,'ALL')";

	public static final String GET_FOLDER_CNT="select count(*) from document_management where file_name =? and parent_file_id = ?";

//	public static final String GET_FILE_LIST = "SELECT dm.file_id AS fileId, dm.file_name AS fileName, dm.file_type AS file_type, TO_CHAR(dm.created_on, 'DD/MM/YYYY HH:MI') AS createdOn, TO_CHAR(dm.modified_on, 'DD/MM/YYYY HH:MI') AS modifiedOn, dm.created_by AS createdBy, em1.emp_name AS modifiedBy, dm.is_parent AS parent, dm.parent_file_id AS parentFileId, dm.file_size AS fileSize, dm.is_file AS file, dm.file_path AS filePath, (CASE WHEN dm.file_type = 'Folder' THEN (SELECT folder_path FROM folder_library WHERE set_default = TRUE) ELSE file_icon END) AS fileIcon, dm.protected AS protect, dm.password AS password, em.emp_name AS name FROM document_management dm LEFT JOIN employee_master em ON em.emp_id = dm.created_by LEFT JOIN employee_master em1 ON em1.emp_id = dm.modified_by LEFT JOIN user_document_access uda ON uda.file_id = dm.file_id ";

	public static final String GET_FILE_LIST = "SELECT DISTINCT  dm.file_id AS fileId, dm.file_name AS fileName,dm.dept_code AS dept, dm.file_type AS file_type,dm.created_on, TO_CHAR(dm.created_on, 'DD/MM/YYYY HH:MI') AS createdOn, TO_CHAR(dm.modified_on, 'DD/MM/YYYY HH:MI') AS modifiedOn, em.emp_name AS createdBy, em1.emp_name AS modifiedBy, dm.is_parent AS parent, dm.parent_file_id AS parentFileId, dm.file_size AS fileSize, dm.is_file AS file, dm.file_path AS filePath, (CASE WHEN dm.file_type = 'Folder' THEN (SELECT folder_path FROM folder_library WHERE set_default = TRUE) ELSE file_icon END) AS fileIcon, dm.protected AS protect, dm.password AS password, em.emp_name AS name FROM document_management dm LEFT JOIN employee_master em ON em.emp_id = dm.created_by LEFT JOIN employee_master em1 ON em1.emp_id = dm.modified_by LEFT JOIN user_document_access uda ON uda.file_id = dm.file_id ";
	
	public static final String GET_HEADER_FILE_LIST="select file_id as fileId, file_name as fileName,file_type as file_type,to_char(created_on,'DD/MM/YYY HH:MI') as createdOn,created_by as createdBy,is_parent as parent,parent_file_id as parentFileId,file_size as fileSize,is_file as file,file_path as filePath,(case when file_type = 'Folder' then (select folder_path from folder_library where set_default = true) " + 
			"else file_icon end) as fileIcon,protected as protect,password as password from document_management where file_id = ?";
	
	public static final String IS_FILE = "select is_file from document_management where file_id = ?";

	public static final String RENAME_FOLDER="Update document_management set file_name =?, modified_by = ?, modified_on = now() where file_id = ?";
	
	public static final String SELECT_PATH = "SELECT file_path from document_management where file_id = ?";
	
	public static final String DELETE_FILE="delete from  document_management where file_id = ? returning parent_file_id";
	
	public static final String UPLOAD_FILE="insert into document_management (file_name,file_size,file_type,created_on,created_by,is_parent,parent_file_id,is_file,file_path,file_icon,modified_by,modified_on,dept_code) values (?,?,?,now(),?,false,?,true,?,?,?,now(),'ALL')";

	public static final String GET_CHILD_CNT="select count(*) from document_management where parent_file_id = ?";

	public static final String GET_FOLDER_LIST="select id as fileId,folder_path as filePath,folder_name as fileName,set_default as setDefault from folder_library order by id";

	
	public static final String SET_FALSE="update folder_library set set_default=false";
	public static final String SET_DEFAULT_FILE="update folder_library set set_default=true where id = ?";

	
	public static final String SAVE_RESET_PWD="Update document_management set password =?, modified_on = now() where file_id = ? returning created_by";
}
