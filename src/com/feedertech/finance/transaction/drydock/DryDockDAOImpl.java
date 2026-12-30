package com.feedertech.finance.transaction.drydock;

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
import com.feedertech.salesmktg.tenderCalendar.TenderCalendarDAOImpl;
@Repository
public class DryDockDAOImpl implements DryDockDAO{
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
	public List<DryDockBean> getTenderList() throws CustomException {
		List<DryDockBean> tenderCalendarList = new ArrayList<>();
		try {
			tenderCalendarList = jdbcTemplate.query(DryDockQueryUtil.GET_TENDER_LIST, new BeanPropertyRowMapper<>(DryDockBean.class));

			return tenderCalendarList;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);

		}
	}

	@Override
	public DryDockBean addTender(DryDockBean DryDockBean, String userId) throws CustomException {
		boolean isAdded = false;
		//DryDockBean bean = new DryDockBean();
//		int row1 = 1;
		
	//	String tenderContract = DryDockBean.getTenderContract();

		String vessel = DryDockBean.getVessel();
         int size = DryDockBean.getSize();
		String builtyr = DryDockBean.getBuiltyr();
		String nextdueyr = DryDockBean.getNextdueyr();
		Double budget = DryDockBean.getBudget();
		String bwtstobeinstalled=DryDockBean.getBwtstobeinstalled();
		Double bwtsbudget=DryDockBean.getBwtsbudget();
		Double totalbwtsbudget=DryDockBean.getTotalbudget();
		String scrapage=DryDockBean.getScrapage();
		String nsnfinanced=DryDockBean.getNsnfinanced();
		String monthlyreserve=DryDockBean.getMonthlyreserve();
		String daystodrydock=DryDockBean.getDaystodrydock();
		String monthstodrydock=DryDockBean.getMonthstodrydock();
		String reserveoforthismonth =DryDockBean.getReserveforthismonth();
		DryDockBean bean = new DryDockBean();	
		

		try {
			String code="";
			
			
			code = jdbcTemplate.queryForObject(DryDockQueryUtil.GENERATE_CODE,
					String.class);
			
			Object[] params = new Object[] {code,vessel, size, builtyr, nextdueyr, budget,bwtstobeinstalled,bwtsbudget,
					totalbwtsbudget,scrapage,nsnfinanced,monthlyreserve,daystodrydock,monthstodrydock,reserveoforthismonth,userId };
			int row = jdbcTemplate.update(DryDockQueryUtil.ADD, params);

			isAdded = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(DryDockBean, code, userDetails.getUserId());
		
			
			bean.setSuccess(true);

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			
		}

		return bean;

	}

	@Override
	public DryDockResultBean getTenderCalendar(String tenderCalendarId) {
		Integer value = null;
		DryDockResultBean DryDockResultBean = new DryDockResultBean();
		try {
			DryDockBean bean = new DryDockBean();
			bean=jdbcTemplate.queryForObject(DryDockQueryUtil.EDIT, new Object[] { tenderCalendarId },
					new BeanPropertyRowMapper<>(DryDockBean.class));
			
			DryDockResultBean.setDryDockBean(bean);
			

			DryDockResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Exchange Rate List", e);
		}
		return DryDockResultBean;
	}

	


	@Override
	public DryDockBean updateTenderCalendar(DryDockBean DryDockBean, String userId) throws CustomException {
		
		boolean isAdded = false;
		//int tendercalendarid = 0;

		String code = DryDockBean.getCode();

		String vessel = DryDockBean.getVessel();
        int size = DryDockBean.getSize();
		String builtyr = DryDockBean.getBuiltyr();
		String nextdueyr = DryDockBean.getNextdueyr();
		Double budget = DryDockBean.getBudget();
		String bwtstobeinstalled=DryDockBean.getBwtstobeinstalled();
		Double bwtsbudget=DryDockBean.getBwtsbudget();
		Double totalbwtsbudget=DryDockBean.getTotalbudget();
		String scrapage=DryDockBean.getScrapage();
		String nsnfinanced=DryDockBean.getNsnfinanced();
		String monthlyreserve=DryDockBean.getMonthlyreserve();
		String daystodrydock=DryDockBean.getDaystodrydock();
		String monthstodrydock=DryDockBean.getMonthstodrydock();
		String reserveoforthismonth =DryDockBean.getReserveforthismonth();
		DryDockBean bean =new  DryDockBean();
		try {
		//	tendercalendarid = DryDockBean.getTenderCalendarId();
			//DryDockResultBean tenderCalendarOld = getD(tendercalendarid);
			Object[] params = new Object[] {code,vessel, size, builtyr, nextdueyr, budget,bwtstobeinstalled,bwtsbudget,
					totalbwtsbudget,scrapage,nsnfinanced,monthlyreserve,daystodrydock,monthstodrydock,reserveoforthismonth,userId ,code};
				int row = jdbcTemplate.update(DryDockQueryUtil.UPDATE_TENDER_CALENDAR, params);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		UserLog userLog = userlogDao.userLogForUpdate(bean, DryDockBean, code, userDetails.getUserId());
		
		bean.setSuccess(true);
		//	auditLogDao.auditLogForUpdate(tenderCalendarOld, DryDockBean, userLog, null);*/

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			//LOGGER.error("Error in Update PortMaster", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			
		}

		return bean;

	}

	@Override
	public boolean deleteTenderCalendar(String tenderCalendarId) {
		boolean isDeleted = false;
	//	DryDockResultBean tenderCalendar = getTenderCalendar(tenderCalendarId);
		int value = 0;
		DryDockBean bean =new  DryDockBean();
		try {
			//String tenderId = Integer.toString(tenderCalendarId);

			int row = jdbcTemplate.update(DryDockQueryUtil.delete, tenderCalendarId);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(bean, tenderCalendarId, userDetails.getUserId());
			//auditLogDao.auditLogForDelete(tenderCalendar, userLog, null);*/
			isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);

		}

		return isDeleted;
	}

}
