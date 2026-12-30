package com.feedertech.finance.controlscreen.currency;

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
import com.feedertech.master.user.UserDetail;

@Repository
public class CurrencyDAOImpl implements CurrencyDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CurrencyDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	@Override
	public List<CurrencyBean> getCurrencyList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<CurrencyBean> lCurrencyBean = jdbcTemplate.query(CurrencyQueryUtill.sGetCurrencyValues, new BeanPropertyRowMapper<>(
					CurrencyBean.class));
			return lCurrencyBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				CurrencyBean beanLog = new CurrencyBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}

	@Override
	public CurrencyResultBean addcurrency(CurrencyBean objCurrencyBean) throws CustomException {
		int val = 1;
		CurrencyResultBean objCurrencyResult = new CurrencyResultBean();

		boolean isAdded = true;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			/* Map parameters = new HashMap(); */

			String currencyCode = objCurrencyBean.getCurrencyCode().trim().toUpperCase();
			String currencyName = objCurrencyBean.getCurrencyName().trim().toUpperCase();
			double fromc = objCurrencyBean.getFromc();
			double toc = objCurrencyBean.getToc();
			double currencyDefault = objCurrencyBean.getCurrencyDefault();
			double currencyFraction = objCurrencyBean.getCurrencyFraction();
			String isActive = objCurrencyBean.getIsActive();
			String bookCurrency = objCurrencyBean.getBookCurrency();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();
			int j = jdbcTemplate.queryForInt(CurrencyQueryUtill.currencyCodeExists, new Object[] { currencyCode });
			if (j == 0) {
				int i = jdbcTemplate.queryForInt(CurrencyQueryUtill.currencyExists, new Object[] { currencyName });
				if (i == 0) {
					val = jdbcTemplate.update(CurrencyQueryUtill.sAddCurrency, new Object[] { currencyCode, currencyName, fromc, toc,
							currencyDefault, currencyFraction, isActive, bookCurrency, createdBy });
					if (val > 0) {
	
						UserLog userLog = userlogDao.userLogForInsert(objCurrencyBean, currencyCode, userDetails.getUserId());
						auditLogDao.auditLogForInsert(objCurrencyBean, userLog, null);
					}
					isAdded = true;
					objCurrencyResult.setSuccess(true);
				} else {
					isAdded = false;
					objCurrencyResult.setErrors("Currency Name Already Exists!");
					objCurrencyResult.setSuccess(false);

				}

			} else {
				isAdded = false;
				objCurrencyResult.setErrors("Currency Code already exists");
				objCurrencyResult.setSuccess(false);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCostCentre", e);

		}
		return objCurrencyResult;
	}

	@Override
	public boolean deleteCurrency(String currencyCode) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			CurrencyBean objCurrencyBean = getCurrency(currencyCode);
			value = jdbcTemplate.update(CurrencyQueryUtill.sDeleteCurrencyDetail, currencyCode);
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(objCurrencyBean, objCurrencyBean.getCurrencyCode(), userDetails.getUserId());
				auditLogDao.auditLogForDelete(objCurrencyBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	// update

	@Override
	public boolean updateCurrency(CurrencyBean objCurrencyBean) throws CustomException {

		boolean issucces = false;
		int value = 0;
		String getcurrencyCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			getcurrencyCode = objCurrencyBean.getCurrencyCode();
			CurrencyBean objCurrencyBeanOld = getCurrency(getcurrencyCode);
			int[] types = new int[] { Types.VARCHAR, Types.DOUBLE, Types.INTEGER, Types.DOUBLE, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR };
			Object[] params = new Object[] { objCurrencyBean.getCurrencyName(), objCurrencyBean.getCurrencyDefault(),
					objCurrencyBean.getCurrencyFraction(), objCurrencyBean.getFromc(), objCurrencyBean.getToc(), objCurrencyBean.getIsActive(),
					objCurrencyBean.getBookCurrency(), getcurrencyCode };

			value = jdbcTemplate.update(CurrencyQueryUtill.sUpdatecurrency,new Object[] {objCurrencyBean.getCurrencyName(), objCurrencyBean.getCurrencyDefault(),
					(int)objCurrencyBean.getCurrencyFraction(), objCurrencyBean.getFromc(), objCurrencyBean.getToc(), objCurrencyBean.getIsActive(),
					objCurrencyBean.getBookCurrency(), getcurrencyCode});
			if (value > 0) {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(objCurrencyBeanOld, objCurrencyBean, getcurrencyCode, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objCurrencyBeanOld, objCurrencyBean, userLog, null);
			}
			System.out.println("Update Value" + value);
			if (value != 0) {
				issucces = true;
			}
		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	/**
	 * @param getcurrencyCode
	 * @return
	 */
	@Override
	public CurrencyBean getCurrency(String currencyCode) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(currencyCode);
			CurrencyBean currencyBean = jdbcTemplate.queryForObject(CurrencyQueryUtill.sGetCurrencyValue, new Object[] { currencyCode },
					new BeanPropertyRowMapper<>(CurrencyBean.class));
			return currencyBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting currency");
		}
	}

	@Override
	public List<Map<String, Object>> generateExcelExport() throws Exception {
		List<Map<String, Object>> rows = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		rows = jdbcTemplate.queryForList(CurrencyQueryUtill.Excel);
		return rows;
	}
}
