package com.feedertech.salesmktg.transquotnew;

public class TransQuotSelQueryUtil {

	public static final String CHECK_POPUP_QUOTATION = "select distinct qq.quotation_no as quotationNo from quotation qq INNER JOIN quotation_port_pair qp on qq.quotation_no = qp.quotation_no where qp.pol = ? and qp.pod = ? and "
			+ "(to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy')) overlaps (qp.valid_from::date,qp.valid_till::date) and qp.pot like '%JEA%' and qq.mlo_id = ? and qq.shipper_id = ? ";
 

	public static final String CHECK_POPUP_QUOTATION_count = "select count(*) from quotation qq INNER JOIN quotation_port_pair qp on qq.quotation_no = qp.quotation_no where qp.pol = ? and qp.pod = ? and "
			+ "(to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy')) overlaps (qp.valid_from::date,qp.valid_till::date) and qp.pot like '%JEA%' and qq.mlo_id = ? and qq.shipper_id = ? ";

	public static String GETCODESTANDARDALL = "select * from (select "
			+ " distinct    is_prmoc  prmocst,  QPP.ACTIVE activeportpair,a.quotation_no quotationNo, to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,"
			+ " b.mlo_name mloName,a.created_dt createDate,a.REMARKS remarks," + " TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY')  validFrom,"
			+ " TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill, QPP.SECTOR sector" + " from quotation a,mlo_master b,"
			+ " QUOTATION_PORT_PAIR QPP where a.quotation_no like 'QT%' and" + " QPP.active='Y' and mlo_id = mlo_code "
			+ " AND a.QUOTATION_NO=QPP.QUOTATION_NO order by a.created_dt desc) " + " where rownum < 100";

	public static String GET_QUOTATION = "select * from (select * from (select distinct quotation_no quotationNo,CREATED_DT from  quotation where quotation_no like 'MQT%' ) b order by b.created_dt desc) a ";//and active='Y'
	/*
	 * (select " +
	 * " distinct a.quotation_no quotationNo, to_char(a.quotation_dt,'dd-mm-yyyy') quotatondt,"
	 * + " b.mlo_name mloName,a.created_dt createDate,a.REMARKS remarks," +
	 * " TO_CHAR(QPP.VALID_FROM,'DD-MM-YYYY')  validFrom," +
	 * " TO_CHAR(QPP.VALID_TILL,'DD-MM-YYYY')   validTill, QPP.SECTOR sector" +
	 * " from quotation a,mlo_master b," +
	 * " QUOTATION_PORT_PAIR QPP where a.quotation_no like 'QT%' and" +
	 * " a.active='Y' and mlo_id = mlo_code " +
	 * " AND a.QUOTATION_NO=QPP.QUOTATION_NO order by a.created_dt desc) ";
	 */

	public static String getMLOName = " SELECT DISTINCT MM.MLO_Name," + "MM.MLO_CODE,MMD.PAYER_ID, MMPN.MLO_NAME as payer,shrt.MLO_SHORT_NAME "
			+ "from MLO_MASTER MM, MLO_MASTER_DTL MMD, MLO_MASTER MMPN,mlo_master shrt "
			+ "where MMD.PAYER_ID=MMPN.MLO_CODE and MM.MLO_CODE=MMD.MLO_CODE and shrt.mlo_code=mmd.PAYER_ID order by MLO_Name";

	public static String ports = "select port_code,port_name,port_desc,port_iso_code from port_master where " + "upper(port_status)='Y' order by port_code asc"; // where " + "upper(port_status)='Y' 

	public static String ports_malaysia = "select port_code,port_name,port_desc,port_iso_code from port_master where port_code  in ('MYPKG','MYPKL') and upper(port_status)='Y' order by port_code asc"; // where " + "upper(port_status)='Y' 

	public static String portPairQuery = " select port_id from sector_port " + "where sector_id = ? order by port_id";

	public static String containerQuery = " select container_type_id,"
			+ " container_type from container_type where  container_type not in('R40','R20','OOG20','OOG40','RI20','RI40') order by container_type_id ";

	public static String getSurcharge = " select sur_code,sur_name " + " from surcharge_master where active='Y' order by TRID ";

	public static String quotationNoQuery = /*"SELECT CASE WHEN MAX(quotation_no) IS NULL THEN 'GQT'||'00001' ELSE rpad(MAX(quotation_no),4,'GQT')|| lpad(cast(cast((SUBSTRING(MAX(quotation_no),5)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(quotation_no),5)) as int)+1 as text))>4 then length(cast(cast((SUBSTRING(MAX(quotation_no),4)) as int)+1 as text)) else 4  end),'0') END AS Quotation"
			+ " FROM Quotation where Quotation_no like 'GQT%' ";*/
	 " select 'MQT' || lpad( (coalesce(max( substring(quotation_no, 4)::int),0)+1)::text,5,'0') Quotation from Quotation where quotation_no like 'MQT%' ";

	public static String insertQuotationQuery = "insert into quotation(" + " quotation_no,quotation_dt,mlo_id,"
			+ " remarks,currency,rate,created_by,created_dt,active," + "shipper_id,quotation_type,Vessel,voyage,old_quotation_no,all_in_rate,phc_payer,thc_uqr_payer,thc_jea_payer,is_private,container_type,container_type_billing,sub_slot,quot_teus,t_s_jal_act,pcs_invoice,quot_proj_volume)"
			+ " values(?,to_date(?,'dd-mm-yy'),?,?,?,?,?, now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String insertQuotationChargesQuery_New = " insert into QUOTATION_CONTAINER_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,trans_port_id,type_load_dis,NIL_VAL) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String updateQuotationQuery = "update quotation set mlo_id=?,quotation_dt=to_date(?,'dd-mm-yy'),"
			+ " remarks=?,currency=?,modified_by=?,modified_dt=now(),active=?," + "shipper_id=?,quotation_type=?,Vessel=?,voyage=?,all_in_rate=?,phc_payer=?,thc_uqr_payer=?,thc_jea_payer=?,is_private=?,container_type=?,container_type_billing=?,sub_slot = ?,quot_teus=?,t_s_jal_act=?,pcs_invoice=?,quot_proj_volume=? where quotation_no=?";

	public static String findSurchargeCode = "select sur_code from surcharge_master ";

	public static String findcontainerId = " select container_type_id," + " container_type from container_type where  container_type=upper(?) ";

	public static String insertQuotationChargesQuery = " insert into QUOTATION_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " CONTAINER_TYPE_ID,SURCHARGE_ID,RATE,trans_port_id) values (?,?,?,?,?,?) ";

	public static String insertQuotationChargesQuery_TOTAL_CHARGES = " insert into TRANS_QUOT_CONTAINER_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,trans_port_id,NIL_VAL) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String INSERT_TOTAL_CHARGES_OF = "insert into TRANS_QUOT_CONTAINER_CHARGES (quotation_no,qpp_id,surcharge_id,m20,m40,m45, "+
			"d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,trans_port_id) "+
			"select quotation_no,qpp_id,'SC0001',sum(case when nil_val='NIL' or m20<0    then -1 else  m20 end) m20,"+
			"sum(case when nil_val='NIL' or m40<0  then -1 else  m40 end) m40,sum(case when nil_val='NIL' or m45<0 then -1 else  m45 end) m45,"+
			"sum(case when nil_val='NIL' or d20<0  then -1 else  d20 end) d20,"+
			"sum(case when nil_val='NIL' or d40<0 then -1 else  d40 end) d40,"+
			"sum(case when nil_val='NIL' or d45<0 then -1 else d45 end) d45,0,0,0,0,0,0,1 from QUOTATION_CONTAINER_CHARGES  "+
			"where (surcharge_id ='SC0001'  or surcharge_id in (select acct_head_code from account_head_master)) and quotation_no=? and qpp_id=? group by quotation_no,qpp_id"; 
				
	public static String INSERT_TOTAL_CHARGES_OTHER = "insert into TRANS_QUOT_CONTAINER_CHARGES (quotation_no,qpp_id,surcharge_id,m20,m40,m45, "+
			"d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,trans_port_id) "+
			"select quotation_no,qpp_id,surcharge_id,sum(case when nil_val='NIL' or m20<0  then -1 else  m20 end) m20,"+
			"sum(case when nil_val='NIL' or m40<0  then -1 else  m40 end) m40,sum(case when nil_val='NIL' or m45<0 then -1 else  m45 end) m45,"+
			"sum(case when nil_val='NIL'  or d20<0  then -1 else  d20 end) d20,"+
			"sum(case when nil_val='NIL' or d40<0 then -1 else  d40 end) d40,"+
			"sum(case when nil_val='NIL' or d45<0  then -1 else d45 end) d45,0,0,0,0,0,0,1 from QUOTATION_CONTAINER_CHARGES  "+
			"where (surcharge_id not like 'SC0001'  and surcharge_id not in (select acct_head_code from account_head_master)) and quotation_no=? and qpp_id=? group by quotation_no,qpp_id,surcharge_id"; 
		
	public static String UPDATE_NIL_VALUE ="select  update_quot_NIL(?,?)";
	public static String insertQuotationServiceQuery = " insert into quotation_service (QUOTATION_NO,QPP_ID, service,trans_id,approved,approved_by) values (?,?,?,?,?,?) ";

	public static String GetServiceQuotation = "select * from quotation_service where QUOTATION_NO=? and QPP_ID=? order by trans_id";

	public static String insertQuotationChargesQueryTrans = " insert into QUOTATION_CHARGES_TRANS (QUOTATION_NO,QPP_ID,"
			+ " CONTAINER_TYPE_ID,SURCHARGE_ID,RATE,trans_port_id) values (?,?,?,?,?,?) ";

	public static String insertQuotationPortPair = " insert into " + " quotation_port_pair(qpp_id,QUOTATION_NO,"
			+ " transshipment_flag,pol,pod,pot,sector,freight_status,"
			+ " valid_from,valid_till,terms_of_shipment,shipper_id,pot_2,pot_3,pot_4,phc_payer,thc_uqr_payer,thc_jea_payer"
			+ ",lumpsum_qty1,lumpsum_qty2,lumpsum_qty3,lumpsum_rate1,lumpsum_rate2,lumpsum_rate3,active,pricing_remarks,tremarks) values	(?,?,?,?,?,?,?,?,"
			+ " to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Y',?,?) ";

	public static String GET_CHARGES_SUR = " select * from (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ " from QUOTATION_CONTAINER_CHARGES qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-LOADING' "
			+ " and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) T	 UNION ALL  "
			+ " select * from (select  QUOTATION_NO,QPP_ID, "
			+ "  sur_name ,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ "  from QUOTATION_CONTAINER_CHARGES qc  "
			+ " , surcharge_master sm  WHERE QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and  qc.SURCHARGE_ID=sm.SUR_CODE) F "
			+ " UNION ALL select * from  (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ " from QUOTATION_CONTAINER_CHARGES qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-DISCHARGE' "
			+ " and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) S ";

	public static String GET_CHARGES_FICY = " select * from  (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ " from QUOTATION_CONTAINER_CHARGES qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-DISCHARGE' "
			+ " and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) F UNION ALL "
			+ " select * from (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ " from QUOTATION_CONTAINER_CHARGES qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-LOADING' "
			+ " and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) S	 UNION ALL  "
			+ " select * from (select  QUOTATION_NO,QPP_ID, "
			+ "  sur_name ,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis,NIL_VAL "
			+ "  from QUOTATION_CONTAINER_CHARGES qc  "
			+ " , surcharge_master sm  WHERE QUOTATION_NO=? and QPP_ID=? and trans_port_id=? and  qc.SURCHARGE_ID=sm.SUR_CODE) T ";

	public static String insertQuotationPot = "insert into quotation_pot (qpp_id,quotation,POT) values(?,?,?)";

	public static String fetchQuotHeader =  "select null_or_empty(a.quot_teus,0) quot_teus, m.mlo_short_name as slotname, a.sub_slot, a.verify_flag,a.container_type,a.container_type_billing,a.is_prmoc,is_private,coalesce(GET_EMPNAME(cust_rate_req.CREATED_BY),'')   as ratereq_create_by,coalesce(to_char(cust_rate_req.CREATED_DT,'dd/MM/yyyy'),'') ratereq_create_dt,a.all_in_rate,thc_jea_payer,thc_uqr_payer,a.RATE,coalesce(GET_EMPNAME(a.CREATED_BY),'') CREATED_BY ,coalesce(to_char(a.CREATED_DT,'dd/MM/yyyy'),'') CREATED_DT, "
			+ "coalesce(GET_EMPNAME(a.MODIFIED_BY),'') MODIFIED_BY,coalesce(to_char(a.MODIFIED_DT,'dd/MM/yyyy'),'') MODIFIED_DT, "
			+ "to_char(a.quotation_dt,'dd/mm/yyyy') quotation_dt,a.old_quotation_no,  (case WHEN  strpos(substr(a.remarks, 1),'<>') =0 or "
			+ " a.remarks is null THEN '' ELSE substr(a.remarks,strpos(substr(a.remarks, 1),'<>') ) END) updation_history, "
			+ " coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(a.remarks, 1),'<>') =0 THEN length(coalesce(a.remarks,'')) ELSE "
			+ " strpos(substr(a.remarks, 1),'<>')-1 END)),'')	remarks,c.mlo_name,c.mlo_code,e.payer_code ,c.mlo_ADDRESS || ',' || c.mlo_ADDRESS1 as mloaddress,  d.currency_code,d.currency_name,e.payer_name payer, "
			+ " e.payer_ADDRESS || ',' || e.payer_ADDRESS1 as payeraddress,a.quotation_type,a.Vessel,a.voyage,a.APPROVED_BY,a.phc_payer,phc.payer_short_name phcpayername,to_char(null_or_empty(a.tendor_share,'0'),'999') as tendershare,t_s_jal_act,to_char(a.customer_approve_date,'dd/mm/yyyy') as customerapprovedate,coalesce(a.quot_proj_volume,'0') as  quot_proj_volume  from QUOTATION a "
			+ " left join mlo_master c on a.mlo_id=c.mlo_code   left join   mlo_master  m on a.sub_slot = m.mlo_code left join payer_master e on a.shipper_id=e.payer_code   left join payer_master phc on a.phc_payer=phc.payer_code"
			+ " left join cust_rate_req on  cust_rate_req.quotation_no= a.old_quotation_no  left join currency_master d on a.currency=d.currency_code  where  a.QUOTATION_NO=?";

	public static String fetchPortPairView = " select a.tremarks as tremarks,a.pricing_remarks,a.qpp_id, a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, "
			+ "to_char(a.valid_till,'dd/mm/yyyy') validtill," + "a.pol as loading, " + " a.pod as departure,active,"
			+ "a.pot as transhipment,terms_of_shipment, a.lumpsum_qty1,a.lumpsum_qty2,a.lumpsum_qty3,a.lumpsum_rate1,a.lumpsum_rate2,a.lumpsum_rate3 from " + " quotation_port_pair a where  a.QUOTATION_NO = ?     ";

	public static String quotationChargesQuery = "  select  QUOTATION_NO,QPP_ID,SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,NIL_VAL from "
			+ " TRANS_QUOT_CONTAINER_CHARGES qc , surcharge_master sm WHERE QUOTATION_NO=?   and qc.SURCHARGE_ID  =sm.SUR_CODE and QPP_ID=?   ";

	public static String editquotationChargesQuery = "select chargekey, value from (select qc.QPP_ID || '$$' || sm.sur_name || '$$' ||  ct.CONTAINER_TYPE_ID || '$$' || trans_port_id as chargekey,COALESCE(qc.rate,0) value from QUOTATION_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE) a ";

	public static String editquotationChargQuery = "select sur_code,sur_name "
			+ "  from (select sur_code,sur_name "
			+ "   from QUOTATION_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE  and DEFAULT_VALUE='N' ) a ";

	public static String quotationChargesTranQuery = " select chargekey,sum(value) value from (select qc.QPP_ID || '$$' ||qc.surcharge_id || '$$' ||  ct.CONTAINER_TYPE_ID as chargekey,COALESCE(qc.rate,0) value"
			+ " from QUOTATION_CHARGES_TRANS qc, container_type ct WHERE QUOTATION_NO=?"
			+ " and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID ) a group by chargekey";

	public static String getSurcharge_Defalut = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='Y' order by TRID ";

	public static String getSurcharge_NDefalut = " select sur_code,sur_name " + " from surcharge_master    order by TRID ";

	public static String GET_SURCHARGE = "select sur_code,sur_name " + " from surcharge_master where  DEFAULT_VALUE <>'Y'  order by TRID";

	public static String deletePOT = " delete from quotation_pot " + " where  (QUOTATION,qpp_id) in (select QUOTATION_NO,qpp_id from quotation_port_pair where quotation_no=? and active='Y' ) ";

	public static String deleteCharges = " delete from QUOTATION_CONTAINER_CHARGES " + " where (QUOTATION_NO,qpp_id)  in (select QUOTATION_NO,qpp_id from quotation_port_pair where quotation_no=? and active='Y' ) ";

	public static String deleteChargesTrans = " delete from TRANS_QUOT_CONTAINER_CHARGES " + " where (QUOTATION_NO,qpp_id)  in (select QUOTATION_NO,qpp_id from quotation_port_pair where quotation_no=? and active='Y' ) ";

	public static String deletePortPair = " delete from quotation_port_pair where QUOTATION_NO = ? and active='Y' ";

	public static String deleteService = " delete from quotation_service where (QUOTATION_NO,qpp_id)  in (select QUOTATION_NO,qpp_id from quotation_port_pair where quotation_no=? and active='Y' ) ";

	public static String deleteQuotation = "update QUOTATION set active='N' ,modified_by=?,modified_dt=now()" + " where QUOTATION_NO = ? ";
	
	public static String deleteQuotation_port_pair = "update QUOTATION_port_pair set active='N'  ,remarks=concat(remarks,'Inactive port pair'||?)  where QUOTATION_NO = ? and qpp_id=? ";

	public static String quotationPot = "select * from quotation_pot where quotation=? and qpp_id=?";

	public static String VESSEL = "select vessel_code vesselCode,vessel_name vesselName from vessel_master   order by vessel_name";

	public static String VOYAGE = "select voyage_id voyageCode ,vessel_id from voyage  order by voyage_id";

	public static String GET_VOYAGE = "select voyage_id voyageCode from voyage where vessel_id=? order by voyage_id";

	public static String POT_PORTS = "select port_code,port_name,port_desc from port_master where "
			+ "upper(port_status)='Y'  and port_code in('JAL','JA3','CMB') order by port_code asc";

	public static String GET_ACCOUNT_HEAD_DATA = "select ACCT_HEAD_CODE,ACCT_HEAD_NAME from ACCOUNT_HEAD_MASTER where acct_head_name like '%THC%'";

	public static String findAccountHead = "select ACCT_HEAD_CODE from ACCOUNT_HEAD_MASTER where upper(acct_head_name)=upper(?)";

	public static String GET_TOTAL_QUOTATION_CHARGES = "  select sum(M20) M20,sum(M40) M40,sum(M45) M45,sum(D20) D20,sum(D40) D40,sum(D45) D45 from (select  QUOTATION_NO,QPP_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis "
			+ " from QUOTATION_CONTAINER_CHARGES qc,ACCOUNT_HEAD_MASTER ac where QUOTATION_NO= ? and QPP_ID=?  "
			+ " and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID)	";

	public static String GET_TOTAL_OF_CHARGES = "  select  sum(M20) M20,sum(M40) M40,sum(M45) M45,sum(D20) D20,sum(D40) D40,sum(D45) D45,sur_name,SURCHARGE_ID  from (select  QUOTATION_NO,QPP_ID,  "
			+ " sur_name ,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis ,qc.SURCHARGE_ID "
			+ "	  from QUOTATION_CONTAINER_CHARGES qc   "
			+ " , surcharge_master sm  WHERE QUOTATION_NO=? and QPP_ID=?  and  qc.SURCHARGE_ID=sm.SUR_CODE) group by sur_name,SURCHARGE_ID";

	public static String updateTransQuery = " update  TRANS_QUOT_CONTAINER_CHARGES set M20=?,M40=?,M45=?,D20=?,D40=?,D45=? where  QUOTATION_NO=? and QPP_ID =? and SURCHARGE_ID=?";
	

	public static String UPDATE_PREVIOUS_QUOTATION="update quotation_port_pair set  active='N',override_quotation=?,remarks=CONCAT(remarks,?)    "
			+ "  where (quotation_no,qpp_id) in ( "
			+ " select quotation_port_pair.quotation_no as quotation_no,quotation_port_pair.qpp_id as qpp_id from quotation,quotation_port_pair  where "
			+ "  quotation_port_pair.quotation_no=quotation.quotation_no and quotation_port_pair.active='Y'  "
			+ "   and quotation_port_pair.pol=? and quotation_port_pair.pod=? and quotation_port_pair.shipper_id=? "
			+ "   and quotation.mlo_id=? and quotation.quotation_type=? and quotation.quotation_no <> ? and (quotation_port_pair.valid_from, quotation_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE) and null_or_empty(is_prmoc,'N')=? ";
	
	
	public static String GET_PREVIOUS_QUOTATION="  select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) customer,quotation_port_pair.quotation_no as quotation_no,quotation_port_pair.qpp_id as qpp_id from quotation,quotation_port_pair  where "
			+ "  quotation_port_pair.quotation_no=quotation.quotation_no and quotation_port_pair.active='Y'  "
			+ "   and quotation_port_pair.pol=? and quotation_port_pair.pod=? and quotation_port_pair.shipper_id=? "
			+ "   and quotation.mlo_id=? and quotation.quotation_type=?  and (quotation_port_pair.valid_from, quotation_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE) and null_or_empty(is_prmoc,'N')=? ";
	
	public static String ports_iso = "select distinct port_iso_code from port_master where upper(port_status)='Y'  order by port_iso_code asc"; // where " + "upper(port_status)='Y'
	
	public static String ports_iso_malaysia = "select distinct port_iso_code from port_master where port_code  in ('MYPKG','MYPKL') and upper(port_status)='Y'  order by port_iso_code asc"; // where " + "upper(port_status)='Y'
	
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
	+ " from quotation_port_pair  where quotation_no =? ";
	
	public static String RATE_QUOT_COMP_SIN="select distinct * from vw_trans_rate_quot_comp_sin(?,?,?,?,?)";
	
	public static String GET_PREVIOUS_PAYER_QUOTATION="  select quotation_port_pair.qpp_id,get_payer_shortname(quotation_port_pair.shipper_id) payer,to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) customer,quotation_port_pair.quotation_no as quotation_no,quotation_port_pair.qpp_id as qpp_id from quotation,quotation_port_pair  where "
			+ "  quotation_port_pair.quotation_no=quotation.quotation_no and quotation_port_pair.active='Y'  "
			+ "   and quotation_port_pair.pol=? and quotation_port_pair.pod=? and quotation_port_pair.shipper_id not in (?) "
			+ "   and quotation.mlo_id=? and quotation.quotation_type=?  and (quotation_port_pair.valid_from, quotation_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE) and null_or_empty(is_prmoc,'N')=? ";
	public static String OF_RATE_QUOT_COMP_SIN="select distinct * from vw_trans_of_rate_comp_new_old_quot(?,?,?,?)";
	
	
//	public static String GET_TSJV=" select distinct  trid,a.JV_TARIFF_NO,a.SURCHARGE_ID,Surcharge_master.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45 " + 
//			" from JV_TARIFF_CONTAINER_CHARGES a ,Surcharge_master where a.SURCHARGE_ID=Surcharge_master.SUR_CODE  " + 
//			" and a.JV_TARIFF_NO||a.JVT_ID in (select jv_number from gettsjvcheck(?,?,?,?,?,'',''))  order by trid ";
//	public static String GET_TSJV_VOYAGE=" select distinct  trid,a.JV_TARIFF_NO,a.SURCHARGE_ID,Surcharge_master.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45 from JV_TARIFF_CONTAINER_CHARGES a ,Surcharge_master where a.SURCHARGE_ID=Surcharge_master.SUR_CODE   " + 
//			" and  a.JV_TARIFF_NO||a.JVT_ID in (select jv_number from gettsjvcheck_oneoff(?,?,?,?,?,?,?))  order by trid ";
//	
	
	public static String get_TS_JV =" with result as (select 0 as trid,a.JV_TARIFF_NO,a.SURCHARGE_ID,concat(ahm.acct_head_name || a.type_load_dis || ' ' ||(case when a.trans_port_id = '1' then concat('('||jt.pol ||'-'||jt.pot1 ||')') when a.trans_port_id = '2' and jt.pot2 is not null and  jt.pot2<> '' then concat('('||jt.pot1 ||'-'||jt.pot2 ||')')  when a.trans_port_id = '2' and (jt.pot2 is null or jt.pot2='') then concat('('||jt.pot1 ||'-'||jt.pod ||')') when a.trans_port_id = '3' and jt.pot3 is not null and  jt.pot3<> '' then concat('('||jt.pot2 ||'-'||jt.pot3 ||')') when a.trans_port_id = '3' and (jt.pot3 is null or jt.pot3='')then concat('('||jt.pot2 ||'-'||jt.pod ||')') when a.trans_port_id = '4' and jt.pot4 is not null and  jt.pot4<> '' then concat('('||jt.pot3 ||'-'||jt.pot4 ||')') when a.trans_port_id = '4' and (jt.pot4 is null or jt.pot4='') then concat('('||jt.pot3 ||'-'||jt.pod ||')') when a.trans_port_id = '5'  then concat('('||jt.pot4 ||'-'||jt.pod ||')')   end)) as SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45, a.trans_port_id as transid from JV_TARIFF_CONTAINER_CHARGES a,account_head_master ahm ,jv_tariff_port_pair jt where a.SURCHARGE_ID=ahm.acct_head_code and jt.jv_tariff_no=a.jv_tariff_no and a.JV_TARIFF_NO||a.JVT_ID in (select gettsjvcheck as JV_TARIFF_NO from gettsjvcheck(?,?,?,?,?,?,?,?,?,'','')) and jt.slot = 'BA1000' and jt.jv_sub_slot = 'BA1000' union all select distinct trid,a.JV_TARIFF_NO,a.SURCHARGE_ID,Surcharge_master.SUR_NAME as SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45, a.trans_port_id as transid from JV_TARIFF_CONTAINER_CHARGES a,Surcharge_master where a.SURCHARGE_ID=Surcharge_master.SUR_CODE and a.JV_TARIFF_NO||a.JVT_ID in (select gettsjvcheck as JV_TARIFF_NO from gettsjvcheck(?,?,?,?,?,?,?,?,?,'','')) order by transid )select * from result ";
	
	public static String get_TS_JV_oneoff ="   with result as (select 0 as trid,a.JV_TARIFF_NO,a.SURCHARGE_ID,concat(ahm.acct_head_name || a.type_load_dis || ' ' ||(case when a.trans_port_id = '1' then concat('('||jt.pol ||'-'||jt.pot1 ||')') when a.trans_port_id = '2' and jt.pot2 is not null and  jt.pot2<> '' then concat('('||jt.pot1 ||'-'||jt.pot2 ||')') when a.trans_port_id = '2' and (jt.pot2 is null or jt.pot2='') then concat('('||jt.pot1 ||'-'||jt.pod ||')') when a.trans_port_id = '3' and jt.pot3 is not null and  jt.pot3<> '' then concat('('||jt.pot2 ||'-'||jt.pot3 ||')') when a.trans_port_id = '3' and (jt.pot3 is null or jt.pot3='')then concat('('||jt.pot2 ||'-'||jt.pod ||')') when a.trans_port_id = '4' and jt.pot4 is not null and  jt.pot4<> '' then concat('('||jt.pot3 ||'-'||jt.pot4 ||')')  when a.trans_port_id = '4' and (jt.pot4 is null or jt.pot4='') then concat('('||jt.pot3 ||'-'||jt.pod ||')') when a.trans_port_id = '5'  then concat('('||jt.pot4 ||'-'||jt.pod ||')')   end)) as SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45, a.trans_port_id as transid from JV_TARIFF_CONTAINER_CHARGES a,account_head_master ahm ,jv_tariff_port_pair jt where a.SURCHARGE_ID=ahm.acct_head_code and jt.jv_tariff_no=a.jv_tariff_no and a.SURCHARGE_ID=ahm.acct_head_code and a.JV_TARIFF_NO||a.JVT_ID in (select gettsjvcheck as JV_TARIFF_NO from gettsjvcheck_oneoff(?,?,?,?,?,?,?,?,?,?,?)) and jt.slot = 'BA1000' and jt.jv_sub_slot = 'BA1000' union all select distinct trid,a.JV_TARIFF_NO,a.SURCHARGE_ID,Surcharge_master.SUR_NAME as SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45, a.trans_port_id as transid from JV_TARIFF_CONTAINER_CHARGES a,Surcharge_master where a.SURCHARGE_ID=Surcharge_master.SUR_CODE and a.JV_TARIFF_NO||a.JVT_ID in (select gettsjvcheck as JV_TARIFF_NO from gettsjvcheck_oneoff(?,?,?,?,?,?,?,?,?,?,?)) order by transid )select * from result ";

	public static String CHECK_PAYER_LINK_EXISTS=" select count(*) from mlo_master_dtl  where mlo_code=? and payer_id=? and get_port_iso(port_code)=get_port_iso(?) and get_port_iso(pod)=get_port_iso(?) ";


	public static String insertQuotationQuerynew =  "insert into quotation(" + " quotation_no,quotation_dt,mlo_id,"
			+ " remarks,currency,rate,created_by,created_dt,active," + "shipper_id,quotation_type,Vessel,voyage,old_quotation_no,all_in_rate,phc_payer,thc_uqr_payer,thc_jea_payer,is_private,container_type,container_type_billing,sub_slot,quot_teus,t_s_jal_act,pcs_invoice,customer_approve_date,quot_proj_volume)"
			+ " values(?,to_date(?,'dd-mm-yy'),?,?,?,?,?, now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-mm-yy'),?) ";

}
