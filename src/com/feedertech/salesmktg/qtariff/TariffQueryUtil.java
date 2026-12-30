package com.feedertech.salesmktg.qtariff;

public class TariffQueryUtil {


	public static String GETCODESTANDARDALL ="select * from ( " + 
			"     select   distinct e.emp_id loginempid, qpp.pod, QPP.tpp_id qpp_id,QPP.ACTIVE activeportpair,e.company_code loginuserlocation ,a.tariff_no quotationNo,  to_char(a.tariff_dt,'dd/mm/yyyy') quotatondt,QPP.pol,  QPP.pod, a.created_dt createDate, TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY')  validFrom,    TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill " + 
			"     from tariff_header a join  tariff_port_pair QPP  on qpp.tariff_no=a.tariff_no " + 
			"     left join employee_master e on e.emp_id=?   where  QPP.active='Y' ";		
	
	public static String GETCODESTANDARDALLForMRG ="select * from ( " + 
			"     select distinct on (quotationNo) e.emp_id loginempid, qpp.pod, QPP.mpp_id qpp_id,QPP.ACTIVE activeportpair,e.company_code loginuserlocation ,a.mrg_no quotationNo,  to_char(a.mrg_dt,'dd/mm/yyyy') quotatondt,QPP.pol,  QPP.pod, a.created_dt createDate, TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY')  validFrom,    TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill " + 
			"     from mrg_header a join  mrg_port_pair QPP  on qpp.mrg_no=a.mrg_no " + 
			"     left join employee_master e on e.emp_id=?   where  QPP.active='Y' ";		
 
	public static String GET_QUOTATION = "select distinct quotationNo from ( "
			+ " select  a.tariff_no quotationNo,a.created_dt,pol,pod  from tariff_header a,"
			+ "(select distinct tariff_no,pol,pod from tariff_port_pair) QPP  where a.tariff_no=QPP.tariff_no   "; 
	
	public static String GET_MRG = "select distinct quotationNo from ( "
			+ " select  a.mrg_no quotationNo,a.created_dt,pol,pod  from mrg_header a,"
			+ "(select distinct mrg_no,pol,pod from mrg_port_pair) QPP  where a.mrg_no=QPP.mrg_no   "; 
	 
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
	 + "			 	 from tariff_header,payer_master where "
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

	public static String getSurcharge = " select sur_code,sur_name from surcharge_master where active='Y' order by TRID ";

	public static String quotationNoQuery = //"SELECT CASE WHEN MAX(Quotation_no) IS NULL THEN 'QO0001'  ELSE  'QO' ||    (max(to_number(substr(quotation_no,3),'999999999999'))+1) END As Quotation FROM Quotation   where Quotation_no like 'QO%'";
	//"select 'MQO' || nextval('quotation_seq') as Quotation";

	 /*"SELECT CASE WHEN MAX(quotation_no) IS NULL THEN 'MQO'||'00001' ELSE rpad(MAX(quotation_no),4,'MQO')|| lpad(cast(cast((SUBSTRING(MAX(quotation_no),5)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(quotation_no),5)) as int)+1 as text))>4 then length(cast(cast((SUBSTRING(MAX(quotation_no),4)) as int)+1 as text)) else 4  end),'0') END AS Quotation"
		+ " FROM Quotation where Quotation_no like 'MQO%' ";*/
			" select 'TA' || lpad( (coalesce(max( substring(tariff_no, 3)::int),0)+1)::text,7,'0') Quotation from tariff_header where tariff_no like 'TA%' ";

	
	
	public static String MRGNoQuery =
			" select 'MRG' || lpad( (coalesce(max( substring(mrg_no, 4)::int),0)+1)::text,7,'0') Quotation from mrg_header where mrg_no like 'MRG%' ";


	public static String CHECK_QUOTATION_EXISTS="select count(*) from tariff_header where tariff_no=?";
	
	public static String CHECK_MRG_EXISTS="select count(*) from mrg_header where mrg_no=?";
	
	public static String insertQuotationQuery = "insert into tariff_header("
			+ " tariff_no,tariff_dt,created_by,created_dt,active)" + " values(?,now(),?, now(),'Y') ";
	
	public static String insertMRGHeaderQuery = "insert into mrg_header("
			+ " mrg_no,mrg_dt,created_by,created_dt,active)" + " values(?,now(),?, now(),'Y') ";

	public static String updateQuotationQuery = "update tariff_header set tariff_dt=to_date(?,'dd-mm-yy'),"
			+ "  modified_by=?,modified_dt=now(),active=?  where tariff_no=?";


	public static String updateMRGQuery = "update mrg_header set mrg_dt=to_date(?,'dd-mm-yy'),\r\n" + 
			"			  modified_by=?,modified_dt=now(),active=?  where mrg_no=?";

	public static String findSurchargeCode = "select sur_code from surcharge_master where TRIM(sur_name)=upper(TRIM(?))";

	public static String findcontainerId = " select container_type_id," + " container_type from container_type where  container_type=upper(?) ";

	public static String insertQuotationChargesQuery = " insert into tariff_container_charges (QUOTATION_NO,QPP_ID,"
			+ " CONTAINER_TYPE_ID,SURCHARGE_ID,RATE) values (?,?,?,?,?) ";

	public static String insertQuotationChargesQuery_New = " insert into tariff_container_charges (tariff_NO,tPP_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,TRANS_PORT_ID,NIL_VAL) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String insertMRGChargesQuery_New = " insert into mrg_container_charges (mrg_NO,mPP_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,TRANS_PORT_ID,NIL_VAL) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	
	public static String insertQuotationChargesQueryTrans = " insert into tariff_container_charges (QUOTATION_NO,QPP_ID,"
			+ " CONTAINER_TYPE_ID,SURCHARGE_ID,RATE,trans_port_id) values (?,?,?,?,?,?) ";

	public static String insertQuotationPortPair = " insert into   tariff_port_pair(tpp_id,tariff_NO,pol,pod , valid_from,valid_till,active) values	(?,?,?,?, to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy'),'Y' )";

	public static String insertMRGPortPair = " insert into   mrg_port_pair(mpp_id,mrg_NO,pol,pod , valid_from,valid_till,active) values	(?,?,?,?, to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy'),'Y' )";

//	public static String checkMRGDuplicate =
//		    "SELECT COUNT(*) " +
//		    "FROM mrg_port_pair " +
//		    "WHERE pol = ? " +
//		    "AND pod = ? " +
//		    "AND active = 'Y' " +
//		    "AND valid_from <= to_date(?,'dd-mm-yyyy') " +
//		    "AND valid_till >= to_date(?,'dd-mm-yyyy')";
	
	 public static String checkMRGDuplicate = "SELECT COUNT(*) FROM mrg_port_pair WHERE pol = ? AND pod = ? AND ((valid_from <= ? AND valid_till >= ?) OR  (valid_from <= ? AND valid_till >= ?))";
	 

	
	public static String GET_CHARGES = "  select QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45  from (select  QUOTATION_NO,QPP_ID," + " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45"
			+ " from tariff_container_charges qc ," + " surcharge_master sm WHERE QUOTATION_NO=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE) a ";

	public static String GET_CHARGES_SUR = "  select distinct QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45 ,R20,R40,OOG20,OOG40,RI20,RI40,NIL_VAL,trid from (select  sm.trid,tariff_no QUOTATION_NO,tPP_ID as qpp_id,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,coalesce(NIL_VAL,'') NIL_VAL" + " from tariff_container_charges qc ,"
			+ " surcharge_master sm WHERE tariff_NO=?  and tPP_ID=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE ) a order by trid ";
	
	public static String MRG_GET_CHARGES_SUR = " select distinct mrg_no,mpp_id,\r\n" + 
			"			SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45 ,R20,R40,OOG20,OOG40,RI20,RI40,NIL_VAL,trid from (select  sm.trid, mrg_no, mpp_id ,\r\n" + 
			"			SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,coalesce(NIL_VAL,'') NIL_VAL from mrg_container_charges mc ,\r\n" + 
			"			surcharge_master sm WHERE mrg_no= ?  and mpp_id= ?   and mc.SURCHARGE_ID =sm.SUR_CODE ) a order by trid ";

	public static String GET_QUOTAT_SURCHADEFAULT = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='N' order by TRID ";

	public static String fetchQuotHeader = "select   coalesce(GET_EMPNAME(a.CREATED_BY),'') CREATED_BY ,   coalesce(to_char(a.CREATED_DT,'dd/MM/yyyy'),'') CREATED_DT,coalesce(GET_EMPNAME(a.MODIFIED_BY),'') MODIFIED_BY, "
			+ "  coalesce(to_char(a.MODIFIED_DT,'dd/MM/yyyy'),'') MODIFIED_DT,to_char(a.tariff_dt,'dd/mm/yyyy') quotation_dt   "
			+ " from tariff_header a where  a.tariff_NO = ?  ";
	
	public static String fetchMRGHeader = "select   coalesce(GET_EMPNAME(a.CREATED_BY),'') CREATED_BY ,   coalesce(to_char(a.CREATED_DT,'dd/MM/yyyy'),'') CREATED_DT,coalesce(GET_EMPNAME(a.MODIFIED_BY),'') MODIFIED_BY, \r\n" + 
			"			  coalesce(to_char(a.MODIFIED_DT,'dd/MM/yyyy'),'') MODIFIED_DT,to_char(a.mrg_dt,'dd/mm/yyyy') mrg_dt  \r\n" + 
			"			 from mrg_header a where  a.mrg_no = ? ";
	
	public static String fetchCRRMRGHeader = "select   coalesce(GET_EMPNAME(a.CREATED_BY),'') CREATED_BY ,   coalesce(to_char(a.CREATED_DT,'dd/MM/yyyy'),'') CREATED_DT,coalesce(GET_EMPNAME(a.MODIFIED_BY),'') MODIFIED_BY, \r\n" + 
			"			  coalesce(to_char(a.MODIFIED_DT,'dd/MM/yyyy'),'') MODIFIED_DT,to_char(a.mrg_dt,'dd/mm/yyyy') mrg_dt  \r\n" + 
			"			 from mrg_header a where  a.mrg_no = ? ";
	
	public static String getMRGnumber =
		    "SELECT mrg_no " +
		    "FROM mrg_port_pair " +
		    "WHERE pol = ? " +
		    "AND pod = ? " +
		    "AND valid_from <= TO_DATE(?, 'DD/MM/YYYY') " +
		    "AND valid_till >= TO_DATE(?, 'DD/MM/YYYY')";

	
	public static String fetchPortPairView = "select  a.tpp_id , a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, to_char(a.valid_till,'dd/mm/yyyy') validtill,a.pol as loading,     a.pod as departure, active " + 
			" from tariff_port_pair a  where  a.tariff_NO = ?  ";
	
	public static String fetchMRGPortPairView = "select  a.mpp_id as tpp_id , a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, to_char(a.valid_till,'dd/mm/yyyy') validtill,a.pol as loading,     a.pod as departure, active  \r\n" + 
			"			 from mrg_port_pair a  where  a.mrg_no  = ? ";
	
	public static String fetchCRRMRGPortPairView = "select  a.mpp_id as tpp_id , a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, to_char(a.valid_till,'dd/mm/yyyy') validtill,a.pol as loading,     a.pod as departure, active  \r\n" + 
			"from mrg_port_pair a  where  a.mrg_no  = ? and  a.pol = ? AND a.pod = ? AND a.valid_from <= TO_DATE(?, 'DD/MM/YYYY') AND a.valid_till >= TO_DATE(?, 'DD/MM/YYYY')";

	public static String quotationChargesQuery = "  select chargekey,sum(value) value from (select qc.QPP_ID || '$$' ||sm.sur_name || '$$' || "
			+ " ct.CONTAINER_TYPE_ID as chargekey,nvl(qc.rate,0) value" + " from tariff_container_charges qc, container_type ct, "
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

	public static String deleteCharges = " delete from tariff_container_charges  where "
			+ "(tariff_NO,tpp_id) in (select  tariff_NO,tpp_id  from tariff_port_pair where  tariff_NO = ? and active='Y') ";
	
	public static String deleteMRGCharges = " delete from mrg_container_charges  where \r\n" + 
			"			(mrg_no,mpp_id) in (select  mrg_no,mpp_id  from mrg_port_pair where  mrg_no = ? and active='Y')  ";

	public static String deletePortPair = " delete from tariff_port_pair where tariff_NO = ? and active='Y' ";
	
	public static String deleteMRGPortPair = " delete from mrg_port_pair where mrg_no = ? and active='Y' ";


	public static String deleteQuotation = "update tariff_header set active='N',modified_by=?,modified_dt=now()  where tariff_NO = ? ";
	
	public static String invalidportpair = "update tariff_port_pair set active='N' ,remarks=concat(remarks,'Inactive port pair'||?)  where tariff_NO = ? and tpp_id=? ";

	public static String invalidportpairMRG = "update mrg_port_pair set active='N' ,remarks=concat(remarks,'Inactive port pair'||?)  where mrg_no = ? and mpp_id=? ";

	public static String quotationPot = "select * from quotation_pot where quotation=? and qpp_id=?";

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
			+ " tariff_container_charges  QCC ,tariff_port_pair QPP,tariff_header Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and q.active='Y' ) a"
			+ " Inner join "
			+ " ("
			+ " select Max(Q.QUOTATION_NO) QUOTATION_NO ,QPP.POL,QPP.POD,Q.MLO_ID,Min(QPP.QPP_ID) QPP_ID from"
			+ " tariff_container_charges  QCC ,tariff_port_pair QPP,tariff_header Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and q.active='Y' group by QPP.POL,QPP.POD,Q.MLO_ID"
			+ " ) b on a.QUOTATION_NO=b.QUOTATION_NO and a.POL=b.POL and a.POD=b.POD and a.MLO_ID=b.MLO_ID  and a.QPP_ID=b.QPP_ID";
	public static String GET_LAST_QUOTATION_EDIT = "select distinct  a.QUOTATION_NO,a.SURCHARGE_ID,a.SUR_NAME,a.M20,a.M40,a.M45,a.D20,a.D40,a.D45,a.POL,a.POD,a.MLO_ID,a.QPP_ID  from  "
			+ " ("
			+ " select  Q.QUOTATION_NO,Q.CREATED_DT,QCC.SURCHARGE_ID,s.SUR_NAME,QCC.M20,QCC.M40,QCC.M45,QCC.D20,QCC.D40,QCC.D45,QPP.POL,QPP.POD,Q.MLO_ID,QPP.QPP_ID from"
			+ " tariff_container_charges  QCC ,tariff_port_pair QPP,tariff_header Q,Surcharge_master s"
			+ " where QCC.QUOTATION_NO=QPP.QUOTATION_NO and QPP.QPP_ID = QCC.QPP_ID  and QCC.SURCHARGE_ID=s.SUR_CODE"
			+ " and Q.QUOTATION_NO=QPP.QUOTATION_NO  and  QPP.POL=? and QPP.POD=? and q.MLO_ID=? and qpp.active='Y' and QPP.QUOTATION_NO<>?) a"
			+ " Inner join "
			+ " ("
			+ " select Max(Q.QUOTATION_NO) QUOTATION_NO ,QPP.POL,QPP.POD,Q.MLO_ID,Min(QPP.QPP_ID) QPP_ID from"
			+ " tariff_container_charges  QCC ,tariff_port_pair QPP,tariff_header Q,Surcharge_master s"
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

	public static String BULK_NEW_CREAT_QUOT = "INSERT " + "INTO tariff_header " + "  ( "
			+ "    QUOTATION_NO,  QUOTATION_DT,   MLO_ID,    SHIPPER_ID,    REMARKS, " + "    CURRENCY,    RATE,    CREATED_BY,    CREATED_DT,   "
			+ "    ACTIVE,    REF_FILE_NAME, " + "    NO_OFTRANS_PORTS,    QUOTATION_TYPE,    VESSEL,    VOYAGE,   PAYMENT_CENTER " + "  ) "
			+ " select   ?,  now(),   MLO_ID,    SHIPPER_ID,    CONCAT(remarks,?), "
			+ "    CURRENCY,    RATE,    ?,    now(),       ACTIVE,    REF_FILE_NAME, "
			+ "    NO_OFTRANS_PORTS,    QUOTATION_TYPE,    VESSEL,    VOYAGE,   PAYMENT_CENTER  from tariff_header where QUOTATION_NO=?";

	public static String BULK_NEW_CREAT_QUOT_PORT_PAIR = "INSERT " + "INTO tariff_port_pair " + "  ( "
			+ "    QPP_ID,    QUOTATION_NO,    TRANSSHIPMENT_FLAG,    POL,    POD,    POT,    SECTOR,    FREIGHT_STATUS,    VALID_FROM, "
			+ "    VALID_TILL,    ACTIVE,    SLOTLOSS,    POT_2,    TERMS_OF_SHIPMENT,    SHIPPER_ID,    PAYMENT_CENTER,    REMARKS " + "  ) "
			+ " select "
			+ "   QPP_ID,    ?,    TRANSSHIPMENT_FLAG,    POL,    POD,    POT,    SECTOR,    FREIGHT_STATUS,    to_date(?,'dd-mm-yyyy'), "
			+ "    to_date(?,'dd-mm-yyyy'),    ACTIVE,    SLOTLOSS,    POT_2,    TERMS_OF_SHIPMENT,    SHIPPER_ID,    PAYMENT_CENTER,    REMARKS "
			+ "    from tariff_port_pair where QUOTATION_NO =? and  QPP_ID=?";

	public static String BULK_NEW_CREAT_QUOT_CHARGE = "INSERT " + "INTO tariff_container_charges " + "  ( "
			+ "    QUOTATION_NO,QPP_ID,SURCHARGE_ID,M20, " + "    M40,M45,D20,D40,D45,R20,R40,OOG20, " + "    OOG40,RI20,RI40,TRANS_PORT_ID, "
			+ "    TYPE_LOAD_DIS " + "  ) " + " select  ?,QPP_ID,SURCHARGE_ID,M20, " + "    M40,M45,D20,D40,D45,R20,R40,OOG20, "
			+ "    OOG40,RI20,RI40,TRANS_PORT_ID, " + "    TYPE_LOAD_DIS  from tariff_container_charges  where QUOTATION_NO=? and QPP_ID=?";

	public static String BULK_MODIFICATION = "update tariff_port_pair set valid_till=to_date(?,'dd-mm-yyyy') ,remarks=?  where "
			+ " quotation_no=? and qpp_id=? and valid_from <= to_date(?,'dd-mm-yyyy')";
	
	public static String BULK_MODIFICATION_SIN = "update tariff_port_pair set valid_till=to_date(?,'dd-mm-yyyy') ,remarks=concat(?, remarks)  where "
			+ " quotation_no=? and qpp_id=?  and valid_from <= to_date(?,'dd-mm-yyyy')";

	public static String UPDATE_REMARKS_BULK = "update tariff_header set remarks=?,modified_by=?,modified_dt=now()  where quotation_no=?";
	
	public static String UPDATE_REMARKS_BULK_SIN = "update tariff_header set remarks=concat(?, remarks),modified_by=?,modified_dt=now()  where quotation_no=?";


	public static String checkingquots = "select     to_char(max(sailing_dt),'dd/mm/yyyy') invoicedt,quotation_no  from QuotwithInvoiceMatch where quotation_no=? AND get_port_iso(POL)=get_port_iso(?) AND get_port_iso(POD)=get_port_iso(?) group by quotation_no";

	public static String CUSTOMER_EMAIL = "select MLO_FINANCE_EMAIL from mlo_master  where MLO_FINANCE_EMAIL is not null and  mlo_code = ?";
	
	public static String UPDATE_PREVIOUS_QUOTATION="update tariff_port_pair set  active='N',override_quotation=?,remarks=CONCAT(remarks,?)    "
			+ "  where (quotation_no,qpp_id) in ( "
			+ " select tariff_port_pair.quotation_no as quotation_no,tariff_port_pair.qpp_id as qpp_id from quotation,tariff_port_pair  where "
			+ "  tariff_port_pair.quotation_no=quotation.quotation_no and tariff_port_pair.active='Y'  "
			+ "  and coalesce(tariff_port_pair.sector,'')=? and tariff_port_pair.pol=? and tariff_port_pair.pod=? and tariff_port_pair.shipper_id=? "
			+ "   and quotation.mlo_id=? and quotation.quotation_type=? and quotation.quotation_no <> ? and (tariff_port_pair.valid_from, tariff_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and is_trans=? and null_or_empty(all_in_rate,'N')=?";
	
	public static String QUOTATION_VALIDITY="select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) customer,qpp.quotation_no from quotation q,tariff_port_pair qpp where q.quotation_no=qpp.quotation_no  and upper(q.quotation_type)=upper(?) "+
" and mlo_id=? and qpp.shipper_id =? and qpp.terms_of_shipment=? and pol=? and pod=?  "+
"   and (valid_from, valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  "+
"   and q.active='Y' and qpp.active='Y' and qpp.sector=? and null_or_empty(q.all_in_rate,'N')=? and coalesce(substr(coalesce(QPP.remarks,q.REMARKS),0,  (case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>') =0  THEN length(coalesce(QPP.remarks,q.REMARKS)) ELSE  strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')-1 END)),'') like ";
	
	public static String QUOTATION_VALIDITY_SIN= " select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) customer,tariff_port_pair.quotation_no from quotation,tariff_port_pair  where "
			+ "  tariff_port_pair.quotation_no=quotation.quotation_no and tariff_port_pair.active='Y'  "
			+ "  and coalesce(tariff_port_pair.sector,'')=? and tariff_port_pair.pol=? and tariff_port_pair.pod=? and tariff_port_pair.shipper_id=? "
			+ "   and quotation.mlo_id=? and quotation.quotation_type=?  and (tariff_port_pair.valid_from, tariff_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and is_trans=? and null_or_empty(all_in_rate,'N')=?";
	
	
	public static String MRG_VALIDITY_SIN= " select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) \r\n" + 
			"customer,mrg_port_pair.mrg_no from quotation,mrg_port_pair  where \r\n" + 
			"mrg_port_pair.mrg_no=quotation.quotation_no and mrg_port_pair.active='Y'  \r\n" + 
			"and coalesce(mrg_port_pair.sector,'')=? and mrg_port_pair.pol=? and mrg_port_pair.pod=? and mrg_port_pair.shipper_id=? \r\n" + 
			"and quotation.mlo_id=? and quotation.quotation_type=?  and (mrg_port_pair.valid_from,\r\n" + 
			"mrg_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE) \r\n" + 
			"and is_trans=? and null_or_empty(all_in_rate,'N')=?";
	
	
	
	public static String GET_PORT_PAIR_EXIST="select coalesce(max(tpp_id),0) as qpp_id from  tariff_port_pair   where tariff_no=?  ";
			
	public static String GET_MRG_PORT_PAIR_EXIST="select coalesce(max(mpp_id),0) as qpp_id from  mrg_port_pair   where mrg_no=?  ";

	
	public static String GET_IWS_EXISTS="select count(*) from tariff_port_pair where shipper_id ='P00165' and quotation_no =?";
	
	public static String CHECK_PAYER="select payer_code,payer_active from payer_master where payer_short_name=? or payer_name=?   ";
	
	public static String INSERT_FILES="insert into quotation_files(quotation_no,file_name,file_path) values(?,?,?)";
	
	public static String deleteFiles="delete from  quotation_files where quotation_no=?";
	
	public static String GET_Files="select * from quotation_files where quotation_no=?";
	
	public static String RATE_QUOT_COMP="select distinct * from vw_rate_quot_comp(?)";
	
	public static String RATE_QUOT_COMP_SIN="select distinct * from vw_rate_quot_comp_sin(?)";
	
	public static String QUOTATION_PAYER_SIN= " select get_payer_shortname(tariff_port_pair.shipper_id) payer,to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(mlo_id) customer,tariff_port_pair.quotation_no,tariff_port_pair.qpp_id from quotation,tariff_port_pair  where "
			+ "  tariff_port_pair.quotation_no=quotation.quotation_no and tariff_port_pair.active='Y'  "
			+ "  and coalesce(tariff_port_pair.sector,'')=? and tariff_port_pair.pol=? and tariff_port_pair.pod=? and tariff_port_pair.shipper_id not in (?) "
			+ "   and quotation.mlo_id=? and quotation.quotation_type=?    and is_trans=? and null_or_empty(all_in_rate,'N')=?";
	
	public static String OF_RATE_QUOT_COMP_SIN="select distinct * from vw_of_rate_comp_new_old_quot(?,?,?,?)";
	
	public static String UPDATE_VERIFY_QUOT="update quotation set verify_flag=?,VERIFIED_BY=?,VERIFIED_dt=now() where quotation_no=?";

	public static String getSubSlot = "select mlo_code ,mlo_short_name  from mlo_master where is_sub_slot = 'Y'  and MLO_active='Y'    order by mlo_short_name";
	
	public static String INSERT_TRADE_LOG="	insert into trade_note_mail (mail_subject,emailid,sent_by,sent_date,mail_content,customer,category) values (?,?,?,now(),?,?,?)";
	
	public static final String UPDATE_TRADE_LOG = "update trade_note_mail set draft = 'N' ,status = 'A' where id = ? ";

	public static final String GET_MAIL_CONTENT = "select mail_content as mailcontent from trade_note_mail where id = ?";

	public static final String INSERT_TRADE_DRAFT_STATUS = "insert into trade_note_mail (mail_subject,emailid,sent_by,sent_date,mail_content,customer,category,draft,status) values (?,?,?,now(),?,?,?,'Y','P')";
	
	public static String GET_TRADE_LOG=" select subject,emailid,sentBy,custcategory,array_to_string(array_agg(distinct null_or_empty(mlo_short_name,'')), ',') customer  from "
			+ " (select  replace(regexp_split_to_table(customer,','),'''','') mlo,mail_subject subject,emailid emailId,sent_by sentBy,category custcategory,draft,status from trade_note_mail order by sent_date desc limit 2000) "
+ " a left join mlo_master on a.mlo=mlo_code  group by subject,emailid,sentBy,custcategory ";

//	public static String GET_TRADE_LOG=" select id,subject,emailid,sentBy,custcategory,array_to_string(array_agg(distinct null_or_empty(mlo_short_name,'')), ',') customer,draft,status,customer as cusCode  from (select  replace(regexp_split_to_table(customer,','),'''','') mlo,mail_subject subject,emailid emailId,sent_by sentBy,category custcategory,draft,status,id,customer from trade_note_mail) "
//+ " a left join mlo_master on a.mlo=mlo_code  group by subject,emailid,sentBy,custcategory,draft,status,id,cusCode order by draft = 'N' ";
	
	public static String Update_BULK_Comment = "update tariff_port_pair set  pricing_remarks =?  where "
			+ " quotation_no=? and qpp_id=? and valid_from <= to_date(?,'dd-mm-yyyy')";
	
	public static String GET_EMAIL_ID = "select array_to_string(array_agg(distinct null_or_empty(mail_id,'')), ',') as  emailid,mlo_name as customer,mlo_category custcategory from mlo_master left join email_bank "
	 +"  on mlo_code=customer_name where mlo_code =? group by mlo_name,mlo_category";

	public static String old_Quot = "select old_quotation_no from tariff_header where quotation_no = ?";
	public static String checkPrsnc_crr = "select count(*) from CUST_RATE_REQ where quotation_no = ?";
	public static String CRR_inactive = "update CUST_RATE_REQ_PORT_PAIR set active = 'N' where quotation_no = ?";
	
	
	public static String subslotcount ="select count(mlo_code) from mlo_master where mlo_short_name=? and is_sub_slot = 'Y'  and MLO_active='Y'";
	
	public static String subslotCode ="select mlo_code from mlo_master where mlo_short_name=? and is_sub_slot = 'Y'  and MLO_active='Y'";

	public static String CHECK_PAYER_LINK_EXISTS=" select count(*) from mlo_master_dtl  where mlo_code=? and payer_id=? and get_port_iso(port_code)=get_port_iso(?) and get_port_iso(pod)=get_port_iso(?) ";

}
