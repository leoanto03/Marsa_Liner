package com.feedertech.common.forgotpwd;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.employee.empmaster.EmpmasterBean;
import com.feedertech.master.employee.empmaster.EmpmasterResultBean;
import com.feedertech.master.user.UserDetail;


public interface ForgotPasswordDAO {

	public UserDetail checkUser(  String userId);
	
	public EmpmasterResultBean updateUserPassword(EmpmasterBean objEmpmasterBean) throws CustomException;
	
	public int existsByEmailCountToday(String userId)  throws CustomException;

	public String insertEmailCountToday(String userId)  throws CustomException;


}
