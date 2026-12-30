package com.feedertech.common.forgotpwd;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.employee.empmaster.EmpmasterBean;
import com.feedertech.master.employee.empmaster.EmpmasterResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.user.UserMasterDAO;

@Service
public class ForgotPasswordServiceImpl implements ForgotPasswordService {

	@Autowired
	ForgotPasswordDAO frgtPwdDao;

	@Autowired
	UserMasterDAO userMasterServiceDAO;
	
	@Override
	public UserDetail checkUser(  String userId)  {
		UserDetail usr = new UserDetail();
		try {
			usr =   userMasterServiceDAO.loadUserByUsername(userId);
		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return usr;
//		return frgtPwdDao.checkUser( userId);
	}

	@Override
	public EmpmasterResultBean updateUserPassword(EmpmasterBean objEmpmasterBean) throws CustomException {
		// TODO Auto-generated method stub
		return frgtPwdDao.updateUserPassword(objEmpmasterBean);
	}
	
	@Override
	public int existsByEmailCountToday(String userId) throws CustomException {
		// TODO Auto-generated method stub
		return frgtPwdDao.existsByEmailCountToday(userId);
	}

	@Override
	public String insertEmailCountToday(String userId)throws CustomException {
		// TODO Auto-generated method stub
		return frgtPwdDao.insertEmailCountToday(userId);
	}
}
