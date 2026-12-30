package com.feedertech.master.scheduler;

public class SchedulerQueryUtil {

	//public static String GETSCHEDULERSAMPLEALL = "SELECT  SCHENO as schedId ,TASKNAME as taskName,to_char(NEXTRUNTIME,'dd/mm/yyyy hh24:mi') as nextRunTime,to_char(LASTRUNTIME,'dd/mm/yyyy hh24:mi')  as lastRunTime, method_name methodName,package_name packageName, STATUS as status,cron cron FROM SCHEDULERINFO order by SCHENO ";*/

	public static String GETSCHEDULERSAMPLEALL = "with tmp2 as (SELECT si.SCHENO as schedId ,TASKNAME as taskName,to_char(NEXTRUNTIME,'dd/mm/yyyy hh24:mi') as nextRunTime, to_char(LASTRUNTIME,'dd/mm/yyyy hh24:mi') as lastRunTime, method_name methodName,package_name packageName, STATUS as status,cron cron, scheduler_on_off as schedulerOnOff, posting_related as posting,case when sil.scheduler_id like '%SC%' and count(sil.scheduler_id) =2 then 'Pass' :: varchar when sil.scheduler_id like '%SM%' and count(sil.scheduler_id)=4 then 'Pass' :: varchar when sil.scheduler_id like '%SM%' and count(sil.scheduler_id)<2 then 'Fail' :: varchar when sil.scheduler_id like '%SC%' and count(sil.scheduler_id)=1 then 'Fail' :: varchar end as pfstatus FROM SCHEDULERINFO si " + 
			"inner join schedulerinfo_log sil on sil.scheno = si.scheno where sil.log_date::date = current_date " + 
			"group by si.scheno,si.taskname,si.nextruntime,si.lastruntime,si.method_name,si.package_name,si.status,si.cron,si.scheduler_on_off, si.posting_related,sil.scheduler_id order by si.SCHENO)," + 
			"tmp3 as (SELECT SCHENO as schedId ,TASKNAME as taskName,to_char(NEXTRUNTIME,'dd/mm/yyyy hh24:mi') as nextRunTime,to_char(LASTRUNTIME,'dd/mm/yyyy hh24:mi') as lastRunTime," + 
			"method_name methodName,package_name packageName, STATUS as status,cron cron,scheduler_on_off as schedulerOnOff, posting_related as posting,'' :: varchar as pfstatus FROM SCHEDULERINFO order by SCHENO) " + 
			"select * from tmp2 where pfstatus <> '' and pfstatus is not null " + 
			"UNION ALL " + 
			"select * from tmp3 where schedId not in (select schedId from tmp2 where pfstatus <> '' and pfstatus is not null) order by schedId ASC";
	
	
	public static final String cron_update_test="update SCHEDULERINFO set lastruntime=now(),nextruntime=nextruntime+interval '1h'*cron_time_gap_hrs+interval'1min'*cron_time_gap_mins  where TASKNAME=?";

	public static final String manual_update_test="update SCHEDULERINFO set lastruntime=now()  where SCHENO=?";
	
	//public static final String log_update = "insert into schedulerinfo_log(scheno,comments,log_date) values(?,?,now())";
	
	public static final String log_update = "insert into schedulerinfo_log(scheno,comments,scheduler_id,log_date,ip_address) values(?,?,?,now(),?)";

	public static final String Generate_Sch_seq= "SELECT CASE WHEN (MAX(scheduler_id)) IS NULL THEN '000001' ELSE rpad(MAX(scheduler_id),'2','SC')|| (max(SUBSTRING(scheduler_id,3 )::numeric)+1)::text  END as scheduler_id FROM schedulerinfo_log  where scheduler_id like 'SC%' ";
	
	public static final String Generate_Sch_seq_manual= "SELECT CASE WHEN MAX(scheduler_id) IS NULL THEN 'SM00001' ELSE rpad(MAX(scheduler_id),'3','SM')||"
			+ "lpad(cast(cast((SUBSTRING(MAX(scheduler_id),4)) as int)+1 as text),4,'0') END AS scheduler_id  "
			+ "FROM schedulerinfo_log  where scheduler_id like 'SM%'";
	
	public static final String Get_manualSequence = "select scheduler_id  from schedulerinfo_log where "
			+ "scheno = ? and log_date::date = current_date"
			+ " order by schedulerinfo_log_id desc  limit 1";

	public static final String Update_ERROR_Log="update schedulerinfo_log set error_msg=? where scheno = ? and scheduler_id =?";
	
	public static final String IS_SCHEDULER_ON = "select scheduler_on_off from schedulerinfo where scheno = ?";
	
	public static final String get_scheduler_by_id = "select scheno as schedId, taskname, method_name as methodName, package_name as packageName, scheduler_on_off as schedulerOnOff, posting_related as posting from schedulerinfo s where scheno = ?";
	
	public static final String update_scheduler_on_off_info = "update schedulerinfo set method_name = ?, package_name = ?, scheduler_on_off = ?, posting_related = ? where scheno = ?";
}
