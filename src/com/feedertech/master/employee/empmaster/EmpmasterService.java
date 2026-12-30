package com.feedertech.master.employee.empmaster;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface EmpmasterService {

	List<EmpmasterBean> getEmpmasterList(int limit, int offset) throws Exception;

	public EmpmasterResultBean getCompany();

	public EmpmasterResultBean getDepartment();

	public EmpmasterResultBean getDesignation();

	public EmpmasterResultBean addEmpmaster(EmpmasterBean objEmpmasterBean) throws Exception;

	public boolean deleteEmpmaster(String empId) throws Exception;

	public boolean updateEmpmaster(EmpmasterBean objEmpmasterBean) throws Exception;

	public EmpmasterBean getempmasterValues(String empId) throws Exception;

	public List getEmployee();

	/**
	 * @param objEmpmasterBean
	 * @return
	 * @throws CustomException
	 */
	boolean updateUserProfile(EmpmasterBean objEmpmasterBean) throws CustomException;

	public EmpmasterResultBean updateUserPassword(EmpmasterBean objEmpmasterBean) throws CustomException;

	public void excellexport(EmpmasterResultBean objWholeData, String filepath, String fileNme);

	public void insertFiles(String empId, String fileName, String filePath);

	EmpmasterResultBean getSupportUsers() throws Exception;

	public List<Map<String, String>> getUploadedFiles(String empId) throws Exception;

}
