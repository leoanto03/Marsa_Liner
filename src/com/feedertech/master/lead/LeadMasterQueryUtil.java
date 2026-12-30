package com.feedertech.master.lead;

public class LeadMasterQueryUtil {
	
	public static final String GET_LEAD_LIST = "SELECT * from (select m.LEAD_ID as leadId,"
			  +" m.LEAD_NAME as leadName, "
			  +" m.LEAD_SHORT_NAME as leadShortName, cm.COUNTRY_NAME as countryName from LEAD_master m,"
			  +" COUNTRY_MASTER cm where m.LEAD_COUNTRY_ID=cm.COUNTRY_ID " 
			  +" union "
			  +" select m.LEAD_ID as leadId, m.LEAD_NAME as leadName, "
			  +" m.LEAD_SHORT_NAME as leadShortName, m.LEAD_COUNTRY_ID as countryName from LEAD_master m" 
			  +" where m.LEAD_COUNTRY_ID is null ) as temp order by leadId desc ";
	
	public static final String CHECK_LEAD_SHORTNAME = "select leadcount as count from(select count(lm.lead_short_name) as leadcount  from "
			+ " lead_master lm  where lm.lead_short_name = ? union select count(ml.mlo_short_name) as leadcount from  mlo_master ml "
			+ " inner join lead_master lm on ml.mlo_short_name = lm.lead_short_name "
			+ " where  ml.mlo_short_name = ? and   ml.mlo_code <> lm.mlo_code) as temp";

	public static final String CHECK_LEAD_SHORTNAME_FORUPDATE = "select sum(leadcount) as count from(select count(lm.lead_short_name) as leadcount "
			+ " from   lead_master lm  where lead_short_name = ? and lead_id != ?   union  select count(mlo_short_name) as leadcount "
			+ " from mlo_master inner join lead_master lm on mlo_master.mlo_short_name = lm.lead_short_name where mlo_short_name = ?  and  "
			+ " mlo_master.mlo_code <>  lm.mlo_code ) as temp";
	
	public static final String INSERT_LEAD = "insert into lead_master( "
			+ "LEAD_NAME, LEAD_ADDRESS, LEAD_ADDRESS1, " 
			+ "LEAD_COUNTRY_ID, LEAD_FAX_NUM, LEAD_TELEX_NUM, " 
			+ "LEAD_EMAIL, LEAD_CURR_CODE, " 
			+ "LEAD_SHORT_NAME, created_by, created_date, " 
			+ "LEAD_CITY,LEAD_AREA,LEAD_STATUS ) "
			+ "values( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, current_timestamp,?,?,0 ) returning lead_id";

	public static final String GET_LEAD_ID = "select lead_id from lead_master where lead_name = ? "
			+ " and lead_telex_num = ? and lead_email = ? and "
			+ " lead_short_name = ? ";
	
	public static final String INSERT_LEAD_DTL = "insert into lead_master_dtl(LEAD_ID, "
										+ "PORT_CODE, POD, PAYER_ID, EMAIL, sl_no) " 
										+ "values(?, ?, ?, ?, ?,(select COALESCE(CAST(max(sl_no) AS INT),0)+1 as temp  from lead_master_dtl where lead_id = ?)) returning lead_id";
	
	public static final String UPDATE_LEAD_QUERY = "update lead_master set LEAD_NAME=?, LEAD_ADDRESS=?, LEAD_ADDRESS1=?, " 
							+ "LEAD_COUNTRY_ID=?, LEAD_FAX_NUM=?, " + "LEAD_TELEX_NUM=?, LEAD_EMAIL=?, LEAD_CURR_CODE=? "
							+ ", LEAD_SHORT_NAME = ?,modified_by = ?, modified_date = current_timestamp "
							+ " , LEAD_CITY = ?,LEAD_AREA = ? , LEAD_STATUS = ? where LEAD_ID = ?";
	
	public static final String DELETE_LEAD = "delete from lead_master where LEAD_ID =?";
	
	public static final String DELETE_LEAD_DTL = "delete from lead_master_dtl where LEAD_ID =?";	
	
	public static final String SELECT_LEAD_DTL = "select PORT_CODE as polCode,POD as podCode,PAYER_ID as payerCode,EMAIL as email from "
			+ "lead_master_dtl where LEAD_ID = ?";
	
	public static final String SELECT_LEAD = "select LEAD_ID as leadId,LEAD_NAME as leadName,LEAD_ADDRESS as address," 
			+ "LEAD_ADDRESS1 as address1,LEAD_COUNTRY_ID as countryName,LEAD_FAX_NUM as faxNo," 
			+ "LEAD_TELEX_NUM as telexNum,LEAD_EMAIL as email,LEAD_CURR_CODE as currency," 
			+ "LEAD_SHORT_NAME as leadShortName,upper(CREATED_BY) as createdBy ,to_char(CREATED_DATE,'dd/mm/yyyy') as createdDate,"
			+ "upper(MODIFIED_BY) as modifiedBy,to_char(MODIFIED_DATE,'dd/mm/yyyy') as modifiedDate, "
			+ "LEAD_city as city,LEAD_AREA as area,LEAD_STATUS as leadStatus  from LEAD_master where LEAD_ID = ?";

	public static final String GET_LEAD_SHORTNAME_LIST = "Select lead_Name as text,lead_short_name as id from lead_master order by lead_short_name";
	
	public static final String UPDATE_LEAD_STATUS = "update lead_master set LEAD_STATUS = ? , MLO_CODE = ? where LEAD_ID = ? ";
			
	public static final String SELECT_LEAD_CUSTOMER = "select LEAD_ID as leadId,LEAD_NAME as customerName,LEAD_ADDRESS as address," 
			+ "LEAD_ADDRESS1 as address1,LEAD_COUNTRY_ID as countryName,LEAD_FAX_NUM as faxNo," 
			+ "LEAD_TELEX_NUM as telexNum,LEAD_EMAIL as email,LEAD_CURR_CODE as currency," 
			+ "LEAD_SHORT_NAME as customerShortName,upper(CREATED_BY) as createdBy ," 
			+ "to_char(CREATED_DATE,'dd/mm/yyyy') as createdDate,upper(MODIFIED_BY) as modifiedBy," 
			+ "to_char(MODIFIED_DATE,'dd/mm/yyyy') as modifiedDate,"
			+ "LEAD_city as city,LEAD_AREA as area"
			+ " from LEAD_MASTER "
			+ "where LEAD_ID = ?";
	
	public static final String SELECT_LEAD_COMM_DETAIL = "select * from(select LEAD_COMM_ID as leadCommId,LEAD_MASTER_ID as leadId ,"
			+ " LEAD_COMM_MEDIUM as"+ 
			 " leadCommunicate,LEAD_INBOUND_OUTBOUND as leadBound,LEAD_SUBJECT as subject,LEAD_MESSAGE as message,"+
			 " to_char(LEAD_MEET_CALL_DATE, 'dd/mm/yyyy hh:mm')  AS meetCallDate,LEAD_REFERRAL as referral ,"+
			 " to_char(LEAD_NEXT_FOLLOWUP_DATE ,'dd/mm/yyyy hh:mm') as  nextFollowUpDate ,LEAD_ASSIGNED_TO as assignedTo ,"
			 + " e.EMP_NAME as assignedName"+ 
			  " from LEAD_COMMUNICATION_DTL Inner join employee_master e on "+
			  " e.EMP_ID = LEAD_COMMUNICATION_DTL.LEAD_ASSIGNED_TO where LEAD_MASTER_ID = ?"+
			"	UNION"+   
			" (select LEAD_COMM_ID as leadCommId,LEAD_MASTER_ID as leadId ,LEAD_COMM_MEDIUM as"+ 
			 " leadCommunicate,LEAD_INBOUND_OUTBOUND as leadBound,LEAD_SUBJECT as subject,LEAD_MESSAGE as message,"+
			 " to_char(LEAD_MEET_CALL_DATE, 'dd/mm/yyyy hh:mm')  AS meetCallDate,LEAD_REFERRAL as referral ,"+
			 " to_char(LEAD_NEXT_FOLLOWUP_DATE ,'dd/mm/yyyy hh:mm') as  nextFollowUpDate ,LEAD_ASSIGNED_TO as assignedTo  ,"
			 +" LEAD_ASSIGNED_TO as assignedName"+
			  " from LEAD_COMMUNICATION_DTL where LEAD_MASTER_ID = ? and (LEAD_ASSIGNED_TO is null or LEAD_ASSIGNED_TO='')) ) as temp order by leadCommId Desc";
	
	public static final String INSERT_LEAD_COMM_DETAIL = "insert into LEAD_COMMUNICATION_DTL (LEAD_MASTER_ID,"
			+ "LEAD_COMM_MEDIUM,LEAD_INBOUND_OUTBOUND,LEAD_SUBJECT,LEAD_MESSAGE,LEAD_MEET_CALL_DATE,LEAD_REFERRAL,"
			+ "LEAD_NEXT_FOLLOWUP_DATE,LEAD_ASSIGNED_TO) values (?,?,?,?,?,?,?,?,?)";
	
	public static final String UPDATE_LEAD_COMM_DETAIL = "update  LEAD_COMMUNICATION_DTL set LEAD_COMM_MEDIUM = ? ,"
			+ " LEAD_INBOUND_OUTBOUND = ? ,LEAD_SUBJECT = ?,LEAD_MESSAGE = ?  , LEAD_MEET_CALL_DATE = ?, "
			+ " LEAD_REFERRAL = ? , LEAD_NEXT_FOLLOWUP_DATE = ? , LEAD_ASSIGNED_TO = ?"
			+ "  where lead_comm_id = ? and LEAD_MASTER_ID = ? ";
	
	
	public static final String DELETE_LEAD_COMM_DETAIL = "delete from LEAD_COMMUNICATION_DTL where LEAD_COMM_ID = ? and LEAD_MASTER_ID =?";
	
	public static final String DELETE_LEAD_COMM_DTL = "delete from LEAD_COMMUNICATION_DTL where LEAD_MASTER_ID =?";	
	
	public static final String GET_EMPLOYEE_DETAIL = "select e.EMP_ID as id,e.EMP_NAME as text,e.email_id"+
										" from employee_master e,company_master c where STATUS='Y' "+
										"and e.COMPANY_CODE=c.COMPANY_CODE and e.EMP_ID is not null order by e.EMP_NAME";
	
	
	public static final String GET_REFERRAL_LIST = "select distinct LEAD_REFERRAL as id, LEAD_REFERRAL  as text from "
			+ "LEAD_COMMUNICATION_DTL where "
			+ " LEAD_REFERRAL NOT in('Manager','Media') and LEAD_REFERRAL is not null order by LEAD_REFERRAL " ;
		
	public static final String SELECT_LEAD_COMM_DETAIL_MLO_CODE = "select * from(select LEAD_COMM_ID as customCommId,LEAD_MASTER_ID as leadId , "
			 +"  lm.mlo_code as customId, LEAD_COMM_MEDIUM as "
			 +"  customCommunicate,LEAD_INBOUND_OUTBOUND as customBound,LEAD_SUBJECT as subject,LEAD_MESSAGE as message, "
			 +"  to_char(LEAD_MEET_CALL_DATE, 'dd/mm/yyyy hh:mm')  AS meetCallDate,LEAD_REFERRAL as referral , "
			 +"  to_char(LEAD_NEXT_FOLLOWUP_DATE ,'dd/mm/yyyy hh:mm') as  nextFollowUpDate ,LEAD_ASSIGNED_TO as assignedTo , "
			 +"  e.EMP_NAME as assignedName ,'true' as isLead "
			 +"  from LEAD_COMMUNICATION_DTL Inner join employee_master e on " 
			 +"  e.EMP_ID = LEAD_COMMUNICATION_DTL.LEAD_ASSIGNED_TO inner join lead_master lm on lm.lead_id = LEAD_COMMUNICATION_DTL.LEAD_MASTER_ID "
			 +"  where lm.mlo_code = ? "
			 +"	 UNION   "
			 +" (select LEAD_COMM_ID as customCommId,LEAD_MASTER_ID as leadId ,lm.mlo_code as customId , LEAD_COMM_MEDIUM as " 
			 +"  customCommunicate,LEAD_INBOUND_OUTBOUND as customBound,LEAD_SUBJECT as subject,LEAD_MESSAGE as message, "
			 +"  to_char(LEAD_MEET_CALL_DATE, 'dd/mm/yyyy hh:mm')  AS meetCallDate,LEAD_REFERRAL as referral , "
			 +"  to_char(LEAD_NEXT_FOLLOWUP_DATE ,'dd/mm/yyyy hh:mm') as  nextFollowUpDate ,LEAD_ASSIGNED_TO as assignedTo  , "
			 +"  LEAD_ASSIGNED_TO as assignedName ,'true' as isLead from LEAD_COMMUNICATION_DTL inner join lead_master lm on lm.lead_id = "
			 +"  LEAD_COMMUNICATION_DTL.LEAD_MASTER_ID "
			 +"  where lm.mlo_code = ? and (LEAD_ASSIGNED_TO is null or LEAD_ASSIGNED_TO='') ) ) as temp  "
			 +"  order by customCommId Desc";
	
}
