package com.feedertech.salesmktg.tenderCalendar;

import java.util.ArrayList;
import java.util.List;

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
import com.feedertech.common.util.CustomException;
import com.feedertech.master.port.PortMasterMsgUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class TenderCalendarDAOImpl implements TenderCalendarDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TenderCalendarDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	@Override
	public List<TenderCalendarBean> getTenderList() throws CustomException {
		List<TenderCalendarBean> tenderCalendarList = new ArrayList<TenderCalendarBean>();
		try {
			tenderCalendarList = jdbcTemplate.query(TenderCalendarQueryUtil.GET_TENDER_LIST, new BeanPropertyRowMapper<TenderCalendarBean>(TenderCalendarBean.class));

			try {
				auditLogDao.auditLogForInsertList("", "F3548", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return tenderCalendarList;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);

		}
	}

	@Override
	public boolean addTender(TenderCalendarBean tenderCalendarBean, String userId) throws CustomException {
		boolean isAdded = false;

		int row1 = 1;

		String tenderContract = tenderCalendarBean.getTenderContract();

		String customer = tenderCalendarBean.getCustomer();

		String startDate = tenderCalendarBean.getStartDate();
		String endDate = tenderCalendarBean.getEndDate();
		String revalidDate = tenderCalendarBean.getRevalidDate();
		String contactPerson = tenderCalendarBean.getContactPerson();
		String emailAddress = tenderCalendarBean.getEmailAddress();
		String remarks = tenderCalendarBean.getRemarks();

		try {

			Object[] params = new Object[] { tenderContract, customer, startDate, endDate, revalidDate, contactPerson, emailAddress, remarks, userId };
			int row = jdbcTemplate.update(TenderCalendarQueryUtil.ADD_TENDER_CALENDAR, params);
			
			int tenderContractId = jdbcTemplate.queryForObject(TenderCalendarQueryUtil.select_previous_id, Integer.class);
			String tenderId = Integer.toString(tenderContractId);
			isAdded = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(tenderCalendarBean, tenderId, userDetails.getUserId());
			auditLogDao.auditLogForInsert(tenderCalendarBean, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
		}

		return isAdded;

	}

	@Override
	public TenderCalendarResultBean getTenderCalendar(Integer tenderCalendarId) {
		Integer value = null;
		TenderCalendarResultBean tenderCalendarResultBean = new TenderCalendarResultBean();
		try {

			tenderCalendarResultBean.setTenderCalendarBean(jdbcTemplate.queryForObject(TenderCalendarQueryUtil.EDIT, new Object[] { tenderCalendarId },
					new BeanPropertyRowMapper<TenderCalendarBean>(TenderCalendarBean.class)));

			tenderCalendarResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Exchange Rate List", e);
		}
		return tenderCalendarResultBean;
	}

	@Override
	public boolean updateTenderCalendar(TenderCalendarBean tenderCalendarBean, String userId) throws CustomException {
		boolean isAdded = false;
		int tendercalendarid = 0;

		String tenderContract = tenderCalendarBean.getTenderContract();

		String customer = tenderCalendarBean.getCustomer();

		String startDate = tenderCalendarBean.getStartDate();
		String endDate = tenderCalendarBean.getEndDate();
		String revalidDate = tenderCalendarBean.getRevalidDate();
		String contactPerson = tenderCalendarBean.getContactPerson();
		String emailAddress = tenderCalendarBean.getEmailAddress();
		String remarks = tenderCalendarBean.getRemarks();
		String tenderId = Integer.toString(tenderCalendarBean.getTenderCalendarId());
		try {
			tendercalendarid = tenderCalendarBean.getTenderCalendarId();
			TenderCalendarResultBean tenderCalendarOld = getTenderCalendar(tendercalendarid);
			Object[] params = new Object[] { tenderContract, customer, startDate, endDate, revalidDate, contactPerson, emailAddress, remarks, userId, tendercalendarid };
			int row = jdbcTemplate.update(TenderCalendarQueryUtil.UPDATE_TENDER_CALENDAR, params);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForUpdate(tenderCalendarOld, tenderCalendarBean, tenderId, userDetails.getUserId());
			auditLogDao.auditLogForUpdate(tenderCalendarOld, tenderCalendarBean, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Update PortMaster", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
		}

		return isAdded;

	}

	@Override
	public boolean deleteTenderCalendar(Integer tenderCalendarId) {
		boolean isDeleted = false;
		TenderCalendarResultBean tenderCalendar = getTenderCalendar(tenderCalendarId);
		int value = 0;

		try {
			String tenderId = Integer.toString(tenderCalendarId);

			int row = jdbcTemplate.update(TenderCalendarQueryUtil.UPDATE_TENDER_CALENDAR_STATUS, tenderCalendarId);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(tenderCalendar, tenderId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(tenderCalendar, userLog, null);
			isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);

		}

		return isDeleted;
	}

	

}
