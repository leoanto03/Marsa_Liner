package com.feedertech.master.user;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface UserMasterService {

	/**
	 * @return
	 * @throws Exception
	 */
	List<ModuleMasterBean> getModuleMasterList() throws Exception;

	List<ModuleMasterBean> getModuleMasterFinanceList() throws Exception;

	/**
	 * @param userId
	 * @param companyCode
	 * @param moduleCode
	 * @return
	 * @throws Exception
	 */
	List<FormMasterBean> getFormMasterListByCompanyUser(String userId, String companyCode, String moduleCode) throws Exception;

	/**
	 * @return
	 * @throws Exception
	 */
	List<PropertyMasterBean> getPropertyMasterBeanList() throws Exception;

	/**
	 * @param desgnCode
	 * @param moduleCode
	 * @return
	 * @throws Exception
	 */
	List<FormMasterBean> getFormMasterListByDesgn(String desgnCode, String moduleCode) throws Exception;

	/**
	 * @param companyUserId
	 * @return
	 * @throws Exception
	 */
	List<FormMasterBean> getFormMasterListAll(int companyUserId, boolean isAgent) throws Exception;

	/**
	 * @param lFormMasterBean
	 * @param userId
	 * @param companyCode
	 * @param moduleCode
	 * @return
	 * @throws Exception
	 */
	List<FormMasterBean> saveFormMasterListByCompanyUser(List<FormMasterBean> lFormMasterBean, String userId, String companyCode, String moduleCode)
			throws Exception;

	/**
	 * @param lFormMasterBean
	 * @param desgnCode
	 * @param moduleCode
	 * @return
	 * @throws Exception
	 */
	List<FormMasterBean> saveFormMasterListByDesgn(List<FormMasterBean> lFormMasterBean, String desgnCode, String moduleCode) throws Exception;

	/**
	 * @return
	 * @throws Exception
	 */
	List<UserMasterBean> getUserList() throws Exception;

	/**
	 * @return
	 * @throws Exception
	 */
	List<CompanyDetailsBean> getCompanyList() throws Exception;

	/**
	 * @return
	 * @throws Exception
	 */
	List<DesignationMasterBean> getDesignationList() throws Exception;

	/**
	 * @param fromCompId
	 * @param toCompId
	 * @param userId
	 * @return
	 * @throws Exception
	 */
	UserMasterBean insertCompanyToCompany(String fromCompId, String toCompId, String userId) throws Exception;

	/**
	 * @param fromUserId
	 * @param toUserId
	 * @return
	 * @throws CustomException
	 */
	boolean insertUserToUser(String fromUserId, String toUserId, String compMapped) throws CustomException;

	/**
	 * @param companyCode
	 * @return
	 * @throws Exception
	 */
	List<UserMasterBean> getUserList(String companyCode) throws Exception;

	public List<UserMasterBean> getCompanyList(String formCode);
	
	public List<UserMasterBean> getCompanyListVoyFlag(String formCode);


	public void excellexport(UserMasterBean objWholeData, String filepath, String fileNme);

	void insertUserLogIp(UserDetail user, String string);

	public void generateEmployeeCompany(UserMasterBean objWholeData, String exportFilesPath);

	List<FormMasterBean> getCustomertFormMasterListAll(int companyUserId, boolean agent) throws Exception;

	Integer getCount(String username);

	boolean insertAllCompanyToUser(String fromUserId, String toUserId, String compMapped) throws CustomException;

	public int checkUserLoginCout(String userId) throws CustomException;

	Integer checkUserCount(String userId);

	void checkUserLogin(String userId);

}
