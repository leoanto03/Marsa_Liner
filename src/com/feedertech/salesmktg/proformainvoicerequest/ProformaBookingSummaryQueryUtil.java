package com.feedertech.salesmktg.proformainvoicerequest;

public class ProformaBookingSummaryQueryUtil {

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
	public final static String GET_SLOT = "select mlo_CODE  AS id, MLO_SHORT_NAME AS text from mlo_master where SLOT_TYPE='Y' order by MLO_SHORT_NAME asc";

	public final static String GET_VESSEL_OTHER_THAN_DUBAI = "select distinct v.vessel_code as id ,v.vessel_code||'-'||v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, "
			+ " vessel_service_master vsm, sector_master sm,voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on emp.emp_id = ur.user_id  where vsm.vessel_code = v.vessel_code and voy.vessel_id=v.vessel_code "
			+ " and vsm.sector_code = sm.sector_code and voy.mktg_flag = 'SIN-MKTG' and ur.form_code = ? and ur.user_id = ? order by v.vessel_code ";
	
	public final static String GET_VESSEL_GALEX_CSC = "select distinct v.vessel_code as id ,v.vessel_code||'-'||v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ?  and sm.sector_code in ('CIX','GALEX','ADHOC','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','FAS','COSMOS','SMX','FAM','FAD','FMS') order by v.vessel_code ";

	public final static String GET_VESSEL_SIN = "select distinct v.vessel_code as id ,v.vessel_code||'-'||v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, "
			+ " vessel_service_master vsm, sector_master sm,voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on emp.emp_id = ur.user_id  where vsm.vessel_code = v.vessel_code and voy.vessel_id=v.vessel_code "
			+ " and vsm.sector_code = sm.sector_code "
			+ " and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA'))) and ur.form_code = ? and ur.user_id = ? order by v.vessel_code ";
	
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
			+ " SUM(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IM51_40) T40, " + " SUM(TOTAL_TUES) TOTAL_TUES, SUM(WEIGHT) WEIGHT"
			+ " from BOOKING_REQUEST_DETAIL D, BOOKING_REQUEST_HEADER H, MLO_MASTER M" + " where D.book_req_id = H.book_req_id"
			+ " and D.SLOT = M.MLO_CODE and D.slot = 'BA1000' and D.subslot ='BA1000' ";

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
			+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.R40+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,  "
			+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.R40+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +  "
			+ " (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco	from  BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join MLO_MASTER ml "
			+ "     on bd.SLOT = ml.MLO_CODE  "
			+ "  inner join MLO_MASTER mlo "
			+ "     on bd.subslot = mlo.MLO_CODE  "
			+ "   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID  "
			+ "   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE " + "   where ";

	public final static String GETREPORT(String portList) {
		if (portList != null) {
			return " SELECT  bd.MLO,bd.pol,bd.pod,case when bd.pod = bd.fpod then '' else bd.fpod end as fpod,bd.special as special,bd.billing_terms as billingTerms ,"
					+ "(select port_iso_code from port_master where port_code=bd.pol) polIsoCode, "
					+ "(select port_iso_code from port_master where port_code=bd.pod) podIsoCode, "
					+ "case when bd.pod = bd.fpod then '' else (select port_iso_code from port_master where port_code=bd.fpod) end as  fpodIsoCode, "
					+ " 	COALESCE(pdl.TERMINAL_CODE,'') as terminalCode, bd.SLOT,bd.subslot as subSlot, bd.M20, bd.M40, ml.MLO_SHORT_NAME as slotShortName ,mlo.MLO_SHORT_NAME as subslotShortName,  "
					+ " 	mm.MLO_SHORT_NAME as mloShortName,bd.M45,0,  bd.D20, bd.D40,bd.D45, bd.R20,bd.R40,bd.OOG20,bd.OOG40,bd.RI20,bd.RI40,bd.DH40,bd.MH40,  "
					+ " 	bd.RH40,bd.DI20,bd.DI40,bd.DI45,bd.MI20,bd.MI40,bd.ODO20,bd.ODO40,bd.OOGI20,bd.OOGI40,coalesce(bd.FLEXI_20,0) FLEXI_20,coalesce(bd.FLEXI_40,0) FLEXI_40,  "
					+ "     bd.TOTAL_TUES as TOTAL_TUES,bd.WEIGHT,bd.OOG_SLOT_LOSS as oogsl,COALESCE(bd.REMARKS,'') remarks,COALESCE(bd.EX_VOYAGE,'') as exvoyage, bd.WO_NO as wo,  "
					+ " 	coalesce(bd.IM51_20,0) IM51_20,coalesce(bd.IM51_40,0) IM51_40, bd.STACK , bd.IMCHARGE,GET_PAYER_SHORTNAME(bd.INVOICE_TO) as invoiceTo,bd.SHIPMENT,  "
					+ " 	bd.STATUS,bh.vessel_id,ve.vessel_name,bh.VOYAGE_NO,COALESCE((bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20+bd.FLEXI_20+bd.IM51_20),0) as total20 ,  "
					+ " 	COALESCE((bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40+bd.FLEXI_40+bd.IM51_40),0)as total40 ,(bd.M20+ bd.M40 + bd.M45) as totalEmpty,  "
					+ " 	COALESCE((bd.R20+bd.R40+bd.RI20+ bd.RI40),0) as totalRefer ,COALESCE((bd.OOG20+ bd.OOG40),0) as totaloogSlot ,COALESCE(bd.M20+ bd.M40 +bd.M45,0) as totalEmptyMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.R40+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.R40+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +  "
					+ " (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco,bd.doc_File as docFile,bd.book_dtl_id as bookDtlId, "
					+ "	case when pir.status = 'I' then 'Proforma Invoice generated' when null_or_empty(pibd.other_bl)=false then 'Proforma Invoice generated' when pir.status = 'P' then 'Pending' "
					+ "	when get_booking_quote_new(bh.voyage_no,bd.pol,bd.pod,bd.fpod,bd.MLO,bd.polseq,bd.book_dtl_id) = 'N' then 'No Quotation' "
					+ "	when da.bl_no is not null then 'Proform Invoice deactivated' "
					+ "	when fi.book_dtl_id is not null then 'Frieght Invoice generated' else '' end as status, to_char(get_sailing_date(bh.voyage_no,bd.pol,bd.polseq::text),'DD-MM-YYYY') as sailingDate "
					+ "	 	from  BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join MLO_MASTER ml "
					+ "     on bd.Slot = ml.MLO_CODE  " + "  inner join MLO_MASTER mlo " + "     on bd.subSLOT = mlo.MLO_CODE  "
					+ "   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID  "
					+ "   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE "
					+ "   left join proforma_invoice_request pir on bd.book_dtl_id = pir.book_dtl_id "
					+ " left join (select l.book_dtl_id from loading_summary l,bill_of_lading_hdr bl,singleinvoice_bl_dtl sbl where sbl.bl_no = bl.bl_no and bl.loading_no = l.loading_id) fi on fi.book_dtl_id = bd.book_dtl_id "
					+ " left join proforma_invoice_bl_dtl_da da on bd.book_dtl_id = da.bl_no "
					+ " left join proforma_invoice_bl_dtl pibd on bd.book_dtl_id in  (select regexp_split_to_table(pibd.other_bl, ',')) "
					+ "   where "
					//+ " bd.book_dtl_id not in (select l.book_dtl_id from loading_summary l,bill_of_lading_hdr bl,singleinvoice_bl_dtl sbl where sbl.bl_no = bl.bl_no and bl.loading_no = l.loading_id and l.voyage_id = bh.voyage_no) "
					//+ " and"
					+ " bd.slot = 'BA1000' and bd.subslot ='BA1000' and bd.POL in(" + portList + ") AND ";
		} else {
			return " SELECT  bd.MLO,bd.pol,bd.pod,case when bd.pod = bd.fpod then '' else bd.fpod end as fpod,bd.special as special,bd.billing_terms as billingTerms ,"
					+ "(select port_iso_code from port_master where port_code=bd.pol) polIsoCode, "
					+ "(select port_iso_code from port_master where port_code=bd.pod) podIsoCode, "
					+ "case when bd.pod = bd.fpod then '' else (select port_iso_code from port_master where port_code=bd.fpod) end as  fpodIsoCode, "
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
					+ " (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco,bd.doc_File as docFile,bd.book_dtl_id as bookDtlId, "
					+ " case when pir.status = 'I' then 'Proforma Invoice generated' when null_or_empty(pibd.other_bl)=false then 'Proforma Invoice generated' when pir.status = 'P' then 'Pending' "
					+ " when get_booking_quote_new(bh.voyage_no,bd.pol,bd.pod,bd.fpod,bd.MLO,bd.polseq,bd.book_dtl_id) = 'N' then 'No Quotation' "
					+ " when da.bl_no is not null then 'Proform Invoice deactivated' "
					+ " when fi.book_dtl_id is not null then 'Frieght Invoice generated' else '' end as status, to_char(get_sailing_date(bh.voyage_no,bd.pol,bd.polseq::text),'DD-MM-YYYY') as sailingDate "
					+ " 	from  BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join MLO_MASTER ml "
					+ "     on bd.SLOT = ml.MLO_CODE  " + "  inner join MLO_MASTER mlo " + "     on bd.subSlot = mlo.MLO_CODE  "
					+ "   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID  "
					+ "   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE "
					+ "   left join proforma_invoice_request pir on bd.book_dtl_id = pir.book_dtl_id "
					+ " left join (select l.book_dtl_id from loading_summary l,bill_of_lading_hdr bl,singleinvoice_bl_dtl sbl where sbl.bl_no = bl.bl_no and bl.loading_no = l.loading_id) fi on fi.book_dtl_id = bd.book_dtl_id "
					+ " left join proforma_invoice_bl_dtl_da da on bd.book_dtl_id = da.bl_no "
					+ " left join proforma_invoice_bl_dtl pibd on bd.book_dtl_id in  (select regexp_split_to_table(pibd.other_bl, ',')) "
					+ " where "
					//+ " bd.book_dtl_id not in (select l.book_dtl_id from loading_summary l,bill_of_lading_hdr bl,singleinvoice_bl_dtl sbl where sbl.bl_no = bl.bl_no and bl.loading_no = l.loading_id and l.voyage_id = bh.voyage_no) "
							//+ " and "
							+ " bd.slot = 'BA1000' and bd.subslot ='BA1000' and ";
		}
	}
	

	public final static String GETREPORT_NEW(String whereCondition, String portList) {
		if (portList != null) {
			return " with booking AS (select * from  BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID where bd.slot = 'BA1000' and bd.subslot ='BA1000' and "
					+ whereCondition + " and bd.POL in (" + portList
					+ ")), slot AS ( select booking.book_dtl_id, ml.MLO_SHORT_NAME as slotShortName from booking inner join MLO_MASTER ml on ml.MLO_CODE=booking.Slot ), subslot AS (select booking.book_dtl_id, mlo.MLO_SHORT_NAME as subslotShortName from booking inner join MLO_MASTER mlo on mlo.MLO_CODE=booking.subSLOT ), mlo AS ( select booking.book_dtl_id, mm.MLO_SHORT_NAME as mloShortName from booking inner join MLO_MASTER mm on mm.MLO_CODE=booking.MLO ), vessel AS (select booking.book_dtl_id, ve.vessel_name as vesselName from booking inner join vessel_master ve on ve.VESSEL_CODE=booking.VESSEL_ID ), portTerminal AS (select booking.book_dtl_id, COALESCE(pdl.TERMINAL_CODE,'') as terminalCode from booking left join PORT_TERMINAL pdl on booking.pol = pdl.PORT_CODE ), proformaInvoiceReq AS (select booking.book_dtl_id, pir.status  as status from booking left join proforma_invoice_request pir on pir.book_dtl_id=booking.book_dtl_id ), proformaInvoiceDA AS (select booking.book_dtl_id, da.bl_no from booking left join proforma_invoice_bl_dtl_da da on da.bl_no = booking.book_dtl_id), freightInvoice AS (select sbl.invoice_no,booking.book_dtl_id from booking inner join loading_summary l on l.book_dtl_id = booking.book_dtl_id inner join bill_of_lading_hdr bl on bl.loading_no = l.loading_id left join singleinvoice_bl_dtl sbl on bl.bl_no = sbl.bl_no) select distinct booking.MLO, booking.pol, booking.pod,case when booking.pod = booking.fpod then '' else booking.fpod end as fpod, booking.special as special, booking.billing_terms as billingTerms, (select port_iso_code from port_master where port_code=booking.pol) polIsoCode, (select port_iso_code from port_master where port_code=booking.pod) podIsoCode, case when booking.pod = booking.fpod then '' else (select port_iso_code from port_master where port_code=booking.fpod) end as  fpodIsoCode, booking.SLOT, booking.subslot as subSlot, booking.M20, booking.M40, booking.M45,0, booking.D20, booking.D40, booking.D45, booking.R20, booking.R40, booking.OOG20, booking.OOG40, booking.RI20, booking.RI40, booking.DH40, booking.MH40, booking.RH40, booking.DI20, booking.DI40, booking.DI45, booking.MI20, booking.MI40, booking.ODO20, booking.ODO40, booking.OOGI20, booking.OOGI40,coalesce(booking.FLEXI_20,0) FLEXI_20, coalesce(booking.FLEXI_40,0) FLEXI_40,  booking.TOTAL_TUES as TOTAL_TUES, booking.WEIGHT, booking.OOG_SLOT_LOSS as oogsl,COALESCE(booking.REMARKS,'') remarks,COALESCE(booking.EX_VOYAGE,'') as exvoyage, booking.WO_NO as wo,  coalesce(booking.IM51_20,0) IM51_20, coalesce(booking.IM51_40,0) IM51_40, booking.STACK,  booking.IMCHARGE,GET_PAYER_SHORTNAME(booking.INVOICE_TO) as invoiceTo, booking.SHIPMENT, booking.STATUS, booking.vessel_id, booking.VOYAGE_NO,COALESCE((booking.M20+booking.D20+booking.R20+booking.OOG20+booking.RI20+booking.FLEXI_20+booking.IM51_20),0) as total20 , COALESCE((booking.M40+booking.M45+booking.D40+booking.D45+booking.R40+booking.RI40+booking.OOG40+booking.FLEXI_40+booking.IM51_40),0)as total40 ,(booking.M20+ booking.M40 + booking.M45) as totalEmpty,  COALESCE((booking.R20+booking.R40+booking.RI20+ booking.RI40),0) as totalRefer ,COALESCE((booking.OOG20+ booking.OOG40),0) as totaloogSlot ,COALESCE(booking.M20+ booking.M40 +booking.M45,0) as totalEmptyMoves,  COALESCE((booking.D20+booking.R20+booking.R40+booking.OOG20+booking.D40+booking.D45+booking.R40+booking.OOG40+booking.RI20+ booking.RI40+booking.FLEXI_20+booking.FLEXI_40+booking.IM51_20+booking.IM51_40),0) as totalLatentMoves, COALESCE((booking.D20+booking.R20+booking.R40+booking.OOG20+booking.D40+booking.D45+booking.R40+booking.OOG40+booking.RI20+ booking.RI40+booking.FLEXI_20+booking.FLEXI_40+booking.IM51_20+booking.IM51_40) +  (booking.M20+ booking.M40 +booking.M45),0) as totalMoves,COALESCE((booking.DI20+booking.ri20+booking.mi20+booking.oogi20+im51_20+booking.di40+booking.di45+booking.ri40+booking.im51_40+mi40+booking.oogi40),0) as totalImco, booking.doc_File as docFile,booking.book_dtl_id as bookDtlId, terminalCode, slot.slotShortName ,subslot.subslotShortName subslotShortName,   mlo.mloShortName, vessel.vesselName, to_Char((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id = booking.voyage_no and from_port_id = booking.pol and port_sequence::int = booking.polseq  ),'DD-MM-YYYY')  as sailingDate, case when proformaInvoiceReq.status = 'I' then 'Proforma Invoice generated' when null_or_empty(pibd.other_bl)=false then 'Proforma Invoice generated' when proformaInvoiceReq.status='P' then 'Pending' when (select count(*) from (select get_quote_by_booking(booking.book_dtl_id)) r)=0  then 'No Quotation' when proformaInvoiceDA.bl_no is not null then 'Proform Invoice deactivated' when freightInvoice.invoice_no is not null then 'Frieght Invoice generated' else '' end as status from booking left join portTerminal on portTerminal.book_dtl_id=booking.book_dtl_id inner join slot on slot.book_dtl_id=booking.book_dtl_id inner join subslot on subslot.book_dtl_id=booking.book_dtl_id inner join mlo on mlo.book_dtl_id=booking.book_dtl_id inner join vessel on vessel.book_dtl_id = booking.book_dtl_id left join proformaInvoiceReq on proformaInvoiceReq.book_dtl_id=booking.book_dtl_id left join proformaInvoiceDA on proformaInvoiceDA.book_dtl_id=booking.book_dtl_id left join freightInvoice on freightInvoice.book_dtl_id=booking.book_dtl_id left join proforma_invoice_bl_dtl pibd on booking.book_dtl_id in  (select regexp_split_to_table(pibd.other_bl, ',')) ";
		} else {
			return " with booking AS (select * from  BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID where bd.slot = 'BA1000' and bd.subslot ='BA1000' and "
					+ whereCondition
					+ " ), slot AS ( select booking.book_dtl_id, ml.MLO_SHORT_NAME as slotShortName from booking inner join MLO_MASTER ml on ml.MLO_CODE=booking.Slot ), subslot AS (select booking.book_dtl_id, mlo.MLO_SHORT_NAME as subslotShortName from booking inner join MLO_MASTER mlo on mlo.MLO_CODE=booking.subSLOT ), mlo AS ( select booking.book_dtl_id, mm.MLO_SHORT_NAME as mloShortName from booking inner join MLO_MASTER mm on mm.MLO_CODE=booking.MLO ), vessel AS (select booking.book_dtl_id, ve.vessel_name as vesselName from booking inner join vessel_master ve on ve.VESSEL_CODE=booking.VESSEL_ID ), portTerminal AS (select booking.book_dtl_id, COALESCE(pdl.TERMINAL_CODE,'') as terminalCode from booking left join PORT_TERMINAL pdl on booking.pol = pdl.PORT_CODE ), proformaInvoiceReq AS (select booking.book_dtl_id, pir.status  as status from booking left join proforma_invoice_request pir on pir.book_dtl_id=booking.book_dtl_id ), proformaInvoiceDA AS (select booking.book_dtl_id, da.bl_no from booking left join proforma_invoice_bl_dtl_da da on da.bl_no = booking.book_dtl_id), freightInvoice AS (select sbl.invoice_no,booking.book_dtl_id from booking inner join loading_summary l on l.book_dtl_id = booking.book_dtl_id inner join bill_of_lading_hdr bl on bl.loading_no = l.loading_id left join singleinvoice_bl_dtl sbl on bl.bl_no = sbl.bl_no) select distinct booking.MLO, booking.pol, booking.pod,case when booking.pod = booking.fpod then '' else booking.fpod end as fpod, booking.special as special, booking.billing_terms as billingTerms, (select port_iso_code from port_master where port_code=booking.pol) polIsoCode, (select port_iso_code from port_master where port_code=booking.pod) podIsoCode, case when booking.pod = booking.fpod then '' else (select port_iso_code from port_master where port_code=booking.fpod) end as  fpodIsoCode, booking.SLOT, booking.subslot as subSlot, booking.M20, booking.M40, booking.M45,0, booking.D20, booking.D40, booking.D45, booking.R20, booking.R40, booking.OOG20, booking.OOG40, booking.RI20, booking.RI40, booking.DH40, booking.MH40, booking.RH40, booking.DI20, booking.DI40, booking.DI45, booking.MI20, booking.MI40, booking.ODO20, booking.ODO40, booking.OOGI20, booking.OOGI40,coalesce(booking.FLEXI_20,0) FLEXI_20, coalesce(booking.FLEXI_40,0) FLEXI_40,  booking.TOTAL_TUES as TOTAL_TUES, booking.WEIGHT, booking.OOG_SLOT_LOSS as oogsl,COALESCE(booking.REMARKS,'') remarks,COALESCE(booking.EX_VOYAGE,'') as exvoyage, booking.WO_NO as wo,  coalesce(booking.IM51_20,0) IM51_20, coalesce(booking.IM51_40,0) IM51_40, booking.STACK,  booking.IMCHARGE,GET_PAYER_SHORTNAME(booking.INVOICE_TO) as invoiceTo, booking.SHIPMENT, booking.STATUS, booking.vessel_id, booking.VOYAGE_NO,COALESCE((booking.M20+booking.D20+booking.R20+booking.OOG20+booking.RI20+booking.FLEXI_20+booking.IM51_20),0) as total20 , COALESCE((booking.M40+booking.M45+booking.D40+booking.D45+booking.R40+booking.RI40+booking.OOG40+booking.FLEXI_40+booking.IM51_40),0)as total40 ,(booking.M20+ booking.M40 + booking.M45) as totalEmpty,  COALESCE((booking.R20+booking.R40+booking.RI20+ booking.RI40),0) as totalRefer ,COALESCE((booking.OOG20+ booking.OOG40),0) as totaloogSlot ,COALESCE(booking.M20+ booking.M40 +booking.M45,0) as totalEmptyMoves,  COALESCE((booking.D20+booking.R20+booking.R40+booking.OOG20+booking.D40+booking.D45+booking.R40+booking.OOG40+booking.RI20+ booking.RI40+booking.FLEXI_20+booking.FLEXI_40+booking.IM51_20+booking.IM51_40),0) as totalLatentMoves, COALESCE((booking.D20+booking.R20+booking.R40+booking.OOG20+booking.D40+booking.D45+booking.R40+booking.OOG40+booking.RI20+ booking.RI40+booking.FLEXI_20+booking.FLEXI_40+booking.IM51_20+booking.IM51_40) +  (booking.M20+ booking.M40 +booking.M45),0) as totalMoves,COALESCE((booking.DI20+booking.ri20+booking.mi20+booking.oogi20+im51_20+booking.di40+booking.di45+booking.ri40+booking.im51_40+mi40+booking.oogi40),0) as totalImco, booking.doc_File as docFile,booking.book_dtl_id as bookDtlId, terminalCode, slot.slotShortName ,subslot.subslotShortName subslotShortName,   mlo.mloShortName, vessel.vesselName, to_Char((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id = booking.voyage_no and from_port_id = booking.pol and port_sequence::int = booking.polseq  ),'DD-MM-YYYY')  as sailingDate, case when proformaInvoiceReq.status = 'I' then 'Proforma Invoice generated' when null_or_empty(pibd.other_bl)=false then 'Proforma Invoice generated' when proformaInvoiceReq.status='P' then 'Pending' when (select count(*) from (select get_quote_by_booking(booking.book_dtl_id)) r)=0  then 'No Quotation' when proformaInvoiceDA.bl_no is not null then 'Proform Invoice deactivated' when freightInvoice.invoice_no is not null then 'Frieght Invoice generated' else '' end as status from booking left join portTerminal on portTerminal.book_dtl_id=booking.book_dtl_id inner join slot on slot.book_dtl_id=booking.book_dtl_id inner join subslot on subslot.book_dtl_id=booking.book_dtl_id inner join mlo on mlo.book_dtl_id=booking.book_dtl_id inner join vessel on vessel.book_dtl_id = booking.book_dtl_id left join proformaInvoiceReq on proformaInvoiceReq.book_dtl_id=booking.book_dtl_id left join proformaInvoiceDA on proformaInvoiceDA.book_dtl_id=booking.book_dtl_id left join freightInvoice on freightInvoice.book_dtl_id=booking.book_dtl_id left join proforma_invoice_bl_dtl pibd on booking.book_dtl_id in  (select regexp_split_to_table(pibd.other_bl, ',')) ";
		}
	}

	public static final String GETALLOCATIONTEUS_SUMMARY = "select vsd.TEUS as slotallocteus,vsd.WEIGHT as slotallocweight,vsd.PERCENTAGE as slotallocpercentage,mm.MLO_SHORT_NAME as slotName,mm.MLO_CODE as slotCode from SERVICE_ALLOCATION vsd left join MLO_MASTER mm on mm.MLO_CODE = vsd.MLO_CODE where vsd.SERVICE_ID=?  and vsd.ALLOC_TYPE='V'";

	public static final String GET_UTILIZATION_SUMMARY = "SELECT  pol, pod, MLO_SHORT_NAME as slot,(TOTAL_TUES) utilizedTues, (WEIGHT) utilizedWeight from BOOKING_REQUEST_DETAIL D, BOOKING_REQUEST_HEADER H, MLO_MASTER M  where D.book_req_id = H.book_req_id and D.SLOT = M.MLO_CODE and  ";

	public static final String SELECT_VESSEL_NAME_BY_VESSEL_CODE = "select " + "vessel_name " + "from " + "vessel_master " + "where "
			+ "vessel_code=?";

	public static final String SELECT_STACK_TBL = "select code as id,code as text from STACK_TBL where code is not null and stack_active in ('Y') order by code asc";
	
	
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
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.R40+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.R40+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +  "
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
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.R40+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,  "
					+ " 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.R40+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +  "
					+ " (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco	from  prov_booking_request_detail bd INNER JOIN prov_booking_request_header bh on bh.PROV_BOOK_REQ_ID = bd.PROV_BOOK_REQ_ID inner join MLO_MASTER ml "
					+ "     on bd.SLOT = ml.MLO_CODE  " + "  inner join MLO_MASTER mlo " + "     on bd.subSlot = mlo.MLO_CODE  "
					+ "   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID  "
					+ "   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE " + "   where bd.draft_status ='DRAFT' and ";
		}
	}

	public static final String UPDATE_FILE_BOOKING = "update booking_request_detail set doc_file=? where book_dtl_id=? ";
	
	
	public static final String sCheckFLAG = "SELECT COUNT(*) FROM proforma_invoice_request WHERE book_dtl_id = ?";
	
	public static String sUpdateStatus = "UPDATE proforma_invoice_request SET status = 'P', modified_date = now(), modified_by = ? where book_dtl_id = ?  ";
	
	public static final String sAddRequest = "INSERT INTO proforma_invoice_request (book_dtl_id, created_by, created_date, status) VALUES (?,?, now(),'P')";
	
	public static String sDeleteRequest = "Delete from proforma_invoice_request where book_dtl_id  in (select replace(regexp_split_to_table(?,','),'''',''))  ";
	
	public static String sBookingDtl = "select  bd.BOOK_REQ_ID, to_char(bd.book_req_dt,'dd/MM/yyyy') AS bkdate, "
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
		+ "LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE where bd.book_dtl_id in (select replace(regexp_split_to_table( ";
	
	public static String getEmpName = "select emp_name  from employee_master where emp_id =?";
	
	public static String getPendingReport = " select "
			+ " brh.vessel_id as vesselId, brh.voyage_no as voyageNo, v.sector_id as sectorId, brd.book_dtl_id as bookDtlId, concat(brd.polseq,'-',brd.pol) as pol, concat(brd.podseq ,'-',brd.pod) as pod, brd.fpod, mm.mlo_short_name as mlo, slt.mlo_short_name as slotName, subslt.mlo_short_name as subslotShortName,  "
			+ " COALESCE((brd.M20+brd.D20+brd.R20+brd.OOG20+brd.RI20+brd.FLEXI_20+brd.IM51_20),0) as total20 , COALESCE((brd.M40+brd.M45+brd.D40+brd.D45+brd.R40+brd.RI40+brd.OOG40+brd.FLEXI_40+brd.IM51_40),0)as total40, brd.TOTAL_TUES as total_tues, case when pir.status = 'I' then 'Proforma Invoice generated' when null_or_empty(pibd.other_bl)=false then 'Proforma Invoice generated' when pir.status='P' then 'Proforma Requested & Invoice not generated' when (select count(*) from (select get_quote_by_booking(brd.book_dtl_id)) r)=0  then 'No Quotation' when da.bl_no is not null then 'Proform Invoice deactivated' when sbl.invoice_no is not null then 'Frieght Invoice generated' else '' end as status,"
			+ " to_Char((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id = brh.voyage_no and from_port_id = brd.pol and port_sequence::int = brd.polseq  ),'DD-MM-YYYY')  as sailingDate "
			+ " from proforma_invoice_request pir  "
			+ " inner join booking_request_detail brd on brd.book_dtl_id=pir.book_dtl_id  "
			+ " inner join booking_request_header brh on brh.book_req_id=brd.book_req_id  "
			+ " inner join voyage v on v.voyage_id=brh.voyage_no    "
			+ " inner join mlo_master mm on mm.mlo_code=brd.mlo   "
			+ " left join mlo_master slt on slt.mlo_code=brd.slot "
			+ " left join mlo_master subslt on subslt.mlo_code=brd.subslot  "
			+ " left join proforma_invoice_bl_dtl_da da on da.bl_no = pir.book_dtl_id "
			+ " left join loading_summary l on l.book_dtl_id = brd.book_dtl_id  "
			+ " left join bill_of_lading_hdr bl on bl.loading_no = l.loading_id  "
			+ " left join singleinvoice_bl_dtl sbl on bl.bl_no = sbl.bl_no "
			+ " left join proforma_invoice_bl_dtl pibd on brd.book_dtl_id in  (select regexp_split_to_table(pibd.other_bl, ','))  "
			+ " where brd.mlo=? order by brh.vessel_id,brh.voyage_no,brd.pol, brd.pod ";
	
		
		

	
	
	
}
