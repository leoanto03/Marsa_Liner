package com.feedertech.commercial.Surveyortariff;

import java.util.ArrayList;
import java.util.List;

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
import com.feedertech.common.util.CustomException;
import com.feedertech.master.port.PortMasterMsgUtil;
import com.feedertech.master.user.UserDetail;
@Repository
public class SurveyorTariffDAOImpl implements SurveyorTariffDAO{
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
	public List<SurveyorTariffBean> getTenderList() throws CustomException {
		List<SurveyorTariffBean> tenderCalendarList = new ArrayList<>();
		try {
			tenderCalendarList = jdbcTemplate.query(SurveyorTariffQueryUtil.GET_TENDER_LIST, new BeanPropertyRowMapper<>(SurveyorTariffBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
		}
		try {
			auditLogDao.auditLogForInsertList("","F3610","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return tenderCalendarList;
	}

	@Override
	public SurveyorTariffBean addTender(SurveyorTariffBean SurveyorTariffBean, String userId) throws CustomException {
		boolean isAdded = false;
	
		String survyorType = SurveyorTariffBean.getType();

		String surveyor = SurveyorTariffBean.getSurveyor();
		Double surveyorfee = SurveyorTariffBean.getSurveyFee();
		String fromDate = SurveyorTariffBean.getFromDate();
		String toDate = SurveyorTariffBean.getToDate();
		String currency = SurveyorTariffBean.getCurrency();
		SurveyorTariffBean bean = new SurveyorTariffBean();	
		try {
			String code="";
			int	DateCheck = jdbcTemplate.queryForObject(SurveyorTariffQueryUtil.GET_DUPLICATE_CHECK,
					new Object [] { SurveyorTariffBean.getFromDate(), SurveyorTariffBean.getToDate(), SurveyorTariffBean.getSurveyor(),SurveyorTariffBean.getType()},Integer.class);
			if(DateCheck==0){
			code = jdbcTemplate.queryForObject(SurveyorTariffQueryUtil.GENERATE_CODE,
					String.class);
			//DBcode = "DB" + DBcode;
			Object[] params = new Object[] {code,survyorType, surveyor, surveyorfee, fromDate,toDate,currency,userId };
			int row = jdbcTemplate.update(SurveyorTariffQueryUtil.ADD_TENDER_CALENDAR, params);

			isAdded = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(SurveyorTariffBean, code, userDetails.getUserId());
		
			bean.setSuccess(true);
			}else{
				bean.setSuccess(false);
				bean.setMessage("Tariff Already Exists");
			}
		} catch (DataAccessException e) {
			bean.setSuccess(false);
			e.printStackTrace();
			
			
		}

		return bean;

	}

	@Override
	public SurveyorTariffResultBean getTenderCalendar(String tenderCalendarId) {
		Integer value = null;
		SurveyorTariffResultBean SurveyorTariffResultBean = new SurveyorTariffResultBean();
		try {
			SurveyorTariffBean bean = new SurveyorTariffBean();
			bean=jdbcTemplate.queryForObject(SurveyorTariffQueryUtil.EDIT, new Object[] { tenderCalendarId },
					new BeanPropertyRowMapper<>(SurveyorTariffBean.class));
			//String fileNames=jdbcTemplate.queryForObject(SurveyorTariffQueryUtil.Editfilename,new Object[]{tenderCalendarId},String.class);
			//bean.setFileNames(fileNames);
		//	SurveyorTariffResultBean.setFiles(fetchFileName(tenderCalendarId));
			SurveyorTariffResultBean.setSurveyorTariffBean(bean);
			

			SurveyorTariffResultBean.setSuccess(true);
		} catch (DataAccessException e) {
		e.printStackTrace();
		}
		return SurveyorTariffResultBean;
	}

	
	@Override
	public SurveyorTariffBean updateTenderCalendar(SurveyorTariffBean SurveyorTariffBean, String userId) throws CustomException {
		
		boolean isAdded = false;
		//int tendercalendarid = 0;

		String code = SurveyorTariffBean.getCode();

		String survyorType = SurveyorTariffBean.getType();

		String surveyor = SurveyorTariffBean.getSurveyor();
		Double surveyorfee = SurveyorTariffBean.getSurveyFee();
		String fromDate = SurveyorTariffBean.getFromDate();
		String toDate = SurveyorTariffBean.getToDate();
		String currency = SurveyorTariffBean.getCurrency();
		SurveyorTariffBean bean =new  SurveyorTariffBean();
		try {

			Object[] params = new Object[] {code,  survyorType, surveyor, surveyorfee, fromDate,toDate,currency,userId,code };
			int row = jdbcTemplate.update(SurveyorTariffQueryUtil.UPDATE_TENDER_CALENDAR, params);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		UserLog userLog = userlogDao.userLogForUpdate(bean, SurveyorTariffBean, code, userDetails.getUserId());

		bean.setSuccess(true);
	

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			e.printStackTrace();
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			
		}

		return bean;

	}

	@Override
	public boolean deleteTenderCalendar(String tenderCalendarId) {
		boolean isDeleted = false;
	//	SurveyorTariffResultBean tenderCalendar = getTenderCalendar(tenderCalendarId);
		int value = 0;
		SurveyorTariffBean bean =new  SurveyorTariffBean();
		try {
			//String tenderId = Integer.toString(tenderCalendarId);

			int row = jdbcTemplate.update(SurveyorTariffQueryUtil.delete, tenderCalendarId);
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(bean, tenderCalendarId, userDetails.getUserId());

			isDeleted = true;
		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return isDeleted;
	}

}
