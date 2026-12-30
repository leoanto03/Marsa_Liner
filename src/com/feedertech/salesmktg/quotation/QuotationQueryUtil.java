package com.feedertech.salesmktg.quotation;

public class QuotationQueryUtil {


//	public static String GETCODESTANDARDALL ="select * from (select distinct a.quotation_type quotationType,e.emp_id loginempid, qpp.pod,null_or_empty(verify_flag,'N')  verifyflag, get_payer_shortname(null_or_empty(qpp.shipper_id , a.shipper_id)) payerName,get_company_master_location(sec_company_code) sectorcompany,qpp.terms_of_shipment termsofshipment,QPP.qpp_id,QPP.ACTIVE activeportpair,e.company_code loginuserlocation,case when a.approved_by is null or coalesce(a.approved_by,'')='' then 'N' else 'Y' end  as approveby ,a.quotation_no quotationNo,  to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,QPP.pol,  QPP.pod, b.mlo_short_name||'-'||b.mlo_name mloName, " + 
//			 " CASE WHEN ((SELECT count(*) AS count FROM mlo_category_dtl WHERE mlo_category_dtl.mlo_code = a.mlo_id AND  (QPP.VALID_FROM::date,QPP.VALID_TILL::date) OVERLAPS (CASE WHEN mlo_category_dtl.from_date IS NOT NULL THEN mlo_category_dtl.from_date::date ELSE '2018-01-01'::date  END, CASE WHEN mlo_category_dtl.to_date IS NOT NULL THEN mlo_category_dtl.to_date::date ELSE now()::date END))) > 0 THEN (SELECT mlo_category_dtl.mlo_category FROM mlo_category_dtl WHERE mlo_category_dtl.mlo_code = a.mlo_id AND  (QPP.VALID_FROM::date,QPP.VALID_TILL::date) OVERLAPS (CASE WHEN mlo_category_dtl.from_date IS NOT NULL THEN mlo_category_dtl.from_date::date ELSE '2018-01-01'::date  END, CASE WHEN mlo_category_dtl.to_date IS NOT NULL THEN mlo_category_dtl.to_date::date ELSE now()::date END) order by mlo_category_dtl.to_date desc LIMIT 1) ELSE b.mlo_category END AS mloCategory,"
//			+ " a.created_dt createDate,  coalesce(substr(coalesce(QPP.remarks,A.REMARKS),0,  (case WHEN strpos(substr(coalesce(QPP.remarks,A.REMARKS), 1),'<>') =0  THEN length(coalesce(QPP.remarks,A.REMARKS)) ELSE  strpos(substr(coalesce(QPP.remarks,A.REMARKS), 1),'<>')-1 END)+1),'')   remarks, TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY')  validFrom,   TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill,   QPP.SECTOR sector,case when qfcount>0 then 'Y' else 'N' end attachedfile,  case when ph.quotation_no is null or coalesce(ph.quotation_no,'')='' then 'N' else 'Y' end  as invoiceFlag, coalesce(null_or_empty(a.container_type,'-'),'-') as containerType,null_or_empty(a.tendor_share,'0') as tendershare " + 
//			" from quotation a inner join mlo_master b on  mlo_id = mlo_code  inner join    QUOTATION_PORT_PAIR QPP  on  a.QUOTATION_NO=QPP.QUOTATION_NO left join sector_master on sector_master.sector_code=QPP.SECTOR " + 
//			"  left join employee_master e on e.emp_id= ? " + 
//			"  left join (select distinct quotation_no from proforma_invoice_hdr) ph on ph.quotation_no = a.quotation_no " + 
//			"  left join (select count(*) qfcount,quotation_no from quotation_files group by quotation_no) qf on qf.quotation_no=a.quotation_no " + 
//			"  where  QPP.active='Y'";			 
 
	public static String GETCODESTANDARDALL ="select * from (select   distinct a.quotation_type quotationType,e.emp_id loginempid,qpp.hold_release as holdrelease, qpp.pod,null_or_empty(verify_flag,'N')  verifyflag, get_payer_shortname(null_or_empty(qpp.shipper_id , a.shipper_id)) payerName,get_company_master_location(sec_company_code) sectorcompany,qpp.terms_of_shipment termsofshipment,QPP.qpp_id,QPP.ACTIVE activeportpair,e.company_code loginuserlocation,case when a.approved_by is null or coalesce(a.approved_by,'')='' then 'N' else 'Y' end  as approveby ,a.quotation_no quotationNo,  to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,QPP.pol,  QPP.pod, b.mlo_short_name||'-'||b.mlo_name mloName, b.mlo_category  mloCategory, a.created_dt createDate,  coalesce(substr(coalesce(QPP.remarks,A.REMARKS),0,  (case WHEN strpos(substr(coalesce(QPP.remarks,A.REMARKS), 1),'<>') =0  THEN length(coalesce(QPP.remarks,A.REMARKS)) ELSE  strpos(substr(coalesce(QPP.remarks,A.REMARKS), 1),'<>')-1 END)+1),'')   remarks, TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY')  validFrom,  "
			+ "  TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill,   QPP.SECTOR sector,case when qfcount>0 then 'Y' else 'N' end attachedfile, "
			+ " case when ph.quotation_no is null or coalesce(ph.quotation_no,'')='' then 'N' else 'Y' end  as invoiceFlag, coalesce(null_or_empty(a.container_type,'-'),'-') as containerType,null_or_empty(a.tendor_share,'0') as tendershare,a.vessel,a.voyage   "+ 
			" from "+
            " quotation a inner join cust_rate_req crr on crr.quotation_no=a.old_quotation_no "+ 
            " inner join mlo_master b on  a.mlo_id = b.mlo_code "+
		    " inner join    QUOTATION_PORT_PAIR QPP    on  a.QUOTATION_NO=QPP.QUOTATION_NO "
		    + " left join sector_master on sector_master.sector_code=QPP.SECTOR "+		
            " left join employee_master e on e.emp_id=? "
            + " left join (select distinct quotation_no from proforma_invoice_hdr) ph on ph.quotation_no = a.quotation_no "
            + " left join (select count(*) qfcount,quotation_no from quotation_files group by quotation_no) qf on qf.quotation_no=a.quotation_no "
            + " where  QPP.active='Y' ";			 
 
	public static String GET_QUOTATION = "select distinct quotationNo from ( "
			+ " select  a.quotation_no quotationNo,a.created_dt,sector,a.pol,a.pod  from quotation a,"
			+ "(select distinct quotation_no,sector,pol,pod from QUOTATION_PORT_PAIR) QPP  where a.QUOTATION_NO=QPP.QUOTATION_NO   "; 
	 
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
	 + "			 	 from quotation,payer_master where "
	 + " payer_master.payer_code=quotation.shipper_id "
	 + "			 	and quotation_no=?";

	public static String getPayerList = "select DISTINCT payer_code,payer_short_name,payer_name from payer_master where payer_master.payer_active='Y'  order by payer_short_name";

	public static String getMLOName = " SELECT MLO_NAME,MLO_SHORT_NAME,MLO_CREDIT_LIMIT,MLO_CODE,mlo_category FROM "
			+ "MLO_MASTER where (null_or_empty(mlo_or_payer,'MLO') ='MLO' or mlo_or_payer='N' or mlo_or_payer='Y')  and MLO_active='Y' ORDER BY MLO_SHORT_NAME ";

	public static String getMLOName_ALL = " SELECT MLO_NAME,MLO_SHORT_NAME,MLO_CREDIT_LIMIT,MLO_CODE,mlo_category FROM "
			+ "MLO_MASTER where (null_or_empty(mlo_or_payer,'MLO') ='MLO' or mlo_or_payer='N' or mlo_or_payer='Y')  ORDER BY MLO_SHORT_NAME ";
	
	public static String ports = "select DISTINCT port_code from port_master where " + "upper(port_status)='Y'";
	
	public static String portsOri = "select DISTINCT port_code from port_master where " + "upper(port_status)='Y'";

//	public static String portPairQuery = "select distinct port_id from sector_port where sector_id in (select unnest(string_to_array(?, ','))) ";
	
	public static String portPairQuery = " select distinct sl_no, port_id from sector_port where sector_id = ? ";
	
	

	public static String containerQuery = " select container_type_id,"
			+ " container_type from container_type where container_type in('M20','M40','M45','D20','D40','D45') order by container_type_id ";// ,'OOG20','OOG40','RI20','RI40'

	public static String getSurcharge = " select sur_code,sur_name from surcharge_master where active='Y' order by TRID ";

	public static String quotationNoQuery = //"SELECT CASE WHEN MAX(Quotation_no) IS NULL THEN 'QO0001'  ELSE  'QO' ||    (max(to_number(substr(quotation_no,3),'999999999999'))+1) END As Quotation FROM Quotation   where Quotation_no like 'QO%'";
	//"select 'MQO' || nextval('quotation_seq') as Quotation";

	 /*"SELECT CASE WHEN MAX(quotation_no) IS NULL THEN 'MQO'||'00001' ELSE rpad(MAX(quotation_no),4,'MQO')|| lpad(cast(cast((SUBSTRING(MAX(quotation_no),5)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(quotation_no),5)) as int)+1 as text))>4 then length(cast(cast((SUBSTRING(MAX(quotation_no),4)) as int)+1 as text)) else 4  end),'0') END AS Quotation"
		+ " FROM Quotation where Quotation_no like 'MQO%' ";*/
			" select 'MQO' || lpad( (coalesce(max( substring(quotation_no, 4)::int),0)+1)::text,7,'0') Quotation from Quotation where quotation_no like 'MQO%' ";


	public static String CHECK_QUOTATION_EXISTS="select count(*) from quotation where quotation_no=?";
	
	public static String insertQuotationQuery = "insert into quotation("
			+ " quotation_no,quotation_dt,mlo_id,remarks,currency,rate,created_by,created_dt,active,"
			+ "Vessel,voyage,quotation_type,old_quotation_no,all_in_rate,is_private,tendor_share,container_type,container_type_billing,sub_slot,quot_teus,pcs_invoice,quote_wo_qo,quot_proj_volume)" + " values(?,to_date(?,'dd-mm-yy'),?,?,?,?,?, now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String updateQuotationQuery = "update quotation set quotation_dt=to_date(?,'dd-mm-yy'),"
			+ " mlo_id=?,remarks=?,currency=?,rate=?,modified_by=?,modified_dt=now(),active=?,"
			+ "quotation_type=?,vessel=?,voyage=?,all_in_rate=?,is_private=?,tendor_share=?,container_type=?,container_type_billing=?,sub_slot = ?,quot_teus=?,pcs_invoice=?,quote_wo_qo=?, quot_proj_volume=? where quotation_no=?";

	public static String findSurchargeCode = "select sur_code from surcharge_master where TRIM(sur_name)=upper(TRIM(?))";

	public static String findcontainerId = " select container_type_id," + " container_type from container_type where  container_type=upper(?) ";

	public static String insertQuotationChargesQuery = " insert into QUOTATION_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " CONTAINER_TYPE_ID,SURCHARGE_ID,RATE) values (?,?,?,?,?) ";

	public static String insertQuotationChargesQuery_New = " insert into QUOTATION_CONTAINER_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,TRANS_PORT_ID,NIL_VAL) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String insertQuotationChargesQueryTrans = " insert into QUOTATION_CHARGES_TRANS (QUOTATION_NO,QPP_ID,"
			+ " CONTAINER_TYPE_ID,SURCHARGE_ID,RATE,trans_port_id) values (?,?,?,?,?,?) ";

	public static String insertQuotationPortPair = " insert into " + " quotation_port_pair(qpp_id,QUOTATION_NO,"
			+ " transshipment_flag,pol,pod,pot,sector,freight_status,"
			+ " valid_from,valid_till,shipper_id,terms_of_shipment,payment_center,remarks,SLOTLOSS,phc_payer,thc_jea_payer,thc_uqr_payer,thc_qahmd_payer,lumpsum_qty1,"
			+ "lumpsum_qty2,lumpsum_qty3,lumpsum_rate1,lumpsum_rate2,lumpsum_rate3,active,is_trans,pricing_remarks,mt_monitor_payer,ipa_payer) values	(?,?,?,?,?,?,?,?,"
			+ " to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Y',?,?,?,?)";

	public static String GET_CHARGES = "  select QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45  from (select  QUOTATION_NO,QPP_ID," + " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45"
			+ " from QUOTATION_CONTAINER_CHARGES qc ," + " surcharge_master sm WHERE QUOTATION_NO=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE) a ";

	public static String GET_CHARGES_SUR = "  select distinct QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45 ,R20,R40,OOG20,OOG40,RI20,RI40,NIL_VAL,trid from (select  sm.trid,QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,coalesce(NIL_VAL,'') NIL_VAL" + " from QUOTATION_CONTAINER_CHARGES qc ,"
			+ " surcharge_master sm WHERE QUOTATION_NO=?  and QPP_ID=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE ) a order by trid ";

	public static String GET_QUOTAT_SURCHADEFAULT = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='N' order by TRID ";

	public static String fetchQuotHeader = "select a.is_prmoc, a.quot_teus as teus,m.mlo_short_name as slotname,c.mlo_Type as mloType,a.sub_slot , a.verify_flag,a.container_type,a.container_type_billing,null_or_empty(a.tendor_share,'0') as tendor_share,is_private, coalesce(GET_EMPNAME(cust_rate_req.CREATED_BY),'')   as ratereq_create_by,coalesce(to_char(cust_rate_req.CREATED_DT,'dd/MM/yyyy'),'') ratereq_create_dt,a.all_in_rate,a.RATE,a.quotation_type,coalesce(GET_EMPNAME(a.CREATED_BY),'') CREATED_BY , "
			+ "  coalesce(to_char(a.CREATED_DT,'dd/MM/yyyy'),'') CREATED_DT,coalesce(GET_EMPNAME(a.MODIFIED_BY),'') MODIFIED_BY, "
			+ "  coalesce(to_char(a.MODIFIED_DT,'dd/MM/yyyy'),'') MODIFIED_DT,to_char(a.quotation_dt,'dd/mm/yyyy') quotation_dt, a.quot_proj_volume as projVolume,"
			+ "  a.remarks,c.mlo_short_name,c.mlo_code,c.mlo_name,c.mlo_ADDRESS || ',' || c.mlo_ADDRESS1 as mloaddress,d.currency_code,TO_CHAR(a.customer_approve_date,'DD/MM/YYYY') as customerapprovedate, "
			+ "  d.currency_name,'' as payer,a.quotation_type,a.Vessel,a.voyage,vm.vessel_name,c.MLO_CREDIT_LIMIT,a.APPROVED_BY,a.old_quotation_no,a.pcs_invoice pcsInvoice,a.quote_wo_qo woNo "
			+ "  from QUOTATION a  left join mlo_master c  on a.mlo_id=c.mlo_code left join   mlo_master    m on a.sub_slot = m.mlo_code   "
			+ "   left join currency_master d on a.currency=d.currency_code left join vessel_master vm on vm.vessel_code =a.vessel"
			+ "  left join cust_rate_req on  cust_rate_req.quotation_no= a.old_quotation_no  where  a.QUOTATION_NO = ?";
	
	public static String fetchPortPairView = "select a.pricing_remarks, a.thc_qahmd_payer,coalesce(is_trans,'N') is_trans,thc_jea_payer,thc_uqr_payer,"
			+ "thcjea.payer_short_name thcjea_payer_name,thcuqr.payer_short_name thcuqr_payer_name,"
			+ "case when  a.thc_qahmd_payer is null or a.thc_qahmd_payer ='' then '' else get_payer_shortname(a.thc_qahmd_payer) end thcqahmdpayername ,a.qpp_id, a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, to_char(a.valid_till,'dd/mm/yyyy') validtill,a.pol as loading, "
			+ "   a.pod as departure,TERMS_OF_SHIPMENT,sector,sm.sector_name,active,a.pot as transhipment,m.payer_short_name "
			+ "   as payer,m.payer_name as payername,a.shipper_id, "
		//	+ "   coalesce(substr(coalesce(a.remarks,''),0, (case WHEN strpos(substr(a.remarks, 1),'<>')=0 THEN length(coalesce(a.remarks,'')) ELSE   strpos(substr(a.remarks, 1),'<>')-1 END)+1),'') remarks,  "
			+ "  	coalesce(a.remarks,'') as remarks, "
			+ "   (case WHEN strpos(substr(a.remarks, 1),'<>')=0 or a.remarks "
			+ "   is null THEN '' ELSE substr(a.remarks,strpos(substr(a.remarks, 1),'<>')) END) updation_history, a.payment_center, "
			+ "   com.PAYMENT_COUNTRY as location,m.payer_ADDRESS || ',' || m.payer_ADDRESS1 as payeraddress,a.SLOTLOSS,a.phc_payer,phc.payer_short_name phcpayername, "
			+ "  a.lumpsum_qty1,a.lumpsum_qty2,a.lumpsum_qty3,a.lumpsum_rate1,a.lumpsum_rate2,a.lumpsum_rate3,a.mt_monitor_payer,a.ipa_payer,get_payer_shortname(a.ipa_payer) ipaPayerName,monfee.payer_short_name mtpayername, (select location_name from location_master where location_code = m.payer_location) as payerLocation from "
			+ "    quotation_port_pair a left join payer_master m  on a.Shipper_id=m.payer_code  left join sector_master sm "
			+ "    on a.SECTOR = sm.SECTOR_CODE    left join payer_master phc on a.phc_payer=phc.payer_code"
			+ "   left join payment_master com on com.payment_CODE=m.payment_center_country "
			+ "  left join  payer_master thcjea on thcjea.payer_code=thc_jea_payer "+
			 "  left join  payer_master monfee on monfee.payer_code=a.mt_monitor_payer "+
				"  left join  payer_master thcuqr on thcuqr.payer_code=thc_uqr_payer where  a.QUOTATION_NO = ?   ";

	public static String quotationChargesQuery = "  select chargekey,sum(value) value from (select qc.QPP_ID || '$$' ||sm.sur_name || '$$' || "
			+ " ct.CONTAINER_TYPE_ID as chargekey,nvl(qc.rate,0) value" + " from QUOTATION_CHARGES qc, container_type ct, "
			+ " surcharge_master sm WHERE QUOTATION_NO=? " + " and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID"
			+ " =sm.SUR_CODE) a group by chargekey";

	public static String editquotationChargesQuery = "select chargekey, value from (select qc.QPP_ID || '$$' || sm.sur_name || '$$' ||  ct.CONTAINER_TYPE_ID  as chargekey,nvl(qc.rate,0) value from QUOTATION_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE) a ";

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

	public static String deletePOT = " delete from quotation_pot " + " where  quotation=? ";

	public static String deleteCharges = " delete from QUOTATION_CONTAINER_CHARGES " + " where "
			+ "(QUOTATION_NO,qpp_id) in (select  QUOTATION_NO,qpp_id  from quotation_port_pair where  QUOTATION_NO = ? and active='Y') ";

	public static String deletePortPair = " delete from quotation_port_pair where QUOTATION_NO = ? and active='Y' ";

	public static String deleteQuotation = "update QUOTATION set active='N',modified_by=?,modified_dt=now()" + " where QUOTATION_NO = ? ";
	
	public static String invalidportpair = "update quotation_port_pair set active='N' ,remarks=concat(remarks,'Inactive port pair'||?)  where QUOTATION_NO = ? and qpp_id=? ";

	public static String quotationPot = "select * from quotation_pot where quotation=? and qpp_id=?";

	public static String Check_mlo_code = "select mlo_code from mlo_master where MLO_ACTIVE='Y' and  mlo_short_name=? ";

	public static final String Check_mlo_codenew = "select mlo_code from mlo_master where MLO_ACTIVE='Y' and mlo_short_name=?  ";
	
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

	public static String checkportaccessforagent = "select count(*) from employee_master em where em.emp_id=? and ? in (select regexp_split_to_table(em.port,',') from employee_master em where  em.emp_id=?) ";

	public static String checksurcharge = "select sur_code from surcharge_master where SUR_NAME=?";

	public static String PAYMENT_CENTER = "select COMPANY_CODE, LOCATION from company_master";
	public static String GET_LAST_QUOTATION = "select distinct  a.QUOTATION_NO,a.SURCHARGE_ID,a.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45,a.POL,a.POD,a.MLO_ID,a.QPP_ID  from  "
			+ " ("
			+ " select  Q.QUOTATION_NO,Q.CREATED_DT,QCC.SURCHARGE_ID,s.SUR_NAME,QCC.M20,QCC.M40,QCC.M45,QCC.D20,QCC.D40,QCC.D45,QPP.POL,QPP.POD,Q.MLO_ID,QPP.QPP_ID from"
			+ " QUOTATION_CONTAINER_CHARGES  QCC ,QUOTATION_PORT_PAIR QPP,QUOTATION Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and q.active='Y' ) a"
			+ " Inner join "
			+ " ("
			+ " select Max(Q.QUOTATION_NO) QUOTATION_NO ,QPP.POL,QPP.POD,Q.MLO_ID,Min(QPP.QPP_ID) QPP_ID from"
			+ " QUOTATION_CONTAINER_CHARGES  QCC ,QUOTATION_PORT_PAIR QPP,QUOTATION Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and q.active='Y' group by QPP.POL,QPP.POD,Q.MLO_ID"
			+ " ) b on a.QUOTATION_NO=b.QUOTATION_NO and a.POL=b.POL and a.POD=b.POD and a.MLO_ID=b.MLO_ID  and a.QPP_ID=b.QPP_ID";
	public static String GET_LAST_QUOTATION_EDIT = "select distinct  a.QUOTATION_NO,a.SURCHARGE_ID,a.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45,a.POL,a.POD,a.MLO_ID,a.QPP_ID  from  "
			+ " ("
			+ " select  Q.QUOTATION_NO,Q.CREATED_DT,QCC.SURCHARGE_ID,s.SUR_NAME,QCC.M20,QCC.M40,QCC.M45,QCC.D20,QCC.D40,QCC.D45,QPP.POL,QPP.POD,Q.MLO_ID,QPP.QPP_ID from"
			+ " QUOTATION_CONTAINER_CHARGES  QCC ,QUOTATION_PORT_PAIR QPP,QUOTATION Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and qpp.active='Y' and QPP.QUOTATION_NO<>?) a"
			+ " Inner join "
			+ " ("
			+ " select Max(Q.QUOTATION_NO) QUOTATION_NO ,QPP.POL,QPP.POD,Q.MLO_ID,Min(QPP.QPP_ID) QPP_ID from"
			+ " QUOTATION_CONTAINER_CHARGES  QCC ,QUOTATION_PORT_PAIR QPP,QUOTATION Q,Surcharge_master s"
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

	public static String BULK_NEW_CREAT_QUOT = "INSERT " + "INTO QUOTATION " + "  ( "
			+ "    QUOTATION_NO,  QUOTATION_DT,   MLO_ID,    SHIPPER_ID,    REMARKS, " + "    CURRENCY,    RATE,    CREATED_BY,    CREATED_DT,   "
			+ "    ACTIVE,    REF_FILE_NAME, " + "    NO_OFTRANS_PORTS,    QUOTATION_TYPE,    VESSEL,    VOYAGE,   PAYMENT_CENTER " + "  ) "
			+ " select   ?,  now(),   MLO_ID,    SHIPPER_ID,    CONCAT(remarks,?), "
			+ "    CURRENCY,    RATE,    ?,    now(),       ACTIVE,    REF_FILE_NAME, "
			+ "    NO_OFTRANS_PORTS,    QUOTATION_TYPE,    VESSEL,    VOYAGE,   PAYMENT_CENTER  from QUOTATION where QUOTATION_NO=?";

	public static String BULK_NEW_CREAT_QUOT_PORT_PAIR = "INSERT " + "INTO QUOTATION_PORT_PAIR " + "  ( "
			+ "    QPP_ID,    QUOTATION_NO,    TRANSSHIPMENT_FLAG,    POL,    POD,    POT,    SECTOR,    FREIGHT_STATUS,    VALID_FROM, "
			+ "    VALID_TILL,    ACTIVE,    SLOTLOSS,    POT_2,    TERMS_OF_SHIPMENT,    SHIPPER_ID,    PAYMENT_CENTER,    REMARKS " + "  ) "
			+ " select "
			+ "   QPP_ID,    ?,    TRANSSHIPMENT_FLAG,    POL,    POD,    POT,    SECTOR,    FREIGHT_STATUS,    to_date(?,'dd-mm-yyyy'), "
			+ "    to_date(?,'dd-mm-yyyy'),    ACTIVE,    SLOTLOSS,    POT_2,    TERMS_OF_SHIPMENT,    SHIPPER_ID,    PAYMENT_CENTER,    REMARKS "
			+ "    from QUOTATION_PORT_PAIR where QUOTATION_NO =? and  QPP_ID=?";

	public static String BULK_NEW_CREAT_QUOT_CHARGE = "INSERT " + "INTO QUOTATION_CONTAINER_CHARGES " + "  ( "
			+ "    QUOTATION_NO,QPP_ID,SURCHARGE_ID,M20, " + "    M40,M45,D20,D40,D45,R20,R40,OOG20, " + "    OOG40,RI20,RI40,TRANS_PORT_ID, "
			+ "    TYPE_LOAD_DIS " + "  ) " + " select  ?,QPP_ID,SURCHARGE_ID,M20, " + "    M40,M45,D20,D40,D45,R20,R40,OOG20, "
			+ "    OOG40,RI20,RI40,TRANS_PORT_ID, " + "    TYPE_LOAD_DIS  from QUOTATION_CONTAINER_CHARGES  where QUOTATION_NO=? and QPP_ID=?";

	public static String BULK_MODIFICATION = "update quotation_port_pair set valid_till=to_date(?,'dd-mm-yyyy') ,remarks=?  where "
			+ " quotation_no=? and qpp_id=? and valid_from <= to_date(?,'dd-mm-yyyy')";
	
	public static String BULK_MODIFICATION_SIN = "update quotation_port_pair set valid_till=to_date(?,'dd-mm-yyyy') ,remarks=concat(?, remarks)  where "
			+ " quotation_no=? and qpp_id=?  and valid_from <= to_date(?,'dd-mm-yyyy')";

	public static String UPDATE_REMARKS_BULK = "update quotation set remarks=?,modified_by=?,modified_dt=now()  where quotation_no=?";
	
	public static String UPDATE_REMARKS_BULK_SIN = "update quotation set remarks=concat(?, remarks),modified_by=?,modified_dt=now()  where quotation_no=?";


	public static String checkingquots = "select     to_char(max(sailing_dt),'dd/mm/yyyy') invoicedt,quotation_no  from QuotwithInvoiceMatch where quotation_no=? AND get_port_iso(POL)=get_port_iso(?) AND get_port_iso(POD)=get_port_iso(?) group by quotation_no";

	public static String CUSTOMER_EMAIL = "select MLO_FINANCE_EMAIL from mlo_master  where MLO_FINANCE_EMAIL is not null and  mlo_code = ?";
	
	public static String UPDATE_PREVIOUS_QUOTATION="update quotation_port_pair set  active='N',override_quotation=?,remarks=CONCAT(remarks,?)    "
			+ "  where (quotation_no,qpp_id) in ( "
			+ " select quotation_port_pair.quotation_no as quotation_no,quotation_port_pair.qpp_id as qpp_id from quotation,quotation_port_pair  where "
			+ "  quotation_port_pair.quotation_no=quotation.quotation_no and quotation_port_pair.active='Y'  "
			+ "  and coalesce(quotation_port_pair.sector,'')=? and quotation_port_pair.pol=? and quotation_port_pair.pod=? and quotation_port_pair.shipper_id=? "
			+ "   and quotation.mlo_id=? and quotation.quotation_type=? and quotation.quotation_no <> ? and (quotation_port_pair.valid_from, quotation_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and is_trans=? and null_or_empty(all_in_rate,'N')=?";
	
	public static String QUOTATION_VALIDITY="select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) customer,qpp.quotation_no from quotation q,quotation_port_pair qpp where q.quotation_no=qpp.quotation_no  and upper(q.quotation_type)=upper(?) "+
" and mlo_id=? and qpp.shipper_id =? and qpp.terms_of_shipment=? and pol=? and pod=?  "+
"   and (valid_from, valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  "+
"   and q.active='Y' and qpp.active='Y' and qpp.sector=? and null_or_empty(q.all_in_rate,'N')=? and coalesce(substr(coalesce(QPP.remarks,q.REMARKS),0,  (case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>') =0  THEN length(coalesce(QPP.remarks,q.REMARKS)) ELSE  strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')-1 END)),'') like ";
	
	public static String QUOTATION_VALIDITY_SIN= " select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) customer,quotation_port_pair.quotation_no from quotation,quotation_port_pair  where "
			+ "  quotation_port_pair.quotation_no=quotation.quotation_no and quotation_port_pair.active='Y'  "
			+ "  and coalesce(quotation_port_pair.sector,'')=? and quotation_port_pair.pol=? and quotation_port_pair.pod=? and quotation_port_pair.shipper_id=? "
			+ "   and quotation.mlo_id=? and quotation.quotation_type=?  and (quotation_port_pair.valid_from, quotation_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and is_trans=? and null_or_empty(all_in_rate,'N')=?";
	
	public static String GET_PORT_PAIR_EXIST="select coalesce(max(qpp_id),0) as qpp_id from  quotation_port_pair   where quotation_no=?  ";
			
	public static String GET_IWS_EXISTS="select count(*) from quotation_port_pair where shipper_id ='P00165' and quotation_no =?";
	
	public static String CHECK_PAYER="select payer_code,payer_active from payer_master where payer_short_name=? or payer_name=?   ";
	
	public static String INSERT_FILES="insert into quotation_files(quotation_no,file_name,file_path) values(?,?,?)";
	
	public static String deleteFiles="delete from  quotation_files where quotation_no=?";
	
	public static String GET_Files="select * from quotation_files where quotation_no=?";
	
	public static String RATE_QUOT_COMP="select distinct * from vw_rate_quot_comp(?)";
	
	public static String RATE_QUOT_COMP_SIN="select distinct * from vw_rate_quot_comp_sin(?)";
	
	public static String QUOTATION_PAYER_SIN= " select get_payer_shortname(quotation_port_pair.shipper_id) payer,to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) customer,quotation_port_pair.quotation_no,quotation_port_pair.qpp_id from quotation,quotation_port_pair  where "
			+ "  quotation_port_pair.quotation_no=quotation.quotation_no and quotation_port_pair.active='Y'  "
			+ "  and coalesce(quotation_port_pair.sector,'')=? and quotation_port_pair.pol=? and quotation_port_pair.pod=? and quotation_port_pair.shipper_id not in (?) "
			+ "   and quotation.mlo_id=? and quotation.quotation_type=?    and is_trans=? and null_or_empty(all_in_rate,'N')=?";
	
	public static String OF_RATE_QUOT_COMP_SIN="select distinct * from vw_of_rate_comp_new_old_quot(?,?,?,?)";
	
	public static String UPDATE_VERIFY_QUOT="update quotation set verify_flag=?,VERIFIED_BY=?,VERIFIED_dt=now() where quotation_no=?";

	public static String getSubSlot = "select mlo_code ,mlo_short_name  from mlo_master where is_sub_slot = 'Y'  and MLO_active='Y'    order by mlo_short_name";
	
	public static String INSERT_TRADE_LOG="	insert into trade_note_mail (mail_subject,emailid,sent_by,sent_date,mail_content,customer,category) values (?,?,?,now(),?,?,?)";
	
	public static final String UPDATE_TRADE_LOG = "update trade_note_mail set draft = 'N' ,status = 'A' where id = ? ";

	public static final String GET_MAIL_CONTENT = "select mail_content as mailcontent from trade_note_mail where id = ?";

	public static final String INSERT_TRADE_DRAFT_STATUS = "insert into trade_note_mail (mail_subject,emailid,sent_by,sent_date,mail_content,customer,category,draft,status) values (?,?,?,now(),?,?,?,'Y','P')";

	public static final String Check_mlo_code_new ="select mlo_code from mlo_master where MLO_ACTIVE='Y' and (centralized_active = '' OR centralized_active = 'N' OR centralized_active IS NULL) and  mlo_short_name=? ";
	
	public static String GET_TRADE_LOG=" select subject,emailid,sentBy,custcategory,array_to_string(array_agg(distinct null_or_empty(mlo_short_name,'')), ',') customer  from "
			+ " (select  replace(regexp_split_to_table(customer,','),'''','') mlo,mail_subject subject,emailid emailId,sent_by sentBy,category custcategory,draft,status from trade_note_mail order by sent_date desc limit 2000) "
+ " a left join mlo_master on a.mlo=mlo_code  group by subject,emailid,sentBy,custcategory ";

//	public static String GET_TRADE_LOG=" select id,subject,emailid,sentBy,custcategory,array_to_string(array_agg(distinct null_or_empty(mlo_short_name,'')), ',') customer,draft,status,customer as cusCode  from (select  replace(regexp_split_to_table(customer,','),'''','') mlo,mail_subject subject,emailid emailId,sent_by sentBy,category custcategory,draft,status,id,customer from trade_note_mail) "
//+ " a left join mlo_master on a.mlo=mlo_code  group by subject,emailid,sentBy,custcategory,draft,status,id,cusCode order by draft = 'N' ";
	
	public static String Update_BULK_Comment = "update quotation_port_pair set  pricing_remarks =?  where "
			+ " quotation_no=? and qpp_id=? and valid_from <= to_date(?,'dd-mm-yyyy')";
	
	public static String GET_EMAIL_ID = "select array_to_string(array_agg(distinct null_or_empty(mail_id,'')), ',') as  emailid,mlo_name as customer,mlo_category custcategory from mlo_master left join email_bank "
	 +"  on mlo_code=customer_name where mlo_code =? group by mlo_name,mlo_category";

	public static String old_Quot = "select old_quotation_no from quotation where quotation_no = ?";
	public static String checkPrsnc_crr = "select count(*) from CUST_RATE_REQ where quotation_no = ?";
	public static String CRR_inactive = "update CUST_RATE_REQ_PORT_PAIR set active = 'N' where quotation_no = ?";
	
	
	public static String subslotcount ="select count(mlo_code) from mlo_master where mlo_short_name=? and is_sub_slot = 'Y'  and MLO_active='Y'";
	
	public static String subslotCode ="select mlo_code from mlo_master where mlo_short_name=? and is_sub_slot = 'Y'  and MLO_active='Y'";

	public static String CHECK_PAYER_LINK_EXISTS=" select count(*) from mlo_master_dtl  where mlo_code=? and payer_id=? and get_port_iso(port_code)=get_port_iso(?) and get_port_iso(pod)=get_port_iso(?) ";

	public static String updatePop_Up_RELEASE="update quotation_port_pair set hold_release=? , released_by = ?, released_date = now() where quotation_no=? and qpp_id=?";
	
	public static String updatePop_Up_HOLD="update quotation_port_pair set hold_release=? ,hold_by = ?, hold_date = now() where quotation_no=? and qpp_id=?";

	public static String getMLONameNEW = " SELECT MLO_NAME,MLO_SHORT_NAME,MLO_CREDIT_LIMIT,MLO_CODE,mlo_category FROM MLO_MASTER where (null_or_empty(mlo_or_payer,'MLO') ='MLO' or mlo_or_payer='N' or mlo_or_payer='Y')  and MLO_active='Y' ORDER BY MLO_SHORT_NAME ";
			

	public static String checkuser="select count(*) from centralized_check_mlo  where user_id=?";

	public static String getCustomerName="SELECT MLO_NAME,MLO_SHORT_NAME,MLO_CREDIT_LIMIT,MLO_CODE,mlo_category FROM MLO_MASTER where (null_or_empty(mlo_or_payer,'MLO') ='MLO' or mlo_or_payer='N' or mlo_or_payer='Y') and MLO_active='Y' and (centralized_active = '' OR centralized_active = 'N' OR centralized_active IS NULL) ORDER BY MLO_SHORT_NAME";

	public static String insertQuotationcurrQuery = "insert into quotation("
			+ " quotation_no,quotation_dt,mlo_id,remarks,currency,rate,created_by,created_dt,active,"
			+ "Vessel,voyage,quotation_type,old_quotation_no,all_in_rate,is_private,tendor_share,container_type,container_type_billing,sub_slot,quot_teus,pcs_invoice,quote_wo_qo,customer_approve_date,quot_proj_volume)" + " values(?,to_date(?,'dd-mm-yy'),?,?,?,?,?, now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-mm-yy'),?) ";
;


public static final String CHECK_ENCOMPASSED_QUOTATION = "SELECT q.quotation_no,q.vessel,q.voyage,  "
	    + "get_company(q.mlo_id) as customer_name, q.quotation_type, qpp.pol, qpp.pod, qpp.sector, "
	    + "to_char(qpp.valid_from,'dd/mm/yyyy') as v_from, "
	    + "to_char(qpp.valid_till,'dd/mm/yyyy') as v_till "
	    + "FROM quotation q "
	    + "JOIN quotation_port_pair qpp ON q.quotation_no = qpp.quotation_no "
	    + "WHERE qpp.active = 'Y' "
	    + "AND q.mlo_id = ? AND qpp.pol = ? AND qpp.pod = ? AND qpp.shipper_id = ? "
	    + "AND COALESCE(qpp.sector,'') = ? AND COALESCE(qpp.is_trans,'N') = ? "
	    + "AND COALESCE(q.all_in_rate,'N') = ? "
	    + "AND COALESCE(q.quotation_type,'') = ? " // Added Quotation Type
	    + "AND qpp.valid_from >= TO_DATE(?,'DD/MM/YYYY') "
	    + "AND qpp.valid_till <= TO_DATE(?,'DD/MM/YYYY')"
	    + " AND ("
	    + "  ? <> 'ONEOFF' "
	    + "  OR (q.vessel = ? AND q.voyage = ?)"
	    + ")";

	// 2. Check CRR Table (Matching Quotation Type)
	public static final String CHECK_ENCOMPASSED_CRR = "SELECT crr.quotation_no,crr.vessel, crr.voyage, "
	    + "get_company(crr.mlo_id) as customer_name, crr.quotation_type, crpp.pol, crpp.pod, crpp.sector, "
	    + "to_char(crpp.valid_from,'dd/mm/yyyy') as v_from, "
	    + "to_char(crpp.valid_till,'dd/mm/yyyy') as v_till "
	    + "FROM cust_rate_req crr "
	    + "JOIN cust_rate_req_port_pair crpp ON crr.quotation_no = crpp.quotation_no "
	    + "WHERE crr.active = 'Y' AND crr.status <> 'REJECTED' "
	    + "AND crr.mlo_id = ? AND crpp.pol = ? AND crpp.pod = ? "
	    + "AND crpp.shipper_id = ? AND COALESCE(crpp.sector,'') = ? "
	    + "AND COALESCE(crpp.is_trans,'N') = ? AND COALESCE(crr.call_in_rate,'N') = ? "
	    + "AND COALESCE(crr.quotation_type,'') = ? " // Added Quotation Type
	    + "AND crr.quotation_no <> ? "
	    + "AND crpp.valid_from >= TO_DATE(?,'DD/MM/YYYY') "
	    + "AND crpp.valid_till <= TO_DATE(?,'DD/MM/YYYY')"
	    + " AND ("
	    + "  ? <> 'ONEOFF' "
	    + "  OR (crr.vessel = ? AND crr.voyage = ?)"
	    + ")";
	
	public static String FETCH_QUOTATION_HISTORY_LOGS =
		    " SELECT action_type, action_desc, "
		  + "        COALESCE(NULLIF(employee_name, ''), employee_id) AS emp_name, "
		  + "        to_char(log_date, 'dd/mm/yyyy HH24:MI:SS') AS log_dt "
		  + "   FROM quotation_history_log "
		  + "  WHERE quotation_no = ? "
		  + "  ORDER BY log_date ";


}