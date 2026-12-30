package com.feedertech.common.forgotpwd;

public class ForgotPasswordQueryUtil {
	public static final String selectCustomerList = "select * from (select mlo_code as id,mlo_name as text from mlo_master order by mlo_name) where rownum<1000";

public static final String INSERT_EMAILCOUNTTODAY_TODAY = " INSERT INTO email_policy(user_id, created_date) VALUES (?, now()) ";
	
	public static String CHECK_EXISTBYEMAILCOUNTTODAY_OR_NOT="select count(*) from email_policy where user_id=? and created_date between now() - interval '30 minutes' and now()";


}
