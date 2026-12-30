package com.feedertech.master.general.activityMaster;

import java.sql.Types;
import java.util.ArrayList;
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
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class ActivityMasterDAOImpl implements ActivitytMasterDAO {
	

@Autowired
AuditLogDAO auditLogDao;

@Autowired
UserLogDAO userlogDao;

	//private final static Logger LOGGER = LoggerFactory.getLogger(ActivityMasterDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@SuppressWarnings("deprecation")
	@Override
	public List<ActivityMasterBean> getActivityMasterList() throws CustomException {
		List<ActivityMasterBean> objActivityMasterBean = new ArrayList<ActivityMasterBean>();
		try {
			objActivityMasterBean = jdbcTemplate.query(ActivityMasterQueryUtil.GET_Activity_MASTER_LIST,
					new BeanPropertyRowMapper<ActivityMasterBean>(ActivityMasterBean.class));

			try {
				ActivityMasterBean beanLog = new ActivityMasterBean();
				auditLogDao.auditLogForInsertList(beanLog, "", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return objActivityMasterBean;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(ActivityMasterMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public boolean addActivitMasterInfo(ActivityMasterBean objActivityMasterBean) throws CustomException {
		boolean isAdded = false;
		int ActivitType = 0;
		boolean isExistActivit = isActivitCodeExist(objActivityMasterBean);
		if (!isExistActivit) {

			String activityCode = getMaxActivityCode();
			System.out.println("Activit status::" + objActivityMasterBean.getActivityFlag());
			if (objActivityMasterBean.getActivityFlag().equalsIgnoreCase("Y")) {
				objActivityMasterBean.setActivityFlag("Y");
			} else {
				objActivityMasterBean.setActivityFlag("N");
			}

			String activityShortCode = objActivityMasterBean.getActivityShortCode().toUpperCase();
			String activityName = objActivityMasterBean.getActivityName().toUpperCase();
			String applicablefor = objActivityMasterBean.getApplicablefor();
			objActivityMasterBean.setActivityCode(activityCode);
			try {
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] params = new Object[] { activityCode, activityName, objActivityMasterBean.getActivityFlag(), activityShortCode,
						applicablefor };
				int row = jdbcTemplate.update(ActivityMasterQueryUtil.ADD_Activity_MASTER_INFO, params, types);
				isAdded = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(objActivityMasterBean, activityCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objActivityMasterBean, userLog, null);

			} catch (DataAccessException e) {
				//LOGGER.error("Error in addCodeStandard", e);
				throw new CustomException(ActivityMasterMsgUtil.ERROR_LIST);
			}
		}
		return isAdded;

	}

	@Override
	public boolean updateActivitMasterInfo(ActivityMasterBean objActivityMasterBean) throws CustomException {
		boolean isAdded = false;
		String activityCode = objActivityMasterBean.getActivityCode();
		System.out.println("Activit status::" + objActivityMasterBean.getActivityFlag());
		if (objActivityMasterBean.getActivityFlag().equalsIgnoreCase("Y")) {
			objActivityMasterBean.setActivityFlag("Y");
		} else {
			objActivityMasterBean.setActivityFlag("N");
		}
		String activityShortCode = objActivityMasterBean.getActivityShortCode().toUpperCase();
		String activityName = objActivityMasterBean.getActivityName().toUpperCase();
		String applicablefor = objActivityMasterBean.getApplicablefor();
		try {
			ActivityMasterBean oldData = getactivityMasterInfo(activityCode);
			objActivityMasterBean.setActivityCode(activityCode);
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { activityName, objActivityMasterBean.getActivityFlag(), activityShortCode, applicablefor, activityCode };
			int row = jdbcTemplate.update(ActivityMasterQueryUtil.UPDATE_ACTIVITY_MASTER_INFO, params, types);
			isAdded = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForUpdate(oldData,objActivityMasterBean, activityCode, userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldData,objActivityMasterBean, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Update PortMaster", e);
			throw new CustomException(ActivityMasterMsgUtil.ERROR_LIST);
		}

		return isAdded;

	}

	private ActivityMasterBean getoldData(String activityCode) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ActivityMasterBean obj = jdbcTemplate.queryForObject(ActivityMasterQueryUtil.GET_Activity_MASTER_AUDIT, new Object[] { activityCode },
					new BeanPropertyRowMapper<ActivityMasterBean>(ActivityMasterBean.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}

	public String getMaxActivityCode() {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String activityCode = "";
		Map getActivityCode = jdbcTemplate.queryForMap(ActivityMasterQueryUtil.getCode);
		activityCode = (String) getActivityCode.get("activity_code");

		return activityCode;
	}

	public boolean isActivitCodeExist(ActivityMasterBean objActivityMasterBean) {
		boolean isExist = false;
		String activityShortName = objActivityMasterBean.getActivityShortCode().toUpperCase();
		String activityName = objActivityMasterBean.getActivityName().toUpperCase();
		try {
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { activityShortName, activityName };
			int rows = jdbcTemplate.queryForInt(ActivityMasterQueryUtil.IS_DUPLICATE_Activity, params, types);

			if (rows >= 1)
				isExist = true;
			else
				isExist = false;
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return isExist;

	}

	@Override
	public boolean deleteActivitMasterInfo(String objActivityMasterId) throws CustomException {
		boolean isDeleted = false;
		try {
			ActivityMasterBean oldData = getactivityMasterInfo(objActivityMasterId);
			int row = jdbcTemplate.update(ActivityMasterQueryUtil.DELETE_Activity_INFO, objActivityMasterId);
			isDeleted = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(oldData, objActivityMasterId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldData, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);
			throw new CustomException(ActivityMasterMsgUtil.ERROR_DELETE_Activity);
		}
		return isDeleted;
	}

	@Override
	public ActivityMasterBean getactivityMasterInfo(String objActivityMasterId) throws CustomException {
		ActivityMasterBean objActivityMasterBean = new ActivityMasterBean();
		try {

			Map ActivityMasterVal = jdbcTemplate.queryForMap(ActivityMasterQueryUtil.GET_Activity_MASTER + "'" + objActivityMasterId + "'");
			objActivityMasterBean.setActivityCode(String.valueOf(ActivityMasterVal.get("activity_code")));
			objActivityMasterBean.setActivityShortCode(String.valueOf(ActivityMasterVal.get("activity_short")));
			objActivityMasterBean.setActivityName(String.valueOf(ActivityMasterVal.get("activity_name")));
			objActivityMasterBean.setActivityFlag(String.valueOf(ActivityMasterVal.get("activity_flag")));
			objActivityMasterBean.setApplicablefor(String.valueOf(ActivityMasterVal.get("applicablefor")));

			objActivityMasterBean.isEdit(true);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(ActivityMasterMsgUtil.ERROR_LIST);
		}

		return objActivityMasterBean;
	}

}
