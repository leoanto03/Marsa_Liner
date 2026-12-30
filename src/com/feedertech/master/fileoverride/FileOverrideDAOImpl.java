package com.feedertech.master.fileoverride;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.auditlog.UserLogQueryUtil;
import com.feedertech.common.auditlog.UserLogUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class FileOverrideDAOImpl implements FileOverrideDAO {

	private static final Logger LOGGER = LoggerFactory.getLogger(FileOverrideDAOImpl.class);

	private static final String FORM_CODE = "F0401";
	private static final String TABLE_NAME = "FILE_OVERRIDE_LOG";

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public void logFileOverride(String fileName, String targetPath, String backupPath, long fileSize,
			Long previousFileSize, String ipAddress) {
		String uploadedBy = getLoggedInUserId();
		insertFileOverrideLog(fileName, targetPath, backupPath, fileSize, previousFileSize, uploadedBy, ipAddress);
		insertUserLog(fileName, targetPath, backupPath, fileSize, uploadedBy, ipAddress);
	}

	private void insertFileOverrideLog(String fileName, String targetPath, String backupPath, long fileSize,
			Long previousFileSize, String uploadedBy, String ipAddress) {
		try {
			Map<String, Object> paramMap = new HashMap<>();
			paramMap.put("fileName", fileName);
			paramMap.put("targetPath", targetPath);
			paramMap.put("backupPath", backupPath);
			paramMap.put("fileSize", fileSize);
			paramMap.put("previousFileSize", previousFileSize);
			paramMap.put("uploadedBy", uploadedBy);
			paramMap.put("ipAddress", ipAddress);

			namedParameterJdbcTemplate.update(FileOverrideQueryUtil.INSERT_FILE_OVERRIDE_LOG, paramMap);
		} catch (Exception e) {
			// the file is already on disk - never fail the request because the log row could not be written
			LOGGER.error("Error in insertFileOverrideLog", e);
		}
	}

	private void insertUserLog(String fileName, String targetPath, String backupPath, long fileSize, String uploadedBy,
			String ipAddress) {
		try {
			Map<String, Object> requestMap = new HashMap<>();
			requestMap.put("fileName", fileName);
			requestMap.put("targetPath", targetPath);
			requestMap.put("backupPath", backupPath);
			requestMap.put("fileSize", fileSize);

			Map<String, Object> userLogMap = new HashMap<>();
			userLogMap.put("employeeId", uploadedBy);
			userLogMap.put("formCode", FORM_CODE);
			userLogMap.put("actionType", UserLogUtil.AUDIT_ACTION_UPDATE);
			userLogMap.put("primaryDataId", fileName);
			userLogMap.put("tableName", TABLE_NAME);
			userLogMap.put("logDesc", "JS/JSP file " + fileName + " (" + fileSize + " bytes) overridden at " + targetPath
					+ " (previous kept as " + backupPath + ")");
			userLogMap.put("userip", ipAddress);
			userLogMap.put("requestJson", new ObjectMapper().writeValueAsString(requestMap));

			namedParameterJdbcTemplate.update(UserLogQueryUtil.INSERT_USER_LOG, userLogMap);
		} catch (Exception e) {
			LOGGER.error("Error in insertUserLog", e);
		}
	}

	@Override
	public Long getLastOverrideSize(String targetPath) {
		try {
			Map<String, Object> paramMap = new HashMap<>();
			paramMap.put("targetPath", targetPath);

			List<Long> sizeList = namedParameterJdbcTemplate.queryForList(FileOverrideQueryUtil.GET_LAST_OVERRIDE_SIZE,
					paramMap, Long.class);
			if (!sizeList.isEmpty()) {
				return sizeList.get(0);
			}
		} catch (Exception e) {
			LOGGER.error("Error in getLastOverrideSize", e);
		}
		return null;
	}

	@Override
	public List<FileOverrideBean> getFileOverrideLogList() {
		List<FileOverrideBean> fileOverrideLogList = new ArrayList<FileOverrideBean>();
		try {
			fileOverrideLogList = namedParameterJdbcTemplate.query(FileOverrideQueryUtil.GET_FILE_OVERRIDE_LOG_LIST,
					new HashMap<String, Object>(), new BeanPropertyRowMapper<>(FileOverrideBean.class));
		} catch (Exception e) {
			LOGGER.error("Error in getFileOverrideLogList", e);
		}
		return fileOverrideLogList;
	}

	private String getLoggedInUserId() {
		String userId = null;
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			if (authentication != null && authentication.getPrincipal() instanceof UserDetail) {
				userId = ((UserDetail) authentication.getPrincipal()).getUserId();
			}
		} catch (Exception e) {
			LOGGER.error("Error in getLoggedInUserId", e);
		}
		return userId;
	}

}
