package com.feedertech.master.resetPassword;

import com.feedertech.common.util.CustomException;

public interface ResetPasswordDAO {
	public boolean submitNewPassWord(ResetPasswordBean objResetPasswordBean) throws CustomException;
}
