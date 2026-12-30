package com.feedertech.salesmktg.debitQuotation;

public class DebitQuotationQueryUtil {

	public static String GETCODESTANDARDALL ="select * from (select   distinct a.quotation_type quotationType,e.emp_id loginempid, qpp.pod,null_or_empty(verify_flag,'N')  verifyflag, get_payer_shortname(null_or_empty(qpp.shipper_id , a.shipper_id)) payerName,get_company_master_location(sec_company_code) sectorcompany,qpp.terms_of_shipment termsofshipment,QPP.qpp_id,QPP.ACTIVE activeportpair,e.company_code loginuserlocation,case when a.approved_by is null or coalesce(a.approved_by,'')='' then 'N' else 'Y' end  as approveby ,a.quotation_no quotationNo,  to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,QPP.pol,  QPP.pod, b.mlo_short_name||'-'||b.mlo_name mloName, b.mlo_category  mloCategory, a.created_dt createDate,  coalesce(substr(coalesce(QPP.remarks,A.REMARKS),0,  (case WHEN strpos(substr(coalesce(QPP.remarks,A.REMARKS), 1),'<>') =0  THEN length(coalesce(QPP.remarks,A.REMARKS)) ELSE  strpos(substr(coalesce(QPP.remarks,A.REMARKS), 1),'<>')-1 END)+1),'')   remarks, TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY')  validFrom,  "
			+ "  TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill,   QPP.SECTOR sector,case when (select count(*) from debit_quotation_files quotation_files where quotation_files.quotation_no=a.quotation_no)>0 then 'Y' else 'N' end attachedfile, "
			+ " case when ph.quotation_no is null or coalesce(ph.quotation_no,'')='' then 'N' else 'Y' end  as invoiceFlag   "+ 
			" from "+
            " debit_quotation a "+ 
            " inner join mlo_master b on  mlo_id = mlo_code "+
		    " inner join    debit_quotation_PORT_PAIR QPP    on  a.QUOTATION_NO=QPP.QUOTATION_NO "
		    + " left join sector_master on sector_master.sector_code=QPP.SECTOR "+		
            " left join employee_master e on e.emp_id=? "
            + " left join (select distinct quotation_no from proforma_invoice_hdr) ph on ph.quotation_no = a.quotation_no "
            + " where  QPP.active='Y' ";			 
 
	public static String GET_QUOTATION = "select distinct quotationNo from ( "
			+ " select  a.quotation_no quotationNo,a.created_dt,sector,pol,pod  from debit_quotation a,"
			+ "(select distinct quotation_no,sector,pol,pod from debit_quotation_PORT_PAIR) QPP  where a.QUOTATION_NO=QPP.QUOTATION_NO   "; 
	 
	public static String GET_EMP_LOCATION="select company_code from employee_master where emp_id=?";
	public static String GET_PAYER = "select distinct shipper_id,mlo_name from "
			+ "quotation,mlo_master where shipper_id = mlo_code order by mlo_name";
 
	public static String GET_PAYER_POL_POD_CUST = "select distinct payer_code,payer_short_name,payer_name,PAYMENT_COUNTRY as payment_center,payer_master.payer_ADDRESS || ',' || payer_master.payer_ADDRESS1 as payeraddress  from mlo_master_dtl"
			+ " left join payer_master on payer_master.payer_code=mlo_master_dtl.payer_id  "
			+ " left join payment_master on  payer_master.payment_center_country =payment_CODE "

			+ "   where " + " payer_master.payer_active='Y' and	    mlo_master_dtl.mlo_code=? and payer_code is not null";
	 
	public static String getPayer = "select DISTINCT payer_code,payer_short_name,payer_name from mlo_master_dtl,payer_master where payer_master.payer_code=mlo_master_dtl.payer_id"
			+ "	and payer_master.payer_active='Y' and mlo_master_dtl.mlo_code=? ";
	
	public static String getPayerQuot =  "select DISTINCT payer_code,payer_short_name,payer_name from mlo_master_dtl,payer_master where "
	 + " payer_master.payer_code=mlo_master_dtl.payer_id "
	 + "			 	and payer_master.payer_active='Y' and mlo_master_dtl.mlo_code=? "
	 + "			 	union "
	 + "			 	 select DISTINCT payer_code,payer_short_name,payer_name "
	 + "			 	 from debit_quotation quotation,payer_master where "
	 + " payer_master.payer_code=quotation.shipper_id "
	 + "			 	and quotation_no=?";

	public static String getPayerList = "select DISTINCT payer_code,payer_short_name,payer_name from payer_master where payer_master.payer_active='Y'  order by payer_short_name";

	public static String getMLOName = " SELECT MLO_NAME,MLO_SHORT_NAME,MLO_CREDIT_LIMIT,MLO_CODE,mlo_category FROM "
			+ "MLO_MASTER where (null_or_empty(mlo_or_payer,'MLO') ='MLO' or mlo_or_payer='N' or mlo_or_payer='Y')  and MLO_active='Y' ORDER BY MLO_SHORT_NAME ";

	public static String getMLOName_ALL = " SELECT MLO_NAME,MLO_SHORT_NAME,MLO_CREDIT_LIMIT,MLO_CODE,mlo_category FROM "
			+ "MLO_MASTER where (null_or_empty(mlo_or_payer,'MLO') ='MLO' or mlo_or_payer='N' or mlo_or_payer='Y')  ORDER BY MLO_SHORT_NAME ";
	
	public static String ports = "select DISTINCT port_code from port_master where " + "upper(port_status)='Y'";
	
	public static String portsOri = "select DISTINCT port_code from port_master where " + "upper(port_status)='Y'";

	public static String portPairQuery = " select distinct port_id from sector_port " + "where sector_id = ? ";
	
	

	public static String containerQuery = " select container_type_id,"
			+ " container_type from container_type where container_type in('M20','M40','M45','D20','D40','D45') order by container_type_id ";// ,'OOG20','OOG40','RI20','RI40'

	public static String getSurcharge = " select sur_code,sur_name " + " from surcharge_master  order by TRID ";

	public static String quotationNoQuery = //"SELECT CASE WHEN MAX(Quotation_no) IS NULL THEN 'QO0001'  ELSE  'QO' ||    (max(to_number(substr(quotation_no,3),'999999999999'))+1) END As Quotation FROM Quotation   where Quotation_no like 'QO%'";
	//"select 'MQO' || nextval('quotation_seq') as Quotation";

	 /*"SELECT CASE WHEN MAX(quotation_no) IS NULL THEN 'MQO'||'00001' ELSE rpad(MAX(quotation_no),4,'MQO')|| lpad(cast(cast((SUBSTRING(MAX(quotation_no),5)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(quotation_no),5)) as int)+1 as text))>4 then length(cast(cast((SUBSTRING(MAX(quotation_no),4)) as int)+1 as text)) else 4  end),'0') END AS Quotation"
		+ " FROM Quotation where Quotation_no like 'MQO%' ";*/
			" select 'DQO' || lpad( (coalesce(max( substring(quotation_no, 4)::int),0)+1)::text,5,'0') Quotation from debit_quotation quotation where quotation_no like 'DQO%' ";


	public static String CHECK_QUOTATION_EXISTS="select count(*) from debit_quotation where quotation_no=?";
	
	public static String insertQuotationQuery = "insert into debit_quotation("
			+ " quotation_no,quotation_dt,mlo_id,remarks,currency,rate,created_by,created_dt,active,"
			+ "Vessel,voyage,quotation_type,old_quotation_no,all_in_rate,is_private,tendor_share,container_type,sub_slot,quot_teus)" + " values(?,to_date(?,'dd-mm-yy'),?,?,?,?,?, now(),?,?,?,?,?,?,?,?,?,?,?) ";

	public static String updateQuotationQuery = "update debit_quotation set quotation_dt=to_date(?,'dd-mm-yy'),"
			+ " mlo_id=?,remarks=?,currency=?,rate=?,modified_by=?,modified_dt=now(),active=?,"
			+ "quotation_type=?,vessel=?,voyage=?,all_in_rate=?,is_private=?,tendor_share=?,container_type=?,sub_slot = ?,quot_teus=? where quotation_no=?";

	public static String findSurchargeCode = "select sur_code from surcharge_master where TRIM(sur_name)=upper(TRIM(?))";

	public static String findcontainerId = " select container_type_id," + " container_type from container_type where  container_type=upper(?) ";

	public static String insertQuotationChargesQuery = " insert into debit_quotation_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " CONTAINER_TYPE_ID,SURCHARGE_ID,RATE) values (?,?,?,?,?) ";

	public static String insertQuotationChargesQuery_New = " insert into debit_quotation_CONTAINER_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,TRANS_PORT_ID,NIL_VAL) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String insertQuotationChargesQueryTrans = " insert into debit_quotation_CHARGES_TRANS (QUOTATION_NO,QPP_ID,"
			+ " CONTAINER_TYPE_ID,SURCHARGE_ID,RATE,trans_port_id) values (?,?,?,?,?,?) ";

	public static String insertQuotationPortPair = " insert into " + " debit_quotation_port_pair(qpp_id,QUOTATION_NO,"
			+ " transshipment_flag,pol,pod,pot,sector,freight_status,"
			+ " valid_from,valid_till,shipper_id,terms_of_shipment,payment_center,remarks,SLOTLOSS,phc_payer,thc_jea_payer,thc_uqr_payer,thc_qahmd_payer,lumpsum_qty1,"
			+ "lumpsum_qty2,lumpsum_qty3,lumpsum_rate1,lumpsum_rate2,lumpsum_rate3,active,is_trans,pricing_remarks,mt_monitor_payer) values	(?,?,?,?,?,?,?,?,"
			+ " to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Y',?,?,?)";

	public static String GET_CHARGES = "  select QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45  from (select  QUOTATION_NO,QPP_ID," + " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45"
			+ " from debit_quotation_CONTAINER_CHARGES qc ," + " surcharge_master sm WHERE QUOTATION_NO=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE) a ";

	public static String GET_CHARGES_SUR = "  select distinct QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45 ,R20,R40,OOG20,OOG40,RI20,RI40,NIL_VAL,trid from (select  sm.trid,QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,coalesce(NIL_VAL,'') NIL_VAL" + " from debit_quotation_CONTAINER_CHARGES qc ,"
			+ " surcharge_master sm WHERE QUOTATION_NO=?  and QPP_ID=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE ) a order by trid ";

	public static String GET_QUOTAT_SURCHADEFAULT = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='N' order by TRID ";

	public static String fetchQuotHeader = "select a.is_prmoc, a.quot_teus as teus,m.mlo_short_name as slotname,c.mlo_Type as mloType,a.sub_slot , a.verify_flag,a.container_type,null_or_empty(a.tendor_share,'0') as tendor_share,is_private, coalesce(GET_EMPNAME(cust_rate_req.CREATED_BY),'')   as ratereq_create_by,coalesce(to_char(cust_rate_req.CREATED_DT,'dd/MM/yyyy'),'') ratereq_create_dt,a.all_in_rate,a.RATE,a.quotation_type,coalesce(GET_EMPNAME(a.CREATED_BY),'') CREATED_BY , "
			+ "  coalesce(to_char(a.CREATED_DT,'dd/MM/yyyy'),'') CREATED_DT,coalesce(GET_EMPNAME(a.MODIFIED_BY),'') MODIFIED_BY, "
			+ "  coalesce(to_char(a.MODIFIED_DT,'dd/MM/yyyy'),'') MODIFIED_DT,to_char(a.quotation_dt,'dd/mm/yyyy') quotation_dt, "
			+ "  a.remarks,c.mlo_short_name,c.mlo_code,c.mlo_name,c.mlo_ADDRESS || ',' || c.mlo_ADDRESS1 as mloaddress,d.currency_code, "
			+ "  d.currency_name,'' as payer,a.quotation_type,a.Vessel,a.voyage,vm.vessel_name,c.MLO_CREDIT_LIMIT,a.APPROVED_BY,a.old_quotation_no "
			+ "  from debit_quotation a  left join mlo_master c  on a.mlo_id=c.mlo_code left join   mlo_master    m on a.sub_slot = m.mlo_code   "
			+ "   left join currency_master d on a.currency=d.currency_code left join vessel_master vm on vm.vessel_code =a.vessel"
			+ "  left join cust_rate_req on  cust_rate_req.quotation_no= a.old_quotation_no  where  a.QUOTATION_NO = ?";
	
	public static String fetchPortPairView = "select a.pricing_remarks, a.thc_qahmd_payer,coalesce(is_trans,'N') is_trans,thc_jea_payer,thc_uqr_payer,"
			+ "thcjea.payer_short_name thcjea_payer_name,thcuqr.payer_short_name thcuqr_payer_name,"
			+ "case when  a.thc_qahmd_payer is null or a.thc_qahmd_payer ='' then '' else get_payer_shortname(a.thc_qahmd_payer) end thcqahmdpayername ,a.qpp_id, a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, to_char(a.valid_till,'dd/mm/yyyy') validtill,a.pol as loading, "
			+ "   a.pod as departure,TERMS_OF_SHIPMENT,sector,sm.sector_name,active,a.pot as transhipment,m.payer_short_name "
			+ "   as payer,m.payer_name as payername,a.shipper_id,coalesce(substr(coalesce(a.remarks,''),0, "
			+ "   (case WHEN strpos(substr(a.remarks, 1),'<>')=0 THEN length(coalesce(a.remarks,'')) ELSE "
			+ "   strpos(substr(a.remarks, 1),'<>')-1 END)+1),'') remarks,(case WHEN strpos(substr(a.remarks, 1),'<>')=0 or a.remarks "
			+ "   is null THEN '' ELSE substr(a.remarks,strpos(substr(a.remarks, 1),'<>')) END) updation_history, a.payment_center, "
			+ "   com.PAYMENT_COUNTRY as location,m.payer_ADDRESS || ',' || m.payer_ADDRESS1 as payeraddress,a.SLOTLOSS,a.phc_payer,phc.payer_short_name phcpayername, "
			+ "  a.lumpsum_qty1,a.lumpsum_qty2,a.lumpsum_qty3,a.lumpsum_rate1,a.lumpsum_rate2,a.lumpsum_rate3,a.mt_monitor_payer,monfee.payer_short_name mtpayername, (select location_name from location_master where location_code = m.payer_location) as payerLocation from "
			+ "    debit_quotation_port_pair a left join payer_master m  on a.Shipper_id=m.payer_code  left join sector_master sm "
			+ "    on a.SECTOR = sm.SECTOR_CODE    left join payer_master phc on a.phc_payer=phc.payer_code"
			+ "   left join payment_master com on com.payment_CODE=m.payment_center_country "
			+ "  left join  payer_master thcjea on thcjea.payer_code=thc_jea_payer "+
			 "  left join  payer_master monfee on monfee.payer_code=a.mt_monitor_payer "+
				"  left join  payer_master thcuqr on thcuqr.payer_code=thc_uqr_payer where  a.QUOTATION_NO = ?   ";

	public static String quotationChargesQuery = "  select chargekey,sum(value) value from (select qc.QPP_ID || '$$' ||sm.sur_name || '$$' || "
			+ " ct.CONTAINER_TYPE_ID as chargekey,nvl(qc.rate,0) value" + " from debit_quotation_CHARGES qc, container_type ct, "
			+ " surcharge_master sm WHERE QUOTATION_NO=? " + " and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID"
			+ " =sm.SUR_CODE) a group by chargekey";

	public static String editquotationChargesQuery = "select chargekey, value from (select qc.QPP_ID || '$$' || sm.sur_name || '$$' ||  ct.CONTAINER_TYPE_ID  as chargekey,nvl(qc.rate,0) value from debit_quotation_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE) a ";

	public static String existsurcharge = "select count(*) "
			+ "  from (select sur_code,sur_name "
			+ "   from debit_quotation_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and sur_code=? and  qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE  and DEFAULT_VALUE='N' ) a ";

	public static String editquotationChargQuery = "select sur_code,sur_name "
			+ "  from (select sur_code,sur_name "
			+ "   from debit_quotation_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE  and DEFAULT_VALUE='N' ) a ";

	public static String getSurcharge_Defalut = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='Y' order by TRID ";

	public static String getSurcharge_NDefalut = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='N' order by TRID ";

	public static String deletePOT = " delete from debit_quotation_pot " + " where  quotation=? ";

	public static String deleteCharges = " delete from debit_quotation_CONTAINER_CHARGES " + " where "
			+ "(QUOTATION_NO,qpp_id) in (select  QUOTATION_NO,qpp_id  from debit_quotation_port_pair where  QUOTATION_NO = ? and active='Y') ";

	public static String deletePortPair = " delete from debit_quotation_port_pair where QUOTATION_NO = ? and active='Y' ";

	public static String deleteQuotation = "update debit_quotation set active='N',modified_by=?,modified_dt=now()" + " where QUOTATION_NO = ? ";
	
	public static String invalidportpair = "update debit_quotation_port_pair set active='N' ,remarks=concat(remarks,'Inactive port pair'||?)  where QUOTATION_NO = ? and qpp_id=? ";

	public static String quotationPot = "select * from debit_quotation_pot where quotation=? and qpp_id=?";

	public static String Check_mlo_code = "select mlo_code from mlo_master where MLO_ACTIVE='Y' and  mlo_short_name=? ";

	public static String Check_mlo_Payer_code = "select payer_code,payer_short_name,payer_name,location as payment_center,payer_master.payer_ADDRESS || ',' || payer_master.payer_ADDRESS1 as payeraddress  from mlo_master_dtl"
			+ " left join payer_master on payer_master.payer_code=mlo_master_dtl.payer_id  "
			+ " left join company_master on  payer_master.payment_center_country =company_code "

			+ "   where   payer_master.payer_active='Y' and mlo_master_dtl.mlo_code=? and (payer_short_name=? or payer_name=?) and  payer_code is not null";

	/*
	 * "select payer_code,payer_short_name,payer_name,location as payment_center,payer_master.payer_ADDRESS || ',' || payer_master.payer_ADDRESS1 as payeraddress  from mlo_master_dtl"
	 * +
	 * " left join payer_master on payer_master.payer_code=mlo_master_dtl.payer_id  "
	 * +
	 * " left join company_master on  payer_master.payment_center_country =company_code "
	 * + " Inner join port_master pm on mlo_master_dtl.port_code=pm.port_code" +
	 * "   where " +
	 * "	   pm.port_ISO_code in(select port_ISO_code from port_master where port_code=? )  and mlo_master_dtl.mlo_code=? and (payer_short_name=? or payer_name=?) and  payer_code is not null"
	 * ;
	 */
	public static String checkcurrency = "select CURRENCY_CODE,CURRENCY_DEFAULT from currency_master where CURRENCY_CODE=?";

	public static String checksector = "select sector_code from sector_master where (sector_name=? or sector_code=?)";
	public static String checksectorcode = "select sector_code from sector_master where sector_code=?";

	public static String checkport = "select port_code from port_master where port_code=?";

	public static String checksurcharge = "select sur_code from surcharge_master where SUR_NAME=?";

	public static String PAYMENT_CENTER = "select COMPANY_CODE, LOCATION from company_master";
	public static String GET_LAST_QUOTATION = "select distinct  a.QUOTATION_NO,a.SURCHARGE_ID,a.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45,a.POL,a.POD,a.MLO_ID,a.QPP_ID  from  "
			+ " ("
			+ " select  Q.QUOTATION_NO,Q.CREATED_DT,QCC.SURCHARGE_ID,s.SUR_NAME,QCC.M20,QCC.M40,QCC.M45,QCC.D20,QCC.D40,QCC.D45,QPP.POL,QPP.POD,Q.MLO_ID,QPP.QPP_ID from"
			+ " debit_QUOTATION_CONTAINER_CHARGES  QCC ,debit_QUOTATION_PORT_PAIR QPP,QUOTATION Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and q.active='Y' ) a"
			+ " Inner join "
			+ " ("
			+ " select Max(Q.QUOTATION_NO) QUOTATION_NO ,QPP.POL,QPP.POD,Q.MLO_ID,Min(QPP.QPP_ID) QPP_ID from"
			+ " debit_QUOTATION_CONTAINER_CHARGES  QCC ,debit_quotation_PORT_PAIR QPP,debit_quotation Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and q.active='Y' group by QPP.POL,QPP.POD,Q.MLO_ID"
			+ " ) b on a.QUOTATION_NO=b.QUOTATION_NO and a.POL=b.POL and a.POD=b.POD and a.MLO_ID=b.MLO_ID  and a.QPP_ID=b.QPP_ID";
	public static String GET_LAST_QUOTATION_EDIT = "select distinct  a.QUOTATION_NO,a.SURCHARGE_ID,a.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45,a.POL,a.POD,a.MLO_ID,a.QPP_ID  from  "
			+ " ("
			+ " select  Q.QUOTATION_NO,Q.CREATED_DT,QCC.SURCHARGE_ID,s.SUR_NAME,QCC.M20,QCC.M40,QCC.M45,QCC.D20,QCC.D40,QCC.D45,QPP.POL,QPP.POD,Q.MLO_ID,QPP.QPP_ID from"
			+ " debit_quotation_CONTAINER_CHARGES  QCC ,debit_quotation_PORT_PAIR QPP,debit_quotation Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and qpp.active='Y' and QPP.QUOTATION_NO<>?) a"
			+ " Inner join "
			+ " ("
			+ " select Max(Q.QUOTATION_NO) QUOTATION_NO ,QPP.POL,QPP.POD,Q.MLO_ID,Min(QPP.QPP_ID) QPP_ID from"
			+ " debit_quotation_CONTAINER_CHARGES  QCC ,debit_quotation_PORT_PAIR QPP,debit_quotation Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and qpp.active='Y' and QPP.QUOTATION_NO<>? group by QPP.POL,QPP.POD,Q.MLO_ID"
			+ " ) b on a.QUOTATION_NO=b.QUOTATION_NO and a.POL=b.POL and a.POD=b.POD and a.MLO_ID=b.MLO_ID  and a.QPP_ID=b.QPP_ID";
	
	public static String GET_JV="select distinct  trid,a.JV_TARIFF_NO,a.SURCHARGE_ID,Surcharge_master.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45 from JV_TARIFF_CONTAINER_CHARGES a ,Surcharge_master"
			+ " where a.SURCHARGE_ID=Surcharge_master.SUR_CODE  and a.JV_TARIFF_NO||a.JVT_ID "
	+ "in (select jv_number from getjvcheck(?,?,?,?,?,'','',?))  order by trid";
	
	public static String GET_JV_VOYAGE="select distinct  trid,a.JV_TARIFF_NO,a.SURCHARGE_ID,Surcharge_master.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45 from JV_TARIFF_CONTAINER_CHARGES a ,Surcharge_master"
			+ " where a.SURCHARGE_ID=Surcharge_master.SUR_CODE  and  a.JV_TARIFF_NO||a.JVT_ID "
	+ "in (select jv_number from getjvcheck_oneoff(?,?,?,?,?,?,?,?))  order by trid";
	
	
	public static String GET_JV_QUOTATION = " select distinct  trid,a.JV_TARIFF_NO,a.SURCHARGE_ID,a.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45,a.POL,a.POD,a.customer,a.JVT_ID "
			+ " from   ( "
			+ " select  trid,Q.JV_TARIFF_NO,Q.CREATED_DT,QCC.SURCHARGE_ID,s.SUR_NAME,QCC.M20,QCC.M40,QCC.M45,QCC.D20,QCC.D40,QCC.D45,QPP.POL,"
			+ " QPP.POD,Q.customer,QPP.JVT_ID from JV_TARIFF_CONTAINER_CHARGES  QCC ,JV_TARIFF_PORT_PAIR QPP,JV_TARIFF Q,Surcharge_master s,mlo_master m"
			+ " where QCC.JV_TARIFF_NO=QPP.JV_TARIFF_NO and QPP.JVT_ID = QCC.JVT_ID  and QCC.SURCHARGE_ID=s.SUR_CODE and (m.mlo_code=customer or mlo_category=customer)"
			+ " and Q.JV_TARIFF_NO=QPP.JV_TARIFF_NO   and  Q.JV_TARIFF_NO not like 'JVTC%' and  get_port_iso(QPP.POL)=get_port_iso(?) and get_port_iso(QPP.POD) =get_port_iso(?) and m.mlo_code=? and Q.active='Y'  and (is_tbl is null  or is_tbl =false) "
			+ " and (valid_from::DATE, COALESCE(valid_till,now()::DATE)) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and (vessel is null or vessel='') and (voyage is null or voyage='') )  a Inner join"
			+ "  ( select  max(qpp.JVT_ID||'-'||Q.JV_TARIFF_NO ) JV_TARIFF_NO from JV_TARIFF_CONTAINER_CHARGES  "  /*,QPP.POL,QPP.POD,Q.customer*/
			+ "  QCC ,JV_TARIFF_PORT_PAIR QPP,JV_TARIFF Q,Surcharge_master s,mlo_master m where QCC.JV_TARIFF_NO=QPP.JV_TARIFF_NO and "
			+ " QPP.JVT_ID = QCC.JVT_ID  and QCC.SURCHARGE_ID=s.SUR_CODE and Q.JV_TARIFF_NO=QPP.JV_TARIFF_NO and (m.mlo_code=customer or mlo_category=customer)  "
			+ "and Q.JV_TARIFF_NO not like 'JVTC%' and (is_tbl is null  or is_tbl =false) and  get_port_iso(QPP.POL)=get_port_iso(?) and get_port_iso(QPP.POD) =get_port_iso(?) and m.mlo_code=?  and slot='BA1000'  and (valid_from::DATE, COALESCE(valid_till,now())::DATE) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and Q.active='Y' and (vessel is null or vessel='') and (voyage is null or voyage='') "
			+ " ) b " /*QPP.POL,QPP.POD,Q.customer ,*/
			+ " on a.JVT_ID||'-'||a.JV_TARIFF_NO=b.JV_TARIFF_NO   order by trid "; /* and a.POL=b.POL and a.POD=b.POD and a.customer=b.customer */
	
	
	public static String GET_JV_QUOTATION_VOY = " select distinct  trid,a.JV_TARIFF_NO,a.SURCHARGE_ID,a.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45,a.POL,a.POD,a.customer,a.JVT_ID "
			+ " from   ( "
			+ " select  trid,Q.JV_TARIFF_NO,Q.CREATED_DT,QCC.SURCHARGE_ID,s.SUR_NAME,QCC.M20,QCC.M40,QCC.M45,QCC.D20,QCC.D40,QCC.D45,QPP.POL,"
			+ " QPP.POD,Q.customer,QPP.JVT_ID from JV_TARIFF_CONTAINER_CHARGES  QCC ,JV_TARIFF_PORT_PAIR QPP,JV_TARIFF Q,Surcharge_master s,mlo_master m"
			+ " where QCC.JV_TARIFF_NO=QPP.JV_TARIFF_NO and QPP.JVT_ID = QCC.JVT_ID  and QCC.SURCHARGE_ID=s.SUR_CODE and (m.mlo_code=customer or mlo_category=customer)"
			+ " and Q.JV_TARIFF_NO=QPP.JV_TARIFF_NO   and  Q.JV_TARIFF_NO not like 'JVTC%' and get_port_iso(QPP.POL)=get_port_iso(?) and get_port_iso(QPP.POD) =get_port_iso(?) and m.mlo_code=? and Q.active='Y'  and (is_tbl is null  or is_tbl =false)  and voyage=?   and (valid_from::DATE, COALESCE(valid_till,now())::DATE) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)) a Inner join"
			+ "  ( select  max(qpp.JVT_ID||'-'||Q.JV_TARIFF_NO ) JV_TARIFF_NO from JV_TARIFF_CONTAINER_CHARGES  "  /*,QPP.POL,QPP.POD,Q.customer*/
			+ "  QCC ,JV_TARIFF_PORT_PAIR QPP,JV_TARIFF Q,Surcharge_master s,mlo_master m where QCC.JV_TARIFF_NO=QPP.JV_TARIFF_NO and "
			+ " QPP.JVT_ID = QCC.JVT_ID  and QCC.SURCHARGE_ID=s.SUR_CODE and (m.mlo_code=customer or mlo_category=customer) and Q.JV_TARIFF_NO=QPP.JV_TARIFF_NO   and Q.JV_TARIFF_NO not like 'JVTC%' and  get_port_iso(QPP.POL)=get_port_iso(?) and get_port_iso(QPP.POD) =get_port_iso(?) and m.mlo_code=?  and slot='BA1000'   and voyage=? and (is_tbl is null  or is_tbl =false)  and (valid_from::DATE, COALESCE(valid_till,now())::DATE) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and Q.active='Y'"
			+ " ) b " /*QPP.POL,QPP.POD,Q.customer ,*/
			+ " on a.JVT_ID||'-'||a.JV_TARIFF_NO=b.JV_TARIFF_NO   order by trid "; /* and a.POL=b.POL and a.POD=b.POD and a.customer=b.customer */


	public static String CHECK_SECTOR_PORT_EXISTS = "select distinct port_id from sector_port " + "where sector_id = ? and port_id=?";

	public static String BULK_NEW_CREAT_QUOT = "INSERT " + "INTO debit_quotation " + "  ( "
			+ "    QUOTATION_NO,  QUOTATION_DT,   MLO_ID,    SHIPPER_ID,    REMARKS, " + "    CURRENCY,    RATE,    CREATED_BY,    CREATED_DT,   "
			+ "    ACTIVE,    REF_FILE_NAME, " + "    NO_OFTRANS_PORTS,    QUOTATION_TYPE,    VESSEL,    VOYAGE,   PAYMENT_CENTER " + "  ) "
			+ " select   ?,  now(),   MLO_ID,    SHIPPER_ID,    CONCAT(remarks,?), "
			+ "    CURRENCY,    RATE,    ?,    now(),       ACTIVE,    REF_FILE_NAME, "
			+ "    NO_OFTRANS_PORTS,    QUOTATION_TYPE,    VESSEL,    VOYAGE,   PAYMENT_CENTER  from QUOTATION where QUOTATION_NO=?";

	public static String BULK_NEW_CREAT_QUOT_PORT_PAIR = "INSERT " + "INTO debit_quotation_PORT_PAIR " + "  ( "
			+ "    QPP_ID,    QUOTATION_NO,    TRANSSHIPMENT_FLAG,    POL,    POD,    POT,    SECTOR,    FREIGHT_STATUS,    VALID_FROM, "
			+ "    VALID_TILL,    ACTIVE,    SLOTLOSS,    POT_2,    TERMS_OF_SHIPMENT,    SHIPPER_ID,    PAYMENT_CENTER,    REMARKS " + "  ) "
			+ " select "
			+ "   QPP_ID,    ?,    TRANSSHIPMENT_FLAG,    POL,    POD,    POT,    SECTOR,    FREIGHT_STATUS,    to_date(?,'dd-mm-yyyy'), "
			+ "    to_date(?,'dd-mm-yyyy'),    ACTIVE,    SLOTLOSS,    POT_2,    TERMS_OF_SHIPMENT,    SHIPPER_ID,    PAYMENT_CENTER,    REMARKS "
			+ "    from debit_quotation_PORT_PAIR where QUOTATION_NO =? and  QPP_ID=?";

	public static String BULK_NEW_CREAT_QUOT_CHARGE = "INSERT " + "INTO debit_quotation_CONTAINER_CHARGES " + "  ( "
			+ "    QUOTATION_NO,QPP_ID,SURCHARGE_ID,M20, " + "    M40,M45,D20,D40,D45,R20,R40,OOG20, " + "    OOG40,RI20,RI40,TRANS_PORT_ID, "
			+ "    TYPE_LOAD_DIS " + "  ) " + " select  ?,QPP_ID,SURCHARGE_ID,M20, " + "    M40,M45,D20,D40,D45,R20,R40,OOG20, "
			+ "    OOG40,RI20,RI40,TRANS_PORT_ID, " + "    TYPE_LOAD_DIS  from debit_quotation_CONTAINER_CHARGES  where QUOTATION_NO=? and QPP_ID=?";

	public static String BULK_MODIFICATION = "update debit_quotation_port_pair set valid_till=to_date(?,'dd-mm-yyyy') ,remarks=?  where "
			+ " quotation_no=? and qpp_id=? and valid_from <= to_date(?,'dd-mm-yyyy')";
	
	public static String BULK_MODIFICATION_SIN = "update debit_quotation_port_pair set valid_till=to_date(?,'dd-mm-yyyy') ,remarks=concat(?, remarks)  where "
			+ " quotation_no=? and qpp_id=?  and valid_from <= to_date(?,'dd-mm-yyyy')";

	public static String UPDATE_REMARKS_BULK = "update debit_quotation set remarks=?,modified_by=?,modified_dt=now()  where quotation_no=?";
	
	public static String UPDATE_REMARKS_BULK_SIN = "update debit_quotation set remarks=concat(?, remarks),modified_by=?,modified_dt=now()  where quotation_no=?";


	public static String checkingquots = "select     to_char(max(sailing_dt),'dd/mm/yyyy') invoicedt,quotation_no  from QuotwithInvoiceMatch where quotation_no=? AND POL=? AND POD=? group by quotation_no";

	public static String CUSTOMER_EMAIL = "select MLO_FINANCE_EMAIL from mlo_master  where MLO_FINANCE_EMAIL is not null and  mlo_code = ?";
	
	public static String UPDATE_PREVIOUS_QUOTATION="update debit_quotation_port_pair set  active='N',override_quotation=?,remarks=CONCAT(remarks,?)    "
			+ "  where (quotation_no,qpp_id) in ( "
			+ " select quotation_port_pair.quotation_no as quotation_no,quotation_port_pair.qpp_id as qpp_id from debit_quotation as quotation ,debit_quotation_port_pair as quotation_port_pair where "
			+ "  quotation_port_pair.quotation_no=quotation.quotation_no and quotation_port_pair.active='Y'  "
			+ "  and coalesce(quotation_port_pair.sector,'')=? and quotation_port_pair.pol=? and quotation_port_pair.pod=? and quotation_port_pair.shipper_id=? "
			+ "   and quotation.mlo_id=? and quotation.quotation_type=? and quotation.quotation_no <> ? and (quotation_port_pair.valid_from, quotation_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and is_trans=? and null_or_empty(all_in_rate,'N')=?";
	
	public static String QUOTATION_VALIDITY="select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) customer,qpp.quotation_no from debit_quotation q,debit_quotation_port_pair qpp where q.quotation_no=qpp.quotation_no  and upper(q.quotation_type)=upper(?) "+
" and mlo_id=? and qpp.shipper_id =? and qpp.terms_of_shipment=? and pol=? and pod=?  "+
"   and (valid_from, valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  "+
"   and q.active='Y' and qpp.active='Y' and qpp.sector=? and null_or_empty(q.all_in_rate,'N')=? and coalesce(substr(coalesce(QPP.remarks,q.REMARKS),0,  (case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>') =0  THEN length(coalesce(QPP.remarks,q.REMARKS)) ELSE  strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')-1 END)),'') like ";
	
	public static String QUOTATION_VALIDITY_SIN= " select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) customer,debit_quotation_port_pair.quotation_no from debit_quotation,debit_quotation_port_pair  where "
			+ "  debit_quotation_port_pair.quotation_no=debit_quotation.quotation_no and debit_quotation_port_pair.active='Y'  "
			+ "  and coalesce(debit_quotation_port_pair.sector,'')=? and debit_quotation_port_pair.pol=? and debit_quotation_port_pair.pod=? and debit_quotation_port_pair.shipper_id=? "
			+ "   and debit_quotation.mlo_id=? and debit_quotation.quotation_type=?  and (debit_quotation_port_pair.valid_from, debit_quotation_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and is_trans=? and null_or_empty(all_in_rate,'N')=?";
	
	public static String GET_PORT_PAIR_EXIST="select coalesce(max(qpp_id),0) as qpp_id from  debit_quotation_port_pair   where quotation_no=?  ";
			
	public static String GET_IWS_EXISTS="select count(*) from debit_quotation_port_pair where shipper_id ='P00165' and quotation_no =?";
	
	public static String CHECK_PAYER="select payer_code,payer_active from payer_master where payer_short_name=? or payer_name=?   ";
	
	public static String INSERT_FILES="insert into debit_quotation_files(quotation_no,file_name,file_path) values(?,?,?)";
	
	public static String deleteFiles="delete from  debit_quotation_files where quotation_no=?";
	
	public static String GET_Files="select * from debit_quotation_files where quotation_no=?";
	
	public static String RATE_QUOT_COMP="select distinct * from vw_rate_quot_comp(?)";
	
	public static String RATE_QUOT_COMP_SIN="select distinct * from vw_rate_quot_comp_sin(?)";
	
	public static String QUOTATION_PAYER_SIN= " select get_payer_shortname(quotation_port_pair.shipper_id) payer,to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) customer,quotation_port_pair.quotation_no,quotation_port_pair.qpp_id from debit_quotation quotation,debit_quotation_port_pair quotation_port_pair  where "
			+ "  quotation_port_pair.quotation_no=quotation.quotation_no and quotation_port_pair.active='Y'  "
			+ "  and coalesce(quotation_port_pair.sector,'')=? and quotation_port_pair.pol=? and quotation_port_pair.pod=? and quotation_port_pair.shipper_id not in (?) "
			+ "   and quotation.mlo_id=? and quotation.quotation_type=?    and is_trans=? and null_or_empty(all_in_rate,'N')=?";
	
	public static String OF_RATE_QUOT_COMP_SIN="select distinct * from vw_of_rate_comp_new_old_quot(?,?,?,?)";
	
	public static String UPDATE_VERIFY_QUOT="update debit_quotation set verify_flag=?,VERIFIED_BY=?,VERIFIED_dt=now() where quotation_no=?";

	public static String getSubSlot = "select mlo_code ,mlo_short_name  from mlo_master where is_sub_slot = 'Y'  and MLO_active='Y'    order by mlo_short_name";
	
	public static String INSERT_TRADE_LOG="	insert into trade_note_mail (mail_subject,emailid,sent_by,sent_date,mail_content,customer,category) values (?,?,?,now(),?,?,?)";
	
	public static String GET_TRADE_LOG=" select subject,emailid,sentBy,custcategory,array_to_string(array_agg(distinct null_or_empty(mlo_short_name,'')), ',') customer  from (select  replace(regexp_split_to_table(customer,','),'''','') mlo,mail_subject subject,emailid emailId,sent_by sentBy,category custcategory from trade_note_mail) "
+ " a left join mlo_master on a.mlo=mlo_code  group by subject,emailid,sentBy,custcategory ";

	public static String Update_BULK_Comment = "update debit_quotation_port_pair set  pricing_remarks =?  where "
			+ " quotation_no=? and qpp_id=? and valid_from <= to_date(?,'dd-mm-yyyy')";
	
	public static String GET_EMAIL_ID = "select array_to_string(array_agg(distinct null_or_empty(mail_id,'')), ',') as  emailid,mlo_name as customer,mlo_category custcategory from mlo_master left join email_bank "
	 +"  on mlo_code=customer_name where mlo_code =? group by mlo_name,mlo_category";

	public static String old_Quot = "select old_quotation_no from debit_quotation where quotation_no = ?";
	public static String checkPrsnc_crr = "select count(*) from CUST_RATE_REQ where quotation_no = ?";
	public static String CRR_inactive = "update CUST_RATE_REQ_PORT_PAIR set active = 'N' where quotation_no = ?";
	
	
	public static String subslotcount ="select count(mlo_code) from mlo_master where mlo_short_name=? and is_sub_slot = 'Y'  and MLO_active='Y'";
	
	public static String subslotCode ="select mlo_code from mlo_master where mlo_short_name=? and is_sub_slot = 'Y'  and MLO_active='Y'";

	public static final String GET_QUOT_SUR = "select distinct surcharge_id from debit_quotation_container_charges where quotation_no=?  order by surcharge_id";
	
	public static final String GET_INV_HDR = "select sh.invoice_no invoiceNo,to_char(now(),'dd/mm/yyyy') debitNoteDate,to_char(sh.invoice_dt,'dd/mm/yyyy') invoiceDate,customer,agent acctHeadName,get_payer_account_code(agent) payerCode,currency currencyCode,exchange_rate exchangeRate,si_company_code companyCode,bl_no blNo,voyage,vessel vesselCode,get_inv_pol(sh.invoice_no) newPol,get_inv_fpod(sh.invoice_no) newPod,get_sector(voyage) sectorCode from singleinvoice_hdr sh join singleinvoice_bl_dtl sbd using(invoice_no) where sh.invoice_no=?";

	public final static String quoteChargesNew = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  debit_QUOTATION_CONTAINER_CHARGES qc,debit_quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND (QPP.POD = ? or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? ";
//			+ " UNION ALL "
//			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
//			+ " from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
//			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=? "
//			+ " UNION "
//			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
//			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
//			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
//			+ "from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
//			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
//			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
//			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or  QPP.POL = 'AEKLF') "
//			+ "and qc.SURCHARGE_ID=?)";
	
	public final static String quoteChargesNewSector = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  debit_QUOTATION_CONTAINER_CHARGES qc,debit_quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND (QPP.POD = ? or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? and QPP.sector = ? ";
//			+ " UNION ALL "
//			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
//			+ " from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
//			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=? and QPP.sector = ? "
//			+ " UNION "
//			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
//			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
//			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
//			+ "from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
//			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
//			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
//			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or  QPP.POL = 'AEKLF') "
//			+ "and qc.SURCHARGE_ID=?)";
	
	public final static String getQuotSector = "select distinct sector from debit_QUOTATION_PORT_PAIR where quotation_no = ? " +
			" and POL = ? and pod = ? and sector = ? ";
	
	public static final String GET_D_QUOTE_LIST = "select distinct quotation_no as id,quotation_no as text from debit_quotation q join debit_quotation_port_pair qpp using(quotation_no)  where qpp.active='Y' and q.active='Y' order by quotation_no ";
	
	public final static String surchargeNew = "select surcharge_id from (select distinct qc.surcharge_id from debit_quotation_container_charges qc, debit_quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and qpp.pol=get_inv_pol(?) and qpp.pod=get_inv_fpod(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " ) as temp order by surcharge_id";
	
	public final static String containerQtyNew = "select sum(M20) M20,sum(M40) M40,sum(M45) M45,sum(D20) D20,sum(D40) D40,sum(D45) D45,sum(R20) R20,sum(R40) R40,sum(OOG20) OOG20,sum(OOG40) OOG40,sum(RI20) RI20,sum(RI40) RI40,sum(DI20) DI20,sum(DI40) DI40,sum(MI20) MI20,sum(MI40) MI40,sum(FLEXI_20) FLEXI_20,sum(FLEXI_40) FLEXI_40,sum(IMCO_20) IMCO_20,sum(IMCO_40) IMCO_40,sum(OOG_SLOT_LOSS) OOG_SLOT_LOSS,get_loading(get_bl_by_inv(?)) LOADING_ID,get_loading_spl_invno(?) special,(sum(M20)+sum(m40)+sum(m45)+sum(d20)+sum(d40)+sum(d45)+sum(r20)+sum(r40)+sum(oog20)+sum(oog40)+sum(flexi_20)+sum(flexi_40)+sum(imco_20)+sum(imco_40)+sum(oog_slot_loss)) tot_cont from LOADING_SUMMARY L, BILL_OF_LADING_HDR B where  B.LOADING_NO = L.LOADING_ID and B.BL_NO in(select unnest(string_to_array(bl_no||','||null_or_empty(other_bl,''), ',')) from singleinvoice_bl_dtl  where invoice_no  =?)  ";
	
	public final static String DI20DI40ValueQuery = "select lo.DI20,lo.DI40,lo.mi20,lo.mi40,lo.FLEXI_20,lo.FLEXI_40,lo.IMCO_20,lo.IMCO_40,lo.RI20,lo.RI40,lo.OOG20,lo.OOG40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.DI45,lo.REMARKS,lo.SPECIAL,lo.pol,lo.fpod,get_sector(lo.voyage_id) sector,bl.bl_no,to_char( lo.sailing_dt,'dd/mm/yyyy') sailing_dt,lo.mlo from LOADING_SUMMARY lo,bill_of_lading_hdr bl where bl.BL_NO =get_bl_by_inv(?) and bl.LOADING_NO=lo.LOADING_ID";
	
	public final static String getBlSectorCompany = "select s.sec_company_code from voyage v, bill_of_lading_hdr h,sector_master s where v.voyage_id = h.voyage and v.sector_id = s.sector_code and h.bl_no = get_bl_by_inv(?) ";
	
	public final static String getTHCRate = "select sum(coalesce(M20,0)) as M20, sum(coalesce(M40,0)) as M40,sum(coalesce(M45,0)) as M45, " +
			" sum(coalesce(D20,0)) as D20, sum(coalesce(D40,0)) as D40, sum(coalesce(D45,0)) as D45, sur_name as surchargename  from  debit_QUOTATION_CONTAINER_CHARGES qc,debit_quotation_port_pair qpp,surcharge_master " +
			" where qpp.QUOTATION_NO like 'Q%' and qpp.QUOTATION_NO = ? " +
			" and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ?  and sur_code=qc.SURCHARGE_ID  and qc.SURCHARGE_ID= ?   group by sur_name ";

	public final static String oogslotclassquery = "select lo.OOG_SLOT_LOSS from LOADING_SUMMARY lo,bill_of_lading_hdr bl where bl.BL_NO=get_bl_by_inv(?) and bl.LOADING_NO=lo.LOADING_ID";
	
	public final static String getLumpSumRate = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from debit_quotation_port_pair where quotation_no = ? and pol = ? and pod = ? ";
	
	public final static String getLumpSumRateSector = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from debit_quotation_port_pair where quotation_no = ? and pol = ? and pod = ? and sector = ? ";
	
	public static final String GET_thc_payer = "select coalesce(nullif(thc_uqr_payer,''),'') thc_uqr_payer,coalesce(nullif(thc_qahmd_payer,''),'') thc_qahmd_payer,coalesce(nullif(mt_monitor_payer,''),'')  mt_monitor_payer,coalesce(nullif(phc_payer,''),'') phc_payer from debit_quotation_port_pair where quotation_no= ? and pol=? and pod=?";
	
}
