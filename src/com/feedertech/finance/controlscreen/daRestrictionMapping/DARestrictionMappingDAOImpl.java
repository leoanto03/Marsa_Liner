package com.feedertech.finance.controlscreen.daRestrictionMapping;

import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.google.common.base.Joiner;

@Repository
public class DARestrictionMappingDAOImpl implements DARestrictionMappingDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public DARestrictionMappingResultBean getVendorList() {
		DARestrictionMappingResultBean resultBean = new DARestrictionMappingResultBean();
		List<DARestrictionMappingBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(DARestrictionMappingQueryUtil.sVendorDropDown, new BeanPropertyRowMapper<>(DARestrictionMappingBean.class));
			resultBean.setVendorList(companyList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			// LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}
	
	@Override
	public List getChargesList() {
		List lDABean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DARestrictionMappingQueryUtil.sChargeDropDown);

			for (Map row : rows) {
				DARestrictionMappingBean bean = new DARestrictionMappingBean();
				bean.setChargeId((String) row.get("charge_name"));
				bean.setChargeName((String) row.get("charge_name"));
				lDABean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getEmployee", e);
		}
		return lDABean;
	}
	
	@Override
	public DARestrictionMappingResultBean add(DARestrictionMappingBean objDARestrictionMappingBean) throws CustomException {
		DARestrictionMappingResultBean objDARestrictionMapping = new DARestrictionMappingResultBean();
		int val = 1;
		List<String> mulPortVal = objDARestrictionMappingBean.getMulPort();
		try {
			String vendorCode = objDARestrictionMappingBean.getVendorCode();
			String portStr = Joiner.on(",").join(mulPortVal);
			int count = jdbcTemplate.queryForObject(DARestrictionMappingQueryUtil.getVendorAcctCodeCount, new Object[] { vendorCode.trim() }, Integer.class);
			int count1 = jdbcTemplate.queryForObject(DARestrictionMappingQueryUtil.getVendorCodeExists, new Object[] { vendorCode.trim() }, Integer.class);
			if (count > 0) {
				if (count1 == 0) {
					String query1 = jdbcTemplate.queryForObject(DARestrictionMappingQueryUtil.getVendorAcctCode, new Object[] { vendorCode.trim() }, String.class);
					int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { vendorCode.trim(), query1.trim(), portStr.trim() };
					val = jdbcTemplate.update(DARestrictionMappingQueryUtil.sAddVendorChargeMap, params, types);
					objDARestrictionMapping.setSuccess(true);
				} else {
					objDARestrictionMapping.setMessage("This Vendor already exists. Kindly try to update.");
				}
			} else {
				objDARestrictionMapping.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDARestrictionMapping;
	}
	
	@SuppressWarnings("deprecation")
	@Override
	public List<DARestrictionMappingBean> getList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<DARestrictionMappingBean> lDARestrictionMappingBean = jdbcTemplate.query(DARestrictionMappingQueryUtil.getVendorPortMapList,
					new BeanPropertyRowMapper<>(DARestrictionMappingBean.class));
			auditLogDao.auditLogForInsertList(new Object(), "F3762", "", "LIST");
			return lDARestrictionMappingBean;
		} catch (DataAccessException e) {
			// LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}
	
	@Override
	public DARestrictionMappingBean getEdit(String vendorCode) throws CustomException {
		DARestrictionMappingBean objBean = new DARestrictionMappingBean();
		try {
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { vendorCode };
			Map row = jdbcTemplate.queryForMap(DARestrictionMappingQueryUtil.sEdit, params, types);

			objBean.setVendorCode((String) row.get("vendorCode"));
			objBean.setVendorName((String) row.get("vendorName"));
			String chargesList = (String) row.get("charges");
			if (StringUtils.isNotBlank(chargesList)) {
				String arrass[] = chargesList.split(",");
				List alresult = new ArrayList();
				for (int i = 0; i < arrass.length; i++) {
					alresult.add(arrass[i]);
				}
				objBean.setMulPort(alresult);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}
	
	@Override
	public boolean update(DARestrictionMappingBean objDARestrictionMappingBean) throws CustomException {
		boolean issucces = false;
		int val = 0;
		List<String> mulPortVal = objDARestrictionMappingBean.getMulPort();
		try {
			String vendorCode = objDARestrictionMappingBean.getVendorCode();
			String portStr = Joiner.on(",").join(mulPortVal);
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { portStr, vendorCode };
			val = jdbcTemplate.update(DARestrictionMappingQueryUtil.sUpdate, params, types);
			issucces = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return issucces;
	}
	
	@Override
	public boolean delete(String vendorCode) throws CustomException {
		boolean issucces = false;
		int val = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			val = jdbcTemplate.update(DARestrictionMappingQueryUtil.delete, vendorCode);
			if (val != 0) {
				issucces = true;
			} else {
				issucces = false;
			}
		} catch (DataAccessException e) {
			// LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}
}
