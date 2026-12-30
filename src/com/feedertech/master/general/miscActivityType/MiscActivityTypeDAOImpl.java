package com.feedertech.master.general.miscActivityType;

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
import com.feedertech.master.general.activityMaster.ActivityMasterMsgUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class MiscActivityTypeDAOImpl implements MiscActivityTypeDAO {
	

@Autowired
AuditLogDAO auditLogDao;

@Autowired
UserLogDAO userlogDao;

	//private final static Logger LOGGER = LoggerFactory.getLogger(MiscActivityTypeDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@SuppressWarnings("deprecation")
	@Override
	public List<MiscActivityTypeBean> getActivityMasterList() throws CustomException {
		List<MiscActivityTypeBean> objActivityMasterBean = new ArrayList<>();
		try {
			objActivityMasterBean = jdbcTemplate.query(MiscActivityTypeQueryUtil.GET_Activity_MASTER_LIST,
					new BeanPropertyRowMapper<>(MiscActivityTypeBean.class));

			try {
				MiscActivityTypeBean beanLog = new MiscActivityTypeBean();
				auditLogDao.auditLogForInsertList(beanLog, "", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
			return objActivityMasterBean;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(MiscActivityTypeMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public boolean addActivitMasterInfo(MiscActivityTypeBean objActivityMasterBean) throws CustomException {
		boolean isAdded = false;
		int ActivitType = 0;
		// CHECK CODE ALREADY EXIST
		boolean isExistActivit = isActivitCodeExist(objActivityMasterBean);
		
		if (!isExistActivit) {
			
			// Generating activity code
			String activityCode = getMaxActivityCode();
			
			System.out.println("Activity status::" + objActivityMasterBean.getActivityFlag());
			if (objActivityMasterBean.getActivityFlag().equalsIgnoreCase("Y")) {
				objActivityMasterBean.setActivityFlag("Y");
			} else {
				objActivityMasterBean.setActivityFlag("N");
			}

			//String activityShortCode = objActivityMasterBean.getActivityShortCode().toUpperCase();
			String activityName = objActivityMasterBean.getActivityName().toUpperCase();
			//String applicablefor = objActivityMasterBean.getApplicablefor();
			objActivityMasterBean.setActivityCode(activityCode);
			try {
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR};
				Object[] params = new Object[] { activityCode, activityName, objActivityMasterBean.getActivityFlag()};
				int row = jdbcTemplate.update(MiscActivityTypeQueryUtil.ADD_Activity_MASTER_INFO, params, types);
				isAdded = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				
				UserLog userLog = userlogDao.userLogForInsert(objActivityMasterBean, activityCode, userDetails.getUserId());
				
				auditLogDao.auditLogForInsert(objActivityMasterBean, userLog, null);

			} catch (DataAccessException e) {
				//LOGGER.error("Error in addCodeStandard", e);
				throw new CustomException(MiscActivityTypeMsgUtil.ERROR_LIST);
			}
		}
		return isAdded;

	}

	@Override
	public boolean updateActivitMasterInfo(MiscActivityTypeBean objActivityMasterBean) throws CustomException {
		boolean isAdded = false;
		String activityCode = objActivityMasterBean.getActivityCode();
		System.out.println("Activit status::" + objActivityMasterBean.getActivityFlag());
		if (objActivityMasterBean.getActivityFlag().equalsIgnoreCase("Y")) {
			objActivityMasterBean.setActivityFlag("Y");
		} else {
			objActivityMasterBean.setActivityFlag("N");
		}
		//String activityShortCode = objActivityMasterBean.getActivityShortCode().toUpperCase();
		String activityName = objActivityMasterBean.getActivityName().toUpperCase();
		//String applicablefor = objActivityMasterBean.getApplicablefor();
		try {
			MiscActivityTypeBean oldData = getactivityMasterInfo(activityCode);
			objActivityMasterBean.setActivityCode(activityCode);
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { activityName, objActivityMasterBean.getActivityFlag(),activityCode };
			int row = jdbcTemplate.update(MiscActivityTypeQueryUtil.UPDATE_ACTIVITY_MASTER_INFO, params, types);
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

	private MiscActivityTypeBean getoldData(String activityCode) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			MiscActivityTypeBean obj = jdbcTemplate.queryForObject(MiscActivityTypeQueryUtil.GET_Activity_MASTER_AUDIT, new Object[] { activityCode },
					new BeanPropertyRowMapper<>(MiscActivityTypeBean.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}

	public String getMaxActivityCode() {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String activityCode = "";
		Map getActivityCode = jdbcTemplate.queryForMap(MiscActivityTypeQueryUtil.getCode);
		activityCode = (String) getActivityCode.get("activity_code");

		return activityCode;
	}

	public boolean isActivitCodeExist(MiscActivityTypeBean objActivityMasterBean) {
		boolean isExist = false;
		//String activityShortName = objActivityMasterBean.getActivityShortCode().toUpperCase();
		String activityName = objActivityMasterBean.getActivityName().toUpperCase();
		try {
			int[] types = new int[] { Types.VARCHAR};
			Object[] params = new Object[] {activityName };
			int rows = jdbcTemplate.queryForInt(MiscActivityTypeQueryUtil.IS_DUPLICATE_Activity, params, types);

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
			MiscActivityTypeBean oldData = getactivityMasterInfo(objActivityMasterId);
			int row = jdbcTemplate.update(MiscActivityTypeQueryUtil.DELETE_Activity_INFO, objActivityMasterId);
			isDeleted = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(oldData, objActivityMasterId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldData, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);
			throw new CustomException(MiscActivityTypeMsgUtil.ERROR_DELETE_Activity);
		}
		return isDeleted;
	}

	@Override
	public MiscActivityTypeBean getactivityMasterInfo(String objActivityMasterId) throws CustomException {
		MiscActivityTypeBean objActivityMasterBean = new MiscActivityTypeBean();
		try {

			Map ActivityMasterVal = jdbcTemplate.queryForMap(MiscActivityTypeQueryUtil.GET_Activity_MASTER + "'" + objActivityMasterId + "'");
			objActivityMasterBean.setActivityCode(String.valueOf(ActivityMasterVal.get("activity_code")));
			//objActivityMasterBean.setActivityShortCode(String.valueOf(ActivityMasterVal.get("activity_short")));
			objActivityMasterBean.setActivityName(String.valueOf(ActivityMasterVal.get("activity_name")));
			objActivityMasterBean.setActivityFlag(String.valueOf(ActivityMasterVal.get("activity_flag")));
			//objActivityMasterBean.setApplicablefor(String.valueOf(ActivityMasterVal.get("applicablefor")));

			objActivityMasterBean.isEdit(true);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(MiscActivityTypeMsgUtil.ERROR_LIST);
		}

		return objActivityMasterBean;
	}

}
