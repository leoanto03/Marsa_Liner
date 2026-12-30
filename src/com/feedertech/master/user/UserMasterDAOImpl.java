package com.feedertech.master.user;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRate.BunkerRateBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.CompanyDetails.CompanyDetailsMsgUtil;

@Repository
public class UserMasterDAOImpl implements UserMasterDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(UserMasterDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public Map<String, String> getFormCodeUrlMap() throws CustomException {
		Map<String, String> formCodeUrlMap = new HashMap<>();
		try {
			List<Map<String, Object>> list = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_CODE_URL);
			for (Map<String, Object> row : list) {
				if (row.get("form_code") != null && row.get("form_list_page_url") != null) {
					String url = row.get("form_list_page_url").toString();
					String form_code = row.get("form_code").toString();
					formCodeUrlMap.put(url, form_code);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getFormCodeUrlMap", e);
		}
		return formCodeUrlMap;
	}
	
	@Override
	public Map<String, String> getCustomerFormCodeUrlMap() throws CustomException {
		Map<String, String> formCodeUrlMap = new HashMap<>();
		try {
			List<Map<String, Object>> list = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_CUSTOMER_FORM_CODE_URL);
			for (Map<String, Object> row : list) {
				if (row.get("form_code") != null && row.get("form_list_page_url") != null) {
					String url = row.get("form_list_page_url").toString();
					String form_code = row.get("form_code").toString();
					formCodeUrlMap.put(url, form_code);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getFormCodeUrlMap", e);
		}
		return formCodeUrlMap;
	}

	@Override
	public Map<String, String> getAddUrlFormCodeMap() throws CustomException {
		Map<String, String> formCodeUrlMap = new HashMap<>();
		try {
			List<Map<String, Object>> list = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_ADD_FORM_CODE_URL);
			for (Map<String, Object> row : list) {
				if (row.get("form_code") != null && row.get("form_add_page_url") != null) {
					String url = row.get("form_add_page_url").toString();
					String form_code = row.get("form_code").toString();
					formCodeUrlMap.put(url, form_code);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAddUrlFormCodeMap", e);
		}
		return formCodeUrlMap;
	}
	
	@Override
	public Map<String, String> getCustAddUrlFormCodeMap() throws CustomException {
		Map<String, String> formCodeUrlMap = new HashMap<>();
		try {
			List<Map<String, Object>> list = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_ADD_FORM_CODE_URL);
			for (Map<String, Object> row : list) {
				if (row.get("form_code") != null && row.get("form_add_page_url") != null) {
					String url = row.get("form_add_page_url").toString();
					String form_code = row.get("form_code").toString();
					formCodeUrlMap.put(url, form_code);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAddUrlFormCodeMap", e);
		}
		return formCodeUrlMap;
	}

	@Override
	public List<ModuleMasterBean> getModuleMasterList() {
		List<ModuleMasterBean> lModuleMasterBean = new ArrayList<>();
		try {
			lModuleMasterBean = jdbcTemplate.query(UserMasterQueryUtil.GET_MODULE_MASTER_LIST, new BeanPropertyRowMapper<>(
					ModuleMasterBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lModuleMasterBean;
	}

	@Override
	public List<ModuleMasterBean> getModuleMasterFinanceList() {
		List<ModuleMasterBean> lModuleMasterBean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (userDetails.getUserId().equalsIgnoreCase("E108")) {
				lModuleMasterBean = jdbcTemplate.query(UserMasterQueryUtil.GET_MODULE_MASTER_FINANCE_LIST, new BeanPropertyRowMapper<>(
						ModuleMasterBean.class));
			} else if (userDetails.getUserId().equalsIgnoreCase("E046")) {
				lModuleMasterBean = jdbcTemplate.query(UserMasterQueryUtil.GET_MODULE_MASTER_OPERATION_LIST, new BeanPropertyRowMapper<>(
						ModuleMasterBean.class));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lModuleMasterBean;
	}

	@Override
	public List<FormMasterBean> getFormMasterListAll(boolean isAgent) throws CustomException {
		List<FormMasterBean> lFormMasterBean = new ArrayList<>();
		try {
			if (isAgent) {
				lFormMasterBean = jdbcTemplate.query(UserMasterQueryUtil.GET_FORM_MASTER_LIST_ALL_AGENT, new BeanPropertyRowMapper<>(
						FormMasterBean.class));
			} else {
				lFormMasterBean = jdbcTemplate.query(UserMasterQueryUtil.GET_FORM_MASTER_LIST_ALL, new BeanPropertyRowMapper<>(
						FormMasterBean.class));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lFormMasterBean;
	}
	
	
	@Override
	public List<FormMasterBean> getCustomerFormMasterListAll(boolean isAgent) throws CustomException {
		List<FormMasterBean> lFormMasterBean = new ArrayList<>();
		try {
			if (isAgent) {
				lFormMasterBean = jdbcTemplate.query(UserMasterQueryUtil.GET_CUSTOMER_FORM_MASTER_LIST_ALL_AGENT, new BeanPropertyRowMapper<>(
						FormMasterBean.class));
			} else {
				lFormMasterBean = jdbcTemplate.query(UserMasterQueryUtil.GET_CUSTOMER_FORM_MASTER_LIST_ALL, new BeanPropertyRowMapper<>(
						FormMasterBean.class));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lFormMasterBean;
	}
	
	@Override
	public Map<String, String> getFormCodeNameMap() throws CustomException {
		Map<String, String> formCodeNameMap = new HashMap<>();
		try {
			List<Map<String, Object>> lRow = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_MASTER_LIST_ALL);
			for (Map<String, Object> row : lRow) {
				formCodeNameMap.put((String) row.get("FORM_CODE"), (String) row.get("FORM_NAME"));
			}
			
			try {
				auditLogDao.auditLogForInsertList("","F0368","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return formCodeNameMap;
	}

	@Override
	public Map<String, String> getEmpIdNameMap() throws CustomException {
		Map<String, String> empIdNameMap = new HashMap<>();
		try {
			List<Map<String, Object>> lRow = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_USER_LIST);
			for (Map<String, Object> row : lRow) {
				empIdNameMap.put((String) row.get("user_id"), (String) row.get("user_name"));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return empIdNameMap;
	}

	@Override
	public List<FormMasterBean> getFormMasterListByModuleCode(String moduleCode, String formCode, boolean isParent) throws CustomException {
		List<Map<String, Object>> lRow = new ArrayList<>();
		List<FormMasterBean> lFormMasterBean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (isParent) {
			lRow = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_MASTER_PARENT_LIST, new Object[] { moduleCode,
					UserMasterConstants.parentCode });
		} else {
			if (userDetails.getUserId().equalsIgnoreCase("E046")) {
				lRow = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_MASTER_CHILD_OPERATION_LIST, new Object[] { moduleCode, formCode,
						UserMasterConstants.childCode });				
			} else if (userDetails.getUserId().equalsIgnoreCase("E108")) {
				lRow = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_MASTER_CHILD_FINANCE_LIST, new Object[] { moduleCode, formCode,
						UserMasterConstants.childCode });				
			} else {
				lRow = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_MASTER_CHILD_LIST, new Object[] { moduleCode, formCode,
						UserMasterConstants.childCode });
			}
		}
		for (Map<String, Object> row : lRow) {
			FormMasterBean formMasterBean = new FormMasterBean();
			formMasterBean.setFormCode((String) row.get("FORM_CODE"));
			formMasterBean.setFormName((String) row.get("FORM_NAME"));
			formMasterBean.setDisplayOrder(Integer.valueOf(String.valueOf(row.get("DISPLAY_ORDER"))));
			formMasterBean.setImageIconUrl((String) row.get("IMAGE_ICON_URL"));
			formMasterBean.setModuleCode((String) row.get("MODULE_CODE"));
			formMasterBean.setFormCodeParent((String) row.get("FORM_CODE_PARENT"));
			formMasterBean.setFormUrl((String) row.get("FORM_URL"));
			formMasterBean.setIsParent((String) row.get("IS_PARENT"));
			lFormMasterBean.add(formMasterBean);
		}
		return lFormMasterBean;
	}

	@Override
	public List<FormMasterBean> getFormMasterListByModuleCodeBase(String moduleCode, String formCode, boolean isParent) throws CustomException {
		List<Map<String, Object>> lRow = new ArrayList<>();
		List<FormMasterBean> lFormMasterBean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (isParent) {
			lRow = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_MASTER_PARENT_LIST_BASE, new Object[] { moduleCode });
		} else {
			if (userDetails.getUserId().equalsIgnoreCase("E046")) {
				lRow = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_MASTER_CHILD_OPERATION_LIST, new Object[] { moduleCode, formCode,
						UserMasterConstants.childCode });				
			} else if (userDetails.getUserId().equalsIgnoreCase("E108")) {
				lRow = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_MASTER_CHILD_FINANCE_LIST, new Object[] { moduleCode, formCode,
						UserMasterConstants.childCode });				
			} else {
				lRow = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_MASTER_CHILD_LIST, new Object[] { moduleCode, formCode,
						UserMasterConstants.childCode });
			}
		}
		for (Map<String, Object> row : lRow) {
			FormMasterBean formMasterBean = new FormMasterBean();
			formMasterBean.setFormCode((String) row.get("FORM_CODE"));
			formMasterBean.setFormName((String) row.get("FORM_NAME"));
			formMasterBean.setDisplayOrder(Integer.valueOf(String.valueOf(row.get("DISPLAY_ORDER"))));
			formMasterBean.setImageIconUrl((String) row.get("IMAGE_ICON_URL"));
			formMasterBean.setModuleCode((String) row.get("MODULE_CODE"));
			formMasterBean.setFormCodeParent((String) row.get("FORM_CODE_PARENT"));
			formMasterBean.setFormUrl((String) row.get("FORM_URL"));
			formMasterBean.setIsParent((String) row.get("IS_PARENT"));
			lFormMasterBean.add(formMasterBean);
		}
		return lFormMasterBean;
	}

	@Override
	public List<FormMasterBean> getFormMasterListByCompanyUser(String userId, String companyCode, String moduleCode) throws CustomException {

		if(companyCode.isEmpty()) {
			companyCode=jdbcTemplate.queryForObject(UserMasterQueryUtil.GET_EMP_COMPANY, new Object[] {userId},String.class);
		}
		
		Integer companyUserId = getCompanyUserId(companyCode, userId);
		List<Integer> lFormPropertyIdActive = getlFormPropIdByCompUser(companyUserId);
		List<String> lFormCodeActive = getlFormCodeByCompUser(companyUserId);

		List<FormMasterBean> lFormMasterBean = new ArrayList<>();
		List<PropertyMasterBean> lPropertyMasterBean = getPropertyMasterBeanList();
		try {

		//	String value = jdbcTemplate.queryForObject(UserMasterQueryUtil.sCheckEmployeeCompny, new Object[]{ companyCode, userId},String.class);
			int value = jdbcTemplate.queryForInt(UserMasterQueryUtil.sCheckEmployeeCompny, companyCode, userId);
		//	if (!CommonUtil.returnEmptyForNull(value).isEmpty()) {
			if (value > 0) {
			
				System.out.println("Base Company");
				for (FormMasterBean formMasterBean : getFormMasterListByModuleCode(moduleCode, "", true)) {
					lFormMasterBean.add(formMasterBean);
					for (FormMasterBean formMasterBeanChild : getFormMasterListByModuleCode(moduleCode, formMasterBean.getFormCode(), false)) {
						Map<String, FormPropertyBean> mFormPropertyBean = getFormPropertyBeanMapByFormCode(formMasterBeanChild.getFormCode());
						for (PropertyMasterBean propertyMasterBean : lPropertyMasterBean) {
							if (mFormPropertyBean.containsKey(propertyMasterBean.getPropertyCode())) {
								FormPropertyBean formPropertyBean = mFormPropertyBean.get(propertyMasterBean.getPropertyCode());
								formPropertyBean.setEnabled(lFormPropertyIdActive.contains(formPropertyBean.getFormPropertyId()));
								formMasterBeanChild.setFormPropertyBean(formPropertyBean);
							} else {
								FormPropertyBean formPropertyBean = new FormPropertyBean();
								formPropertyBean.setFormCode(formMasterBeanChild.getFormCode());
								formPropertyBean.setPropertyCode(propertyMasterBean.getPropertyCode());
								formPropertyBean.setFormPropertyId(0);
								formMasterBeanChild.setFormPropertyBean(formPropertyBean);
							}
						}
						lFormMasterBean.add(formMasterBeanChild);
					}
				}
			} else {
				System.out.println("Other Company");
				for (FormMasterBean formMasterBean : getFormMasterListByModuleCodeBase(moduleCode, "", true)) {
					lFormMasterBean.add(formMasterBean);
					for (FormMasterBean formMasterBeanChild : getFormMasterListByModuleCodeBase(moduleCode, formMasterBean.getFormCode(), false)) {
						Map<String, FormPropertyBean> mFormPropertyBean = getFormPropertyBeanMapByFormCode(formMasterBeanChild.getFormCode());
						for (PropertyMasterBean propertyMasterBean : lPropertyMasterBean) {
							if (mFormPropertyBean.containsKey(propertyMasterBean.getPropertyCode())) {
								FormPropertyBean formPropertyBean = mFormPropertyBean.get(propertyMasterBean.getPropertyCode());
								formPropertyBean.setEnabled(lFormPropertyIdActive.contains(formPropertyBean.getFormPropertyId()));
								formMasterBeanChild.setFormPropertyBean(formPropertyBean);
							} else {
								FormPropertyBean formPropertyBean = new FormPropertyBean();
								formPropertyBean.setFormCode(formMasterBeanChild.getFormCode());
								formPropertyBean.setPropertyCode(propertyMasterBean.getPropertyCode());
								formPropertyBean.setFormPropertyId(0);
								formMasterBeanChild.setFormPropertyBean(formPropertyBean);
							}
						}
						lFormMasterBean.add(formMasterBeanChild);
					}
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
			e.printStackTrace();
		}
		return lFormMasterBean;
	}

	/**
	 * @param formCode
	 * @return
	 */
	@Override
	public Map<String, FormPropertyBean> getFormPropertyBeanMapByFormCode(String formCode) {
		Map<String, FormPropertyBean> mFormPropertyBean = new HashMap<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_PROPERTY_LIST, new Object[] { formCode });
			for (Map<String, Object> row : rows) {
				FormPropertyBean objFormPropertyBean = new FormPropertyBean();
				objFormPropertyBean.setFormPropertyId(Integer.valueOf(String.valueOf(row.get("FORM_PROPERTY_ID"))));
				objFormPropertyBean.setFormCode((String) row.get("FORM_CODE"));
				objFormPropertyBean.setPropertyCode((String) row.get("PROPERTY_CODE"));
				objFormPropertyBean.setAvailable(true);
				mFormPropertyBean.put(objFormPropertyBean.getPropertyCode(), objFormPropertyBean);
			}
		} catch (Exception e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return mFormPropertyBean;
	}

	@Override
	public List<FormPropertyBean> getFormPropertyBeanListByDesgn(Set<String> formCodeSet, String desgnCode) throws CustomException {
		List<FormPropertyBean> lFormPropertyBean = new ArrayList<>();
		try {
			Map<String, Object> params = new HashMap<>();
			params.put("formCodeSet", formCodeSet);
			params.put("desgnCode", desgnCode);
			List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_PROPERTY_LIST_DESG, params);
			for (Map<String, Object> row : rows) {
				FormPropertyBean objFormPropertyBean = new FormPropertyBean();
				objFormPropertyBean.setFormPropertyId(Integer.parseInt(String.valueOf(row.get("FORM_PROPERTY_ID"))));
				objFormPropertyBean.setFormCode((String) row.get("FORM_CODE"));
				objFormPropertyBean.setPropertyCode((String) row.get("PROPERTY_CODE"));
				boolean isEnabled = ((String) row.get("ENABLED")).equalsIgnoreCase("true") ? true : false;
				objFormPropertyBean.setEnabled(isEnabled);
				lFormPropertyBean.add(objFormPropertyBean);
			}
		} catch (Exception e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lFormPropertyBean;
	}

	@Override
	public List<FormPropertyBean> getFormPropertyBeanListByFormCode(String formCode) throws CustomException {
		List<FormPropertyBean> lFormPropertyBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_PROPERTY_LIST, new Object[] { formCode });
			for (Map row : rows) {
				FormPropertyBean objFormPropertyBean = new FormPropertyBean();
				objFormPropertyBean.setFormPropertyId(Integer.parseInt(String.valueOf(row.get("FORM_PROPERTY_ID"))));
				objFormPropertyBean.setFormCode((String) row.get("FORM_CODE"));
				objFormPropertyBean.setPropertyCode((String) row.get("PROPERTY_CODE"));
				lFormPropertyBean.add(objFormPropertyBean);
			}
		} catch (Exception e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lFormPropertyBean;
	}

	@Override
	public List<FormPropertyBean> getFormPropertyBeanListByCompanyUser(Set<String> formCodeSet, Integer companyUserId) throws CustomException {
		List<FormPropertyBean> lFormPropertyBean = new ArrayList<>();
		try {
			Map<String, Object> params = new HashMap<>();
			params.put("formCodeSet", formCodeSet);
			params.put("companyUserId", companyUserId);
			List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(UserMasterQueryUtil.GET_FORM_PROPERTY_LIST_COMPUSER, params);
			for (Map<String, Object> row : rows) {
				FormPropertyBean objFormPropertyBean = new FormPropertyBean();
				objFormPropertyBean.setFormPropertyId(Integer.parseInt(String.valueOf(row.get("FORM_PROPERTY_ID"))));
				objFormPropertyBean.setFormCode((String) row.get("FORM_CODE"));
				objFormPropertyBean.setPropertyCode((String) row.get("PROPERTY_CODE"));
				boolean isEnabled = ((String) row.get("ENABLED")).equalsIgnoreCase("true") ? true : false;
				objFormPropertyBean.setEnabled(isEnabled);
				lFormPropertyBean.add(objFormPropertyBean);
			}
		} catch (Exception e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lFormPropertyBean;
	}

	@Override
	public void insertFormPropertyBeanListByCompanyUser(final List<Integer> lFormPropertyId, final int companyUserId) throws CustomException {
		System.out.println("companyUserId ***** " + companyUserId);
		jdbcTemplate.batchUpdate(UserMasterQueryUtil.INSERT_FORM_PROPERTY_LIST, new BatchPreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement ps, int i) throws SQLException {
				ps.setInt(1, lFormPropertyId.get(i));
				ps.setInt(2, companyUserId);
			}

			@Override
			public int getBatchSize() {
				return lFormPropertyId.size();
			}
		});
	}

	@Override
	public void deleteFormPropertyBeanListByCompanyUser(List<Integer> lFormPropertyId, int companyUserId) throws CustomException {
		MapSqlParameterSource parameters = new MapSqlParameterSource();
		parameters.addValue("formPropertyId", lFormPropertyId);
		parameters.addValue("companyUserId", companyUserId);
		namedParameterJdbcTemplate.update(UserMasterQueryUtil.DELETE_FORM_PROPERTY_LIST_COMPUSER, parameters);
	}

	@Override
	public void deleteFormPropertyBeanListByUser(String userId) throws CustomException {
		jdbcTemplate.update(UserMasterQueryUtil.DELETE_FORM_PROPERTY_LIST_USER, new Object[] { userId });
	}
	
	//All Company Rights
	
	@Override
	public void allCompanydeleteFormPropertyBeanListByUser(String userId) throws CustomException {
		jdbcTemplate.update(UserMasterQueryUtil.ALL_COMPANY_DELETE_FORM_PROPERTY_LIST_USER, new Object[] { userId });
		
	}

	@Override
	public void insertFormPropertyBeanListDesgnNCompUser(String companyCode, String userId, String desgnCode) throws CustomException {
		int compUserId = insertCompanyUserId(companyCode, userId);
		jdbcTemplate.update(UserMasterQueryUtil.INSERT_FORM_PROPERTY_LIST_DESGN_N_COMPUSER, new Object[] { compUserId, desgnCode });
	}

	@Override
	public void insertFormPropertyBeanListDesgn(final List<Integer> lFormPropertyId, final String desgnCode) {
		System.out.println("companyUserId ***** " + desgnCode);
		jdbcTemplate.batchUpdate(UserMasterQueryUtil.INSERT_FORM_PROPERTY_LIST_DESGN, new BatchPreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement ps, int i) throws SQLException {
				ps.setInt(1, lFormPropertyId.get(i));
				ps.setString(2, desgnCode);
			}

			@Override
			public int getBatchSize() {
				return lFormPropertyId.size();
			}
		});
	}

	@Override
	public void deleteFormPropertyBeanListDesgn(List<Integer> lFormPropertyId, String desgnCode) {
		MapSqlParameterSource parameters = new MapSqlParameterSource();
		parameters.addValue("formPropertyId", lFormPropertyId);
		parameters.addValue("desgnCode", desgnCode);
		namedParameterJdbcTemplate.update(UserMasterQueryUtil.DELETE_FORM_PROPERTY_LIST_DESGN, parameters);
	}

	@Override
	public List<String> getlEnabledFormCode(int companyUserId) throws CustomException {

		List<String> lFormCode = new ArrayList<>();

		try {
			lFormCode = jdbcTemplate.query(UserMasterQueryUtil.FORM_CODE_SET_FROM_USER_RIGHTS, new Object[] { companyUserId },
					new RowMapper<String>() {
						@Override
						public String mapRow(ResultSet rs, int rowNum) throws SQLException {
							return rs.getString(1);
						}
					});
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lFormCode;
	}

	@Override
	public List<Integer> getlFormPropIdByCompUser(int companyUserId) throws CustomException {

		List<Integer> formPropertyIdList = new ArrayList<>();

		try {
			formPropertyIdList = jdbcTemplate.query(UserMasterQueryUtil.FORM_PROPERTY_LIST_FROM_USER_RIGHTS, new Object[] { companyUserId },
					new RowMapper<Integer>() {
						@Override
						public Integer mapRow(ResultSet rs, int rowNum) throws SQLException {
							return rs.getInt(1);
						}
					});
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return formPropertyIdList;
	}
	
	@Override
	public List<Integer> getlFormPropIdByCustomerCompUser(int companyUserId) throws CustomException {

		List<Integer> formPropertyIdList = new ArrayList<>();

		try {
			formPropertyIdList = jdbcTemplate.query(UserMasterQueryUtil.FORM_CUSTOMER_PROPERTY_LIST_FROM_USER_RIGHTS, new Object[] { companyUserId },
					new RowMapper<Integer>() {
						@Override
						public Integer mapRow(ResultSet rs, int rowNum) throws SQLException {
							return rs.getInt(1);
						}
					});
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return formPropertyIdList;
	}
	
	

	@Override
	public List<String> getlFormCodeByCompUser(int companyUserId) throws CustomException {

		List<String> formCodeList = new ArrayList<>();

		try {
			formCodeList = jdbcTemplate.query(UserMasterQueryUtil.FORM_CODE_LIST_FROM_USER_RIGHTS, new Object[] { companyUserId },
					new RowMapper<String>() {
						@Override
						public String mapRow(ResultSet rs, int rowNum) throws SQLException {
							return rs.getString(1);
						}
					});
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return formCodeList;
	}

	@Override
	public List<Integer> getlFormPropIdByDesgn(String desgnCode) throws CustomException {

		List<Integer> formPropertyIdList = new ArrayList<>();

		try {
			formPropertyIdList = jdbcTemplate.query(UserMasterQueryUtil.FORM_PROPERTY_LIST_FROM_DESGN_RIGHTS, new Object[] { desgnCode },
					new RowMapper<Integer>() {
						@Override
						public Integer mapRow(ResultSet rs, int rowNum) throws SQLException {
							return rs.getInt(1);
						}
					});
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return formPropertyIdList;
	}

	@Override
	public List<String> getCompanyCodeList(String userId) throws CustomException {
		List<String> lCompanyCode = new ArrayList<>();
		try {
			lCompanyCode = this.jdbcTemplate.query(UserMasterQueryUtil.GET_COMPANY_ID_LIST, new Object[] { userId }, new RowMapper<String>() {
				@Override
				public String mapRow(ResultSet rs, int rowNum) throws SQLException {
					return rs.getString(1);
				}
			});
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCompanyDetailsList", e);
			throw new CustomException(CompanyDetailsMsgUtil.ERROR_GET);
		}
		return lCompanyCode;
	}

	@Override
	public List<DesignationMasterBean> getDesignationList() throws CustomException {
		List<DesignationMasterBean> lDesignationMasterBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = this.jdbcTemplate.queryForList(UserMasterQueryUtil.GET_DESIGNATION_LIST);
			for (Map row : rows) {
				DesignationMasterBean objDesignationMasterBean = new DesignationMasterBean();
				objDesignationMasterBean.setDesignationCode((String) row.get("DESGN_CODE"));
				objDesignationMasterBean.setDesignationName((String) row.get("DESGN_NAME"));
				objDesignationMasterBean.setDesignationDesc((String) row.get("DESGN_DESC"));
				objDesignationMasterBean.setId((String) row.get("id"));
				objDesignationMasterBean.setText((String) row.get("text"));
				lDesignationMasterBean.add(objDesignationMasterBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getDesignationList", e);
			throw new CustomException(CompanyDetailsMsgUtil.ERROR_GET);
		}
		return lDesignationMasterBean;
	}

	@Override
	public List<CompanyDetailsBean> getCompanyList() throws CustomException {
		List<CompanyDetailsBean> lCompanyDetailsBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = this.jdbcTemplate.queryForList(UserMasterQueryUtil.GET_COMPANY_LIST);
			for (Map row : rows) {
				CompanyDetailsBean objCompanyDetailsBean = new CompanyDetailsBean();
				objCompanyDetailsBean.setCompanyCode((String) row.get("COMPANY_CODE"));
				objCompanyDetailsBean.setCompanyName((String) row.get("COMPANY_NAME"));
				objCompanyDetailsBean.setCompanyLocation((String) row.get("LOCATION"));
				objCompanyDetailsBean.setId((String) row.get("id"));
				objCompanyDetailsBean.setText((String) row.get("text"));
				lCompanyDetailsBean.add(objCompanyDetailsBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCompanyDetailsList", e);
			throw new CustomException(CompanyDetailsMsgUtil.ERROR_GET);
		}
		return lCompanyDetailsBean;
	}

	@Override
	public CompanyDetailsBean getCompanyDetailsBean(String companyCode) throws CustomException {
		CompanyDetailsBean companyDetailsBean = new CompanyDetailsBean();
		try {
			companyDetailsBean = jdbcTemplate.queryForObject(UserMasterQueryUtil.GET_COMPANY_BEAN, new Object[] { companyCode },
					new BeanPropertyRowMapper<>(CompanyDetailsBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCompanyDetailsList", e);
			throw new CustomException(CompanyDetailsMsgUtil.ERROR_GET);
		}
		return companyDetailsBean;
	}

	@Override
	public List<UserMasterBean> getUserList() throws Exception {
		List<UserMasterBean> lUserMasterBean = this.jdbcTemplate.query(UserMasterQueryUtil.GET_USER_LIST, new BeanPropertyRowMapper<>(
				UserMasterBean.class));
		for (UserMasterBean userMasterBean : lUserMasterBean) {
			userMasterBean.setCompanyCodesMapped(getCompanyCodeList(userMasterBean.getUserId()));
		}
		return lUserMasterBean;
	}

	@Override
	public List<UserMasterBean> getUserList(String companyCode) throws Exception {
		List<UserMasterBean> lUserMasterBean = this.jdbcTemplate.query(UserMasterQueryUtil.GET_USRLST_BY_COMPCODE, new Object[] { companyCode },
				new BeanPropertyRowMapper<>(UserMasterBean.class));
		for (UserMasterBean userMasterBean : lUserMasterBean) {
			userMasterBean.setCompanyCodesMapped(getCompanyCodeList(userMasterBean.getUserId()));
		}
		return lUserMasterBean;
	}

	@Override
	public int insertCompanyUserId(String companyCode, String userId) throws CustomException {
		int companyUserId = getCompanyUserId(companyCode, userId);
		if (companyUserId == 0) {
			//final String INSERT_SQL = UserMasterQueryUtil.INSERT_COMPANY_USER_ID;
			final String finalUserId = userId;
			final String finalCompanyCode = companyCode;
			companyUserId = jdbcTemplate.queryForInt(UserMasterQueryUtil.INSERT_COMPANY_USER_ID,finalUserId,finalCompanyCode,0);
			//KeyHolder keyHolder = new GeneratedKeyHolder();
			/*jdbcTemplate.update(new PreparedStatementCreator() {
				@Override
				public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
					PreparedStatement ps = connection.prepareStatement(INSERT_SQL, new String[] { "company_user_id" });
					ps.setString(1, finalUserId);
					ps.setString(2, finalCompanyCode);
					ps.setInt(3, 0);
					return ps;
				}
			}, keyHolder);
			companyUserId = Integer.parseInt(String.valueOf(keyHolder.getKey()));*/
		}
		return companyUserId;
	}
	
	//All Company Rights
	
	@Override
	public int insertAllCompanyUserId(String companyCode, String userId) throws CustomException {
		int companyUserId = getCompanyUserId(companyCode, userId);
		if (companyUserId == 0) {
			//final String INSERT_SQL = UserMasterQueryUtil.INSERT_COMPANY_USER_ID;
			final String finalUserId = userId;
			final String finalCompanyCode = companyCode;
			companyUserId = jdbcTemplate.queryForInt(UserMasterQueryUtil.INSERT_ALL_COMPANY_USER_ID,finalUserId,finalCompanyCode,0);
		}
		return companyUserId;
	}

	@Override
	public int getCompanyUserId(String companyCode, String userId) throws CustomException {
		String companyUserId="";
		List<Map<String, Object>> rows = this.jdbcTemplate
				.queryForList(UserMasterQueryUtil.GET_COMPANY_USER_ID, new Object[] { companyCode, userId });
		for (Map<String, Object> row : rows) {
			companyUserId = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("COMPANY_USER_ID")));
		}
		companyUserId = companyUserId.equals("") ? "0" : companyUserId;
		return Integer.parseInt(companyUserId );
	}
	
	//All Company Rights
	
	@Override
	public int getAllCompanyUserId(String companyCode, String userId) throws CustomException {
		String companyUserId="";
		List<Map<String, Object>> rows = this.jdbcTemplate
				.queryForList(UserMasterQueryUtil.GET_All_COMPANY_USER_ID, new Object[] { companyCode, userId });
		for (Map<String, Object> row : rows) {
			companyUserId = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("COMPANY_USER_ID")));
		}
		companyUserId = companyUserId.equals("") ? "0" : companyUserId;
		return Integer.parseInt(companyUserId );
	}

	@Override
	public int getCustomerCompanyUserId(String companyCode, String userId) throws CustomException {
		String companyUserId="";
		List<Map<String, Object>> rows = this.jdbcTemplate
				.queryForList(UserMasterQueryUtil.GET_CUSTOMER_COMPANY_USER_ID, new Object[] { companyCode, userId });
		for (Map<String, Object> row : rows) {
			companyUserId = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("COMPANY_USER_ID")));
		}
		companyUserId = companyUserId.equals("") ? "0" : companyUserId;
		return Integer.parseInt(companyUserId );
	}
	
	@Override
	public UserDetail loadUserByUsername(final String username) throws CustomException {
		
		int i = 0;
		String userPortStr = "";
		String[] portList = new String[] {};
		UserDetail user = new UserDetail();
		i = jdbcTemplate.queryForInt(UserMasterQueryUtil.Check_User_Available, new Object[]{username});
		if(i == 1){
		
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_USER, new Object[] {username });
		
		
		for (Map<String, Object> row : rows) {
			user.setUserId((String) row.get("emp_id"));
			user.setUsername((String) row.get("emp_name"));
			user.setPassword((String) row.get("password"));
			user.setCompanyCode((String) row.get("company_code"));
			user.setCompanyCountry((String) row.get("LOCATION"));
			user.setDepartmentName((String) row.get("DEPT_NAME"));
			user.setDesignationName((String) row.get("DESGN_NAME"));
			user.setEmail((String) row.get("EMAIL_ID"));
			user.setProfileImg(StringUtils.trimToEmpty((String) row.get("PROFILE_IMG")));
			boolean isAgent = ((String) row.get("login_flag")).equalsIgnoreCase("A") ? true : false;
			user.setAgent(isAgent);
			if (row.get("port") != null) {
				portList = row.get("port").toString().split(",");
			}
		}
		for (String port : portList) {
			userPortStr += "'" + port + "',";
		}
		if (userPortStr.length() > 0){
			userPortStr = userPortStr.substring(0, userPortStr.length() - 1);
		}else{
			userPortStr = "''";
		}
		}
		user.setUserPortList(portList);
		user.setUserPortStr(userPortStr);
		return user;
	}

	@Override
	public List<GrantedAuthority> loadPermissionsByUsername(final int companyUserId, boolean isAgent) {
		final List<GrantedAuthority> authorities = new ArrayList<>();
		List<FormPropertyBean> lFormPropertyBean = new ArrayList<>();
		if (isAgent) {
			lFormPropertyBean = jdbcTemplate.query(UserMasterQueryUtil.GET_USER_PERMISSION_AGENT, new Object[] { companyUserId },
					new BeanPropertyRowMapper<>(FormPropertyBean.class));
		} else {
			lFormPropertyBean = jdbcTemplate.query(UserMasterQueryUtil.GET_USER_PERMISSION, new Object[] { companyUserId },
					new BeanPropertyRowMapper<>(FormPropertyBean.class));
		}
		for (final FormPropertyBean formPropertyBean : lFormPropertyBean) {
			authorities.add(new SimpleGrantedAuthority("ROLE_" + formPropertyBean.getFormCode() + "_" + formPropertyBean.getPropertyCode()));
		}
		authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
		return authorities;
	}
	
	@Override
	public List<GrantedAuthority> loadPermissionsByCustomerUsername(final int companyUserId, boolean isAgent) {
		final List<GrantedAuthority> authorities = new ArrayList<>();
		List<FormPropertyBean> lFormPropertyBean = new ArrayList<>();
		if (isAgent) {
			lFormPropertyBean = jdbcTemplate.query(UserMasterQueryUtil.GET_CUSTOMER_USER_PERMISSION_AGENT, new Object[] { companyUserId },
					new BeanPropertyRowMapper<>(FormPropertyBean.class));
		} else {
			lFormPropertyBean = jdbcTemplate.query(UserMasterQueryUtil.GET_CUSTOMER_USER_PERMISSION, new Object[] { companyUserId },
					new BeanPropertyRowMapper<>(FormPropertyBean.class));
		}
		for (final FormPropertyBean formPropertyBean : lFormPropertyBean) {
			authorities.add(new SimpleGrantedAuthority("ROLE_" + formPropertyBean.getFormCode() + "_" + formPropertyBean.getPropertyCode()));
		}
		authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
		return authorities;
	}

	@Override
	public Map<String, PropertyMasterBean> getPropertyMasterBeanMap() throws CustomException {
		Map<String, PropertyMasterBean> mPropertyMasterBean = new HashMap<>();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_PROPERTY_MASTER_LIST);
			for (Map<String, Object> row : lRows) {
				PropertyMasterBean propertyMasterBean = new PropertyMasterBean();
				propertyMasterBean.setPropertyCode((String) row.get("PROPERTY_CODE"));
				propertyMasterBean.setPropertyName((String) row.get("PROPERTY_NAME"));
				mPropertyMasterBean.put(propertyMasterBean.getPropertyCode(), propertyMasterBean);
			}

		} catch (Exception e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return mPropertyMasterBean;
	}

	@Override
	public List<PropertyMasterBean> getPropertyMasterBeanList() throws CustomException {
		List<PropertyMasterBean> lPropertyMasterBean = new ArrayList<>();
		try {
			lPropertyMasterBean = jdbcTemplate.query(UserMasterQueryUtil.GET_PROPERTY_MASTER_LIST, new BeanPropertyRowMapper<>(
					PropertyMasterBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lPropertyMasterBean;
	}

	@Override
	public void insertCompanyToCompany(int fromCompUserId, int toCompUserId) throws CustomException {
		try {
			jdbcTemplate.update(UserMasterQueryUtil.INSERT_COMPANY_TO_COMPANY, new Object[] { toCompUserId, fromCompUserId });
		} catch (Exception e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
	}
	
	//All Company Rights
	
	@Override
	public void insertAllCompanyToCompany(int fromCompUserId, int toCompUserId) throws CustomException {
		try {
			jdbcTemplate.update(UserMasterQueryUtil.INSERT_All_COMPANY_TO_COMPANY, new Object[] { toCompUserId, fromCompUserId });
		} catch (Exception e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
	}

	@Override
	public UserMasterBean getUser(String userId) throws CustomException {
		UserMasterBean objUserMasterBean = this.jdbcTemplate.queryForObject(UserMasterQueryUtil.GET_USER_ITEM, new Object[] { userId },
				new BeanPropertyRowMapper<>(UserMasterBean.class));
		objUserMasterBean.setCompanyCodesMapped(getCompanyCodeList(userId));
		return objUserMasterBean;
	}

	@Override
	public List<FormMasterBean> getFormMasterListByDesgn(String moduleCode, String desgnCode) throws CustomException {

		List<Integer> lFormPropertyIdActive = getlFormPropIdByDesgn(desgnCode);
		List<FormMasterBean> lFormMasterBean = new ArrayList<>();
		List<PropertyMasterBean> lPropertyMasterBean = getPropertyMasterBeanList();

		try {
			for (FormMasterBean formMasterBean : getFormMasterListByModuleCode(moduleCode, "", true)) {
				lFormMasterBean.add(formMasterBean);
				for (FormMasterBean formMasterBeanChild : getFormMasterListByModuleCode(moduleCode, formMasterBean.getFormCode(), false)) {
					Map<String, FormPropertyBean> mFormPropertyBean = getFormPropertyBeanMapByFormCode(formMasterBeanChild.getFormCode());
					for (PropertyMasterBean propertyMasterBean : lPropertyMasterBean) {
						if (mFormPropertyBean.containsKey(propertyMasterBean.getPropertyCode())) {
							FormPropertyBean formPropertyBean = mFormPropertyBean.get(propertyMasterBean.getPropertyCode());
							formPropertyBean.setEnabled(lFormPropertyIdActive.contains(formPropertyBean.getFormPropertyId()));
							formMasterBeanChild.setFormPropertyBean(formPropertyBean);
						} else {
							FormPropertyBean formPropertyBean = new FormPropertyBean();
							formPropertyBean.setFormCode(formMasterBeanChild.getFormCode());
							formPropertyBean.setPropertyCode(propertyMasterBean.getPropertyCode());
							formPropertyBean.setFormPropertyId(0);
							formMasterBeanChild.setFormPropertyBean(formPropertyBean);
						}
					}
					lFormMasterBean.add(formMasterBeanChild);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lFormMasterBean;
	}

	@Override
	public List<UserMasterBean> getCompanyListVoyFlag(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		List<UserMasterBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = jdbcTemplate.query(UserMasterQueryUtil.GETCOMPANYUSERLIST_ONLY_SIN_DX, new Object[] { formCode, userId },
					new BeanPropertyRowMapper<>(UserMasterBean.class));//GETCOMPANYUSERLISTSTAFFMAST

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lCompanyList;
	}
	
	@Override
	public List<UserMasterBean> getCompanyList(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		List<UserMasterBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = jdbcTemplate.query(UserMasterQueryUtil.GETCOMPANYUSERLIST, new Object[] { formCode, userId },
					new BeanPropertyRowMapper<>(UserMasterBean.class));//GETCOMPANYUSERLISTSTAFFMAST

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lCompanyList;
	}

	@Override
	public void insertUserLogIp(UserDetail user,String actionType) {
		Object[] params=new Object[] {user.getUserId(),user.getUserIpAddress(),CommonExcelUtils.getCurrentTimeStamp(),actionType};
		jdbcTemplate.update(UserMasterQueryUtil.INSERT_USER_LOGIN_IP,params);
	}
	
	@Override
	public List<Map<String, Object>> getEmployeeIncompany(UserMasterBean obj) {
		String query =UserMasterQueryUtil.GET_EMP_NAME;
		if(obj.getCompanyCode()!=null && !obj.getCompanyCode().isEmpty()){
			query=query+" and view_user_rights.empcompanycode ='"+obj.getCompanyCode()+"'";
		}
		if(obj.getUserId()!=null && !obj.getUserId().isEmpty()){
			query=query+" and view_user_rights.user_id ='"+obj.getUserId()+"'";
		}
		if(obj.getModuleCode()!=null && !obj.getModuleCode().isEmpty()){
			query=query+" and view_user_rights.module_code ='"+obj.getModuleCode()+"'";
		}
		query=query+ " order by user_id";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

		return rows;
	}
	
	
	
	@Override
	public void userRightsInsertionMail(Integer companyUserId, List<Integer> lFormPropertyId,
			List<Integer> lFormPropertyIdDelete, List<Integer> lFormPropertyIdInsert,String userId) {
		// SecurityContext is thread-local - capture it here on the request thread,
		// because the background thread below has none of its own.
		final UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		// Build + archive the user-rights audit mail off the Save request's critical
		// path so the Save response returns immediately. (MailUtility.sendMail is
		// currently a no-op; the cost here is the HTML build, the get_usr_rights_log*
		// lookups and the mail_log_docs insert.)
		new Thread(new Runnable() {
			@Override
			public void run() {
		try {

			Email email1 = new Email();
			StringBuffer st = new StringBuffer();
			StringBuffer sb = new StringBuffer();
			
			String  usrName =  jdbcTemplate.queryForObject(UserMasterQueryUtil.GET_USER_NAME,String.class, userId);
			
			
			st.append("<span style='font-size: 11pt;color: red;'>DO NOT REPLY TO THIS EMAIL ID. THIS IS A NO-REPLY EMAIL ADDRESS</span><br><br>  Dear Sir/Madam "+"\n, ");
			st.append("<br><br>");
			st.append("User Rights Update ");
		
					st.append("<br>");
					st.append("<br>");
					st.append("<b> </b> <br>");
					Date today = new Date();				
					SimpleDateFormat format11 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
					String todayDate = format11.format(today);
					
		st.append("<TABLE align='left' border='1' bordercolor='navy !important' cellpadding='0'	cellspacing='0' width='100%'>	"
					+ "<TR style='background-color: rgb(66, 165, 245);'>	"

					
		+"<tr>"
		+ "<TD align='left' width='3%' height='30' style='padding-left: 5px;padding-right: 5px;border_color:white;'  color='NAVY' ><FONT face=Verdana size=2  color='NAVY'><b>Modified Date</b></font></TD>"
		+ "<TD align='left'  width='7%' height='30' style='padding-left: 5px;padding-right: 5px;border_color:white;' color='NAVY' > <FONT face=Verdana size=2  color='NAVY' >" + todayDate +"</font></TD>"
		+"</tr>"
		

		+"<tr>"
		+ "<TD align='left' width='3%' height='30' style='padding-left: 5px;padding-right: 5px;border_color:white;'  color='NAVY' ><FONT face=Verdana size=2  color='NAVY'><b>Modified By</b></font></TD>"
		+ "<TD align='left'  width='7%' height='30' style='padding-left: 5px;padding-right: 5px;border_color:white;' color='NAVY' > <FONT face=Verdana size=2  color='NAVY' >" +  userDetails.getUsername() +"</font></TD>"
		+"</tr>"
		
		
		+"<tr>"
		+ "<TD align='left' width='3%' height='30' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2  color='NAVY'><b>IP Address</b></font></TD>"
		+ "<TD align='left'  width='7%' height='30'  style='padding-left: 5px;padding-right: 5px;border_color:white;' > <FONT face=Verdana size=2  color='NAVY'>" + userDetails.getUserIpAddress() + "</font></TD>"
		+"</tr>"
		
		
					
		+ "</tr>");
		
		
			st.append("</table>");
			st.append( " <br><br>");	
			st.append("<b> </b> <br>");
			
			
			if(lFormPropertyIdDelete.size()<= 0) {
				lFormPropertyIdDelete.add(0);
			}
			
			if(lFormPropertyIdInsert.size()<= 0) {
				lFormPropertyIdInsert.add(0);
			}


	st.append("<br>");
	st.append("<br>");
	st.append("<br>");

	st.append("<b>NEWLY ADDED RIGHTS</b> <br>");
	st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
	+ "<TR style='background-color: yellow;'>"
	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>formName</b></font></TD>"
	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>propertyCode</b></font></TD>"
	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>type </b></font></TD>"
	/*+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>flag</b></font></TD>"*/
	);
	//System.out.println("select * from get_usr_rights_log(ARRAY"+lFormPropertyIdInsert+ ",ARRAY[0],1)");
	List<UserMasterBean> list =  jdbcTemplate.query("select * from get_usr_rights_log(ARRAY"+lFormPropertyIdInsert+ ",ARRAY[0],1)",new BeanPropertyRowMapper<UserMasterBean>(	UserMasterBean.class));




	for(UserMasterBean bn :list) {

	st.append("<TR>"+ 
			"<TD align='center'  height='22'> <FONT face=Verdana size=2>"
			+ bn.getFormname() + "</font></TD>"
					+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
			+  bn.getPropertyCode()+ "</font></TD>"
					+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
			+  bn.getType() + "</font></TD>"
					/*+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
					+  bn.getFlag() + "</font></TD>"*/);

	}

	st.append("</table><br>");



	st.append("<br>");
	st.append("<br>");
	st.append("<br>");
			


	st.append("<b>DELETED RIGHTS</b> <br>");
	st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
	+ "<TR style='background-color: yellow;'>"
	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>formName</b></font></TD>"
	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>propertyCode</b></font></TD>"
	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>type </b></font></TD>"
	/*+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>flag</b></font></TD>"*/
	);
	//System.out.println("select * from get_usr_rights_log_delete(ARRAY[0],ARRAY"+lFormPropertyIdDelete+ ",1)");

	List<UserMasterBean> listDelete =  jdbcTemplate.query("select * from get_usr_rights_log_delete(ARRAY[0],ARRAY"+lFormPropertyIdDelete+ ",1)",new BeanPropertyRowMapper<UserMasterBean>(	UserMasterBean.class));



	for(UserMasterBean bn :listDelete) {

	st.append("<TR>"+ 
			"<TD align='center'  height='22'> <FONT face=Verdana size=2>"
			+ bn.getFormname() + "</font></TD>"
					+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
			+  bn.getPropertyCode()+ "</font></TD>"
					+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
			+  bn.getType() + "</font></TD>"
				/*	+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
					+  bn.getFlag() + "</font></TD>"*/);

	}

	st.append("</table><br>");

			
			
			
			st.append("<span>  </span> <br>");

			st.append("<br><span> Warm regards, </span> <br>");
			st.append("<span> Team MARSALINER</span> <br>");
			st.append("<br><br></body><html>");		
			
			

			  //  String bccid = "suruthi@paragondynamics.in";
			
			
			
				String fromMailId = "appsupport@marsaocean.com";
				String ccIds = "sgopes@gmail.com";
				String toIds = "support@paragondynamics.in"; 
			//String toIds = "vishnuselvan@paragondynamics.in";
				
			String[] to = separtormailIds(toIds );
			String[] cc = separtormailIds(ccIds);
		//	String[] bcc = separtormailIds(bccid);
			email1.setFromEmailAddress(fromMailId);
//			toFail = toIds;
			email1.setCcEmailAddress(cc);
			email1.setToEmailAddress(to);
		//	email1.setBccEmailAddress(bcc);
			

			
			String logoImage = "https://www.marsaocean.com/images/logo.png";
			st.append("<br><br>");
			st.append("This is a system-generated mail.Please Do NOT reply to this mail ID.");
			st.append("<br><br><b>Warm kind regards, </b><br><b> Team MARSALINER </b>");
			st.append("<br><br>");
			st.append("<img style='width:86px;height:33px;' src=" + logoImage + ">");
			email1.setBodyHtml(st.toString());
			SimpleDateFormat format = new SimpleDateFormat("HH:mm");

			email1.setSubject(usrName +" - User Rights Changed by  - "+ userDetails.getUserId() +"("+userDetails.getUsername() +") - "+ todayDate);
			//MailUtility.sendMailCordelia(email1, "");
			MailUtility.sendMail(email1, "");
			// if(result.equalsIgnoreCase("")) {

					 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "User Rights Changed",userDetails.getUserId(),"Success",String.join(",", email1.getFromEmailAddress()),String.join(",",email1.getToEmailAddress()),String.join(",",email1.getCcEmailAddress()),String.join(",",email1.getBccEmailAddress()),email1.getSubject(),email1.getBodyHtml(),"");

			 /*}else {
				 
				 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "User Rights Changed", userDetails.getUserId(),"Failed",String.join(",", email1.getFromEmailAddress()),String.join(",",email1.getToEmailAddress()),String.join(",",email1.getCcEmailAddress()),String.join(",",email1.getBccEmailAddress()),email1.getSubject(),email1.getBodyHtml(),result);
			 }*/
			Date todaydate = new Date();
			SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");


		
		}catch(Exception e) {
			e.printStackTrace();
		}
			}
		}).start();
	}
	
	
	
	public static String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}
	
	
	
	
	
	@Override
	public List<Map<String, Object>> getEmployeeModule(String employee,String company) {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_EMP_MODULE,new Object[]{employee,company});

		return rows;
	}
	
	@Override
	public List<Map<String, Object>> getEmployeeRights(String employee,String moduleId,String company) {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_EMP_RIGHTS,new Object[]{employee,moduleId,company});

		return rows;
	}

	@Override
	public UserDetail loadCustomerByUsername(String username) {
		
		int i = 0;
		String userPortStr = "";
		String[] portList = new String[] {};
		UserDetail user = new UserDetail();
		i = jdbcTemplate.queryForInt(UserMasterQueryUtil.Check_Customer_User_Available, new Object[]{username});
		if(i == 1){
		
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_CUST_USER, new Object[] {username });
		
		
		for (Map<String, Object> row : rows) {
			user.setUserId((String) row.get("emp_id"));
			user.setUsername((String) row.get("emp_name"));
			user.setPassword((String) row.get("password"));
			user.setCompanyCode((String) row.get("company_code"));
			user.setCompanyCountry((String) row.get("LOCATION"));
			user.setDepartmentName((String) row.get("DEPT_NAME"));
			user.setDesignationName((String) row.get("DESGN_NAME"));
			user.setEmail((String) row.get("EMAIL_ID"));
			user.setProfileImg(StringUtils.trimToEmpty((String) row.get("PROFILE_IMG")));
			boolean isAgent = false;
					//((String) row.get("login_flag")).equalsIgnoreCase("A") ? true : false;
			user.setAgent(isAgent);
			if (row.get("port") != null) {
				portList = row.get("port").toString().split(",");
			}
		}
		for (String port : portList) {
			userPortStr += "'" + port + "',";
		}
		if (userPortStr.length() > 0){
			userPortStr = userPortStr.substring(0, userPortStr.length() - 1);
		}else{
			userPortStr = "''";
		}
		}
		user.setUserPortList(portList);
		user.setUserPortStr(userPortStr);
		return user;
	}


	@Override
	public List<FormPropertyBean> getCustomerFormPropertyBeanListByFormCode(String formCode) throws CustomException {
		List<FormPropertyBean> lFormPropertyBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_CUTSOMER_FORM_PROPERTY_LIST, new Object[] { formCode });
			for (Map row : rows) {
				FormPropertyBean objFormPropertyBean = new FormPropertyBean();
				objFormPropertyBean.setFormPropertyId(Integer.parseInt(String.valueOf(row.get("FORM_PROPERTY_ID"))));
				objFormPropertyBean.setFormCode((String) row.get("FORM_CODE"));
				objFormPropertyBean.setPropertyCode((String) row.get("PROPERTY_CODE"));
				lFormPropertyBean.add(objFormPropertyBean);
			}
		} catch (Exception e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lFormPropertyBean;
	}

	@Override
	public Integer getCount(String username) {
		Integer value=0;
		try{
			 value = jdbcTemplate.queryForInt(UserMasterQueryUtil.getCount, username);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return value;
	}

	@Override
	public List<Map<String, Object>> getAllCompanyCode(String fromUserId) throws CustomException {
		List<Map<String, Object>> companyCode = jdbcTemplate.queryForList(UserMasterQueryUtil.GET_COMPCODE,new Object[]{fromUserId});

		return companyCode;
	}

	 
	@Override
	public int checkUserLoginCout(String userId) throws CustomException {
		int j = jdbcTemplate.queryForInt(UserMasterQueryUtil.checkUserLoginCout,new Object[] { userId });
		return j;
	}
	
	@Override
	public String insertUserCout(String userId) throws CustomException {
		try {
			jdbcTemplate.update(UserMasterQueryUtil.insertUserCout,new Object[] { userId,"Y"});
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public Integer checkUserCount(String userId) {
		int j = jdbcTemplate.queryForInt(UserMasterQueryUtil.checkUserCount,new Object[] { userId });
		return j;
	}

	@Override
	public Object checkUserLogin(String userId) {
		int j = 0;
		try {
			 j = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM login_policy WHERE user_id = ? AND created_date BETWEEN now() - INTERVAL '30 minutes' AND now() AND login_count = 'Y'",new Object[]{ userId }, Integer.class);

			if (j > 0) {
				jdbcTemplate.update(UserMasterQueryUtil.UpdateSuccessCount, new Object[] {"N",userId});

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return j;
	}

 
		
	}

	

	

	

	 
	 

 