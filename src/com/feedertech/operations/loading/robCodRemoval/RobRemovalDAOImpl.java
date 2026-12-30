package com.feedertech.operations.loading.robCodRemoval;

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
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class RobRemovalDAOImpl implements RobRemovalDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	//private final static Logger LOGGER = LoggerFactory.getLogger(RobRemovalDAOImpl.class);

	@Autowired
	
	DataSource dataSource;

	@SuppressWarnings("deprecation")
	
	
	@Override
	public RobRemovalResultBean addDistance(List<RobRemovalBean> objDistanceBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		boolean isSuccess = false;
		RobRemovalResultBean objrob = new RobRemovalResultBean();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);		
			String createdBy = userDetails.getUserId();
			
			for (RobRemovalBean rrbean : objDistanceBean){
				
           jdbcTemplate.update(RobRemovalQueryUtil.INSERT,new Object[] {rrbean.getRobCode(), rrbean.getRobReason(),
        		   rrbean.getRemarks(),createdBy
        		   
           });

			}
			objrob.setSuccess(true);
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCostCentre", e);

		}
		return objrob;
	}

	 
	
	
	@Override
	public List<RobRemovalBean> getRobList(int limit, int offset) throws CustomException {
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			
			List<RobRemovalBean> lRobBean = jdbcTemplate.query(RobRemovalQueryUtil.sGetRobValues, new BeanPropertyRowMapper<>(RobRemovalBean.class));
			
			try {
				auditLogDao.auditLogForInsertList("", "F3620", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return lRobBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}
	
	
}
