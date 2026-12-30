package com.feedertech.master.financialYear;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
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

import com.feedertech.commercial.bunkerRate.BunkerRateBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.digitalLibrary.DigitalLibraryUtil;
import com.feedertech.master.user.UserDetail;

@SuppressWarnings("deprecation")
@Repository

public class FinancialyearDAOImpl implements FinancialyearDAO {
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	//private final static Logger LOGGER = LoggerFactory.getLogger(FinancialyearDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<FinancialyearBean> getFinancialYearList(int limit, int offset) throws CustomException {
		List<FinancialyearBean> lfinancialyearBean = new ArrayList<FinancialyearBean>();
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		try {
			lfinancialyearBean = jdbcTemplate.query(FinancialyearQueryUtil.sViewFinancialYear, new BeanPropertyRowMapper<FinancialyearBean>(
					FinancialyearBean.class));
			
			try {
				FinancialyearBean beanLog = new FinancialyearBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCompanyDetailsList", e);
		}
		return lfinancialyearBean;
	}

	private String generateFyCode() {
		// TODO Auto-generated method stub
		String prCode = "";
		try {
			prCode = jdbcTemplate.queryForObject(FinancialyearQueryUtil.FY_CODE, String.class);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in FY_CODE Generation", e);
		}
		return prCode;
	}

	@Override
	public boolean saveFinancialYear(FinancialyearBean financialyearBean) {
		boolean success = false;
		try {
			String finId = generateFyCode();
			int saved = jdbcTemplate.update(FinancialyearQueryUtil.SAVE_FY, new Object[] { financialyearBean.getFyId(),
					financialyearBean.getFyFrom(), financialyearBean.getFyTo(), finId, financialyearBean.getRemarks() });

			if (saved > 0) {
				DigitalLibraryUtil.saveMenu(jdbcTemplate, finId, financialyearBean.getFyId(), "Financial Year");
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(financialyearBean, finId, userDetails.getUserId());
				auditLogDao.auditLogForInsert(financialyearBean, userLog, null);
				success = true;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Financial Year", e);
		}
		return success;
	}

	@Override
	public FinancialyearBean getFinancialYearData(String finId) {
		FinancialyearBean financialyearBean = new FinancialyearBean();
		try {
			financialyearBean = jdbcTemplate.queryForObject(FinancialyearQueryUtil.FY_EDIT, new Object[] { finId },
					new BeanPropertyRowMapper<FinancialyearBean>(FinancialyearBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getFinancialYearData", e);
		}
		return financialyearBean;
	}

	@Override
	public boolean updateFinancialYear(FinancialyearBean financialyearBean) throws CustomException {
		boolean success = false;
		String finId = financialyearBean.getFyShortId();

		try {
			FinancialyearBean objCurrencyBeanOld = getdata(finId);
			int saved = jdbcTemplate.update(
					FinancialyearQueryUtil.UPDATE_FY,
					new Object[] { financialyearBean.getFyFrom(), financialyearBean.getFyTo(), financialyearBean.getFyId(),
							financialyearBean.getRemarks(), financialyearBean.getFyShortId() });

			if (saved > 0) {
				DigitalLibraryUtil.updateMenu(jdbcTemplate, financialyearBean.getFyShortId(), financialyearBean.getFyId(), "Financial Year");
				
				success = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(objCurrencyBeanOld, financialyearBean, financialyearBean.getFyId(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objCurrencyBeanOld, financialyearBean, userLog, null);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Financial Year", e);
		}
		return success;
	}

	@Override
	public boolean deleteFinancialYear(String finId) throws CustomException {
		FinancialyearBean objbean;
		boolean success = false;
		objbean = getdata(finId);
		try {
	
			int deleted = jdbcTemplate.update(FinancialyearQueryUtil.DELETE_FY, new Object[] { finId });
		
			if (deleted > 0)
				success = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(objbean, objbean.getFyId(), userDetails.getUserId());
			auditLogDao.auditLogForDelete(objbean, userLog, null);

		} catch (DataAccessException e ){
			//LOGGER.error("Error in Delete Financial Year", e);
		}
		return success;
	}

	
	public FinancialyearBean getdata(String finId) throws CustomException {
		try {
			FinancialyearBean obj = jdbcTemplate.queryForObject(FinancialyearQueryUtil.FY_EDIT_old, new Object[] { finId },
					new BeanPropertyRowMapper<FinancialyearBean>(FinancialyearBean.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}
}
