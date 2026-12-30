package com.feedertech.operations.loading.robCodRequestForm;

public class RobQueryUtil {

	public static String sGetRobValues = "select rob_id as robNo,rob_code as robCode,vessel vesselName,tues_20 as unit20,tues_40 as unit40,container_num as container,"
			+ "(select string_agg(invoice_no,',') from generalinvoice_hdr where  upper(subject) like '%'||upper(container_num)||'%'  and ((upper(subject)  like '%COD%' or upper(subject)  like '%COD%' ))) robgiInvoiceNo,"
			+ "chargeable_to as charge,rob_reason as robReason,rob_cost as robCost,case when trade='1' then 'Approved' when trade='2' then 'Reject' when trade ='' then 'Pending' end trade ,approver_cmmnts as comments,"
			+ "(select mlo_name from mlo_master where mlo_code=cstmr_name )as customer from rob_cod order by rob_id desc";

	
	public static String sAddRob = "INSERT INTO  rob_cod( vessel, tues_20, tues_40, container_num, chargeable_to,rob_reason,rob_cost,trade,approver_cmmnts,cstmr_name,created_by,created_dt,rob_code,from_port,to_port,empty_laden,voyage,cod_fee,sailing_date,payer,slot,wo_no) VALUES (?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,TO_DATE(?,'DD/MM/YYYY'),?,?,?) returning rob_id";
	
	public static String sUpdateRob = "  update rob_cod set vessel =? ,tues_20 = ? , tues_40 = ? ,container_num=?,chargeable_to=?,rob_reason=?,rob_cost=?,trade=?,approver_cmmnts=?,cstmr_name=?,modified_by=?,modified_dt=now(),from_port=?,to_port=?,empty_laden=?,voyage=?,cod_fee=?,sailing_date=TO_DATE(?,'DD/MM/YYYY'),payer=?,slot=?,wo_no=? where rob_id = ?";
	
	public static String sDeleteRob = " delete from rob_cod where rob_id = ? ";

	public static String getAutoIncrement = "SELECT nextval('rod_cod_req_rod_id_seq')";

	public static String sEditRob = "select rob_id as robNo,rob_code as robCode,vessel,tues_20 as unit20,tues_40 as unit40,container_num as container,chargeable_to as charge,rob_reason as robReason,rob_cost as robCost,trade ,approver_cmmnts as comments,cstmr_name as customer,created_by as createdBy,from_port as fromPort ,to_port as toPort,empty_laden as emptyLaden,voyage as voyageNo,cod_fee as codFee,to_char(sailing_date,'dd/mm/yyyy') as sailingDate,payer,slot,wo_no as woNo from rob_cod  where rob_id=?";
	
	//public static String robcode = "SELECT CASE WHEN MAX(rob_code) IS NULL  THEN 'ROB001' ELSE rpad(MAX(rob_code),1,'ROB')|| lpad(cast(cast((SUBSTRING(MAX(rob_code),2)) as int)+1  as text),3,'0') END FROM rob_cod ";
	
	public static String robcode = "SELECT CASE WHEN MAX(rob_code) IS NULL  THEN 'ROB001' ELSE rpad(MAX(rob_code),3,'ROB')|| MAX(CAST(SUBSTRING(rob_code FROM 4) AS INTEGER))+1 END FROM rob_cod";
			
			//"SELECT CASE WHEN MAX(rob_code) IS NULL  THEN 'ROB001' ELSE rpad(MAX(rob_code),3,'ROB')|| lpad(cast(cast((SUBSTRING(MAX(rob_code),4)) as int)+1  as text),4,'0') END FROM rob_cod";
	
	public static String email = "select email_id  from employee_master where emp_id =?";

	public static String emp = "select emp_id ||'-'|| emp_name as emp_name from employee_master where emp_id =?";
	
	public static String INSERT_FILES="insert into rob_cod_files(rob_cod_no,file_name,file_path) values(?,?,?)";

	public static String getRobFilePath ="select file_path as robpath,file_name as filename  from rob_cod_files  where rob_cod_no=?";
 
	public static String get_mlo = "select mlo_code as id,(MLO_SHORT_NAME || chr(45) ||MLO_NAME) as text from mlo_master order by mlo_name";
	
	public static String get_port = "select port_code as id,(port_code || chr(45) || port_name ) as text from port_master";
	
	public static String get_customer = "select mlo_short_name as customer from mlo_master where mlo_code =? ";

	public static String get_payer_name = " select payer_short_name as payer from payer_master  where   payer_code=? ";
	
	public static String get_payer = "select payer_code as id,coalesce(payer_short_name || '-' || payer_name)  as text  from PAYER_MASTER where payer_active='Y'  order by payer_short_name";
	
	public static String get_slot_account = "select mlo_code as id,mlo_short_name as text from mlo_master where slot_type ='Y' order by mlo_short_name asc";
	
	public static String created_date = "select to_char (created_dt,'dd/mm/yyyy') from rob_cod where rob_code =?";
	
	public static String approved_status = "select case when trade = '1' then 'Approved' when  trade = '2' then 'Rejected' else 'Pending' end from rob_cod where rob_code =? ";
			
	public static String GET_ROB_REPORT = "select rob_id as robNo, rob_code as robCode, vessel,tues_20 as unit20,tues_40 as unit40, "
			+ "container_num as container,case when chargeable_to = '1' then 'Customer' when chargeable_to ='2' then 'Agent' when chargeable_to ='3' then 'MARSALINER' "
			+ "end as charge,rob_reason as robReason,COALESCE (rob_cost,0.00) as robCost , "
			+ "case when trade ='1' then 'Approved' when trade ='2' then 'Rejected'  when null_or_empty(trade) then 'Pending' end as trade, "
			+ "approver_cmmnts as comments,cstmr_name as mlo,(select mlo_short_name from mlo_master where mlo_code = cstmr_name) as mloName, "
			+ "(select emp_name from employee_master where emp_id =created_by) as createdBy, "
			+ "to_char(created_dt,'dd/mm/yyyy') as createdDate, from_port as pol,to_port as pod, "
			+ "empty_laden as emptyLaden,voyage,to_char(sailing_date,'dd/mm/yyyy') as sailingDate, "
			+ "to_char(approved_reject_date,'dd/mm/yyyy') as approvedDate,approved_reject_by as approvedBy, "
			+ "COALESCE (cod_fee,0.00) as codFee,payer,(select payer_name from payer_master where payer_code = payer), "
			+ "slot as slotId ,(select mlo_name from mlo_master where mlo_code = slot) as slotName,wo_no as woNo "
			+ "from rob_cod where ";
	
	public static String GET_ROB_REPORT_WITHOUT_FILTER = "select rob_id as robNo, rob_code as robCode, vessel,tues_20 as unit20,tues_40 as unit40, "
			+ "container_num as container,case when chargeable_to = '1' then 'Customer' when chargeable_to ='2' then 'Agent' when chargeable_to ='3' then 'MARSALINER' "
			+ "end as charge,rob_reason as robReason,COALESCE (rob_cost,0.00) as robCost , "
			+ "case when trade ='1' then 'Approved' when trade ='2' then 'Rejected' when null_or_empty(trade) then 'Pending' end as trade, "
			+ "approver_cmmnts as comments,cstmr_name as mlo,(select mlo_short_name from mlo_master where mlo_code = cstmr_name) as mloName, "
			+ "(select emp_name from employee_master where emp_id =created_by) as createdBy, "
			+ "to_char(created_dt,'dd/mm/yyyy') as createdDate, from_port as pol,to_port as pod, "
			+ "empty_laden as emptyLaden,voyage,to_char(sailing_date,'dd/mm/yyyy') as sailingDate, "
			+ "to_char(approved_reject_date,'dd/mm/yyyy') as approvedDate,approved_reject_by as approvedBy, "
			+ "COALESCE (cod_fee,0.00) as codFee,payer,(select payer_name from payer_master where payer_code = payer), "
			+ "slot as slotId ,(select mlo_name from mlo_master where mlo_code = slot) as slotName,wo_no as woNo "
			+ "from rob_cod  ";
	
	public static String current_date = "SELECT to_char(now()::date,'dd/mm/yyyy')";
	
	public static String update_approved_by = " update rob_cod set approved_reject_by = ?,approved_reject_date = now() where rob_code =?";
	
	public static String approved_date = "select to_char(approved_reject_date,'dd/mm/yyyy') from rob_cod where rob_code =?";
	
	public static String approved_by = " select approved_reject_by || '-'||em.emp_name as approved_reject_by from rob_cod r left join employee_master em on r.approved_reject_by =em.emp_id where rob_code=?";
	
//	public static final String GET_PENDING_INV_ROBCOB = "select rob_id as robNo, rob_code as robCode, vessel,tues_20 as unit20,tues_40 as unit40, container_num as container,case when chargeable_to = '1' then 'Customer' "
//			+ " when chargeable_to ='2' then 'Agent' when chargeable_to ='3' then 'MARSALINER' end as charge,rob_reason as robReason,COALESCE (rob_cost,0.00) as robCost , case when trade ='1' then 'Approved' when trade ='2' then 'Rejected' "
//			+ " when null_or_empty(trade) then 'Pending' end as trade, approver_cmmnts as comments,cstmr_name as mlo,(select mlo_short_name from mlo_master where mlo_code = cstmr_name) as mloName, (select emp_name from employee_master where emp_id =created_by) as createdBy,"
//			+ " to_char(created_dt,'dd/mm/yyyy') as createdDate, from_port as pol,to_port as pod, empty_laden as emptyLaden,voyage,to_char(sailing_date,'dd/mm/yyyy') as sailingDate, to_char(approved_reject_date,'dd/mm/yyyy') as approvedDate,approved_reject_by as approvedBy, "
//			+ "COALESCE (cod_fee,0.00) as codFee,payer,(select payer_name from payer_master where payer_code = payer), slot as slotId ,(select mlo_name from mlo_master where mlo_code = slot) as slotName,get_sector(voyage) sectorId "
//			+ " from rob_cod where trade ='1' and rob_code not in (select rob_code from exclusion_rob_cod) and (COALESCE (rob_cost,0.00)>0 or COALESCE (cod_fee,0.00)>0 ) and strpos((select upper(string_agg(subject,',')) from generalinvoice_hdr   where (upper(subject)  like '%ROB%' or upper(subject)  like '%COD%' ) ),upper(container_num) )  = 0";
	
	public static final String GET_PENDING_INV_ROBCOB = "with initial as ( "
			+ " select rob_id as robNo,get_vessel_optr(voyage) vsloptr, rob_code as robCode, vessel,tues_20 as unit20,tues_40 as unit40, container_num as container,case when chargeable_to = '1' then 'Customer'  when chargeable_to ='2' then 'Agent' when chargeable_to ='3' then 'MARSALINER' end as charge,rob_reason as robReason,COALESCE (rob_cost,0.00) as robCost , case when trade ='1' then 'Approved' when trade ='2' then 'Rejected'  when null_or_empty(trade) then 'Pending' end as trade, approver_cmmnts as comments,cstmr_name as mlo,(select mlo_short_name from mlo_master where mlo_code = cstmr_name) as mloName, (select emp_name from employee_master where emp_id =created_by) as createdBy, to_char(created_dt,'dd/mm/yyyy') as createdDate, from_port as pol,to_port as pod, empty_laden as emptyLaden,voyage,to_char(sailing_date,'dd/mm/yyyy') as sailingDate, to_char(approved_reject_date,'dd/mm/yyyy') as approvedDate,approved_reject_by as approvedBy, COALESCE (cod_fee,0.00) as codFee,payer as pyr, slot as slotId ,(select mlo_name from mlo_master where mlo_code = slot) as slotName,get_sector(voyage) sectorId  from rob_cod where null_or_empty(robcod_invoice_no)=true and trade ='1' and rob_code not in (select rob_code from exclusion_rob_cod) and (COALESCE (rob_cost,0.00)>0 or COALESCE (cod_fee,0.00)>0 )  "
			+ " ) "
			+ " select *,case when (slotId ='BA1000') then pyr when ( (vsloptr in('BA1000','C01224','C01225') ) and slotId='BA1000') then pyr when (vsloptr='BA1000' and slotId in('C01224','C01225') ) then pyr else null end as payer from initial ";  

	public final static String getExrate = "select v.CURRENCY as currency, null_or_empty(round(e.value::NUMERIC,3),0.0) as round,v.EXCHANGE_RATE as rate from vbusiness_associate v "
			+ " left outer join exchange_rate_table e on  v.CURRENCY=e.CURRENCY and e.EX_DATE::date=now()::date where v.company_code=?";

	public static final String update_ROB_invoice = "update rob_cod set robcod_invoice_no=? where rob_code =? ";


	public static final String getPortByVoyageId(String query) {
		if (query != null) {
			return "select distinct from_port_id ,port_sequence from voyage_port,port_master "
					+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
					+ "and voyage_id = ? "+query+" order by port_sequence";
		} else {
			return "select distinct from_port_id ,port_sequence from voyage_port,port_master "
					+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
					+ "and voyage_id = ? order by port_sequence";
		}

	}

	public static final String GET_POD = "select from_port_id, port_sequence from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";

}
