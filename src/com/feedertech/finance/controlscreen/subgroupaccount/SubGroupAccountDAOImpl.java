package com.feedertech.finance.controlscreen.subgroupaccount;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.log4j.spi.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class SubGroupAccountDAOImpl implements SubGroupAccountDAO {

//	private final static Logger LOGGER = LoggerFactory.getLogger(SubGroupAccountDAOImpl.class);
	
	@Autowired
	DataSource dataSource;
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;


	@Override
	public SubGroupAccountResultListBean getGrpHeadDrpDwn() throws CustomException {
		// TODO Auto-generated method stub
		SubGroupAccountResultListBean resultBean = new SubGroupAccountResultListBean();
		List<SelectivityBean> grpHeadList = new ArrayList<>();
		try {
			grpHeadList = jdbcTemplate.query(SubGroupAccountQueryUtil.grpHeadDrpDwn, new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setObjGrpHeadBeanBean(grpHeadList);
			resultBean.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Bank Account List", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public boolean addSubGroupAccount(SubGroupAccountBean objSubGroupAccountBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		boolean isAdded = false;
		String getGrpHeadCode="";
		NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
		try {

			Map<String, Object> subGrpMap = new HashMap<>();

			subGrpMap.put("subGroupName", objSubGroupAccountBean.getSubGroupName());
			subGrpMap.put("grpHeadCode", objSubGroupAccountBean.getGrpHeadCode());
			subGrpMap.put("subGroupDesc", objSubGroupAccountBean.getSubGroupDesc());
			subGrpMap.put("subGroupCode", objSubGroupAccountBean.getSubGroupCode());
			subGrpMap.put("sgType", objSubGroupAccountBean.getSgType());
			subGrpMap.put("createdBy", userId);
         //    String code = objSubGroupAccountBean.setGrpHeadCode(grpHeadCode);
			namedjdbcTemplate.update(SubGroupAccountQueryUtil.sAddSubGroup, subGrpMap);
			getGrpHeadCode = objSubGroupAccountBean.getSubGroupCode();
			for (String sAttributeName : objSubGroupAccountBean.getlAttributes()) {
				jdbcTemplate.update(SubGroupAccountQueryUtil.sInsertSGAccountAttributeMapping, new Object[] { objSubGroupAccountBean.getSubGroupCode(), sAttributeName });
			}

				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(objSubGroupAccountBean, getGrpHeadCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objSubGroupAccountBean, userLog, null);
			
			isAdded = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Add Sub Group Account Master", e);
			throw new CustomException("Error in Add Group Head Master");
		}
		return isAdded;

	}

	@Override
	public List<SubGroupAccountBean> getSubGroupAccountList(int limit, int offset) throws CustomException {
		// TODO Auto-generated method stub
		List<SubGroupAccountBean> subGrpAcctBean = new ArrayList<>();
		BigDecimal subGrpCode;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SubGroupAccountQueryUtil.sGetSubGroup);
			for (Map row : rows) {
				SubGroupAccountBean bean = new SubGroupAccountBean();
				// subGrpCode = new
				// BigDecimal(row.get("subGroupCode").toString());
				bean.setSubGroupCode(row.get("subGroupCode").toString());
				bean.setSubGroupName((String) row.get("subGroupName"));
				bean.setSubGroupDesc((String) row.get("subGroupDesc"));
				String accCode = (String) row.get("groupHeadCode");
				if (accCode.equalsIgnoreCase("A")) {
					accCode = "Asset";
				} else if (accCode.equalsIgnoreCase("L")) {
					accCode = "Liability";
				} else if (accCode.equalsIgnoreCase("EQ")) {
					accCode = "Equity";
				} else if (accCode.equalsIgnoreCase("I")) {
					accCode = "Income";
				} else if (accCode.equalsIgnoreCase("CS")) {
					accCode = "Cost Of Sales";
				} else if (accCode.equalsIgnoreCase("E")) {
					accCode = "Expense";
				} else if (accCode.equalsIgnoreCase("OR")) {
					accCode = "Other Revenue";
				} else if (accCode.equalsIgnoreCase("OE")) {
					accCode = "Other Expenses";
				} else if (accCode.equalsIgnoreCase("FC")) {
					accCode = "Finance Cost";
				}
				bean.setGrpHeadCode(accCode);
				subGrpAcctBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Group Head Master", e);
			throw new CustomException("Error in Get Group Head Master");
		}finally {
			try {
				SubGroupAccountBean beanLog = new SubGroupAccountBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return subGrpAcctBean;
	}

	@Override
	public boolean updateSubGroupAccount(SubGroupAccountBean objSubGroupAccountBean, String userId) throws CustomException {

		boolean isAdded = false;
		String getSubGroupCode="";
		NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		getSubGroupCode = objSubGroupAccountBean.getSubGroupCode();
		SubGroupAccountBean oldBean = getSubGroupAccount(getSubGroupCode);
		try {
			Map<String, Object> subGrpMap = new HashMap<>();

			subGrpMap.put("subGroupName", objSubGroupAccountBean.getSubGroupName());
			subGrpMap.put("groupHeadCode", objSubGroupAccountBean.getGrpHeadCode());
			subGrpMap.put("subGroupDesc", objSubGroupAccountBean.getSubGroupDesc());
			subGrpMap.put("subGroupCode", objSubGroupAccountBean.getSubGroupCode());
			subGrpMap.put("sgType", objSubGroupAccountBean.getSgType());
			subGrpMap.put("modifiedBy", userId);
			namedjdbcTemplate.update(SubGroupAccountQueryUtil.sUpdateSubGroup, subGrpMap);
			jdbcTemplate.update(SubGroupAccountQueryUtil.sDeleteSGAccountAttributeMapping, new Object[] { objSubGroupAccountBean.getSubGroupCode() });
			for (String sAttributeName : objSubGroupAccountBean.getlAttributes()) {
				jdbcTemplate.update(SubGroupAccountQueryUtil.sInsertSGAccountAttributeMapping, new Object[] { objSubGroupAccountBean.getSubGroupCode(), sAttributeName });
			}
			System.out.println();oldBean.getSubGroupName();
		    System.out.println();oldBean.getSubGroupName();
			isAdded = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForUpdate(oldBean, objSubGroupAccountBean, getSubGroupCode, userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldBean, objSubGroupAccountBean, userLog, null);

		}
		
		   
		catch (DataAccessException e) {
			//LOGGER.error("Error in Update Group Head Master", e);
			throw new CustomException("Error in Update Group Head Master");
		}
		return isAdded;

	}

  public boolean deleteSubGroupAccount(SubGroupAccountBean objSubGroupAccountBean ,String userId) throws CustomException {
		boolean isDeleted = false;

		boolean issucces = false;
		try {
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(SubGroupAccountQueryUtil.sDeleteSubGroup, objSubGroupAccountBean.getSubGroupCode());
			isDeleted = true;
			
			int value = 0;
			//UserLog userLog = userlogDao.userLogForDelete(objCustomerBean, objCustomerBean.getCustomerCode(),userDetails.getUserId());
				//auditLogDao.auditLogForDelete(objCustomerBean, userLog, null);
			if (value != 0) {
				issucces = true;
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(objSubGroupAccountBean, objSubGroupAccountBean.getSubGroupCode(), userDetails.getUserId());
			auditLogDao.auditLogForDelete(objSubGroupAccountBean, userLog, null);
		
			
		}
		
  } catch (DataAccessException e) {
		//LOGGER.error("Error in Delete", e);
		throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
	}
	return issucces;
}

	@SuppressWarnings("deprecation")
	@Override
	public String getSubGroupCode(String grpHeadCode, String subGrpHeadCode) throws CustomException {
		System.out.println("grpHeadCode::::::::"+grpHeadCode+"::::subGrpAcctCode:::::::::::"+subGrpHeadCode);
		// TODO Auto-generated method stub
		String subGrpAcctCode = "";
		int iSubGrpAcctCode = 0;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			subGrpAcctCode = jdbcTemplate.queryForObject(SubGroupAccountQueryUtil.GET_SUB_GROUP_CODE, new Object[] { subGrpHeadCode, grpHeadCode }, String.class);
			System.out.println("subGrpAcctCode:::::::::::"+subGrpAcctCode);
			//subGrpAcctCode = String.valueOf(iSubGrpAcctCode);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Group Head Code", e);
			throw new CustomException("Error in Get Group Head Code");
		}
		return subGrpAcctCode;
	}

	@Override
	public List<SubGroupAccountBean> getSubGroupAccountEditData(int subGroupHeadCode) throws CustomException {
		// TODO Auto-generated method stub
		List<SubGroupAccountBean> subGrpAcctBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SubGroupAccountQueryUtil.sGetSubGroupAcctEdit, Integer.toString(subGroupHeadCode));
			for (Map<String, Object> row : rows) {
				SubGroupAccountBean bean = new SubGroupAccountBean();
				bean.setSubGroupCode((String) row.get("subGroupCode"));
				bean.setSubGroupName((String) row.get("subGroupName"));
				bean.setSubGroupDesc((String) row.get("subGroupDesc"));
				bean.setGrpHeadCode((String) row.get("groupHeadCode"));
				bean.setGrpHeadName((String) row.get("groupHeadName"));
				bean.setSgType((String) row.get("sgType"));

				List<String> lAttributes = new ArrayList<>();
				List<Map<String, Object>> attributesrows = jdbcTemplate.queryForList(SubGroupAccountQueryUtil.sGetSGAccountAttributeMapping, new Object[] { Integer.toString(subGroupHeadCode) });
				for (Map<String, Object> eachrow : attributesrows) {
					lAttributes.add(eachrow.get("attributeName").toString());
				}

				bean.setlAttributes(lAttributes);
				subGrpAcctBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Group Head Master", e);
			throw new CustomException("Error in Get Group Head Master");
		}
		return subGrpAcctBean;
	}
	
	
	public SubGroupAccountBean getSubGroupAccount(String subGroupCode) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(subGroupCode);
			SubGroupAccountBean SubGroupAccountBean = jdbcTemplate.queryForObject(SubGroupAccountQueryUtil.sGetSubGroups, new Object[] { subGroupCode },
					new BeanPropertyRowMapper<>(SubGroupAccountBean.class));
			return SubGroupAccountBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting currency");
		}
	}

	@Override
	public boolean deleteSubGroupAccount(String subGroupHeadCode) throws CustomException {
		boolean isDeleted = false;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(SubGroupAccountQueryUtil.sDeleteSubGroup, subGroupHeadCode);
			isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Group Head Master", e);
			throw new CustomException("Error in Delete Group Head Master");
		}

		return isDeleted;

	}
	
	
	@Override
	public List<SubGroupAccountBean> getAccountcode(String subgroup) throws Exception {
		

		// TODO Auto-generated method stub
		List<SubGroupAccountBean> subGrpAcctBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(subgroup))) {
			String accCode = jdbcTemplate.queryForObject(SubGroupAccountQueryUtil.sGetaccountcode, new Object[] {subgroup},String.class);
			SubGroupAccountBean bean = new SubGroupAccountBean();
			bean.setGrpHeadCode(accCode);
			subGrpAcctBean.add(bean);
			}
			
		} catch (DataAccessException e) {
			
			throw new CustomException("Error in Get Group Head Master");
		}
		return subGrpAcctBean;
	}


  }
	
	
	
	
