package com.feedertech.salesmktg.bkgrequest;

import com.feedertech.common.util.CommonExcelUtils;

public class BookingRequestQueryUtil {

	/*
	 * public final static String GETBOOKINGREQUESTLIST =
	 * "select * from ( select hdr.book_req_id bookingRequestNo ,hdr.voyage_no, hdr.VESSEL_ID vesselId, dtl.book_dtl_id bookingDetailId, dtl.POL pol,dtl.POD pod,mlo_name mloname from BOOKING_REQUEST_DETAIL dtl,mlo_master, BOOKING_REQUEST_HEADER hdr"
	 * +
	 * " where mlo_code=mlo and hdr.book_req_id=dtl.book_req_id and dtl.POD is not null ORDER BY hdr.CREATED_DATE DESC ) WHERE  rownum <= 100 "
	 * ;
	 */
	
	public final static String GET_booking_list_supreetha = "select  * from ( select dtl.ex_voyage as exvoyage,weight,hdr.book_req_id as bookingRequestNo ,hdr.voyage_no, vm.VESSEL_NAME as vesselId, dtl.book_dtl_id as bookingDetailId,dtl.total_tues totTeus,is_delete as urIsDelete,is_modify as  urIsEdit,is_view as urIsView,is_print as usIsPrint,dtl.stack as stackCode, "
			+ " dtl.POL as pol,dtl.POD as pod,mlo_name as mloname, to_char(dtl.BOOK_REQ_DT,'dd/MM/yyyy') AS bookReqDt from "
			+ " BOOKING_REQUEST_DETAIL dtl,mlo_master, BOOKING_REQUEST_HEADER hdr,sector_master s,VIEW_USER_RIGHTS_FOR_LIST ur,VESSEL_MASTER vm where mlo_code=mlo "
			+ " and hdr.book_req_id=dtl.book_req_id and vm.VESSEL_CODE = hdr.VESSEL_ID "
			+ " and dtl.POD is not null "
			+ " AND s.sector_code = hdr.sector_id "
			+ " and ur.company_code = s.sec_company_code and hdr.voyage_no in (select voyage_id from voyage  where sector_id ='UAE COASTAL') "
			+ " and form_code = ? and user_id = ? "
			+ " ORDER BY hdr.CREATED_DATE DESC limit 100000) as text ";

	public static String GETBOOKINGREQUESTLIST(String portLists,String company) {
		if (portLists != null) {
			return " select  * from ( select dtl.ex_voyage as exvoyage,weight,hdr.book_req_id as bookingRequestNo ,hdr.voyage_no, vm.VESSEL_NAME as vesselId, dtl.book_dtl_id as bookingDetailId,dtl.total_tues totTeus, is_delete as urIsDelete,is_modify as urIsEdit,is_view as urIsView,is_print as usIsPrint,dtl.stack as stackCode,"
					+ "dtl.POL as pol,dtl.POD as  pod,mlo_name  as  mloname, to_char(dtl.BOOK_REQ_DT,'dd/MM/yyyy') AS bookReqDt from"
					+ " BOOKING_REQUEST_DETAIL dtl,mlo_master, BOOKING_REQUEST_HEADER hdr,sector_master s,VIEW_USER_RIGHTS_FOR_LIST ur,VESSEL_MASTER vm where mlo_code=mlo"
					+ " and hdr.book_req_id=dtl.book_req_id and vm.VESSEL_CODE = hdr.VESSEL_ID "
					+ " and dtl.POD is not null"
					+ " AND s.sector_code = hdr.sector_id"
					+ " and ur.company_code = s.sec_company_code"
					+ " and form_code = ? and user_id = ?"
					+ " AND (" + " dtl.pol " + "IN(" + portLists + ")) " + " ORDER BY hdr.CREATED_DATE DESC limit 10000) as text";
		} else {
			
			if(!CommonExcelUtils.checkEmptyString(company).equals("C0001")){
				return "select  * from ( select dtl.ex_voyage as exvoyage,weight,hdr.book_req_id as bookingRequestNo ,hdr.voyage_no, vm.VESSEL_NAME as vesselId, dtl.book_dtl_id as bookingDetailId,dtl.total_tues totTeus,is_delete as urIsDelete,is_modify as  urIsEdit,is_view as urIsView,is_print as usIsPrint,dtl.stack as stackCode,"
						+ "dtl.POL as pol,dtl.POD as pod,mlo_name as mloname, to_char(dtl.BOOK_REQ_DT,'dd/MM/yyyy') AS bookReqDt from"
						+ " BOOKING_REQUEST_DETAIL dtl,mlo_master, BOOKING_REQUEST_HEADER hdr,sector_master s,VIEW_USER_RIGHTS_FOR_LIST ur,VESSEL_MASTER vm where mlo_code=mlo"
						+ " and hdr.book_req_id=dtl.book_req_id and vm.VESSEL_CODE = hdr.VESSEL_ID "
						+ " and dtl.POD is not null"
						+ " AND s.sector_code = hdr.sector_id"
						+ " and ur.company_code = s.sec_company_code"
						+ " and form_code = ? and user_id = ?  and dtl.POL NOT IN('IRBND','IRBIK')"
						+ " ORDER BY hdr.CREATED_DATE DESC limit 10000) as text ";	
			}else{
				return "select  * from ( select dtl.ex_voyage as exvoyage,weight,hdr.book_req_id as bookingRequestNo ,hdr.voyage_no, vm.VESSEL_NAME as vesselId, dtl.book_dtl_id as bookingDetailId,dtl.total_tues totTeus,is_delete as urIsDelete,is_modify as  urIsEdit,is_view as urIsView,is_print as usIsPrint,dtl.stack as stackCode, "
						+ "dtl.POL as pol,dtl.POD as pod,mlo_name as mloname, to_char(dtl.BOOK_REQ_DT,'dd/MM/yyyy') AS bookReqDt from "
						+ " BOOKING_REQUEST_DETAIL dtl join mlo_master on mlo_code=mlo "
						+ " join  BOOKING_REQUEST_HEADER hdr on hdr.book_req_id=dtl.book_req_id "
						+ " join sector_master s on s.sector_code = hdr.sector_id "
						+ " join VIEW_USER_RIGHTS_FOR_LIST ur on  ur.company_code = s.sec_company_code "
						+ " join VESSEL_MASTER vm on vm.VESSEL_CODE = hdr.VESSEL_ID  "
						+ " where  hdr.CREATED_DATE is not null and dtl.POD is not null   and form_code = ? and user_id = ? "
						+ " ORDER BY hdr.CREATED_DATE DESC limit 10000) as text";	
			}
		}

	}
	
	public static String GETBOOKINGREQUESTLIST_SIN_USER(String portLists,String company) {
		if (portLists != null) {
			return " select  * from ( select dtl.ex_voyage as exvoyage,weight,hdr.book_req_id as bookingRequestNo ,hdr.voyage_no, vm.VESSEL_NAME as vesselId, dtl.book_dtl_id as bookingDetailId,dtl.total_tues totTeus, is_delete as urIsDelete,is_modify as urIsEdit,is_view as urIsView,is_print as usIsPrint,dtl.stack as stackCode,"
					+ "dtl.POL as pol,dtl.POD as  pod,mlo_name  as  mloname, to_char(dtl.BOOK_REQ_DT,'dd/MM/yyyy') AS bookReqDt from"
					+ " BOOKING_REQUEST_DETAIL dtl,mlo_master, BOOKING_REQUEST_HEADER hdr,sector_master s,VIEW_USER_RIGHTS_FOR_LIST ur, "
					+ " VESSEL_MASTER vm where mlo_code=mlo"
					+ " and hdr.book_req_id=dtl.book_req_id and vm.VESSEL_CODE = hdr.VESSEL_ID "
					+ " and hdr.voyage_no in (select voyage_id from voyage where mktg_flag = 'SIN-MKTG') "
					+ " and dtl.POD is not null"
					+ " and form_code = ? and user_id = ?"
					+ " AND (" + " dtl.pol " + "IN(" + portLists + ")) " + " ORDER BY hdr.CREATED_DATE DESC limit 100000) as text";
		} else {
			
			if(!CommonExcelUtils.checkEmptyString(company).equals("C0001")){
				return "select  * from ( select dtl.ex_voyage as exvoyage,weight,hdr.book_req_id as bookingRequestNo ,hdr.voyage_no, vm.VESSEL_NAME as vesselId, dtl.book_dtl_id as bookingDetailId,dtl.total_tues totTeus,is_delete as urIsDelete,is_modify as  urIsEdit,is_view as urIsView,is_print as usIsPrint,dtl.stack as stackCode,"
						+ "dtl.POL as pol,dtl.POD as pod,mlo_name as mloname, to_char(dtl.BOOK_REQ_DT,'dd/MM/yyyy') AS bookReqDt from"
						+ " BOOKING_REQUEST_DETAIL dtl,mlo_master, BOOKING_REQUEST_HEADER hdr,sector_master s,VIEW_USER_RIGHTS_FOR_LIST ur,VESSEL_MASTER vm where mlo_code=mlo"
						+ " and hdr.book_req_id=dtl.book_req_id and vm.VESSEL_CODE = hdr.VESSEL_ID "
						+ " and hdr.voyage_no in (select voyage_id from voyage where mktg_flag = 'SIN-MKTG') "
						+ " and dtl.POD is not null"
						+ " AND s.sector_code = hdr.sector_id"
						+ " and ur.company_code = s.sec_company_code"
						+ " and form_code = ? and user_id = ?  and dtl.POL NOT IN('IRBND','IRBIK')"
						+ " ORDER BY hdr.CREATED_DATE DESC limit 100000) as text ";	
			}else{
				return "select  * from ( select dtl.ex_voyage as exvoyage,weight,hdr.book_req_id as bookingRequestNo ,hdr.voyage_no, vm.VESSEL_NAME as vesselId, dtl.book_dtl_id as bookingDetailId,dtl.total_tues totTeus,is_delete as urIsDelete,is_modify as  urIsEdit,is_view as urIsView,is_print as usIsPrint,dtl.stack as stackCode,"
						+ "dtl.POL as pol,dtl.POD as pod,mlo_name as mloname, to_char(dtl.BOOK_REQ_DT,'dd/MM/yyyy') AS bookReqDt from"
						+ " BOOKING_REQUEST_DETAIL dtl,mlo_master, BOOKING_REQUEST_HEADER hdr,sector_master s,VIEW_USER_RIGHTS_FOR_LIST ur,VESSEL_MASTER vm where mlo_code=mlo"
						+ " and hdr.book_req_id=dtl.book_req_id and vm.VESSEL_CODE = hdr.VESSEL_ID "
						+ " and hdr.voyage_no in (select voyage_id from voyage where mktg_flag = 'SIN-MKTG') "
						+ " and dtl.POD is not null"
						+ " AND s.sector_code = hdr.sector_id"
						/*+ " and ur.company_code = s.sec_company_code"*/
						+ " and form_code = ? and user_id = ?"
						+ " ORDER BY hdr.CREATED_DATE DESC limit 100000 ) as text ";	
			}
		}

	}
	
	
	public final static String GET_VESSEL_SIN = "select distinct id,text from (select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a, vessel_master v, "
			+ " vessel_service_master vsm, sector_master sm, voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on emp.emp_id = ur.user_id where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code "
			+ " and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')))"
			+ " and voy.vessel_id=v.vessel_code and ur.form_code = ? and emp.emp_id = ? "
			+ " union "
			+ " select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a "
			+ " inner join  vessel_master v on a.vessel_id = v.vessel_code  inner join vessel_service_master vsm on vsm.vessel_code = v.vessel_code "
			+ " inner join sector_master sm on vsm.sector_code=sm.sector_code "
			+ " where (vsm.sector_code = 'ADHOC1' or vsm.sector_code = 'SGS') )temp order by  id ";

	public final static String GET_VESSEL_SIN_JEASON = "select distinct id,text from (select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a, vessel_master v, "
			+ " vessel_service_master vsm, sector_master sm, voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on emp.emp_id = ur.user_id where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code "
			+ " and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')) or (from_port_id in ('MYPKG','KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN') or to_port_id in  ('MYPKG','KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN'))  or sector_id in ('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','COSMOS','FMS','ADHOC','FAS') or null_or_empty(voy.mktg_flag,'')='SIN-MKTG')"
			+ " and voy.vessel_id=v.vessel_code and ur.form_code = ? and emp.emp_id = ? "
			+ " union "
			+ " select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a "
			+ " inner join  vessel_master v on a.vessel_id = v.vessel_code  inner join vessel_service_master vsm on vsm.vessel_code = v.vessel_code "
			+ " inner join sector_master sm on vsm.sector_code=sm.sector_code "
			+ " where vsm.sector_code = 'ADHOC1' )temp order by  id ";
	
	public final static String GET_VESSEL_MY = "select distinct id,text from (select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a, vessel_master v, "
			+ " vessel_service_master vsm, sector_master sm, voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on emp.emp_id = ur.user_id where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code "
			+ " and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG')))"
			+ " and voy.vessel_id=v.vessel_code and ur.form_code = ? and emp.emp_id = ? "
			+ " union "
			+ " select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a, vessel_master v, "
			+ " vessel_service_master vsm,sector_master sm,voyage voy  where a.vessel_id = v.vessel_code "
			+ "and vsm.vessel_code = v.vessel_code and vsm.sector_code = 'ADHOC1' )temp order by  id ";

	public final static String GET_VESSEL_MALAYSIA = "select distinct id,text from (select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a, vessel_master v, vessel_service_master vsm, sector_master sm, voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur inner join employee_master emp on emp.emp_id = ur.user_id where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and voy.company_wise = 'C0028' and voy.vessel_id=v.vessel_code and ur.form_code = ? and emp.emp_id = ? union select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a, vessel_master v, vessel_service_master vsm,sector_master sm,voyage voy  where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code and vsm.sector_code = 'ADHOC1' )temp order by  id ";

	public final static String GET_VESSEL = "select distinct id,text from (select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a, vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? union select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a, vessel_master v, vessel_service_master vsm,sector_master sm  where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code and vsm.sector_code = 'ADHOC1' )temp order by  id ";

	public final static String GET_VESSEL_SUPREETHA = "select distinct id,text from (select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a, vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? union select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a, vessel_master v, vessel_service_master vsm,sector_master sm  where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code and vsm.sector_code = 'ADHOC1' )temp where id in (select vessel_code from vessel_service_master where sector_code='UAE COASTAL') order by  id  ";

	// public final static String GET_QUOTATION =
	// "SELECT DISTINCT Q1.QUOTATION_NO,Q2.RATE FROM QUOTATION
	// Q,QUOTATION_PORT_PAIR Q1,QUOTATION_CHARGES Q2 WHERE Q.QUOTATION_NO =
	// Q1.QUOTATION_NO AND Q1.QUOTATION_NO = Q2.QUOTATION_NO AND
	// TO_DATE(SYSDATE,'DD/MM/YYYY')<TO_DATE(Q1.VALID_TILL,'DD/MM/YYYY' ) AND
	// Q.MLO_ID='ML4481' AND Q1.POL='JAL' AND Q1.POD= 'BIK'";
	//public final static String GET_QUOTATION = "SELECT DISTINCT Q1.QUOTATION_NO ,Q2.M20,Q2.M40,Q2.M45,Q2.D20,Q2.D40,Q2.D45 FROM QUOTATION Q,QUOTATION_PORT_PAIR Q1,QUOTATION_CONTAINER_CHARGES Q2  WHERE Q.QUOTATION_NO = Q1.QUOTATION_NO AND Q1.QUOTATION_NO = Q2.QUOTATION_NO  AND (now(),'DD/MM/YYYY') between  (Q1.VALID_from,'DD/MM/YYYY' ) and  (Q1.VALID_TILL,'DD/MM/YYYY') and q.active='Y' AND Q.MLO_ID= ? AND Q1.POL= ? AND Q1.POD= ?";
	/*public final static String GET_QUOTATION ="SELECT DISTINCT Q1.QUOTATION_NO ,Q2.M20,Q2.M40,Q2.M45,Q2.D20,Q2.D40,Q2.D45 FROM QUOTATION Q,QUOTATION_PORT_PAIR Q1,QUOTATION_CONTAINER_CHARGES Q2 "
			+ "WHERE Q.QUOTATION_NO = Q1.QUOTATION_NO AND Q1.QUOTATION_NO = Q2.QUOTATION_NO  AND now() :: date between  Q1.VALID_from:: date "
			+ "and  case when Q1.VALID_TILL is null then now():: date else VALID_TILL:: date end and q.active='Y' AND Q.MLO_ID= ? AND Q1.POL= ? AND Q1.POD= ? ";*/
	
	public final static String GET_QUOTATION ="SELECT DISTINCT Q1.QUOTATION_NO ,Q2.M20,Q2.M40,Q2.M45,Q2.D20,Q2.D40,Q2.D45 FROM QUOTATION Q,QUOTATION_PORT_PAIR Q1,QUOTATION_CONTAINER_CHARGES Q2 WHERE Q.QUOTATION_NO = Q1.QUOTATION_NO AND Q1.QUOTATION_NO = Q2.QUOTATION_NO AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id = ? and from_port_id = ? and port_sequence::text= ?) :: date between Q1.VALID_from::date and (case when Q1.VALID_TILL is null then now() :: date else VALID_TILL::date end)) and q.active='Y' and q1.active = 'Y' AND Q.MLO_ID= ? AND ((Q1.POL= ? AND Q1.POD= ?";
	
	public final static String GET_QUOTATION_NEW ="select get_quote_by_booking(?)";
	
	public final static String GET_CRR_BOOKING ="select get_crr_by_booking(?)";

	public final static String GET_CRR_REMARKS ="select coalesce(get_crr_remarks(?,coalesce((select  get_crr_by_booking(?) order by get_crr_by_booking limit 1),null)),null) remarks ";

	public final static String GET_QUOTATION_REMARKS ="select coalesce(get_quotation_remarks(?,coalesce((select  get_quote_by_booking(?) order by get_quote_by_booking limit 1),null)),null) remarks ";

	public final static String GET_SPECIAL_CONTAINER = " select coalesce(get_booking_sepcial_container_remarks(?),null) bookingContainerSpecial ";

	public final static String GET_invoiceCode = "select get_payer_code(payer_short_name) as invoiceTo, payer_short_name from payer_master where payer_short_name = ?";
	public final static String GET_COUNT_invoiceToPayerCode_Upload = " SELECT count(*) FROM ( SELECT DISTINCT ps.* FROM MLO_MASTER_DTL dtl INNER JOIN mlo_master ms   ON ms.MLO_CODE  =dtl.MLO_CODE INNER JOIN payer_master ps ON ps.PAYER_CODE  =dtl.PAYER_id WHERE get_company(dtl.MLO_CODE)=? and get_company(ps.payer_code)=? and ps.payer_active='Y') AS TEMP  ";

	public final static String GET_invoiceToPayerCode_Upload = " SELECT get_payer_code(payer_short_name) as invoiceTo, payer_short_name FROM ( SELECT DISTINCT ps.* FROM MLO_MASTER_DTL dtl INNER JOIN mlo_master ms   ON ms.MLO_CODE  =dtl.MLO_CODE INNER JOIN payer_master ps ON ps.PAYER_CODE  =dtl.PAYER_id WHERE get_company(dtl.MLO_CODE)=? and get_company(ps.payer_code)=? and ps.payer_active='Y') AS TEMP  ";

	public final static String GET_invoiceShort = "select get_payer_shortname(PAYER_CODE) as invoiceToShort,PAYER_CODE from payer_master where PAYER_CODE = ?";
	// public static String GET_VESSEL =
	// "select vessel_code id,vessel_name text from vessel_master order by
	// vessel_name";
	public final static String PAYER_CODE = "select ms.MLO_CODE,dtl.payer_id,ms.MLO_SHORT_NAME from MLO_MASTER_DTL dtl inner join mlo_master ms on ms.MLO_CODE=dtl.MLO_CODE where dtl.MLO_CODE = ?";

/*	public final static String SELECT_PAYER_CODE = "SELECT LISTAGG(get_payer_shortname(nameId),',') WITHIN GROUP ( "
			+ "ORDER BY get_payer_shortname(nameId)) payerid " + "FROM " + "  ( SELECT DISTINCT dtl.payer_id AS nameId "
			+ "  FROM MLO_MASTER_DTL dtl " + "  INNER JOIN mlo_master ms " + "  ON ms.MLO_CODE                  =dtl.MLO_CODE "
			+ "  WHERE get_company(dtl.MLO_CODE) = ? " + "  ) ";
	*/
	

	public final static String SELECT_PAYER_CODE =  "SELECT STRING_AGG(get_payer_shortname(nameId),',') payerid FROM ( SELECT DISTINCT dtl.payer_id"
			+ " AS nameId   FROM MLO_MASTER_DTL dtl "
            + "INNER JOIN mlo_master ms   ON ms.MLO_CODE  =dtl.MLO_CODE INNER JOIN payer_master ps   ON ps.PAYER_CODE  =dtl.PAYER_id WHERE get_company(dtl.MLO_CODE) = ? and ps.payer_active='Y') AS TEMP ";

	public static final String PAYER_List = 
		    "SELECT DISTINCT payer_short_name " +
		    "FROM payer_master " +
		    "WHERE payer_active = 'Y' " +
		    "ORDER BY payer_short_name";
	

	public final static String SELECT_PAYER_CODE_POD =  "SELECT STRING_AGG(get_payer_shortname(nameId),',') payerid FROM ( SELECT DISTINCT dtl.payer_id"
			+ " AS nameId   FROM MLO_MASTER_DTL dtl "
            + "INNER JOIN mlo_master ms   ON ms.MLO_CODE  =dtl.MLO_CODE INNER JOIN payer_master ps   ON ps.PAYER_CODE  =dtl.PAYER_id WHERE get_port_iso(port_code)=get_port_iso(?) and get_port_iso(pod)=get_port_iso(?) and get_company(dtl.MLO_CODE) = ? and ps.payer_active='Y' "
            + " union select DISTINCT invoice_to from booking_request_detail  where null_or_empty(invoice_to)=false and book_dtl_id=? ) AS TEMP ";


	public final static String GET_VESSEL_CODE = "select VESSEL_CODE from VESSEL_MASTER where VESSEL_NAME = ?";

	public final static String GET_SLOT = "select mlo_CODE ,mlo_NAME,MLO_SHORT_NAME from mlo_master where SLOT_TYPE='Y' order by mlo_NAME asc";

	public final static String GET_SUB_SLOT = "select mlo_CODE as slot,mlo_NAME as slotName,MLO_SHORT_NAME as slotShortName from mlo_master where IS_SUB_SLOT='Y' order by mlo_NAME asc";

	public final static String GET_STACK = "select code ,description from STACK_TBL where stack_active in ('Y') order by code asc";

	public final static String GET_STACK_AGENT = "select code ,description from STACK_TBL where  code in('MARSALINER','TGX','TASS') and stack_active in ('Y') ";
	
	public final static String GET_SlOT_CODE = "select mlo_CODE  from mlo_master where SLOT_TYPE='Y' and MLO_SHORT_NAME = ?";

	public final static String GET_SUB_SlOT_CODE = "select mlo_CODE  from mlo_master where IS_SUB_SLOT='Y' and MLO_SHORT_NAME = ?";

	public final static String GET_SLOT_SHORT = "select MLO_SHORT_NAME  from mlo_master where SLOT_TYPE='Y' and  mlo_CODE = ?";

	public final static String GET_SUB_SLOT_SHORT = "select MLO_SHORT_NAME  from mlo_master where IS_SUB_SLOT='Y' and  mlo_CODE = ?";

	public final static String GET_MLO = "select MLO_CODE,MLO_SHORT_NAME  from mlo_master  where (null_or_empty(mlo_or_payer,'MLO') ='MLO' or mlo_or_payer='N' or mlo_or_payer='Y')   and mlo_active='Y' and mlo_code  not in ('C01231','BA1000')  order by MLO_SHORT_NAME asc";

	public final static String GET_POD = "select from_port_id, port_sequence from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";

	public final static String GET_POD_COMPANY = "select from_port_id, port_sequence from voyage_port,port_master where from_port_id = port_code and voyage_id = ? and from_port_id not in (select port_code from port_master  where country_id ='C0010') order by port_sequence";

	
	public static String GET_POD(String portLists) {
		if (portLists != null) {
			return "select from_port_id, port_sequence from voyage_port,port_master where from_port_id = port_code and voyage_id = ? AND from_port_id in("
					+ portLists + ") order by port_sequence";
		} else {
			return "select from_port_id, port_sequence from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";
		}

	}

	public static String GET_POL(String portLists,String userCompany) {
		if (portLists != null) {
			return "select distinct from_port_id ,port_sequence from voyage_port,port_master "
					+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
					+ "and voyage_id = ? AND from_port_id in(" + portLists + ") and from_port_id not in (select port_code from port_master  where country_id ='C0010') order by port_sequence";
		} else {
			if(!CommonExcelUtils.checkEmptyString(userCompany).equals("C0001")){
				return "select distinct from_port_id ,port_sequence from voyage_port,port_master "
						+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
						+ "and voyage_id = ? and from_port_id not in (select port_code from port_master  where country_id ='C0010') order by port_sequence";	
			}else{
				return "select distinct from_port_id ,port_sequence from voyage_port,port_master "
						+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
						+ "and voyage_id = ? order by port_sequence";	
			}
		}

	}
	
	
	public static String GET_POL_based_ISO(String portLists,String userCompany,String portiso) {
		if (portLists != null) {
			return "select distinct from_port_id ,port_sequence from voyage_port,port_master "
					+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
					+ "and voyage_id = ? AND from_port_id in(" + portLists + ") and from_port_id not in (select port_code from port_master  where country_id ='C0010') and port_master.port_iso_code = ? order by port_sequence";
		} else {
			if(!CommonExcelUtils.checkEmptyString(userCompany).equals("C0001")){
				return "select distinct from_port_id ,port_sequence from voyage_port,port_master "
						+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
						+ "and voyage_id = ? and from_port_id not in (select port_code from port_master  where country_id ='C0010') and port_master.port_iso_code = ? order by port_sequence";	
			}else{
				return "select distinct from_port_id ,port_sequence from voyage_port,port_master "
						+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
						+ "and voyage_id = ? and port_master.port_iso_code = ? order by port_sequence";	
			}
		}

	}

	public final static String GET_POL = "select distinct from_port_id ,port_sequence from voyage_port,port_master "
			+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') " + "and voyage_id = ? order by port_sequence";
	
	
	public final static String getportiso = "select distinct port_iso_code as id ,port_iso_code as text  from voyage_port,port_master \r\n" + 
			"where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') \r\n" + 
			"and voyage_id = ? order by port_iso_code";

	public final static String GET_PORT_ISO_MASTER = "select distinct port_iso_code as id, port_iso_code as text, port_iso_code as port_code "
			+ "from port_master where upper(port_status)='Y' and null_or_empty(port_iso_code)=false order by port_iso_code";
	
	public final static String GET_PORT_ISO_VOYAGEBASE = " select distinct port_iso_code as id, port_iso_code as text, port_iso_code as port_code from voyage_port,port_master \r\n" + 
			"where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') \r\n" + 
			"and voyage_id = ? order by port_iso_code";

	public final static String GET_PORT_ISO_MAP = "select port_code as id, port_iso_code as text, port_iso_code as port_code "
			+ "from port_master where upper(port_status)='Y' and null_or_empty(port_iso_code)=false order by port_code";

	public final static String GET_SERVICE = "select sector_id as id,sector_name as text from sector_master,voyage " + "where voyage_id=?"
			+ " and sector_id=sector_code order by sector_name";

	public final static String GET_VOYAGE = "select voyage_id id, voyage_id text,vessel_id  vesselId from voyage where vessel_id = ? and voyage.VOYAGE_ID not in (select ACTUAL_VOYAGE_TIME.VOYAGE_NO  from ACTUAL_VOYAGE_TIME where status !='Close') order by voyage_id";

	public final static String GET_VOYAGE_SERVICE = "select voyage_id as id, voyage_id as text,vessel_id  vesselId,sector_name sectorName,sector_id sectorId from voyage "
			+ " inner join sector_master sm on sm.SECTOR_CODE = voyage.SECTOR_ID where vessel_id = ? "
			+ " and voyage.VOYAGE_ID not in "
			+ " (select ACTUAL_VOYAGE_TIME.VOYAGE_NO  from ACTUAL_VOYAGE_TIME where status !='Close') order by voyage_id ";

	//public final static String GET_BOOKING_REQUEST_ROWID = "select 'B'|| to_char(BOOK_REQ_HDR_ID_SEQ.nextval) as BookingRequestId from dual";
	public final static String GET_BOOKING_REQUEST_ROWID = 	  "select 'B'|| nextval('booking_header_id_seq') AS BookingRequestId" ;
//	public final static String GET_BOOKING_DETAIL_ROWID =     "select 'BD'|| nextval('booking_detail_id_seq') AS bookingDetailId" ;
	
	public final static String GET_BOOKING_DETAIL_ROWID =
		    "SELECT 'MOBK' || ? || ? || nextval('booking_detail_id_seq') AS bookingDetailId";
	
	public final static String GET_Country =     "select country_desc from port_master pp\r\n" + 
			"left join country_master pm on pm.country_id =pp.country_id\r\n" + 
			"where port_code =? " ;


	/*
	 * FLEXI_20 NUMBER(9) FLEXI_40 NUMBER(9) IMCO_20 NUMBER(9) IMCO_40
	 */
//	public final static String GET_BOOKING_DETAIL_ROWID = " select 'BD'|| to_char(BOOK_REQ_DTL_ID_SEQ.nextval) AS bookingDetailId from dual";
	
//	public final static String GET_BOOKING_DETAIL_ROWID = " select 'BD'|| to_char(BOOK_REQ_DTL_ID_SEQ.nextval) AS bookingDetailId from dual";

	public final static String INSERT_BOOKING_REQUEST_DETAIL = "INSERT INTO BOOKING_REQUEST_DETAIL(BOOK_DTL_ID,BOOK_REQ_ID, MLO,POL,POD,FPOD,SLOT,SUBSLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40, " +
			"MH40,DH40, RH40, DI20,DI40,DI45, MI20, MI40, ODO20, ODO40,OOGI20, OOGI40, FLEXI_20,FLEXI_40, " +
			"TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IM51_20 ,IM51_40,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,FLAG,SHIPPER,CREATED_BY, " +
			" CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,POLSEQ,PODSEQ,BOOK_REQ_DT,SPECIAL,load_list,billing_terms, quotation_no) " +
			" VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,COALESCE(NULLIF(?, ''), 'FIFO'),?,?,?,?,now(),null,null,?,?,?,?,?,?,?)";
	
	public final static String INSERT_BOOKING_REQUEST_DETAIL_NIL = "INSERT INTO BOOKING_REQUEST_DETAIL(BOOK_DTL_ID,BOOK_REQ_ID, MLO,POL,POD,FPOD,SLOT,SUBSLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40, " +
			"MH40,DH40, RH40, DI20,DI40,DI45, MI20, MI40, ODO20, ODO40,OOGI20, OOGI40, FLEXI_20,FLEXI_40, " +
			"TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IM51_20 ,IM51_40,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,FLAG,SHIPPER,CREATED_BY, " +
			" CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,POLSEQ,PODSEQ,BOOK_REQ_DT,SPECIAL,load_list,billing_terms) " +
			" VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,COALESCE(NULLIF(?, ''), 'FIFO'),?,?,?,?,now(),null,null,?,?,now(),?,?,?)";
	
	public final static String GET_MLO_CODE="select distinct m.mlo_code from mlo_master_dtl md left join mlo_master m on m.mlo_code=md.mlo_code where port_code=? and pod=? and m.MLO_SHORT_NAME=?";

	public final static String PAYER_CHECK="select count(payer_id) from mlo_master_dtl where port_code=? and pod=? and mlo_code=?";
	
	public final static String UPDATE_MODE_BOOKING_REQUEST_DETAIL = "update booking_request_detail set mode_of_booking=? where book_dtl_id= ? ";
	
	public final static String IINSERT_BOOKING_REQUEST_DETAIL_SECEONDSPLIT = "INSERT INTO BOOKING_REQUEST_DETAIL(BOOK_DTL_ID,TRANSHIPMENT_DTL_ID, BOOK_REQ_ID, MLO,POL,POD,SLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40,MH40,DH40, RH40, DI20,DI40,DI45, MI20,MI40, ODO20, ODO40, OOGI20, OOGI40, FLEXI_20,FLEXI_40,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IM51,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,SHIPPER,CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,POLSEQ,PODSEQ,EX_VOYAGE) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),null,null,?,?,?)";
	public final static String INSERT_FIRSTDIRECT_BOOKING_REQUEST_DETAIL_FIRSTSPLIT = "INSERT INTO BOOKING_REQUEST_DETAIL(BOOK_DTL_ID,TRANSHIPMENT_DTL_ID, BOOK_REQ_ID, MLO,POL,POD,SLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40,MH40,DH40, RH40, DI20,DI40,DI45, MI20,MI40, ODO20, ODO40, OOGI20, OOGI40, FLEXI_20,FLEXI_40,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IM51,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,SHIPPER,CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,POLSEQ,PODSEQ) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),null,null,?,?)";
	public final static String INSERT_BOOKING_REQUEST_HEADER = "INSERT INTO BOOKING_REQUEST_HEADER (BOOK_REQ_ID,VESSEL_ID, VOYAGE_NO, SECTOR_ID,TRANSHIPMENT_TYPE,BOOKING_MODE,CREATED_BY,TOTALMOVES,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE) VALUES (?,?,?,?,?,?,?,?,now(),null,null)";
	public final static String INSERT_BOOKING_REQUEST_HEADER_TRANS = "INSERT INTO BOOKING_REQUEST_HEADER (BOOK_REQ_ID, BOOK_REQ_DT, VESSEL_ID, VOYAGE_NO, SECTOR_ID,TRANSHIPMENT_TYPE,BOOKING_MODE,CREATED_BY,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE) VALUES (?,?,?,?,?,?,?,?,now(),null,null)";

	public final static String GET_mloid = "select mlo_code from MLO_MASTER WHERE MLO_SHORT_NAME = ";

	public static String GET_VOYAGE_jj = "select voyage_id voyageCode from voyage where vessel_id=? order by voyage_id";
	public static String VOYAGEDIRECT = "select distinct  vo.voyage_id id ,vo.voyage_id text,vo.vessel_id vesselId,sm.sector_name sectorName,vo.sector_id sectorId from vessel_master v, "
			+ "voyage vo, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code"
			+ "	and vo.vessel_id = v.vessel_code  and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code "
			+ "and ur.form_code = ? and ur.user_id = ? and v.FLAG= 'T' and vo.created_date is not null order by vo.voyage_id";
	
	
	public static String Payerdetails = "select payer_address1 as payer_location ,payer_finance_email as payer_email ,type_of_cust as payer_type from payer_master\r\n" + 
			"where payer_short_name = ?";

	public final static String GET_SERVICECODE = "select sector_code  from sector_master where sector_name = ";
	public final static String VESSELCAPACITY = "select TOTAL_CAPACITY, TOTAL_WEIGHT from VESSEL_SERVICE_MASTER  where VESSEL_CODE= ? AND SECTOR_CODE= ?";
	public final static String WEIGHT = "select TOTAL_WEIGHT from VESSEL_SERVICE_MASTER  where VESSEL_CODE= ? AND SECTOR_CODE= ?";

	/*
	 * public final static String EDIT_BOOKING_REQUEST =
	 * "select  bd.BOOK_REQ_ID,bd.MLO,bd.book_dtl_id bookingDetailId," +
	 * "MM.MLO_SHORT_NAME,bd.POL,bd.POD,bd.FPOD, bd.SUBSLOT,bd.slot,bd.STACK,sl.mlo_NAME,bd.m20,"
	 * +
	 * "bd.m40,bd.m45,bd.d20,bd.d40,bd.d45,bd.r20,bd.r40,bd.oog20,bd.oog40,bd.ri20,bd.ri40,bd.mh40,bd.dh40,"
	 * +
	 * "bd.rh40,bd.di20,bd.di40,bd.mi20,bd.mi40,bd.flexi_20,bd.flexi_40,bd.total_tues,bd.weight,"
	 * +
	 * "bd.oog_slot_loss,bd.remarks,bd.approved_by,bd.wo_no,bd.IM51_20,bd.IM51_40,bd.stack,"
	 * +
	 * "bd.imcharge,bd.invoice_to,bd.shipment,bd.polseq,bd.podseq,bd.book_dtl_id as bookingDetailId,"
	 * +
	 * "to_char(bd.book_req_dt,'dd/MM/yyyy') AS bkdate,bh.vessel_id,bh.voyage_no,bh.sector_id,"
	 * +
	 * "NVL(bh.TOTALMOVES, 0) as totalMoves,bh.BOOK_REQ_ID,special from BOOKING_REQUEST_DETAIL bd"
	 * +
	 * " INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID "
	 * + "LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE" +
	 * "  LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE " +
	 * "LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE  where bh.book_req_id = "
	 * ;
	 */

	public final static String EDIT_BOOKING_REQUEST(String portLists) {
		if (portLists != null) {
			return  "select  bd.BOOK_REQ_ID, to_char(bd.book_req_dt,'dd/MM/yyyy') AS bkdate, "
					+ "bh.vessel_id, vm.VESSEL_NAME,bh.voyage_no,bh.sector_id,COALESCE(bh.TOTALMOVES, 0) as totalMoves, "
					+ "bd.MLO,MM.MLO_SHORT_NAME,bd.POL, bd.polseq,bd.POD, bd.podseq, "
					+ "bd.POD,bd.FPOD,bd.slot,get_company(bd.slot) as slotName,bd.SUBSLOT,get_company(bd.SUBSLOT) as subslotName, "
					+ "COALESCE(bd.m20,0) as m20,COALESCE(bd.m40,0) as m40,COALESCE(bd.m45,0) as m45,COALESCE(bd.d20,0) as d20, "
					+ "COALESCE(bd.d40,0) as d40,COALESCE(bd.d45,0) as d45,COALESCE(bd.r20,0) as r20,COALESCE(bd.r40,0) as r40, "
					+ "COALESCE(bd.oog20,0) as oog20,COALESCE(bd.oog40,0) as oog40,COALESCE(bd.ri20,0) as ri20,COALESCE(bd.ri40,0) as ri40, "
					+ "COALESCE(bd.mh40,0) as mh40,COALESCE(bd.dh40,0) as dh40,COALESCE(bd.rh40,0) as rh40,COALESCE(bd.di20,0) as di20, "
					+ "COALESCE(bd.di40,0) as di40, COALESCE(bd.di45,0) as di45,COALESCE(bd.mi20,0) as mi20,COALESCE(bd.mi40,0) as mi40, "
					
					+ "COALESCE(bd.odo20,0) as odo20,COALESCE(bd.odo40,0) as odo40, "
					+ "COALESCE(bd.oogi20,0) as oogi20,COALESCE(bd.oogi40,0) as oogi40, "
					+ "billing_terms as billingTerms , bd.quotation_no as quotationNo,"
					+ "COALESCE(bd.flexi_20,0) as flexi_20,COALESCE(bd.flexi_40,0) as flexi_40, "
					+ "COALESCE(bd.IM51_20,0) as IM51_20,COALESCE(bd.IM51_40,0) as IM51_40, "
					+ "bd.wo_no as wo_no, COALESCE(bd.total_tues,0) as total_tues, "
					+ "COALESCE(bd.weight,0) as weight,COALESCE(bd.oog_slot_loss,0) as oog_slot_loss,bd.flag, "
					+ "bd.remarks,is_transhipment_exists(bd.book_dtl_id) as approved_by,bd.special, "
					+ "bd.stack,bd.imcharge,bd.invoice_to,get_payer_shortname(bd.invoice_to) as invoiceToShort,bd.book_dtl_id as bookingDetailId,bd.shipment, "
					+ "bd.FLAG as transhipmentFlag,EX_VOYAGE,case when bd.created_date::date=now()::date or bd.modified_date::date =now()::date  then 1 else 0 end quoteCheck, "
					+ "bd.mode_of_booking  from BOOKING_REQUEST_DETAIL bd "
					+ "INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID "
					+ "INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID   LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
					+ "LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
					+ "LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE "
					+ " where bd.pol IN (" + portLists + ") AND bh.book_req_id = ";
		} else {
			return "select  bd.BOOK_REQ_ID, to_char(bd.book_req_dt,'dd/MM/yyyy') AS bkdate, "
					+ "bh.vessel_id, vm.VESSEL_NAME,bh.voyage_no,bh.sector_id,COALESCE(bh.TOTALMOVES, 0) as totalMoves, "
					+ "bd.MLO,MM.MLO_SHORT_NAME,bd.POL, bd.polseq,bd.POD, bd.podseq, "
					+ "bd.POD,bd.FPOD,bd.slot,get_company(bd.slot) as slotName,bd.SUBSLOT,get_company(bd.SUBSLOT) as subslotName, "
					+ "COALESCE(bd.m20,0) as m20,COALESCE(bd.m40,0) as m40,COALESCE(bd.m45,0) as m45,COALESCE(bd.d20,0) as d20, "
					+ "COALESCE(bd.d40,0) as d40,COALESCE(bd.d45,0) as d45,COALESCE(bd.r20,0) as r20,COALESCE(bd.r40,0) as r40, "
					+ "COALESCE(bd.oog20,0) as oog20,COALESCE(bd.oog40,0) as oog40,COALESCE(bd.ri20,0) as ri20,COALESCE(bd.ri40,0) as ri40, "
					+ "COALESCE(bd.mh40,0) as mh40,COALESCE(bd.dh40,0) as dh40,COALESCE(bd.rh40,0) as rh40,COALESCE(bd.di20,0) as di20, "
					+ "COALESCE(bd.di40,0) as di40,COALESCE(bd.di45,0) as di45, COALESCE(bd.mi20,0) as mi20,COALESCE(bd.mi40,0) as mi40, "
					
					+ "COALESCE(bd.odo20,0) as odo20,COALESCE(bd.odo40,0) as odo40, "
					+ "COALESCE(bd.oogi20,0) as oogi20,COALESCE(bd.oogi40,0) as oogi40, "
					+ " billing_terms as billingTerms , bd.quotation_no as quotationNo, "
					+ "COALESCE(bd.flexi_20,0) as flexi_20,COALESCE(bd.flexi_40,0) as flexi_40, "
					+ "COALESCE(bd.IM51_20,0) as IM51_20,COALESCE(bd.IM51_40,0) as IM51_40, "
					 +" bd.wo_no as wo_no, COALESCE(bd.total_tues,0) as total_tues, "
					+ "COALESCE(bd.weight,0) as weight,COALESCE(bd.oog_slot_loss,0) as oog_slot_loss,bd.flag, "
					+ "bd.remarks,is_transhipment_exists(bd.book_dtl_id) as approved_by,bd.special, "
					+ "bd.stack,bd.imcharge,bd.invoice_to,get_payer_shortname(bd.invoice_to) as invoiceToShort,bd.book_dtl_id as bookingDetailId,bd.shipment, "
					+ "bd.FLAG as transhipmentFlag,EX_VOYAGE,case when bd.created_date::date=now()::date or bd.modified_date::date =now()::date  then 1 else 0 end quoteCheck, "
					+ "bd.mode_of_booking  from BOOKING_REQUEST_DETAIL bd "
					+ "INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID "
					+ "INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID   LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
					+ "LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
					+ "LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE where bh.book_req_id = ";
		}
	}

	public final static String EDIT_BOOKING_REQUEST_POL_BOOK(String portLists,String podlIst, String bookReqId,String slot) {
		String wherCondition="bd.POLSEQ ||'-'||bd.POL IN (  "+portLists+"  )";
		if(!podlIst.equals("")){
		
			wherCondition += " AND bd.PODSEQ ||'-'||bd.POD IN (  "+podlIst+"  )";
		}
		if(slot!=null && !slot.equals("")){
			wherCondition += "and bd.slot='"+slot+"'";
		}
		return "select   bd.BOOK_REQ_ID, to_char(bd.book_req_dt,'dd/MM/yyyy') AS bkdate, "
				+ "bh.vessel_id, vm.VESSEL_NAME,bh.voyage_no,bh.sector_id,COALESCE(bh.TOTALMOVES, 0) as totalMoves, "
				+ "bd.MLO,MM.MLO_SHORT_NAME,bd.POL, bd.polseq,bd.POD, bd.podseq, "
				+ "bd.POD,bd.FPOD,bd.slot,get_company(bd.slot) as slotName,bd.SUBSLOT,get_company(bd.SUBSLOT) as subslotName, "
				+ "COALESCE(bd.m20,0) as m20,COALESCE(bd.m40,0) as m40,COALESCE(bd.m45,0) as m45,COALESCE(bd.d20,0) as d20, "
				+ "COALESCE(bd.d40,0) as d40,COALESCE(bd.d45,0) as d45,COALESCE(bd.r20,0) as r20,COALESCE(bd.r40,0) as r40, "
				+ "COALESCE(bd.oog20,0) as oog20,COALESCE(bd.oog40,0) as oog40,COALESCE(bd.ri20,0) as ri20,COALESCE(bd.ri40,0) as ri40, "
				+ "COALESCE(bd.mh40,0) as mh40,COALESCE(bd.dh40,0) as dh40,COALESCE(bd.rh40,0) as rh40,COALESCE(bd.di20,0) as di20, "
				+ "COALESCE(bd.di40,0) as di40,COALESCE(bd.di45,0) as di45, COALESCE(bd.mi20,0) as mi20,COALESCE(bd.mi40,0) as mi40, "
				
				+ "COALESCE(bd.odo20,0) as odo20,COALESCE(bd.odo40,0) as odo40, "
				+ "COALESCE(bd.oogi20,0) as oogi20,COALESCE(bd.oogi40,0) as oogi40, "
				
				+ "COALESCE(bd.flexi_20,0) as flexi_20,COALESCE(bd.flexi_40,0) as flexi_40, "
				+ "COALESCE(bd.IM51_20,0) as IM51_20,COALESCE(bd.IM51_40,0) as IM51_40, "
				+ "bd.wo_no as wo_no,COALESCE(bd.total_tues,0) as total_tues, "
				+ "COALESCE(bd.weight,0) as weight,COALESCE(bd.oog_slot_loss,0) as oog_slot_loss, "
				+ "COALESCE(load_list,0) as IM51,bd.flag, bd.remarks,IS_TRANSHIPMENT_EXISTS(bd.book_dtl_id) as approved_by, "
				+ "bd.special,billing_terms as billingTerms , quotation_no as quotation_no , bd.stack,bd.imcharge,bd.invoice_to,get_payer_shortname(bd.invoice_to) as invoiceToShort,bd.book_dtl_id as bookingDetailId, "
				+ "bd.shipment,bd.FLAG as transhipmentFlag, EX_VOYAGE "
				+" from BOOKING_REQUEST_DETAIL bd "
				+ "INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID "
				+ "INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID " + "LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
				+ "LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
				+ "LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE  where "+wherCondition+" AND bh.book_req_id = '"
				+ bookReqId + "' order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ";

	}

	// update
	public final static String IS_AVILABLE_BOOKING_DETAIL = "SELECT count(*) FROM BOOKING_REQUEST_DETAIL WHERE UPPER(BOOK_REQ_ID)=";

	public final static String UPADTE_BOOKING_REQUEST_HEADER = "UPDATE BOOKING_REQUEST_HEADER SET  VESSEL_ID = ?, VOYAGE_NO = ?, SECTOR_ID = ? WHERE BOOK_REQ_ID = ?";

	public final static String UPDATE_TRANSHIPMENT_REQUEST_HEADER = "UPDATE TRANSHIPMENT_REQUEST_HEADER SET  VESSEL_ID = ?, VOYAGE_NO = ?, SECTOR_ID = ? WHERE BOOK_REQ_ID = ? ";

	public final static String DELETE_BOOKING_REQUEST_DTL_FOR_ADD_UPDATE = "delete  from BOOKING_REQUEST_DETAIL where BOOK_REQ_ID =?";

	// delete
	public final static String GET_BKId = "select BOOK_DTL_ID from BOOKING_REQUEST_DETAIL where BOOK_REQ_ID = ? ";

	public final static String DELETE_BOOKING_REQUEST_DETAIL_INFO = "delete from BOOKING_REQUEST_DETAIL where BOOK_DTL_ID = ?";

	public final static String DELETE_BOOKING_REQUEST_HEADER_INFO = "delete from BOOKING_REQUEST_HEADER where BOOK_REQ_ID = ?";

	public final static String DELETE_TRANSHIPMENT_REQUEST_DETAIL = "delete from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID = ?";

	public static final String GETVESSELCAPACITY = "select min(avaialable) avaialable from table(fn_Vessel_Utilization( ? )) where SEQ between ? and ?";

	public static final String deleteContainer = "delete from BOOKING_CONTAINER_TYPE where BOOKING_ID=?";

	public static final String deleteBookingRequest = " delete from BOOKING_REQUEST where BOOK_REQ_ID=?";

	public static final String getTranshipment = "select transhipment_no,transhipment_flag from BOOKING_REQUEST_hdr where BOOK_REQ_ID=?";

	public static final String GETSERVICEID = "select SERVICE_ID,TOTAL_CAPACITY,TOTAL_WEIGHT from VESSEL_SERVICE_MASTER  where SECTOR_CODE=? and VESSEL_CODE=?  limit 1 ";

	public static final String GETPRIORITYLOADING = "select sc.POL as pol,sc.TEUS as priorityallocteus,sc.WEIGHT as priorityallocweight,sc.PERCENTAGE as priorityallocpercentage,mm.MLO_SHORT_NAME as customer from SERVICE_ALLOCATION sc left join MLO_MASTER mm on mm.MLO_CODE = sc.MLO_CODE where sc.SERVICE_ID=? and sc.FROM_DATE <= to_date(?,'dd/mm/yyyy') and sc.TO_DATE >= to_date(?,'dd/mm/yyyy') and sc.ALLOC_TYPE='C'";

	public static final String GET_VOYAGE_PRIORITYLOADING = "select sc.POL as pol,sc.TOTAL_TUES as priorityallocteus,sc.WEIGHT as priorityallocweight, "
			+ " sc.PERCENTAGE as priorityallocpercentage,mm.MLO_SHORT_NAME as customer "
			+ " from VOYAGE_SERVICE_ALLOCATION sc left join MLO_MASTER mm on mm.MLO_CODE = sc.CUSTOMER_CODE where sc.VOYAGE_ID= ? "
			+ " and sc.FROM_DATE <= to_date(?,'dd/mm/yyyy') and sc.TO_DATE >= to_date(?,'dd/mm/yyyy') and sc.ALLOC_TYPE='C'";

	// public static final String GETALLOCATIONTEUS =
	// "select vsd.TEUS as slotallocteus,vsd.WEIGHT as slotallocweight,vsd.PERCENTAGE as slotallocpercentage,mm.MLO_SHORT_NAME as slotName,mm.MLO_CODE as slotCode from SERVICE_ALLOCATION vsd left join MLO_MASTER mm on mm.MLO_CODE = vsd.MLO_CODE where vsd.SERVICE_ID=? and vsd.FROM_DATE <= to_date(?,'dd/mm/yyyy') and vsd.TO_DATE >= to_date(?,'dd/mm/yyyy') and vsd.ALLOC_TYPE='V'";

	public static final String UPDATE_BOOKING_REQUEST_DETAIL = "UPDATE BOOKING_REQUEST_DETAIL set MLO=?,POL=?,POD=?,SLOT=?, SUBSLOT= ? , FPOD = ? ,M20 =?,M40=?,M45=?, D20=?,D40=?, D45=?,R20=?,R40=?,OOG20 =?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40 = ?,DI20=?, DI40=?, DI45=?, MI20=?,MI40=?, ODO20=?,ODO40=?,OOGI20=?,OOGI40=?, FLEXI_20 =?,FLEXI_40 =?,TOTAL_TUES = ? ,WEIGHT = ?,OOG_SLOT_LOSS=?,REMARKS = ?,WO_NO=?,IM51_20=?,IM51_40 = ?,STACK = ?,IMCHARGE=?,INVOICE_TO =?,shipment = COALESCE(NULLIF(?, ''), 'FIFO') ,SHIPPER=?,POLSEQ = ?, PODSEQ=? ,SPECIAL=?,MODIFIED_BY = ?,MODIFIED_DATE=now(),flag=?,load_list=?, BILLING_TERMS = ?, quotation_no = ? where BOOK_DTL_ID = ?";

	public static final String UPDATE_BOOKING_REQUEST_DETAIL_TOTAL_TEUS = "UPDATE BOOKING_REQUEST_DETAIL set load_list= ?,TOTAL_TUES = ? ,MODIFIED_BY = ?,MODIFIED_DATE=now()  where BOOK_DTL_ID = ?";

	public static final String UPDATE_BOOKING_REQUEST_DETAIL_LOAD_LIST = "UPDATE BOOKING_REQUEST_DETAIL set load_list = ? ,MODIFIED_BY = ?,MODIFIED_DATE=now()  where BOOK_DTL_ID = ?";

	public static final String GET_TOTAL_MOVES = "SELECT sum(m20+m40+M45+d20+d40+D45+r20+r40+oog20+oog40) as totalMoves, b.VOYAGE_NO FROM BOOKING_REQUEST_DETAIL a INNER JOIN BOOKING_REQUEST_HEADER b ON b.BOOK_REQ_ID=a.BOOK_REQ_ID where  pol in (:portIds) and b.VOYAGE_NO = :voyageNo GROUP BY VOYAGE_NO";

	public static final String CheeckIfBookingAvail = "SELECT  count(*) FROM (SELECT DISTINCT D.MLO,D.POL,D.POD,D.SLOT,H.VOYAGE_NO,D.STACK ,D.IM51 FROM BOOKING_REQUEST_DETAIL D INNER JOIN BOOKING_REQUEST_HEADER H ON D.BOOK_REQ_ID = H.BOOK_REQ_ID) where  MLO = ? and POL = ? and  POD = ? and SLOT = ?  and STACK = ?  and VOYAGE_NO = ?";
	public static final String getImco = "select count(D.IM51) FROM BOOKING_REQUEST_DETAIL D INNER JOIN BOOKING_REQUEST_HEADER H ON D.BOOK_REQ_ID = H.BOOK_REQ_ID where  MLO = ? and POL = ? and  POD = ? and  SLOT = ?  and STACK = ? and VOYAGE_NO = ? ";
	public static final String getIm = "select D.IM51 FROM BOOKING_REQUEST_DETAIL D INNER JOIN BOOKING_REQUEST_HEADER H ON D.BOOK_REQ_ID = H.BOOK_REQ_ID where  MLO = ? and POL = ? and  POD = ? and  SLOT = ?  and STACK = ? and VOYAGE_NO = ? ";

	// for utilization table

	public static final String getPortsUtilized = "SELECT pol, pod, MLO_SHORT_NAME, SUM(  M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IM51_20) T20,SUM(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IM51_40) T40,  SUM(TOTAL_TUES) TOTAL_TUES, SUM(WEIGHT) WEIGHT from BOOKING_REQUEST_DETAIL D, BOOKING_REQUEST_HEADER H, MLO_MASTER M  where D.book_req_id = H.book_req_id and D.SLOT = M.MLO_CODE  and  ";
	public static final String checkAvailVoyage = "select count(*) from BOOKING_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ?";
	public static final String checkAvailVoyageforT = "select count(*) from  TRANSHIPMENT_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ?";
	public static final String checkAvailVoyageforTrans = "select count(*) from  TRANSHIPMENT_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ? and slot_ac=? ";
	public static final String getReqId = "select BOOK_REQ_ID from BOOKING_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ?";
	public static final String getTRansReqId = "select BOOK_REQ_ID from TRANSHIPMENT_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ?  limit 1";

	public static String GET_TS_COUNT = "select count(*) from transhipment_request_detail  where booking_req_dtl_id  =?";
	
	public static final String UPDATE_TRANSHIPMENT_REQUEST_DTL = "UPDATE TRANSHIPMENT_REQUEST_DETAIL set MLO=?,POL=?,POLSEQ=?,POT1_SEQ=?,POT1=?,POT2='',POT3='',POT4='',SLOT=?, FPOD = ? ,M20 =?,M40=?,M45=?, D20=?,D40=?, D45=?,R20=?,R40=?,OOG20 =?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40 = ?,DI20=?, DI40=?, DI45=?, MI20=?,MI40=?, ODO20=?,ODO40=?, OOGI20=?,OOGI40=?, FLEXI_20 = ? ,FLEXI_40 =?,TOTAL_TUES = ? ,WEIGHT = ?,OOG_SLOT_LOSS=?,REMARKS = ?,WO_NO=?,IM51_20=?,IM51_40=?,STACK = ?,IMCHARGE=?,INVOICE_TO =?,SHIPMENT=?,SHIPPER=?,SPECIAL=?,BILLING_TERMS = ? ,TRANSHIPMENTSELECT=?,sub_slot=? ,quotation_no = ?  where BOOKING_REQ_DTL_ID =?";

	

	public static final String check_vessel_departure_exist(String voyageTo,String  polSeqTo,String polTo) {
			
			String query ="	with a as( "+
					"	select count(*) as vah_count from  VESSEL_ARRIVAL_HDR where VOYAGE_ID='"+voyageTo+"' AND TO_PORT='"+polTo+"' and PORT_SEQUENCE::text='"+polSeqTo+"'  "+
					"	) "+
					"	,b as ( "+
					"	select count(*) as vdh_count from VESSEL_DEPARTURE_HDR where  VOYAGE_NO='"+voyageTo+"' AND PORT_ID='"+polTo+"' and PORT_SEQUENCE::text='"+polSeqTo+"' "+
					"	) "+
					"	select vah_count,vdh_count from a , b  ";
			return query;
	}
	/*
	 * 
	 * select distinct from_port_id ,port_sequence from voyage_port,port_master
	 * --where from_port_id = port_code and (IS_NEXT_VOYAGE is null or
	 * IS_NEXT_VOYAGE != 'Y') and voyage_id = 'ATLANTIC-0048' order by
	 * port_sequence;
	 */

	public static final String SELECT_PREV_VOYAGE_BOOKING_DTL = "select * from(select * from( "
			+ "select  bd.BOOK_REQ_ID,bd.MLO,bd.book_dtl_id bookingDetailId,MM.MLO_SHORT_NAME,bd.POL,bd.POD,bd.FPOD,"
			+ " bd.SUBSLOT,get_company(bd.SUBSLOT) as subslotName,bd.slot,get_company(bd.slot) as slotName,bd.slot,bd.STACK, "
			+ "sl.mlo_NAME,bd.m20,bd.m40,bd.m45,bd.d20,bd.d40,bd.d45,bd.r20,bd.r40,bd.oog20,bd.oog40,bd.ri20,bd.ri40,bd.mh40,bd.dh40,bd.rh40,bd.di20, "
			+ "bd.di40, bd.di45, bd.mi20,bd.mi40, bd.odo20,bd.odo40, bd.oogi20,bd.oogi40, bd.flexi_20,bd.flexi_40,bd.total_tues,bd.weight,bd.oog_slot_loss,bd.remarks,bd.wo_no,bd.IM51_40,bd.IM51_20,bd.imcharge,bd.invoice_to, "
			+ "bd.shipment,bd.polseq,bd.podseq,bd.book_dtl_id as bookingDetailId1,to_char(bd.book_req_dt,'dd/MM/yyyy') AS bkdate,bh.vessel_id, "
			+ "bh.voyage_no,bh.sector_id,COALESCE(bh.TOTALMOVES, 0) as totalMoves from  BOOKING_REQUEST_DETAIL bd INNER JOIN  "
			+ "BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID INNER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
			+ "INNER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
			+ "LEFT JOIN STACK_TBL st on bd.STACK = st.CODE  where bh.book_req_id = (select book_req_id from booking_request_header "
			+ "where voyage_no=(select PRE_VOYAGE from voyage where voyage_id=?))  ) tmp " + "inner join "
			+ "voyage_port on (voyage_no=voyage_id and POD=FROM_PORT_ID and PODSEQ=PORT_SEQUENCE)  where  is_next_voyage='Y' ) temp1";

	public static final String GET_BOOKING_COUNT = "select count(*) from BOOKING_REQUEST_DETAIL where BOOK_REQ_ID = ? ";

//	public static final String GET_TRANSHIPMENT_COUNT = "select count(*) from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID = ? and MODIFIED_BY is  null ";
	public static final String GET_TRANSHIPMENT_COUNT_old = "select count(*) from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID = ? and MODIFIED_BY is  null ";
	public static final String GET_TRANSHIPMENT_COUNT = "select case when is_transhipment_exists(?)='Y' then 1 else 0 end";
	
	public static final String GET_TRANSHIPMENT_BOOKING_COUNT = "select count(*) from BOOKING_REQUEST_DETAIL where TRANSHIPMENT_DTL_ID = (select TRANSHIPMENT_DTL_ID "
			+ " from TRANSHIPMENT_REQUEST_DETAIL where booking_req_dtl_id = ? )";

	public static final String GET_BOOKING_HDR_ID = "select BOOK_REQ_ID from BOOKING_REQUEST_DETAIL where BOOK_DTL_ID = ? ";

	public static final String SELECT_TRANSHIPMENT_ID = "select book_req_id  from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID = ? ";

	public static final String GET_TRANSHIPMENT_HEADER_COUNT = "select count(*)  from TRANSHIPMENT_REQUEST_DETAIL where book_req_id = ? ";

	public static final String DELETE_TRANSHIPMENT_HEADER_BY_ID = " delete  from transhipment_request_header where book_req_id = ? ";
	
	public static final String GET_TRANSHIPMENT_HDR_ID = " select 'B'|| nextval('trans_header_id_seq') AS transhipmentHeaderId" ;

	public static final String GET_TRANSHIPMENT_DTL_ID  = "select 'BD'|| nextval('trans_detail_id_seq') AS transhipmentDtlId" ;

	/*public static final String GET_TRANSHIPMENT_HDR_ID = " select 'B'|| to_char(TRANS_BOOK_REQ_HDR_ID_SEQ.nextval) as transhipmentHeaderId from dual ";

	public static final String GET_TRANSHIPMENT_DTL_ID = " select 'BD'|| to_char(TRANS_BOOK_REQ_DTL_ID_SEQ.nextval) as transhipmentDtlId from dual ";*/

//	public static final String LOADING_COUNT = "select count(*) " + "from " + "booking_request_detail " + "where "
//			+ "book_req_id in(select book_req_id from booking_request_header where voyage_no=?) " + "and approved_by is not null ";

	public static final String LOADING_COUNT = "select count(*)  from  booking_request_detail  where flag::integer  <2   and pol  =? and polseq= ? and   book_req_id in(select book_req_id from booking_request_header where voyage_no=?) and approved_by is not null ";
	
//	public static final String SUB_LEG_COUNT = "select count(*) from booking_request_detail where transhipment_dtl_id in (select transhipment_dtl_id from transhipment_request_detail "
//			+ "where booking_req_dtl_id in (select book_dtl_id from  booking_request_detail where book_req_id "
//			+ "in(select book_req_id from booking_request_header where voyage_no=?)))";

	public static final String SUB_LEG_COUNT = "select count(*) from booking_request_detail where transhipment_dtl_id in (select transhipment_dtl_id from transhipment_request_detail "
			+ "where booking_req_dtl_id in (select book_dtl_id from  booking_request_detail where pol  =? and polseq= ? and book_req_id "
			+ "in(select book_req_id from booking_request_header where voyage_no=?)))";
	
	public static final String DELETE_TRANSHIPMENT_REQUEST_DETAIL_FOR_VOYAGE = "delete " + "from transhipment_request_detail " + "where "
			+ "book_req_id = (select book_req_id from transhipment_request_header where voyage_no=?) ";

	public static final String DELETE_BOOKING_REQUEST_DETAIL_FOR_VOYAGE = "delete from " + "booking_request_detail " + "where "
			+ "book_req_id =(select book_req_id from booking_request_header where voyage_no=?)";

	public static final String DELETE_TRANSHIPMENT_REQUEST_HEADER_FOR_VOYAGE = "delete from " + "transhipment_request_header " + "where voyage_no=?";

	public static final String DELETE_BOOKING_REQUEST_HEADER_FOR_VOYAGE = "delete from " + "booking_request_header where voyage_no=?";

	public static final String DELETE_TRANSHIPMENT_REQUEST_DETAIL_FOR_VOYAGE_polwise = "delete from transhipment_request_detail  where booking_req_dtl_id in (select book_dtl_id from  booking_request_detail  where pol  =? and polseq= ? and book_req_id =(select book_req_id from booking_request_header where voyage_no=?) and (transhipment_dtl_id is null or transhipment_dtl_id='') and slot ='BA1000' and (book_dtl_id not in(select distinct td.book_dtl_id from trans_discharge_load td where td.book_dtl_id is not null and td.book_dtl_id !='' ) ) and (case when  null_or_empty(shipment) then 1=1 else  shipment not like'%CY/FO%' end)  and created_by=?) and ( transhipment_dtl_id not in(select distinct bd1.transhipment_dtl_id from booking_request_detail bd1 where bd1.transhipment_dtl_id is not null and bd1.transhipment_dtl_id <> '' ) )  ";

	public static final String DELETE_BOOKING_REQUEST_DETAIL_FOR_VOYAGE_polwise = "delete from  booking_request_detail  where pol  =? and polseq= ? and book_req_id =(select book_req_id from booking_request_header where voyage_no=?) and (transhipment_dtl_id is null or transhipment_dtl_id='') and slot ='BA1000' and (book_dtl_id not in(select distinct td.book_dtl_id from trans_discharge_load td where td.book_dtl_id is not null and td.book_dtl_id !='' ) ) and (case when  null_or_empty(shipment) then 1=1 else  shipment not like'%CY/FO%' end)  and created_by=? ";
	
	public static final String BOOKING_DELETE_BY_VOYAGE = "select book_dtl_id from  booking_request_detail  where pol  =? and polseq= ? and book_req_id =(select book_req_id from booking_request_header where voyage_no=?) and (transhipment_dtl_id is null or transhipment_dtl_id='') and slot ='BA1000' and (book_dtl_id not in(select distinct td.book_dtl_id from trans_discharge_load td where td.book_dtl_id is not null and td.book_dtl_id !='' ) ) and (case when  null_or_empty(shipment) then 1=1 else  shipment not like'%CY/FO%' end)  and created_by=? ";
	
	public static final String CHK_VSL_VOY_SER = "select count(*) from voyage v where voyage_id=? and vessel_id=? and sector_id=? ";

	public static final String CHECK_BOOK_REQ_EXSISTS = "select count(*) as count,BOOK_REQ_ID from BOOKING_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ? group by BOOK_REQ_ID";

	public static final String EDIT_BOOKING_REQUEST_POL(String portLists,String pod, String fpod, String bookReqId, String slot,String subSlot,String mlo) {
		String wherCondition="bd.POLSEQ ||'-'||bd.POL IN (  "+portLists+"  )";
		if(!pod.equals("")){
		
			wherCondition += " AND bd.PODSEQ ||'-'||bd.POD IN (  "+pod+"  )";
		}
		if(!fpod.equals("")){
		
			wherCondition += " AND bd.FPOD IN (  "+fpod+"  )";
		}
		if(!mlo.equals("")){
		
			wherCondition += " AND bd.mlo IN (  "+mlo+"  )";
		}
		if(slot!=null && !slot.equals("")){
			wherCondition += " AND bd.slot =  ('"+slot+"'  )";
		}
		if(subSlot!=null && !subSlot.equals("")){
			wherCondition += " AND bd.subSlot =  ('"+subSlot+"'  )";
		}
		return "select  bd.BOOK_REQ_ID,bh.vessel_id,bh.voyage_no, "
				+ "bd.MLO,bd.book_dtl_id bookingDetailId, "
				+ "MM.MLO_SHORT_NAME, "
				+ "bd.POL, "
				+ "bd.POD,bd.FPOD,get_company(bd.subslot) as subslotName, get_company(bd.slot) as slotName,  "
				+ "bd.SUBSLOT, "
				+ "bd.slot, "
				+ "bd.STACK, "
				+ "sl.mlo_NAME, "
				+ "EX_VOYAGE,bd.FLAG as transhipmentFlag,IS_QUOTATION_EXISTS(bd.mlo,bd.pol,bd.pod) as quotation, "
				+ "COALESCE(bd.m20,0) as m20,COALESCE(bd.m40,0) as m40,COALESCE(bd.m45,0) as m45,COALESCE(bd.d20,0) as d20, "
				+ "COALESCE(bd.d40,0) as d40,COALESCE(bd.d45,0) as d45,COALESCE(bd.r20,0) as r20,COALESCE(bd.r40,0) as r40, "
				+ "COALESCE(bd.oog20,0) as oog20,COALESCE(bd.oog40,0) as oog40,COALESCE(bd.ri20,0) as ri20,COALESCE(bd.ri40,0) as ri40, "
				+ "COALESCE(bd.mh40,0) as mh40,COALESCE(bd.dh40,0) as dh40,COALESCE(bd.rh40,0) as rh40,COALESCE(bd.di20,0) as di20, "
				+ "COALESCE(bd.di40,0) as di40,COALESCE(bd.di45,0) as di45, COALESCE(bd.mi20,0) as mi20,COALESCE(bd.mi40,0) as mi40, "
				
				+ "COALESCE(bd.odo20,0) as odo20,COALESCE(bd.odo40,0) as odo40, "
				+ "COALESCE(bd.oogi20,0) as oogi20,COALESCE(bd.oogi40,0) as oogi40, "
				 + "billing_terms as billingTerms  ,  bd.quotation_no ," 		
				+ "COALESCE(bd.flexi_20,0) as flexi_20,COALESCE(bd.flexi_40,0) as flexi_40,COALESCE(bd.total_tues,0) as total_tues, "
				+ "COALESCE(bd.weight,0) as weight,COALESCE(bd.oog_slot_loss,0) as oog_slot_loss,COALESCE(load_list,0) as IM51, "
				+ "bd.remarks,is_transhipment_exists(bd.book_dtl_id) as approved_by,bd.wo_no as wo_no,COALESCE(bd.IM51_20,0) as IM51_20,COALESCE(bd.IM51_40,0) as IM51_40, "
				+ "bd.stack,bd.imcharge,bd.invoice_to,GET_PAYER_SHORTNAME(bd.invoice_to) invoicetoName,bd.shipment,bd.polseq, "
				+ "bd.podseq,bd.book_dtl_id as bookingDetailId, "
				+ "to_char(bd.book_req_dt,'dd/MM/yyyy') AS bkdate,bd.flag, "
				+ "bh.vessel_id,bh.voyage_no,bh.sector_id,COALESCE(bh.TOTALMOVES, 0) as totalMoves,bh.BOOK_REQ_ID,bd.special,vm.VESSEL_NAME,bd.billing_terms,bd.mode_of_booking, coalesce(cridp.receipt_voucher_no,'N') as receipt_voucher_no from BOOKING_REQUEST_DETAIL bd "
				+ "INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID "
				+ "INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID " + "LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
				+ "LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
				+ "LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE "
				+ "LEFT OUTER JOIN proforma_invoice_bl_dtl pibd on pibd.bl_no= bd.book_dtl_id "
				+ "LEFT OUTER JOIN cb_receipt_invoice_dtl_proforma cridp on cridp.invoice = pibd.invoice_no "
				+ "where "+wherCondition+" AND bh.book_req_id = '"
				+ bookReqId + "' order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ";
	}

	public static final String FETCH_PAYER_CODE = "SELECT ms.MLO_CODE AS mlo,dtl.payer_id AS invoiceTo,get_payer_shortname(dtl.payer_id) "
			+ " AS invoiceToShort,ms.MLO_SHORT_NAME AS mloshort FROM MLO_MASTER_DTL dtl INNER JOIN mlo_master ms ON ms.MLO_CODE =dtl.MLO_CODE "
			+ " WHERE GET_COMPANY(dtl.MLO_CODE) = ? ";

	public static final String GET_VEESEL_VOYAGE = "select VESSEL_ID,VESSEL_ID ||'-'||SIMVESSELNAME(VESSEL_ID) as vessel,VOYAGE_NO  as voyage,SECTOR_ID,to_char(now() ,'dd/MM/yyyy') as reqDt from BOOKING_REQUEST_HEADER  where BOOK_REQ_ID = "
			+ "  ?  ";

	public static final String CHECK_TRANSHIPMENT_LOADING = "select count(*) from BOOKING_REQUEST_DETAIL where BOOK_DTL_ID = ? and (flag= '0' OR flag='1') and APPROVED_BY is null  ";

	public static final String GETALLOCATIONTEUS = "SELECT VSL_ALLOC.MLO_CODE as slotCode, " + "  VSL_ALLOC.WEIGHT as slotallocweight, "
			+ "  VSL_ALLOC.TEUS as slotallocteus, " + "  VSL_ALLOC.SLOTALLOCPERC as slotallocpercentage, " + "  MM.MLO_SHORT_NAME as slotName "
			+ "FROM " + "  (SELECT SA.MLO_CODE, " + "    SA.WEIGHT, " + "    SA.TEUS, " + "    SA.PERCENTAGE AS SLOTALLOCPERC "
			+ "  FROM SERVICE_ALLOCATION SA " + "  WHERE Alloc_type='V' "
			+ "  AND to_date(?,'dd/MM/yyyy') BETWEEN TRUNC(SA.FROM_DATE) AND TRUNC(SA.TO_DATE) " + "  AND SA.SERVICE_ID= "
			+ "    (SELECT service_id " + "    FROM " + "      (SELECT service_id, " + "        vessel_code "
			+ "      FROM vessel_service_master vsm " + "      WHERE vessel_code=? " + "      ) VSS " + "    INNER JOIN "
			+ "      (SELECT VESSEL_id,VOYAGE_ID FROM voyage WHERE VOYAGE_ID=? " + "      ) VOY " + "    ON VSS.VESSEL_CODE     =VOY.VESSEL_id "
			+ "    AND voy.VOYAGE_ID NOT IN " + "      (SELECT VOYAGE_ID " + "      FROM VOYAGE_SERVICE_ALLOCATION VSA "
			+ "      WHERE to_date(?,'dd/MM/yyyy') BETWEEN TRUNC(VSA.FROM_DATE) AND TRUNC(VSA.TO_DATE) and upper(VSA.Alloc_type)='V' " + "      ) "
			+ "    AND rownum=1 " + "    ) " + "  UNION " + "  SELECT VSA.CUSTOMER_CODE AS MLO_CODE, " + "    VSA.WEIGHT, "
			+ "    VSA.TOTAL_TUES AS TEUS, " + "    VSA.PERCENTAGE AS SLOTALLOCPERC " + "  FROM VOYAGE_SERVICE_ALLOCATION VSA "
			+ "  WHERE VOYAGE_ID=? "
			+ "  AND to_date(?,'dd/MM/yyyy') BETWEEN TRUNC(VSA.FROM_DATE) AND TRUNC(VSA.TO_DATE) and upper(VSA.Alloc_type)='V' " + "  ) VSL_ALLOC "
			+ "INNER JOIN MLO_MASTER MM " + "ON VSL_ALLOC.MLO_CODE = MM.MLO_CODE ";

	public static String RE_UPDATE_DATA = "UPDATE TRANS_DISCHARGE_LOAD SET  BOOK_DTL_ID =NULL,CURR_VOYAGE=NULL,CURR_ROTATION=NULL,CURR_VESSEL=NULL,CURR_PORTSEQ=NULL WHERE   BOOK_DTL_ID=?";

	public static final String GET_SERVICE_ALLOCATION_LOADING = "SELECT SA.MLO_CODE as slotCode ,SA.WEIGHT as slotallocweight,SA.TEUS as slotallocteus,SA.PERCENTAGE AS slotallocpercentage  FROM SERVICE_ALLOCATION SA   WHERE Alloc_type='V'   AND to_date(?,'dd/MM/yyyy') BETWEEN SA.FROM_DATE AND SA.TO_DATE  AND SA.SERVICE_ID=  ? ";

	public static final String GET_VOYAGE_ALLOCATION_LOADING = "SELECT VSA.CUSTOMER_CODE as slotCode,VSA.WEIGHT as slotallocweight,  "
			+ " VSA.TOTAL_TUES AS slotallocteus,     VSA.PERCENTAGE AS slotallocpercentage 	FROM VOYAGE_SERVICE_ALLOCATION VSA   WHERE VOYAGE_ID= ? "
			+ " AND to_date(?,'dd/MM/yyyy') BETWEEN (VSA.FROM_DATE) AND (VSA.TO_DATE) and upper(VSA.Alloc_type)='V'  ";

	public static final String GET_SLOT_NAME = "select get_company(?)";

	public static final String GET_ALLOCATION_BASED_SLOT(String dtltablName, String hdrTablName, String vessel, String voyage, String slot,
			String hdrColumnName) {
		String wherValues = "";
		if (hdrTablName.startsWith("P")) {
			wherValues = "VESSEL_ID ='" + vessel + "' and VOYAGE_NO = '" + voyage + "' AND DRAFT_STATUS IS NULL";
		} else {
			wherValues = "VESSEL_ID ='" + vessel + "' and VOYAGE_NO = '" + voyage + "'";
		}
		return "select coalesce(sum(TOTAL_TUES),0) as TOTAL_TUES,coalesce(sum(WEIGHT),0) as weight from " + dtltablName + "  where " + hdrColumnName + " = ( "
				+ "select " + hdrColumnName + " from " + hdrTablName + " where " + wherValues + " ) and SLOT = '" + slot + "' ";
	}

	public static final String GET_PRIORITY_ALLOCATION_BASED_POL(String dtltablName, String hdrTablName, String vessel, String voyage, String pol,
			String slot, String hdrColumnName) {
		String wherValues = "";
		if (hdrTablName.startsWith("P")) {
			wherValues = "VESSEL_ID ='" + vessel + "' and VOYAGE_NO = '" + voyage + "' AND DRAFT_STATUS IS NULL";
		} else {
			wherValues = "VESSEL_ID ='" + vessel + "' and VOYAGE_NO = '" + voyage + "'";
		}
		return "select COALESCE(sum(TOTAL_TUES),0) as TOTAL_TUES,COALESCE(sum(WEIGHT),0) as weight from " + dtltablName + "  where " + hdrColumnName + " = ( "
				+ "select " + hdrColumnName + " from " + hdrTablName + " where " + wherValues + " ) and POL = '" + pol + "' and get_company(mlo) = '"
				+ slot + "' ";
	}
	
	public static final String GET_SERVICE_LOCATION_NAME="select btrim(company_wise) as company	from VOYAGE where VOYAGE_ID= ? ";
	
	public static final String getVoyaageCompanyCode = " select company_wise,vessel_name from voyage voy INNER JOIN vessel_master vm on voy.vessel_id=vm.vessel_code where voyage_id= ? ";
	
	public static final String CHECK_BOOKING_REQUEST_HEADER = "SELECT COUNT(BOOK_REQ_ID) from booking_request_header where voyage_no = ? and sector_id = ?";
	
	public static final String GET_LOADING_BOOKING_COUNT =" SELECT COUNT(*) FROM LOADING_SUMMARY WHERE BOOK_DTL_ID= ?";
	
	public static String GET_FPOD(String portLists,String userCompany) {
		if (portLists != null) {
			return "select port_code,port_name  from port_master where upper(port_status)='Y'  AND port_code NOT IN(select port_code from port_master  where country_id ='C0010') order by port_code asc";
		} else {
			if(!CommonExcelUtils.checkEmptyString(userCompany).equals("C0001")){
				return "select port_code,port_name  from port_master where upper(port_status)='Y'  AND port_code NOT IN(select port_code from port_master  where country_id ='C0010') order by port_code asc";	
			}else{
				return "select port_code,port_name  from port_master where upper(port_status)='Y' order by port_code asc";	
			}
		}

	}
	
	public static String forcastfpod(String portLists,String userCompany) {
			return "select port_iso_code as port_code,port_iso_code as port_name  from port_master where upper(port_status)='Y'  AND port_code NOT IN(select port_code from port_master  where country_id ='C0010') order by port_code asc";
		

	}
	
	public static final String GET_CA_NULLIFIED_BOOKING = "select book_dtl_id from loading_summary  where  no_of_teus  =0 and loading_id in (select loading_id from correction_advise_detail  where ref_loading_id is not null and voyage =? )";
	
	public final static String GET_invoiceCodeCount = "select count(*) from payer_master where payer_short_name = ? and payer_active='Y'";
	
	
	public final static String GET_PROFORMA_INVOICE ="select v.*,qp.shipper_id,vm.vessel_name from vw_pro_invoice_view() v, "
			+ " quotation_port_pair qp, vessel_master vm "
			+ " where vm.vessel_code = v.vessel and qp.quotation_no = v.quotationno and qp.pol=v.pol and qp.pod=v.pod and v.blno = ? ";
	
	
	public final static String GET_BOOKING_DTL = "select  bd.BOOK_REQ_ID, to_char(bd.book_req_dt,'dd/MM/yyyy') AS bkdate, "
	+ "bh.vessel_id, vm.VESSEL_NAME,bh.voyage_no,bh.sector_id,COALESCE(bh.TOTALMOVES, 0) as totalMoves, "
	+ "bd.MLO,MM.MLO_SHORT_NAME,bd.POL, bd.polseq,bd.POD, bd.podseq, "
	+ "bd.POD,bd.FPOD,bd.slot,get_company(bd.slot) as slotName,bd.SUBSLOT,get_company(bd.SUBSLOT) as subslotName, "
	+ "COALESCE(bd.m20,0) as m20,COALESCE(bd.m40,0) as m40,COALESCE(bd.m45,0) as m45,COALESCE(bd.d20,0) as d20, "
	+ "COALESCE(bd.d40,0) as d40,COALESCE(bd.d45,0) as d45,COALESCE(bd.r20,0) as r20,COALESCE(bd.r40,0) as r40, "
	+ "COALESCE(bd.oog20,0) as oog20,COALESCE(bd.oog40,0) as oog40,COALESCE(bd.ri20,0) as ri20,COALESCE(bd.ri40,0) as ri40, "
	+ "COALESCE(bd.mh40,0) as mh40,COALESCE(bd.dh40,0) as dh40,COALESCE(bd.rh40,0) as rh40,COALESCE(bd.di20,0) as di20, "
	+ "COALESCE(bd.di40,0) as di40,COALESCE(bd.di45,0) as di45, COALESCE(bd.mi20,0) as mi20,COALESCE(bd.mi40,0) as mi40, "
	
	+ "COALESCE(bd.odo20,0) as odo20,COALESCE(bd.odo40,0) as odo40, "
	+ "COALESCE(bd.oogi20,0) as oogi20,COALESCE(bd.oogi40,0) as oogi40, "
	+ " billing_terms as billingTerms , "
	+ "COALESCE(bd.flexi_20,0) as flexi_20,COALESCE(bd.flexi_40,0) as flexi_40, "
	+ "COALESCE(bd.IM51_20,0) as IM51_20,COALESCE(bd.IM51_40,0) as IM51_40, "
	 +" bd.wo_no as wo_no, COALESCE(bd.total_tues,0) as total_tues, "
	+ "COALESCE(bd.weight,0) as weight,COALESCE(bd.oog_slot_loss,0) as oog_slot_loss,bd.flag, "
	+ "bd.remarks,is_transhipment_exists(bd.book_dtl_id) as approved_by,bd.special, "
	+ "bd.stack,bd.imcharge,bd.invoice_to,get_payer_shortname(bd.invoice_to) as invoiceToShort,bd.book_dtl_id as bookingDetailId,bd.shipment, "
	+ "bd.FLAG as transhipmentFlag,EX_VOYAGE from BOOKING_REQUEST_DETAIL bd "
	+ "INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID "
	+ "INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID   LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
	+ "LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
	+ "LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE where bd.book_dtl_id = ";
	

	public final static String INSERT_REGENERATED_PROFORMA_DTL = "INSERT INTO proforma_invoice_regen_dtl VALUES (?,now(),?,'N')";
	
	public final static String GET_PROFORMA_INVOICE_CREATED_BY = "select created_by from proforma_invoice_hdr where invoice_no = ?";
	
	public final static String UPDATE_PROFORMA_INVOICE_CREATED_BY = "update proforma_invoice_hdr set created_by = ? where invoice_no = ?";
	
	public final static String GET_REGENERATED_PROFORMA = "select * from proforma_invoice_regen_dtl  where mail_sent_status = 'N' and bl_no = ? limit 1";
	
	public final static String UPDATE_REGENERATED_PROFORMA_MAIL_STATUS = "update proforma_invoice_regen_dtl set mail_sent_status='Y' where mail_sent_status = 'N' and invoice_no = ?";

	public static final String CHECK_LIMIT_OF_MLO_POLPOD = "select count(*) from vw_cheque_deposit_summary('C0001',null,null,'D',null,null)   where (payercreditlimit+(payercreditlimit*(15/100)) ) < balance and payercode in(select get_payer_account(payer_id) from mlo_master_dtl where mlo_code =? and port_code=? and pod=? )";
	
	public static final String CHECK_LIMIT_OF_MLO_POL = "select count(*) from vw_cheque_deposit_summary('C0001',null,null,'D',null,null)   where (payercreditlimit+(payercreditlimit*(15/100)) ) < balance and payercode in(select get_payer_account(payer_id) from mlo_master_dtl where mlo_code =? and port_code=? )";

	public static final String GET_VOYAGE_TYPE = "select third_party   from voyage where  voyage_id=?";

	public static final String GET_ROBCOD_INVOICE_CHECK = " with ginv as ( "
				+ " select upper(string_agg(subject,',')) incnt from generalinvoice_hdr   where (upper(subject)  like '%COD%' or upper(subject)  like '%COD%' )  " 
				+ " ) "
				+ " select case when position( (select container_num From rob_cod where  cstmr_name =get_cust_code(?) and from_port =? and to_port=? and voyage=? " 
				+ " ) IN incnt)>0 then true else false end from ginv ";
	
	public static final String GET_CHK_DPST_MLO = "select string_agg(distinct simcompanyname(mlo_code),',') from mlo_master_dtl where get_payer_account(payer_id) in(select payercode from vw_cheque_deposit_summary('C0001',null,null,'D',null,null))";

	public static final String CHK_CRR_STATUS = "select count(*) from correction_advise where (status='W' or status='PA') and fc_advise_no=?";

	public static final String check_ISO_BASED_INV = "SELECT case when count(*)>0 then true else false end from  inv_quote_pick_iso where service_code =(?) and  pol_iso=get_port_iso(?) and  pod_iso =get_port_iso(?) ";

	public final static String GET_QUOTATION_ISO ="SELECT DISTINCT Q1.QUOTATION_NO ,Q2.M20,Q2.M40,Q2.M45,Q2.D20,Q2.D40,Q2.D45 FROM QUOTATION Q,QUOTATION_PORT_PAIR Q1,QUOTATION_CONTAINER_CHARGES Q2 WHERE Q.QUOTATION_NO = Q1.QUOTATION_NO AND Q1.QUOTATION_NO = Q2.QUOTATION_NO AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id = ? and from_port_id = ? and port_sequence::text= ?) :: date between Q1.VALID_from::date and (case when Q1.VALID_TILL is null then now() :: date else VALID_TILL::date end)) and q.active='Y' and q1.active = 'Y' AND Q.MLO_ID= ? AND get_port_iso(Q1.POL)= get_port_iso(?) AND get_port_iso(Q1.POD)= get_port_iso(?) ";
	
	public static final String get_sailing_date =   "select to_char(booking_saildate(?,?,?::text ),'dd/mm/yyyy') ";
	
	public final static String booking_without_quotation_temp = "INSERT INTO booking_without_quote_temp_alert(pol, pod, polseq, fpod, voyage_id, mlo, book_dtl_id, created_dt) VALUES (?, ?, ?, ?, ?, ?, ?, now()) ";

	public static final String CHK_OWN_ACTIVITY_VOYAGE = "select activity_code from voyage  where voyage_id=? ";

	public static final String CHK_MLO = " select count(*) from mlo_master where mlo_short_name=? and type_of_cust='D' ";

	public static final String CHECK_PAYER_CREDIT_LIMIT_COUNT = " with t as(select * from vw_cheque_deposit_summary1('C0001',(select acct_head_code from payer_master where payer_code=?),'','D','','')),res0 as (select *,case when payercreditlimit =0 then (select coalesce(sum(amount),0) from presentation_realisation where customer = t.payercode)+5000 else payercreditlimit+5000 end as creditLimitPayer from t) select count(*) count from res0 where ((balance > creditlimitpayer )) or (creditdays between 0 and 14 and below15days<>0 ) or (creditdays between 15 and 30 and (days30<>0 or days30to45<>0 or days45to60<>0 or days60andabove<>0 ) ) or (creditdays between 31 and 45 and (days30to45<>0 or days45to60<>0 or days60andabove<>0 ) ) or (creditdays between 46 and 60 and (days45to60<>0 or days60andabove<>0) ) or (creditdays >=61 and days60andabove<>0 ) ";

	public static final String payer_shrt_name = "select payer_short_name from payer_master where payer_code=? ";

	public static final String CHK_VOY_SER_SUPREETHA = "select count(*) from voyage v where voyage_id=? and vessel_id=? and sector_id=? ";
	
	public static final String get_port_iso =   "select pm.port_iso_code  from port_master pm where pm.port_code=?";

	public static final String getBookReqId = "select book_req_id FROM (  SELECT '-' as dummy ) dummy_row left join booking_request_header on voyage_no = ?";

	public static final String get_stack_Book_count = "with a as ( "
			+ "				select unnest(string_to_array(stack, ',')) unstack from booking_request_detail where book_dtl_id = ? "
			+ "				) "
			+ "				select count(*) from a where unstack = ?";

	protected static final String get_proforma_amount = "select coalesce(amt,0) amt,description,bookdtlid,quotation,voyage,vessel from get_proforma_amount_prm(?)";

	public static final String get_Booking_Ids = "select book_dtl_id from booking_request_detail where created_date::date = to_date(to_char(now(),'dd/mm/yyyy'),'dd/mm/yyyy') limit 50";

	protected static final String get_count_proforma = "select count(*) from prof_pro_amt_voyage where bd_no_prov = ?";

	protected static final String delete_prov_book_amt = "delete from prof_pro_amt_voyage where bd_no_prov = ?";

	public static final String GET_PROFORMA_INVOICE_COUNT = " select count(*) from  proforma_invoice_bl_dtl where bl_no =? ";

	
	public static final String UPDATE_TRANSHIPMENT_POL_FPOD = "update transhipment_request_detail set  book_req_id= ?, pol = ?, pot1 = ?, fpod = ?, polseq = ?, pot1_seq = ?, remarks=(coalesce(remarks,'') ||' - '|| ?) where booking_req_dtl_id = ?";
	
	public static final String PROFORMA_BOOKING_BY_VOYAGE = " select pibd.invoice_no,pibd.bl_no, mm.mlo_short_name, concat(brd.polseq ,'-',brd.pol) pol,concat(brd.podseq ,'-',brd.pod) pod "
			+ " from proforma_invoice_bl_dtl pibd "
			+ " join cb_receipt_invoice_dtl_proforma cridp on cridp.invoice=pibd.invoice_no "
			+ " join booking_request_detail brd on brd.book_dtl_id=pibd.bl_no "
			+ " join mlo_master mm on mm.mlo_code=brd.mlo "
			+ " where pibd.bl_no in (select book_dtl_id from  booking_request_detail  where pol  =? and polseq= ? and book_req_id =(select book_req_id from booking_request_header where voyage_no=?) and (transhipment_dtl_id is null or transhipment_dtl_id='') and slot ='BA1000' and (book_dtl_id not in(select distinct td.book_dtl_id from trans_discharge_load td where td.book_dtl_id is not null and td.book_dtl_id !='' ) ) and (case when  null_or_empty(shipment) then 1=1 else  shipment not like'%CY/FO%' end)  and created_by=? )";


	public static final String check_proforma_exist(String voyageTo,String  polSeqTo,String polTo) {
			
			String query ="	with a as( "+
					"	select count(*) as vah_count from  VESSEL_ARRIVAL_HDR where VOYAGE_ID='"+voyageTo+"' AND TO_PORT='"+polTo+"' and PORT_SEQUENCE::text='"+polSeqTo+"'  "+
					"	) "+
					"	,b as ( "+
					"	select count(*) as vdh_count from VESSEL_DEPARTURE_HDR where  VOYAGE_NO='"+voyageTo+"' AND PORT_ID='"+polTo+"' and PORT_SEQUENCE::text='"+polSeqTo+"' "+
					"	) "+
					"	select vah_count,vdh_count from a , b  ";
			return query;
	}

	public static final String GET_BOOKING_PROFORMA_DETAILS = " WITH book_dtl AS ( "
			+ " SELECT unnest(string_to_array(?, ',')) AS book_dtl_id "
			+ "	) "
			+ "	select pibd.invoice_no,pibd.bl_no, mm.mlo_short_name, brh.voyage_no "
			+ " from proforma_invoice_bl_dtl pibd "
			+ " join booking_request_detail brd on brd.book_dtl_id=pibd.bl_no "
			+ " join booking_request_header brh on brh.book_req_id=brd.book_req_id "
			+ " join mlo_master mm on mm.mlo_code=brd.mlo "
			+ " where pibd.bl_no in (select distinct book_dtl_id from book_dtl) ";

}
