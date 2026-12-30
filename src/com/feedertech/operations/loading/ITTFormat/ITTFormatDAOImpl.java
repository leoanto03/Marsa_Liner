package com.feedertech.operations.loading.ITTFormat;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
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
import com.feedertech.common.util.CommonUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class ITTFormatDAOImpl implements ITTFormatDAO {
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(ITTFormatDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	ServletContext servletContext;
	
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	@Override
	public boolean checkVoyage(String voyage) {
		int count = 0;
		boolean result = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		 
			count = jdbcTemplate.queryForObject(ITTFormatQueryUtil.CHECK_VOYAGE, new Object[] { voyage }, Integer.class);
		 
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		if (count > 0) {
			result = true;
		}
		return result;
	}
	@Override
	public ITTFormatResultBean insert(List<ITTFormatBean> list,ITTFormatResultBean rbean) {	
	 
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for (int i = 0; i < list.size(); i++) {
				ITTFormatBean bean=	list.get(i);
				jdbcTemplate.update(
						ITTFormatQueryUtil.INSERT,
						new Object[] {  getDoubleSplitValue(checkNullValue(bean.getSlno())),bean.getIttdate(),bean.getLineCode(),bean.getStackCode(),getDoubleSplitValue(checkNullValue(bean.getContainerNo())),
								getDoubleSplitValue(checkNullValue(bean.getSize())),bean.getCategory(),
								bean.getIttType(),bean.getInboundCarrier(),bean.getOutboundCarrier(),bean.getAccountof(),
								userId
						});
				UserLog userLog = userlogDao.userLogForInsert(bean, bean.getContainerNo(), userId);
				auditLogDao.auditLogForInsert(bean, userLog, null);
			}
		 
			rbean.setMessage("File uploaded successfully");
			rbean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			rbean.setMessage("Unable to upload date.Please try again");
			rbean.setSuccess(false);
		}
		 
		return rbean;
	}
	@Override
	public List<ITTFormatBean>  list(ITTFormatBean bean) {		
		List<ITTFormatBean> list =new ArrayList<ITTFormatBean>();
		try{
			String wherecon="";
			if(!CommonUtil.checkEmptyString(bean.getInboundCarrier()).isEmpty()){
				wherecon=wherecon +" and InboundCarrier='"+bean.getInboundCarrier()+"'";
			}
			if(!CommonUtil.checkEmptyString(bean.getOutboundCarrier()).isEmpty()){
				wherecon=wherecon +" and OutboundCarrier='"+bean.getOutboundCarrier()+"'";
			}
			if(!CommonUtil.checkEmptyString(bean.getLineCode()).isEmpty()){
				wherecon=wherecon +" and lineCode='"+bean.getLineCode()+"'";
			}
			if(!CommonUtil.checkEmptyString(bean.getStackCode()).isEmpty()){
				wherecon=wherecon +" and StackCode='"+bean.getStackCode()+"'";
			}
			if(!CommonUtil.checkEmptyString(bean.getContainerNo()).isEmpty()){
				wherecon=wherecon +" and ContainerNo='"+bean.getContainerNo()+"'";
			}
			if(!CommonUtil.checkEmptyString(bean.getAccountof()).isEmpty()){
				wherecon=wherecon +" and Accountof='"+bean.getAccountof()+"'";
			}
			list = jdbcTemplate.query(ITTFormatQueryUtil.LIST + wherecon, new BeanPropertyRowMapper<ITTFormatBean>(
					ITTFormatBean.class));
			
			try {
				
				auditLogDao.auditLogForInsertList("", "F3522", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}catch (Exception e) {
			
		}
		return list;
	}
	@Override
	public ITTFormatResultBean bulkDelete(List<ITTFormatBean> littformatBean) {
		ITTFormatResultBean rbean=new ITTFormatResultBean();
		try{
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		for (ITTFormatBean bean:littformatBean ) {
			jdbcTemplate.update(ITTFormatQueryUtil.DELETE, new Object[] { bean.getId()});
			UserLog userLog = userlogDao.userLogForDelete(bean, bean.getId()+""+bean.getContainerNo(), userId);
			auditLogDao.auditLogForDelete(bean, userLog, bean.getId()+""+bean.getContainerNo());

			
		}
		rbean.setMessage("Data Deleted Successfully");
		rbean.setSuccess(true);
		}
		catch (Exception e) {
			rbean.setMessage("Unable to delete data");
			rbean.setSuccess(false);
		}
		return rbean;
	}
	
	private String getDoubleSplitValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				String a[]=text.split(".");
				if(a.length>0){
					decimalPlaces=a[0];
				}else{
					decimalPlaces = text;
				}
				
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}
	private String checkNullValue(String value) {
		try {

			if (value == null || value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}

}
