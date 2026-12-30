package com.feedertech.salesmktg.bksummary;

public class BookingSummaryQueryUtil {

	// public final static String GETBOOKINGSUMMARYREPORT =
	// "SELECT bd.MLO,bd.pol, bd.pod, bd.SLOT , bd.M20, bd.M40,
	// ml.MLO_SHORT_NAME as slotShortName ,mm.MLO_SHORT_NAME as
	// mloShortName,nvl(bd.M45,0), nvl(bd.D20,0), nvl(bd.D40,0),nvl(bd.D45,0),
	// nvl(bd.R20,0), nvl(bd.R40,0), nvl(bd.OOG20,0),
	// nvl(bd.OOG40,0),nvl(bd.RI20,0), nvl(bd.RI40,0),nvl(bd.DH40,0),
	// nvl(bd.RH40,0),nvl(bd.DI20,0),nvl(bd.DI40,0),nvl(bd.MI20,0),nvl(bd.MI40,0),bd.FLEXI,nvl(bd.TOTAL_TUES,0)
	// , bd.WEIGHT,bd.OOG_SLOT_LOSS,bd.REMARKS, bd.WO_NO, bd.IM51, bd.STACK,
	// bd.IMCHARGE,bd.INVOICE_TO, bd.SHIPMENT,
	// bd.STATUS,bh.vessel_id,ve.vessel_name,bh.VOYAGE_NO,nvl((bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20),0)
	// as total20 ,nvl((bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40),0)
	// as total40 ,nvl((bd.M20+ bd.M40 + bd.M45),0) as totalEmpty,nvl((bd.RI20+
	// bd.RI40),0) as totalRefer ,nvl((bd.OOG20+ bd.OOG40) ,0) as totaloogSlot ,
	// nvl( 2*(bd.M20+ bd.M40 + bd.M45),0) as totalEmptyMoves,
	// nvl(2*(bd.M20+bd.D20+bd.R20+bd.OOG20+bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.OOG40),0)
	// as
	// totalLatentMoves,nvl(2*((bd.M20+bd.D20+bd.R20+bd.OOG20+bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.OOG40)+2*(bd.M20+
	// bd.M40 + bd.M45)),0) as totalMoves from BOOKING_REQUEST_DETAIL bd INNER
	// JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner
	// join MLO_MASTER ml on bd.SLOT = ml.MLO_CODE inner join MLO_MASTER mm on
	// bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE =
	// bh.VESSEL_ID where ";
	// public final static String GETBOOKINGSUMMARYREPORT =
	// "SELECT bd.MLO,bd.pol, bd.pod, bd.SLOT , bd.M20, bd.M40,
	// ml.MLO_SHORT_NAME as slotShortName ,mm.MLO_SHORT_NAME as
	// mloShortName,bd.M45,0, bd.D20, bd.D40,bd.D45,
	// bd.R20,bd.R40,bd.OOG20,bd.OOG40,bd.RI20,bd.RI40,bd.DH40,
	// bd.RH40,bd.DI20,bd.DI40,bd.MI20,bd.MI40,bd.FLEXI,bd.TOTAL_TUES ,
	// bd.WEIGHT,bd.OOG_SLOT_LOSS,bd.REMARKS, bd.WO_NO, bd.IM51, bd.STACK,
	// bd.IMCHARGE,bd.INVOICE_TO, bd.SHIPMENT,
	// bd.STATUS,bh.vessel_id,ve.vessel_name,bh.VOYAGE_NO,(bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20)
	// as total20 ,(bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40)as
	// total40 ,(bd.M20+ bd.M40 + bd.M45) as totalEmpty,(bd.RI20+ bd.RI40) as
	// totalRefer ,(bd.OOG20+ bd.OOG40) as totaloogSlot , 2*(bd.M20+ bd.M40 +
	// bd.M45) as totalEmptyMoves,
	// 2*(bd.M20+bd.D20+bd.R20+bd.OOG20+bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.OOG40)
	// as
	// totalLatentMoves,2*(bd.M20+bd.D20+bd.R20+bd.OOG20+bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.OOG40)+2*(bd.M20+
	// bd.M40 + bd.M45) as totalMoves from BOOKING_REQUEST_DETAIL bd INNER JOIN
	// BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join
	// MLO_MASTER ml on bd.SLOT = ml.MLO_CODE inner join MLO_MASTER mm on bd.MLO
	// = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE =
	// bh.VESSEL_ID where ";
	public final static String GET_VESSEL = "select distinct v.vessel_code as id ,v.vessel_code||'-'||v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? order by v.vessel_code ";

	public final static String GET_VESSEL_SUPREETHA = "select distinct v.vessel_code as id ,v.vessel_code||'-'||v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? and vsm.sector_code='UAE COASTAL' order by v.vessel_code ";

	public final static String GET_SLOT = "select mlo_CODE  AS id, MLO_SHORT_NAME AS text from mlo_master where SLOT_TYPE='Y' order by MLO_SHORT_NAME asc";

	public final static String GET_VESSEL_OTHER_THAN_DUBAI = "select distinct v.vessel_code as id ,v.vessel_code||'-'||v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, "
			+ " vessel_service_master vsm, sector_master sm,voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on emp.emp_id = ur.user_id  where vsm.vessel_code = v.vessel_code and voy.vessel_id=v.vessel_code "
			+ " and vsm.sector_code = sm.sector_code and voy.mktg_flag = 'SIN-MKTG' and ur.form_code = ? and ur.user_id = ? order by v.vessel_code ";
	
	/*
	 * public final static String GET_VESSEL_SIN =
	 * "select distinct v.vessel_code as id ,v.vessel_code||'-'||v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, "
	 * +
	 * " vessel_service_master vsm, sector_master sm,voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur "
	 * +
	 * " inner join employee_master emp on emp.emp_id = ur.user_id  where vsm.vessel_code = v.vessel_code and voy.vessel_id=v.vessel_code "
	 * + " and vsm.sector_code = sm.sector_code " +
	 * " and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA') or vsm.sector_code in ('SGS'))) and ur.form_code = ? and ur.user_id = ? order by v.vessel_code "
	 * ;
	 */

	public final static String GET_VESSEL_SIN = "select distinct v.vessel_code as id ,v.vessel_code||'-'||v.vessel_name as text, v.vessel_code as vesselCode "
			+ " from vessel_master v "
			+ " inner join vessel_service_master vsm on (vsm.vessel_code = v.vessel_code) "
			+ " inner join sector_master sm on sm.sector_code =vsm.sector_code "
			+ " inner join voyage voy on (voy.vessel_id=v.vessel_code) "
			+ " inner join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code=voy.company_wise "
			+ " where (voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp inner join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA'))) or vsm.sector_code in ('SGS')) "
			+ " and ur.form_code = ? and ur.user_id = ? order by v.vessel_code ";

	public final static String GET_VESSEL_SIN_JEASON = "select distinct v.vessel_code as id ,v.vessel_code||'-'||v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, "
			+ " vessel_service_master vsm, sector_master sm,voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on emp.emp_id = ur.user_id  where vsm.vessel_code = v.vessel_code and voy.vessel_id=v.vessel_code "
			+ " and vsm.sector_code = sm.sector_code "
			+ " and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')) or (from_port_id in ('MYPKG','KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN') or to_port_id in  ('MYPKG','KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN'))  or sector_id in ('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','COSMOS','FMS','ADHOC','FAS') or null_or_empty(voy.mktg_flag,'')='SIN-MKTG') and ur.form_code = ? and ur.user_id = ? order by v.vessel_code ";

	
	public final static String GET_VESSEL_MY = "select distinct v.vessel_code as id ,v.vessel_code||'-'||v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, "
			+ " vessel_service_master vsm, sector_master sm,voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on emp.emp_id = ur.user_id  where vsm.vessel_code = v.vessel_code and voy.vessel_id=v.vessel_code "
			+ " and vsm.sector_code = sm.sector_code "
			+ " and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG'))) and ur.form_code = ? and ur.user_id = ? order by v.vessel_code ";

	

	public final static String GET_VESSEL_MALAYSIA = "select distinct v.vessel_code as id ,v.vessel_code||'-'||v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, sector_master sm,voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur inner join employee_master emp on emp.emp_id = ur.user_id  where vsm.vessel_code = v.vessel_code and voy.vessel_id=v.vessel_code and vsm.sector_code = sm.sector_code and voy.company_wise = 'C0028' and ur.form_code = ? and ur.user_id = ? order by v.vessel_code ";

	public final static String GET_SlOT_ID = "select mlo_CODE  from mlo_master where SLOT_TYPE='Y' and mlo_NAME = ? ";

	/*
	 * public final static String GET_POL =
	 * "select PORT_SEQUENCE||'-'||from_port_id id,PORT_SEQUENCE||'-'||from_port_id text ,PORT_SEQUENCE||'-'||from_port_id  polwithSeq from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence"
	 * ;
	 */

	public static String GET_POL(String portList) {
		if (portList != null) {
			return "select PORT_SEQUENCE||'-'||from_port_id as  id,PORT_SEQUENCE||'-'||from_port_id as text ,PORT_SEQUENCE||'-'||from_port_id  polwithSeq from voyage_port,port_master where from_port_id = port_code and voyage_id = ?  AND from_port_id in("
					+ portList + ") order by port_sequence";
		} else {
			return "select PORT_SEQUENCE||'-'||from_port_id  as id,PORT_SEQUENCE||'-'||from_port_id as text ,PORT_SEQUENCE||'-'||from_port_id  polwithSeq from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";
		}

	}

	public static String GET_POD(String portList) {
		if (portList != null) {
			return "select PORT_SEQUENCE||'-'||from_port_id as  id,PORT_SEQUENCE||'-'||from_port_id as  text ,PORT_SEQUENCE||'-'||from_port_id  podwithSeq from voyage_port,port_master where from_port_id = port_code and voyage_id = ?  AND from_port_id in("
					+ portList + ") order by port_sequence";
		} else {
			return "select PORT_SEQUENCE||'-'||from_port_id as id,PORT_SEQUENCE||'-'||from_port_id as text ,PORT_SEQUENCE||'-'||from_port_id  podwithSeq from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";
		}

	}

	public final static String GET_POD = "select PORT_SEQUENCE||'-'||from_port_id as id,PORT_SEQUENCE||'-'||from_port_id  as text ,PORT_SEQUENCE||'-'||from_port_id  podwithSeq from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";

	public final static String GET_SERVICE = "select sector_id,sector_name from sector_master,voyage " + "where voyage_id=?"
			+ " and sector_id=sector_code order by sector_name";

	public final static String GET_VOYAGE = "select voyage_id  as id,voyage_id as text from voyage where vessel_id = ? order by voyage_id";

	public final static String GET_SERVICECODE = "select sector_code  from sector_master where sector_name = ";
	public final static String GET_SLOT_LIST = "select ml.MLO_SHORT_NAME from BOOKING_REQUEST_DETAIL bd inner join BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join  mlo_master ml  on ml.mlo_code =bd.slot  where voyage_no= ? group by ml.MLO_SHORT_NAME order by ml.MLO_SHORT_NAME ";

	public final static String GET_BOOKING_SUMMARY = "SELECT pol, pod, MLO_SHORT_NAME, SUM(  M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IM51_20) T20,"
			+ " SUM(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IM51_40) T40, " + " SUM(TOTAL_TUES) TOTAL_TUES, SUM(WEIGHT) WEIGHT,sum(FLEXI_20) FLEXI_20, sum(FLEXI_40) FLEXI_40,sum(oog_slot_loss) oog_slot_loss "
			+ " from BOOKING_REQUEST_DETAIL D, BOOKING_REQUEST_HEADER H, MLO_MASTER M" + " where D.book_req_id = H.book_req_id"
			+ " and D.SLOT = M.MLO_CODE ";

	public final static String GET_SLT_POL_POD_REPORT = "select pol,pod,slot,ml.MLO_SHORT_NAME as slotshortName from BOOKING_REQUEST_DETAIL bd inner join BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join  mlo_master ml  on ml.mlo_code =bd.slot where voyage_no= ? group by bd.pol,bd.pod,bd.slot,ml.MLO_SHORT_NAME order by ml.MLO_SHORT_NAME";

	public final static String GETREPORT = " SELECT  bd.MLO,bd.pol,bd.pod,case when bd.pod = bd.fpod then '' else bd.fpod end as fpod,bd.special as special,bd.billing_terms as billingTerms ,"
			+ "(select port_iso_code from port_master where port_code=bd.pol) polIsoCode, "
			+ "(select port_iso_code from port_master where port_code=bd.pod) podIsoCode, "
			+ "case when bd.pod = bd.fpod then '' else (select port_iso_code from port_master where port_code=bd.fpod) end as  fpodIsoCode, "
			+ " 	COALESCE(pdl.TERMINAL_CODE,'') as terminalCode, bd.SLOT,bd.subslot as subSlot, bd.M20, bd.M40, ml.MLO_SHORT_NAME as slotShortName ,mlo.MLO_SHORT_NAME as subslotShortName,  "
			+ " 	mm.MLO_SHORT_NAME as mloShortName,bd.M45,0,  bd.D20, bd.D40,bd.D45, bd.R20,bd.R40,bd.OOG20,bd.OOG40,bd.RI20,bd.RI40,bd.DH40,bd.MH40,  "
			+ " 	bd.RH40,bd.DI20,bd.DI40,bd.DI45,bd.MI20,bd.MI40,bd.ODO20,bd.ODO40,bd.OOGI20,bd.OOGI40,coalesce(bd.FLEXI_20,0) FLEXI_20,coalesce(bd.FLEXI_40,0) FLEXI_40,  "
			+ " 	bd.TOTAL_TUES as TOTAL_TUES,bd.WEIGHT,bd.OOG_SLOT_LOSS as oogsl,COALESCE(bd.REMARKS,'') remarks,COALESCE(bd.EX_VOYAGE,'') as exvoyage,bd.WO_NO as wo,  "
			+ " 	coalesce(bd.IM51_20,0) IM51_20,coalesce(bd.IM51_40,0) IM51_40, bd.STACK , bd.IMCHARGE,GET_PAYER_SHORTNAME(bd.INVOICE_TO) as invoiceTo,bd.SHIPMENT,  "
			+ " 	bd.STATUS,bh.vessel_id,ve.vessel_name,bh.VOYAGE_NO,COALESCE((bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20+bd.FLEXI_20+bd.IM51_20),0) as total20 ,  "
			+ " 	COALESCE((bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40+bd.FLEXI_40+bd.IM51_40),0)as total40 ,(bd.M20+ bd.M40 + bd.M45) as totalEmpty,  "
			+ " 	COALESCE((bd.R20+bd.R40+bd.RI20+ bd.RI40),0) as totalRefer ,COALESCE((bd.OOG20+ bd.OOG40),0) as totaloogSlot ,COALESCE(bd.M20+ bd.M40 +bd.M45,0) as totalEmptyMoves,  "
			+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,  "
			+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +  "
			+ " (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco	from  BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join MLO_MASTER ml "
			+ "     on bd.SLOT = ml.MLO_CODE  "
			+ "  inner join MLO_MASTER mlo "
			+ "     on bd.subslot = mlo.MLO_CODE  "
			+ "   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID  "
			+ "   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE " + "   where ";

	public final static String GETREPORT(String portList) {
		if (portList != null) {
			return " SELECT  bd.MLO,bd.pol,bd.pod,case when bd.pod = bd.fpod then bd.fpod else bd.fpod end as fpod,bd.special as special,bd.billing_terms as billingTerms ,"
					+ "(select port_iso_code from port_master where port_code=bd.pol) polIsoCode, "
					+ "(select port_iso_code from port_master where port_code=bd.pod) podIsoCode, "
					+ "case when bd.pod = bd.fpod then (select port_iso_code from port_master where port_code=bd.fpod) else (select port_iso_code from port_master where port_code=bd.fpod) end as  fpodIsoCode, "
					+ " 	COALESCE(pdl.TERMINAL_CODE,'') as terminalCode, bd.SLOT,bd.subslot as subSlot, bd.M20, bd.M40, ml.MLO_SHORT_NAME as slotShortName ,mlo.MLO_SHORT_NAME as subslotShortName,  "
					+ " 	mm.MLO_SHORT_NAME as mloShortName,bd.M45,0,  bd.D20, bd.D40,bd.D45, bd.R20,bd.R40,bd.OOG20,bd.OOG40,bd.RI20,bd.RI40,bd.DH40,bd.MH40,  "
					+ " 	bd.RH40,bd.DI20,bd.DI40,bd.DI45,bd.MI20,bd.MI40,bd.ODO20,bd.ODO40,bd.OOGI20,bd.OOGI40,coalesce(bd.FLEXI_20,0) FLEXI_20,coalesce(bd.FLEXI_40,0) FLEXI_40,  "
					+ "     bd.TOTAL_TUES as TOTAL_TUES,bd.WEIGHT,bd.OOG_SLOT_LOSS as oogsl,COALESCE(bd.REMARKS,'') remarks,COALESCE(bd.EX_VOYAGE,'') as exvoyage, bd.WO_NO as wo,  "
					+ " 	coalesce(bd.IM51_20,0) IM51_20,coalesce(bd.IM51_40,0) IM51_40, bd.STACK , bd.IMCHARGE,GET_PAYER_SHORTNAME(bd.INVOICE_TO) as invoiceTo,case when null_or_empty(bd.shipment) then 'FI/FO' else bd.shipment end as SHIPMENT,  "
					+ " 	bd.STATUS,bh.vessel_id,ve.vessel_name,bh.VOYAGE_NO,COALESCE((bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20+bd.FLEXI_20+bd.IM51_20),0) as total20 ,  "
					+ " 	COALESCE((bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40+bd.FLEXI_40+bd.IM51_40),0)as total40 ,(bd.M20+ bd.M40 + bd.M45) as totalEmpty,  "
					+ " 	COALESCE((bd.R20+bd.R40+bd.RI20+ bd.RI40),0) as totalRefer ,COALESCE((bd.OOG20+ bd.OOG40),0) as totaloogSlot ,COALESCE(bd.M20+ bd.M40 +bd.M45,0) as totalEmptyMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +  "
					+ " (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco,bd.doc_File as docFile,book_dtl_id as bookDtlId	from  BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join MLO_MASTER ml "
					+ "     on bd.Slot = ml.MLO_CODE  " + "  inner join MLO_MASTER mlo " + "     on bd.subSLOT = mlo.MLO_CODE  "
					+ "   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID  "
					+ "   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE "
					+ "   where  bd.POL in(" + portList + ") AND ";
		} else {
			return " SELECT  bd.MLO,bd.pol,bd.pod,case when bd.pod = bd.fpod then bd.fpod else bd.fpod end as fpod,bd.special as special,bd.billing_terms as billingTerms ,"
					+ "(select port_iso_code from port_master where port_code=bd.pol) polIsoCode, "
					+ "(select port_iso_code from port_master where port_code=bd.pod) podIsoCode, "
					+ "case when bd.pod = bd.fpod then (select port_iso_code from port_master where port_code=bd.fpod) else (select port_iso_code from port_master where port_code=bd.fpod) end as  fpodIsoCode, "
					+ " 	COALESCE(pdl.TERMINAL_CODE,'') as terminalCode, bd.SLOT,bd.subslot as subSlot, bd.M20, bd.M40, ml.MLO_SHORT_NAME as slotShortName ,mlo.MLO_SHORT_NAME as subslotShortName,  "
					+ " 	mm.MLO_SHORT_NAME as mloShortName,bd.M45,0,  bd.D20, bd.D40,bd.D45, bd.R20,bd.R40,bd.OOG20,bd.OOG40,bd.RI20,bd.RI40,bd.DH40,bd.MH40,  "
					+ " 	bd.RH40,bd.DI20,bd.DI40,bd.DI45,bd.MI20,bd.MI40,bd.ODO20,bd.ODO40,bd.OOGI20,bd.OOGI40,coalesce(bd.FLEXI_20,0) FLEXI_20,coalesce(bd.FLEXI_40,0) FLEXI_40,  "
					+ "      bd.TOTAL_TUES as TOTAL_TUES,bd.WEIGHT,bd.OOG_SLOT_LOSS as oogsl,COALESCE(bd.REMARKS,'') remarks,COALESCE(bd.EX_VOYAGE,'') as exvoyage, bd.WO_NO  as wo,  "
					+ " 	coalesce(bd.IM51_20,0) IM51_20,coalesce(bd.IM51_40,0) IM51_40, bd.STACK , bd.IMCHARGE,GET_PAYER_SHORTNAME(bd.INVOICE_TO) as invoiceTo,case when null_or_empty(bd.shipment) then 'FI/FO' else bd.shipment end as SHIPMENT,  "
					+ " 	bd.STATUS,bh.vessel_id,ve.vessel_name,bh.VOYAGE_NO,COALESCE((bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20+bd.FLEXI_20+bd.IM51_20),0) as total20 ,  "
					+ " 	COALESCE((bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40+bd.FLEXI_40+bd.IM51_40),0)as total40 ,(bd.M20+ bd.M40 + bd.M45) as totalEmpty,  "
					+ " 	COALESCE((bd.R20+bd.R40+bd.RI20+ bd.RI40),0) as totalRefer ,COALESCE((bd.OOG20+ bd.OOG40),0) as totaloogSlot ,COALESCE(bd.M20+ bd.M40 +bd.M45,0) as totalEmptyMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +  "
					+ " (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco,bd.doc_File as docFile,book_dtl_id as bookDtlId	from  BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join MLO_MASTER ml "
					+ "     on bd.SLOT = ml.MLO_CODE  " + "  inner join MLO_MASTER mlo " + "     on bd.subSlot = mlo.MLO_CODE  "
					+ "   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID  "
					+ "   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE " + "   where ";
		}
	}
	
	
	public final static String GETREPORTNEW(String portList) {
		if (portList != null) {
			return " SELECT  bd.MLO,bd.pol,bd.pod,case when bd.pod = bd.fpod then bd.fpod else bd.fpod end as fpod,bd.special as special,bd.billing_terms as billingTerms ,"
					+ "(select port_iso_code from port_master where port_code=bd.pol) polIsoCode, "
					+ "(select port_iso_code from port_master where port_code=bd.pod) podIsoCode, "
					+ "case when bd.pod = bd.fpod then (select port_iso_code from port_master where port_code=bd.fpod) else (select port_iso_code from port_master where port_code=bd.fpod) end as  fpodIsoCode, "
					+ " 	COALESCE(pdl.TERMINAL_CODE,'') as terminalCode, bd.SLOT,bd.subslot as subSlot, bd.M20, bd.M40, ml.MLO_SHORT_NAME as slotShortName ,mlo.MLO_SHORT_NAME as subslotShortName,  "
					+ " 	mm.MLO_SHORT_NAME as mloShortName,bd.M45,0,  bd.D20, bd.D40,bd.D45, bd.R20,bd.R40,bd.OOG20,bd.OOG40,bd.RI20,bd.RI40,bd.DH40,bd.MH40,  "
					+ " 	bd.RH40,bd.DI20,bd.DI40,bd.DI45,bd.MI20,bd.MI40,bd.ODO20,bd.ODO40,bd.OOGI20,bd.OOGI40,coalesce(bd.FLEXI_20,0) FLEXI_20,coalesce(bd.FLEXI_40,0) FLEXI_40,  "
					+ "     bd.TOTAL_TUES as TOTAL_TUES,bd.WEIGHT,bd.OOG_SLOT_LOSS as oogsl,COALESCE(bd.REMARKS,'') remarks,COALESCE(bd.EX_VOYAGE,'') as exvoyage, bd.WO_NO as wo,  "
					+ " 	coalesce(bd.IM51_20,0) IM51_20,coalesce(bd.IM51_40,0) IM51_40, bd.STACK , bd.IMCHARGE,GET_PAYER_SHORTNAME(bd.INVOICE_TO) as invoiceTo,bd.SHIPMENT,  "
					+ " 	bd.STATUS,bh.vessel_id,ve.vessel_name,bh.VOYAGE_NO,COALESCE((bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20+bd.FLEXI_20+bd.IM51_20),0) as total20 ,  "
					+ " 	COALESCE((bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40+bd.FLEXI_40+bd.IM51_40),0)as total40 ,(bd.M20+ bd.M40 + bd.M45) as totalEmpty,  "
					+ " 	COALESCE((bd.R20+bd.R40+bd.RI20+ bd.RI40),0) as totalRefer ,COALESCE((bd.OOG20+ bd.OOG40),0) as totaloogSlot ,COALESCE(bd.M20+ bd.M40 +bd.M45,0) as totalEmptyMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +  "
					+ " (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco,bd.doc_File as docFile,book_dtl_id as bookDtlId,"
					+ " COALESCE( CASE  WHEN ppav.inv_amount IS NULL OR TRIM(ppav.inv_amount::text) = '' THEN 0  ELSE ppav.inv_amount::numeric  END,0) AS provamount,ppav.pro_quot_no proquotno	from  BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join MLO_MASTER ml "
					+ "     on bd.Slot = ml.MLO_CODE  " + "  inner join MLO_MASTER mlo " + "     on bd.subSLOT = mlo.MLO_CODE  "
					+ "   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID  "
					+ "   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE "
					+ "   left join prof_pro_amt_voyage ppav on ppav.bd_no_prov=bd.book_dtl_id "
					+ "   where  bd.POL in(" + portList + ") AND ";
		} else {
			return " SELECT  bd.MLO,bd.pol,bd.pod,case when bd.pod = bd.fpod then bd.fpod else bd.fpod end as fpod,bd.special as special,bd.billing_terms as billingTerms ,"
					+ "(select port_iso_code from port_master where port_code=bd.pol) polIsoCode, "
					+ "(select port_iso_code from port_master where port_code=bd.pod) podIsoCode, "
					+ "case when bd.pod = bd.fpod then (select port_iso_code from port_master where port_code=bd.fpod) else (select port_iso_code from port_master where port_code=bd.fpod) end as  fpodIsoCode, "
					+ " 	COALESCE(pdl.TERMINAL_CODE,'') as terminalCode, bd.SLOT,bd.subslot as subSlot, bd.M20, bd.M40, ml.MLO_SHORT_NAME as slotShortName ,mlo.MLO_SHORT_NAME as subslotShortName,  "
					+ " 	mm.MLO_SHORT_NAME as mloShortName,bd.M45,0,  bd.D20, bd.D40,bd.D45, bd.R20,bd.R40,bd.OOG20,bd.OOG40,bd.RI20,bd.RI40,bd.DH40,bd.MH40,  "
					+ " 	bd.RH40,bd.DI20,bd.DI40,bd.DI45,bd.MI20,bd.MI40,bd.ODO20,bd.ODO40,bd.OOGI20,bd.OOGI40,coalesce(bd.FLEXI_20,0) FLEXI_20,coalesce(bd.FLEXI_40,0) FLEXI_40,  "
					+ "      bd.TOTAL_TUES as TOTAL_TUES,bd.WEIGHT,bd.OOG_SLOT_LOSS as oogsl,COALESCE(bd.REMARKS,'') remarks,COALESCE(bd.EX_VOYAGE,'') as exvoyage, bd.WO_NO  as wo,  "
					+ " 	coalesce(bd.IM51_20,0) IM51_20,coalesce(bd.IM51_40,0) IM51_40, bd.STACK , bd.IMCHARGE,GET_PAYER_SHORTNAME(bd.INVOICE_TO) as invoiceTo,bd.SHIPMENT,  "
					+ " 	bd.STATUS,bh.vessel_id,ve.vessel_name,bh.VOYAGE_NO,COALESCE((bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20+bd.FLEXI_20+bd.IM51_20),0) as total20 ,  "
					+ " 	COALESCE((bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40+bd.FLEXI_40+bd.IM51_40),0)as total40 ,(bd.M20+ bd.M40 + bd.M45) as totalEmpty,  "
					+ " 	COALESCE((bd.R20+bd.R40+bd.RI20+ bd.RI40),0) as totalRefer ,COALESCE((bd.OOG20+ bd.OOG40),0) as totaloogSlot ,COALESCE(bd.M20+ bd.M40 +bd.M45,0) as totalEmptyMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +  "
					+ " (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco,bd.doc_File as docFile,book_dtl_id as bookDtlId,"
					+ " COALESCE( CASE  WHEN ppav.inv_amount IS NULL OR TRIM(ppav.inv_amount::text) = '' THEN 0  ELSE ppav.inv_amount::numeric  END,0) AS provamount,ppav.pro_quot_no proquotno	from  BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join MLO_MASTER ml "
					+ "     on bd.SLOT = ml.MLO_CODE  " + "  inner join MLO_MASTER mlo " + "     on bd.subSlot = mlo.MLO_CODE  "
					+ "   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID  "
					+ "   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE "
					+ "    left join prof_pro_amt_voyage ppav on ppav.bd_no_prov=bd.book_dtl_id " + "   where ";
		}
	}

	public static final String GETALLOCATIONTEUS_SUMMARY = "select vsd.TEUS as slotallocteus,vsd.WEIGHT as slotallocweight,vsd.PERCENTAGE as slotallocpercentage,mm.MLO_SHORT_NAME as slotName,mm.MLO_CODE as slotCode from SERVICE_ALLOCATION vsd left join MLO_MASTER mm on mm.MLO_CODE = vsd.MLO_CODE where vsd.SERVICE_ID=?  and vsd.ALLOC_TYPE='V'";

	public static final String GET_UTILIZATION_SUMMARY = "SELECT distinct pol, pod, MLO_SHORT_NAME as slot, sum(TOTAL_TUES) utilizedTues, sum(WEIGHT) utilizedWeight from BOOKING_REQUEST_DETAIL D, BOOKING_REQUEST_HEADER H, MLO_MASTER M  where D.book_req_id = H.book_req_id and D.SLOT = M.MLO_CODE and  ";

	public static final String SELECT_VESSEL_NAME_BY_VESSEL_CODE = "select " + "vessel_name " + "from " + "vessel_master " + "where "
			+ "vessel_code=?";

	public static final String SELECT_VESSEL_NAME_BY_VESSEL_CODE_SUPREETHA = " select vessel_name from vessel_master where vessel_code=? and vessel_code in (select vessel_code from vessel_service_master where sector_code='UAE COASTAL') ";
	
	public static final String SELECT_STACK_TBL = "select code as id,code as text from STACK_TBL where code is not null and stack_active in ('Y') order by code asc";
	


	public final static String GETDRAFTREPORTSUPREETHA = " SELECT  bd.MLO,bd.pol,bd.pod,case when bd.pod = bd.fpod then '' else bd.fpod end as fpod,bd.special as special,bd.billing_terms as billingTerms ,"
			+ "(select port_iso_code from port_master where port_code=bd.pol) polIsoCode, "
			+ "(select port_iso_code from port_master where port_code=bd.pod) podIsoCode, "
			+ "case when bd.pod = bd.fpod then '' else (select port_iso_code from port_master where port_code=bd.fpod) end as  fpodIsoCode, "
			+ " 	COALESCE(pdl.TERMINAL_CODE,'') as terminalCode, bd.SLOT,bd.subslot as subSlot, bd.M20, bd.M40, ml.MLO_SHORT_NAME as slotShortName ,mlo.MLO_SHORT_NAME as subslotShortName,  "
			+ " 	mm.MLO_SHORT_NAME as mloShortName,bd.M45,0,  bd.D20, bd.D40,bd.D45, bd.R20,bd.R40,bd.OOG20,bd.OOG40,bd.RI20,bd.RI40,bd.DH40,bd.MH40,  "
			+ " 	bd.RH40,bd.DI20,bd.DI40,COALESCE(bd.DI45,0),bd.MI20,bd.MI40,COALESCE(bd.ODO20,0),COALESCE(bd.ODO40,0),COALESCE(bd.OOGI20,0),COALESCE(bd.OOGI40,0),coalesce(bd.FLEXI_20,0) FLEXI_20,coalesce(bd.FLEXI_40,0) FLEXI_40,    "
			+ "      bd.TOTAL_TUES as TOTAL_TUES,bd.WEIGHT,bd.OOG_SLOT_LOSS as oogsl,COALESCE(bd.REMARKS,'') remarks,COALESCE(bd.EX_VOYAGE,'') as exvoyage, bd.WO_NO  as wo,  "
			+ " 	coalesce(bd.IM51_20,0) IM51_20,coalesce(bd.IM51_40,0) IM51_40, bd.STACK , bd.IMCHARGE,GET_PAYER_SHORTNAME(bd.INVOICE_TO) as invoiceTo,bd.SHIPMENT,  "
			+ " 	bd.STATUS,bh.vessel_id,ve.vessel_name,bh.VOYAGE_NO,COALESCE((bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20+bd.FLEXI_20+bd.IM51_20),0) as total20 ,  "
			+ " 	COALESCE((bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40+bd.FLEXI_40+bd.IM51_40),0)as total40 ,(bd.M20+ bd.M40 + bd.M45) as totalEmpty,  "
			+ " 	COALESCE((bd.R20+bd.R40+bd.RI20+ bd.RI40),0) as totalRefer ,COALESCE((bd.OOG20+ bd.OOG40),0) as totaloogSlot ,COALESCE(bd.M20+ bd.M40 +bd.M45,0) as totalEmptyMoves,  "
			+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,  "
			+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +  "
			+ " (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco	from  prov_booking_request_detail bd INNER JOIN prov_booking_request_header bh on bh.PROV_BOOK_REQ_ID = bd.PROV_BOOK_REQ_ID inner join MLO_MASTER ml "
			+ "     on bd.SLOT = ml.MLO_CODE  " + "  inner join MLO_MASTER mlo " + "     on bd.subSlot = mlo.MLO_CODE  "
			+ "   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID  "
			+ "   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE " + "   where bd.draft_status ='DRAFT' and bh.VOYAGE_NO in (select voyage_id from voyage  where sector_id='UAE COASTAL') and ";
	
	public final static String GETDRAFTREPORT(String portList) {
		if (portList != null) {
			return " SELECT  bd.MLO,bd.pol,bd.pod,case when bd.pod = bd.fpod then '' else bd.fpod end as fpod,bd.special as special,bd.billing_terms as billingTerms ,"
					+ "(select port_iso_code from port_master where port_code=bd.pol) polIsoCode, "
					+ "(select port_iso_code from port_master where port_code=bd.pod) podIsoCode, "
					+ "case when bd.pod = bd.fpod then '' else (select port_iso_code from port_master where port_code=bd.fpod) end as  fpodIsoCode, "
					+ " 	COALESCE(pdl.TERMINAL_CODE,'') as terminalCode, bd.SLOT,bd.subslot as subSlot, bd.M20, bd.M40, ml.MLO_SHORT_NAME as slotShortName ,mlo.MLO_SHORT_NAME as subslotShortName,  "
					+ " 	mm.MLO_SHORT_NAME as mloShortName,bd.M45,0,  bd.D20, bd.D40,bd.D45, bd.R20,bd.R40,bd.OOG20,bd.OOG40,bd.RI20,bd.RI40,bd.DH40,bd.MH40,  "
					+ " 	bd.RH40,bd.DI20,bd.DI40,COALESCE(bd.DI45,0),bd.MI20,bd.MI40,COALESCE(bd.ODO20,0),COALESCE(bd.ODO40,0),COALESCE(bd.OOGI20,0),COALESCE(bd.OOGI40,0),coalesce(bd.FLEXI_20,0) FLEXI_20,coalesce(bd.FLEXI_40,0) FLEXI_40,  "
					+ "     bd.TOTAL_TUES as TOTAL_TUES,bd.WEIGHT,bd.OOG_SLOT_LOSS as oogsl,COALESCE(bd.REMARKS,'') remarks,COALESCE(bd.EX_VOYAGE,'') as exvoyage, bd.WO_NO as wo,  "
					+ " 	coalesce(bd.IM51_20,0) IM51_20,coalesce(bd.IM51_40,0) IM51_40, bd.STACK , bd.IMCHARGE,GET_PAYER_SHORTNAME(bd.INVOICE_TO) as invoiceTo,bd.SHIPMENT,  "
					+ " 	bd.STATUS,bh.vessel_id,ve.vessel_name,bh.VOYAGE_NO,COALESCE((bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20+bd.FLEXI_20+bd.IM51_20),0) as total20 ,  "
					+ " 	COALESCE((bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40+bd.FLEXI_40+bd.IM51_40),0)as total40 ,(bd.M20+ bd.M40 + bd.M45) as totalEmpty,  "
					+ " 	COALESCE((bd.R20+bd.R40+bd.RI20+ bd.RI40),0) as totalRefer ,COALESCE((bd.OOG20+ bd.OOG40),0) as totaloogSlot ,COALESCE(bd.M20+ bd.M40 +bd.M45,0) as totalEmptyMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +  "
					+ " (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco	from  prov_booking_request_detail bd INNER JOIN prov_booking_request_header bh on bh.PROV_BOOK_REQ_ID = bd.PROV_BOOK_REQ_ID inner join MLO_MASTER ml "
					+ "     on bd.Slot = ml.MLO_CODE  " + "  inner join MLO_MASTER mlo " + "     on bd.subSLOT = mlo.MLO_CODE  "
					+ "   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID  "
					+ "   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE "
					+ "   where bd.draft_status ='DRAFT'  and bd.POL in(" + portList + ") AND ";
		} else {
			return " SELECT  bd.MLO,bd.pol,bd.pod,case when bd.pod = bd.fpod then '' else bd.fpod end as fpod,bd.special as special,bd.billing_terms as billingTerms ,"
					+ "(select port_iso_code from port_master where port_code=bd.pol) polIsoCode, "
					+ "(select port_iso_code from port_master where port_code=bd.pod) podIsoCode, "
					+ "case when bd.pod = bd.fpod then '' else (select port_iso_code from port_master where port_code=bd.fpod) end as  fpodIsoCode, "
					+ " 	COALESCE(pdl.TERMINAL_CODE,'') as terminalCode, bd.SLOT,bd.subslot as subSlot, bd.M20, bd.M40, ml.MLO_SHORT_NAME as slotShortName ,mlo.MLO_SHORT_NAME as subslotShortName,  "
					+ " 	mm.MLO_SHORT_NAME as mloShortName,bd.M45,0,  bd.D20, bd.D40,bd.D45, bd.R20,bd.R40,bd.OOG20,bd.OOG40,bd.RI20,bd.RI40,bd.DH40,bd.MH40,  "
					+ " 	bd.RH40,bd.DI20,bd.DI40,COALESCE(bd.DI45,0),bd.MI20,bd.MI40,COALESCE(bd.ODO20,0),COALESCE(bd.ODO40,0),COALESCE(bd.OOGI20,0),COALESCE(bd.OOGI40,0),coalesce(bd.FLEXI_20,0) FLEXI_20,coalesce(bd.FLEXI_40,0) FLEXI_40,    "
					+ "      bd.TOTAL_TUES as TOTAL_TUES,bd.WEIGHT,bd.OOG_SLOT_LOSS as oogsl,COALESCE(bd.REMARKS,'') remarks,COALESCE(bd.EX_VOYAGE,'') as exvoyage, bd.WO_NO  as wo,  "
					+ " 	coalesce(bd.IM51_20,0) IM51_20,coalesce(bd.IM51_40,0) IM51_40, bd.STACK , bd.IMCHARGE,GET_PAYER_SHORTNAME(bd.INVOICE_TO) as invoiceTo,bd.SHIPMENT,  "
					+ " 	bd.STATUS,bh.vessel_id,ve.vessel_name,bh.VOYAGE_NO,COALESCE((bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20+bd.FLEXI_20+bd.IM51_20),0) as total20 ,  "
					+ " 	COALESCE((bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40+bd.FLEXI_40+bd.IM51_40),0)as total40 ,(bd.M20+ bd.M40 + bd.M45) as totalEmpty,  "
					+ " 	COALESCE((bd.R20+bd.R40+bd.RI20+ bd.RI40),0) as totalRefer ,COALESCE((bd.OOG20+ bd.OOG40),0) as totaloogSlot ,COALESCE(bd.M20+ bd.M40 +bd.M45,0) as totalEmptyMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +  "
					+ " (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco	from  prov_booking_request_detail bd INNER JOIN prov_booking_request_header bh on bh.PROV_BOOK_REQ_ID = bd.PROV_BOOK_REQ_ID inner join MLO_MASTER ml "
					+ "     on bd.SLOT = ml.MLO_CODE  " + "  inner join MLO_MASTER mlo " + "     on bd.subSlot = mlo.MLO_CODE  "
					+ "   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID  "
					+ "   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE " + "   where bd.draft_status ='DRAFT' and ";
		}
	}

	public static final String VOYAGE_CHECK="with correctiondtls as ("
			+ " select loading_no  from correction_advise  where  voyage =? "
			+ "),a1 as ( "
			+ " select *  from voyage_port  where voyage_id =?"
			+ "),a3 as ("
			+ " select a1.from_port_id as pol,a1.port_sequence polseq,a2.from_port_id toport,a2.port_sequence podseq from a1 cross join a1 a2 where a1.port_sequence<a2.port_sequence"
			+ "),loaddtls as ("
			+ " select distinct pol as port,port_sequence::int,pod,pod_seq::int   From loading_summary"
			+ " where voyage_id =? and loading_id not in(select loading_no  from correctiondtls )"
			+ "),bookdtlsnotappr as ("
			+ " select distinct brd.pol as port,brd.polseq port_sequence,brd.pod,brd.podseq pod_seq  From booking_request_detail  brd join booking_request_header brh using(book_req_id)"
			+ " where null_or_empty(brd.approved_by) and brh.voyage_no=? "
			+ "),bookdtlsappr as ( "
			+ "select distinct brd.pol as port,brd.polseq port_sequence,brd.pod,brd.podseq pod_seq  From booking_request_detail  brd join booking_request_header brh using(book_req_id) join loading_summary ls on ls.book_dtl_id =brd.book_dtl_id "
			+ "where null_or_empty(brd.approved_by)=false and brh.voyage_no=? and loading_id not in(select loading_no  from correctiondtls) "
			+ "),t1 as ( "
			+ "select * from loaddtls union select * from bookdtlsnotappr union select * from bookdtlsappr "
			+ "),t2 as ( "
			+ "select * from t1 where (port,port_sequence::int,pod,pod_seq) not in (select pol, polseq, toport, podseq from a3) "
			+ ")select case when count(*)>0 then false else true end from t2";
	
	public static final String UPDATE_FILE_BOOKING = "update booking_request_detail set doc_file=? where book_dtl_id=? ";
	
	public static String GET_SUMMARY_DET = "SELECT pol, pod,   sum(M20)::numeric MTY20,sum(M40+m45-mh40)::numeric MTY40,sum(mh40)::numeric MTY40HC,SUM( D20 + R20+ OOG20 +FLEXI_20+IM51_20)::numeric LDN20,  SUM( D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IM51_40-rh40-dh40)::numeric LDN40,sum(rh40+dh40)::numeric LDN40HC, SUM(TOTAL_TUES)::numeric TOTAL_TUES, SUM(WEIGHT)::numeric WEIGHT  from BOOKING_REQUEST_DETAIL D, BOOKING_REQUEST_HEADER H  where D.book_req_id = H.book_req_id   and voyage_no=? and pol=? and pod=? group by pol, pod ";
	
	public static final String sGet_POL = "select  from_port_id as id , from_port_id as text,port_sequence from  voyage_port  where  voyage_id = ? and is_next_voyage !='Y'order by port_sequence ";
	
	public static final String sGet_POD = "select from_port_id as id , from_port_id as text,port_sequence from  voyage_port  where  voyage_id = ? and port_sequence !='1'order by port_sequence";
	

	public static final String GET_POL = " select distinct concat(polseq,'-',pol) as POL,polseq  from booking_request_detail brd inner join booking_request_header brh on brh.book_req_id=brd.book_req_id where brh.voyage_no =? order by polseq asc ";

	public static final String GET_POD_NEW = " select distinct concat(brd.podseq,'-',brd.pod) as POD,brd.podseq from booking_request_detail brd inner join booking_request_header brh on brh.book_req_id=brd.book_req_id where brh.voyage_no =? and concat(trim(brd.polseq::text),'-',trim(brd.pol))=? order by brd.podseq asc ";

	public static final String GET_SLOT_NEW = " select distinct brd.slot as id,mm.mlo_short_name as text from booking_request_detail brd inner join booking_request_header brh on brh.book_req_id=brd.book_req_id  left join mlo_master mm on mm.mlo_code=brd.slot where brh.voyage_no=? and concat(trim(brd.polseq::text),'-',trim(brd.pol))=? ";

	public static final String GET_VOYAGE_SERVICE = " select v.sector_id  from voyage v where v.voyage_id=? ";

	public static final String GET_SAILING_DATE = " SELECT to_Char(eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min),'DD-MM-YYYY') from voyage_port where voyage_id = ? and concat(trim(port_sequence::text),'-',trim(from_port_id))=? limit 1 ";

	public static final String get_EVG_Date = " select * from vw_booking_report_evg(?,?,?,?) ";

	public static final String getsectorCode = "select get_sector(?)";
}
