package com.feedertech.finance.controlscreen.accounthead;

import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.attributes.AttributeBean;
import com.feedertech.master.country.CommonMsgUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.vessel.VesselMasterMsgUtil;

@Repository
public class AccountHeadMasterDAOImpl implements AccountHeadMasterDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AccountHeadMasterDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	@Override
	public boolean addAcctHeadMaster(AccountHeadMasterBean objSubGroupAccountBean, String userId) throws CustomException {
		int val = 1;
		boolean isSuccess = false;
		String acctHeadStatus = "", result = "",mand = "";
		try {

			String subGroupCode = objSubGroupAccountBean.getSubGroupAccountCode();

			/*String acctHeadCode = "" + subGroupCode + "";
			String acctHeadCodeLike = "" + subGroupCode + "%";
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int subGroupID = Integer.valueOf(subGroupCode);
			int ghc = Math.abs(subGroupID) % 10;

			if (ghc > 0) {
				result = jdbcTemplate.queryForObject(AccountHeadMasterQueryUtil.AUTOGENERATE_OF_ACCT_HEAD_CODE_WITHOUT_ZERO,
						new Object[] { acctHeadCode, acctHeadCodeLike }, String.class);
			} else {
				result = jdbcTemplate.queryForObject(AccountHeadMasterQueryUtil.AUTOGENERATE_OF_ACCT_HEAD_CODE_WITH_ZERO,
						new Object[] { acctHeadCode, acctHeadCodeLike }, String.class);
			}*/

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AccountHeadMasterQueryUtil.AUTOGENERATE_OF_ACCT_HEAD_CODE,
					new Object[] { subGroupCode });

			if (rows.size() < 0) {
				result = subGroupCode + "0000";
			} else {
				for (Map row : rows) {
					result = (String) row.get("ACCT_CODE");
				}
			}

			if(result == "null" || "null".equalsIgnoreCase(result) || result ==null)
				result = subGroupCode + "0000";
			
			int iLastAccountCode = Integer.parseInt(result);
			int iNewAccountCode = iLastAccountCode + 1;
			String convResult = String.valueOf(iNewAccountCode);
			String AcctHeadCode = convResult;
			String AcctHeadName = objSubGroupAccountBean.getAccountHeadName();
			String desc = objSubGroupAccountBean.getDescription();
			String type = objSubGroupAccountBean.getType();
			String financialYearId = getFinancialYearId();
			String currencyCode = objSubGroupAccountBean.getCurrencyCode();
			String isActive = objSubGroupAccountBean.getAcctHeadStatus();
			String serviceType = objSubGroupAccountBean.getServiceType();
			String gucoa = objSubGroupAccountBean.getGucoa();
			objSubGroupAccountBean.setSubGroupAccountCode(subGroupCode);
			if (isActive == "true") {
				acctHeadStatus = "Y";
			} else {
				acctHeadStatus = "N";
			}

			val = jdbcTemplate.update(AccountHeadMasterQueryUtil.sInsertSubGroup,
					new Object[] { AcctHeadCode, subGroupCode, AcctHeadName, desc, type, userId, currencyCode, financialYearId, acctHeadStatus,serviceType,objSubGroupAccountBean.getCompanyName(),objSubGroupAccountBean.getSubGroupCode(),gucoa});
			for (String sAttributeName : objSubGroupAccountBean.getlAttributes()) {
				val = jdbcTemplate.update(AccountHeadMasterQueryUtil.sInsertAccountAttributeMapping, new Object[] { AcctHeadCode, sAttributeName,objSubGroupAccountBean.getIsMandatory() });
			}
			
			if (val > 0) {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(objSubGroupAccountBean, subGroupCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objSubGroupAccountBean, userLog, null);
			}
			isSuccess = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCostCentre", e);

		}
		return isSuccess;
	}

	private String getFinancialYearId() {

		String sFinYearId = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AccountHeadMasterQueryUtil.GET_FIN_YEAR_ID);
			for (Map row : rows) {
				sFinYearId = (String) row.get("FIN_YEAR_ID");
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Financial Year Id", e);
		}
		return sFinYearId;
	}

	@Override
	public AccountHeadMasterBean getAccountHeadValues(int iAccountCode) throws CustomException {
		AccountHeadMasterBean objBean = new AccountHeadMasterBean();
		String isActive = "",mand = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { iAccountCode };
			objBean = jdbcTemplate.queryForObject(AccountHeadMasterQueryUtil.sEditAccHeadValues, new Object[]{Integer.toString(iAccountCode),Integer.toString(iAccountCode)},
					new BeanPropertyRowMapper<>(AccountHeadMasterBean.class));
			if (objBean.getAcctHeadStatus().equalsIgnoreCase("Y")) {
				isActive = "true";
			} else if (objBean.getAcctHeadStatus().equalsIgnoreCase("N")) {
				isActive = "false";
			} else {
				isActive = "false";
			}
			objBean.setAcctHeadStatus(isActive);

			objBean.setEdit(true);
			List<String> lAttributes = new ArrayList<>();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AccountHeadMasterQueryUtil.GETACCOUNTATTRIBUTEMAPPING,
					new Object[] { Integer.toString(iAccountCode) });
			for (Map<String, Object> eachrow : rows) {
				lAttributes.add(eachrow.get("attributeName").toString());
			}

			objBean.setlAttributes(lAttributes);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getList", e);
			throw new CustomException(VesselMasterMsgUtil.ERROR_ADD);
		}
		return objBean;
	}

	@Override
	public boolean updateAcctHeadMaster(AccountHeadMasterBean objAccountHeadMasterBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean issucces = false;
		int value = 1;
		String acctHeadStatus = "", sAccountHeadCode = "",mand = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			sAccountHeadCode = objAccountHeadMasterBean.getAccountHeadCode();		
			AccountHeadMasterBean objAccountHeadMasterBeanOld = getAccountHeadValue(sAccountHeadCode);

			String isActive = objAccountHeadMasterBean.getAcctHeadStatus();
			if (isActive.equals("true")) {
				acctHeadStatus = "Y";
			} else {
				acctHeadStatus = "N";
			}

			Object[] params = new Object[] { objAccountHeadMasterBean.getAccountHeadName(), objAccountHeadMasterBean.getDescription(),
					objAccountHeadMasterBean.getType(), objAccountHeadMasterBean.getCurrencyCode(),objAccountHeadMasterBean.getServiceType(), acctHeadStatus,userId,objAccountHeadMasterBean.getCompanyName(),objAccountHeadMasterBean.getSubGroupCode(),objAccountHeadMasterBean.getGucoa(),sAccountHeadCode };
			value = jdbcTemplate.update(AccountHeadMasterQueryUtil.sUpdateSubGroup, params);
			value = jdbcTemplate.update(AccountHeadMasterQueryUtil.sDeleteAccountAttributeMapping,
					new Object[] { objAccountHeadMasterBean.getAccountHeadCode() });
			for (String sAttributeName : objAccountHeadMasterBean.getlAttributes()) {
				value = jdbcTemplate.update(AccountHeadMasterQueryUtil.sInsertAccountAttributeMapping,
						new Object[] { objAccountHeadMasterBean.getAccountHeadCode(), sAttributeName,objAccountHeadMasterBean.getIsMandatory() });
			}
		
			System.out.println("Update Value" + value);
			issucces = true;
			
				UserLog userLog = userlogDao.userLogForUpdate(objAccountHeadMasterBeanOld, objAccountHeadMasterBean, sAccountHeadCode, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objAccountHeadMasterBeanOld, objAccountHeadMasterBean, userLog, null);
								
		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public List<AccountHeadMasterBean> getAcctHeadMasterList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<AccountHeadMasterBean> lSubGroupAccountBeanBean = jdbcTemplate.query(AccountHeadMasterQueryUtil.sAccountHeadList,
					new BeanPropertyRowMapper<>(AccountHeadMasterBean.class));
			return lSubGroupAccountBeanBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				AccountHeadMasterBean beanLog = new AccountHeadMasterBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}

	@Override
	public AccountHeadMasterResultBean getSubGroupHead() {
		AccountHeadMasterResultBean resultBean = new AccountHeadMasterResultBean();
		List<AccountHeadMasterBean> subGroupHeadList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			subGroupHeadList = jdbcTemplate.query(AccountHeadMasterQueryUtil.sGroupHeadDropDown,
					new BeanPropertyRowMapper<>(AccountHeadMasterBean.class));
			resultBean.setSubGroupHeadList(subGroupHeadList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public boolean deleteAcctHeadMaster(String subGrpAcctCode) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			AccountHeadMasterBean objAccountHeadMasterBean = getAccountHeadValue(subGrpAcctCode);
			value = jdbcTemplate.update(AccountHeadMasterQueryUtil.sDeleteSubGroupAccount, subGrpAcctCode);
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(objAccountHeadMasterBean, objAccountHeadMasterBean.getSubGroupAccountCode(), userDetails.getUserId());
				auditLogDao.auditLogForDelete(objAccountHeadMasterBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return issucces;
	}

	@Override
	public List<AttributeBean> getAttributeList() {
		List<AttributeBean> lAttributeList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lAttributeList = jdbcTemplate.query(AccountHeadMasterQueryUtil.sAttributeList,
					new BeanPropertyRowMapper<>(AttributeBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
		}
		return lAttributeList;
	}

	@Override
	public List<String> getSGAttributeList(String sSubGroupCode) {
		List<String> lAttributeList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AccountHeadMasterQueryUtil.sGetSGAccountAttributeMapping,
					new Object[] { sSubGroupCode });
			for (Map<String, Object> eachrow : rows) {
				lAttributeList.add(eachrow.get("attributeName").toString());
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
		}
		return lAttributeList;
	}
	
	@Override
	public AccountHeadMasterResultBean getSubGroupHeadsgrp() {
		AccountHeadMasterResultBean resultBean = new AccountHeadMasterResultBean();
		List<AccountHeadMasterBean> subGroupHeadList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			subGroupHeadList = jdbcTemplate.query(AccountHeadMasterQueryUtil.sGroupDropDown,
					new BeanPropertyRowMapper<>(AccountHeadMasterBean.class));
			resultBean.setSubGroupList(subGroupHeadList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
		
	public AccountHeadMasterBean getAccountHeadValue(String AccountHeadCode) throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(AccountHeadCode);
			AccountHeadMasterBean accountHeadMasterBean = jdbcTemplate.queryForObject(AccountHeadMasterQueryUtil.sEditAccHeadValues, new Object[] { AccountHeadCode,AccountHeadCode },
					new BeanPropertyRowMapper<>(AccountHeadMasterBean.class));
			return accountHeadMasterBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting accountheadvalues");
		}
	}
	
	@Override
	public boolean checkAccHeadNameExist(AccountHeadMasterBean accountHeadMasterBean) throws CustomException {

		boolean isDuplicate = false;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				int i = jdbcTemplate.queryForObject(AccountHeadMasterQueryUtil.CHECK_ACC_HEAD_NAME,
						new Object[] { accountHeadMasterBean.getAccountHeadName()}, Integer.class);
				if (i > 0) {
					isDuplicate = true;
				} else {
					isDuplicate = false;
				}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in checkCustomerExist", e);
			throw new CustomException(CommonMsgUtil.ERROR_CHECK_DUP);
		}

		return isDuplicate;
	}

}
