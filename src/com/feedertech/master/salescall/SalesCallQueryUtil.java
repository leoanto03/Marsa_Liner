package com.feedertech.master.salescall;

public class SalesCallQueryUtil {

	public static final String get_sales_id_auto = "SELECT 'SLC' || COALESCE(MAX(CAST(SUBSTRING(salescall_hdr_auto_id FROM 4) AS INTEGER)), 0) + 1 as salescallAutoId FROM salescall_hdr";

	//public static final String list ="select * from salescall_list()";	
	
	public static final String list ="with t as(SELECT call_number as callNumber, lead_customer as customer, mode_of_contact, customer_type,sh.email_id, person_met as personMet,"
			+ " to_char(visit_date,'dd/mm/yyyy')::varchar visitDate,sh.executive,em.emp_name as executive, type_of_call as typeOfCall, sh.designation, "
			+ " sh.salescall_hdr_id as salescallHdrId, sh.salescall_hdr_auto_id as salescallAutoId,um.user_name as createdBy,to_char(sh.created_date,'dd/mm/yyyy')::varchar as createdOn,ud.user_name as updatedBy, "
			+ " to_char(sh.modified_date,'dd/mm/yyyy')::varchar as updatedOn,sde.pol, sde.pod, sde.container_type, sde.boxes, to_char(sde.expected_on,'dd/mm/yyyy')::varchar,sdo.objective, "
			+ " to_char(sdo.next_call_date, 'dd/mm/yyyy')::varchar, sdo.status, sdo.remarks, cm.commodity,sdo.conditions,sdo.support, sdo.not_support, concat(ph.cal_location, '-', pm.portname) as locationval,"
			+ " sh.preplan_update,ph.year,ph.region,ph.country,ph.cal_location,ph.month,ph.week,sh.salescall_hdr_id   FROM salescall_hdr sh left outer join salescall_dtl_obj sdo on sh.salescall_hdr_id=sdo.salescall_hdr_id "
			+ " left outer join salescall_dtl_expctd sde on sh.salescall_hdr_id=sde.salescall_hdr_id left outer join employee_master em on em.emp_id=sh.executive left outer join user_master um on um.user_id =sh.created_by "
			+ " left outer join user_master ud on ud.user_id =sh.modified_by left outer join commodity cm on cm.commodity_code=sdo.commodity left outer join preplan_cal_dtl pd on pd.post_plan_id=sh.salescall_hdr_auto_id "
			+ " left outer join preplan_cal_hdr ph on ph.cal_code=pd.cal_code left outer join port_master pm on pm.portcode = ph.cal_location where  executive like 'E%'"
			+ " union "
			+ " SELECT call_number as callNumber, lead_customer as customer, mode_of_contact, customer_type,sh.email_id, person_met as personMet,"
			+ " to_char(visit_date,'dd/mm/yyyy')::varchar visitDate,sh.executive,ums.user_name as executive, type_of_call as typeOfCall, sh.designation, "
			+ " sh.salescall_hdr_id as salescallHdrId, sh.salescall_hdr_auto_id as salescallAutoId,um.user_name as createdBy,to_char(sh.created_date,'dd/mm/yyyy')::varchar as createdOn,ud.user_name as updatedBy,"
			+ " to_char(sh.modified_date,'dd/mm/yyyy')::varchar as updatedOn,sde.pol, sde.pod, sde.container_type, sde.boxes, to_char(sde.expected_on,'dd/mm/yyyy')::varchar,sdo.objective, "
			+ " to_char(sdo.next_call_date, 'dd/mm/yyyy')::varchar, sdo.status, sdo.remarks, cm.commodity,sdo.conditions,sdo.support, sdo.not_support, concat(ph.cal_location, '-', pm.portname) as locationval,"
			+ " sh.preplan_update,ph.year,ph.region,ph.country,ph.cal_location,ph.month,ph.week,sh.salescall_hdr_id FROM salescall_hdr sh left outer join salescall_dtl_obj sdo on sh.salescall_hdr_id=sdo.salescall_hdr_id"
			+ " left outer join salescall_dtl_expctd sde on sh.salescall_hdr_id=sde.salescall_hdr_id left outer join territory t on t.territory_code=sh.executive left outer join user_master ums on ums.user_id=t.territory_person"
			+ " left outer join user_master um on um.user_id =sh.created_by left outer join user_master ud on ud.user_id =sh.modified_by left outer join commodity cm on cm.commodity_code=sdo.commodity"
			+ " left outer join preplan_cal_dtl pd on pd.post_plan_id=sh.salescall_hdr_auto_id left outer join preplan_cal_hdr ph on ph.cal_code=pd.cal_code"
			+ " left outer join port_master pm on pm.portcode = ph.cal_location where  executive not like 'E%')select * from t where t.preplan_update = false";
	
	public static final String post_call_list="select * from vw_get_postcall_update_list(?,?,?,?,?,?,?)";  
	
    public static final String post_call_list_for_CC="select * from vw_get_postcall_update_list_for_CC(?,?,?,?,?,?,?,?)"; 
	
	public static final String post_call_list_for_RC="select * from vw_get_postcall_update_list_for_RC(?,?,?,?,?,?,?,?)";  

	public static final String list_for_agent_loc ="select * from vw_get_postcall_update_list_for_AC(?,?,?,?,?,?,?,?)";	
    
	public static final String getsalescallhdr_id = "SELECT salescall_hdr_id FROM salescall_hdr where salescall_hdr_auto_id=?;";

	public static final String getcallnumber = "select (COUNT(call_number)+1) as callNumber from salescall_hdr;";

	public static final String INSERT_HDR= "INSERT INTO salescall_hdr(call_number, lead_customer, person_met, visit_date, executive, type_of_call,mode_of_contact, designation,email_id,customer_type,salescall_hdr_auto_id,created_by,created_date,preplan_update, phone_number) VALUES ( ?, ?, ?, to_date(?,'dd/mm/yyyy'), ?, ?,?,?,?, ?, ?,?,now(),?, ?);";

	public static final String INSERT_DTL1= "INSERT INTO salescall_dtl_obj(objective, salescall_obj_date , next_call_date, status, remarks,commodity,conditions,support,not_support,salescall_hdr_auto_id, salescall_hdr_id, update_discussion,cargo_type,assign_to) VALUES ( ?, now(), to_date(?,'dd/mm/yyyy'), ?, ?, ?, ?, ?, ?, ?, ?, ?,?,?);";

	public static final String INSERT_DTL2= "INSERT INTO salescall_dtl_expctd(pol, pod, container_type, boxes, expected_on, salescall_hdr_auto_id, salescall_hdr_id, cargo_type) VALUES (?, ?, ?, ?, to_date(?,'dd/mm/yyyy'), ?, ?,?);";

	public static final String EDIT_HDR="select * from sales_call_edit(?)";
	
	public static final String GET_FROM_SALES_COUNT=" Select count(*) from salescall_hdr "
			+ " where lead_customer=? and email_id !='' ";
	
	public static final String GET_FROM_SALES="Select person_met as personMet, designation,email_id as emailId,phone_number as phoneNo from salescall_hdr "
			+ " where lead_customer=? and email_id !='' order by created_date desc limit 1";

	public static final String EDIT_HDR_Count="SELECT count(*) FROM salescall_hdr sh left join employee_master em on em.emp_id=sh.executive where salescall_hdr_auto_id=?";

	//public static final String EDIT_DTL1 ="SELECT objective, to_char(salescall_obj_date,'dd/mm/yyyy') as salescallObjDate , coalesce(to_char(next_call_date,'dd/mm/yyyy'),'' )as nextCallDate, status, remarks as objRemarks, salescall_hdr_auto_id as salescallAutoId,sdo.commodity as commodity,conditions as conditions,support as support,not_support as notSupport,cm.commodity as commodityName,update_discussion as objdiscussionUpd,cm.commodity as  cargoType,assign_to as assignto   FROM salescall_dtl_obj sdo left join commodity cm on cm.commodity_id::varchar=sdo.cargo_type  where salescall_hdr_auto_id=?";

	public static final String EDIT_DTL1 ="SELECT objective, to_char(salescall_obj_date,'dd/mm/yyyy') as salescallObjDate , coalesce(to_char(next_call_date,'dd/mm/yyyy'),'' )as nextCallDate, status, remarks as objRemarks, salescall_hdr_auto_id as salescallAutoId,sdo.commodity as commodity,conditions as conditions,support as support,not_support as notSupport,update_discussion as objdiscussionUpd,assign_to as assignto   FROM salescall_dtl_obj sdo where salescall_hdr_auto_id=?";

	public static final String EDIT_DTL1_Count="SELECT count(*) FROM salescall_dtl_obj  where salescall_hdr_auto_id=?";

	
	//public static final String EDIT_DTL2="SELECT pol, pod, container_type as containerType, boxes, coalesce(to_char(expected_on,'dd/mm/yyyy'), '') as expectedOn, salescall_hdr_auto_id as salescallAutoId,(select concat(csl_portcode,'-',portname) from PORT_MASTER pm where pm.portcode=sde.pol) as polName,(select concat(csl_portcode,'-',portname) from PORT_MASTER pm where pm.portcode=sde.pod) as podName, cargo_type as cargoType FROM salescall_dtl_expctd sde where salescall_hdr_auto_id=?";

	public static final String EDIT_DTL2="SELECT pol, pod, container_type as containerType, boxes, coalesce(to_char(expected_on,'dd/mm/yyyy'), '') as expectedOn, salescall_hdr_auto_id as salescallAutoId,(select concat(port_code,'-',port_desc) from PORT_MASTER pm where pm.port_code=sde.pol) as polName,(select concat(port_code,'-',port_desc) from PORT_MASTER pm where pm.port_code=sde.pod) as podName, cargo_type as cargoType FROM salescall_dtl_expctd sde where salescall_hdr_auto_id=?";

	
	public static final String EDIT_DTL2_Count="SELECT count(*) FROM salescall_dtl_expctd sde where salescall_hdr_auto_id=?";

	public static final String UPDATE_HDR="UPDATE salescall_hdr SET call_number=?, lead_customer=?, person_met=?, visit_date=to_date(?,'dd/mm/yyyy'), executive=?, type_of_call=?,mode_of_contact=?, designation=? ,email_id=?,customer_type=?,modified_by=?,modified_date=now(),preplan_update = false, phone_number = ? WHERE  salescall_hdr_auto_id=?";

	public static final String delete_hdr = "DELETE FROM salescall_hdr WHERE salescall_hdr_auto_id=?;";

	public static final String delete_dtl_obj = "DELETE FROM salescall_dtl_obj WHERE salescall_hdr_auto_id=?;";

	public static final String delete_dtl_expc = "DELETE FROM salescall_dtl_expctd WHERE salescall_hdr_auto_id=?;";

	public static final String  getexecutive ="select distinct emp_id as id, emp_name as text  from employee_master order by emp_name asc;";
	
	public static final String  getexecutivename ="select emp_name from employee_master where emp_id=?";
	
	public static final String  getPortList ="select distinct portcode as id,concat(portcode, ' - ', portname) as text  from port_master order by portcode asc;"; 

/*	public static String get_Port_By_Agent(String userPortStr) {
		String port="select distinct portcode as id,concat(portcode, ' - ', portname) as text from port_master where isactive = 'Y' and  portcode in ("+userPortStr+") order by portcode asc;";
		return port;
}*/
	public static final String  get_Port_By_Agent ="select distinct portcode as id,concat(portcode, ' - ', portname) as text from port_master where isactive = 'Y' and  portcode in (?) order by portcode asc;"; 

	public static final String  getContainertype ="select  id , text  from m_container_type   order by id"; 
	
	
	public static String VIEW_HDR_NEW =  "SELECT q.mrg_no as mrgNo,q.is_allow_other_ports as allowOtherPort, get_cust_name(q.agre_party_id) as customer,q.agre_party_id customer1 ,c.cust_name as customername,(select portname from port_master where portcode  = q.pol_id)  as pol, (select portname from port_master where portcode  = q.pod_id)  as pod,(select portname from port_master where portcode  = q.pot_id)  as pot, to_char(q.mrg_date,'dd/mm/yyyy') as mrgDate, to_char(q.valid_till,'dd/mm/yyyy') as validTill,(select portname from port_master where portcode  = q.origin_id)   as origin,q.dropoff_mode as dropoff,q.remarks as freight,(select currency_name from currency_master where currency_code  =  q.currency_code)  as currencyName,q.type as doType,q.cust_category as custCategory,q.free_days as freeDays,q.status,q.address,special as special,case when null_or_empty(cargo_type) then '1' else  (select cargo_code from cargo_type where cargo_type_id = cargo_type::int limit 1) end   as cargoType, 	q.other_charges as otCharge,e.emp_name as approvedBy,to_char(q.approved_dt,'dd/mm/yyyy') as approvedDate, case when q.other_charges='1' then 'Collect' when q.other_charges='3' then 'Third Party Collect' when q.other_charges='2' then 'Prepaid'else '' end as viewotCharge, case when q.remarks='1' then 'Collect' when q.remarks='3' then 'Third Party Collect' when q.remarks='2' then 'Prepaid' else '' end as viewfreight,q.approve_remarks as approveRemarks,q.soc as soc,case when cargo_Type='' then 'COCO' when cargo_Type='2' then 'Coir' else '' end as cartype,detention_mrg_type as detentionmrgType , bltype as bltype,service as servicetype,cargo_desc as cargoDesc, freight_term_remarks as freightRemarks,freight_requested as freightRequested , (select portname from port_master where portcode  = destination_id)    as destination1 ,cargo_remarks as cargoRemarks ,to_char(issue_date,'dd/mm/yyyy hh:mi') as issueDate,classval as classval ,case when rejection_remarks is null then approve_remarks else rejection_remarks end as rejectedRemarks ,  temp as  temp ,vent_setting as ventsetting , humidity_setting as humiditySetting   FROM mrg_hdr_new q left join employee_master e on e.emp_id = q.approved_by left join customer_master as c on  c.cust_code=q.agre_party_id  where q.pol_id=? and q.pod_id= ?";

	public static String VIEW_DTL_NEW="SELECT mrg_dtl_id as quotationDtlId,mrg as mrg,container_type_code as conType, (select sur_name from surcharge_master where sur_code  = charge_type_code)  as chargeType,s.sur_name as chargeHeads1, quoted_rate as quotedRate,case when is_hazardous is false then 'No' when is_hazardous is true then 'Yes' end as name,no_of_box as noOfBox, is_hazardous as hazardous,is_empty as empty,is_oog as oog, freedays,(select currency_name from currency_master where  currency_code  = local_currency)  as currencyName ,volume as volume , case when  approved_rate is null then counter_offer_rate else  approved_rate end  as approvedRate  FROM mrg_dtl_new q inner join surcharge_master s on s.sur_code=q.charge_type_code where mrg_no=? and container_type_code=? and localcharge_flag is null or localcharge_flag = 'freight'";

	public static String MRGCount="SELECT count(*) FROM mrg_hdr_new q left join employee_master e on e.emp_id = q.approved_by left join customer_master as c on  c.cust_code=q.agre_party_id  where q.pol_id=? and q.pod_id= ?";
	
	public static String getcustomer="select distinct on (lead_customer) lead_customer as text ,salescall_hdr_id as id  from salescall_hdr";
	
	public static String getsalesPlanEntryCustomer="select distinct on (customer_id) customer_id as text ,sales_code as id from sales_plan_hdr";
	
	public static String INSERT_SALES_CALENDAR="insert into sales_plan (customer_id,mode,start_date,sales_meeting_no,sales_meeting_created_by,sales_meeting_created_on) values (?,?,to_date(?,'dd/mm/yyyy'),?,?,now())";

	public static String UPDATE_SALES_CALENDAR="insert into sales_plan (customer_id,mode,start_date,sales_meeting_no,sales_meeting_modified_by,sales_meeting_modified_on) values (?,?,to_date(?,'dd/mm/yyyy'),?,?,now())";

	public static String delete_dtl_Cal="delete from sales_plan where sales_meeting_no=?";
}
