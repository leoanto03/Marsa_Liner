package com.feedertech.common.forgotpwd;

import java.sql.Types;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.employee.empmaster.EmpmasterBean;
import com.feedertech.master.employee.empmaster.EmpmasterQueryUtil;
import com.feedertech.master.employee.empmaster.EmpmasterResultBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class ForgotPasswordDAOImpl implements ForgotPasswordDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ForgotPasswordDAOImpl.class);

	@Autowired
	DataSource dataSource;
	@Autowired
	JdbcTemplate jdbcTemplate;


	@Override
	public UserDetail checkUser( String userId) {
		UserDetail user = new UserDetail();
		try {

		
		} catch (DataAccessException e) {
			//LOGGER.error("Error in rebate save error ", e);
		}
		return user;
	}

	@Override
	public EmpmasterResultBean updateUserPassword(EmpmasterBean objEmpmasterBean) throws CustomException {
		EmpmasterResultBean resultBean = new EmpmasterResultBean();
		resultBean.setSuccess(false);
		int value = 0;
		try {
//			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//
//			UserDetail user = userMasterServiceDAO.loadUserByUsername(userDetails.getUserId());
//			if (!(user.getPassword()).equals(CommonUtil.encrypt(objEmpmasterBean.getConfrmPwd()))) {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				String pswd = CommonUtil.encrypt(objEmpmasterBean.getConfrmPwd());

				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] params = new Object[] { pswd, objEmpmasterBean.getEmpId(), objEmpmasterBean.getEmpId() };

				value = jdbcTemplate.update(EmpmasterQueryUtil.SUpadatePassword, params, types);
				if (value > 0) {
					resultBean.setSuccess(true);
				} else {
					resultBean.setSuccess(false);
					resultBean.setErrors("Please try Later!");
				}
//			} else {
//				resultBean.setErrors("New Password Should be Diff. from Old Password!");
//			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@Override
	public int existsByEmailCountToday(String userId) {
		int j = jdbcTemplate.queryForInt(ForgotPasswordQueryUtil.CHECK_EXISTBYEMAILCOUNTTODAY_OR_NOT,new Object[] { userId });
		return j;
	}

	@Override
	public String insertEmailCountToday(String userId) throws CustomException {
		try {
			jdbcTemplate.update(ForgotPasswordQueryUtil.INSERT_EMAILCOUNTTODAY_TODAY,new Object[] { userId});
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
