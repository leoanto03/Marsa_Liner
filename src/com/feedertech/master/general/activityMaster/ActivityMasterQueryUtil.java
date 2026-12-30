package com.feedertech.master.general.activityMaster;

public class ActivityMasterQueryUtil {
	/************* For Code Standard ******/
	
	public static final String GET_Activity_MASTER_LIST = " select activity_code activityCode,activity_short activityShortCode, activity_name activityName,activity_flag activityFlag,applicablefor from Activity_master order by activity_code desc";
	public static final String ADD_Activity_MASTER_INFO = "INSERT INTO Activity_MASTER(activity_code, activity_name,activity_flag,activity_short,applicablefor) VALUES(?,?,?,?,?)";
	public static final String UPDATE_ACTIVITY_MASTER_INFO = "UPDATE Activity_MASTER SET  activity_name=?, activity_flag=?, activity_short=?, applicablefor=? WHERE Activity_CODE=?";
	public static final String IS_DUPLICATE_Activity = "select count(*)  from  ACTIVITY_MASTER where UPPER(activity_short) = ? OR UPPER(activity_name) = ?";
	public static final String DELETE_Activity_INFO = "delete FROM ACTIVITY_MASTER WHERE ACTIVITY_CODE = ? ";
	public static final String GET_Activity_MASTER = " select activity_code ,activity_short , activity_name ,activity_flag ,applicablefor from Activity_master where activity_code =  ";
	public static final String GET_Activity_MASTER_AUDIT = " select activity_code ,activity_short , activity_name ,activity_flag ,applicablefor from Activity_master where activity_code = ?";
	public static final String getCode = " SELECT CASE WHEN MAX(activity_code) IS NULL  THEN 'A0001' ELSE rpad(MAX(activity_code),1,'A')|| lpad(cast(cast((SUBSTRING(MAX(activity_code),4)) as int)+1  as text),4,'0') END as activity_code FROM activity_master";
}
