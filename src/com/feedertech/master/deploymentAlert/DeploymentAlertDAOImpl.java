package com.feedertech.master.deploymentAlert;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;

@Repository
@Transactional
public class DeploymentAlertDAOImpl implements DeploymentAlertDAO {

	private static final Logger LOGGER = Logger.getLogger(DeploymentAlertDAOImpl.class);

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	private AuditLogDAO auditLogDao;

	@Autowired
	private UserLogDAO userLogDao;

	/**
	 * Cached once system_notice is present. Until the setup script has run every
	 * read short-circuits, so a database that has not been migrated yet never
	 * issues a query against a missing table -- the banner poller simply returns
	 * "no alert" and every page keeps working.
	 */
	private volatile boolean tableReady = false;

	private boolean isReady() {
		if (tableReady) {
			return true;
		}
		try {
			Boolean ready = namedParameterJdbcTemplate.queryForObject(
					DeploymentAlertQueryUtil.CHECK_TABLE_READY, new MapSqlParameterSource(), Boolean.class);
			tableReady = Boolean.TRUE.equals(ready);
		} catch (DataAccessException e) {
			LOGGER.error("Error checking system_notice table", e);
			tableReady = false;
		}
		return tableReady;
	}

	@Override
	public DeploymentAlertBean getActiveAlert() {
		if (!isReady()) {
			return null;
		}
		try {
			List<DeploymentAlertBean> list = namedParameterJdbcTemplate.query(DeploymentAlertQueryUtil.GET_ACTIVE,
					new MapSqlParameterSource(), new BeanPropertyRowMapper<>(DeploymentAlertBean.class));
			return list.isEmpty() ? null : list.get(0);
		} catch (DataAccessException e) {
			// The banner sits on every page; a failed read must never break it.
			LOGGER.error("Error getting active deployment alert", e);
			return null;
		}
	}

	@Override
	public DeploymentAlertBean getCurrent() {
		if (!isReady()) {
			return null;
		}
		try {
			List<DeploymentAlertBean> list = namedParameterJdbcTemplate.query(DeploymentAlertQueryUtil.GET_CURRENT,
					new MapSqlParameterSource(), new BeanPropertyRowMapper<>(DeploymentAlertBean.class));
			return list.isEmpty() ? null : list.get(0);
		} catch (DataAccessException e) {
			LOGGER.error("Error getting current deployment alert", e);
			return null;
		}
	}

	@Override
	public List<DeploymentAlertBean> getHistory() {
		if (!isReady()) {
			return new ArrayList<>();
		}
		try {
			return namedParameterJdbcTemplate.query(DeploymentAlertQueryUtil.GET_HISTORY, new MapSqlParameterSource(),
					new BeanPropertyRowMapper<>(DeploymentAlertBean.class));
		} catch (DataAccessException e) {
			LOGGER.error("Error getting deployment alert history", e);
			return new ArrayList<>();
		}
	}

	@Override
	public int saveAndEnable(DeploymentAlertBean bean, String userId) throws CustomException {
		try {
			// Only ever one live notice: retire whatever is open before enabling this one.
			MapSqlParameterSource off = new MapSqlParameterSource();
			off.addValue("modifiedBy", userId);
			namedParameterJdbcTemplate.update(DeploymentAlertQueryUtil.DEACTIVATE_ALL_ACTIVE, off);

			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("message", bean.getMessage());
			params.addValue("severity", bean.getSeverity());
			params.addValue("startTime", bean.getStartTime());
			params.addValue("endTime", bean.getEndTime());
			params.addValue("createdBy", userId);

			Integer newId = namedParameterJdbcTemplate.queryForObject(DeploymentAlertQueryUtil.INSERT, params,
					Integer.class);

			bean.setNoticeId(newId);
			bean.setActive(DeploymentAlertConstants.ACTIVE);
			UserLog userLog = userLogDao.userLogForInsert(bean, String.valueOf(newId), userId);
			auditLogDao.auditLogForInsert(bean, userLog, null);

			return newId == null ? 0 : newId;
		} catch (DataAccessException e) {
			LOGGER.error("Error saving deployment alert", e);
			throw new CustomException(DeploymentAlertMsgUtil.ERROR_SAVE);
		}
	}

	@Override
	public boolean disable(int noticeId, String userId) throws CustomException {
		try {
			DeploymentAlertBean oldBean = getById(noticeId);
			if (oldBean == null) {
				return false;
			}
			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("noticeId", noticeId);
			params.addValue("modifiedBy", userId);
			int rows = namedParameterJdbcTemplate.update(DeploymentAlertQueryUtil.DISABLE_ONE, params);
			if (rows > 0) {
				DeploymentAlertBean newBean = getById(noticeId);
				UserLog userLog = userLogDao.userLogForUpdate(oldBean, newBean, String.valueOf(noticeId), userId);
				auditLogDao.auditLogForUpdate(oldBean, newBean, userLog, null);
				return true;
			}
			return false;
		} catch (DataAccessException e) {
			LOGGER.error("Error disabling deployment alert", e);
			throw new CustomException(DeploymentAlertMsgUtil.ERROR_DISABLE);
		}
	}

	private DeploymentAlertBean getById(int noticeId) {
		List<DeploymentAlertBean> list = namedParameterJdbcTemplate.query(DeploymentAlertQueryUtil.GET_BY_ID,
				new MapSqlParameterSource("noticeId", noticeId), new BeanPropertyRowMapper<>(DeploymentAlertBean.class));
		return list.isEmpty() ? null : list.get(0);
	}
}
