package com.feedertech.master.scheduler;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.sql.DataSource;

import org.quartz.CronTrigger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.salesmktg.tenderCalendar.TenderCalendarSchedular;


@Repository
public class SchedulerDAOImpl extends MailUtility implements SchedulerDAO  {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SchedulerDAOImpl.class);

//	@Value("${mail.to}")
//	private String toAddress;
//
//	@Value("${mail.cc1}")
//	private String cc1Address;
//
//	@Value("${mail.cc2}")
//	private String cc2Address;
//
//	@Value("${mail.from}")
//	private String fromAddress;
//
//	@Value("${mail.userName}")
//	private String userName;

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Value("${scheduleFirstId}")
	private String firstId;

	@Value("${scheduler.cron.tender.calendar}")
	public void setScheduleCron(String val) {
		TenderCalendarSchedular.scheduleCron = val;
	}
	
	@SuppressWarnings("deprecation")
	@Override
	public List<SchedulerBean> getschedulerList() throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SchedulerBean> lschedulerBean = jdbcTemplate.query(SchedulerQueryUtil.GETSCHEDULERSAMPLEALL, new BeanPropertyRowMapper<SchedulerBean>(SchedulerBean.class));
			for(SchedulerBean obj : lschedulerBean){
				DateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm");

				CronTrigger tr = new CronTrigger();
				tr.setCronExpression(obj.getCron());
//				tr.setCronExpression("0 5 * * * ?");
				Calendar cal = Calendar.getInstance();
				Date currTime = cal.getTime();
				Date nextFireAt = tr.getFireTimeAfter(currTime);
				obj.setNextRunTime(df.format(nextFireAt));
			}
			
			try {
				auditLogDao.auditLogForInsertList("", "F0053", "schedulerinfo_log", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			return lschedulerBean;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Scheduler", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public Boolean UpdateTime(SchedulerBean obj) {
		Boolean res = false;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(SchedulerQueryUtil.manual_update_test,obj.getSchedId());
			res = true;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Scheduler", e);
//			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return res;
	}
	
	@Override
	public Boolean UpdateLog(SchedulerBean obj,String comments,String code,String ip) {
		Boolean res = false;
		try {
			String schedularSeqId = null;

			jdbcTemplate.update(SchedulerQueryUtil.log_update,obj.getSchedId(),comments,code,ip);
			res = true;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Scheduler", e);
		}
		return res;
	}
	
	@Override
	public SchedulerBean getSchedulerBeanById(String schedulerId) {
		SchedulerBean schedulerBean = new SchedulerBean();
		try {
			schedulerBean = jdbcTemplate.queryForObject(SchedulerQueryUtil.get_scheduler_by_id, new Object[] {schedulerId}, new BeanPropertyRowMapper<>(SchedulerBean.class));
		} catch(Exception e) {
			e.printStackTrace();
			throw e;
		}
		
		return schedulerBean;
	}

	@Override
	public boolean updateScheduler(SchedulerBean schedulerBean) {
		int rowsAffected = 0;
		try {
			rowsAffected = jdbcTemplate.update(SchedulerQueryUtil.update_scheduler_on_off_info, schedulerBean.getMethodName(), schedulerBean.getPackageName(), schedulerBean.getSchedulerOnOff(), schedulerBean.getPosting(), schedulerBean.getSchedId());
		} catch(Exception e) {
			e.printStackTrace();
		}
		return rowsAffected > 0;
	}
	
}
