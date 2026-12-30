package com.feedertech.common.VoyageSyncLog;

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
import com.feedertech.master.ITSupport.ITSupportBean;
import com.feedertech.master.ITSupport.ITSupportQueryUtil;
import com.feedertech.master.ITSupport.ITSupportResultBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class VoyageSyncLogDAOImplementation implements VoyageSyncLogDAO {
	 private final static Logger LOGGER = LoggerFactory.getLogger(VoyageSyncLogDAOImplementation.class);
	 
	  @Autowired
	    DataSource dataSource;

	    @Autowired
	    JdbcTemplate jdbcTemplate;

	    @Autowired
	    AuditLogDAO auditLogDao;

	    @Autowired
	    UserLogDAO userlogDao;
	    @Override
	    public List<VoyageSyncLogBean> getVoyageSyncLogList(int limit, int offset) {
	        List<VoyageSyncLogBean> VoyageSyncLogListBean = new ArrayList<>();
	        try {
	        	VoyageSyncLogListBean = jdbcTemplate.query(VoyageSyncLogQureyUtil.GET_VOYAGE_SYNC_LOG_LIST, new BeanPropertyRowMapper<>(VoyageSyncLogBean.class));
	        } catch (DataAccessException e) {
	            LOGGER.error("Error in List", e);
	        }
	        return VoyageSyncLogListBean;
	    }
	    
	    @Override
		public List<VoyageSyncLogBean> getSafeenLogList(int limit, int offset) {
	        List<VoyageSyncLogBean> VoyageSyncLogListBean = new ArrayList<>();
	        try {
	        	VoyageSyncLogListBean = jdbcTemplate.query(VoyageSyncLogQureyUtil.GET_SAFEEN_SYNC_LOG_LIST, new BeanPropertyRowMapper<>(VoyageSyncLogBean.class));
	        } catch (DataAccessException e) {
	            LOGGER.error("Error in List", e);
	        }
	        return VoyageSyncLogListBean;
	    }
	    
	    @Override
		public VoyageSyncLogBean getdiscription(Integer logid) {
	    	VoyageSyncLogBean bean = new VoyageSyncLogBean();
	    	//VoyageSyncLogResultBean resultBean = new VoyageSyncLogResultBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {

				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				bean = jdbcTemplate.queryForObject(VoyageSyncLogQureyUtil.GET_DISCRIPTION, new Object[] { logid }, new BeanPropertyRowMapper<>(VoyageSyncLogBean.class));
				// bean.setIsAgent(userDetails.getIsVendor());
				//resultBean.setSupportBean(bean);
			} catch (DataAccessException e) {
			}
			return bean;
		}
	    
	    @Override
		public MasterSyncLogBean getmasterdiscription(Integer logid) {
	    	MasterSyncLogBean bean = new MasterSyncLogBean();
	    	//VoyageSyncLogResultBean resultBean = new VoyageSyncLogResultBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {

				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				bean = jdbcTemplate.queryForObject(VoyageSyncLogQureyUtil.GET_MASTER_DISCRIPTION, new Object[] { logid }, new BeanPropertyRowMapper<>(MasterSyncLogBean.class));
				// bean.setIsAgent(userDetails.getIsVendor());
				//resultBean.setSupportBean(bean);
			} catch (DataAccessException e) {
				e.printStackTrace();
			}
			return bean;
		}
	    
	    @Override
	    public List<MasterSyncLogBean> getmasterSyncLogList(int limit, int offset) {
	        List<MasterSyncLogBean> VoyageSyncLogListBean = new ArrayList<>();
	        try {
	        	VoyageSyncLogListBean = jdbcTemplate.query(VoyageSyncLogQureyUtil.GET_MASTER_SYNC_LOG, new BeanPropertyRowMapper<>(MasterSyncLogBean.class));
	        } catch (DataAccessException e) {
	            LOGGER.error("Error in List", e);
	        }
	        return VoyageSyncLogListBean;
	    }
	

}