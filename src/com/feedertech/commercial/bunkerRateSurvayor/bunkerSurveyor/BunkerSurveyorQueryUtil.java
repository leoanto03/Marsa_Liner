package com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor;


public class BunkerSurveyorQueryUtil {

	public static final String GET_LIST ="select distinct inv_no as inv,bunker_surveyor_code as bunkerCode, type as type,port as port ,to_char(surveyor_date,'dd/mm/yyyy') as surveyorDate , "
			+ "bc_number  as bunkerconfNumber,v.vendor_name as surveyor ,case when surveyor.vessel like '%-%' then surveyor.vessel else (select concat(vessel_code,'-',vessel_name) "
			+ "from vessel_master where vessel_code=surveyor.vessel limit 1) end as vessel,surveyor.voyage as voyage,surveyor.surveyor_fee as surveyFee, "
			+ " po_ref_no as porefNo,case when null_or_empty(po.verify_flag) then 'delete' else 'notdelete' end as verify,st.currency currencyCode"
			/*
			 * + ",case when ((select count(*) " +
			 * "from PURCHASE_INVOICE_HDR_TEMP where purchase_no=po.PURCHASE_REF_NO and po.VOYAGE_ID=voyage)>0 and (select approved_date from PURCHASE_INVOICE_HDR_TEMP "
			 * +
			 * "where purchase_no=po.PURCHASE_REF_NO and po.VOYAGE_ID=voyage order by created_dt desc limit 1) is not null) "
			 * +
			 * "then concat(VERIFY_REMARKS,' - ',(select to_char(approved_date,'dd/mm/yyyy hh24:mi') from PURCHASE_INVOICE_HDR_TEMP where purchase_no=po.PURCHASE_REF_NO "
			 * +
			 * "and po.VOYAGE_ID=voyage order by created_dt desc limit 1)) else VERIFY_REMARKS end as remarksOld"
			 */
			+ ",case when (pin.approved_by is not null and pin.approved_date is not null) "
			+ "then concat('APPROVED BY - ',(select emp_name from employee_master  where  emp_id=pin.approved_by),' on - ', to_char(pin.approved_date,'dd/mm/yyyy hh24:mi')) "
			+ "when (pin.created_dt is not null and po.approved_by is not null )  then concat('APPROVED BY - ',(select emp_name from employee_master "
			+ " where  emp_id=po.approved_by),' on - ', to_char(pin.created_dt,'dd/mm/yyyy hh24:mi')) else VERIFY_REMARKS end as remarks "
			+ "from surveyor "
			+ "join surveyor_tariff st on st.surveyor=surveyor.surveyor "
			+ "join   vendor_master v on  v.vendor_code=surveyor.surveyor "
			+ "join po_surveyor_supplied po on po.PURCHASE_REF_NO=surveyor.po_ref_no and surveyor.po_ref_no not in (select bq.bunker_survey_code from bunker_quotation bq where null_or_empty(bq.bunker_survey_code)=false) "
			+ "left join purchase_invoice_hdr_temp pin on pin.purchase_no=po.purchase_ref_no and pin.voyage=po.voyage_id "
			+ " where null_or_empty(po.approved_by) order by  bunker_surveyor_code  desc ";

	public static final String GET_LIST_FROM_BUNKER_RATE ="select distinct inv_no as inv,bunker_surveyor_code as bunkerCode, type as type,port as port ,to_char(surveyor_date,'dd/mm/yyyy') as surveyorDate , "
			+ "bc_number  as bunkerconfNumber,v.vendor_name as surveyor ,case when surveyor.vessel like '%-%' then surveyor.vessel else (select concat(vessel_code,'-',vessel_name) from vessel_master "
			+ "where vessel_code=surveyor.vessel limit 1) end as vessel,surveyor.voyage as voyage,coalesce(surveyor.surveyor_fee,0) as surveyFee, po_ref_no as porefNo,case when null_or_empty(po.verify_flag) "
			+ "then 'delete' else 'notdelete' end as verify,st.currency currencyCode,case when (pin.approved_by is not null and pin.approved_date is not null) "
			+ "then concat('APPROVED BY - ',(select emp_name from employee_master  where  emp_id=pin.approved_by),' on - ', to_char(pin.approved_date,'dd/mm/yyyy hh24:mi')) "
			+ "when (pin.created_dt is not null and po.approved_by is not null )  then concat('APPROVED BY - ',(select emp_name from employee_master  where  emp_id=po.approved_by),' on - ', "
			+ "to_char(pin.created_dt,'dd/mm/yyyy hh24:mi')) else VERIFY_REMARKS end as remarks, null_or_empty(po.PURCHASE_REF_NO) as surveyorPOExist from surveyor left join surveyor_tariff st on st.surveyor=surveyor.surveyor "
			+ "left join vendor_master v on  v.vendor_code=surveyor.surveyor left join po_surveyor_supplied po on po.PURCHASE_REF_NO=surveyor.po_ref_no "
			+ "left join purchase_invoice_hdr_temp pin on pin.purchase_no=po.purchase_ref_no and pin.voyage=po.voyage_id where null_or_empty(po.approved_by) and surveyor.po_ref_no in (select bq.bunker_survey_code "
			+ "from bunker_quotation bq where null_or_empty(bq.bunker_survey_code)=false) order by  bunker_surveyor_code  desc ";
	
	public static final String GENERATE_CODE = "SELECT CASE WHEN MAX(bunker_surveyor_code) IS NULL  THEN 'BS00001' ELSE rpad(MAX(bunker_surveyor_code),2,'BS')|| lpad(cast(cast((SUBSTRING(MAX(bunker_surveyor_code),3)) as int)+1  as text),5,'0') END as bunker_surveyor_code FROM surveyor";
	
	public static final String ADD = "insert into surveyor 	(inv_no,bunker_surveyor_code,port,type,bc_number,vessel,voyage,surveyor,surveyor_fee,surveyor_date,remarks,quantity,sfoquantity,sgoquantity,created_by,created_on)   values (?,?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,now())";
	
	public static final String GetName = "SELECT  Bconf.Bun_Ref_No AS bunkerConfirmRefNo, Bquot.Bunker_Quot_Id AS quotationId, TO_CHAR(Bquot.Bunker_Quot_Dt,'DD/MM/YYYY') AS qdate, "
+ "		Bquot.Supplier_Id ,	 Supp.Vendor_Name AS supplierName, Bquot.Request_No AS bunkerRequestNo,vessel_name vesselName,vessel_code as vessel, VOYAGE_ID voyage FROM bunkerconfirm_approve bconf "
+ "			 LEFT JOIN BUNKER_QUOTATION bquot on Bquot.Bunker_Quot_Id = Bconf.Bun_Quo_No "
+ "			 LEFT JOIN VENDOR_MASTER supp on Supp.Vendor_Code = Bquot.Supplier_Id "
+ "			 left join po_bunker_supplied on BUN_REF_NO = PURCHASE_REF_NO "
+ "			 inner join vessel_master on VESSEL_ID =vessel_code where voyage_id not in ('TP_VOYAGE') and vessel_code = ?";
	
	public static final String UPDATE_TENDER_CALENDAR =" update surveyor set inv_no=? ,bunker_surveyor_code = ? ,port = ? ,type=?,surveyor_date = to_date(?,'dd/mm/yyyy')  ,bc_number = ?,vessel=?,voyage=?,surveyor =? ,surveyor_fee =?,remarks=?,quantity=?,sfoquantity=?,sgoquantity=?,vlsfoquantity=?,lsmgoquantity=?,modified_by =? ,modified_on= now() where bunker_surveyor_code = ? ";
	
	public static final String GETBCNO = "select  bun_ref_no as id ,bun_ref_no as text from bunkerconfirm_approve where  bun_ref_no not in    (select distinct  s.bc_number from surveyor  s join po_surveyor_supplied ps on ps.purchase_ref_no=s.po_ref_no where null_or_empty(po_cancel)=true )  and bun_ref_no not in    (select distinct bun_ref_no from bunkerconfirm_remarks ) and bun_req_no in (select distinct request_id from bunker_request  where voyage_id=?) order by bun_ref_no";
	
	public static final String GETBCNONEW = " with bunkerCount as (select count(*) as countBunker,brd.request_id,ba.bun_ref_no,br.voyage_id from bunker_request_dtl brd inner join bunker_request br on br.request_id=brd.request_id inner join bunkerconfirm_approve ba on ba.bun_req_no=br.request_id where brd.bunker_type_id in ('BT001','BT002','BT010','BT012') and br.voyage_id=? group by brd.request_id,ba.bun_ref_no,br.voyage_id), "
			+ " surveyorCount as (select distinct  count(*) as countSurveyor,s.bc_number,s.voyage from surveyor  s join po_surveyor_supplied ps on ps.purchase_ref_no=s.po_ref_no where s.voyage=? group by s.bc_number,s.voyage) "
			+ " select bunkerconfirm_approve.bun_ref_no as id, bunkerconfirm_approve.bun_ref_no as text " 
			+ " from bunkerconfirm_approve " 
			+ " left join surveyorCount on bc_number=bun_ref_no "
			+ " left join bunkerCount on bunkerCount.bun_ref_no=bunkerconfirm_approve.bun_ref_no where " 
			+ " case when (bunkerCount.countBunker=countSurveyor) then bunkerconfirm_approve.bun_ref_no not in (select distinct  s.bc_number from surveyor  s join po_surveyor_supplied ps on ps.purchase_ref_no=s.po_ref_no where null_or_empty(po_cancel)=true) else true end "
			+ " and bunkerconfirm_approve.bun_ref_no not in (select distinct bun_ref_no from bunkerconfirm_remarks) "
			+ " and bun_req_no in (select distinct request_id from bunker_request  where voyage_id=?) " 
			+ " order by bunkerconfirm_approve.bun_ref_no";
	
	public static final String FETCH_DETAILS ="select concat(vessel_code , '-' , vessel_name )  as vessel, b.bun_ref_no as requestNo,to_char(purchase_order_dt,'DD/MM/YYYY') as surveyorDate,VOYAGE_ID as voyage, "
			+ "			 to_char(supplied_dt,'dd/mm/yyyy') as requiredDate,supplied_port  as port,sum(quantity) as quantity "
			+ "		 	 from bunkerconfirm_approve b  join po_bunker_supplied po on po.purchase_ref_no = b.bun_ref_no "
			+ "			  inner join vessel_master v on v.vessel_code = po.vessel_id join bunker_request_dtl brd on brd.request_id=bun_req_no "
			+ " where bun_ref_no not in    (select distinct bc_number from surveyor )  and bun_ref_no not in    (select distinct bun_ref_no from bunkerconfirm_remarks ) and bun_ref_no=? "
			+ " group by vessel_code,vessel_name,b.bun_ref_no , purchase_order_dt ,VOYAGE_ID  ,   supplied_dt ,supplied_port ";

	public static final String FETCH_DETAILS_NEW =" with bunkerCount as (select count(*) as countBunker,brd.request_id,ba.bun_ref_no,br.voyage_id from bunker_request_dtl brd inner join bunker_request br on br.request_id=brd.request_id inner join bunkerconfirm_approve ba on ba.bun_req_no=br.request_id where brd.bunker_type_id in ('BT001','BT002','BT010','BT012') and ba.bun_ref_no=? group by brd.request_id,ba.bun_ref_no,br.voyage_id), "
			+ " surveyorCount as (select distinct  count(*) as countSurveyor,s.bc_number,s.voyage from surveyor  s join po_surveyor_supplied ps on ps.purchase_ref_no=s.po_ref_no where s.bc_number=? group by s.bc_number,s.voyage) "
			+ " select concat(vessel_code , '-' , vessel_name )  as vessel, b.bun_ref_no as requestNo,to_char(purchase_order_dt,'DD/MM/YYYY') as surveyorDate,po.VOYAGE_ID as voyage, to_char(supplied_dt,'dd/mm/yyyy') as requiredDate,supplied_port  as port,"
			+ " case when (select count(*) from surveyor ins where ins.bc_number=b.bun_ref_no) > 0 then ABS(sum(null_or_empty(pod.quantity_delivered,pod.quantity)) - (select sum(null_or_empty(ins.quantity,0)) from surveyor ins where ins.bc_number=b.bun_ref_no)) else sum(null_or_empty(pod.quantity_delivered,pod.quantity)) end  as quantity "
			+ " from bunkerconfirm_approve b "
			+ " join po_bunker_supplied po on po.purchase_ref_no = b.bun_ref_no "
			+ " join po_bunker_supplied_dtl pod on pod.purchase_order_no = po.purchase_order_no "
			+ " inner join vessel_master v on v.vessel_code = po.vessel_id "
			+ " left join surveyorCount on b.bun_ref_no=bun_ref_no "
			+ " left join bunkerCount on bunkerCount.bun_ref_no=b.bun_ref_no "
			+ " where  case when (bunkerCount.countBunker=countSurveyor) then b.bun_ref_no not in (select distinct bc_number from surveyor) else true end and b.bun_ref_no not in (select distinct bun_ref_no from bunkerconfirm_remarks ) and b.bun_ref_no=? group by vessel_code,vessel_name, b.bun_ref_no, purchase_order_dt, po.VOYAGE_ID, supplied_dt, supplied_port  ";
	

	public static final String FETCH_PO_DETAILS =" select concat(vessel_code , '-' , vessel_name )  as vessel, b.bun_ref_no as requestNo,to_char(purchase_order_dt,'DD/MM/YYYY') as surveyorDate,"
			+ "po.VOYAGE_ID as voyage, to_char(supplied_dt,'dd/mm/yyyy') as requiredDate,supplied_port  as port,"
			+ "case when pod.bunker_type_id='BT001' then (case when quantity_delivered=0 then quantity else quantity_delivered end) else 0 end as foquantity, "
			+ "case when pod.bunker_type_id='BT002' then (case when quantity_delivered=0 then quantity else quantity_delivered end) else 0 end as goquantity, "
			+ "case when pod.bunker_type_id='BT012' then (case when quantity_delivered=0 then quantity else quantity_delivered end) else 0 end as vlsfoquantity, "
			+ "case when pod.bunker_type_id='BT010' then (case when quantity_delivered=0 then quantity else quantity_delivered end) else 0 end as lsmgoquantity "
			+ "from bunkerconfirm_approve b "
			+ "join po_bunker_supplied po on po.purchase_ref_no = b.bun_ref_no "
			+ "join po_bunker_supplied_dtl pod on pod.purchase_order_no = po.purchase_order_no "
			+ "inner join vessel_master v on v.vessel_code = po.vessel_id "
			+ "where  b.bun_ref_no=? "
			+ "group by vessel_code,vessel_name, b.bun_ref_no, purchase_order_dt, po.VOYAGE_ID, supplied_dt, supplied_port  ,pod.bunker_type_id,quantity_delivered, quantity ";
	
	public static final String GETSURVEYOR = "select v.vendor_code as id, v.vendor_name as text,regexp_split_to_table(port_id,',')  as port from manage_surveyor join vendor_master v on v.vendor_code=manage_surveyor.m_name where port_id=?";
	
	public static final String GETSURVEYORLIST = "select distinct v.vendor_code as id ,v.vendor_name as text from  surveyor_tariff s join vendor_master v on v.vendor_code=s.surveyor ";	//public static final String GET_SURVEYOR_LIST = null;
	
	public static final String UPDATE_Code = "update surveyor set po_ref_no =? where bunker_surveyor_code=?";
	
	public static final String POGENERATIONTSEQUENCE = "SELECT CASE WHEN MAX(purchase_ref_no) IS NULL  THEN 'SCRT0001' ELSE rpad(MAX(purchase_ref_no),4,'SCRT')||   "
                                       +" lpad(cast(cast((SUBSTRING(MAX(purchase_ref_no),5)) as int)+1  as text),4,'0') END as purchase_ref_no FROM po_surveyor_supplied where purchase_ref_no like 'SCRT%'";
	
	public static final String genPOSupplierId = /*"(SELECT CASE WHEN MAX(PO_SUPPLIER_CODE) IS NULL THEN 'S00001' ELSE rpad(to_char(rPAD('S',1)),1)||lpad(to_char(MAX(TO_NUMBER(SUBSTR"
			+ " (PO_SUPPLIER_CODE,2))+1)),5,'0') END FROM po_bunker_supplied_dtl)";*/
			
			"  SELECT CASE WHEN MAX(PO_SUPPLIER_CODE) IS NULL THEN 'S00001'  ELSE rpad(MAX(PO_SUPPLIER_CODE),'3','S')||  lpad(cast(cast((SUBSTRING(MAX(PO_SUPPLIER_CODE),3)) as int)+1 as text),3,'0') END AS PO_SUPPLIER_CODE   FROM po_bunker_supplied_dtl ";
	
	public static final String insertVoyageVesselQuantity = "insert into voyage_vessel_qty (VOUCHER_NO,VOUCHER_DATE,VOYAGE_ID,vessel_id,ESTIMATED_LOCAL,"
			+ " ESTIMATED_USD,CURRENCY,EXCH_RATE,QTY,sub_group,acct_head,sl_no) values(?,now(),?,?,?,?,?,?,?,?,?,?)";
	
	public static final String generatePurchaseOrderId = /*"SELECT CASE WHEN MAX(PURCHASE_ORDER_NO) IS NULL THEN 'P00001' ELSE "
			+ "rpad(to_char(rPAD('P',1)),1)||lpad(to_char(MAX(TO_NUMBER(SUBSTR (PURCHASE_ORDER_NO,2))+1)),5,'0') END FROM po_bunker_supplied";*/
		//	"  SELECT CASE WHEN MAX(PURCHASE_ORDER_NO) IS NULL THEN 'P00001'  ELSE rpad(MAX(PURCHASE_ORDER_NO),'3','P')||  lpad(cast(cast((SUBSTRING(MAX(PURCHASE_ORDER_NO),3)) as int)+1 as text),3,'0') END AS PURCHASE_ORDER_NO   FROM po_bunker_supplied ";
			"SELECT CASE WHEN MAX(PURCHASE_ORDER_NO) IS NULL  THEN 'PO00001' ELSE rpad(MAX(PURCHASE_ORDER_NO),2,'PO')|| lpad(cast(cast((SUBSTRING(MAX(PURCHASE_ORDER_NO),3)) as int)+1  as text),5,'0') END as PURCHASE_ORDER_NO FROM po_surveyor_supplied"; 
		
	public static final String getVoyageFlag =" with a as "+
			 " ( "+
			 " select voyage_id as voyage ,third_party from voyage union select 'TP_VOYAGE' as voyage ,'T' as third_party union select 'ADHOC' as voyage ,'T' as third_party  "+
			 " union select 'REPOSITION' as voyage , 'T' as third_party  union select 'OWN_VOYAGE' as voyage , 'OWN_VOYAGE' as third_party  "+
			 " ) select third_party from a where voyage in (select voyage_id from bunker_request where request_id=?) ";
	
	public static final String insertpoBunkerDtl = "insert into po_bunker_supplied_dtl(PURCHASE_ORDER_NO,BUNKER_TYPE_ID, QUANTITY,AMOUNT_LOCAL,AMOUNT_USD,GRADE,PO_SUPPLIER_CODE) "
			+ "values (?,?,?,?,?,?,?) ";

	public static final String insertJVDtl = "insert into journalvoucher_dtl (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,"
			+ "JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT,JOURNAL_CREDIT, JOURNAL_NARRATION ,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,"
			+ "JOURNAL_VESSEL ,JOURNAL_SECTOR ,SUB_GROUP_CODE,SUB_ACCOUNT_CODE,journal_debitusd,journal_creditusd, sl_no,COMPANY) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String insertPOBunkerSupplied = "insert into po_surveyor_supplied(PURCHASE_ORDER_NO,PURCHASE_ORDER_DT,VOYAGE_ID,VESSEL_ID,SUPPLIED_PORT,REQUEST_NO,"
			+ "CREATED_BY,CREATED_DT,SUPPLIER_ID,SUPPLIED_DT,SUPPLY_DATE_TO,CON_RATE,CONTACT_PERSON,TELE_NO,FAX_NO,PURCHASE_REF_NO,COMPANY_CODE,NOMINATED_DATE,purchase_inv_no)"
			+ "values(?,now(),?,?,?,?,?,now(),?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?)";

	public static final String insertJVHdr = "insert into journalvoucher_hdr (journal_no,journal_date,journal_narration,journal_company_code, "
			+ " journal_created_by, journal_created_dt,REF_NO) values(?,now(),?,?,?,now(),?)";
	
	public static final String GET_SURVEY_LIST = "select vessel_id as vessel,voyage_id as voyage,supplied_port as port ,request_no as requestNo, "
			+ "		 v.vendor_name as surveyor,bun.bun_req_no ,bun.bun_ref_no as bunkerconfNumber, "
			+ "		 supplied_dt as supplyDate, substring(bun.bun_ref_no,6,3):: int  from po_bunker_supplied po join bunkerconfirm_approve bun on bun.bun_ref_no=po.purchase_ref_no join vendor_master "
			+ "		  v on v.vendor_code=po.supplier_id      where  substring(bun.bun_ref_no,6,3):: int>=270 and bun_ref_no not in (select bun_ref_no from bunkerconfirm_remarks) ";
	
	public static final String INSERT = "insert into bunkerconfirm_remarks values(?,?)";
	
	public static final String GetRequestNo = "	select bun_req_no from bunkerconfirm_approve where bun_ref_no=?";
	
	public static final String GET_SURVEYOR_FEE = "select surveyor_fee :: text as id , surveyor_fee :: text as text,currency from surveyor_tariff where surveyor=? and surveyor_type=?";
	
	public static final String EDIT = "select inv_no as inv,bunker_surveyor_code as bunkerCode,null_or_empty(quantity,0.0) as quantity,null_or_empty(sfoquantity,0.0) as foquantity,null_or_empty(sgoquantity,0.0) as goquantity,po.purchase_ref_no as surveyNo, surveyor.remarks as remarks, port as port ,to_char(surveyor_date,'dd/mm/yyyy') as surveyorDate , bc_number  as bunkerconfNumber,surveyor as surveyor ,vessel as vessel,voyage as voyage,surveyor_fee as surveyFee ,type as type,vm.vendor_name as surveyorName from surveyor  "
                                +  " join po_surveyor_supplied po on  po.purchase_ref_no=surveyor.po_ref_no left join vendor_master vm on vm.vendor_code = surveyor.surveyor where bunker_surveyor_code=?"  ;

	public static final String EDIT_RATE_REQ = "select inv_no as inv,bunker_surveyor_code as bunkerCode,null_or_empty(quantity,0.0) as quantity,null_or_empty(sfoquantity,0.0) as foquantity,"
			+ "null_or_empty(sgoquantity,0.0) as goquantity, null_or_empty(vlsfoquantity,0.0) as vlsfoquantity,null_or_empty(lsmgoquantity ,0.0) as lsmgoquantity, po_ref_no as surveyNo, "
			+ "surveyor.remarks as remarks, port as port ,to_char(surveyor_date,'dd/mm/yyyy') as surveyorDate , "
			+ "bc_number  as bunkerconfNumber,surveyor as surveyor ,vessel as vessel,voyage as voyage,null_or_empty(surveyor_fee,0.0) as surveyFee ,type as type,vm.vendor_name as surveyorName "
			+ "from surveyor  "
			+ "left join vendor_master vm on vm.vendor_code = surveyor.surveyor where bunker_surveyor_code=?"  ;
	
	public static final String delete="delete   from surveyor  where bunker_surveyor_code =?";
	
	public static final String getBunkerReqDtl="select voyage_id as voyage,vessel_id as vesselId,port as port   "
		+"	 from bunker_request ,surveyor   "
		+"	where bc_number = request_id  and "
		+"	 request_id = ? ";
	
	public static final String genBunkerConfirmationNo="SELECT CASE WHEN MAX(purchase_ref_no) IS NULL  THEN 'SCR0001' ELSE rpad(MAX(purchase_ref_no),3,'SCR')|| lpad(cast(cast((SUBSTRING(MAX(purchase_ref_no),4)) as int)+1  as text),4,'0') END as purchase_ref_no FROM po_surveyor_supplied where purchase_ref_no like '%SCR%' and purchase_ref_no not like '%SCRT%' ";
	
	public static final String getpurchaseDtl=" select request_id,BUNKER_TYPE_ID, quantity,qty_at_req,grade_req from bunker_request_dtl where request_id=?";
	
	public static final String getSupplierDtl="Select VENDOR_NAME, VENDOR_CODE, VENDOR_ADDRESS, VENDOR_ADDRESS1, VENDOR_CURR_CODE, VENDOR_EXG_RATE, "
		+"	VENDOR_CONTACT_TEL_NUM, VENDOR_CONTACT_FAX_NUM, VENDOR_CONTACT_PERSON from vendor_master where VENDOR_CODE  =?";
	
	public static final String deletepo="delete from po_surveyor_supplied where PURCHASE_REF_NO=?";
	
	public static final String surveycode="select po_ref_no  from surveyor  where bunker_surveyor_code =?";

	public final static String insertPurchaseInvoiceHdr_DRAFT_BUNKER = "insert into purchase_invoice_hdr_temp (invoice_no,draft_mode,invoice_dt,purchase_no,supplier,due_dt, currency, "
			+ " Exchange_Rate,description,partyinvoice_no,partyinvoice_dt, BC_AMOUNT,"
			+ "TC_AMOUNT,company_code,created_by,created_dt,status,VESSEL,VOYAGE,SECTOR,REF_NO,approve_status,main_account_code,sub_group_code) values "
			+ " (?,?,current_date,?,?,to_date(?,'dd/mm/yyyy hh12:mi AM'),?,?,?,?, "
			+ " to_date(?,'dd/mm/yyyy hh12:mi AM'),?,?,?,?,current_date,'NULL',?,?,?,?,?,?,?)";
	public static final String GET_PURCHASE_INVOICE_DRAFT = "SELECT CASE WHEN MAX(invoice_no) IS NULL  THEN 'DPI001' ELSE rpad(MAX(invoice_no),3,'DPI')|| lpad( MAX(SUBSTRING(invoice_no,4)::integer +1):: text ,5,'0') END as invoice_no FROM purchase_invoice_hdr_temp  where  invoice_no not like '%SIDPI%' ";
	
	public final static String insertPurchaseInvoiceDTL_inTempINS = "insert into purchase_invoice_dtl_temp"
			+ " (PURCHASE_INV_NO, ACT_NAME, SHT_DETAILS, CURRENCY, EXCHANGE_RATE,TC_AMOUNT, "
			+ "BC_AMOUNT, VESSEL, VOYAGE, SUBGROUP_CODE,SUB_ACCOUNT_CODE,PORT,"
			+ "SUPPLIER,COMPANY,REF_NO,sl_no)"
			+ "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static final String GET_ACCT_HEAD = "select acct_head_code  from vendor_master  where  vendor_code=?";
	
	public static final String UPDATE_PO = "update po_surveyor_supplied set  purchase_inv_no=?, nominated_date = to_date(?,'dd/mm/yyyy') where purchase_ref_no=?";

	public static final String UPDATE_PO_FROM_RATEREQ = "update po_surveyor_supplied set supplier_id=?, purchase_inv_no=?, nominated_date = to_date(?,'dd/mm/yyyy') where purchase_ref_no=?";

	public static final String ApproveCheckCount = "select count(*) from purchase_invoice_hdr_temp left join surveyor s on s.PO_REF_NO = purchase_no where s.PO_REF_NO = ? and approve_status='Y' ";

	public static final String ApproveCheck = "select approve_status from purchase_invoice_hdr_temp left join surveyor s on s.PO_REF_NO = purchase_no where s.PO_REF_NO = ?";

	public static final String deleteInPurchaseOrderHdr = "delete from purchase_invoice_hdr_temp where purchase_no = ?";

	public static final String deleteInPurchaseOrderDtl = "delete from PURCHASE_INVOICE_DTL_TEMP where purchase_inv_no in (select invoice_no from purchase_invoice_hdr_temp where purchase_no = ?)";

	//public static final String UPDATE_POD_HDR = "update purchase_invoice_hdr_temp set   due_dt = to_date(?,'dd/mm/yyyy hh12:mi AM') , partyinvoice_no = ? , partyinvoice_dt = to_date(?,'dd/mm/yyyy hh12:mi AM') where purchase_no=?";	

	public static final String GET_BUNKER_CODE = " select bunker_surveyor_code from surveyor where po_ref_no=? ";

	public static final String Delete_DratPIN_FILES =" delete from surveyor_files where surveyor_no = ? and file_name= ?  ";

	public static final String checkCurrency = "select count(*) from surveyor_tariff st left join vendor_master vm on  st.surveyor = vm.vendor_code where st.currency = vm.vendor_curr_code and vm.vendor_code = ?";
	
	public static String INSERT_FILES="insert into surveyor_files(surveyor_no,file_name,file_path) values(?,?,?)";
	public static String Delete_FILES=" delete from surveyor_files where surveyor_no = ? and file_name= ?  ";
	public static String checkCountofExist = "select count(*) from surveyor where upper(inv_no)=upper(?) and to_char(surveyor_date,'DD/MM/YYYY')=? and upper(port)=upper(?) and bc_number=?";
	public static String checkCountofExist1 = "select count(*) from surveyor where upper(inv_no)=upper(?) and to_char(surveyor_date,'DD/MM/YYYY')=? and upper(port)=upper(?)";
	
	public static String checkCountofExistUpdate = "select count(*) from surveyor where upper(inv_no)=upper(?) and to_char(surveyor_date,'DD/MM/YYYY')=? and upper(port)=upper(?) and bc_number=? and bunker_surveyor_code!=?";
	public static String checkCountofExistUpdate1 = "select count(*) from surveyor where upper(inv_no)=upper(?) and to_char(surveyor_date,'DD/MM/YYYY')=? and upper(port)=upper(?) and bunker_surveyor_code!=?";

	public static String checkCountofPOSurveyRateReq =" select count(*) from po_surveyor_supplied  where purchase_ref_no=? ";

	public static String checkCountofDraftPurIn =" select count(*) from purchase_invoice_hdr_temp  where purchase_no in (select po_ref_no  from surveyor where bunker_surveyor_code=?) ";

	public static String getPurDraftInvNo = " select invoice_no from purchase_invoice_hdr_temp  where purchase_no in (select po_ref_no  from surveyor where bunker_surveyor_code=?) ";

	public static String getFileList =" select file_name as filename,surveyor_no puchaseInvoiceNo from surveyor_files where  surveyor_no=? ";

	public static String getFileListDraftPIN="  select file_name as filename,surveyor_no as  puchaseInvoiceNo "
			+ " from surveyor_files  where  surveyor_no in (select invoice_no from purchase_invoice_hdr_temp  where  purchase_no  in (?)) ";

	public static String deleteSurveyorFiles= " delete from surveyor_files where surveyor_no in (select bunker_surveyor_code from surveyor where po_ref_no=?) ";

	public static String deleteDraftPINFiles= " delete from surveyor_files  where  surveyor_no in (select invoice_no from purchase_invoice_hdr_temp  where  purchase_no  in (?)) ";
	
	public static final String sGetCargoArrivalVoyageList = " select * from (SELECT  voyage_id AS id,  voyage_id AS text, vm.vessel_name as vesselname FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and vessel_id=?  AND voyage_id is not null "
			+ " union "
			+ " select pbs.voyage_id AS id,  pbs.voyage_id AS text, vm.vessel_name as vesselname from po_bunker_supplied pbs left join vessel_master vm on vm.vessel_code=pbs.vessel_id where pbs.vessel_id=?  AND pbs.voyage_id is not null ) x ORDER BY text ";
	

	public static final String GET_BUNKERCONF_SUPPLY_DETAILS_FOR_MAIL = " SELECT  s.bc_number AS bunkerCode, Bquot.Bunker_Quot_Id AS quotationId, TO_CHAR(Bquot.Bunker_Quot_Dt,'DD/MM/YYYY') AS qdate, vess.vessel_code as vessel, "
			+ "Vess.Vessel_Name as vesselName, to_char(bquot.supply_dt ::date,'DD/MM/YYYY') as supplyDate, to_char(bquot.supply_date_to ::date,'DD/MM/YYYY') as supplyToDate,coalesce(Supp.Vendor_Name,supp.vendor_name) AS supplierName, "
			+ "supp.vendor_contact_person vendorContPerson, supp.vendor_email as vendorEmail, Bquot.Request_No AS bunkerRequestNo, concat(ports.PORT_DESC,' - ',upper(cm.country_name)) port , s.type, "
			+ "concat(case when sfoquantity>0 then concat('FO Quantity - ', sfoquantity,'\n\n') else '' end, case when sgoquantity>0 then concat('GO Quantity - ', sgoquantity,'\n\n') else '' end, "
			+ "case when vlsfoquantity>0 then concat('VLSFO Quantity - ', vlsfoquantity,'\n\n') else '' end, case when lsmgoquantity>0 then concat('LSMGO Quantity - ', lsmgoquantity,'\n\n') else '' end)  as qty   "
			+ "FROM surveyor s "
			+ "LEFT JOIN BUNKER_QUOTATION bquot on Bquot.bunker_survey_code  = s.po_ref_no "
			+ "LEFT JOIN VENDOR_MASTER supp on Supp.Vendor_Code = Bquot.Supplier_Id "
			+ "LEFT JOIN VESSEL_MASTER vess on Vess.Vessel_Code=s.vessel "
			+ "LEFT JOIN port_master ports on ports.port_code = s.port "
			+ "LEFT JOIN country_master cm on cm.country_id = ports.country_id "
			+ "INNER JOIN COMPANY_MASTER comp on comp.company_code = bquot.company_wise "
			+ "where s.po_ref_no=?";

	public static final String UPDATE_BUNKER_QUOTE = " update bunker_quotation set bunker_survey_code=null where bunker_survey_code in (select s.po_ref_no from surveyor s where s.bunker_surveyor_code=?) ";


	public static final String SURVEY_GENERATIONT_SEQ = " SELECT CASE WHEN MAX(po_ref_no) IS NULL  THEN 'SCRT0001' ELSE rpad(MAX(po_ref_no),4,'SCRT')||   "
                                       +" lpad(cast(cast((SUBSTRING(MAX(po_ref_no),5)) as int)+1  as text),4,'0') END as po_ref_no FROM surveyor where po_ref_no like 'SCRT%'";
	
	public static final String gen_Survey_ConfirmationNo=" SELECT CASE WHEN MAX(po_ref_no) IS NULL  THEN 'SCR0001' ELSE rpad(MAX(po_ref_no),3,'SCR')|| lpad(cast(cast((SUBSTRING(MAX(po_ref_no),4)) as int)+1  as text),4,'0') END as po_ref_no FROM surveyor where po_ref_no like '%SCR%' and po_ref_no not like '%SCRT%'  ";

	public static final String CHECK_VOYAGE_PORT = " select count(*) from voyage_port vp where vp.voyage_id =? and from_port_id=? ";

	public static final String GET_VOYAGE_PORT = " select vp.port_sequence from voyage_port vp where vp.voyage_id =? and from_port_id=? and is_next_voyage='N' order by vp.port_sequence asc limit 1 ";

	public static final String GET_VOYAGE_FIRST_PORT = " select vp.from_port_id from voyage_port vp where vp.voyage_id =? order by vp.port_sequence asc limit 1 ";

	
}
