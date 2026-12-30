package com.feedertech.controlscreen.prepaidExpensesMapping;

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
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;


@Repository
public class PrepaidExpensesMappingDAOImpl implements PrepaidExpensesMappingDAO{
	//private final static Logger LOGGER = LoggerFactory.getLogger(PrepaidExpensesMappingDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public PrepaidExpensesMappingResultBean getDropValue() {
		// TODO Auto-generated method stub
		PrepaidExpensesMappingResultBean prepaidExpensesMappingResultBean= new PrepaidExpensesMappingResultBean();
		List<SelectivityBean> lPreExpCodeList = new ArrayList<SelectivityBean>();
		List<SelectivityBean> lExpCodeList = new ArrayList<SelectivityBean>();
		try{
			lPreExpCodeList=jdbcTemplate.query(PrepaidExpensesMappingQueryUtil.GET_PREEXPCODE, 
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			lExpCodeList =jdbcTemplate.query(PrepaidExpensesMappingQueryUtil.GET_EXPCODE, 
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			prepaidExpensesMappingResultBean.setPreExpCodeList(lPreExpCodeList);
			prepaidExpensesMappingResultBean.setExpCodeList(lExpCodeList);
			prepaidExpensesMappingResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return prepaidExpensesMappingResultBean;
	}

	@Override
	public PrepaidExpensesMappingResultBean savePreExp(PrepaidExpensesMappingBean objPreExpMappingBean) {
		// TODO Auto-generated method stub
		PrepaidExpensesMappingResultBean prepaidExpensesMappingResultBean= new PrepaidExpensesMappingResultBean();
		int i=0;
		try{
			i=jdbcTemplate.update(PrepaidExpensesMappingQueryUtil.INSERT_EXPCODE,new Object[]{objPreExpMappingBean.getPreExpCode(),objPreExpMappingBean.getExpCode()});
			prepaidExpensesMappingResultBean.setSuccess(true);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		    UserLog userLog = userlogDao.userLogForInsert(objPreExpMappingBean, objPreExpMappingBean.getPreExpCode(), userDetails.getUserId());
		    auditLogDao.auditLogForInsert(objPreExpMappingBean, userLog, null);	
		}catch(Exception e){
			e.printStackTrace();
		}
		return prepaidExpensesMappingResultBean;
	}

	@Override
	public PrepaidExpensesMappingResultBean getList() {
		// TODO Auto-generated method stub
		PrepaidExpensesMappingResultBean prepaidExpensesMappingResultBean= new PrepaidExpensesMappingResultBean();
		List<PrepaidExpensesMappingBean> lListValue = new ArrayList<PrepaidExpensesMappingBean>();
		try{
			lListValue =jdbcTemplate.query(PrepaidExpensesMappingQueryUtil.GET_LISTVALUE, 
					new BeanPropertyRowMapper<PrepaidExpensesMappingBean>(PrepaidExpensesMappingBean.class));
			prepaidExpensesMappingResultBean.setListValue(lListValue);
			prepaidExpensesMappingResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return prepaidExpensesMappingResultBean;
	}

}
