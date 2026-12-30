package com.feedertech.salesmktg.tenderCalendar;

public class TenderCalendarQueryUtil {

	public static final String UPDATE_TENDER_CALENDAR_STATUS = "update tender_calendar set status = 'false' where tender_calendar_id = ? ";

	public static  String EDIT = "select tender_calendar_id as tenderCalendarId,tender_contract as tenderContract,customer as customer,to_char(start_date,'dd/mm/yyyy') as startDate,to_char(end_date,'dd/mm/yyyy')   as endDate,to_char(revalid_date,'dd/mm/yyyy') as revalidDate,contact_person as contactPerson,email_address as emailAddress,remarks as remarks from tender_calendar where tender_calendar_id =?";

	public static  String UPDATE_TENDER_CALENDAR = "update tender_calendar set tender_contract = ? ,customer = ? ,start_date = to_date(?,'dd/mm/yyyy'),end_date = to_date(?,'dd/mm/yyyy') ,revalid_date = to_date(?,'dd/mm/yyyy') ,contact_person = ?,email_address = ?, remarks = ? ,modified_by =? ,modified_on= now() where tender_calendar_id = ?";

	public static  String DELETE_TENDER_CALENDAR = "DELETE  FROM tender_calendar  WHERE tender_calendar_id=?";

	public static  String GET_TENDER_LIST = "select * from (select tender_calendar_id as tenderCalendarId,tender_contract as tenderContract,customer as customer, to_char(start_date,'dd/mm/yyyy') as startDate,to_char(end_date,'dd/mm/yyyy')   as endDate,to_char(revalid_date,'dd/mm/yyyy') as revalidDate          ,contact_person as contactPerson,email_address as emailAddress,remarks as remarks,case when status='false' then false else true end as status,case when now()::date<=end_date::date then false else true end as isExpire from tender_calendar where status = 'true'  order by tender_calendar_id desc ) a where status = true and isExpire= false";

	public static  String ADD_TENDER_CALENDAR = "insert into tender_calendar(tender_contract,customer,start_date,end_date,revalid_date,contact_person,email_address,remarks,created_by,created_on,status)  values (?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,now(),'true')";

	public static String select_previous_id = "select max(tender_calendar_id) as tenderContractId from tender_calendar";



}
