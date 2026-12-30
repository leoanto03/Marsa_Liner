package com.feedertech.salesmktg.transquot;

public class TransQuotQueryUtil {

	public static String GETCODESTANDARDALL = "select * from (select  distinct   a.quotation_type quotationType,e.emp_id loginempid,qpp.hold_release as holdrelease, a.is_prmoc  prmocst,null_or_empty(verify_flag,'N')  verifyflag,get_payer_shortname(null_or_empty(qpp.shipper_id , a.shipper_id)) payername,QPP.qpp_id,QPP.ACTIVE activeportpair,e.company_code loginuserlocation,case when a.approved_by is null or coalesce(a.approved_by,'')='' then 'N' else 'Y' end  as approveby ,a.quotation_no quotationNo, to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,qpp.pol,qpp.pod, coalesce(null_or_empty(a.container_type,'-'),'-') as containerType,null_or_empty(a.tendor_share,'0') as tendershare, "
			+ "b.mlo_name mloName,b.mlo_category  mloCategory,a.created_dt createDate,coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 "
			+ "THEN length(coalesce(a.remarks,'')) ELSE  strpos(substr(coalesce(a.remarks,''), 1),'<>')-1 END)),'')	 remarks, TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') "
			+ " validFrom, TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill, QPP.SECTOR sector,qpp.terms_of_shipment as termsofshipment"+
			" from quotation a inner join cust_rate_req crr on crr.quotation_no=a.old_quotation_no "+ 
			 " inner join mlo_master b on a.mlo_id = b.mlo_code "+
					 " inner join    QUOTATION_PORT_PAIR QPP    on  a.QUOTATION_NO=QPP.QUOTATION_NO "+ 
				
			  " left join employee_master e on e.emp_id=? where  QPP.active='Y' and a.quotation_no like '%QT%'";
		

	public static String GET_QUOTATION = "select * from (select distinct quotation_no quotationNo,CREATED_DT from  quotation where quotation_no like 'GQT1%' and active='Y')  a order by created_dt desc";
	/*
	 * "select * from (select " +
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

	public static String ports = "select distinct port_code,port_name,port_desc,port_iso_code from port_master where "
			+ "upper(port_status)='Y' order by port_code asc";

	public static String portPairQuery = " select port_id from sector_port " + "where sector_id = ? order by port_id";

	public static String containerQuery = " select container_type_id,"
			+ " container_type from container_type where  container_type not in('R40','R20','OOG20','OOG40','RI20','RI40') order by container_type_id ";

	public static String getSurcharge = " select sur_code,sur_name " + " from surcharge_master where active='Y' order by TRID ";

	public static String quotationNoQuery = " SELECT CASE WHEN MAX(Quotation_no) IS NULL THEN 'QT0001'  ELSE "
			+ " 'QT' || (max(to_number(substr(quotation_no,3)))+1) END " + "  As Quotation FROM Quotation ";

	public static String insertQuotationQuery = "insert into quotation(" + " quotation_no,quotation_dt,mlo_id,payment_terms,"
			+ " payment_mode,remarks,currency,rate,created_by,created_dt,active," + "shipper_id,quotation_type,Vessel,voyage,old_quotation_no)"
			+ " values(?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?,?, SYSDATE,?,?,?,?,?,?) ";

	public static String updateQuotationQuery = "update quotation set quotation_dt=to_date(?,'dd-mm-yy'),mlo_id=?,payment_terms=?,"
			+ " payment_mode=?,remarks=?,currency=?,rate=?,modified_by=?,modified_dt=SYSDATE,active=?,"
			+ "shipper_id=?,quotation_type=?,Vessel=?,voyage=? where quotation_no=?";

	public static String findSurchargeCode = "select sur_code from surcharge_master where trim(sur_name)=trim(upper(?))";

	public static String findcontainerId = " select container_type_id," + " container_type from container_type where  container_type=upper(?) ";

	public static String insertQuotationChargesQuery = " insert into QUOTATION_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " CONTAINER_TYPE_ID,SURCHARGE_ID,RATE,trans_port_id) values (?,?,?,?,?,?) ";

	public static String insertQuotationServiceQuery = " insert into quotation_service (QUOTATION_NO,QPP_ID, service,trans_id) values (?,?,?,?) ";

	public static String GetServiceQuotation = "select * from quotation_service where QUOTATION_NO=? and QPP_ID=? order by trans_id";

	public static String insertQuotationChargesQueryTrans = " insert into QUOTATION_CHARGES_TRANS (QUOTATION_NO,QPP_ID,"
			+ " CONTAINER_TYPE_ID,SURCHARGE_ID,RATE,trans_port_id) values (?,?,?,?,?,?) ";

	public static String insertQuotationPortPair = " insert into " + " quotation_port_pair(qpp_id,QUOTATION_NO,"
			+ " transshipment_flag,pol,pod,pot,sector,freight_status," + " valid_from,valid_till,terms_of_shipment) values	(?,?,?,?,?,?,?,?,"
			+ " to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy'),?) ";

	public static String insertQuotationPot = "insert into quotation_pot (qpp_id,quotation,POT) values(?,?,?)";

	public static String fetchQuotHeader = "select a.RATE," + "to_char(a.quotation_dt,'dd/mm/yyyy') quotation_dt," + "a.remarks,c.mlo_name,"
			+ "d.currency_code,d.currency_name,e.payer_name payer,quotation_type,Vessel,voyage, coalesce(null_or_empty(a.container_type,'-'),'-') as containerType,null_or_empty(a.tendor_share,'0') as tendershare from QUOTATION a,"
			+ "mlo_master c,currency_master d,payer_master e" + " where a.mlo_id=c.mlo_code and a.shipper_id=e.payer_code and "
			+ "a.currency=d.currency_code and a.QUOTATION_NO = ?";

	public static String fetchPortPairView = " select a.qpp_id, a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, "
			+ "to_char(a.valid_till,'dd/mm/yyyy') validtill," + "a.pol as loading, " + " a.pod as departure,active,"
			+ "a.pot as transhipment,terms_of_shipment from " + " quotation_port_pair a where  a.QUOTATION_NO = ?     order by a.qpp_id";

	public static String quotationChargesQuery = "  select chargekey,sum(value) value from (select qc.QPP_ID || '$$' ||sm.sur_name || '$$' || "
			+ " ct.CONTAINER_TYPE_ID as chargekey,nvl(qc.rate,0) value" + " from QUOTATION_CHARGES qc, container_type ct, "
			+ " surcharge_master sm WHERE QUOTATION_NO=? " + " and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID"
			+ " =sm.SUR_CODE) a group by chargekey";

	public static String editquotationChargesQuery = "select chargekey, value from (select qc.QPP_ID || '$$' || sm.sur_name || '$$' ||  ct.CONTAINER_TYPE_ID || '$$' || trans_port_id as chargekey,nvl(qc.rate,0) value from QUOTATION_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE) a ";

	public static String editquotationChargQuery = "select sur_code,sur_name "
			+ "  from (select sur_code,sur_name "
			+ "   from QUOTATION_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE  and DEFAULT_VALUE='N' ) a ";

	public static String quotationChargesTranQuery = " select chargekey,sum(value) value from (select qc.QPP_ID || '$$' ||qc.surcharge_id || '$$' ||  ct.CONTAINER_TYPE_ID as chargekey,nvl(qc.rate,0) value"
			+ " from QUOTATION_CHARGES_TRANS qc, container_type ct WHERE QUOTATION_NO=?"
			+ " and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID ) a group by chargekey";

	public static String getSurcharge_Defalut = " select sur_code,sur_name " + " from surcharge_master where  sur_name like 'OF%' ";

	public static String getSurcharge_NDefalut = " select sur_code,sur_name " + " from surcharge_master   order by TRID ";

	public static String deletePOT = " delete from quotation_pot " + " where  quotation=? ";

	public static String deleteCharges = " delete from quotation_charges " + " where QUOTATION_NO=? ";

	public static String deleteChargesTrans = " delete from QUOTATION_CHARGES_TRANS " + " where QUOTATION_NO=? ";

	public static String deletePortPair = " delete from quotation_port_pair where QUOTATION_NO = ? ";

	public static String deleteService = " delete from quotation_service where QUOTATION_NO = ? ";

	public static String deleteQuotation = "update QUOTATION set active='N'" + " where QUOTATION_NO = ? ";

	public static String quotationPot = "select * from quotation_pot where quotation=? and qpp_id=?";

	public static String VESSEL = "select vessel_code vesselCode,vessel_name vesselName from vessel_master   order by vessel_name";

	public static String VOYAGE = "select voyage_id voyageCode ,vessel_id from voyage  order by voyage_id";

	public static String GET_VOYAGE = "select voyage_id voyageCode,vessel_optr from voyage ";

	public static String POT_PORTS = "select port_code,port_name,port_desc from port_master where "
			+ "upper(port_status)='Y'  order by port_code asc";// and port_name
																// in('JAL','PKL','PKG','CMB','MAA','SIN')


	public static String updatePop_Up="update quotation_port_pair set hold_release=? where quotation_no=? and qpp_id=?";

}
