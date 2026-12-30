package com.feedertech.finance.controlscreen.taxCharges;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.ErrorMessage;
import com.feedertech.master.user.UserDetail;

@Repository
public class TaxChargeDAOImpl implements TaxChargeDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TaxChargeDAOImpl.class);

	@Autowired
	DataSource dataSource;
//	@Autowired
//	AuditLogDAO auditLogDao;
//
//	@Autowired
//	UserLogDAO userlogDao;
	
	

	
	
	
	
	

	@Override
	public List<TaxChargeBean> getTaxList() throws CustomException {
		List<TaxChargeBean> taxchargeBean = new ArrayList<TaxChargeBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			taxchargeBean = jdbcTemplate.query(TaxChargeQueryUtil.SELECT_TAX_LIST, new BeanPropertyRowMapper<TaxChargeBean>(TaxChargeBean.class));
			return taxchargeBean;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getList", e);
			throw new CustomException(ErrorMessage.ERROR_LIST);
		}
	}

	@Override
	public TaxChargeResultBean getValueList() throws CustomException {
		TaxChargeResultBean objmanageTaxResultBean = new TaxChargeResultBean();
		List<TaxChargeBean> valueList = new ArrayList<TaxChargeBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			valueList = jdbcTemplate.query(TaxChargeQueryUtil.SELECT_VALUE_LIST, new BeanPropertyRowMapper<TaxChargeBean>(TaxChargeBean.class));

			objmanageTaxResultBean.setValueList(valueList);
			objmanageTaxResultBean.setSuccess(true);

			return objmanageTaxResultBean;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getMethodList", e);
			throw new CustomException(ErrorMessage.ERROR_LIST);
		}
	}

	@Override
	public TaxChargeResultBean getTypeList() throws CustomException {
		TaxChargeResultBean objmanageTaxResultBean = new TaxChargeResultBean();
		List<TaxChargeBean> typeList = new ArrayList<TaxChargeBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			typeList = jdbcTemplate.query(TaxChargeQueryUtil.SELECT_TYPE_LIST, new BeanPropertyRowMapper<TaxChargeBean>(TaxChargeBean.class));

			objmanageTaxResultBean.setTypeList(typeList);

			objmanageTaxResultBean.setSuccess(true);

			return objmanageTaxResultBean;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTypeList", e);
			throw new CustomException(ErrorMessage.ERROR_LIST);
		}
	}

	@Override
	public TaxChargeResultBean getSubTaxList() throws CustomException {
		TaxChargeResultBean objmanageTaxResultBean = new TaxChargeResultBean();
		List<TaxChargeBean> subTaxList = new ArrayList<TaxChargeBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			subTaxList = jdbcTemplate.query(TaxChargeQueryUtil.SELECT_SUBTAX_LIST, new BeanPropertyRowMapper<TaxChargeBean>(TaxChargeBean.class));

			objmanageTaxResultBean.setSubTaxList(subTaxList);

			objmanageTaxResultBean.setSuccess(true);

			return objmanageTaxResultBean;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTypeList", e);
			throw new CustomException(ErrorMessage.ERROR_LIST);
		}
	}

	@Override
	public TaxChargeResultBean insertManageTax(TaxChargeBean taxchargeBean) throws CustomException {
		TaxChargeResultBean objBean = new TaxChargeResultBean();
		boolean isSuccess = false;
		double taxAmount = 0;
		double taxAmount1 = 0;
		NamedParameterJdbcTemplate namedParameterJdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
		int taxId = 0;
		Integer subTaxId1 = taxchargeBean.getSubTaxId();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			Map<String, Object> manageTaxMap = new HashMap<String, Object>();
			Integer method = taxchargeBean.getTaxMethodId();
			taxAmount = taxchargeBean.getTaxMethodAmount();
			if (method == 9) {
				manageTaxMap.put("taxPercentage", taxAmount);
				manageTaxMap.put("taxFixedAmount", taxAmount1);
			} else {
				manageTaxMap.put("taxPercentage", taxAmount1);
				manageTaxMap.put("taxFixedAmount", taxAmount);
			}
			manageTaxMap.put("taxId", taxchargeBean.getTaxId());
			manageTaxMap.put("code", taxchargeBean.getCode());
			manageTaxMap.put("taxName", taxchargeBean.getTaxName());
			manageTaxMap.put("taxMethodId", taxchargeBean.getTaxMethodId());

			manageTaxMap.put("taxTypeId", taxchargeBean.getTaxTypeId());
			manageTaxMap.put("taxAccount", taxchargeBean.getTaxAccount());
			manageTaxMap.put("isActive", taxchargeBean.isIsactive());
			manageTaxMap.put("fromDate", taxchargeBean.getFromDate());
			manageTaxMap.put("toDate", taxchargeBean.getToDate());
			manageTaxMap.put("currency", taxchargeBean.getCurrency());
			
			taxchargeBean.setTableName("tax");
			taxchargeBean.setFormCode("F5034");
			
			int j = jdbcTemplate.queryForObject(TaxChargeQueryUtil.CHECK_COUNT_TAX_code, new Object[] { taxchargeBean.getCode().toLowerCase() }, Integer.class);
			int i = jdbcTemplate.queryForObject(TaxChargeQueryUtil.CHECK_COUNT_TAX_name, new Object[] { taxchargeBean.getTaxName().toLowerCase() }, Integer.class);

			if (i == 0 && j == 0) {

				namedParameterJdbcTemplate.update(TaxChargeQueryUtil.INSERT_TAX, manageTaxMap);
				 
				 taxId = jdbcTemplate.queryForObject(TaxChargeQueryUtil.select_previous_id,Integer.class);
				isSuccess = true;
				objBean.setSuccess(true);
//				 userlogDao.userLogForInsert(taxchargeBean, taxId + "", userDetails.getUserId());
				
			} else if (i == 0 && j == 1) {
				objBean.setErrors("Tax Code Already Exists");
				objBean.setSuccess(false);
			} else if (i == 1 && j == 0) {
				objBean.setErrors("Tax Name Already Exists");
				objBean.setSuccess(false);
			} else if (i == 1 && j == 1) {
				objBean.setErrors("Tax Name and Tax Code Already Exists");
				objBean.setSuccess(false);
			}
			
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getManageSubTax", e);
			throw new CustomException(ErrorMessage.ERROR_ADD);
		}
		if (isSuccess) {
//			HashMap<String, Object> manageTaxMap = new HashMap<String, Object>();
//			manageTaxMap.put("taxId", taxId);
//			manageTaxMap.put("subTaxId", taxchargeBean.getSubTaxId());
//			namedParameterJdbcTemplate.update(TaxChargeQueryUtil.INSERT_TAX_SUBTAX, manageTaxMap);

		}
		return objBean;
	}

	@Override
	public boolean deleteTax(Integer taxId) throws CustomException {
		boolean isSuccess = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			TaxChargeBean taxcharge = new TaxChargeBean();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			taxcharge.setTableName("tax");
			taxcharge.setFormCode("F5034");

				isSuccess = true;
			jdbcTemplate.update(TaxChargeQueryUtil.DELETE_TAX, taxId);
//			 userlogDao.userLogForDelete(taxcharge, taxId + "", userDetails.getUserId());

		} catch (DataAccessException e) {
			//LOGGER.error("Error in delete", e);
			throw new CustomException(ErrorMessage.ERROR_DELETE);
		}

		return isSuccess;

	}

	@Override
	public TaxChargeBean editManageTax(Integer taxId) throws CustomException {
		TaxChargeBean objManageTax = new TaxChargeBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			objManageTax = jdbcTemplate.queryForObject(TaxChargeQueryUtil.SELECT_EDIT_LIST, new Object[] { taxId }, new BeanPropertyRowMapper<TaxChargeBean>(TaxChargeBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in editDetails", e);
		}
		return objManageTax;
	}

	@Override
	public boolean updateManageTax(TaxChargeBean taxchargeBean) throws CustomException {
		boolean isSuccess = false;
		double taxAmount = 0;
		double taxAmount1 = 0;
		Integer taxId1 = taxchargeBean.getTaxId();
		Integer subTaxId1 = taxchargeBean.getSubTaxId();
		NamedParameterJdbcTemplate namedParameterJdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		
		TaxChargeBean taxoldchargebean = editManageTax(taxchargeBean.getTaxId());

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map<String, Object> manageTaxMap = new HashMap<String, Object>();
			Integer method = taxchargeBean.getTaxMethodId();
			taxAmount = taxchargeBean.getTaxMethodAmount();
			if (method == 9) {
				manageTaxMap.put("taxPercentage", taxAmount);
				manageTaxMap.put("taxFixedAmount", taxAmount1);
			} else {
				manageTaxMap.put("taxPercentage", taxAmount1);
				manageTaxMap.put("taxFixedAmount", taxAmount);
			}
			manageTaxMap.put("taxId", taxchargeBean.getTaxId());
			manageTaxMap.put("code", taxchargeBean.getCode());
			manageTaxMap.put("taxName", taxchargeBean.getTaxName());
			manageTaxMap.put("taxMethodId", taxchargeBean.getTaxMethodId());

			manageTaxMap.put("taxTypeId", taxchargeBean.getTaxTypeId());
			manageTaxMap.put("taxAccount", taxchargeBean.getTaxAccount());
			manageTaxMap.put("isActive", taxchargeBean.isIsactive());
			manageTaxMap.put("fromDate", taxchargeBean.getFromDate());
			manageTaxMap.put("toDate", taxchargeBean.getToDate());
			manageTaxMap.put("currency", taxchargeBean.getCurrency());
			
			taxchargeBean.setTableName("tax");//for adding table
			taxchargeBean.setFormCode("F5034");//for adding formcode

			int i = namedParameterJdbcTemplate.update(TaxChargeQueryUtil.UPDATE_TAX, manageTaxMap);
			if (i > 0)
				isSuccess = true;

			if (isSuccess) {
				HashMap<String, Object> manageSubTaxMap = new HashMap<String, Object>();
				manageSubTaxMap.put("taxId", taxId1);
				manageSubTaxMap.put("subTaxId", taxchargeBean.getSubTaxId());
				namedParameterJdbcTemplate.update(TaxChargeQueryUtil.DELETE_TAX_SUBTAX, manageSubTaxMap);
				int idtl = namedParameterJdbcTemplate.update(TaxChargeQueryUtil.INSERT_TAX_SUBTAX, manageSubTaxMap);
				if (idtl > 0)
					isSuccess = true;
//				userlogDao.userLogForUpdate(taxoldchargebean,taxchargeBean, taxchargeBean.getTaxId() + "", userDetails.getUserId());
				
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getManageSubTax", e);
		}

		return isSuccess;
	}

	@Override
	public TaxChargeResultBean getAcctList(String subGrp) {
		TaxChargeResultBean objmanageTaxResultBean = new TaxChargeResultBean();
		List<SelectivityBean> accountList = new ArrayList<SelectivityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			accountList = jdbcTemplate.query(TaxChargeQueryUtil.ACCT_HEAD_COMBO, new Object[] {}, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			objmanageTaxResultBean.setAcctList(accountList);
			objmanageTaxResultBean.setSuccess(true);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTypeList", e);
		}
		return objmanageTaxResultBean;
	}

	@Override
	public String checkAccount(int taxTypeId, String formCode) {
		String acctCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (formCode.equalsIgnoreCase("tax"))
				acctCode = jdbcTemplate.queryForObject(TaxChargeQueryUtil.TAX_ACCT_HEAD, new Object[] { taxTypeId }, String.class);
			else
				acctCode = jdbcTemplate.queryForObject(TaxChargeQueryUtil.SUB_TAX_ACCT_HEAD, new Object[] { taxTypeId }, String.class);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTypeList", e);
		}
		return acctCode;
	}

	@Override
	public TaxChargeBean getChildTaxDetails(int subTaxId) {
		TaxChargeBean taxchargeBean = new TaxChargeBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			taxchargeBean = jdbcTemplate.queryForObject(TaxChargeQueryUtil.SELECT_CHILD_TAX_DETAILS, new Object[] { subTaxId }, new BeanPropertyRowMapper<TaxChargeBean>(TaxChargeBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getList", e);
		}

		return taxchargeBean;
	}
	

}
