package com.feedertech.finance.transaction.pendingBL;

public class PendingBLQueryUtil {

	// public static final String sGetVesselList =
	// "select vessel_code as id,vessel_name as text from vessel_master where
	// VESSEL_ACTIVE ='Y' order by vessel_name";

	public static final String sGetCompanyList = "select company_code as companyCode,company_name as companyName from company_master where company_code in('C0001','C0028') order by company_code ";

	public static final String sGetSlotList = " select mlo_code as mloCode, mlo_short_name as mloShortName from mlo_master where slot_type ='Y' and mlo_short_name is not null order by mlo_short_name";

	public static final String sGET_SERVICE_LIST = "  select sector_code as service_code ,sector_name as service_name from sector_master order by sector_name ";

	public static final String sGET_SERVICE_LIST_For_GALEX = "select sector_code as service_code ,sector_name as service_name from sector_master where (sector_code='GALEX' or sector_code='CIX' or sector_code='ADHOC (SIN)' or sector_code='CISC' or sector_code='CSC' or sector_code='AES' or sector_code='SGS' or sector_code='ADHOC-SPICT' or sector_code='CUL- ADHOC' or sector_code='EBS' or sector_code='FAS' or sector_code='ADHOC' or sector_code='COSMOS' or sector_code='SMX' or sector_code='FAM' or sector_code='FAD' or sector_code='FMS') order by sector_name";

	public static final String sGetVesselList = "  select vessel_Code as vesselCode ,vessel_Code||'-'||vessel_Name as vesselName from vessel_master order by vesselName ";

	public static final String sGetVesselListForGALEX = "select vessel_Code as vesselCode ,vessel_Code||'-'||vessel_Name as vesselName from vessel_master where vessel_code  in (select vessel_id from voyage where (sector_id='GALEX' or sector_id='CIX' or sector_id='ADHOC (SIN)' or sector_id='CISC' or sector_id='CSC' or sector_id='AES' or sector_id='SGS' or sector_id='ADHOC-SPICT' or sector_id='CUL- ADHOC' or sector_id='EBS' or sector_id='FAS' or sector_id='ADHOC' or sector_id='COSMOS' or sector_id='SMX' or sector_id='FAM' or sector_id='FAD' or sector_id='FMS' or null_or_empty(mktg_flag,'')='SIN-MKTG')) order by vesselName";

	public static String GET_VOYAGE_LIST = "select VOYAGE_ID as voyageCode from voyage where VESSEL_ID=?  order by VOYAGE_ID";

	public static final String GET_VOYAGE_LIST_For_GALEX = "select VOYAGE_ID as voyageCode from voyage where VESSEL_ID=? and (sector_id='GALEX' or sector_id='CIX' or sector_id='ADHOC (SIN)' or sector_id='CISC' or sector_id='CSC' or sector_id='AES' or sector_id='SGS' or sector_id='ADHOC-SPICT' or sector_id='CUL- ADHOC' or sector_id='EBS' or sector_id='FAS' or sector_id='ADHOC' or sector_id='COSMOS' or sector_id='SMX' or sector_id='FAM' or sector_id='FAD' or sector_id='FMS' or null_or_empty(mktg_flag,'')='SIN-MKTG') order by VOYAGE_ID";

	public static String sGetPort = "select port_sequence||'-'||from_port_id as id ,port_sequence||'-'||from_port_id as text from "
			+ "voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";
	
	public static String sGetUserPort = "select port_sequence||'-'||from_port_id as id ,port_sequence||'-'||from_port_id as text from "
			+ "voyage_port,port_master where from_port_id = port_code and voyage_id = ? ";

	public static String sGetUserSinPort = "select port_sequence||'-'||from_port_id as id ,port_sequence||'-'||from_port_id as text from "
			+ "voyage_port,port_master where from_port_id = port_code and voyage_id = ? ";

	public static String sGetIndianVesselList = " select vessel_Code as vesselCode ,vessel_Code||'-'||vessel_Name as vesselName from vessel_master where vessel_code in (select vessel_id from voyage where voyage_id in (select voyage_id from voyage_port where from_port_id ";


	/*
	 * public final static String sgetSlotAc =
	 * " SELECT DISTINCT SLOT_NAME as slotAc FROM VIEW_LOADING_SUMMARY  WHERE bl_no NOT IN (SELECT bl_no FROM singleinvoice_bl_dtl UNION SELECT bl_no FROM general_invoice_bl)  and bl_no  not in( select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Not to be Invoiced%' "
	 * +
	 * "  union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Dead Freight%' "
	 * +
	 * " union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'JV Loading%' "
	 * +
	 * " union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'T/S Loading%' "
	 * +
	 * " union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Swap Loading%' ) "
	 * ;
	 */

	/*
	 * public final static String sgetPendingData =
	 * " SELECT  loading_Id loadingId,bl_no blno,VESSEL_NAME vessel, voyage_id voyageId,SECTOR_ID as sectorName, pol, F_pod pod,coalesce(POT,'-') pot,get_company(mlo) as mlo, SLOT_name slotCode, "
	 * +
	 * " to_Char(SAILING_DT,'dd/MM/yyyy') sailingDt,m20,m40,m45,d20,d40,d45,r20,r40,OOG20,OOG40,ri20,ri40,total20 ,TOTAL40, "
	 * +
	 * " NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, OOG_SLOT_LOSS oogSlotLoss,COALESCE(REMARKS,'-') remarks "
	 * +
	 * " ,COALESCE(SHIPMENT,'-') shipment ,check_BL_EXIST(bl_no,mlo)  quoteStatus,SUB_SLOT_NAME as subSlot "
	 * +
	 * " FROM VIEW_LOADING_SUMMARY   WHERE   bl_no NOT IN (SELECT bl_no FROM singleinvoice_bl_dtl UNION  SELECT bl_no FROM general_invoice_bl) "
	 * +
	 * " and bl_no  not in( select bc.bl_no from revenue_completion_close bc  "
	 * +
	 * "  where bc.revenve_close   like 'Not to be Invoiced%' or  bc.revenve_close like 'Dead Freight%'  or  bc.revenve_close   like 'JV Loading%'  or   "
	 * +
	 * "  bc.revenve_close   like 'T/S Loading%'  or  bc.revenve_close   like 'Swap Loading%'   ) "
	 * ;
	 */

	public final static String sgetSlotAc = " SELECT DISTINCT SLOT_NAME as slotAc FROM VIEW_LOADING_SUMMARY  WHERE bl_no is not null ";

	public final static String sgetPendingData = " SELECT  false as checkbox,'test' as department,loading_Id loadingId,bl_no blno,VESSEL_NAME vessel, voyage_id voyageId,SECTOR_ID as sectorName, pol, F_pod pod,coalesce(POT,'-') pot,get_company(mlo) as mlo, SLOT_name slotCode, "
			+ " to_Char(SAILING_DT,'dd/MM/yyyy') sailingDt,m20,m40,m45,d20,d40,d45,r20,r40,OOG20,OOG40,ri20,ri40,total20 ,TOTAL40, "
			+ " NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, OOG_SLOT_LOSS oogSlotLoss,COALESCE(REMARKS,'-') remarks "
			+ " ,COALESCE(SHIPMENT,'-') shipment ,  quoteStatus,SUB_SLOT_NAME as subSlot,wo_no as woNo FROM VIEW_LOADING_SUMMARY   WHERE   bl_no  is not null  ";

	public final static String sgetPendingDataForSearch = "SELECT  false as checkbox,'' as department,PBL.LOADING_ID loadingId, "
			+ "PBL.BL_NO blno,PBL.vessel vessel, PBL.VOYAGE_ID voyageId,PBL.sector_id as sectorName, PBL.pol, "
			+ "PBL.FPOD pod,coalesce(PBL.POT,'-') pot, "
			+ "PBL.customer mlo, get_slot_code(PBL.slot) as slotCode,  to_Char(PBL.SAILING_DT,'dd/MM/yyyy') sailingDt, "
			+ "PBL.M20,PBL.M40,PBL.M45,PBL.D20,PBL.D40	,PBL.D45, "
			+ "PBL.R20,PBL.R40,PBL.OOG20,PBL.OOG40,PBL.RI20,PBL.RI40, "
			+ "TWNTYS as total20,FORTYS as TOTAL40,PBL.no_of_teus teus, "
			+ "PBL.MH40,PBL.DH40,PBL.RH40,PBL.DI20,PBL.DI40,PBL.MI20,PBL.MI40, PBL.OOG_SLOT_LOSS oogSlotLoss,COALESCE(PBL.REMARKS,'-') remarks  , "
			+ "COALESCE(fls_shipment_terms,'-') shipment , coalesce(QUOTATION_NO,'') quoteStatus, "
			+ "PBL.sub_slot as subSlot "
			+ "from VW_PBL_iso() PBL "
			+ "inner join (select loading_id,invoice_to,mlo from loading_summary) loading_summary on PBL.loading_id =loading_summary.loading_id     where   approved_dt ::date <= now()::date-1";

	public final static String sgetPendingDataForSearch_NEW = "SELECT  false as checkbox,coalesce((select department from pending_bl where BL_NO =PBL.BL_NO and system_department is not null order by created_on desc limit 1),'') as systemDepartment,'' as department,PBL.LOADING_ID loadingId, "
			+ "PBL.BL_NO blno,PBL.vessel vessel, PBL.VOYAGE_ID voyageId,PBL.sector_id as sectorName, PBL.pol, "
			+ "PBL.FPOD pod,coalesce(PBL.POT,'-') pot, "
			+ "PBL.customer mlo, get_slot_code(PBL.slot) as slotCode,  to_Char(PBL.SAILING_DT,'dd/MM/yyyy') sailingDt, "
			+ "PBL.M20,PBL.M40,PBL.M45,PBL.D20,PBL.D40	,PBL.D45, "
			+ "PBL.R20,PBL.R40,PBL.OOG20,PBL.OOG40,PBL.RI20,PBL.RI40, "
			+ "TWNTYS as total20,FORTYS as TOTAL40,PBL.no_of_teus teus, "
			+ "PBL.MH40,PBL.DH40,PBL.RH40,PBL.DI20,PBL.DI40,PBL.MI20,PBL.MI40, PBL.OOG_SLOT_LOSS oogSlotLoss,COALESCE(PBL.REMARKS,'-') remarks  , "
			+ "COALESCE(fls_shipment_terms,'-') shipment , coalesce(QUOTATION_NO,'') quoteStatus, "
			+ "PBL.sub_slot as subSlot "
			+ "from vw_pbl_iso(?,?,?,?,?) PBL "
			+ "inner join (select loading_id,invoice_to,mlo from loading_summary) loading_summary on PBL.loading_id =loading_summary.loading_id     where   approved_dt ::date <= now()::date-1";

	public final static String sgetPendingDataForPHC = "  SELECT  loading_Id loadingId,bl_no blno,VESSEL_NAME vessel, l.voyage_id voyageId,SECTOR_Name as sectorName, l.pol,l.pod,l.fpod,coalesce(l.POT,'-') pot, "
			+ " get_company(l.mlo) as mlo, get_company(l.SLOT_code) slotCode, to_Char(SAILING_DT,'dd/MM/yyyy') sailingDt,m20,m40,m45,d20,d40,d45,r20,r40,OOG20,OOG40, "
			+ " ri20,ri40, M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20 as total20 ,M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40  AS TOTAL40, "
			+ " NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, OOG_SLOT_LOSS oogSlotLoss,COALESCE(l.SHIPMENT,'-') shipment , "
			+ " get_company(l.SUBSLOT) as subSlot ,case when l.flag :: numeric =0  then 'Normal'   when l.flag :: numeric=1 then 'FIRST LEG'  when l.flag :: numeric =1 then 'SECOND LEG'  "
			+ "   when l.flag :: numeric=1 then 'THIRD LEG'  when l.flag :: numeric=1 then 'FORTH LEG' end   as leg,COALESCE(REMARKS,'-') remarks  "
			+ " FROM LOADING_SUMMARY l inner join bill_of_lading_hdr on loading_id=loading_no  inner join voyage v on l.voyage_id=v.voyage_id  "
			+ " inner join sector_master s on sector_id=sector_code inner join vessel_master on vessel_id =vessel_code "
			+ " WHERE   l.approved_by is not null and bl_no NOT IN (SELECT bl_no   from phc_invoice_bl_dtl union select bl_no from exclusion_bl )  "
			+ "  and bl_no  not in( select bc.bl_no from revenue_completion_close bc  where bc.revenve_close   like 'Not to be Invoiced%' or  "
			+ "   bc.revenve_close like 'Dead Freight%'  or  bc.revenve_close   like 'JV Loading%'  or    "
			+ " bc.revenve_close   like 'T/S Loading%'  or  bc.revenve_close   like 'Swap Loading%'   ) ";

	public final static String UPDATE_PENDING_BL = "insert into pending_bl (bl_no ,loading_id ,vessel ,voyage ,sector ,pol ,fpod ,pod ,customer ,slot ,subslot ,sailing_date ,m20 ,m40 ,m45 ,d20 ,d40 ,d45 ,r20 ,r45 ,oog20 ,oog40 ,ri20 ,ri40 ,total_20 ,total_40 ,total_teus ,mh40 ,dh40 ,rh40 ,di20 ,di40 ,	mi20 ,mi40 ,	oog_slot_loss ,	shipment_terms  ,quotation_status ,system_department,missing_sc,department ,user_remarks,remarks,created_by,created_on ) values (? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,to_date(?,'dd/mm/yyyy') ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,?, ?, ?, ?, ?, ?, ?,now())";

	public final static String check_proforma_invoice = "select pbd.bl_no from bill_of_lading_hdr bolh inner join loading_summary ls on ls.loading_id=bolh.loading_no inner join booking_request_detail brd on brd.book_dtl_id=ls.book_dtl_id inner join proforma_invoice_bl_dtl pbd on pbd.bl_no=ls.book_dtl_id where bolh.bl_no=?";
	
	public final static String check_proforma_invoice_CR = "select count(*) from proforma_invoice_view() where blno=? and allotedreceipt is not null";
	
	
	public final static String countForDepartment = "select count(*) from pending_bl where bl_no = ? and system_department is not null";

	public final static String departmentCheck = "select  department as department,system_department as systemDepartment,created_by  as createdBy,created_on as createdOn,coalesce(user_remarks,'') as userRemarks from pending_bl where bl_no = ? and system_department is not null order by created_on desc limit 1";

	public final static String createdBy = "select  emp_name from employee_master where emp_id =?";
	
	public final static String GET_BLNO = "select bl_no as blno,bl_no as id,bl_no as text from bill_of_lading_hdr";

	public final static String countForProformaRequested = "select count(*) from (select dtl.invoice_no,crd.invoice,h.bl_no from proforma_invoice_request r left join proforma_invoice_bl_dtl dtl on dtl.bl_no = r.book_dtl_id left join loading_summary l on l.book_dtl_id = r.book_dtl_id left join bill_of_lading_hdr h on h.loading_no = l.loading_id left join cb_receipt_invoice_dtl_proforma crd on crd.invoice = dtl.invoice_no) t where bl_no is not null and invoice is null and bl_no=?";

	public final static String countForProformaRequested_InvoicenotGen = "select count(*) from (select dtl.invoice_no,crd.invoice,h.bl_no from proforma_invoice_request r left join proforma_invoice_bl_dtl dtl on dtl.bl_no = r.book_dtl_id left join loading_summary l on l.book_dtl_id = r.book_dtl_id left join bill_of_lading_hdr h on h.loading_no = l.loading_id left join cb_receipt_invoice_dtl_proforma crd on crd.invoice = dtl.invoice_no) t where bl_no is not null and invoice is null and invoice_no is null and bl_no=?";

	public final static String getProformaInvoiceNo = "select invoice_no from proforma_invoice_bl_dtl  where bl_no=?";

	public final static String check_WO_NO_exist = "select wo_no from loading_summary  where loading_id in (select loading_no from bill_of_lading_hdr  where bl_no=?)";

	public final static String GET_BOOKING_ID ="select book_dtl_id from loading_summary  where loading_id in (select loading_no from bill_of_lading_hdr  where bl_no=?)";

	public final static String GET_QUOTATION_FROM_BOOKING_ONEOFF ="select distinct quotation from (select distinct get_quote_by_booking as quotation, ? as booking_id from get_quote_by_booking(?)) s left join booking_request_detail brd on brd.book_dtl_id=s.booking_id left join quotation q on q.quotation_no=s.quotation left join quotation_port_pair qpp on qpp.quotation_no=q.quotation_no where quotation_type='ONEOFF'";

	public final static String GET_QUOTATION_FROM_BOOKING_WO_ONEOFF ="select distinct quotation from (select distinct get_quote_by_booking as quotation from get_quote_by_booking(?)) s left join quotation q on q.quotation_no=s.quotation left join quotation_port_pair qpp on qpp.quotation_no=q.quotation_no where quotation_type!='ONEOFF'";

	public final static String GET_COUNT_QUOTATION_FROM_BOOKING_ONEOFF ="select count (*) from (select distinct get_quote_by_booking as quotation, ? as booking_id from get_quote_by_booking(?)) s left join booking_request_detail brd on brd.book_dtl_id=s.booking_id left join quotation q on q.quotation_no=s.quotation left join quotation_port_pair qpp on qpp.quotation_no=q.quotation_no where quotation_type='ONEOFF'";
	
	public final static String GET_COUNT_QUOTATION_FROM_BOOKING_WO_ONEOFF ="select count(*) from (select distinct quotation from (select distinct get_quote_by_booking as quotation from get_quote_by_booking(?)) s left join quotation q on q.quotation_no=s.quotation where quotation_type!='ONEOFF') x left join quotation_port_pair qpp on qpp.quotation_no=x.quotation where 1=1";

	public final static String get_port_iso_code = " select port_iso_code  from port_master  where port_code=? ";
	public final static String get_count_sailing_date = " select case when (get_sailing_date(voyage_id ,pod,pod_seq) ::date<=now()::date) then 0 else 1 end as count from loading_summary  where  loading_id=? " ; 
	
}
