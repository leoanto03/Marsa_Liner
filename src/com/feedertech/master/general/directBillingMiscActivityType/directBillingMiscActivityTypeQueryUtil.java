package com.feedertech.master.general.directBillingMiscActivityType;

public class directBillingMiscActivityTypeQueryUtil {
	/************* For Code Standard ******/
	
	public static final String GET_Activity_MASTER_LIST = " select activity_code activityCode, activity_name activityName,activity_flag activityFlag from direct_billing_misc_activity_type order by activity_code asc";
	
	public static final String ADD_Activity_MASTER_INFO = "INSERT INTO direct_billing_misc_activity_type(activity_code, activity_name,activity_flag) VALUES(?,?,?)";
	
	public static final String UPDATE_ACTIVITY_MASTER_INFO = "UPDATE direct_billing_misc_activity_type SET  activity_name=?, activity_flag=? WHERE Activity_CODE=?";
	
	public static final String IS_DUPLICATE_Activity = "select count(*)  from  direct_billing_misc_activity_type where UPPER(activity_name) = ?";
	
	public static final String DELETE_Activity_INFO = "delete FROM direct_billing_misc_activity_type WHERE ACTIVITY_CODE = ? ";
	
	public static final String GET_Activity_MASTER = " select activity_code , activity_name ,activity_flag from direct_billing_misc_activity_type where activity_code =  ";
	
	public static final String GET_Activity_MASTER_AUDIT = " select activity_code ,activity_short , activity_name ,activity_flag ,applicablefor from direct_billing_misc_activity_type where activity_code = ?";
	
	public static final String getCode = " SELECT CASE WHEN MAX(activity_code) IS NULL  THEN 'DMA001' ELSE rpad(MAX(activity_code),3,'DMA')|| lpad(cast(cast((SUBSTRING(MAX(activity_code),4)) as int)+1  as text),3,'0') END as activity_code FROM direct_billing_misc_activity_type";}
