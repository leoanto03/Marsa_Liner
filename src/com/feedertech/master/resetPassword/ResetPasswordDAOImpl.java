package com.feedertech.master.resetPassword;

import java.sql.Types;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;

@Repository
public class ResetPasswordDAOImpl implements ResetPasswordDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ResetPasswordDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@SuppressWarnings("deprecation")
	@Override
	public boolean submitNewPassWord(ResetPasswordBean objResetPasswordBean) throws CustomException {
		boolean isSuccess = false;
		int i = 1;

		try {
			int value = 0, userId;
			int[] type = new int[] { Types.VARCHAR };
			Object[] param = new Object[] { objResetPasswordBean.getUserId() };
			userId = jdbcTemplate.queryForInt(ResetPasswordQueryUtil.sGetUserId,new Object[]{objResetPasswordBean.getUserId()});
			//userId = jdbcTemplate.update(ResetPasswordQueryUtil.sGetUserId, param, type);
			if (userId != 0) {
				String pswd = CommonUtil.encrypt(objResetPasswordBean.getPwdName());
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR };
				Object[] params = new Object[] { pswd, objResetPasswordBean.getUserId() };

				value = jdbcTemplate.update(ResetPasswordQueryUtil.sResetPassword, params, types);
			} else {
				isSuccess = false;
			}
			if (value != 0) {
				isSuccess = true;
			}
			
			try {
				auditLogDao.auditLogForInsertList(new Object(), "F0338", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception ae) {
			//LOGGER.error("Error in resetting password", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return isSuccess;
	}

}
