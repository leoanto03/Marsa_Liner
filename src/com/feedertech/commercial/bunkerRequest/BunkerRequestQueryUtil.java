package com.feedertech.commercial.bunkerRequest;

public class BunkerRequestQueryUtil {
	//public static final String bunkerqueryList = "select * from (select REQUEST_ID as requestNo,to_char(REQUEST_DATE,'dd/mm/yyyy') as requestDate,VOYAGE_ID as voyage,to_char(REQD_DT,'dd/mm/yyyy') as requiredDate,PLACE_OF_SUPPLY  as placeofSupply,CT_VESSEL_POSITION as vesselPosition, APPROVED_BY as bunkerApp   from bunker_request ORDER BY REQUEST_ID DESC)";
	

	public static final String bunkerqueryList = /*" select * from (select b.REQUEST_ID as requestNo,to_char(REQUEST_DATE,'dd/mm/yyyy') as requestDate,VOYAGE_ID as voyage,to_char(REQD_DT,'dd/mm/yyyy') as requiredDate,PLACE_OF_SUPPLY  as placeofSupply,CT_VESSEL_POSITION as vesselPosition, APPROVED_BY as bunkerApp, "+
			" (case when request_id in (select distinct v.REQUEST_ID from BUNKERREQUESTAPPROVAL_MAIL v) and   approve_mail is null then 'N' else 'Y' end ) as aproveMail from bunker_request b where REQUEST_ID not in (select request_no from bunker_quotation)  ORDER BY b.REQUEST_ID DESC ) as temp ";
			*/

	"  select * from ( "+
			"  select b.REQUEST_ID as requestNo,to_char(REQUEST_DATE,'dd/mm/yyyy') as requestDate,VOYAGE_ID as voyage,   "+
			"  to_char(REQD_DT,'dd/mm/yyyy') as requiredDate,PLACE_OF_SUPPLY  as placeofSupply,CT_VESSEL_POSITION as vesselPosition,   "+
			"   b.APPROVED_BY as bunkerApp,   (case when   "+
			"  approve_mail is null then 'N' else 'Y' end ) as aproveMail,vessel_name from bunker_request b   "+
			"   inner join vessel_master v on v.vessel_code = b.vessel_id where REQUEST_ID    not in    (select distinct request_no from po_bunker_supplied )) t  ORDER BY requestNo DESC   ";

	public static final String bunkerqueryConfirmList = " select * from (select b.REQUEST_ID as requestNo,to_char(REQUEST_DATE,'dd/mm/yyyy') as requestDate,VOYAGE_ID as voyage,to_char(REQD_DT,'dd/mm/yyyy') as requiredDate,PLACE_OF_SUPPLY  as placeofSupply,CT_VESSEL_POSITION as vesselPosition, APPROVED_BY as bunkerApp, "+
			" (case when request_id in (select distinct v.REQUEST_ID from BUNKERREQUESTAPPROVAL_MAIL v) and   approve_mail is null then 'N' else 'Y' end ) as aproveMail from bunker_request b where REQUEST_ID  in (select request_no from bunker_quotation WHERE STATUS='Approved')  ORDER BY b.REQUEST_ID DESC )  as temp";
			 
	/*
	public static final String getvessel = "select DISTINCT v.vessel_code as id ,v.vessel_name as text  from vessel_master v "
			+ "LEFT JOIN vessel_service_master vsm on vsm.vessel_code = v.vessel_code "
			+ "LEFT JOIN sector_master sm on vsm.sector_code = sm.sector_code "
			+ "LEFT JOIN VIEW_USER_RIGHTS_FOR_LIST ur on sm.sec_company_code = ur.company_code " + "where ur.form_code = ? and ur.user_id = ?";*/

	public static final String getvessel = "select DISTINCT v.vessel_code as id ,vessel_code||'-'||v.vessel_name as text  from vessel_master v where commercial_vessel_type !='T' order by vessel_code";
			 

	
	public static final String vessel_check = "select FLAG from vessel_master where vessel_code= ? ";
	
	public static final String check_required_date_valid = " select count(*) from voyage_port  where voyage_id=? and from_port_id=? and to_date(?,'DD/MM/YYYY') between (eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min))::date and (eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min))::date+2 ";
	
	public static final String SECTOT_COMPANY = "select sec_company_code from sector_master where sector_active ='Y' and sector_code =(select sector_id from voyage  where voyage_id=? limit 1) ";
	
	public static final String REQUSET_SECTOT_COMPANY = "select sec_company_code from sector_master where  sector_active ='Y' and sector_code =(select sector_id from voyage  where voyage_id=(select voyage_id from bunker_request  where request_id  =? limit 1) limit 1)";

	public static final String getvoyageid = " select voyage_id  from voyage union all select voyage  from (SELECT regexp_split_to_table('TP_VOYAGE,ADHOC,REPOSITION,OWN_VOYAGE', E',') AS voyage) t "; 
					  
			
			//"select voyage_id from voyage where vessel_code= ?  ";
	
	public static final String getport = "select port_code  as id , port_code  as text from port_master";
	
	public static final String requestidThirdparty = "  SELECT CASE WHEN MAX(request_id)  IS NULL THEN 'BRQT00001'  ELSE rpad(max(request_id),4,'BRQT')  ||lpad(cast(cast((SUBSTRING(MAX(request_id),6)) as int)+1  as text),5,'0')  END FROM bunker_request";

	public static final String requestid = " SELECT "
			+ "    COALESCE( "
			+ "        'BRQ' || LPAD( "
			+ "            CAST(SUBSTRING(MAX(request_id), 4)::INT + 1 AS TEXT), "
			+ "            5, "
			+ "            '0' "
			+ "        ), "
			+ "        'BRQ00001' "
			+ "    ) AS next_request_id "
			+ "FROM bunker_request "
			+ "WHERE request_id NOT LIKE 'BRQT%'; ";
	
	public static final String addbunker_request = "insert into bunker_request (REQUEST_ID," + "REQUEST_DATE,RECEIVED_BY,VESSEL_ID,VOYAGE_ID,"
			+ "REQD_DT,PLACE_OF_SUPPLY,NO_OF_SAIL_DAYS,CT_VESSEL_POSITION,REMARKS,"
			+ "CREATED_BY,CREATED_DT,requireDateTwo,place_of_supplyTwo,company_wise) "
			+ "values (?,TO_DATE(?,'DD-MM-YYYY'),?,?,?,TO_DATE(?,'DD-MM-YYYY'),?,?,?,?,?,current_timestamp,TO_DATE(?,'DD-MM-YYYY'),?,?)";

	public static final String bunkreq_dtl = "insert into bunker_request_dtl(request_id,"
			+ "bunker_type_id,quantity,QTY_AT_REQ,grade_req) values(?,?,?,?,?)";

	public static final String buker_type = "select bunker_id from bunker_type where bunker_description= ?";


	public static final String GET_BUNKER_REQUEST_HDR_FOR_EDIT = "select request_id as requestNo, to_char(REQUEST_DATE,'dd/mm/yyyy') as requestDate,VESSEL_ID as vesselCode, (SELECT VESSEL_NAME FROM VESSEL_MASTER WHERE VESSEL_CODE=VESSEL_ID) AS vessel, VOYAGE_ID as voyage, "
			+ "CASE  (SELECT FLAG from vessel_master where vessel_code= VESSEL_ID) WHEN  'S' then 'Owned - MARSALINER'  "+
 " when 'O' then 'Owned - Chartered out'  when 'C' then 'Chartered - MARSALINER' when 'J' then 'Chartered - JV' when  "+
 " 'T' then 'Third Party' when 'R' then 'Owners Trading' when 'U' then 'Owners - ThirdParty'  END AS vesselType, "
			+ "TO_CHAR(REQD_DT,'dd/MM/yyyy') as requiredDate,PLACE_OF_SUPPLY as portofSupply,NO_OF_SAIL_DAYS  as noofSailingDaysPriorSupply, "
			+ "CT_VESSEL_POSITION as currentVesselPosition, REMARKS as remarks,PLACE_OF_SUPPLYTWO as portofSupply1, to_char(REQUIREDATETWO,'dd/mm/yyyy') as requiredDateTo,coalesce(get_EMPNAME(APPROVE_MAIL),'-') as  aproveMail,to_char(APPROVE_MAIL_DATE,'dd/mm/yyyy') as approveMailDate"
			+ " from bunker_request where request_id=?";

	public static final String editVessel = "select vessel_name  from vessel_master where vessel_code =? ";
	// public static final String getvoyage =
	// "select voyage_id from voyage where vessel_id = ?";
	public static final String getvoyage = "SELECT  voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  FROM(	select voyage_id   from voyage  WHERE  vessel_id=? 	union all SELECT regexp_split_to_table('TP_VOYAGE,ADHOC,REPOSITION,OWN_VOYAGE', E',') AS voyage ) t ORDER BY voyage_id asc ";
			   
			
			//"SELECT  voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  FROM  voyage  WHERE  vessel_id=? AND voyage_id is not null  ORDER BY voyage_id asc";

	public static final String bunker_qtl_edit = "SELECT REQUEST_ID as requestNo, bunker_description AS type, QUANTITY AS qty,  QTY_AT_REQ AS rob, GRADE_REQ as grade FROM bunker_request_dtl join bunker_type bt on bt.bunker_id=bunker_type_id where REQUEST_ID=?";

	public static final String updatebunker_request = "update bunker_request set REQUEST_DATE = TO_DATE(?,'DD-MM-YYYY'),RECEIVED_BY = ?,VESSEL_ID = ?,VOYAGE_ID = ?,REQD_DT = TO_DATE(?,'DD-MM-YYYY'),PLACE_OF_SUPPLY = ?,CT_VESSEL_POSITION =?,NO_OF_SAIL_DAYS =?,MODIFIED_BY = ?,MODIFIED_DT = current_timestamp,REMARKS = ? ,requireDateTwo= TO_DATE(?,'DD-MM-YYYY'), place_of_supplyTwo =? where REQUEST_ID=?";
	
	public static final String updatebunker_request1 = "update bunker_request set REQUEST_DATE = TO_DATE(?,'DD-MM-YYYY'),RECEIVED_BY = ?,VESSEL_ID = ?,VOYAGE_ID = ?,REQD_DT = TO_DATE(?,'DD-MM-YYYY'),PLACE_OF_SUPPLY = ?,CT_VESSEL_POSITION =?,NO_OF_SAIL_DAYS =?,MODIFIED_BY = ?,MODIFIED_DT = current_timestamp,REMARKS = ? ,requireDateTwo= TO_DATE(?,'DD-MM-YYYY'), place_of_supplyTwo =?,company_wise=? where REQUEST_ID=?";

	public static final String bunkerreq_dtldelete = "delete from bunker_request_dtl where" + " REQUEST_ID = ?";
	
	public static final String bunkerdelete = "delete from bunker_request where REQUEST_ID = ?";
	
	public static final String bunkerreq_MailApprove_delete = " delete from BunkerRequestApproval_mail where REQUEST_ID = ? ";
	
	public static final String bunkerreq_approve = "update bunker_request set approved_by= ?,approved_dt= current_timestamp where REQUEST_ID = ?";

	public static final String bunkerreq_unlock = "update bunker_request set  approved_BY=null,approved_DT=null where REQUEST_ID = ?";

	public static final String UPDATE_BUNKER_REQ_DTL = "Update bunker_request_dtl set bunker_type_id = ?,quantity = ?,QTY_AT_REQ = ?,grade_req = ? where Request_Id = ? ";

	public static final String DELETE_ALL_BUNKER = " Delete from Bunker_Request_Dtl Where Request_Id in (?) ";

	public static final String sgetBunkerReport ="select REQUEST_ID,REQUEST_DATE,VESSEL_name,VOYAGE_ID,SUPPLIED_PORT,SUPPLY_DT,VENDOR_NAME,VENDOR_CREDIT_PERIOD,BUN_QUO_NO,BUN_REF_NO, "
			+ "sum(FUEL_QUANTITY) FUEL_QUANTITY,sum(gas_QUANTITY) gas_QUANTITY,sum(FUEL_RATE) FUEL_RATE,sum(gas_RATE) gas_RATE,sum(FUEL_TOTAL) FUEL_TOTAL,"
			+ "sum(GAS_TOTAL) GAS_TOTAL,INVOICE_DT,DUE_DT, voyage_HUB ,invoice_no,sum(confirmFuelQty) confirmFuelQty,sum(confirmGasQty) confirmGasQty,"
			+ "sum(confirmFuelRate) confirmFuelRate,sum(confirmGasRate) confirmGasRate,sum(confirmFuelTotal) confirmFuelTotal,sum(confirmGasTotal) confirmGasTotal, "
			+ "sum(confirmFuelTotal+confirmGasTotal) as  inv_usd_amt from "
			+ "( "
			+ "select distinct br.REQUEST_ID,to_char(REQUEST_DATE::date,'dd/mm/yyyy')  REQUEST_DATE,VESSEL_name,po.VOYAGE_ID as VOYAGE_ID,SUPPLIED_PORT, SUPPLY_DT,VENDOR_NAME,VENDOR_CREDIT_PERIOD,BUN_QUO_NO,BUN_REF_NO||' - '||po.purchase_order_no as BUN_REF_NO, FUEL_QUANTITY  ,gas_QUANTITY ,FUEL_RATE ,gas_RATE , FUEL_TOTAL ,GAS_TOTAL ,coalesce(to_char(INVOICE_DT,'dd/mm/yyyy'),'-')  INVOICE_DT,coalesce(to_char(DUE_DT,'dd/mm/yyyy'),'-') DUE_DT  , (case when v.company_wise='C0001' then 'DUBAI'  else 'SINGAPORE' end) as voyage_HUB "
			+ ",coalesce(pin.invoice_no,'-') invoice_no,confirmFuelQty,confirmGasQty,confirmFuelRate,confirmGasRate,confirmFuelTotal,confirmGasTotal "
			+ "from bunker_quotation bq inner join bunker_request br on   br.REQUEST_ID= bq.REQUEST_NO "
			+ "inner join vendor_master  vm on bq.SUPPLIER_ID =vm.vendor_code "
			+ "inner join BUNKERCONFIRM_APPROVE bca on br.REQUEST_ID= bca.BUN_REQ_NO "
			+ "inner join   vessel_master vmm on   br.vessel_id=vmm.vessel_code "
			+ "inner join  bunkerConfirmcalc bcc on bcc.BUNKER_QUOT_ID=bca.BUN_QUO_NO "
			+ "inner join view_bunker_rate vbr on vbr.BUNKER_QUOT_ID= bcc.BUNKER_QUOT_ID  and   bcc.bunker_type_id=vbr.bunker_type_id "
			+ "inner JOIN PO_BUNKER_SUPPLIED po ON br.REQUEST_ID=PO.REQUEST_NO  and po.PURCHASE_REF_NO=BUN_REF_NO and po.supplier_id=vm.vendor_code "
			+ "inner join view_Confirm_bunker_rate pod on  po.purchase_order_no=  pod.purchase_order_no and bcc.bunker_type_id=pod.bunker_type_id "
			+ "inner join view_voyage v on PO.VOYAGE_ID= v.VOYAGE_ID "
			+ "LEFT OUTER JOIN purchase_invoice_hdr pin ON   PO.PURCHASE_INV_NO=pin.invoice_no   "
			+ "where  REQUEST_DATE  >=to_date(?,'dd/mm/yyyy') and  REQUEST_DATE  <=to_date(?,'dd/mm/yyyy') "
			+ "group by br.REQUEST_ID,REQUEST_DATE,VESSEL_name,po.VOYAGE_ID,SUPPLIED_PORT,   SUPPLY_DT,VENDOR_NAME, "
			+ "VENDOR_CREDIT_PERIOD,BUN_QUO_NO,BUN_REF_No,INVOICE_DT,DUE_DT,pin.invoice_no,v.company_wise, "
			+ "FUEL_QUANTITY,gas_QUANTITY,FUEL_RATE,gas_RATE,FUEL_TOTAL,GAS_TOTAL,confirmFuelQty,confirmGasQty, "
			+ "confirmFuelRate,confirmGasRate,confirmFuelTotal,confirmGasTotal,po.purchase_order_no  ) t "
			+ " group by REQUEST_ID,REQUEST_DATE,VESSEL_name,VOYAGE_ID,SUPPLIED_PORT,SUPPLY_DT,VENDOR_NAME,VENDOR_CREDIT_PERIOD,BUN_QUO_NO,BUN_REF_NO, "
			+ "INVOICE_DT,DUE_DT,invoice_no,voyage_HUB  order by BUN_REF_No asc";
	
	public static final String sgetVesselName = " select SIMVESSELNAME(?) ";
	
	public static final String sgetvoyageCompany =" select SEC_COMPANY_CODE from  voyage inner join sector_master on sector_code=sector_id where voyage_id= ? ";


	public static final String sgetBR_REFNO_APP = " select nextval('BR_REFNO_APP') as BR_REFNO_APP ";

	public static final String BunkerRequestApproval_mail = "  insert into BunkerRequestApproval_mail (refNo,request_id,emp_id,email_id) values (?,?,?,?) ";
	
	public static final String sgetEmpID = "   select distinct emp_id,request_id from BunkerRequestApproval_mail where  refNo::text =? ";
	
	public static final String sgetCheckApproved = "   select coalesce(APPROVE_MAIL,'-') as  APPROVE_MAIL from  bunker_request where request_id in (select distinct request_id from BunkerRequestApproval_mail where  refNo::text = ? )";
	
	public static final String updateBunkerApprovalMail = " update bunker_request set APPROVE_MAIL=?,APPROVE_MAIL_DATE=current_timestamp where request_id=? ";

	public static final String GET_PORT_ETA_CHECK = "with a as(select * from ( (SELECT ROW_NUMBER() over (order by port_sequence)::text rn,eta,(eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min)) etd from voyage_port where from_port_id =? and  voyage_id =? order by port_sequence limit 1) "
			+ " union "
			+ " (select 'S'||ROW_NUMBER() over (order by port_sequence)  rn,eta,(eta + interval '1 HOUR'*(port_stay_hour+berth_hour) + interval '1 minute'*(port_stay_min+berth_min)) etd from vsl_voyage_schedule_dtl  where port_code  =? and vsl_voyage_schedule_id  in(select vsl_voyage_schedule_id from vsl_voyage_schedule  where  voyage_id = ? ) order by port_sequence limit 1) ) at order by  rn,eta limit 1) "
			+ " select case when count(*)=0 then true when to_date(?,'dd/mm/yyyy') between eta::date and etd::date then false else true end from a group by eta,etd limit 1";

	public static final String Bunker_Rob_id = "select * from fn_generate_reference_no('bunker_rob_entry','bunker_rob_id','BRE',4)";

	public static final String addbunker_rob_entry = "insert into bunker_rob_entry (bunker_rob_id,vessel,voyage,port,lsfo,lsgo,vsfo,vsgo,date,created_by,created_dt)values (?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,now())";

	public static final String bunkerRobList = "select bunker_rob_id as id,vessel as vesselCode,voyage voyageCode,port lastPort,coalesce(lsfo,0) as  lsfo,coalesce(lsgo,0) as lsgo,coalesce(vsfo,0) as vsfo,coalesce(vsgo,0) as vsgo,to_char(date,'dd/mm/yyyy') as date from bunker_rob_entry order by bunker_rob_id desc";

	public static final String GET_LAST_PORT = "SELECT to_port_id FROM voyage_port vp WHERE voyage_id = ? AND to_port_id IS NOT null GROUP BY to_port_id,port_sequence\r\n"
			+ "ORDER BY port_sequence desc LIMIT 1;";

	public static final String GET_BUNKER_ROB_FOR_EDIT = "select bunker_rob_id as id,vessel as vesselCode,voyage as voyageCode,port as lastPort,lsfo as lsfo,lsgo as lsgo,vsfo as vsfo,vsgo as vsgo,to_char(date,'dd/mm/yyyy') as date from bunker_rob_entry where bunker_rob_id = ?";

	public static final String update_bunker_rob_entry = "update bunker_rob_entry set vessel = ?,voyage = ?,port = ?,lsfo = ?,lsgo = ?,vsfo = ?,vsgo = ?,date=to_date(?,'dd/mm/yyyy'),modified =?,modified_dt = now() where bunker_rob_id = ?";

	public static final String bunkerRobdelete = "delete from bunker_rob_entry where bunker_rob_id = ?";
	
	
	// Add these to BunkerRequestQueryUtil.java
	public static final String GET_BUNKER_APPROVAL_HDR = "SELECT REQUEST_ID as requestNo, to_char(REQUEST_DATE,'dd/mm/yyyy') as requestDate, "
	        + "(SELECT VESSEL_NAME FROM VESSEL_MASTER WHERE VESSEL_CODE=VESSEL_ID) AS vessel, VOYAGE_ID as voyage, "
	        + "to_char(REQD_DT,'dd/mm/yyyy') as requiredDate, to_char(REQUIREDATETWO,'dd/mm/yyyy') as requiredDateTo, "
	        + "PLACE_OF_SUPPLY as portofSupply, CT_VESSEL_POSITION as currentVesselPosition "
	        + "FROM bunker_request WHERE REQUEST_ID = ?";

	public static final String GET_BUNKER_APPROVAL_DTL = "SELECT bt.bunker_description AS type, bd.QUANTITY AS qty, "
	        + "bd.QTY_AT_REQ AS rob, bd.GRADE_REQ as grade "
	        + "FROM bunker_request_dtl bd "
	        + "JOIN bunker_type bt ON bt.bunker_id = bd.bunker_type_id "
	        + "WHERE bd.REQUEST_ID = ?";
	
	

}
