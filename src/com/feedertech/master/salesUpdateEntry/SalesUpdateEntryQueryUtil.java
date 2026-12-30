package com.feedertech.master.salesUpdateEntry;

public class SalesUpdateEntryQueryUtil {

	public static final String GET_TERRITORY_CODE = " select concat(cm.terr_code,' - ',um.user_name) as terrCode from customer_master cm join user_master um on um.user_id=cm.sales_person  where cust_code=?";
	
    public static final String INSERT =  "INSERT INTO sales_support_entry(created_date, call_date  , customer ,cap_code ,cust_exist ,terr_code ,cont_person ,cont_phone ,cont_mail ,cust_loc , cust_type ,commodity,operation_type ,operate_ports ,visit_reqd ,tent_visit_dt ,follow_up_date  ,is_potential ,remarks,created_by)"
    		+ " VALUES (to_timestamp(?,'dd/mm/yyyy'),to_timestamp(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy'),to_timestamp(?,'dd/mm/yyyy'),?,?,?) returning sales_support_entry_id ";
    
    public static final String EDIT = "SELECT sales_support_entry_id  as salesSupportId,to_char(created_date,'dd/mm/yyyy') as createdDate,to_char(call_date,'dd/mm/yyyy') as callDate,customer,cap_code as capCode,cust_exist as custExist,terr_code as terrCode, cont_person as conctPerson,cont_phone as conctPhone,cont_mail as conctMail, "
    		+ " cust_loc as conctLoc, cust_type as custType, commodity, operation_type as operType,operate_ports as operPorts,visit_reqd as visitReqd,to_char(tent_visit_dt,'dd/mm/yyyy') as tentVstDate , to_char(follow_up_date,'dd/mm/yyyy') as followUpDate,is_potential as isPotential,remarks "
    		+ " FROM sales_support_entry  where sales_support_entry_id =?";

	public static final String UPDATE = "update sales_support_entry set created_date=to_timestamp(?,'dd/mm/yyyy'), call_date=to_timestamp(?,'dd/mm/yyyy'), customer=?, cap_code=?, cust_exist=?, terr_code=?, cont_person=?, cont_phone=?, cont_mail=?, cust_loc=?, "
			+ " cust_type=?, commodity=?, operation_type=?, operate_ports=?, visit_reqd=?, tent_visit_dt=to_timestamp(?,'dd/mm/yyyy'),follow_up_date=to_timestamp(?,'dd/mm/yyyy'), is_potential=?, remarks=? ,  modified_by =?, modified_date=now() WHERE sales_support_entry_id=?";

	public static String SALES_UPDATE_LIST ="select * from vw_get_sales_update_entry(?,?,?,?,?,?)";

	public static String DELETE_SALES_UPDATE ="delete from sales_support_entry where sales_support_entry_id =?";

	public static final String Get_Country="select country from user_master where user_id=?";

	public static String get_Customer1 = "select mlo_code as id,mlo_name as text from mlo_master where  mlo_active = 'Y' order by mlo_name asc";

	public static final String INSERT_FOLLOW_UP_DTL = "INSERT INTO public.sales_call_update_follow_up_dtl(support_entry_id, visit_by, visit_date, remarks, created_date, created_by) VALUES (?, ?, to_date(?, 'dd/MM/yyyy'), ?, now(), ?)";
	
	public static final String UPDATE_FOLLOW_UP_DTL = "update sales_call_update_follow_up_dtl set visit_by =?, visit_date = to_date(?, 'dd/MM/yyyy'), remarks = ?, modified_by = ?, modified_date = now() where id = ?";
	
	public static final String EDIT_FOLLOW_UP_DTL = "select dtl.id as id, dtl.visit_by as visitedBy, um.user_name as visiterName, to_char(visit_date, 'dd/MM/yyyy') as visitDate, dtl.remarks as remarks, to_char(dtl.created_date, 'dd/MM/yyyy') as createdDate, dtl.created_by as createdBy from sales_call_update_follow_up_dtl dtl left join user_master um on um.user_id = dtl.visit_by where support_entry_id = ? order by visit_date ";
	
	public static final String DELETE_FOLLOW_UP_DTL = "delete from sales_call_update_follow_up_dtl where id::varchar in (select unnest(string_to_array(?,',')))";
	
	public static final String GET_EMPLOYEE_DROPDOWN = " select user_id as id, user_name as text from user_master em  where active_inactive = 'Y' ";
	
}
