package com.feedertech.operations.loading.robCodRemoval;

public class RobRemovalQueryUtil {

	public static String sGetRobValues = " select rob_id as robNo, gen.rob_code as robCode, gen.vessel,gen.tues_20 as unit20,"
			+ " gen.tues_40 as unit40, gen.container_num as container,"
			+ " case when gen.chargeable_to = '1' then 'Customer'"
			+ " when gen.chargeable_to ='2' then 'Agent' "
			+ " when gen.chargeable_to ='3' then 'MARSALINER' end as charge,"
			+ " gen.rob_reason as robReason, COALESCE (gen.rob_cost,0.00) as robCost ,"
			+ " case when gen.trade ='1' then 'Approved' "
			+ " when gen.trade ='2' then 'Rejected'"
			+ " when null_or_empty(gen.trade) then 'Pending' end as trade, "
			+ " gen.approver_cmmnts as comments,"
			+ " gen.cstmr_name as mlo,(select mlo_name from mlo_master where mlo_code = gen.cstmr_name) as mloName, "
			+ " (select emp_name from employee_master where emp_id =gen.created_by) as createdBy,"
			+ " to_char(gen.created_dt,'dd/mm/yyyy') as createdDate, from_port as pol,to_port as pod, "
			+ " empty_laden as emptyLaden, voyage,to_char(gen.sailing_date,'dd/mm/yyyy') as sailingDate, "
			+ " to_char(gen.approved_reject_date,'dd/mm/yyyy') as approvedDate,"
			+ " gen.approved_reject_by as approvedBy, COALESCE (gen.cod_fee,0.00) as codFee,gen.payer,"
			+ " (select payer_name from payer_master "
			+ " where payer_code = payer), slot as slotId ,"
			+ " (select mlo_name from mlo_master where mlo_code = slot) as slotName,"
			+ " get_sector(voyage) sectorId, rob_pending_reason(gen.rob_code) reason  from rob_cod gen "
			+ " left join rob_cod_removal rob on gen.rob_code = rob.rob_code where gen.trade ='1' "
			+ " and strpos((select upper(string_agg(subject,',')) from generalinvoice_hdr "
			+ " where (upper(subject)  like '%ROB%' or upper(subject)  like '%COD%' ) ),upper(gen.container_num) )  = 0 "
			+ " and gen.rob_code is not null and "
			+ " rob.remarks is null" ;

											
	public static final String INSERT = " insert into rob_cod_removal( rob_code, rob_reason, remarks, created_by, created_dt) values( ?, ?, ?, ?, now())" ;
}
