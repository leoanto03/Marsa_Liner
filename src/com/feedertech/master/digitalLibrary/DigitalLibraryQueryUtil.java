package com.feedertech.master.digitalLibrary;

public class DigitalLibraryQueryUtil {

	public static final String GET_TEMP_MENU = "select count(digital_library_id) from digital_library ";

	public static final String ADD_MENU = "INSERT INTO digital_library(folder_or_file_name, is_folder ) VALUES (?, ?)";

	public static final String GET_MENU = "select digital_library_id menuId,folder_or_file_name menuName, is_folder folder from digital_library where parent_folder is null and file_path is null and is_folder ='Y' order by digital_library_id";

	public static final String GET_SUB_MENU = "select digital_library_id subMenuId,folder_or_file_name subMenuName, is_folder folder,parent_folder menuId from digital_library where parent_folder is not null and file_path is null and is_folder ='Y' and parent_folder = ? order by digital_library_id";

	public static final String ADD_SUB_MENU = "INSERT INTO digital_library(parent_folder,folder_or_file_name, is_folder ) VALUES (?,?,?)";

	public static final String UPDATE_NAME = "UPDATE digital_library SET folder_or_file_name=? WHERE digital_library_id=?";

	public static final String DELETE_FOLDER = "Delete from digital_library where digital_library_id=?";

	public static final String GET_FOLDER_ID = "select COALESCE(digital_library_id,0) from digital_library where folder_or_file_name =? and parent_folder is null";

	public static final String CHECK_FOLDER_AVAIL = "select count(folder_or_file_name) count from digital_library where folder_or_file_name =?";

	public static final String GET_FOLDER_IDS = "select digital_library_id libId from digital_library where parent_folder=(select digital_library_id from digital_library where folder_or_file_name =? and parent_folder is null)";

	public static final String CHECK_SUB_FOLDER_AVAIL = "select count(digital_library_id) libId from digital_library where parent_folder=(select digital_library_id from digital_library where folder_or_file_name =? and parent_folder is null)";

	public static final String GET_COMPANIES = "select company_id,company_name from company order by company_id";

	public static final String GET_ID = "select digital_library_id from digital_library where folder_or_file_name =? and parent_folder is null";

	public static final String GET_BR_FOLDER_IDS = "select digital_library_id libId from digital_library where parent_folder in (select digital_library_id libId from digital_library where parent_folder = (select digital_library_id from digital_library where folder_or_file_name ='Other Transactions' and parent_folder is null))";

	public static final String UPLOAD_FILE = "INSERT INTO digital_library(folder_or_file_name,file_path, parent_folder,is_folder )VALUES (?, ?, ?, ?)";

	public static final String FILES_AVAIL = "select digital_library_id menuId,folder_or_file_name fileName,file_path filePath from digital_library where file_path is not null and is_folder ='N' and parent_folder = ? order by folder_or_file_name";

	public static final String CHECK_SUB_FOLDERS = "select count(digital_library_id) libId from digital_library where parent_folder=?";

	public static final String GET_FIN_YEARS = "select finyear_id,FINYEAR_SHORT_ID from FINYEAR_DEFN order by FINYEAR_ID desc";

	public static final String GET_CURR_FIN_YEARS = "select FINYEAR_ID from (select * from FINYEAR_DEFN order by FINYEAR_SHORT_ID desc ) fy where ROWNUM = 1";

	public static final String FILE_PATH_TO_SAVE = "select digital_library_id from digital_library where parent_folder = "
			+ " (select digital_library_id from digital_library where folder_or_file_name = ? and parent_folder = "
			+ " (select digital_library_id from digital_library where folder_or_file_name = ? and parent_folder = "
			+ " (select digital_library_id from digital_library where folder_or_file_name =? and parent_folder = "
			+ " (select digital_library_id from digital_library where folder_or_file_name =? and parent_folder is null)))) "
			+ " and folder_or_file_name = ?";

}
