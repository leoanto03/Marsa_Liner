package com.feedertech.master.phc.phcForCustomer;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
public class PHCForCustomerDAOImpl implements PHCForCustomerDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PHCForCustomerDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public PHCForCustomerResultBean getCustomerList() {
		PHCForCustomerResultBean resultBean = new PHCForCustomerResultBean();
		List<PHCForCustomer> customerList = new ArrayList<PHCForCustomer>();
		try {
			customerList = jdbcTemplate.query(PHCForCustomerQueryUtil.CUSTOMER_LIST, new BeanPropertyRowMapper<PHCForCustomer>(PHCForCustomer.class));
			resultBean.setCustomerList(customerList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}
	
	@Override
	public PHCForCustomerResultBean getPayerForCustomer(String customerCode) {
		PHCForCustomerResultBean resultBean = new PHCForCustomerResultBean();
		List<PHCForCustomer> payerList = new ArrayList<PHCForCustomer>();
		try {
			payerList = jdbcTemplate.query(PHCForCustomerQueryUtil.PAYER_FOR_CUSTOMER,new Object[]{customerCode},new BeanPropertyRowMapper<PHCForCustomer>(PHCForCustomer.class));
			resultBean.setPayerList(payerList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public PHCForCustomerResultBean getPayerList() {
		PHCForCustomerResultBean resultBean = new PHCForCustomerResultBean();
		List<PHCForCustomer> payerList = new ArrayList<PHCForCustomer>();
		try {
			payerList = jdbcTemplate.query(PHCForCustomerQueryUtil.PAYER_LIST,new BeanPropertyRowMapper<PHCForCustomer>(PHCForCustomer.class));
			resultBean.setPayerList(payerList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}
	
	@Override
	public List<PHCForCustomer> getPHCForCustomerList() {
		List<PHCForCustomer> customerPayerList = new ArrayList<PHCForCustomer>();
		try {
			customerPayerList = jdbcTemplate.query(PHCForCustomerQueryUtil.CUSTOMER_PAYER_LIST, new BeanPropertyRowMapper<PHCForCustomer>(PHCForCustomer.class));
			
			try {
				PHCForCustomer beanLog = new PHCForCustomer();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
		}

		return customerPayerList;
	}
	
	@Override
	public boolean savePHCForCustomer(PHCForCustomer PHCForCustomer) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			String code = PHCForCustomer.getCustomerCode();
			ArrayList payer = PHCForCustomer.getPayerList();
			for(int i = 0;i < payer.size();i++)
				jdbcTemplate.update(PHCForCustomerQueryUtil.SAVE_CUSTOMER,new Object[] {PHCForCustomer.getCustomerCode(),payer.get(i).toString() });
			isSuccess = true;
			PHCForCustomer.setCustomerCode(PHCForCustomer.getCustomerCode()+"-"+PHCForCustomer.getShortName());
			PHCForCustomer.setPayerCode(PHCForCustomer.getPayerCode());
			UserLog userLog = userlogDao.userLogForInsert(PHCForCustomer, code, userDetails.getUserId());
			auditLogDao.auditLogForInsert(PHCForCustomer, userLog, null);
		}catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
		}
		return isSuccess;
	}
		
	@Override
	public boolean deletePHCForCustomer(PHCForCustomer objPHCForCustomer) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			String code = objPHCForCustomer.getCustomerCode();
			jdbcTemplate.update(PHCForCustomerQueryUtil.DELETE_PHC_CUSTOMER_PAYER,new Object[] {objPHCForCustomer.getCustomerCode(),objPHCForCustomer.getPayerCode()});
			isSuccess = true;
			objPHCForCustomer.setCustomerCode(objPHCForCustomer.getCustomerName());
			objPHCForCustomer.setPayerCode(objPHCForCustomer.getPayerName());
			UserLog userLog = userlogDao.userLogForDelete(objPHCForCustomer,code, userDetails.getUserId());
			auditLogDao.auditLogForDelete(objPHCForCustomer, userLog, null);
		}catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
		}
		return isSuccess;
	}

	
}