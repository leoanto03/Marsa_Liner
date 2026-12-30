package com.feedertech.master.consignee;

import java.sql.Types;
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
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class ConsigneeDAOImpl implements ConsigneeDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ConsigneeDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@SuppressWarnings("deprecation")
	@Override
	public boolean addconsignee(ConsigneeBean objConsigneeBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 1;
		boolean isSuccess = false;
		String getConsigneeIdAutoIncrement = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map parameters = new HashMap();

			getConsigneeIdAutoIncrement = jdbcTemplate.queryForObject(ConsigneeQueryUtill.getConsigneeIdAutoIncrement, String.class);
			/* String conId = objConsigneeBean.getConId(); */
			String conName = objConsigneeBean.getConName().trim().toUpperCase();
			String consigneedetail = objConsigneeBean.getConsigneedetail().trim().toUpperCase();
			String isActive = objConsigneeBean.getIsActive().trim().toUpperCase();
			val = jdbcTemplate.update(ConsigneeQueryUtill.sAddConsignee, new Object[] { getConsigneeIdAutoIncrement.trim().toUpperCase(), conName.trim().toUpperCase(), consigneedetail.trim().toUpperCase(), isActive });
			isSuccess = true;
			UserLog userLog = userlogDao.userLogForInsert(objConsigneeBean, getConsigneeIdAutoIncrement.trim().toUpperCase(), userDetails.getUserId());
			auditLogDao.auditLogForInsert(objConsigneeBean, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCostCentre", e);

		}
		return isSuccess;
	}

	@Override
	public List<ConsigneeBean> getConsigneeList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<ConsigneeBean> lConsigneeBean = jdbcTemplate.query(ConsigneeQueryUtill.sGetConsigneeValues, new BeanPropertyRowMapper<ConsigneeBean>(ConsigneeBean.class));
		
			try {
				ConsigneeBean beanLog = new ConsigneeBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
			return lConsigneeBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public boolean deleteConfigee(String conId) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		ConsigneeBean oldConsigneeBean =  getOld(conId);
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			value = jdbcTemplate.update(ConsigneeQueryUtill.sDeleteConsigneeDetail, conId);

			if (value != 0) {
				issucces = true;	
				UserLog userLog = userlogDao.userLogForDelete(oldConsigneeBean, conId, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldConsigneeBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	// update

	@Override
	public boolean updateConsignee(ConsigneeBean objConsigneeBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0;
		String getConId = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ConsigneeBean oldConsigneeBean =  getOld(objConsigneeBean.getConId());
			getConId = objConsigneeBean.getConId();
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { objConsigneeBean.getConName(), objConsigneeBean.getConsigneedetail(), objConsigneeBean.getIsActive(), getConId };

			value = jdbcTemplate.update(ConsigneeQueryUtill.sUpdateconsignee, params, types);
			System.out.println("Update Value" + value);
			if (value != 0) {
				issucces = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldConsigneeBean, objConsigneeBean, getConId, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldConsigneeBean, objConsigneeBean, userLog, null);
			}
		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	public ConsigneeBean getOld(String Id) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ConsigneeBean currencyBean = jdbcTemplate.queryForObject(ConsigneeQueryUtill.sGetConsigneeValuesold, new Object[] { Id },
					new BeanPropertyRowMapper<ConsigneeBean>(ConsigneeBean.class));
			return currencyBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting currency");
		}
	}

}
