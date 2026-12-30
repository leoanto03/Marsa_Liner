package com.feedertech.salesmktg.purchaseQuote;

public class PurchaseQuoteQueryUtil {

	public static String GETCODESTANDARDALL = "select * from (select "
			+ "distinct qpp.active,qpp.pol,qpp.pod,case when qpp.customer_id is null or qpp.customer_id ='' then '' else get_company(customer_id) end customer,qpp.terms_of_shipment termsofshipment,qpp.sector sector,a.quotation_no quotationNo, to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,"
			+ "b.vendor_name mloName,case when  null_or_empty(bh.bl_pqno)=false then false else true end isEditable , a.created_dt createDate, coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 THEN length(coalesce(a.remarks,'')) ELSE strpos(substr(coalesce(a.remarks,''), 1),'<>')-1 END)+1),'') remarks,"
			+ "TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom," + "TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill, "
			+ "edit_quotation_approval as editQuotationApproval from purchase_quotation a join vendor_master b on vendor_id = vendor_code "
			+ " join purchase_QUOTATION_PORT_PAIR QPP on a.QUOTATION_NO=QPP.QUOTATION_NO  " + 
			"    left join bill_of_lading_hdr bh on bh.bl_pqno=a.quotation_no "
			+ " where a.active='Y' and qpp.active='Y'  order by a.created_dt desc) a  limit  100";

	public static String GET_QUOTATION = "SELECT DISTINCT BA.vendor_NAME mloName,"
			+ " Q.QUOTATION_NO quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt,IS_VERESK AS veresk,IS_PRMOC AS prmoc,"
			+ " QPP.SECTOR,q.CREATED_DT FROM PURCHASE_QUOTATION Q,vendor_MASTER BA, " + " purchase_QUOTATION_PORT_PAIR QPP WHERE  "
			+ "Q.vendor_ID=BA.vendor_CODE AND Q.QUOTATION_NO=QPP.QUOTATION_NO ";
//Q.ACTIVE='Y' and
	
	public static String GET_VENDER = "SELECT DISTINCT coalesce(VV.vendor_short_name ||'-'|| VV.VENDOR_Name,VV.VENDOR_Name) as VENDOR_Name,VV.VENDOR_CODE,coalesce(VENDOR_CURR_CODE,'USD') VENDOR_CURR_CODE,coalesce(Value,'1') exchagerate   from VENDOR_MASTER VV   LEFT JOIN ("
			+ " select distinct A.Value ,A.ex_date,A.Currency from EXCHANGE_RATE_TABLE A Inner join( "
			+ " select max(ex_date) ex_date,Currency from EXCHANGE_RATE_TABLE where ex_date::date<=current_date  group by Currency) B "
			+ " on A.ex_date=B.ex_date and A.Currency=B.Currency) E on VV.VENDOR_CURR_CODE=E.CURRENCY where   vendor_active='Y' and vendor_type like '%SO%' order by VENDOR_Name";
	
	public static String  CHECK_VENDOR_CODE="select VENDOR_CODE from VENDOR_MASTER where vendor_short_name=? or VENDOR_Name=? and vendor_active='Y'";

	public static String containerQuery = " select container_type_id,"
			+ " container_type from container_type where container_type in('M20','M40','M45','D20','D40','D45','OOG20','OOG40','RI20','RI40') order by container_type_id ";

	public static String getSurcharge = " select sur_code,sur_name " + " from surcharge_master where active='Y' order by TRID ";

	public static String quotationNoQuery = "SELECT CASE WHEN MAX(Quotation_no) IS NULL THEN 'PQ00001'  ELSE  'PQ' || lpad(cast((max(to_number(substr(quotation_no,4),'999999999999'))+1) as text),5,'0') END As Quotation FROM purchase_quotation  ";

	public static String insertQuotationQuery = "insert into purchase_quotation(" + " quotation_no,quotation_dt,vendor_id,payment_terms,"
			+ " payment_mode,remarks,currency,rate,created_by,created_dt,active,is_veresk,quotation_type,vessel,voyage,is_gfs,india_port,container_type)" +

			" values(?,to_date(?,'dd/mm/yy'),?,?,?,?,?,?,?, now(),?,?,?,?,?,?,?,?) ";

	public static String updateQuotationQuery = " update purchase_QUOTATION set quotation_dt=to_date(?,'dd/mm/yy'), RATE=?," + " payment_terms=?,payment_mode=?, "
			+ " remarks=?, vendor_id = ? ,currency=?,modified_by=?, " + " modified_dt=now(),is_veresk=?,quotation_type=?,vessel=?,voyage=?,india_port=?,is_gfs=?,container_type=? where QUOTATION_NO=? ";

	public static String findSurchargeCode = "select sur_code from surcharge_master where active='Y' and TRIM(sur_name)=upper(TRIM(?))";

	public static String findcontainerId = " select container_type_id," + " container_type from container_type where  container_type=upper(?) ";

	public static String insertQuotationChargesQuery = " insert into PUR_QUOT_CONTAINER_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,NIL_VAL) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String insertQuotationPortPair = " insert into " + " purchase_quotation_port_pair(qpp_id,QUOTATION_NO,"
			+ " transshipment_flag,pol,pod,pot,sector,freight_status," + " valid_from,valid_till,terms_of_shipment,customer_id,origin,active) values	(?,?,?,?,?,?,?,?,"
			+ " to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,'Y') ";

	public static String fetchQuotHeader = "select coalesce(a.quotation_type,'ONGOING') quotation_type,a.vessel,a.voyage,coalesce(GET_EMPNAME(a.CREATED_BY),'') CREATED_BY,coalesce(to_char(a.CREATED_DT,'dd/MM/yyyy'),'') CREATED_DT,coalesce(GET_EMPNAME(a.MODIFIED_BY),'') MODIFIED_BY,is_veresk,is_prmoc,is_gfs,india_port,a.RATE,"
			+ "coalesce(to_char(a.MODIFIED_DT,'dd/MM/yyyy'),'') MODIFIED_DT,to_char(a.quotation_dt,'dd/mm/yyyy') quotationdt,"
			+ "a.payment_terms, a.payment_mode, coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 THEN length(coalesce(a.remarks,'')) ELSE strpos(substr(coalesce(a.remarks,''), 1),'<>')-1 END)+1),'') remarks,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 or a.remarks is null THEN '' ELSE substr(a.remarks,strpos(substr(coalesce(a.remarks,''), 1),'<>')) END) updation_history,c.vendor_name,c.vendor_code,"
			+ "coalesce(a.currency,'USD') currency_code,d.currency_name,upper(em.emp_name),to_char(a.created_dt,'dd/mm/yyyy'),"
			+ "(select upper(emp_name) from employee_master,purchase_QUOTATION pa where "
			+ "emp_id = pa.modified_by and pa.quotation_no=?)as modified_by,to_char(a.modified_dt,'dd/mm/yyyy'), container_type as containerType " + "from purchase_QUOTATION a "
			+ "Inner join vendor_master c on a.vendor_id=c.vendor_code"
			+ " left join currency_master d on a.currency=d.currency_code left join employee_master em " + " "
			+ " on a.created_by=em.emp_id where a.QUOTATION_NO = ?";;
			
			public static String fetchQuotHeader_edit = "select quotation_type,vessel,voyage,a.RATE,"
					+ "to_char(a.quotation_dt,'dd/mm/yyyy') quotationdt,vendor_id, "
					+ "a.payment_terms, a.payment_mode, coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 THEN length(coalesce(a.remarks,'')) ELSE strpos(substr(coalesce(a.remarks,''), 1),'<>')-1 END)),'') remarks,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 or a.remarks is null THEN '' ELSE substr(a.remarks,strpos(substr(coalesce(a.remarks,''), 1),'<>')) END) updation_history,c.vendor_name,c.vendor_code,"
					+ "coalesce(a.currency,'USD') currency_code,d.currency_name,upper(em.emp_name),to_char(a.created_dt,'dd/mm/yyyy'),"
					+ "(select upper(emp_name) from employee_master,purchase_QUOTATION pa where "
					+ "emp_id = pa.modified_by and pa.quotation_no=?)as modified_by,to_char(a.modified_dt,'dd/mm/yyyy') " + "from purchase_QUOTATION a "
					+ "Inner join vendor_master c on a.vendor_id=c.vendor_code"
					+ " left join currency_master d on a.currency=d.currency_code left join employee_master em " + " "
					+ " on a.created_by=em.emp_id where a.QUOTATION_NO = ?";;

	public static String fetchPortPairView = " select a.active, (select count(*) from estimates_dtl where is_approved='Y' and estimates_dtl.port=a.pol and estimates_dtl.pod=a.pod and estimates_dtl.purchase_quot like  '%'||a.QUOTATION_NO||'%' ) countofestimation,"
			+ "(select * from (select to_char(max(sailing_dt),'dd/mm/YYYY') sailing_dt  from loading_summary where (pol,pod,voyage_id) in(select  port,pod,voyage_code from estimates_dtl where  estimates_dtl.port=a.pol and estimates_dtl.pod=a.pod and estimates_dtl.purchase_quot like  '%'||a.QUOTATION_NO||'%'))  a limit 1 ) sailing_dt,"
			+ " a.qpp_id, a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, "
			+ "to_char(a.valid_till,'dd/mm/yyyy') validtill," + "SIMPortName(a.pol) as loading, "
			+ " SIMPortName(a.pod) as departure,sector,sm.sector_name,a.terms_of_shipment,a.customer_id,mlo_short_name,origin,"
			+ " (select  string_agg(distinct (sur_name),',' ) from pur_quot_container_charges qccs join surcharge_master ssm on ssm.sur_code=qccs.surcharge_id  where qccs.quotation_no  =a.QUOTATION_NO and qccs.qpp_id=a.qpp_id) approvedCharges  from "
			+ " purchase_quotation_port_pair a left join  sector_master sm on a.SECTOR = sm.SECTOR_CODE left join mlo_master m on m.mlo_code=a.customer_id"
			+ " where " + " a.QUOTATION_NO = ?   "
			  ;;

	public static String editquotationChargesQuery = "  select QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45 ,R20,R40,OOG20,OOG40,RI20,RI40,NIL_VAL,trid from (select  QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,coalesce(NIL_VAL,'') NIL_VAL,trid" + " from PUR_QUOT_CONTAINER_CHARGES qc ,"
			+ " surcharge_master sm WHERE QUOTATION_NO=?  and QPP_ID=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE) a order by trid";

	public static String existsurcharge = "select count(*) "
			+ "  from (select sur_code,sur_name "
			+ "   from QUOTATION_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and sur_code=? and  qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE  and DEFAULT_VALUE='N' ) a ";

	public static String editquotationChargQuery = "select sur_code,sur_name "
			+ "  from (select sur_code,sur_name "
			+ "   from QUOTATION_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE  and DEFAULT_VALUE='N' ) a ";

	public static String getSurcharge_Defalut = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='Y' order by TRID ";

	public static String getSurcharge_NDefalut = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='N' order by TRID ";

	public static String deleteCharges = " delete from PUR_QUOT_CONTAINER_CHARGES " + " where (QUOTATION_NO,qpp_id) in (select  QUOTATION_NO,qpp_id  from purchase_quotation_port_pair where  QUOTATION_NO = ? and active='Y') ";

	public static String deletePortPair = " delete from purchase_quotation_port_pair where QUOTATION_NO = ? and active='Y'";
	
	//public static String deleteHeader = " delete from purchase_quotation where QUOTATION_NO = ? and active='Y'";

	public static String deleteQuotation = "update purchase_quotation set active='N'" + " where QUOTATION_NO = ? ";

	public static String GET_EXCEL_EXPORT = "select  case when JPP.customer_id is null or JPP.customer_id ='' then '' else get_company(customer_id) end customer ,JPP.QUOTATION_NO, JPP.QPP_ID,JTM.VENDOR_Name,POL,POD,JPP.terms_of_shipment termsofshipment, SECTOR,PAYMENT_TERMS,PAYMENT_MODE,to_char(JPP.VALID_FROM,'dd/mm/yyyy') VALID_FROM,to_char(JPP.VALID_TILL,'dd/mm/yyyy') VALID_TILL, M20 OFM20, 			  M40 OFM40, M45 OFM45, D20 OFD20,D40 OFD40,D45 OFD45, R20 OFR20,R40 OFR40, IMCOM20,IMCOM40,IMCOM45,IMCOD20, IMCOD40,IMCOD45,IMCO51D20,IMCO51D40,IMCO51D45 			  CBRD20, CBRD40, CBRD45, EWRID20, EWRID40, EWRID45, PHCM20, 			  PHCM40, PHCM45, PHCD20, PHCD40, PHCD45, THCM20, THCM40, THCM45, THCD20, THCD40, THCD45, CRSD20, CRSD40, CRSD45, 			  FLEXID20, FLEXID40, FLEXID45, substr(remarks,0,(case WHEN strpos(substr(coalesce(remarks,''), 1),'<>')=0 THEN       length(remarks) ELSE strpos(substr(coalesce(remarks,''), 1),'<>')-1 END)) remarks,get_company(JPP.customer_id) customer from PURCHASE_QUOTATION jv INNER JOIN PURCHASE_QUOTATION_PORT_PAIR JPP on jv.QUOTATION_NO=JPP.QUOTATION_NO INNER JOIN PURCHASEQUOT_TUES JTT on JTT.QUOTATION_NO=JPP.QUOTATION_NO and JTT.QPP_ID=JPP.QPP_ID INNER JOIN VENDOR_MASTER JTM on JTM.VENDOR_CODE=jv.VENDOR_ID   where JV.ACTIVE='Y'";
	
	public static String GET_QUOT_PORT_PAIR=" select quotation.active,qpp_id,mlo_id,pol,pod,sector,terms_of_shipment,to_char(valid_from,'dd/mm/yyyy') validfrom,to_char(valid_till,'dd/mm/yyyy') validtill from quotation ,quotation_port_pair where quotation.quotation_no=quotation_port_pair.quotation_no and quotation_port_pair.shipper_id ='P00165' and quotation.quotation_no =?";
	
	public static String checkDuplicateId = "select  count(*) from purchase_quotation_port_pair where sector=? and customer_id=? and pol=? and pod=? and (valid_from :: date, coalesce(null, now(),valid_till ) :: date) OVERLAPS (to_date(?,'DD/MM/YYYY'), to_date(?,'DD/MM/YYYY')) and active = 'Y'";
	
	public static String GET_CHARGES_SUR = "  select distinct QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45 ,R20,R40,OOG20,OOG40,RI20,RI40,NIL_VAL,trid from (select  sm.trid,QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,coalesce(NIL_VAL,'') NIL_VAL" + " from QUOTATION_CONTAINER_CHARGES qc ,"
			+ " surcharge_master sm WHERE QUOTATION_NO=?  and QPP_ID=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE ) a order by trid ";

	
	public static String FIND_PERIOUS_QUOT = "update purchase_quotation_port_pair set active='N', valid_till=(select valid_from -interval '1 day' from purchase_quotation_port_pair spqp where spqp.quotation_no =? and pol=? and pod=? limit 1) ,  override_quotation=?,deactivated_by=? where ((quotation_no,qpp_id) not in(select ?::text,?)) and (quotation_no,qpp_id) in( select purchase_quotation_port_pair.quotation_no,purchase_quotation_port_pair.qpp_id from purchase_quotation,purchase_quotation_port_pair   where  "+
	  " purchase_quotation_port_pair.quotation_no=purchase_quotation.quotation_no and purchase_quotation.active='Y'"+ 
	  " and purchase_quotation.vendor_id=? "+
	" and coalesce(purchase_quotation_port_pair.sector,'')=? and purchase_quotation_port_pair.pol=? and purchase_quotation_port_pair.pod=?  and coalesce(purchase_quotation_port_pair.customer_id,'')=?  and"+
	  " ((purchase_quotation_port_pair.valid_from ::date , nvl_tmpstmp(purchase_quotation_port_pair.valid_till,now()::timestamp without time zone)::date) OVERLAPS (to_date(?,'dd/mm/yyyy')::DATE, coalesce(to_date(?,'dd/mm/yyyy')::DATE,now()::date) ))  and coalesce(purchase_quotation.is_veresk,false)=? and coalesce(purchase_quotation.is_gfs,false)=? and purchase_quotation.quotation_type=?  "; 
	
	public static String GET_PORT_PAIR_EXIST="select coalesce(max(qpp_id),0) as qpp_id from  purchase_quotation_port_pair   where quotation_no=?  ";
	
	
	public static String GET_EXCHANGE_RATE=	 " select distinct A.Value from EXCHANGE_RATE_TABLE A Inner join( "
			+ " select max(ex_date) ex_date,Currency from EXCHANGE_RATE_TABLE where ex_date::date<=current_date  group by Currency) B on A.ex_date=B.ex_date and A.Currency=B.Currency where  A.Currency =? limit 1" ;
	
	
	public static String CHECK_QUOTATION = "select count(*) from estimates_dtl ";
	
	public static String CHECK_LadenCount = "select count(*) from bill_of_lading_hdr join loading_summary l on l.loading_id=loading_no where null_or_empty(bl_pqno)=false and estimated ='A' and bl_pqno like ? ";
	
	public static String ESTIMATE_CODE = "select estimate_code as estimateCode from estimates_dtl ed ";

	public static String CHECK_APPROVAL = "select coalesce(edit_quotation_approval,'null') as approvalStatus from purchase_quotation where quotation_no = ?";
	
	public static String SELECT_EST_CODE = "select coalesce(estimate_code,'null') as estimateCodeInPurQuote from purchase_quotation where quotation_no = ?";
	
	public static String email = "select email_id  from employee_master where emp_id =?";
	
	//public static String CHECK_MAIL = "select count(*) from employee_master where  ";
	
	public static String EMP_NAME = "select emp_name from employee_master where emp_id = ?";

	public static String APROVE_STATUS = "update purchase_quotation set edit_quotation_approval='Approved', edit_quotation_approval_dt = now() where quotation_no = ?";
	
	public static String REJECT_STATUS = "update purchase_quotation set edit_quotation_approval='Rejected', edit_quotation_approval_dt = now() where quotation_no = ?";

	public static String PENDING_STATUS = "update purchase_quotation set edit_quotation_approval='Pending',estimate_code= ?, edit_quotation_approval_dt = now() where quotation_no = ?";

	public static String GET_USER = "select created_by from purchase_quotation where  quotation_no = ?";
	
	public static String CHECK_APPROVAL_DATE = "select coalesce(edit_quotation_approval_dt,null) as approvalStatus from purchase_quotation where quotation_no = ?";

	public static String STATUS_ON_UPDATE = "update purchase_quotation set edit_quotation_approval='Updated' where quotation_no = ?";

	public static String EST_CODE = "select coalesce(estimate_code,'') from purchase_quotation  where quotation_no = ?";
	
	public static String GET_EST_DTL = "select ed.voyage_code as voyage,ed.port as portCode,port_sequence as portSequence,e.company_code as companyCode from estimates e inner join estimates_dtl ed on ed.estimatecode=e.estimate_code where e.estimate_code =  ?";
	
	public static String GET_SAILING_DT="select to_char(max(sailing_dt),'dd/mm/YYYY') sailing_dt  from loading_summary where (pol,pod,voyage_id) in( "
+" select  port,pod,voyage_code from estimates_dtl  where purchase_quot=? "
+" and get_port_iso(pod)=get_port_iso(?) and get_port_iso(pod)=get_port_iso(?))";

	public static final String checkRateForPortPair = "select case when count(*)>0 then true else false end existcount from PUR_QUOT_CONTAINER_CHARGES pqc join purchase_quotation_port_pair pqp on pqp.quotation_no=pqc.quotation_no and pqc.qpp_id=pqp.qpp_id where pqp.quotation_no =? and pol=? and pod=? and surcharge_id=get_surcode(?) ";

}
