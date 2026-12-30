package com.feedertech.master.employee.empmaster;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface EmpmasterDAO {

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

	boolean insertUserToUser(String fromUserId, String toUserId) throws CustomException;

	int insertCompanyUserId(String companyCode, String userId) throws CustomException;

	int getCompanyUserId(String companyCode, String userId) throws CustomException;

	void insertCompanyToCompany(int fromCompUserId, int toCompUserId) throws CustomException;

	void insertFiles(String empId, String fileName, String filePath);

	public EmpmasterResultBean getSupportUsers() throws Exception;

	public List<Map<String, String>> getUploadedFiles(String empId) throws Exception;

}