package com.feedertech.finance.tax.tds.tdsnature;

import java.util.ArrayList;
import java.util.List;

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
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class TdsNatureDAOImpl implements TdsNatureDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TdsNatureDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<TdsNatureBean> getTdsNatureList() throws CustomException {
		List<TdsNatureBean> tdsNatureBeanList = new ArrayList<TdsNatureBean>();

		try {

			tdsNatureBeanList = jdbcTemplate.query(TdsNatureQueryUtil.TDSNATURE_LIST, new BeanPropertyRowMapper<TdsNatureBean>(TdsNatureBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsNatureDAOImpl get tdsnature list");
		}
		return tdsNatureBeanList;
	}

	@Override
	public boolean save(TdsNatureBean tdsNatureBeanObj) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			String tdsNatureCode = jdbcTemplate.queryForObject(TdsNatureQueryUtil.GENERATE_TDSNATURE_ID, String.class);
			System.out.println("tds Code-" + tdsNatureCode);
			tdsNatureBeanObj.setNatureCode(tdsNatureCode);
			jdbcTemplate.update(TdsNatureQueryUtil.SAVE_TDSNATURE, tdsNatureCode, tdsNatureBeanObj.getNature(), tdsNatureBeanObj.getSection(), tdsNatureBeanObj.getCompanyTax(), tdsNatureBeanObj.getIndividualTax(), tdsNatureBeanObj.getCompanySurcharge(), tdsNatureBeanObj.getIndividualSurcharge(), tdsNatureBeanObj.getCompanyEduCess(), tdsNatureBeanObj.getIndividualEduCess(), tdsNatureBeanObj.getUserId());
			isSuccess = true;
			UserLog userLog = userlogDao.userLogForInsert(tdsNatureBeanObj, tdsNatureCode, userDetails.getUserId());
			auditLogDao.auditLogForInsert(tdsNatureBeanObj, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsNatureDAOImpl get tdsnature list");
		}
		return isSuccess;
	}

	@Override
	public TdsNatureBean edit(String tdsNatureCode) throws CustomException {
		boolean isSuccess = false;
		TdsNatureBean tdsNatureBean = null;
		try {
			tdsNatureBean = jdbcTemplate.queryForObject(TdsNatureQueryUtil.EDIT_TDSNATURE, new Object[] { tdsNatureCode }, new BeanPropertyRowMapper<TdsNatureBean>(TdsNatureBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsNatureDAOImpl get tdsnature list");
		}
		return tdsNatureBean;
	}

	@Override
	public boolean updateTds(TdsNatureBean tdsNatureBeanObj) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			TdsNatureBean oldTdsNatureBean = edit(tdsNatureBeanObj.getNatureCode());
			jdbcTemplate.update(TdsNatureQueryUtil.UPDATE_TDSNATURE, tdsNatureBeanObj.getNature(), tdsNatureBeanObj.getSection(), tdsNatureBeanObj.getCompanyTax(), tdsNatureBeanObj.getIndividualTax(), tdsNatureBeanObj.getCompanySurcharge(), tdsNatureBeanObj.getIndividualSurcharge(), tdsNatureBeanObj.getCompanyEduCess(), tdsNatureBeanObj.getIndividualEduCess(), tdsNatureBeanObj.getUserId(), tdsNatureBeanObj.getNatureCode());
			isSuccess = true;
			UserLog userLog = userlogDao.userLogForUpdate(oldTdsNatureBean, tdsNatureBeanObj, tdsNatureBeanObj.getNatureCode(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldTdsNatureBean, tdsNatureBeanObj, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsNatureDAOImpl get tdsnature list");
		}
		return isSuccess;
	}

	@Override
	public boolean deleteTdsNature(String tdsNatureCode) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			TdsNatureBean oldTdsNatureBean = edit(tdsNatureCode);
			jdbcTemplate.update(TdsNatureQueryUtil.DELETE_TDSNATURE, tdsNatureCode);
			isSuccess = true;
			UserLog userLog = userlogDao.userLogForDelete(oldTdsNatureBean, tdsNatureCode, userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldTdsNatureBean, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsNatureDAOImpl get tdsnature list");
		}
		return isSuccess;
	}

}
