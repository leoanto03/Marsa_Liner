package com.feedertech.salesmktg.pricing.customerRateRequest;

public class CustomerRateReqQueryUtil {

//	public static String GET_CUSTOMER_RATE_REQ_LIST = "select * from (select "
//			+ " distinct a.ACTIVE as active,qpp.sector,get_company_master_location(sec_company_code) sectorcompany,case when qpp.CREATED_QUOT_NO is null or qpp.CREATED_QUOT_NO ='' then '' else (select case when quotation_port_pair.active='Y' then 'Valid' else 'Invalid' end from quotation,quotation_port_pair  where"
//			+ "  quotation.quotation_no=quotation_port_pair.quotation_no and  quotation_port_pair.quotation_no=qpp.CREATED_QUOT_NO and quotation_port_pair.pol=qpp.pol and quotation_port_pair.pod=qpp.pod and quotation_port_pair.sector=qpp.sector and  quotation_port_pair.terms_of_shipment=qpp.terms_of_shipment limit 1) end validQuot,  qpp.auto_approve autoapprove,a.quotation_no quotationNo, to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,qpp.pol,qpp.pod,"
//			+ " b.mlo_name mloName,case when ? in ('E151','E268','E458','E459','E461','E640','E224','E111','E478','M001','E527','E276','E557','E640','E464','E749','E692','E760','E792','E736','E807','E812','E825','E883','E894','E895','E907','E931') then true else false end tradeteam,a.created_by createdby , a.created_dt createDate,substr(a.remarks,0,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 THEN length(a.remarks) ELSE strpos(substr(coalesce(a.remarks,''), 1),'<>')-1 END)+1) remarks, TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY')  validFrom,\r\n" + 
//			"    TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill, case when qpp.CREATED_QUOT_NO is null or qpp.CREATED_QUOT_NO='' then 'WAITING' else qpp.STATUS end reqStatus,a.EMAIL_ID custEmailId,qpp.CREATED_QUOT_NO custQuotation,get_empname(accept_or_reject) acceptreject "
//			+ " from CUST_RATE_REQ a"
//			+ " inner join mlo_master b on mlo_id = mlo_code "
//			+ " inner join  CUST_RATE_REQ_PORT_PAIR QPP on a.QUOTATION_NO=QPP.QUOTATION_NO "
//			+ "  left join sector_master on sector_master.sector_code=QPP.SECTOR "
//			+ " where a.quotation_no like 'RR%' and a.quotation_no not like 'RRT%' and"
//			+ " a.active='Y' and qpp.STATUS not like 'REJECTED'    ";

	public static String GET_CUSTOMER_RATE_REQ_LIST = "select * from ( select  a.ACTIVE as active,qpp.sector,get_company_master_location(sec_company_code) sectorcompany,case when qpp.CREATED_QUOT_NO is null or qpp.CREATED_QUOT_NO ='' then '' else case when qq.validQuott='Y' then 'Valid' else 'Invalid'end end validQuot,  qpp.auto_approve autoapprove,a.quotation_no quotationNo,a.quotation_type as quotationType,QPP.terms_of_shipment as termsofshipment,coalesce(null_or_empty(a.container_type,'-'),'-') as containerType, to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,qpp.pol,qpp.pod, b.mlo_name mloName,b.mlo_category as mloCategory,get_payer_shortname(null_or_empty(qpp.shipper_id ,a.shipper_id)) payerName,case when ? in ('E151','E268','E458','E459','E461','E640','E1447','E224','E111','E478','M001','E527','E276','E557','E640','E464','E749','E692','E760','E792','E736','E807','E812','E825','E883','E894','E895','E907','E931','E1026','E990','E1081','E1083','E1086','E1093','E1098','E1099','E1431','E1138','E1139','E1156','E1196','E1197','E1227','E1230','E1276','E1299','E1313','E1339','E1434','E1342','E1358','E1373','E1382','E1384','E1405','E1459','M011','M012','M019') then true else false end tradeteam,a.created_by createdby , a.created_dt createDate,substr(a.remarks,0,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 THEN length(a.remarks) ELSE strpos(substr(coalesce(a.remarks,''), 1),'<>')-1 END)+1) remarks, TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY')  validFrom,"
			+ "			    TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill, case when qpp.CREATED_QUOT_NO is null or qpp.CREATED_QUOT_NO='' then 'WAITING' else qpp.STATUS end reqStatus,a.EMAIL_ID custEmailId,qpp.CREATED_QUOT_NO custQuotation,get_empname(accept_or_reject) acceptreject,case when qfcount>0 then 'Y' else 'N' end attachedfile,null_or_empty(a.tendor_share,'0') as tendershare,a.vessel,a.voyage "
			+ "			    from CUST_RATE_REQ a "
			+ "			   inner join mlo_master b on mlo_id = mlo_code "
			+ "			   inner join  CUST_RATE_REQ_PORT_PAIR QPP on a.QUOTATION_NO=QPP.QUOTATION_NO "
			+ "			   left join sector_master on sector_master.sector_code=QPP.SECTOR  "
			+ "			   left join (select quotation.quotation_no,quotation_port_pair.pol,quotation_port_pair.pod,quotation_port_pair.sector,quotation_port_pair.terms_of_shipment,quotation_port_pair.active as validQuott from quotation inner join quotation_port_pair  on quotation.quotation_no=quotation_port_pair.quotation_no) qq on qq.quotation_no=qpp.CREATED_QUOT_NO and qq.pol=qpp.pol and qq.pod=qpp.pod and qq.sector=qpp.sector and  qq.terms_of_shipment=qpp.terms_of_shipment  "
			+ "			   left join quotation qs on qs.old_quotation_no=a.quotation_no  "
			+ "			   left join (select count(*) qfcount,quotation_no from quotation_files group by quotation_no) qf on qf.quotation_no=a.quotation_no  "
			+ "			   where a.quotation_no like 'RR%' and a.quotation_no not like 'RRT%' and a.active='Y' and qpp.STATUS not like 'REJECTED'";
	
	public static String GET_QUOTATION = "select distinct quotationNo from ( "
			+ " select  a.quotation_no quotationNo,a.created_dt,sector,a.pol,a.pod  from CUST_RATE_REQ a,"
			+ "(select distinct quotation_no,sector,pol,pod from CUST_RATE_REQ_port_pair) QPP  where a.QUOTATION_NO=QPP.QUOTATION_NO   ";// a.quotation_no
	
	public static String insertQuotationChargesQuery_New = " insert into CUST_RATE_REQ_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,TRANS_PORT_ID,NIL_VAL) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String GET_CUST_RATE_REQ_ID = " select 'RR' || nextval('cust_rate_req_seq') Quotation";
	 //"SELECT CASE WHEN MAX(Quotation_no) IS NULL THEN 'RR1001'  ELSE  'RR' ||    (max(to_number(substr(quotation_no,3),'999999999999'))+1) END As Quotation FROM CUST_RATE_REQ  where quotation_no like 'RR%' and quotation_no not like 'RRT%'";
	
	public static String INSERT_CUST_RATE_REQ = "insert into CUST_RATE_REQ(quotation_no,quotation_dt,mlo_id,remarks,currency,rate,created_by,created_dt,active,Vessel,voyage,quotation_type,EMAIL_ID,STATUS,tendor_share,container_type,container_type_billing,crr_teus,sub_slot,crr_wo_no,crr_proj_volume,mode_of_crr )"
			+ " values(?,to_date(?,'dd-mm-yy'),?,?,?,?,?, now(),?,?,?,?,?,'WAITING',?,?,?,?,?,?,?,?) ";

	public static String INSERT_CUST_RATE_REQ_PORTPAIR =

	" insert into " + " CUST_RATE_REQ_port_pair(qpp_id,QUOTATION_NO," + " transshipment_flag,pol,pod,pot,sector,freight_status,"
			+ " valid_from,valid_till,shipper_id,terms_of_shipment,payment_center,remarks,status,phc_payer,thc_qahmd_payer,thc_uqr_payer,thc_jea_payer,auto_approve,lumpsum_qty1,lumpsum_qty2,lumpsum_qty3,lumpsum_rate1,lumpsum_rate2,lumpsum_rate3,active,is_trans,cust_pricing_remarks,ipa_payer) values	(?,?,?,?,?,?,?,?,"
			+ " to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Y',?,?,?)  ";

	public static String GET_CONTAINER_TYPES = " select container_type_id,"
			+ " container_type from container_type where container_type in('M20','M40','M45','D20','D40','D45') order by container_type_id ";

	public static String GET_SURCHARGE_CODE = "select sur_code from surcharge_master where sur_name=upper(?)";

	public static String INSERT_CUST_RATE_REQ_CHARGES = " insert into CUST_RATE_REQ_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " CONTAINER_TYPE_ID,SURCHARGE_ID,RATE) values (?,?,?,?,?) ";

	public static String GET_CUST_RATE_REQ_HEADER = "select a.container_type,a.container_type_billing,m.mlo_short_name as slotname,a.sub_slot ,a.crr_teus,a.tendor_share,a.EMAIL_ID,a.RATE,quotation_type,coalesce(GET_EMPNAME(a.CREATED_BY),'') CREATED_BY ,coalesce(to_char(a.CREATED_DT,'dd/MM/yyyy'),'') CREATED_DT,coalesce(GET_EMPNAME(a.MODIFIED_BY),'') MODIFIED_BY,coalesce(to_char(a.MODIFIED_DT,'dd/MM/yyyy'),'') MODIFIED_DT,"
			+ "to_char(a.quotation_dt,'dd/mm/yyyy') quotation_dt,"
			+ "a.remarks,c.mlo_short_name,c.mlo_code,c.mlo_name,c.mlo_ADDRESS || ',' || c.mlo_ADDRESS1 as mloaddress,to_char(a.customer_approve_date,'DD/MM/YYYY') as customerapprovedate,"
			+ "d.currency_code,d.currency_name,'' as payer,quotation_type,Vessel,voyage,vm.vessel_name,c.MLO_CREDIT_LIMIT,a.APPROVED_BY, a.crr_wo_no as woNo,coalesce(a.crr_proj_volume,'0') as crr_proj_volume from CUST_RATE_REQ a "
			+ " left join mlo_master c  on a.mlo_id=c.mlo_code left join mlo_master m on a.sub_slot = m.mlo_code left join currency_master d on a.currency=d.currency_code left join vessel_master vm on vm.vessel_code =a.vessel"
			+ " where  a.QUOTATION_NO = ?";

/*	public static String GET_CUST_RATE_REQ_PORT_PAIR = " select a.cust_pricing_remarks,a.phc_payer,coalesce(is_trans,'N') is_trans,pm.payer_short_name phcname,a.lumpsum_qty1,a.lumpsum_qty2,a.lumpsum_qty3,a.lumpsum_rate1,a.lumpsum_rate2,a.lumpsum_rate3,a.qpp_id, a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, "
			+ "to_char(a.valid_till,'dd/mm/yyyy') validtill,"
			+ "a.pol as loading,a.status    reqStatus, "
			+ " a.pod as departure,TERMS_OF_SHIPMENT,sector,sm.sector_name,active,a.phc_payer,"
			+ "a.pot as transhipment,m.payer_short_name as payer,m.payer_name as payername,a.shipper_id,a.created_quot_no,"
			+ "coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(a.remarks, 1),'<>')=0 THEN length(coalesce(a.remarks,'')) ELSE strpos(substr(a.remarks, 1),'<>')-1 END)+1),'') remarks,(case WHEN strpos(substr(a.remarks, 1),'<>')=0 or a.remarks is null THEN '' ELSE substr(a.remarks,strpos(substr(a.remarks, 1),'<>')) END) updation_history, a.payment_center,com.PAYMENT_COUNTRY as location,m.payer_ADDRESS || ',' || m.payer_ADDRESS1 as payeraddress,a.SLOTLOSS from "
			+ " CUST_RATE_REQ_PORT_PAIR a  "
			+ " left join sector_master sm  on a.SECTOR = sm.SECTOR_CODE left join payer_master m  on shipper_id=m.payer_code"
			+" left join payer_master pm  on phc_payer=pm.payer_code"
			+ " left join payment_master com on com.payment_CODE=m.payment_center_country where " + " a.QUOTATION_NO = ?    " + " order by a.qpp_id";
*/
	
	public static String GET_CUST_RATE_REQ_PORT_PAIR = "select a.cust_pricing_remarks,a.phc_payer,coalesce(is_trans,'N') is_trans,pm.payer_short_name phcname,pm1.payer_short_name as thcqahmdpayerName,pm2.payer_short_name as thcuqrpayerName,pm3.payer_short_name as thcjeapayerName,a.lumpsum_qty1,a.lumpsum_qty2,a.lumpsum_qty3,a.lumpsum_rate1,a.lumpsum_rate2,a.lumpsum_rate3,a.qpp_id, a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, "
			+ "to_char(a.valid_till,'dd/mm/yyyy') validtill, "
			+ "a.pol as loading,a.status    reqStatus, "
			+ "a.pod as departure,TERMS_OF_SHIPMENT,sector,sm.sector_name,active,a.phc_payer,a.thc_qahmd_payer, a.thc_uqr_payer,a.thc_jea_payer,a.ipa_payer,get_payer_shortname(a.ipa_payer) ipa_payer_name, "
			+ "a.pot as transhipment,m.payer_short_name as payer,m.payer_name as payername,a.shipper_id,a.created_quot_no, "
			+ "coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(a.remarks, 1),'<>')=0 THEN length(coalesce(a.remarks,'')) ELSE strpos(substr(a.remarks, 1),'<>')-1 END)+1),'') remarks,(case WHEN strpos(substr(a.remarks, 1),'<>')=0 or a.remarks is null THEN '' ELSE substr(a.remarks,strpos(substr(a.remarks, 1),'<>')) END) updation_history, a.payment_center,com.PAYMENT_COUNTRY as location,m.payer_ADDRESS || ',' || m.payer_ADDRESS1 as payeraddress,a.SLOTLOSS from "
			+ "CUST_RATE_REQ_PORT_PAIR a "
			+ "left join sector_master sm  on a.SECTOR = sm.SECTOR_CODE left join payer_master m  on shipper_id=m.payer_code "
			+ "left join payer_master pm  on phc_payer=pm.payer_code "
			+ "left join payer_master pm1  on thc_qahmd_payer=pm1.payer_code "
			+ "left join payer_master pm2  on thc_uqr_payer=pm2.payer_code "
			+ "left join payer_master pm3  on thc_jea_payer=pm3.payer_code "
			+ "left join payment_master com on com.payment_CODE=m.payment_center_country where   a.QUOTATION_NO = ?     order by a.qpp_id";
	
	public static String GET_SURCHARGE = " select sur_code,sur_name " + " from surcharge_master  order by TRID ";

	public static String GET_CUST_RATE_REQ_CHARGES = "  select chargekey,sum(value) value from (select qc.QPP_ID || '$$' ||sm.sur_name || '$$' || "
			+ " ct.CONTAINER_TYPE_ID as chargekey,coalesce(qc.rate,0) value" + " from CUST_RATE_REQ_CHARGES qc, container_type ct, "
			+ " surcharge_master sm WHERE QUOTATION_NO=? " + " and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID"
			+ " =sm.SUR_CODE) a group by chargekey";

	public static String DELETE_CHARGES = " delete from CUST_RATE_REQ_CHARGES  " + " where (quotation_no,qpp_id) in (select quotation_no,qpp_id from CUST_RATE_REQ_PORT_PAIR where QUOTATION_NO=?  and  status='WAITING' )";

	public static String DELETE_PORTPAIR = " delete from CUST_RATE_REQ_PORT_PAIR where QUOTATION_NO = ? and status='WAITING' "; 

	public static String DELETE_CUST_RATE_REQ = "update   CUST_RATE_REQ set active='N' ,modified_by=?,modified_dt=now() where QUOTATION_NO = ? ";
	
	

	public static String GET_DEFAULT_SURCHARGE = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='Y' order by TRID ";

	public static String GET_NOT_DEFAULT_SURCHARGE = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='N' order by TRID ";

	public static String GET_EXIST_SURCHARGE = "select count(*) "
			+ "  from (select sur_code,sur_name "
			+ "   from CUST_RATE_REQ_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and sur_code=? and  qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE  and DEFAULT_VALUE='N' ) a ";

	public static String MODIFY_CUST_RATE_REQ_CHARGES = "select chargekey, value from (select qc.QPP_ID || '$$' || sm.sur_name || '$$' ||  ct.CONTAINER_TYPE_ID  as chargekey,coalesce(qc.rate,0) value from CUST_RATE_REQ_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE) a ";

	public static String UPDATE_CUST_RATE_REQ = "update CUST_RATE_REQ set quotation_dt=to_date(?,'dd-mm-yy'),mlo_id=?, "
			+ "  remarks=?, modified_by=?,modified_dt=now(),active=?,"
			+ "shipper_id=?,STATUS='WAITING',EMAIL_ID=?,quotation_type=?,vessel=?,voyage=?,tendor_share=?,container_type=?,container_type_billing=?,crr_teus=?,sub_slot=?,currency=?,crr_wo_no=?,customer_approve_date=to_date(?,'dd-mm-yy'),crr_proj_volume=? where quotation_no=?";

	public static String UPDATE_CUST_RESPONSE = "update CUST_RATE_REQ set STATUS= ? where quotation_no=?  ";
	
	public static String UPDATE_CUST_PORT_PAIR_RESPONSE = "update CUST_RATE_REQ_port_pair set STATUS= ?,accept_or_reject=? where quotation_no=? and qpp_id=? and STATUS='WAITING'  and (CREATED_QUOT_NO is null or CREATED_QUOT_NO ='')";
	
	public static String UPDATE_CUST_ALL_PORT_PAIR_RESPONSE = "update CUST_RATE_REQ_port_pair set STATUS= ?  where quotation_no=? and STATUS='WAITING' and (CREATED_QUOT_NO is null or CREATED_QUOT_NO ='')";

	public static String UPDATE_CUST_QUOT_DETAIL = "update CUST_RATE_REQ set STATUS= 'QUOTED',CREATED_QUOT_NO = ? where quotation_no=?";

	public static String GET_CUST_SURCHARGE = " select distinct SURCHARGE_ID,sur_name from CUST_RATE_REQ_CHARGES, "
			+ " surcharge_master where QUOTATION_NO= ? and sur_code=surcharge_id order by SURCHARGE_ID ";

	public static String GET_CHARGES_SUR = "  select QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45, NIL_VAL from (select  QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,NIL_VAL" + " from CUST_RATE_REQ_CHARGES qc ,"
			+ " surcharge_master sm WHERE QUOTATION_NO=?  and QPP_ID=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE order by sm.trid) a ";
 

	public static String getSurcharge_Defalut = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='Y' order by TRID ";

	public static String UPDATE_QUOTATION = "update CUST_RATE_REQ_port_pair set CREATED_QUOT_NO=?,accept_or_reject=?  where quotation_no=? and status='ACCEPTED' and (CREATED_QUOT_NO is null or CREATED_QUOT_NO ='')";
	
	public static String UPDATE_QUOTATION_PORT = "update CUST_RATE_REQ_port_pair set CREATED_QUOT_NO=?,accept_or_reject=?  where quotation_no=? and qpp_id=? and status='ACCEPTED' and (CREATED_QUOT_NO is null or CREATED_QUOT_NO ='')";
	
	public static String GET_CONTAINER_DATA="select m20,m40,m45,d20,d40,d45 from vw_rate_control where pol=? and pod=? and category in(select mlo_category from mlo_master where mlo_code=?) limit 1";
	
	
	public static String GET_LAST_QUOTATION = "select distinct  a.QUOTATION_NO,a.SURCHARGE_ID,a.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45,a.POL,a.POD,a.MLO_ID,a.QPP_ID  from  "
			+ " ("
			+ " select  Q.QUOTATION_NO,Q.CREATED_DT,QCC.SURCHARGE_ID,s.SUR_NAME,QCC.M20,QCC.M40,QCC.M45,QCC.D20,QCC.D40,QCC.D45,QPP.POL,QPP.POD,Q.MLO_ID,QPP.QPP_ID from"
			+ " CUST_RATE_REQ_CHARGES  QCC ,CUST_RATE_REQ_port_pair QPP,CUST_RATE_REQ Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and q.active='Y' ) a"
			+ " Inner join "
			+ " ("
			+ " select Max(Q.QUOTATION_NO) QUOTATION_NO ,QPP.POL,QPP.POD,Q.MLO_ID,Min(QPP.QPP_ID) QPP_ID from"
			+ " CUST_RATE_REQ_CHARGES  QCC ,CUST_RATE_REQ_port_pair QPP,CUST_RATE_REQ Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and q.active='Y' group by QPP.POL,QPP.POD,Q.MLO_ID"
			+ " ) b on a.QUOTATION_NO=b.QUOTATION_NO and a.POL=b.POL and a.POD=b.POD and a.MLO_ID=b.MLO_ID  and a.QPP_ID=b.QPP_ID";
	
	public static String GET_LAST_QUOTATION_EDIT = "select distinct  a.QUOTATION_NO,a.SURCHARGE_ID,a.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45,a.POL,a.POD,a.MLO_ID,a.QPP_ID  from  "
			+ " ("
			+ " select  Q.QUOTATION_NO,Q.CREATED_DT,QCC.SURCHARGE_ID,s.SUR_NAME,QCC.M20,QCC.M40,QCC.M45,QCC.D20,QCC.D40,QCC.D45,QPP.POL,QPP.POD,Q.MLO_ID,QPP.QPP_ID from"
			+ " CUST_RATE_REQ_CHARGES  QCC ,CUST_RATE_REQ_port_pair QPP,CUST_RATE_REQ Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and q.active='Y' ) a"
			+ " Inner join "
			+ " ("
			+ " select Max(Q.QUOTATION_NO) QUOTATION_NO ,QPP.POL,QPP.POD,Q.MLO_ID,Min(QPP.QPP_ID) QPP_ID from"
			+ " CUST_RATE_REQ_CHARGES  QCC ,CUST_RATE_REQ_port_pair QPP,CUST_RATE_REQ Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and q.active='Y' and Q.QUOTATION_NO <>? group by QPP.POL,QPP.POD,Q.MLO_ID"
			+ " ) b on a.QUOTATION_NO=b.QUOTATION_NO and a.POL=b.POL and a.POD=b.POD and a.MLO_ID=b.MLO_ID  and a.QPP_ID=b.QPP_ID";
	
	public static String INSERT_MAIL_LOG="	insert into schedule_mail_log (mail_subject,email_from,email_to,is_to_do,mail_sent_date) values (?,?,?,?,now())";
	
	
	public static String GET_PAYER_POL_POD_CUST = "select distinct payer_code,payer_short_name,payer_name,PAYMENT_COUNTRY as payment_center,payer_master.payer_ADDRESS || ',' || payer_master.payer_ADDRESS1 as payeraddress  from mlo_master_dtl"
			+ " left join payer_master on payer_master.payer_code=mlo_master_dtl.payer_id  "
			+ " left join payment_master on  payer_master.payment_center_country =payment_CODE "

			+ "   where " + "	 payer_master.payer_active='Y' and   mlo_master_dtl.mlo_code=? and payer_code is not null ";
	
	
	
	public static String EXCEL_DATA="SELECT *, to_date(to_char(valid_from,'dd/mm/yyyy'),'dd/mm/yyyy') validfrom, to_date(to_char(valid_till,'dd/mm/yyyy'),'dd/mm/yyyy') validtill"+
  " FROM vw_cust_rate_req where quotation_no  is not null   " ;
	
	public static String UPDATE_PREVIOUS_QUOTATION="update quotation_port_pair set  active='N',override_quotation=?,remarks=CONCAT(remarks,?)  "
			+ "  where (quotation_no,qpp_id) in ( "
			+ " select  quotation_port_pair.quotation_no  as quotation_no, quotation_port_pair.qpp_id  as qpp_id from quotation,quotation_port_pair  where "
			+ "  quotation_port_pair.quotation_no=quotation.quotation_no and quotation_port_pair.active='Y'  "
			+ "  and coalesce(quotation_port_pair.sector,'')=? and quotation_port_pair.pol=? and quotation_port_pair.pod=? and quotation_port_pair.shipper_id=? "
			+ "   and quotation.mlo_id=? and quotation.quotation_type=? and quotation.quotation_no <> ? and (quotation_port_pair.valid_from, quotation_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE) and is_trans=? ";
	
	
	public static String SERVICE_COMPANY=  " SELECT sec_company_code  " + " FROM sector_master where sector_code=?";
	
	public static String serviceIdandName = " SELECT sector_code,sector_name,sec_company_code " + " FROM sector_master order by sector_name" ; // sector_code not in ( 'IFX','CIX') 
	
	public static String GET_COMPANY_SECTOR= "select coalesce(array_to_string(array_agg(distinct sec_company_code), ',') ,'')  sec_company_code from cust_rate_req_port_pair"+ 
												" left join sector_master on sector_code=sector where quotation_no=?";
	
	public static String GET_QUOT_TYPE="select upper(quot_type) id,quot_type as text from quotation_type  ";
	
	public static String SEL_INSERT_CUST_HDR="insert into cust_rate_req(quotation_no, quotation_dt, mlo_id,"+    
			"   created_by, created_dt, "+
		       " active, quotation_type, vessel, voyage,"+ 
		       "      email_id, status, phc_payer) "+
		" SELECT ?, to_date(?,'dd-mm-yyyy'), mlo_id,   "+
				" ?, now(), "+
		        		" 'Y', quotation_type, vessel, voyage,"+ 
		       "      email_id, status, phc_payer"+
		  " FROM cust_rate_req  where quotation_no=?";
	
	public static String SEL_INSERT_CUST_PORT="insert into cust_rate_req_port_pair (qpp_id, quotation_no, transshipment_flag, pol, pod, pot, sector, "+
			" freight_status, valid_from, valid_till, active, slotloss,  "+
			"  terms_of_shipment, remarks,  shipper_id, status, "+
			"   phc_payer, pot_2, pot_3, pot_4, accept_or_reject )"+
" SELECT qpp_id, ?, transshipment_flag, pol, pod, pot, sector, "+
"   freight_status, valid_till+interval '1' day, to_date(?,'dd-mm-yyyy'), active, slotloss,  "+
"  terms_of_shipment, coalesce(substr(coalesce(remarks,''),0,(case WHEN strpos(substr(remarks, 1),'<>')=0 THEN length(coalesce(remarks,'')) ELSE strpos(substr(remarks, 1),'<>')-1 END)+1),''),   shipper_id, status, "+
"   phc_payer, pot_2, pot_3, pot_4, ?       "+
" FROM cust_rate_req_port_pair  where quotation_no=? and created_quot_no is not null and created_quot_no<>''";
	
	public static String SEL_INSERT_CUST_CHARGE="insert into  cust_rate_req_charges(quotation_no, qpp_id, surcharge_id, m20, m40, m45, d20, d40, "+
		  "     d45, r20, r40, oog20, oog40, ri20, ri40, trans_port_id, type_load_dis, "+
		 "      nil_val)"+
		"SELECT ?, qpp_id, surcharge_id, m20, m40, m45, d20, d40,"+ 
		    "   d45, r20, r40, oog20, oog40, ri20, ri40, trans_port_id, type_load_dis,"+ 
		    "   nil_val"+
		  " FROM cust_rate_req_charges where quotation_no=? and  quotation_no in(select quotation_no from cust_rate_req_port_pair where created_quot_no is not null and created_quot_no<>'')";

	
	

	public static String SEL_INSERT_QUOT_HDR="insert into quotation(quotation_no, quotation_dt, mlo_id,"+    
			"  created_by, created_dt, "+
		       " active, quotation_type, vessel, voyage,"+ 
		       "       phc_payer) "+
		" SELECT ?, to_date(?,'dd-mm-yyyy'), mlo_id,   "+
				" ?, now(), "+
		        		" 'Y', quotation_type, vessel, voyage,"+ 
		       "       phc_payer"+
		  " FROM cust_rate_req  where quotation_no=? ";
	
	public static String SEL_INSERT_QUOT_PORT="insert into quotation_port_pair (qpp_id, quotation_no, transshipment_flag, pol, pod, pot, sector, "+
			" freight_status, valid_from, valid_till,  "+
			"  terms_of_shipment, remarks,  shipper_id,   "+
			"   phc_payer, pot_2, pot_3, pot_4 )"+
" SELECT qpp_id, ?, transshipment_flag, pol, pod, pot, sector, "+
"   freight_status, valid_till+interval '1' day,to_date(?,'dd-mm-yyyy'),    "+
"  terms_of_shipment,  coalesce(substr(coalesce(remarks,''),0,(case WHEN strpos(substr(remarks, 1),'<>')=0 THEN length(coalesce(remarks,'')) ELSE strpos(substr(remarks, 1),'<>')-1 END)+1),''),   shipper_id,  "+
"   phc_payer, pot_2, pot_3, pot_4      "+
" FROM cust_rate_req_port_pair  where quotation_no=? and created_quot_no is not null and created_quot_no<>''";
	
	public static String SEL_INSERT_QUOT_CHARGE="insert into  quotation_container_charges(quotation_no, qpp_id, surcharge_id, m20, m40, m45, d20, d40, "+
		  "     d45, r20, r40, oog20, oog40, ri20, ri40, trans_port_id, type_load_dis, "+
		 "      nil_val)"+
		"SELECT ?, qpp_id, surcharge_id, m20, m40, m45, d20, d40,"+ 
		    "   d45, r20, r40, oog20, oog40, ri20, ri40, trans_port_id, type_load_dis,"+ 
		    "   nil_val"+
		  " FROM cust_rate_req_charges where quotation_no=? and  quotation_no in(select quotation_no from cust_rate_req_port_pair where created_quot_no is not null and created_quot_no<>'')";


	public static String GET_PHC_PAYER = "select distinct phc_payer_mlo_mapping.payer_code,payer_short_name,payer_name,PAYMENT_COUNTRY as payment_center,payer_master.payer_ADDRESS || ',' || payer_master.payer_ADDRESS1 as payeraddress  from phc_payer_mlo_mapping"
			+ " left join payer_master on payer_master.payer_code=phc_payer_mlo_mapping.payer_code  "
			+ " left join payment_master on  payer_master.payment_center_country =payment_CODE "

			+ "   where " + "	  payer_master.payer_active='Y' and   phc_payer_mlo_mapping.mlo_code=? and phc_payer_mlo_mapping.payer_code is not null";
	
	public static String CHECK_RATE_REQ_COMPARISION="select count(*) from ( "
			+ "select  mlo_code,pol,pod,rate_control_dtl.rate_ctrl_id ,to_dt,from_dt, "
			+ "sum(case when upper(container_type)='M20' then floor_rate else 0 end) M20, "
			+ "sum(case when upper(container_type)='M40' then floor_rate else 0 end) M40, "
			+ "sum(case when upper(container_type)='M45' then floor_rate else 0 end) M45, "
			+ "sum(case when upper(container_type)='D20' then floor_rate else 0 end) D20, "
			+ "sum(case when upper(container_type)='D40' then floor_rate else 0 end) D40, "
			+ "sum(case when upper(container_type)='D45' then floor_rate else 0 end) D45  from rate_control_dtl,rate_control,mlo_master where "
			+ "rate_control.rate_ctrl_id=rate_control_dtl.rate_ctrl_id and mlo_master.mlo_category =rate_control.category group by  rate_control_dtl.rate_ctrl_id ,to_dt,from_dt,pol,pod,mlo_code) a "
			+ "where (from_dt, to_dt) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE) "
			+ "and (?=0.0 or M20<=?) and (?=0.0 or M40<=?) and (?=0.0 or M45<=?) and (?=0.0 or D20<=?) and (?=0.0 or D40<=?) and (?=0.0 or D45<=?) and pol=? and pod=?";
	
	public static String GETPAYEREIST="Select count(*) from cust_rate_req_port_pair where (shipper_id is null or shipper_id='') and quotation_no=?";
	
	public static String CHECK_QUOTATION_EXISTS="select count(*) from cust_rate_req where quotation_no=?";
	
	public static String UPDATE_REMARKS="update cust_rate_req_port_pair set remarks=? where quotation_no=? and qpp_id=? ";
	
	public static String  get_cust_category ="select count(mlo_category) from mlo_master where mlo_code=? and mlo_category='CAT_C'";
	
	public static String BULK_NEW_CREAT_QUOT=" INSERT INTO cust_rate_req "
			+ " (quotation_no, quotation_dt, mlo_id, shipper_id, payment_terms, payment_mode, remarks, currency, rate, created_by, created_dt, active, oneoff, quotation_type, "
			+ "vessel, voyage, email_id, status, created_quot_no, phc_payer, is_prmoc, tendor_share, container_type, call_in_rate, crr_teus, sub_slot, crr_is_private, "
			+ "t_s_jal_actc, container_type_billing) "
			+ " SELECT ?, quotation_dt, mlo_id, shipper_id, payment_terms, payment_mode, ?, currency, rate, ?, now(), 'Y', oneoff,  quotation_type, vessel, voyage, "
			+ " email_id, status, created_quot_no, phc_payer, is_prmoc, tendor_share, container_type, call_in_rate, crr_teus, sub_slot, crr_is_private, t_s_jal_actc, "
			+ "container_type_billing FROM cust_rate_req  where quotation_no=? ";
	
	public static String BULK_NEW_CREAT_QUOT_PORT_PAIR=" INSERT INTO cust_rate_req_port_pair "
			+ " (qpp_id, quotation_no, transshipment_flag, pol, pod, pot, sector, freight_status, valid_from, valid_till, active, slotloss, terms_of_shipment, remarks, "
			+ " payment_center, shipper_id, status, created_quot_no, phc_payer, pot_2, pot_3, pot_4, accept_or_reject, auto_approve, lumpsum_qty1, lumpsum_qty2, lumpsum_qty3, "
			+ " lumpsum_rate1, lumpsum_rate2, lumpsum_rate3, is_trans, cust_pricing_remarks, thc_qahmd_payer, thc_uqr_payer, thc_jea_payer, ipa_payer) "
			+ " SELECT qpp_id, ?, transshipment_flag, pol, pod, pot, sector, freight_status, to_date(?,'dd-mm-yyyy'), to_date(?,'dd-mm-yyyy'), active, slotloss, "
			+ " terms_of_shipment, coalesce(substr(coalesce(remarks,''),0,(case WHEN strpos(substr(remarks, 1),'<>')=0 THEN length(coalesce(remarks,'')) ELSE "
			+ " strpos(substr(remarks, 1),'<>')-1 END)+1),''), payment_center, shipper_id, status, created_quot_no, phc_payer, pot_2, pot_3, pot_4, accept_or_reject, "
			+ " auto_approve, lumpsum_qty1, lumpsum_qty2, lumpsum_qty3, lumpsum_rate1, lumpsum_rate2, lumpsum_rate3, is_trans, cust_pricing_remarks, thc_qahmd_payer, "
			+ " thc_uqr_payer, thc_jea_payer, ipa_payer  FROM cust_rate_req_port_pair  where quotation_no=? and null_or_empty(created_quot_no)=true ";
	
	public static String BULK_NEW_CREAT_QUOT_CHARGE="insert into  cust_rate_req_charges(quotation_no, qpp_id, surcharge_id, m20, m40, m45, d20, d40, "+
		  "     d45, r20, r40, oog20, oog40, ri20, ri40, trans_port_id, type_load_dis, "+
		 "      nil_val)"+
		"SELECT ?, qpp_id, surcharge_id, m20, m40, m45, d20, d40,"+ 
		    "   d45, r20, r40, oog20, oog40, ri20, ri40, trans_port_id, type_load_dis,"+ 
		    "   nil_val"+
		  " FROM cust_rate_req_charges where quotation_no=? and  quotation_no in(select quotation_no from cust_rate_req_port_pair where null_or_empty(created_quot_no)=true)";


	public static String QUOTATION_VALIDITY_SIN= " select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) customer,CUST_RATE_REQ_PORT_PAIR.quotation_no "
			+ " from CUST_RATE_REQ,CUST_RATE_REQ_PORT_PAIR  where CUST_RATE_REQ_PORT_PAIR.quotation_no=CUST_RATE_REQ.quotation_no and CUST_RATE_REQ_PORT_PAIR.active='Y'  and coalesce(CUST_RATE_REQ_PORT_PAIR.sector,'')=? "
			+ " and CUST_RATE_REQ_PORT_PAIR.pol=? and CUST_RATE_REQ_PORT_PAIR.pod=? and CUST_RATE_REQ_PORT_PAIR.shipper_id=? and CUST_RATE_REQ.mlo_id=? and CUST_RATE_REQ.quotation_type=?  "
			+ " and (CUST_RATE_REQ_PORT_PAIR.valid_from, CUST_RATE_REQ_PORT_PAIR.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and is_trans=? and null_or_empty(all_in_rate,'N')=? ";
	

	public static String BULK_MODIFICATION = "update cust_rate_req_port_pair set valid_till=to_date(?,'dd-mm-yyyy') ,remarks=?  where quotation_no=? and qpp_id=? and valid_from <= to_date(?,'dd-mm-yyyy')";

	public static String UPDATE_REMARKS_BULK = "update cust_rate_req set remarks=?,modified_by=?,modified_dt=now()  where quotation_no=?";
	
	public static String BULK_MODIFICATION_SIN = "update cust_rate_req_port_pair set valid_till=to_date(?,'dd-mm-yyyy') ,remarks=concat(?, remarks)  where "
			+ " quotation_no=? and qpp_id=?  and valid_from <= to_date(?,'dd-mm-yyyy')";
	
	public static String UPDATE_REMARKS_BULK_SIN = "update cust_rate_req set remarks=concat(?, remarks),modified_by=?,modified_dt=now()  where quotation_no=?";

	public static String GetcenteralizedMloCount = "select count(*) from mlo_master where mlo_code = ? and centralized_active = 'Y'";

	public static String GetcenteralizedUserCount = "select count(*) from centralized_check_mlo where user_id = ? and rights = 'Y'";

	public static String getOneoffCheckUser ="select created_by from  cust_rate_req crr where  quotation_no =? and quotation_type =? ";
	
	public static final String UPDATE_REF_CONVERTED_QUOTE = "update cust_rate_req set ref_converted_quote = ? where quotation_no = ?";
	
	public static String getValidDateRange = "select * from  get_port_eta_etd(?,?)";

	public static String getSector ="select sector_id sectorCode from voyage where voyage_id =?";

	
}
