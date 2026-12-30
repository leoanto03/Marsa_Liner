package com.feedertech.salesmktg.pricing.transcustomerRateRequest;

public class TransCustomerRateReqQueryUtil {
	
	
//	public static String GET_CUSTOMER_RATE_REQ_LIST = "select * from (select "
//			+ " distinct  a.ACTIVE as active,qpp.auto_approve autoapprove,a.quotation_no quotationNo, to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,qpp.pol,qpp.pod,"
//			+ " b.mlo_name mloName,case when ? in ('E151','E268','E458','E459','E461','E640','E224','E111','M001','E527','E276','E557','E640','E464','E749','E760','E792','E807','E812','E825','E883','E894','E895','E907','E931','E1026') then true else false end tradeteam,a.created_by createdby,a.created_dt createDate,substr(a.remarks,0,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 THEN length(a.remarks) ELSE strpos(substr(coalesce(a.remarks,''), 1),'<>')-1 END)+1) remarks,TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY')  validFrom, TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill, qpp.STATUS reqStatus,a.EMAIL_ID custEmailId,qpp.CREATED_QUOT_NO custQuotation "
//			+ " ,get_empname(accept_or_reject) acceptreject from CUST_RATE_REQ a,mlo_master b," + " CUST_RATE_REQ_PORT_PAIR QPP where a.quotation_no like 'RRT%' and"
//			+ " a.active='Y' and mlo_id = mlo_code " + "  and qpp.STATUS  not like  'REJECTED'  and qpp.STATUS  not like  'WAITING' AND a.QUOTATION_NO=QPP.QUOTATION_NO  ";
	
	public static String GET_CUSTOMER_RATE_REQ_LIST = "select * from (  select   a.ACTIVE as active,qpp.auto_approve autoapprove,a.quotation_no quotationNo,a.quotation_type as quotationType,QPP.terms_of_shipment as termsOfShipment,coalesce(null_or_empty(a.container_type,'-'),'-') as containerType, to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,qpp.pol,qpp.pod, b.mlo_name mloName,b.mlo_category as mloCategory,get_payer_shortname(null_or_empty(qpp.shipper_id ,a.shipper_id)) payername,case when ? in ('E151','E268','E458','E459','E461','E640','E1447','E224','E111','M001','E527','E276','E557','E640','E464','E749','E760','E792','E807','E812','E825','E883','E894','E895','E907','E931','E1026','E990','E1081','E1083','E1086','E1093','E1098','E1099','E1431','E1138','E1139','E1156','E1196','E1197','E1227','E1230','E1276','E1299','E1313','E1339','E1434','E1342','E1358','E1373','E1382','E1384','E1405','E1459') then true else false end tradeteam,a.created_by createdby,a.created_dt createDate,substr(a.remarks,0,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 THEN length(a.remarks) ELSE strpos(substr(coalesce(a.remarks,''), 1),'<>')-1 END)+1) remarks,TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY')  validFrom, TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill,null_or_empty(a.tendor_share,'0') as tendershare, qpp.STATUS reqStatus,a.EMAIL_ID custEmailId,qpp.CREATED_QUOT_NO custQuotation  ,get_empname(accept_or_reject) acceptreject  ,case when qfcount>0 then 'Y' else 'N' end attachedfile  "
			+ "			from CUST_RATE_REQ a join CUST_RATE_REQ_PORT_PAIR QPP on a.QUOTATION_NO=QPP.QUOTATION_NO  join mlo_master b on mlo_id = mlo_code  "
			+ "			left join quotation qs on qs.old_quotation_no=a.quotation_no  "
			+ "			left join (select count(*) qfcount,quotation_no from quotation_files group by quotation_no) qf on qf.quotation_no=a.quotation_no "
			+ "			where a.quotation_no like 'RRT%' and a.active='Y' and qpp.STATUS  not like  'REJECTED'  and qpp.STATUS  not like  'WAITING'  and null_or_empty(qs.old_quotation_no )=true  ";
	
	public static String quotationNoQuery = " SELECT CASE WHEN MAX(Quotation_no) IS NULL THEN 'RRT1000'  ELSE  'RRT' ||   (max(to_number(substr(quotation_no,3),'999999999999'))+1) END   As Quotation FROM CUST_RATE_REQ  where quotation_no like 'RRT%' ";
	
	
	public static String INSERT_CUST_RATE_REQ = "insert into CUST_RATE_REQ(quotation_no,quotation_dt,mlo_id,remarks,currency,rate,created_by,created_dt,active,Vessel,voyage,quotation_type,EMAIL_ID,STATUS,shipper_id,phc_payer,is_prmoc,call_in_rate,crr_teus,container_type,container_type_billing,sub_slot,t_s_jal_actc,crr_wo_no ,crr_proj_volume)"
			+ " values(?,to_date(?,'dd-mm-yy'),?,?,?,?,?, now(),?,?,?,?,?,'WAITING',?,?,?,?,?,?,?,?,?,?,?) ";
	
	
	public static String UPDATE_CUST_RATE_REQ = "update CUST_RATE_REQ set mlo_id=?,remarks=?,currency=?,rate=?,modified_by=?,modified_dt = now(),active=?"
			+ ",Vessel=?,voyage=?,quotation_type=?,EMAIL_ID=?,STATUS='WAITING',shipper_id=?,phc_payer=?,is_prmoc=?,call_in_rate=?,crr_teus=?,container_type=?,container_type_billing=?,sub_slot=?,t_s_jal_actc=?,crr_wo_no=?,customer_approve_date=to_date(?,'dd-mm-yy'),crr_proj_volume=?  where quotation_no=? ";
	public static String INSERT_CHARGES = " insert into CUST_RATE_REQ_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,TRANS_PORT_ID,type_load_dis,NIL_VAL) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
	

	//public static String INSERT_TOTAL_CHARGES = " insert into CUST_RATE_REQ_TOTAL_CHARGES (QUOTATION_NO,QPP_ID,"
	//		+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,trans_port_id,NIL_VAL) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
	
	

	public static String INSERT_TOTAL_CHARGES_OF = "insert into cust_rate_req_total_charges (quotation_no,qpp_id,surcharge_id,m20,m40,m45, "+
"d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,trans_port_id) "+
"select quotation_no,qpp_id,'SC0001',sum(case when nil_val='NIL' then 0 else  m20 end) m20,"+
"sum(case when nil_val='NIL' then 0 else  m40 end) m40,sum(case when nil_val='NIL' then 0 else  m45 end) m45,"+
"sum(case when nil_val='NIL' then 0 else  d20 end) d20,"+
"sum(case when nil_val='NIL' then 0 else  d40 end) d40,"+
"sum(case when nil_val='NIL' then 0 else d45 end) d45,0,0,0,0,0,0,1 from cust_rate_req_charges  "+
"where (surcharge_id ='SC0001'  or surcharge_id in (select acct_head_code from account_head_master)) and quotation_no=? and qpp_id=? group by quotation_no,qpp_id"; 
	
	
	public static String INSERT_TOTAL_CHARGES_OTHER = "insert into cust_rate_req_total_charges (quotation_no,qpp_id,surcharge_id,m20,m40,m45, "+
			"d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,trans_port_id) "+
			"select quotation_no,qpp_id,surcharge_id,sum(case when nil_val='NIL' then 0 else  m20 end) m20,"+
			"sum(case when nil_val='NIL' then 0 else  m40 end) m40,sum(case when nil_val='NIL' then 0 else  m45 end) m45,"+
			"sum(case when nil_val='NIL' then 0 else  d20 end) d20,"+
			"sum(case when nil_val='NIL' then 0 else  d40 end) d40,"+
			"sum(case when nil_val='NIL' then 0 else d45 end) d45,0,0,0,0,0,0,1 from cust_rate_req_charges  "+
			"where (surcharge_id not like 'SC0001'  and surcharge_id not in (select acct_head_code from account_head_master)) and quotation_no=? and qpp_id=? group by quotation_no,qpp_id,surcharge_id"; 
				
	public static String INSERT_CUST_RATE_REQ_PORTPAIR =" insert into " + " CUST_RATE_REQ_port_pair(qpp_id,QUOTATION_NO," + " transshipment_flag,pol,pod,pot,sector,freight_status,"
					+ " valid_from,valid_till,shipper_id,terms_of_shipment,payment_center,remarks,status,phc_payer,pot_2,pot_3,pot_4,auto_approve,lumpsum_qty1,lumpsum_qty2,lumpsum_qty3,lumpsum_rate1,lumpsum_rate2,lumpsum_rate3,cust_pricing_remarks) values	(?,?,?,?,?,?,?,?,"
					+ " to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
	
  public static String DELETE_CHARGES = " delete from CUST_RATE_REQ_CHARGES  " + " where (quotation_no,qpp_id) in (select quotation_no,qpp_id from CUST_RATE_REQ_PORT_PAIR where QUOTATION_NO=?  )";// and  status='WAITING'
	
  public static String DELETE_TOTAL_CHARGES = " delete from CUST_RATE_REQ_TOTAL_CHARGES   " + " where (quotation_no,qpp_id) in (select quotation_no,qpp_id from CUST_RATE_REQ_PORT_PAIR where QUOTATION_NO=?   )";//and  status='WAITING'
  
  public static String DELETE_PORT_PAIR = " delete from CUST_RATE_REQ_port_pair   " + " where (quotation_no,qpp_id) in (select quotation_no,qpp_id from CUST_RATE_REQ_PORT_PAIR where QUOTATION_NO=?  )";//and  status='WAITING' 
  
  
  public static String DELETE_SERVICE = " delete from CRR_service   " + " where (quotation_no,qpp_id) in (select quotation_no,qpp_id from CUST_RATE_REQ_PORT_PAIR where QUOTATION_NO=?   )";//and  status='WAITING'
	
	public static String GET_CUSTOMER_RATE_REQ="select a.container_type,a.container_type_billing,m.mlo_short_name as slotname,a.sub_slot, a.crr_teus,a.call_in_rate,a.is_prmoc,  a.RATE,coalesce(GET_EMPNAME(a.CREATED_BY),'') CREATED_BY ,coalesce(to_char(a.CREATED_DT,'dd/MM/yyyy'),'') CREATED_DT, "
			+ "			coalesce(GET_EMPNAME(a.MODIFIED_BY),'') MODIFIED_BY,coalesce(to_char(a.MODIFIED_DT,'dd/MM/yyyy'),'') MODIFIED_DT, "
			+ "			to_char(a.quotation_dt,'dd/mm/yyyy') quotation_dt,created_quot_no,(case WHEN  strpos(substr(a.remarks, 1),'<>') =0 or "
			+ "			 a.remarks is null THEN '' ELSE substr(a.remarks,strpos(substr(a.remarks, 1),'<>') ) END) updation_history, "
			+ "			 coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(a.remarks, 1),'<>') =0 THEN length(coalesce(a.remarks,''))+1 ELSE "
			+ "			 strpos(substr(a.remarks, 1),'<>')-1 END)),'')	remarks,c.mlo_name,c.mlo_code,e.payer_code ,c.mlo_ADDRESS || ',' || c.mlo_ADDRESS1 as mloaddress,  d.currency_code,d.currency_name,e.payer_name payer, "
			+ "			 e.payer_ADDRESS || ',' || e.payer_ADDRESS1 as payeraddress,quotation_type,Vessel,voyage,a.APPROVED_BY,phc_payer,phc.payer_short_name phcpayername,EMAIL_ID,t_s_jal_actc,to_char(a.customer_approve_date,'dd/mm/yyyy') as customerapprovedate,coalesce(a.crr_proj_volume,'0') as crr_proj_volume from CUST_RATE_REQ a "
			+ "			 left join mlo_master c on a.mlo_id=c.mlo_code left join mlo_master m on a.sub_slot = m.mlo_code left join payer_master e on a.shipper_id=e.payer_code   left join payer_master phc on a.phc_payer=phc.payer_code "
			+ "			  left join currency_master d on a.currency=d.currency_code  where  a.QUOTATION_NO=?";
	
	public static String GET_CUST_RATE_REQ_PORT_PAIR= "select  a.cust_pricing_remarks, a.lumpsum_qty1,a.lumpsum_qty2,a.lumpsum_qty3,a.lumpsum_rate1,a.lumpsum_rate2,a.lumpsum_rate3,a.qpp_id, a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, "
			+ "			to_char(a.valid_till,'dd/mm/yyyy') validtill, a.pol as loading,   a.pod as departure,active,pot_2,pot_3,pot_4, "
			+ "			a.pot as transhipment,terms_of_shipment,status,a.pot,created_quot_no  from   CUST_RATE_REQ_port_pair a where  a.QUOTATION_NO = ?     order by a.qpp_id";
	
	public static String GET_CHARGES_SUR="select * from (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ "			 from cust_rate_req_charges qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-LOADING' "
			+ "			 and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) T	 UNION ALL "
			+ "			 select * from (select  QUOTATION_NO,QPP_ID, "
			+ "			  sur_name ,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ "			  from cust_rate_req_charges qc "
			+ "			 , surcharge_master sm  WHERE QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and  qc.SURCHARGE_ID=sm.SUR_CODE) F "
			+ "			 UNION ALL select * from  (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ "			 from cust_rate_req_charges qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-DISCHARGE' "
			+ "			 and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) S";
	
	public static String GET_CHARGES_FICY = " select * from  (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ " from cust_rate_req_charges qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-DISCHARGE' "
			+ " and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) F UNION ALL "
			+ " select * from (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ " from cust_rate_req_charges qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-LOADING' "
			+ " and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) S	 UNION ALL  "
			+ " select * from (select  QUOTATION_NO,QPP_ID, "
			+ "  sur_name ,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ "  from cust_rate_req_charges qc  "
			+ " , surcharge_master sm  WHERE QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and  qc.SURCHARGE_ID=sm.SUR_CODE) T ";
	
	public static String GET_TOTAL_CHARGES = "  select  QUOTATION_NO,QPP_ID,SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,NIL_VAL from "
			+ " CUST_RATE_REQ_TOTAL_CHARGES qc , surcharge_master sm WHERE QUOTATION_NO=?   and qc.SURCHARGE_ID  =sm.SUR_CODE and QPP_ID=?   ";

	
	public static String INSERT_SERVICE = " insert into CRR_service (QUOTATION_NO,QPP_ID, service,trans_id) values (?,?,?,?) ";
	
	public static String GetServiceQuotation="select * from CRR_service where QUOTATION_NO=? and qpp_id=? ";


	public static String deleteQuotation = "update CUST_RATE_REQ set active='N' ,modified_by=?,modified_dt=now()" + " where QUOTATION_NO = ? ";
	
	
	public static String GET_TRANS_THC_DATA="with ex as "
			+ "( "
			+ "Select value,exchange_rate_table.currency from exchange_rate_table inner join ( "
			+ " select max(ex_date) ex_date,currency from  exchange_rate_table group by currency) e "
			+ "on e.ex_date=exchange_rate_table.ex_date   and  e.currency=exchange_rate_table.currency "
			+ "),ac as "
			+ "( "
			+ "select account_head,m20,m40,m45,d20,d40,d45, "
			+ "(case when exchange_rate_table.value is null or exchange_rate_table.value='' or value='0' then (select value from ex where trim(ex.currency)=trim(ts_thc_account_head.currency) limit 1)  else value end)::numeric as value  from ts_thc_account_head "
			+ "left join exchange_rate_table on trim(ts_thc_account_head.currency)=trim(exchange_rate_table.currency)  and  ex_date =current_date "
			+ "),r as "
			+ "( "
			+ "select account_head,round((m20/(value*2)),2) as m20,round((m40/(value*2)),2) as m40,round((m45/(value*2)),2) as m45, "
			+ "round((d20/(value*2)),2) as d20,round((d40/(value*2)),2) as d40,round((d45/(value*2)),2) as d45 from ac "
			+ ")select * from r";


	public static String SIN_PORTS="select port as id  from sin_ts_thc_ports";
	
	public static String QUOTATION_PORTS = "select quotation_no,qpp_id,case when pot is not null and pot_2 is not null and pot_3 is not null and pot_4 is not null and "
			+ " pot <>'' and pot_2 <>'' and pot_3 <>'' and pot_4 <>'' then pol||'-'||pot||','||pot||'-'||pot_2||','||pot_2||'-'||pot_3||','||pot_3||'-'||pot_4||','||pot_4||'-'||pod "
			+ "when pot is not null and pot_2 is not null and pot_3 is not null  and "
			+ " pot <>'' and pot_2 <>'' and pot_3 <>''  then  pol||'-'||pot||','||pot||'-'||pot_2||','||pot_2||'-'||pot_3||','||pot_3||'-'||pod "
			+ " when pot is not null and pot_2 is not null and "
			+ " pot <>'' and pot_2 <>''   then  pol||'-'||pot||','||pot||'-'||pot_2||','||pot_2||'-'||pod "
			+ " when pot is not null   and "
			+ " pot <>''   then   pol||'-'||pot||','||pot||'-'||pod "
			+ " else  pol ||'-'||pod end ports "
			+" ,case when pot is not null and pot_2 is not null and pot_3 is not null and pot_4 is not null and "
					+ " pot <>'' and pot_2 <>'' and pot_3 <>'' and pot_4 <>'' then pol||'-'||pot||'-'||pot_2||'-'||pot_3||'-'||pot_4||'-'||pod "
					+ "when pot is not null and pot_2 is not null and pot_3 is not null  and "
					+ " pot <>'' and pot_2 <>'' and pot_3 <>''  then  pol||'-'||pot||'-'||pot_2||'-'||pot_3||'-'||pod "
					+ " when pot is not null and pot_2 is not null and "
					+ " pot <>'' and pot_2 <>''   then  pol||'-'||pot||'-'||pot_2||'-'||pod "
					+ " when pot is not null   and "
					+ " pot <>''   then   pol||'-'||pot||'-'||pod "
					+ " else  pol||'-'||pod end ports_rotation "
			+ " from cust_rate_req_port_pair  where quotation_no =? ";
	public static String UPDATE_REMARKS="update cust_rate_req set remarks=? where quotation_no=? ";
	
	public static String GETPAYEREIST="Select count(*) from cust_rate_req where (shipper_id is null or shipper_id='') and quotation_no=?";
	
	public static String UPDATE_CRR_NIL_VALUE ="select  update_crr_NIL(?,?)";
	
	public static String GET_CUSTOMER_RATE_REQ_FOR_QUOTE = "select a.container_type,a.container_type_billing,m.mlo_short_name as slotname,a.sub_slot, a.quot_teus as crr_teus,'' as call_in_rate,a.is_prmoc,  a.RATE,coalesce(GET_EMPNAME(a.CREATED_BY),'') CREATED_BY ,coalesce(to_char(a.CREATED_DT,'dd/MM/yyyy'),'') CREATED_DT, coalesce(GET_EMPNAME(a.MODIFIED_BY),'') MODIFIED_BY,coalesce(to_char(a.MODIFIED_DT,'dd/MM/yyyy'),'') MODIFIED_DT, to_char(a.quotation_dt,'dd/mm/yyyy') quotation_dt,'' as created_quot_no,(case WHEN  strpos(substr(a.remarks, 1),'<>') =0 or a.remarks is null THEN '' ELSE substr(a.remarks,strpos(substr(a.remarks, 1),'<>') ) END) updation_history, coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(a.remarks, 1),'<>') =0 THEN length(coalesce(a.remarks,''))+1 ELSE strpos(substr(a.remarks, 1),'<>')-1 END)),'')	remarks,c.mlo_name,c.mlo_code,e.payer_code ,c.mlo_ADDRESS || ',' || c.mlo_ADDRESS1 as mloaddress,  d.currency_code,d.currency_name,e.payer_name payer, e.payer_ADDRESS || ',' || e.payer_ADDRESS1 as payeraddress,quotation_type,Vessel,voyage,a.APPROVED_BY,phc_payer,phc.payer_short_name phcpayername, '' as EMAIL_ID,t_s_jal_act as t_s_jal_actc,to_char(a.customer_approve_date,'dd/mm/yyyy') as customerapprovedate,coalesce(a.quot_proj_volume,'0') as crr_proj_volume "
			+ "from quotation a "
			+ "left join mlo_master c on a.mlo_id=c.mlo_code "
			+ "left join mlo_master m on a.sub_slot = m.mlo_code "
			+ "left join payer_master e on a.shipper_id=e.payer_code "
			+ "left join payer_master phc on a.phc_payer=phc.payer_code "
			+ "left join currency_master d on a.currency=d.currency_code "
			+ "where  a.QUOTATION_NO=?";
	
	
	public static String GET_CUST_RATE_REQ_PORT_PAIR_FOR_QUOTE = "select qpp.pricing_remarks as cust_pricing_remarks, qpp.lumpsum_qty1,qpp.lumpsum_qty2,qpp.lumpsum_qty3,qpp.lumpsum_rate1,qpp.lumpsum_rate2,qpp.lumpsum_rate3,qpp.qpp_id, qpp.pod,qpp.pol,to_char(qpp.valid_from,'dd/mm/yyyy') validfrom, to_char(qpp.valid_till,'dd/mm/yyyy') validtill, qpp.pol as loading, qpp.pod as departure,active,pot_2,pot_3,pot_4,qpp.pot as transhipment,terms_of_shipment,qpp.active as status,qpp.pot,'' as created_quot_no from quotation_port_pair qpp where qpp.QUOTATION_NO =?  order by qpp.qpp_id";
	
	
	public static String GetServiceQuotation_FOR_QUOTE = "select * from quotation_service qs where qs.QUOTATION_NO=? and qpp_id=?";
	
	public static String GET_CHARGES_SUR_FOR_QUOTE = "select * from (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL from quotation_container_charges qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-LOADING' and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) T	 UNION ALL select * from (select  QUOTATION_NO,QPP_ID, sur_name ,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL from quotation_container_charges qc, surcharge_master sm  WHERE QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and  qc.SURCHARGE_ID=sm.SUR_CODE) F UNION ALL select * from  (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL from quotation_container_charges qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-DISCHARGE' and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) S;";

	public static String GET_CHARGES_FICY_FOR_QUOTE = "select * from  (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ "			 from quotation_container_charges qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-DISCHARGE' "
			+ "			 and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) F UNION ALL"
			+ "			 select * from (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ "			 from quotation_container_charges qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-LOADING' "
			+ "			 and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) S	 UNION ALL  "
			+ "			 select * from (select  QUOTATION_NO,QPP_ID, "
			+ "			  sur_name ,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ "			  from quotation_container_charges qc  "
			+ "			 , surcharge_master sm  WHERE QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and  qc.SURCHARGE_ID=sm.SUR_CODE) T ";
	
	public static String GET_TOTAL_CHARGES_FOR_QUOTE = "select  QUOTATION_NO,QPP_ID,SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,NIL_VAL from TRANS_QUOT_CONTAINER_CHARGES  qc , surcharge_master sm WHERE QUOTATION_NO=? and qc.SURCHARGE_ID  =sm.SUR_CODE and QPP_ID=?";
	
	public static final String UPDATE_REF_CONVERTED_QUOTE = "update cust_rate_req set ref_converted_quote = ? where quotation_no = ?";

}
