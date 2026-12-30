package com.feedertech.master.user.recentlyChanged;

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
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class RecentlyChangedDAOImplementation implements RecentlyChangedDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(RecentlyChangedDAOImplementation.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<RecentlyChangedBean> getRecentlyChangedList(int limit, int offset) {
		List<RecentlyChangedBean> lRecentlyChangedBean = new ArrayList<>();
		try {

			lRecentlyChangedBean = jdbcTemplate.query(RecentlyChangedQueryUtil.GET_RECENTLY_CHANGED_LIST, new BeanPropertyRowMapper<>(
					RecentlyChangedBean.class));
			
			try {
				RecentlyChangedBean beanLog = new RecentlyChangedBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
		}
		return lRecentlyChangedBean;
	}
	
	@Override
	public List<RecentlyChangedBean> getFormNameList() {
		List<RecentlyChangedBean> formNameList = new ArrayList<>();
		
		try {
			
			formNameList = jdbcTemplate.query(RecentlyChangedQueryUtil.GET_FORM_NAME_LIST, new BeanPropertyRowMapper<>(RecentlyChangedBean.class));
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in form name list", e);
		}
		return formNameList;
	}


	@Override
	public RecentlyChangedBean saveRecentlyChangedList(RecentlyChangedBean objRecentlyChangedBean) {
 		String maxNumber = "";
 		RecentlyChangedBean rbean = new RecentlyChangedBean();
		
		try {	
			
			maxNumber = jdbcTemplate.queryForObject(RecentlyChangedQueryUtil.GET_RECENTLY_CHANGED_CODE, new Object[] {},String.class);
				 			
				
				int iExgSave = jdbcTemplate.update(RecentlyChangedQueryUtil.SAVE_RECENTLY_CHANGED, new Object[] { objRecentlyChangedBean.getFormName(),
						objRecentlyChangedBean.getChanges(),objRecentlyChangedBean.getImplDate(),objRecentlyChangedBean.getUserName()});
				
					rbean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Insert"+ e.getMessage());
			rbean.setMessage("Error in Insert" + e.getMessage());
			rbean.setSuccess(false);

		}
 		return rbean;
	}

	
	

	@Override
	public RecentlyChangedBean editRecentlyChangedList(String RecentlyChangedCode) {

		RecentlyChangedBean objRecentlyChangedBean = new RecentlyChangedBean();
		int rCCode = Integer.parseInt(RecentlyChangedCode);
		try {
			objRecentlyChangedBean = jdbcTemplate.queryForObject(RecentlyChangedQueryUtil.GET_RECENTLY_CHANGED_LIST_ON_EDIT,
					new Object[] { rCCode }, new BeanPropertyRowMapper<>(RecentlyChangedBean.class));
			objRecentlyChangedBean.setSuccess(true);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get the List", e);
		}
		return objRecentlyChangedBean;
	}

	@Override
	public RecentlyChangedBean updateRecentlyChangedList(RecentlyChangedBean objRecentlyChangedBean) {

		RecentlyChangedBean rbean = new RecentlyChangedBean();
		
		try {
						
			 int rCCode =Integer.parseInt( objRecentlyChangedBean.getRecentlyChangedCode());
			 			
			int iExgUpd = jdbcTemplate.update(
					RecentlyChangedQueryUtil.UPDATE_RECENTLY_CHANGED_DATA,
					new Object[] {  objRecentlyChangedBean.getFormName(), objRecentlyChangedBean.getChanges(), objRecentlyChangedBean.getImplDate(), objRecentlyChangedBean.getUserName(),rCCode });
			
			rbean.setSuccess(true);	
			
		}catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Insert"+ e.getMessage());
			rbean.setMessage("Error in Insert" + e.getMessage());
			rbean.setSuccess(false);

		}
		
 		return rbean;
	}

	
	@Override
	public boolean deleteRecentlyChangedList(String rCCode) {

		boolean issucces = false;
		int value = 0;
		RecentlyChangedBean objRecentlyChangedBean ;
		objRecentlyChangedBean = editRecentlyChangedList(rCCode);
		int RC_Code = Integer.parseInt(rCCode);
		try {
			value = jdbcTemplate.update(RecentlyChangedQueryUtil.DELETE_RECENTLY_CHANGED, RC_Code);
			issucces = true;
				
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
		}
		return issucces;
	}

	
	@Override
	public RecentlyChangedBean marqueeList(RecentlyChangedBean objRecentlyChangedBean) {

 		RecentlyChangedBean rbean = new RecentlyChangedBean();
 		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
 		String userId = userDetails.getUserId();		
		try {				 			
				
			rbean = jdbcTemplate.queryForObject(RecentlyChangedQueryUtil.GET_MARQUEE_LIST,new Object[] {userId}, new BeanPropertyRowMapper<>(RecentlyChangedBean.class));
			
				rbean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in marquee list"+ e.getMessage());
			rbean.setMessage("Error in marquee list" + e.getMessage());
			rbean.setSuccess(false);

		}
 		return rbean;
	}
	
	
}