package com.feedertech.salesmktg.emailBankService;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class EmailBankServiceDAOImpl implements EmailBankServiceDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<EmailBankServiceBean> getEmailBankServiceList() throws Exception {
		List<EmailBankServiceBean> serviceList = new ArrayList<>();
		try {
			serviceList = jdbcTemplate.query(EmailBankServiceQueryUtil.GET_EMAIL_BANK_SERVICE_LIST, new BeanPropertyRowMapper<>(
					EmailBankServiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serviceList;

	}

	@Override
	public List<EmailBankServiceBean> getEmailBankServiceData(EmailBankServiceBean emailBankServiceBean) throws Exception {
		List<EmailBankServiceBean> emailBankServiceList = new ArrayList<>();
		try {
			String sql = "";
			if (emailBankServiceBean.getServiceCode().isEmpty()) {
				sql = EmailBankServiceQueryUtil.GET_EMAIL_BANK_SERVICE_DATA;
			} else {
				sql = EmailBankServiceQueryUtil.GET_EMAIL_BANK_SERVICE_DATA + " where sector_code='" + emailBankServiceBean.getServiceCode() + "'";
			}
			emailBankServiceList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(EmailBankServiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return emailBankServiceList;
	}

	@Override
	public List<EmailBankServiceBean> getServiceList() throws Exception {
		List<EmailBankServiceBean> serviceList = new ArrayList<>();
		try {
			serviceList = jdbcTemplate.query(EmailBankServiceQueryUtil.GET_SERVICE_LIST, new BeanPropertyRowMapper<>(
					EmailBankServiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serviceList;
	}

	@Override
	public boolean save(EmailBankServiceBean emailBankServiceBean) throws Exception {
		boolean result = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			jdbcTemplate.update(EmailBankServiceQueryUtil.INSERT_EMAIL_BANK_SERVICE, new Object[] { emailBankServiceBean.getTypeofMails(),
					emailBankServiceBean.getServiceCode(),  emailBankServiceBean.getCountryCode(),emailBankServiceBean.getEmailId(), userId });
			result = true;
			UserLog userLog = userlogDao.userLogForInsert(emailBankServiceBean, emailBankServiceBean.getServiceCode(), userDetails.getUserId());
			auditLogDao.auditLogForInsert(emailBankServiceBean, userLog, null);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public boolean update(EmailBankServiceBean emailBankServiceBean) throws Exception {
		boolean result = false;
		String serviceCode = "";
		try {
			List<EmailBankServiceBean> oldBean = getEmailBankServiceData(emailBankServiceBean);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if (!emailBankServiceBean.getServiceCode().isEmpty() && !emailBankServiceBean.getEmailId().isEmpty()) {
				jdbcTemplate.update(EmailBankServiceQueryUtil.UPDATE_EMAIL_BANK_SERVICE, emailBankServiceBean.getEmailId(),  emailBankServiceBean.getCountryCode(), userId,
						emailBankServiceBean.getServiceCode());
				result = true;
				for(EmailBankServiceBean bean : oldBean){
					UserLog userLog = userlogDao.userLogForUpdate(bean, emailBankServiceBean, emailBankServiceBean.getServiceCode(), userDetails.getUserId());
					auditLogDao.auditLogForUpdate(bean, emailBankServiceBean, userLog, null);
				}
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public boolean delete(EmailBankServiceBean emailBankServiceBean) throws Exception {
		boolean result = false;
		try {
			List<EmailBankServiceBean> oldBean = getEmailBankServiceData(emailBankServiceBean);
			if (!emailBankServiceBean.getServiceCode().isEmpty()) {
				jdbcTemplate.update(EmailBankServiceQueryUtil.DELETE_EMAIL_BANK_SERVICE, emailBankServiceBean.getServiceCode());
				result = true;
				//for(EmailBankServiceBean bean : oldBean){
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(emailBankServiceBean, emailBankServiceBean.getServiceCode(), userDetails.getUserId());
				auditLogDao.auditLogForDelete(emailBankServiceBean, userLog, null);
				//}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	@Override
	public boolean checkduplication(EmailBankServiceBean emailBankServiceBean) throws Exception {
		boolean result = false;
		try {
			 
			int count = jdbcTemplate.queryForObject(EmailBankServiceQueryUtil.CHECK_SERVICE, new Object[] { emailBankServiceBean.getServiceCode()}, Integer.class);
if(count>0){
	result=true;
}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<EmailBankServiceBean> getTDREmailBankServiceList() {
		List<EmailBankServiceBean> serviceList = new ArrayList<>();
		try {
			serviceList = jdbcTemplate.query(EmailBankServiceQueryUtil.GET_TDR_EMAIL_BANK_SERVICE_LIST, new BeanPropertyRowMapper<>(
					EmailBankServiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serviceList;

	}

	@Override
	public List<EmailBankServiceBean> getTDREmailBankServiceData(EmailBankServiceBean emailBankServiceBean) {
		List<EmailBankServiceBean> emailBankServiceList = new ArrayList<>();
		try {
			String sql = "";
			if (emailBankServiceBean.getServiceCode().isEmpty()) {
				sql = EmailBankServiceQueryUtil.GET_TDR_EMAIL_BANK_SERVICE_DATA;
			} else {
				sql = EmailBankServiceQueryUtil.GET_TDR_EMAIL_BANK_SERVICE_DATA + " where sector_code='" + emailBankServiceBean.getServiceCode() + "'";
			}
			emailBankServiceList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(EmailBankServiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return emailBankServiceList;
	}

	@Override
	public boolean savetdr(EmailBankServiceBean emailBankServiceBean) {
		boolean result = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			jdbcTemplate.update(EmailBankServiceQueryUtil.INSERT_TDR_EMAIL_BANK_SERVICE, new Object[] { emailBankServiceBean.getTypeofMails(),
					emailBankServiceBean.getServiceCode(), emailBankServiceBean.getEmailId(), userId });
			result = true;
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public boolean updatetdr(EmailBankServiceBean emailBankServiceBean) {
		boolean result = false;
		String serviceCode = "";
		try {
			List<EmailBankServiceBean> oldBean = getEmailBankServiceData(emailBankServiceBean);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if (!emailBankServiceBean.getServiceCode().isEmpty() && !emailBankServiceBean.getEmailId().isEmpty()) {
				jdbcTemplate.update(EmailBankServiceQueryUtil.UPDATE_TDR_EMAIL_BANK_SERVICE, emailBankServiceBean.getEmailId(), userId,
						emailBankServiceBean.getServiceCode());
				result = true;
				for(EmailBankServiceBean bean : oldBean){
					UserLog userLog = userlogDao.userLogForUpdate(bean, emailBankServiceBean, emailBankServiceBean.getServiceCode(), userDetails.getUserId());
					auditLogDao.auditLogForUpdate(bean, emailBankServiceBean, userLog, null);
				}
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public boolean checkduplicationsavetdr(EmailBankServiceBean emailBankServiceBean) {
		boolean result = false;
		try {

			int count = jdbcTemplate.queryForObject(EmailBankServiceQueryUtil.CHECK_TDR_SERVICE, new Object[] { emailBankServiceBean.getServiceCode() }, Integer.class);
			if (count > 0) {
				result = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
}
