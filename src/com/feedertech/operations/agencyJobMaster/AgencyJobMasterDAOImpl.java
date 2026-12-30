package com.feedertech.operations.agencyJobMaster;

import java.math.BigDecimal;
import java.sql.Types;
import java.util.List;
import java.util.Map;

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
import com.feedertech.master.vessel.VesselMasterMsgUtil;

@Repository
public class AgencyJobMasterDAOImpl implements AgencyJobMasterDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AgencyJobMasterDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<AgencyJobMasterBean> getAgencyJobMasterList() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<AgencyJobMasterBean> charterHirelIst = null;
		try {
			charterHirelIst = jdbcTemplate.query(AgencyJobMasterQueryUtil.getAgencyJobMasterList,new BeanPropertyRowMapper<>(AgencyJobMasterBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return charterHirelIst;
	}
	

	@Override
	public AgencyJobMasterResultBean insertAgencyJobMaster(AgencyJobMasterBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AgencyJobMasterResultBean beanOp = new AgencyJobMasterResultBean();
		beanOp.setSuccess(false);
		beanOp.setMessage("Not Saved");
		try {
			int countExist = jdbcTemplate.queryForObject(AgencyJobMasterQueryUtil.checkAgencyJobMasterExist, new Object[] { bean.getAgencyJobName().trim() }, Integer.class);
			if (countExist == 0) {
				jdbcTemplate.update(AgencyJobMasterQueryUtil.insert_agency_job_master,new Object[] {bean.getAgencyJobCategory(), bean.getAgencyJobName().trim(), bean.getActualCost(), bean.getRevenue(), userDetails.getUserId()});
				beanOp.setSuccess(true);
			} else {
				beanOp.setSuccess(false);
				beanOp.setMessage("Already data exist for the Agency Name");
			}
		} catch (Exception e) {
			e.printStackTrace();
			beanOp.setSuccess(false);
			beanOp.setMessage("Error in Save");
		}
		return beanOp;
	}

	//edit
	@Override
	public AgencyJobMasterBean editAgencyJobMaster(int agencyId) throws CustomException {
		AgencyJobMasterBean objBean = new AgencyJobMasterBean();
		BigDecimal actualCost = null;
		BigDecimal revenueNew = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] { agencyId };
			Map<String, Object> row = jdbcTemplate.queryForMap(AgencyJobMasterQueryUtil.edit_agency_job_master, params, types);			
			objBean.setAgencyJobId((Integer) row.get("agencyJobId"));
			objBean.setAgencyJobName((String) row.get("agencyJobName"));
			objBean.setAgencyJobCategory((String) row.get("agencyJobCategory"));
			actualCost = (BigDecimal) row.get("actualCost");
			revenueNew = (BigDecimal) row.get("revenue");
			objBean.setActualCost(actualCost.doubleValue());
			objBean.setRevenue(revenueNew.doubleValue());
			objBean.setEdit(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getEdit", e);
			throw new CustomException(VesselMasterMsgUtil.ERROR_ADD);
		}
		return objBean;
	}


	@Override
	public AgencyJobMasterResultBean updateAgencyJobMaster(AgencyJobMasterBean bean) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AgencyJobMasterResultBean beanOp = new AgencyJobMasterResultBean();
		beanOp.setSuccess(false);
		beanOp.setMessage("Not Saved");
		try {
			int countExist = jdbcTemplate.queryForObject(AgencyJobMasterQueryUtil.checkAgencyJobMasterExist + " and agency_job_id!="+bean.getAgencyJobId(), new Object[] { bean.getAgencyJobName().trim() }, Integer.class);
			if (countExist == 0) {
				jdbcTemplate.update(AgencyJobMasterQueryUtil.update_agency_job_master, new Object[] { bean.getAgencyJobCategory(), bean.getAgencyJobName().trim(), bean.getActualCost(), bean.getRevenue(), userDetails.getUserId(), bean.getAgencyJobId() });
				beanOp.setSuccess(true);
			} else {
				beanOp.setSuccess(false);
				beanOp.setMessage("Already data exist for the Agency Name");
			}
		} catch (Exception e) {
			e.printStackTrace();
			beanOp.setSuccess(false);
			beanOp.setMessage("Error in Update");
		}
		return beanOp;
	
	}

	@Override
	public boolean deleteAgencyJobMaster(int agencyId) throws CustomException {
		boolean isDeleted = false;
		int val = 0;
		//AgencyJobMasterBean bean = getempvalues(agencyId);
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			val = jdbcTemplate.update(AgencyJobMasterQueryUtil.delete_agency_job_master, agencyId);
			isDeleted = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			//UserLog userLog = userlogDao.userLogForDelete(bean, agencyId, userDetails.getUserId());
			//auditLogDao.auditLogForDelete(bean, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);
			e.printStackTrace();
			throw new CustomException(CodeStandardMsgUtil.ERROR_DELETE);
		}
		return isDeleted;
	}
	
}
