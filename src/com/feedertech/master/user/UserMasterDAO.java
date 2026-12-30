package com.feedertech.master.user;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;

import com.feedertech.common.util.CustomException;

public interface UserMasterDAO {

	/**
	 * @return
	 */
	List<ModuleMasterBean> getModuleMasterList();
	List<ModuleMasterBean> getModuleMasterFinanceList() throws Exception;

	/**
	 * @return
	 * @throws CustomException
	 */
	List<FormMasterBean> getFormMasterListAll(boolean isAgent) throws CustomException;
	
	List<FormMasterBean> getCustomerFormMasterListAll(boolean isAgent) throws CustomException;

	/**
	 * @param formCodeSet
	 * @param desgnCode
	 * @return
	 * @throws CustomException
	 */
	List<FormPropertyBean> getFormPropertyBeanListByDesgn(Set<String> formCodeSet, String desgnCode) throws CustomException;

	/**
	 * @param formCode
	 * @return
	 * @throws CustomException
	 */
	List<FormPropertyBean> getFormPropertyBeanListByFormCode(String formCode) throws CustomException;
	
	List<FormPropertyBean> getCustomerFormPropertyBeanListByFormCode(String formCode) throws CustomException;

	Map<String, FormPropertyBean> getFormPropertyBeanMapByFormCode(String formCode) throws CustomException;

	/**
	 * @param formCodeSet
	 * @param companyUserId
	 * @return
	 * @throws CustomException
	 */
	List<FormPropertyBean> getFormPropertyBeanListByCompanyUser(Set<String> formCodeSet, Integer companyUserId) throws CustomException;

	/**
	 * @param lFormPropertyId
	 * @param companyUserId
	 * @throws CustomException
	 */
	void insertFormPropertyBeanListByCompanyUser(List<Integer> lFormPropertyId, int companyUserId) throws CustomException;

	/**
	 * @param lFormPropertyId
	 * @param companyUserId
	 * @throws CustomException
	 */
	void deleteFormPropertyBeanListByCompanyUser(List<Integer> lFormPropertyId, int companyUserId) throws CustomException;

	/**
	 * @param lFormPropertyId
	 * @param desgnCode
	 */
	void insertFormPropertyBeanListDesgn(List<Integer> lFormPropertyId, String desgnCode);

	/**
	 * @param lFormPropertyId
	 * @param desgnCode
	 */
	void deleteFormPropertyBeanListDesgn(List<Integer> lFormPropertyId, String desgnCode);

	/**
	 * @param userId
	 * @return
	 * @throws CustomException
	 */
	List<String> getCompanyCodeList(String userId) throws CustomException;

	/**
	 * @return
	 * @throws CustomException
	 */
	List<DesignationMasterBean> getDesignationList() throws CustomException;

	/**
	 * @return
	 * @throws CustomException
	 */
	List<CompanyDetailsBean> getCompanyList() throws CustomException;

	/**
	 * @return
	 * @throws Exception
	 */
	List<UserMasterBean> getUserList() throws Exception;

	/**
	 * @param companyCode
	 * @param userId
	 * @return
	 * @throws CustomException
	 */
	int getCompanyUserId(String companyCode, String userId) throws CustomException;
	
	//All Company Rights
	
	int getAllCompanyUserId(String compCode, String userId) throws CustomException;

	/**
	 * @param companyCode
	 * @param userId
	 * @return
	 * @throws CustomException
	 */
	int insertCompanyUserId(String companyCode, String userId) throws CustomException;
	
	//All Company Rights
	
	int insertAllCompanyUserId(String companyCode, String userId) throws CustomException;

	/**
	 * @param username
	 * @return
	 * @throws CustomException
	 */
	UserDetail loadUserByUsername(String username) throws CustomException;

	/**
	 * @param companyUserId
	 * @return
	 */
	List<GrantedAuthority> loadPermissionsByUsername(int companyUserId, boolean isAgent);

	/**
	 * @return
	 * @throws CustomException
	 */
	List<PropertyMasterBean> getPropertyMasterBeanList() throws CustomException;

	/**
	 * @param userId
	 * @return
	 * @throws CustomException
	 */
	UserMasterBean getUser(String userId) throws CustomException;

	/**
	 * @param moduleCode
	 * @param desgnCode
	 * @return
	 * @throws CustomException
	 */
	List<FormMasterBean> getFormMasterListByDesgn(String moduleCode, String desgnCode) throws CustomException;

	/**
	 * @param fromCompUserId
	 * @param toCompUserId
	 * @throws CustomException
	 */
	void insertCompanyToCompany(int fromCompUserId, int toCompUserId) throws CustomException;
	
	//All Company Rights
	
	void insertAllCompanyToCompany(int fromCompUserId, int toCompUserId)  throws CustomException;

	/**
	 * @param userId
	 * @param companyCode
	 * @param moduleCode
	 * @return
	 * @throws CustomException
	 */
	List<FormMasterBean> getFormMasterListByCompanyUser(String userId, String companyCode, String moduleCode) throws CustomException;

	/**
	 * @param companyCode
	 * @return
	 * @throws Exception
	 */
	List<UserMasterBean> getUserList(String companyCode) throws Exception;

	/**
	 * @param userId
	 * @throws CustomException
	 */
	void deleteFormPropertyBeanListByUser(String userId) throws CustomException;
	
	// All Company Rights
	void allCompanydeleteFormPropertyBeanListByUser(String userId) throws CustomException;

	/**
	 * @param companyCode
	 * @param userId
	 * @param desgnCode
	 * @throws CustomException
	 */
	void insertFormPropertyBeanListDesgnNCompUser(String companyCode, String userId, String desgnCode) throws CustomException;

	/**
	 * @param moduleCode
	 * @param isParent
	 * @return
	 * @throws CustomException
	 */
	List<FormMasterBean> getFormMasterListByModuleCode(String moduleCode, String formCode, boolean isParent) throws CustomException;

	/**
	 * @return
	 * @throws CustomException
	 */
	Map<String, PropertyMasterBean> getPropertyMasterBeanMap() throws CustomException;

	/**
	 * @param desgnCode
	 * @return
	 * @throws CustomException
	 */
	List<Integer> getlFormPropIdByDesgn(String desgnCode) throws CustomException;

	/**
	 * @param companyUserId
	 * @return
	 * @throws CustomException
	 */
	List<Integer> getlFormPropIdByCompUser(int companyUserId) throws CustomException;
	
	List<Integer> getlFormPropIdByCustomerCompUser(int companyUserId) throws CustomException;

	/**
	 * @return
	 * @throws CustomException
	 */
	Map<String, String> getFormCodeUrlMap() throws CustomException;

	/**
	 * @param companyUserId
	 * @return
	 * @throws CustomException
	 */
	List<String> getlEnabledFormCode(int companyUserId) throws CustomException;

	List<UserMasterBean> getCompanyList(String formCode);
	
	List<UserMasterBean> getCompanyListVoyFlag(String formCode);


	Map<String, String> getAddUrlFormCodeMap() throws CustomException;
	
	Map<String, String> getCustAddUrlFormCodeMap() throws CustomException;

	List<String> getlFormCodeByCompUser(int companyUserId) throws CustomException;

	List<FormMasterBean> getFormMasterListByModuleCodeBase(String moduleCode, String formCode, boolean isParent) throws CustomException;

	/**
	 * @param companyCode
	 * @return
	 * @throws CustomException
	 */
	CompanyDetailsBean getCompanyDetailsBean(String companyCode) throws CustomException;

	/**
	 * @return
	 * @throws CustomException
	 */
	Map<String, String> getFormCodeNameMap() throws CustomException;

	/**
	 * @return
	 * @throws CustomException
	 */
	Map<String, String> getEmpIdNameMap() throws CustomException;

	void insertUserLogIp(UserDetail user,String actionType);
	
	public List<Map<String, Object>> getEmployeeIncompany(UserMasterBean obj);
	public List<Map<String, Object>> getEmployeeModule(String employee,String company) ;
	public List<Map<String, Object>> getEmployeeRights(String employee,String moduleId,String company);

	UserDetail loadCustomerByUsername(String username);

	int getCustomerCompanyUserId(String companyCode, String userId) throws CustomException;

	List<GrantedAuthority> loadPermissionsByCustomerUsername(int companyUserId, boolean agent);

	Map<String, String> getCustomerFormCodeUrlMap() throws CustomException;

	Integer getCount(String username);
	
	
	public List<Map<String, Object>> getAllCompanyCode(String fromUserId) throws CustomException;
	
	public String insertUserCout(String userId) throws CustomException;
	
	public int checkUserLoginCout(String userId)throws CustomException;
	
	void userRightsInsertionMail(Integer companyUserId, List<Integer> lFormPropertyId,
			List<Integer> lFormPropertyIdDelete, List<Integer> lFormPropertyIdInsert,String userId);
	Integer checkUserCount(String userId);
	
	public Object checkUserLogin(String userId);
	
	
	
	
	
	
 

}
