package com.feedertech.master.mrg;

public class MrgQueryutil {

public static final String GET_LIST = "select mrg_hdr_id mrgId,mrg_hdr_no mrgHdrNo,to_char(from_date,'DD/MM/YYYY') fromDate,to_char(to_date,'DD/MM/YYYY') toDate,origin ,get_cust_name(mlo_mrg) as  customer,pol,pod,created_date createdDate,created_by createdBy from mrg_hdr";

	//public static final String GET_LIST = "select mrg_no mrgWId,mrg_no mrgHdrNo,to_char(mrg_date,'DD/MM/YYYY') fromDate,to_char(valid_till,'DD/MM/YYYY') toDate,(select portname from port_master where portcode  = origin_id) origin,get_cust_name(agre_party_id) as  customer,(select portname from port_master where portcode  = pol_id) pol ,(select portname from port_master where portcode  = pod_id) pod ,created_date createdDate,created_by createdBy from mrg_hdr_new where 1 = 1 ";
	
	//public static final String GET_LIST = "select mrg_no mrgWId,mrg_no mrgHdrNo,to_char(mrg_date,'DD/MM/YYYY') fromDate,to_char(valid_till,'DD/MM/YYYY') toDate,(select concat(csl_portcode,' - ',portname) from port_master where portcode  = origin_id) origin,get_cust_name(agre_party_id) as  customer,(select concat(csl_portcode,' - ',portname) from port_master where portcode  = pol_id) pol ,(select concat(portcode,' - ',portname) from port_master where portcode  = pod_id) pod ,mrg_hdr_new.created_date createdDate,mrg_hdr_new.created_by createdBy, pod_id as podId, pol_id as polId from mrg_hdr_new inner join port_master on  portcode = pol_id  where 1 = 1 ";
	
	public static final String SAVE_MRG_HDR = "insert into mrg_hdr(mrg_hdr_no,service_type,from_date,to_date,origin,mlo_mrg,pol,pod,created_date,created_by) "
			+ " values(?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,now(),?) ";
	
	public static final String SAVE_MRG_DTL = "insert into mrg_dtl(mrg_hdr_no,cntr_type,rate) values(?,?,? ) ";
	
	public static String GET_PORT_RRR_LIST = " SELECT distinct portcode as id,csl_portcode||' - '||portname as text,portname FROM PORT_MASTER where isactive = 'Y' and porttype in ('Port') and (null_or_empty(is_both_port)=true or is_both_port in ('I'))";

	public static String get_Port_RRR_By_Agent(String userId) {
		String port = " with t as ( select  unnest(string_to_array(port, ',')) port from user_master where user_id = '"+ userId +"'  ) " 
	                 +", gatewaybase as(select  unnest(string_to_array(gateway_port, ',')) port from port_master  where portcode in (select *from t)) SELECT distinct portcode as id,csl_portcode||'-'||portname as text,portname FROM PORT_MASTER where isactive = 'Y' and (null_or_empty(is_both_port)=true or is_both_port in ('E')) and porttype in ('Port') " 
	                 +" and PORTCODE in (select port from t  union select port from gatewaybase) order by portname";
		return port;
	}
	
	public static String get_Port_RRR = "SELECT distinct portcode as id,csl_portcode||'-'||portname as text,portname FROM PORT_MASTER where isactive = 'Y' and porttype in ('Port')  and (null_or_empty(is_both_port)=true or is_both_port in ('E')) order by portname";

	
	public static String GET_PORT_LIST_WO_DEPOT = "SELECT distinct portcode as id,csl_portcode||' - '||portname as text,portname FROM PORT_MASTER where isactive = 'Y' and porttype in('Port','ICD','Terminal','Dry Port')  and (null_or_empty(is_both_port)=true or is_both_port in ('E'))";

	public static final String GET_EDIT = "select mrg_hdr_id mrgId,mrg_hdr_no mrgHdrNo,to_char(from_date,'DD/MM/YYYY') fromDate, to_char(to_date,'DD/MM/YYYY') toDate,origin , trim(mlo_mrg) as  customer,pol,pod,created_date createdDate,created_by createdBy,service_type serviceType from mrg_hdr_newwhere mrg_hdr_id=? ";
	
	public static final String GET_EDIT_DTL = "select mrg_dtl_id mrgDtlId,mrg_hdr_no mrgHdrNo,cntr_type cntrType,rate mrgRate from mrg_dtl_new where mrg_hdr_no in(select mrg_hdr_no from mrg_hdr_newwhere  mrg_hdr_id=? ) ";
	
	public static final String UPDATE_MRG_HDR = "update mrg_hdr_newset service_type =?,from_date=to_date(?,'dd/mm/yyyy'),to_date=to_date(?,'dd/mm/yyyy'),origin=?,mlo_mrg=?,pol=?,pod=?,modified_dt=now(),modified_by=?, mrg_hdr_no=? where  mrg_hdr_id=?";
	
	public static final String UPDATE_MRG_DTL = "update mrg_dtl_new set cntr_type=?,rate=? where mrg_dtl_id=? ";
	
	public static final String delete_hdr = "delete from mrg_hdr_newwhere  mrg_hdr_id=?  ";
	
	public static final String delete_dtl = "delete from mrg_dtl_new where mrg_hdr_no in(select mrg_hdr_no from mrg_hdr_newwhere  mrg_hdr_id=? ) ";
	public static final String  Last_seq_no="select 'MRG' || lpad( (coalesce(max( substring(mrg_no,4)::int),0)+1)::text,4,'0') from mrg_hdr_new" ;
	public static final String SAVE_MRG_HDR_NEW = "INSERT INTO mrg_hdr_new(mrg_no, agre_party_id, pol_id, pod_id, mrg_date, valid_till, status,created_by, created_date,company_id, origin_id, customer_type,remarks,currency_code,type,cust_category,free_days,address,other_charges,is_allow_other_ports,soc,special,cargo_type,detention_mrg_type,pot_id,bltype,service,cargo_desc,freight_term_remarks,issue_date,freight_requested, cargo_remarks , destination_id,classval,temp,vent_setting,humidity_setting,is_minimum_freight_acceptable) VALUES (?, ?, ?, ?, to_date(?,'dd/mm/yyyy'), to_date(?,'dd/mm/yyyy'), ?, ?, now(), ?, ?, ?, ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?)";
			;
	public static final String SAVE_MRG_DTL_NEW = "INSERT INTO mrg_dtl_new(mrg_no, container_type_code,charge_type_code, quoted_rate,no_of_box,mrg, sl_no,is_hazardous,is_empty,is_oog,freedays,local_currency,volume,localcharge_flag) VALUES (?, ?, ?, ?, ?,?,?,?,?,?,?,?,?,?) ";
	
	public static final String SAVE_MRG_DTL_NEW_ORIGIN = "INSERT INTO mrg_dtl_new_origin(mrg_no, container_type_code,charge_type_code, quoted_rate,no_of_box,mrg, sl_no,is_hazardous,is_empty,is_oog,freedays,local_currency,volume,localcharge_flag) VALUES (?, ?, ?, ?, ?,?,?,?,?,?,?,?,?,?) ";
	
	public static final String SAVE_MRG_DTL_NEW_DEST = "INSERT INTO mrg_dtl_new_dest(mrg_no, container_type_code,charge_type_code, quoted_rate,no_of_box,mrg, sl_no,is_hazardous,is_empty,is_oog,freedays,local_currency,volume,localcharge_flag) VALUES (?, ?, ?, ?, ?,?,?,?,?,?,?,?,?,?) ";

	public static final String SAVE_MRG_FREE_DAYS_DTL = "insert into mrg_free_days_dtl (mrg_no,con_type,pol_free_days,pod_free_days,pol_free_days_demaurrage,pod_free_days_demaurrage) values (?,?,?,?,?,?)";
			
	public static String select_hdr_NO = "select mrg_hdr_no from mrg_hdr_newwhere ";

	public static String delete_selected_row_dtl="delete from mrg_dtl_new where  mrg_dtl_id=?";
	
	public static String EDIT_DTL_NEW="SELECT mrg_dtl_id as quotationDtlId,mrg as mrg,container_type_code as conType,charge_type_code as chargeType,s.sur_name as chargeHeads1, quoted_rate as quotedRate,case when is_hazardous is false then 'No' when is_hazardous is true then 'Yes' end as name,no_of_box as noOfBox, is_hazardous as hazardous,is_empty as empty,is_oog as oog, freedays,local_currency,local_currency  as currencyName ,volume as volume , case when  approved_rate is null then counter_offer_rate else  approved_rate end  as approvedRate , localcharge_flag  as localchargFlag  FROM mrg_dtl_new q inner join surcharge_master s on s.sur_code=q.charge_type_code where mrg_no=?";
	
	public static String EDIT_HDR_NEW =  "SELECT q.mrg_no as mrgNo,q.is_allow_other_ports as allowOtherPort, q.agre_party_id as customer,c.cust_name as customername, q.pol_id as pol, q.pod_id as pod,to_char(q.mrg_date,'dd/mm/yyyy') as mrgDate, to_char(q.valid_till,'dd/mm/yyyy') as validTill,q.origin_id as origin,q.dropoff_mode as dropoff,q.remarks as freight,q.currency_code as currencyName,q.type as doType,q.cust_category as custCategory,q.free_days as freeDays,q.status,q.address,special as special,cargo_type as cargoType, 	q.other_charges as otCharge,e.emp_name as approvedBy,to_char(q.approved_dt,'dd/mm/yyyy') as approvedDate, case when q.other_charges='1' then 'Collect' when q.other_charges='3' then 'Third Party Collect' when q.other_charges='2' then 'Prepaid'else '' end as viewotCharge, case when q.remarks='1' then 'Collect' when q.remarks='3' then 'Third Party Collect' when q.remarks='2' then 'Prepaid' else '' end as viewfreight,q.approve_remarks as approveRemarks,q.soc as soc,case when cargo_Type='1' then 'COCO' when cargo_Type='2' then 'Coir' else '' end as cartype,detention_mrg_type as detentionmrgType ,pot_id as pot, bltype as bltype,service as servicetype,cargo_desc as cargoDesc, freight_term_remarks as freightRemarks,freight_requested as freightRequested ,destination_id as destination1 ,cargo_remarks as cargoRemarks ,to_char(issue_date,'dd/mm/yyyy hh:mi') as issueDate,classval as classval ,case when rejection_remarks is null then approve_remarks else rejection_remarks end as rejectedRemarks ,  temp as  temp ,vent_setting as ventsetting , humidity_setting as humiditySetting, q.created_by as created_by ,to_char(q.CREATED_DATE,'dd/MM/yyyy')  as created_date,q.modified_by  AS modified_by, to_char(q.MODIFIED_DATE,'dd/MM/yyyy') AS modified_date ,q.is_minimum_freight_acceptable as isMinimumAcceptableFreight,case when q.is_minimum_freight_acceptable=true then 'Yes' else 'NO' end as isMinimumAcceptableFreightflag  FROM mrg_hdr_new q left join employee_master e on e.emp_id = q.approved_by left join customer_master as c on  c.cust_code=q.agre_party_id  where mrg_no= ?";
	
	//public static String VIEW_HDR_NEW =  "SELECT q.mrg_no as mrgNo,q.is_allow_other_ports as allowOtherPort, get_cust_name(q.agre_party_id) as customer,q.agre_party_id customer1 ,c.cust_name as customername,(select portname from port_master where portcode  = q.pol_id)  as pol, (select portname from port_master where portcode  = q.pod_id)  as pod,(select portname from port_master where portcode  = q.pot_id)  as pot, to_char(q.mrg_date,'dd/mm/yyyy') as mrgDate, to_char(q.valid_till,'dd/mm/yyyy') as validTill,(select portname from port_master where portcode  = q.origin_id)   as origin,q.dropoff_mode as dropoff,q.remarks as freight,(select currency_name from currency_master where currency_code  =  q.currency_code)  as currencyName,q.type as doType,q.cust_category as custCategory,q.free_days as freeDays,q.status,q.address,special as special,case when null_or_empty(cargo_type) then '' else  (select cargo_code from cargo_type where cargo_type_id = cargo_type::int limit 1) end   as cargoType, 	q.other_charges as otCharge,e.emp_name as approvedBy,to_char(q.approved_dt,'dd/mm/yyyy') as approvedDate, case when q.other_charges='1' then 'Collect' when q.other_charges='3' then 'Third Party Collect' when q.other_charges='2' then 'Prepaid'else '' end as viewotCharge, case when q.remarks='1' then 'Collect' when q.remarks='3' then 'Third Party Collect' when q.remarks='2' then 'Prepaid' else '' end as viewfreight,q.approve_remarks as approveRemarks,q.soc as soc,case when cargo_Type='' then 'COCO' when cargo_Type='2' then 'Coir' else '' end as cartype,detention_mrg_type as detentionmrgType , bltype as bltype,service as servicetype,cargo_desc as cargoDesc, freight_term_remarks as freightRemarks,freight_requested as freightRequested , (select portname from port_master where portcode  = destination_id)    as destination1 ,cargo_remarks as cargoRemarks ,to_char(issue_date,'dd/mm/yyyy hh:mi') as issueDate,classval as classval ,case when rejection_remarks is null then approve_remarks else rejection_remarks end as rejectedRemarks ,  temp as  temp ,vent_setting as ventsetting , humidity_setting as humiditySetting   FROM mrg_hdr_new q left join employee_master e on e.emp_id = q.approved_by left join customer_master as c on  c.cust_code=q.agre_party_id  where mrg_no= ?";

	public static String VIEW_HDR_NEW =  "SELECT q.mrg_no as mrgNo,q.is_allow_other_ports as allowOtherPort, get_cust_name(q.agre_party_id) as customer,q.agre_party_id customer1 ,c.cust_name as customername," +
"(select concat(csl_portcode,'-',portname) from port_master where portcode  = q.pol_id)  as pol,pol_id as pol1, (select concat(csl_portcode,'-',portname) from port_master " +
"where portcode  = q.pod_id)  as pod,q.pod_id pod1,  (select concat(csl_portcode,'-',portname) from port_master where portcode  = q.pot_id)  as pot," +
"q.pot_id as pot1, to_char(q.mrg_date,'dd/mm/yyyy') as mrgDate, to_char(q.valid_till,'dd/mm/yyyy') as validTill," +
"(select portname from port_master where portcode  = q.origin_id)   as origin1 ,q.origin_id as origin ,q.dropoff_mode as dropoff,q.remarks as freight," +
"(select currency_name from currency_master where currency_code  =  q.currency_code)  as currecyCode ,q.currency_code as currencyName , " +
"q.type as doType,q.cust_category as custCategory,q.free_days as freeDays,q.status,q.address,special as special," +
"case when null_or_empty(cargo_type) then '' else  (select cargo_code from cargo_type where cargo_type_id = cargo_type::int limit 1) end   as cargoType," +
"cargo_type as cargoType1, 	q.other_charges as otCharge,e.emp_name as approvedBy,to_char(q.approved_dt,'dd/mm/yyyy') as approvedDate," +
"case when q.other_charges='1' then 'Collect' when q.other_charges='3' then 'Third Party Collect' when q.other_charges='2' then 'Prepaid'else '' end as viewotCharge, " +
"case when q.remarks='1' then 'Collect' when q.remarks='3' then 'Third Party Collect' when q.remarks='2' then 'Prepaid' else '' end as viewfreight,q.approve_remarks as approveRemarks," +
"q.soc as soc,case when cargo_Type='' then 'COCO' when cargo_Type='2' then 'Coir' else '' end as cartype,detention_mrg_type as detentionmrgType , " +
"bltype as bltype,service as servicetype,cargo_desc as cargoDesc, freight_term_remarks as freightRemarks,freight_requested as freightRequested , " +
"(select portname from port_master where portcode  = destination_id)    as destinationName  ,destination_id as destination1,cargo_remarks as cargoRemarks ," +
"to_char(issue_date,'dd/mm/yyyy hh:mi') as issueDate,classval as classval ,case when rejection_remarks is null then approve_remarks else rejection_remarks end as rejectedRemarks , "+
"temp as  temp ,vent_setting as ventsetting , humidity_setting as humiditySetting,emc.user_name as created_by ,to_char(q.CREATED_DATE,'dd/MM/yyyy')  as created_date," +
"emm.user_name  AS modified_by, to_char(q.MODIFIED_DATE,'dd/MM/yyyy') AS modified_date,q.is_minimum_freight_acceptable as isMinimumAcceptableFreight,case when q.is_minimum_freight_acceptable=true then 'Yes' else 'NO' end as isMinimumAcceptableFreightflag "+ 
"FROM mrg_hdr_new q left join employee_master e on e.emp_id = q.approved_by left join customer_master as c on  c.cust_code=q.agre_party_id " +
"left join user_master emc on emc.user_id = q.CREATED_BY left join user_master emm on emm.user_id = q.MODIFIED_BY where mrg_no=?";
	
		//public static String VIEW_DTL_NEW="SELECT mrg_dtl_id as quotationDtlId,mrg as mrg,container_type_code as conType, (select sur_name from surcharge_master where sur_code  = charge_type_code)  as chargeType,s.sur_name as chargeHeads1, quoted_rate as quotedRate,case when is_hazardous is false then 'No' when is_hazardous is true then 'Yes' end as name,no_of_box as noOfBox, is_hazardous as hazardous,is_empty as empty,is_oog as oog, freedays,(select currency_name from currency_master where  currency_code  = local_currency)  as currencyName ,volume as volume , case when  approved_rate is null then counter_offer_rate else  approved_rate end  as approvedRate  FROM mrg_dtl_new q inner join surcharge_master s on s.sur_code=q.charge_type_code where mrg_no=?";
	public static String VIEW_DTL_NEW="SELECT mrg_dtl_id as quotationDtlId,mrg as mrg,container_type_code as conType, (select sur_name from surcharge_master where sur_code  = charge_type_code)  as chargeType,charge_type_code as chargeType1 ,s.sur_name as chargeHeads1, quoted_rate as quotedRate,case when is_hazardous is false then 'No' when is_hazardous is true then 'Yes' end as name,no_of_box as noOfBox, is_hazardous as hazardous,is_empty as empty,is_oog as oog, freedays,(select currency_name from currency_master where  currency_code  = local_currency)  as currencyName ,local_currency localCurrency ,volume as volume , case when  approved_rate is null then counter_offer_rate else  approved_rate end  as approvedRate ,localcharge_flag  as localchargFlag  FROM mrg_dtl_new q inner join surcharge_master s on s.sur_code=q.charge_type_code where mrg_no=?";
	public static String delete_free_days_dtl = "delete from mrg_free_days_dtl where mrg_no = ? ";
	
	public static String delete_dtl_NEW = "delete from mrg_dtl_new where mrg_no = ?";
	
	public static String delete_HDR_NEW = "delete from mrg_hdr_new where mrg_no = ?";
	
	public static final String EDIT_FREEDAYS_DTL_NEW = "select mrg_free_days_dtl_id as quotationFreeDaysId,mrg_no as mrgNo,pol_free_days as polFreeDays,pod_free_days as podFreeDays,con_type as conType,pol_free_days_demaurrage as polFreeDaysdemurrage,pod_free_days_demaurrage as podFreeDaysdemurrage , pol_free_days_approve as polFreeDaysApproved , pod_free_days_approve  as podFreeDaysApproved, pol_free_days_dm_approve as polFreeDaysDMApproved, pod_free_days_dm_approve as podFreeDaysDMApproved   from  mrg_free_days_dtl where mrg_no=?";


	
	public static final String UPDATE_MRG_HDR_NEW = "UPDATE mrg_hdr_new SET  agre_party_id=?, pol_id=?, pod_id=?,mrg_date=to_date(?,'dd/mm/yyyy'),valid_till=to_date(?,'dd/mm/yyyy'), modified_by=?, modified_date=now(), company_id=?,origin_id=?, "
	+ "remarks=?,currency_code=?,type=?,cust_category=?,free_days=?,status=?,address =?,other_charges=?,is_allow_other_ports= ?,soc=?,special=?,cargo_type=?,detention_mrg_type =?, pot_id = ?, bltype = ?, service = ?,cargo_desc = ?,freight_term_remarks = ? ,freight_requested = ?, cargo_remarks = ? , destination_id = ?,classval = ? , temp = ?, vent_setting = ? ,humidity_setting = ?,is_minimum_freight_acceptable=? WHERE mrg_no=?";
	
	public static final String Delete_MRG_Dtl_NEW = "delete from mrg_dtl_new WHERE mrg_no=?";

	public static final String Delete_MRG_Free_days_Dtl = "delete from mrg_free_days_dtl where mrg_no=?";
	
	public static final String SAVE_QUOTATION_FREE_DAYS_DTL = "insert into mrg_free_days_dtl (mrg_no,con_type,pol_free_days,pod_free_days,pol_free_days_demaurrage,pod_free_days_demaurrage) values (?,?,?,?,?,?)";

	public static final String GET_PORT_COUNT = " select count(*) from port_master  where portcode  = ? ";

	public static final String GET_CHARGE_COUNT = "select  count(*)  from surcharge_master  where sur_short_name = ? ";
	public static final String GET_CHARGE_CODE = "select sur_code from surcharge_master  where sur_short_name = ? ";

	public static final String VIEW_DTL_NEW_ORIGIN_MAIL = "SELECT mrg_dtl_id as quotationDtlId,mrg as mrg,container_type_code as conType, (select sur_name from surcharge_master where sur_code  = charge_type_code)  as chargeType,charge_type_code as chargeType1 ,s.sur_name as chargeHeads1, quoted_rate as quotedRate,case when is_hazardous is false then 'No' when is_hazardous is true then 'Yes' end as name,no_of_box as noOfBox, is_hazardous as hazardous,is_empty as empty,is_oog as oog, freedays,(select currency_name from currency_master where  currency_code  = local_currency)  as currencyName ,local_currency localCurrency ,volume as volume , case when  approved_rate is null then counter_offer_rate else  approved_rate end  as approvedRate ,localcharge_flag  as localchargFlag  FROM mrg_dtl_new q inner join surcharge_master s on s.sur_code=q.charge_type_code where mrg_no=? and localcharge_flag = 'origin' ";
			

	public static final String VIEW_DTL_NEW_DESTINATION_MAIL = "SELECT mrg_dtl_id as quotationDtlId,mrg as mrg,container_type_code as conType, (select sur_name from surcharge_master where sur_code  = charge_type_code)  as chargeType,charge_type_code as chargeType1 ,s.sur_name as chargeHeads1, quoted_rate as quotedRate,case when is_hazardous is false then 'No' when is_hazardous is true then 'Yes' end as name,no_of_box as noOfBox, is_hazardous as hazardous,is_empty as empty,is_oog as oog, freedays,(select currency_name from currency_master where  currency_code  = local_currency)  as currencyName ,local_currency localCurrency ,volume as volume , case when  approved_rate is null then counter_offer_rate else  approved_rate end  as approvedRate ,localcharge_flag  as localchargFlag  FROM mrg_dtl_new q inner join surcharge_master s on s.sur_code=q.charge_type_code where mrg_no=? and  localcharge_flag = 'destnation'" ;
			
	public static String VIEW_DTL_NEW_FREIGHT_MAIL="SELECT mrg_dtl_id as quotationDtlId,mrg as mrg,container_type_code as conType, (select sur_name from surcharge_master where sur_code  = charge_type_code)  as chargeType,charge_type_code as chargeType1 ,s.sur_name as chargeHeads1, quoted_rate as quotedRate,case when is_hazardous is false then 'No' when is_hazardous is true then 'Yes' end as name,no_of_box as noOfBox, is_hazardous as hazardous,is_empty as empty,is_oog as oog, freedays,(select currency_name from currency_master where  currency_code  = local_currency)  as currencyName ,local_currency localCurrency ,volume as volume , case when  approved_rate is null then counter_offer_rate else  approved_rate end  as approvedRate ,localcharge_flag  as localchargFlag  FROM mrg_dtl_new q inner join surcharge_master s on s.sur_code=q.charge_type_code where mrg_no=? ";

	public static String UPDATE_MRG_VALIDITY = " update mrg_hdr_new set valid_till = to_date(?,'dd/mm/yyyy') where mrg_no = ? " ;

	public static String get_count_flo="select  count(*) from mrg_chargescost_reviewflo where mrg_no=?";

	public static String get_count_agent="select  count(*) from mrg_chargescost_agentreview where mrg_no=?";

	public static String review="  select * from mrg_review(?,?)";


	public static final String GET_CON_TYPE = "SELECT distinct container_type_code as id, container_type_code as text FROM mrg_dtl_new where mrg_no= ?  order by id asc ";

	public static final String VIEW_DTL_NEW_TOTAL = "SELECT coalesce(sum(quoted_rate),0)  FROM mrg_dtl_new q inner join surcharge_master s on s.sur_code=q.charge_type_code \r\n" + 
			" where mrg_no  = ? ";

	public static final String VIEW_DTL_NEW_ORIGIN = "select surname as chargeType,localcurrency as currencyName,containertype as conType,amount as quotedRate,hazardous,oog from local_cost_matrix_origin(?,?) where 1 = 1 ";

	public static final String VIEW_DTL_NEW_TOTAL_ORIGIN = "select coalesce(sum(amount),0) from local_cost_matrix_origin(?,?) where 1=1 ";

	public static final String VIEW_DTL_NEW_DESTINATION = "select surname as chargeType,localcurrency as currencyName,containertype as conType,amount as quotedRate,hazardous,oog from local_cost_matrix_destination(?,?) where 1 = 1 ";

	public static final String VIEW_DTL_NEW_TOTAL_DESTINATION = "select coalesce(sum(amount),0) from local_cost_matrix_destination(?,?) where 1=1 ";

	public static final String GET_MRG_VIEW_LIST = "select * from vw_get_mrg_details() inner join port_master on  portcode = pol where 1 = 1 and   to_date(valid_till,'dd/mm/yyyy')  >= now()::date ";

	public static final String GET_MRG_VIEW_LIST_NEW = "select  pol,pod, sum(d20_rocf  + d20_rbaf  + d20_rwrs  + d20_rlss  + d20_rhaz  + d20_risp + d20_rrfr+ d20_rwcs+ d20_recr + d20_rpcs) as d20sum , sum(d40_rocf  + d40_rbaf  + d40_rwrs  + d40_rlss  + d40_rhaz  + d40_risp + d40_rrfr + d40_rwcs + d40_recr + d40_rpcs) as d40sum, sum(r40_rocf + r40_rbaf  + r40_rwrs  + r40_rlss  + r40_rhaz  + r40_risp + r40_rrfr+ r40_rpcc + r40_rpti + r40_rwcs + r40_recr + r40_rpcs) as r40sum from vw_get_mrg_details() inner join port_master on  portcode = pol where 1 = 1 and   to_date(valid_till,'dd/mm/yyyy')  >= now()::date ";

	public static final String GET_PORT_PAIR_COUNT = "select count(*) from mrg_hdr_new where pol_id = ? and pod_id = ?";

	public static final String SAVE_UPLOAD_DATA = "INSERT INTO public.mrg_upload_log( button, file_name, file_path, ip_address, uploaded_by, uploaded_date) VALUES ( ?, ?, ?, ?, ?, to_timestamp(?,'dd/mm/yyyy hh24:mi'))";

	public static final String GET_MRG_UPLOAD_LOG = "SELECT id , button as buttonName, file_name as fileName, file_path as filePath, ip_address as ipAddress, (select user_name from user_master where user_id = mrg_upload_log.uploaded_by)  as uploadedBy, to_char(uploaded_date,'dd/mm/yyyy hh24:mi')  as uploadedDate FROM public.mrg_upload_log";

	public static final String GET_PORT_PAIR_COUNT_VALID = "select count(*) from mrg_hdr_new where  pol_id = ? and pod_id = ? and to_date(?,'dd/mm/yyyy')  between mrg_date  and valid_till ";

	public static final String GET_PORT_PAIR_MRG_NO_VALID = "select mrg_no from mrg_hdr_new where  pol_id = ? and pod_id = ? and to_date(?,'dd/mm/yyyy')  between mrg_date  and valid_till limit 1";

	public static final String GET_PORT_PAIR_COUNT_VALID_NEW = "select count(*) from mrg_hdr_new where  1 = 1 ";

	public static final String INSERT_REVIEW_FLO = "INSERT INTO mrg_chargescost_reviewflo(mrg_no,user_id,reviewed_status,"
			+ "reviewed_date,person1,person2,user_reviewdate,user_reviewdate1,revison1,revison2) VALUES (?,?,?,now(),?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?)";

	public static final String UPDATE_REVIEW_FLO = " update mrg_chargescost_reviewflo set modified_by=?,modified_dt=now(),"
					+ "person1=?,person2=?,user_reviewdate=to_date(?,'dd/mm/yyyy'),user_reviewdate1=to_date(?,'dd/mm/yyyy'),revison1=?,revison2=? where mrg_no=?";


	public static final String UPDATE_REVIEW = " update mrg_chargescost_agentreview set modified_by=?,modified_dt=now(),"
			+ "person1=?,person2=?,user_reviewdate=to_date(?,'dd/mm/yyyy'),user_reviewdate1=to_date(?,'dd/mm/yyyy') where mrg_no=?";

	public static final String INSERT_REVIEW = "INSERT INTO mrg_chargescost_agentreview(mrg_no,user_id,reviewed_status,"
			+ "reviewed_date,person1,person2,user_reviewdate,user_reviewdate1) VALUES (?,?,?,now(),?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'))";

	public static final String UN_REVIEW_LIST = null;

	public static final String log_detail = " ((select u.user_name as empname ,to_char(log_date,'dd/mm/yyyy hh:mi') as logDate,primary_data_id as mrgNo, action_type as actionType, log_date as logdt,  \r\n" + 
			"case when action_type='ADD' then 'COST MATRIX ADDED' end  as description,''::text as chargeTypeName ,0 as quotationDtlId  \r\n" + 
			"from user_log_master ul join user_master u on u.user_id=ul.employee_id   \r\n" + 
			"where primary_data_id = ? and action_type='ADD' limit 1)   \r\n" + 
			"union ALL   \r\n" + 
			"(select u.user_name as empname ,to_char(log_date,'dd/mm/yyyy hh:mi') as logDate,primary_data_id as lcNo, action_type as actionType,log_date  as logdt,   \r\n" + 
			"log_description  as description,   \r\n" + 
			"rev.sur_name as chargeTypeName,mrg_dtl_id as quotationDtlId   \r\n" + 
			"from user_log_master ul join user_master u on u.user_id=ul.employee_id    \r\n" + 
			"left join surcharge_master rev on rev.sur_code=mrg_charge_type   \r\n" + 
			"where primary_data_id = ? and action_type='UPDATE' and not null_or_empty(log_description)))\r\n" + 
			"union all \r\n" + 
			" ((select u.user_name as empname ,to_char(log_date,'dd/mm/yyyy hh:mi') as logDate,primary_data_id as mrgNo, action_type as actionType, log_date as logdt,  \r\n" + 
			"case when action_type='ADD' then 'COST MATRIX ADDED' end  as description,''::text as chargeTypeName ,0 as quotationDtlId  \r\n" + 
			"from arch.user_log_master ul join user_master u on u.user_id=ul.employee_id   \r\n" + 
			"where primary_data_id = ? and action_type='ADD' limit 1)   \r\n" + 
			"union ALL   \r\n" + 
			"(select u.user_name as empname ,to_char(log_date,'dd/mm/yyyy hh:mi') as logDate,primary_data_id as lcNo, action_type as actionType,log_date  as logdt,   \r\n" + 
			"log_description  as description,   \r\n" + 
			"rev.sur_name as chargeTypeName,mrg_dtl_id as quotationDtlId   \r\n" + 
			"from arch.user_log_master ul join user_master u on u.user_id=ul.employee_id    \r\n" + 
			"left join surcharge_master rev on rev.sur_code=mrg_charge_type   \r\n" + 
			"where primary_data_id = ? and action_type='UPDATE' and not null_or_empty(log_description)))  order by logdt desc";
	
}
