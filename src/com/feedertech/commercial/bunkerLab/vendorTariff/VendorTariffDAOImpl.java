package com.feedertech.commercial.bunkerLab.vendorTariff;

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
public class VendorTariffDAOImpl implements VendorTariffDAO{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	UserLogDAO userlogDao;

	/*@Override
	public VendorTariffBean addTender(VendorTariffBean tariff, String userId) throws Exception {
		// TODO Auto-generated method stub
     String code = "";
		
		try {
			code = jdbcTemplate.queryForObject(VendorTariffQueryUtil.GENERATE_CODE, String.class);
			tariff.setCode(code);
			int i = jdbcTemplate.update(VendorTariffQueryUtil.ADD_TENDER_CALENDAR, tariff.getCode(),tariff.getType(),tariff.getVendor(),tariff.getCurrency(),tariff.getVendorFee(),tariff.getFromDate(),tariff.getToDate());
			if (i > 0 ) {
				tariff.setSuccess(true);
			}
		}catch (Exception e) {
				e.printStackTrace();
				tariff.setSuccess(false);
			}
		
		return tariff;
  }

	@Override
	public List<VendorTariffBean> getList(int limit, int offset) {
		// TODO Auto-generated method stub
		List<VendorTariffBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(VendorTariffQueryUtil.GET_TENDER_LIST , new BeanPropertyRowMapper<>(VendorTariffBean.class));
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public VendorTariffBean getEdit(String tariff) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public VendorTariffBean update(VendorTariffBean tariff, String userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean delete(String tariff) {
		// TODO Auto-generated method stub
		return false;
	}*/
	

	@Override
	public List<VendorTariffBean> getTenderList() throws CustomException {
		// TODO Auto-generated method stub
	List<VendorTariffBean> tenderCalendarList = new ArrayList<>();
	try {
		tenderCalendarList = jdbcTemplate.query(VendorTariffQueryUtil.GET_TENDER_LIST, new BeanPropertyRowMapper<>(VendorTariffBean.class));
	} catch (DataAccessException e) {
		e.printStackTrace();
		throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
	}
	try {
		auditLogDao.auditLogForInsertList("","F3701","","LIST");
	} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}
	return tenderCalendarList;
}

	@Override
	public VendorTariffBean addTender(VendorTariffBean vendorTariffBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		boolean isAdded = false;
		
		String vendorType = vendorTariffBean.getType();

		String vendor = vendorTariffBean.getVendor();
		Double vendorFee = vendorTariffBean.getVendorFee();
		String fromDate = vendorTariffBean.getFromDate();
		String toDate = vendorTariffBean.getToDate();
		String currency = vendorTariffBean.getCurrency();
		VendorTariffBean bean = new VendorTariffBean();	
		try {
			String code="";
			int	DateCheck = jdbcTemplate.queryForObject(VendorTariffQueryUtil.GET_DUPLICATE_CHECK,
					new Object [] { vendorTariffBean.getFromDate(), vendorTariffBean.getToDate(), vendorTariffBean.getVendor(),vendorTariffBean.getType()},Integer.class);
			if(DateCheck==0){
			code = jdbcTemplate.queryForObject(VendorTariffQueryUtil.GENERATE_CODE,
					String.class);
			//DBcode = "DB" + DBcode;
			Object[] params = new Object[] {code,vendorType, vendor, vendorFee, fromDate,toDate,currency,userId };
			int row = jdbcTemplate.update(VendorTariffQueryUtil.ADD_TENDER_CALENDAR, params);

			isAdded = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(vendorTariffBean, code, userDetails.getUserId());
		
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
	public VendorTariffResultBean getTenderCalendar(String code) {
		// TODO Auto-generated method stub
//		Integer value = null;
		VendorTariffResultBean Bean = new VendorTariffResultBean();
		try {
			VendorTariffBean bean = new VendorTariffBean();
			bean=jdbcTemplate.queryForObject(VendorTariffQueryUtil.EDIT, new Object[] { code },
					new BeanPropertyRowMapper<>(VendorTariffBean.class));
			//String fileNames=jdbcTemplate.queryForObject(SurveyorTariffQueryUtil.Editfilename,new Object[]{tenderCalendarId},String.class);
			//bean.setFileNames(fileNames);
		//	SurveyorTariffResultBean.setFiles(fetchFileName(tenderCalendarId));
			Bean.setVendorTariffBean(bean);
			

			Bean.setSuccess(true);
		} catch (DataAccessException e) {
		e.printStackTrace();
		}
		return Bean;
	}

	@Override
	public VendorTariffBean updateTenderCalendar(VendorTariffBean vendorTariffBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		boolean isAdded = false;
		//int tendercalendarid = 0;

		String code = vendorTariffBean.getCode();

		String survyorType = vendorTariffBean.getType();

		String vendor = vendorTariffBean.getVendor();
		Double vendorFee = vendorTariffBean.getVendorFee();
		String fromDate = vendorTariffBean.getFromDate();
		String toDate = vendorTariffBean.getToDate();
		String currency = vendorTariffBean.getCurrency();
		VendorTariffBean bean =new  VendorTariffBean();
		try {

			Object[] params = new Object[] {code,  survyorType, vendor, vendorFee, fromDate,toDate,currency,userId,code };
			int row = jdbcTemplate.update(VendorTariffQueryUtil.UPDATE_TENDER_CALENDAR, params);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		UserLog userLog = userlogDao.userLogForUpdate(bean, vendorTariffBean, code, userDetails.getUserId());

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
		// TODO Auto-generated method stub
		boolean isDeleted = false;
		//	SurveyorTariffResultBean tenderCalendar = getTenderCalendar(tenderCalendarId);
			int value = 0;
			VendorTariffBean bean =new  VendorTariffBean();
			try {
				//String tenderId = Integer.toString(tenderCalendarId);

				int row = jdbcTemplate.update(VendorTariffQueryUtil.delete, tenderCalendarId);
				
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(bean, tenderCalendarId, userDetails.getUserId());

				isDeleted = true;
			} catch (DataAccessException e) {
				e.printStackTrace();

			}

			return isDeleted;
	}

	/*@Override
	public VendorTariffBean edit(int code) throws CustomException {
		// TODO Auto-generated method stub
		VendorTariffBean Bean = new VendorTariffBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			Bean = jdbcTemplate.queryForObject(VendorTariffQueryUtil.EDIT, new Object[] { code },
					new BeanPropertyRowMapper<>(VendorTariffBean.class));

			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Company Details", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_FETCH);
		}
		return Bean;
	}

	@Override
	public VendorTariffBean update(VendorTariffBean vendorTariffBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		boolean isAdded = false;
		//int tendercalendarid = 0;

		String code = vendorTariffBean.getCode();

		String survyorType = vendorTariffBean.getType();

		String vendor = vendorTariffBean.getVendor();
		Double vendorFee = vendorTariffBean.getVendorFee();
		String fromDate = vendorTariffBean.getFromDate();
		String toDate = vendorTariffBean.getToDate();
		String currency = vendorTariffBean.getCurrency();
		VendorTariffBean bean =new  VendorTariffBean();
		try {

			Object[] params = new Object[] {code,  survyorType, vendor, vendorFee, fromDate,toDate,currency,userId,code };
			int row = jdbcTemplate.update(VendorTariffQueryUtil.UPDATE_TENDER_CALENDAR, params);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		UserLog userLog = userlogDao.userLogForUpdate(bean, vendorTariffBean, code, userDetails.getUserId());

		bean.setSuccess(true);
	

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			e.printStackTrace();
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			
		}

		return bean;
	}*/

}
