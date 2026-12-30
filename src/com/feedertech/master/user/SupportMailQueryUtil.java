package com.feedertech.master.user;

public class SupportMailQueryUtil {
		
	public static String INSERT_MAIL = "insert into support_mail(mail_date,subject,status,sender) values(to_timestamp(?,'dd/MM/yyyy HH24:mi:ss'),?,?,?)";
	
	public static String MAX_DATE = "select to_char(max(mail_date),'dd/MM/yyyy hh24:mi:ss') from support_mail";
	
	public static String SELECT_LIST_EDIT = "select to_char(mail_date,'dd/mm/yyyy hh:mi:ss') mailDate,subject subject,issue_type issueType,assigned_to popAssignedTo,case when status='O' then 'Open' when status='N' then 'Not to be replied'  when status='C' then 'Closed' when status='W' then 'Working In Progress' else '' end as popStatus, resolution resolution,sender sender,to_char(start_date,'dd/mm/yyyy') startDate,to_char(end_date,'dd/mm/yyyy') endDate,support_mail_id supportId,resolution resolution from support_mail where support_mail_id=?";
	
	public static String UPDATE = "update support_mail set issue_type=?,assigned_to=?,status=?,resolution=?,start_date=to_date(?,'dd/mm/yyyy'),end_date=to_date(?,'dd/mm/yyyy') where support_mail_id=?";
}