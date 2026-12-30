package com.feedertech.commercial.bunkerLab.labInvoiceConfirmation;

public class LabInvoiceConfQueryUtil {

	
	public static final String GET_LIST ="select distinct inv_no as inv,liv_code as bunkerCode, type as type,port as port ,to_char(vendor_date,'dd/mm/yyyy') as vendorDate ,"
			+ " bc_number  as bunkerconfNumber,v.vendor_name as vendor ,case when Lab_Invoice_Vendor.vessel like '%-%' then Lab_Invoice_Vendor.vessel else (select concat(vessel_code,'-',vessel_name) "
			+ " from vessel_master where vessel_code=Lab_Invoice_Vendor.vessel limit 1) end as vessel,Lab_Invoice_Vendor.voyage as voyage,Lab_Invoice_Vendor.vendor_fee as vendorFee, "
			+ " po_ref_no as porefNo, case when null_or_empty(po.verify_flag) then 'delete' else 'notdelete' end as verify,vt.currency currencyCode,"
			+ " case when ((select count(*) from PURCHASE_INVOICE_HDR_TEMP  where purchase_no=po.PURCHASE_REF_NO and po.VOYAGE_ID=voyage)>0 and (select modified_dt from PURCHASE_INVOICE_HDR_TEMP" 
			+ " where purchase_no=po.PURCHASE_REF_NO and po.VOYAGE_ID=voyage  order by created_dt desc limit 1) is not null) then concat(VERIFY_REMARKS,' - ',(select to_char(approved_date,'dd/mm/yyyy hh24:mi')"
			+ " from PURCHASE_INVOICE_HDR_TEMP  where purchase_no=po.PURCHASE_REF_NO and po.VOYAGE_ID=voyage order by created_dt desc limit 1)) else VERIFY_REMARKS end as remarksOld,case  when "
			+ " (pin.approved_by is not null and pin.approved_date is not null) then concat('APPROVED BY - ',(select emp_name from employee_master  where  emp_id=pin.approved_by),' on - ',"
			+ " to_char(pin.approved_date,'dd/mm/yyyy hh24:mi')) when (pin.modified_dt is not null and po.approved_by is not null )  then concat('APPROVED BY - ',(select emp_name  from employee_master  where "
			+ " emp_id=po.approved_by),' on - ', to_char(pin.modified_dt,'dd/mm/yyyy hh24:mi')) else VERIFY_REMARKS end as remarks  from Lab_Invoice_Vendor join vendor_tariff vt on vt.vt_code = Lab_Invoice_Vendor.vendor "
			+ " join   vendor_master v on  v.vendor_code=vt.vendor  left join po_labinvoice_supplied po on po.PURCHASE_REF_NO=Lab_Invoice_Vendor.po_ref_no "
			+ " left join purchase_invoice_hdr_temp pin on pin.purchase_no=po.purchase_ref_no  and pin.voyage=po.voyage_id order by  liv_code  desc";
	
	public static final String GENERATE_CODE = "SELECT CASE WHEN MAX(liv_code) IS NULL  THEN 'LIC00001' ELSE rpad(MAX(liv_code),3,'LIC')|| lpad(cast(cast((SUBSTRING(MAX(liv_code),4)) as int)+1  as text),5,'0') END as liv_code FROM Lab_Invoice_Vendor";
	
	public static final String ADD = "insert into Lab_Invoice_Vendor 	(inv_no,liv_code,port,type,bc_number,vessel,voyage,vendor,vendor_fee,vendor_date,remarks,quantity,sfoquantity,sgoquantity,created_by,created_on)   values (?,?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,now())";
	
	public static final String GetName = "SELECT  Bconf.Bun_Ref_No AS bunkerConfirmRefNo, Bquot.Bunker_Quot_Id AS quotationId, TO_CHAR(Bquot.Bunker_Quot_Dt,'DD/MM/YYYY') AS qdate, "
+ "		Bquot.Supplier_Id ,	 Supp.Vendor_Name AS supplierName, Bquot.Request_No AS bunkerRequestNo,vessel_name vesselName,vessel_code as vessel, VOYAGE_ID voyage FROM bunkerconfirm_approve bconf "
+ "			 LEFT JOIN BUNKER_QUOTATION bquot on Bquot.Bunker_Quot_Id = Bconf.Bun_Quo_No "
+ "			 LEFT JOIN VENDOR_MASTER supp on Supp.Vendor_Code = Bquot.Supplier_Id "
+ "			 left join po_bunker_supplied on BUN_REF_NO = PURCHASE_REF_NO "
+ "			 inner join vessel_master on VESSEL_ID =vessel_code where voyage_id not in ('TP_VOYAGE') and vessel_code = ?";
	
	public static final String UPDATE_TENDER_CALENDAR =" update Lab_Invoice_Vendor set inv_no=? ,liv_code = ? ,port = ? ,type=?,vendor_date = to_date(?,'dd/mm/yyyy')  ,bc_number = ?,vessel=?,voyage=?,vendor =? ,vendor_fee =?,remarks=?,quantity=?,sfoquantity=?,sgoquantity=?,modified_by =? ,modified_on= now() where liv_code = ? ";
	
	public static final String GETBCNO = " select  bun_ref_no as id ,bun_ref_no as text from bunkerconfirm_approve where  bun_ref_no not in    (select distinct  liv.bc_number from Lab_Invoice_Vendor liv)  and bun_ref_no not in    (select distinct bun_ref_no from bunkerconfirm_remarks ) and bun_req_no in (select distinct request_id from bunker_request  where vessel_id=?) order by bun_ref_no ";
	
	public static final String FETCH_DETAILS ="select concat(vessel_code , '-' , vessel_name )  as vessel, b.bun_ref_no as requestNo,to_char(purchase_order_dt,'DD/MM/YYYY') as vendorDate,VOYAGE_ID as voyage, "
			+ "			 to_char(supplied_dt,'dd/mm/yyyy') as requiredDate,supplied_port  as port,sum(quantity) as quantity "
			+ "		 	 from bunkerconfirm_approve b  join po_bunker_supplied po on po.purchase_ref_no = b.bun_ref_no "
			+ "			  inner join vessel_master v on v.vessel_code = po.vessel_id join bunker_request_dtl brd on brd.request_id=bun_req_no "
			+ " where bun_ref_no not in    (select distinct bc_number from Lab_Invoice_Vendor )  and bun_ref_no not in    (select distinct bun_ref_no from bunkerconfirm_remarks ) and bun_ref_no=? "
			+ " group by vessel_code,vessel_name,b.bun_ref_no , purchase_order_dt ,VOYAGE_ID  ,   supplied_dt ,supplied_port ";
	
	public static final String GETSURVEYOR = "select v.vendor_code as id, v.vendor_name as text,regexp_split_to_table(port_id,',')  as port from manage_surveyor join vendor_master v on v.vendor_code=manage_surveyor.m_name where port_id=?";
	
	public static final String sGetSupplierList =  " select distinct v.vt_code as id ,concat(vm.vendor_name,' - ', currency) as text from  bunker_manage_vendor bmv join vendor_tariff v on v.vendor=bmv.m_name join vendor_master vm on vm.vendor_code=v.vendor ";
	                                              //"select distinct v.vendor_code as id ,v.vendor_name as text from  surveyor_tariff s join vendor_master v on v.vendor_code=s.surveyor "
	
	public static final String UPDATE_Code = "update Lab_Invoice_Vendor set po_ref_no =? where liv_code=?";
	
	public static final String POGENERATIONTSEQUENCE ="SELECT CASE WHEN MAX(purchase_ref_no) IS NULL  THEN 'LICRT00001' ELSE rpad(MAX(purchase_ref_no),5,'LICRT')||   "
            +" lpad(cast(cast((SUBSTRING(MAX(purchase_ref_no),6)) as int)+1  as text),4,'0') END as purchase_ref_no FROM po_labinvoice_supplied where purchase_ref_no like 'LICRT%'";
	
	public static final String genPOSupplierId = /*"(SELECT CASE WHEN MAX(PO_SUPPLIER_CODE) IS NULL THEN 'S00001' ELSE rpad(to_char(rPAD('S',1)),1)||lpad(to_char(MAX(TO_NUMBER(SUBSTR"
			+ " (PO_SUPPLIER_CODE,2))+1)),5,'0') END FROM po_bunker_supplied_dtl)";*/
			
			"  SELECT CASE WHEN MAX(PO_SUPPLIER_CODE) IS NULL THEN 'S00001'  ELSE rpad(MAX(PO_SUPPLIER_CODE),'3','S')||  lpad(cast(cast((SUBSTRING(MAX(PO_SUPPLIER_CODE),3)) as int)+1 as text),3,'0') END AS PO_SUPPLIER_CODE   FROM po_bunker_supplied_dtl ";
	
	public static final String insertVoyageVesselQuantity = "insert into voyage_vessel_qty (VOUCHER_NO,VOUCHER_DATE,VOYAGE_ID,vessel_id,ESTIMATED_LOCAL,"
			+ " ESTIMATED_USD,CURRENCY,EXCH_RATE,QTY,sub_group,acct_head,sl_no) values(?,now(),?,?,?,?,?,?,?,?,?,?)";
	
	public static final String generatePurchaseOrderId =  " SELECT CASE WHEN MAX(PURCHASE_ORDER_NO) IS NULL  THEN 'PO00001' ELSE rpad(MAX(PURCHASE_ORDER_NO),2,'PO')|| lpad(cast(cast((SUBSTRING(MAX(PURCHASE_ORDER_NO),3)) as int)+1  as text),5,'0') END as PURCHASE_ORDER_NO FROM po_labinvoice_supplied "; 
		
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

	public static final String insertPOBunkerSupplied = "insert into po_labinvoice_supplied(PURCHASE_ORDER_NO,PURCHASE_ORDER_DT,VOYAGE_ID,VESSEL_ID,SUPPLIED_PORT,REQUEST_NO,"
			+ "CREATED_BY,CREATED_DT,SUPPLIER_ID,SUPPLIED_DT,SUPPLY_DATE_TO,CON_RATE,CONTACT_PERSON,TELE_NO,FAX_NO,PURCHASE_REF_NO,COMPANY_CODE,NOMINATED_DATE,purchase_inv_no)"
			+ "values(?,now(),?,?,?,?,?,now(),?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?)";

	public static final String insertJVHdr = "insert into journalvoucher_hdr (journal_no,journal_date,journal_narration,journal_company_code, "
			+ " journal_created_by, journal_created_dt,REF_NO) values(?,now(),?,?,?,now(),?)";
	
	public static final String GET_SURVEY_LIST = "select vessel_id as vessel,voyage_id as voyage,supplied_port as port ,request_no as requestNo, "
			+ "		 v.vendor_name as vendor,bun.bun_req_no ,bun.bun_ref_no as bunkerconfNumber, "
			+ "		 supplied_dt as supplyDate, substring(bun.bun_ref_no,6,3):: int  from po_bunker_supplied po join bunkerconfirm_approve bun on bun.bun_ref_no=po.purchase_ref_no join vendor_master "
			+ "		  v on v.vendor_code=po.supplier_id      where  substring(bun.bun_ref_no,6,3):: int>=270 and bun_ref_no not in (select bun_ref_no from bunkerconfirm_remarks) ";
	
	public static final String INSERT = "insert into bunkerconfirm_remarks values(?,?)";
	
	public static final String GetRequestNo = "	select bun_req_no from bunkerconfirm_approve where bun_ref_no=?";
	
	public static final String GET_VENDOR_FEE = " select vendor_fee :: text as id , vendor_fee :: text as text,currency from vendor_tariff where vt_code= ? and vt_type=? ";
	
	public static final String EDIT = "select vt.currency as currencyCode,inv_no as inv,liv_code as bunkerCode,null_or_empty(quantity,0.0) as quantity,null_or_empty(sfoquantity,0.0) as foquantity,null_or_empty(sgoquantity,0.0) as goquantity, liv.remarks as remarks, port as port ,to_char(vendor_date,'dd/mm/yyyy') as vendorDate ,po.purchase_ref_no as vendorNo, bc_number  as bunkerconfNumber,liv.vendor as vendor ,vessel as vessel,voyage as voyage,liv.vendor_fee as vendorFee ,type as type from Lab_Invoice_Vendor liv left join po_labinvoice_supplied po on po.purchase_ref_no = liv.po_ref_no left join  vendor_tariff vt on vt.vendor=liv.vendor where liv_code=?"  ;
	
	public static final String delete="delete   from Lab_Invoice_Vendor  where liv_code =?";
	
	public static final String getBunkerReqDtl="select voyage_id as voyage,vessel_id as vesselId,port as port   "
		+"	 from bunker_request ,Lab_Invoice_Vendor   "
		+"	where bc_number = request_id  and "
		+"	 request_id = ? ";
	
	public static final String genBunkerConfirmationNo="SELECT CASE WHEN MAX(purchase_ref_no) IS NULL  THEN 'LICR0001' ELSE rpad(MAX(purchase_ref_no),4,'LICR')|| lpad(cast(cast((SUBSTRING(MAX(purchase_ref_no),5)) as int)+1  as text),4,'0') END as purchase_ref_no FROM po_labinvoice_supplied where purchase_ref_no like '%LICR0%'";
	
	public static final String getpurchaseDtl=" select request_id,BUNKER_TYPE_ID, quantity,qty_at_req,grade_req from bunker_request_dtl where request_id=?";
	
	public static final String getSupplierDtl="Select VENDOR_NAME, VENDOR_CODE, VENDOR_ADDRESS, VENDOR_ADDRESS1, VENDOR_CURR_CODE, VENDOR_EXG_RATE, "
			+"	VENDOR_CONTACT_TEL_NUM, VENDOR_CONTACT_FAX_NUM, VENDOR_CONTACT_PERSON from vendor_master where VENDOR_CODE in (select vendor  from vendor_tariff where  vt_code=? ) ";
	
	public static final String deletepo="delete from po_labinvoice_supplied where PURCHASE_REF_NO=?";
	
	public static final String vendorcode="select po_ref_no  from Lab_Invoice_Vendor  where liv_code =?";

	public final static String insertPurchaseInvoiceHdr_DRAFT_BUNKER = "insert into purchase_invoice_hdr_temp (invoice_no,draft_mode,invoice_dt,purchase_no,supplier,due_dt, currency, "
			+ " Exchange_Rate,description,partyinvoice_no,partyinvoice_dt, BC_AMOUNT,"
			+ "TC_AMOUNT,company_code,created_by,created_dt,status,VESSEL,VOYAGE,SECTOR,REF_NO,approve_status) values "
			+ " (?,?,current_date,?,?,to_date(?,'dd/mm/yyyy hh12:mi AM'),?,?,?,?, "
			+ " to_date(?,'dd/mm/yyyy hh12:mi AM'),?,?,?,?,current_date,'NULL',?,?,?,?,?)";
	
	public static final String GET_PURCHASE_INVOICE_DRAFT = "SELECT CASE WHEN MAX(invoice_no) IS NULL  THEN 'DPI001' ELSE rpad(MAX(invoice_no),3,'DPI')|| lpad( MAX(SUBSTRING(invoice_no,4)::integer +1):: text ,5,'0') END as invoice_no FROM purchase_invoice_hdr_temp  where  invoice_no not like '%SIDPI%' ";
	
	public final static String insertPurchaseInvoiceDTL_inTempINS = "insert into purchase_invoice_dtl_temp"
			+ " (PURCHASE_INV_NO, ACT_NAME, SHT_DETAILS, CURRENCY, EXCHANGE_RATE,TC_AMOUNT, "
			+ "BC_AMOUNT, VESSEL, VOYAGE, SUBGROUP_CODE,SUB_ACCOUNT_CODE,PORT,"
			+ "SUPPLIER,COMPANY,REF_NO,sl_no)"
			+ "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static final String GET_ACCT_HEAD = "select acct_head_code  from vendor_master  where  vendor_code  in (select vendor  from vendor_tariff where  vt_code= ? ) ";
	
	public static final String UPDATE_PO = "update po_labinvoice_supplied set  nominated_date = to_date(?,'dd/mm/yyyy') where purchase_ref_no=?";

	public static final String UPDATE_POD_HDR = "update purchase_invoice_hdr_temp set   due_dt = to_date(?,'dd/mm/yyyy hh12:mi AM') , partyinvoice_no = ? , partyinvoice_dt = to_date(?,'dd/mm/yyyy hh12:mi AM') where purchase_no=?";

	public static final String ApproveCheck = "select approve_status from purchase_invoice_hdr_temp left join lab_invoice_vendor liv on liv.PO_REF_NO = purchase_no where liv.PO_REF_NO = ?";

	public static final String deleteInPurchaseOrderDtl = "delete from PURCHASE_INVOICE_DTL_TEMP where purchase_inv_no in (select invoice_no from purchase_invoice_hdr_temp where purchase_no = ?)";

	public static final String deleteInPurchaseOrderHdr = "delete from purchase_invoice_hdr_temp where purchase_no = ?";

	public static String INSERT_FILES="insert into surveyor_files(surveyor_no,file_name,file_path) values(?,?,?)";
	public static String Delete_FILES=" delete from surveyor_files where surveyor_no = ? and file_name= ?  ";
	public static String checkCountofExist = "select count(*) from Lab_Invoice_Vendor where upper(inv_no)=upper(?) and to_char(vendor_date,'DD/MM/YYYY')=? and upper(port)=upper(?) and bc_number=?";
	public static String checkCountofExist1 = "select count(*) from Lab_Invoice_Vendor where upper(inv_no)=upper(?) and to_char(vendor_date,'DD/MM/YYYY')=? and upper(port)=upper(?)";
	
	public static String checkCountofExistUpdate = "select count(*) from Lab_Invoice_Vendor where upper(inv_no)=upper(?) and to_char(vendor_date,'DD/MM/YYYY')=? and upper(port)=upper(?) and bc_number=? and liv_code!=?";
	public static String checkCountofExistUpdate1 = "select count(*) from Lab_Invoice_Vendor where upper(inv_no)=upper(?) and to_char(vendor_date,'DD/MM/YYYY')=? and upper(port)=upper(?) and liv_code!=?";

	public static String checkCountofDraftPurIn="select count(*) from purchase_invoice_hdr_temp  where purchase_no in (select po_ref_no  from Lab_Invoice_Vendor where liv_code=?)";

	public static String getPurDraftInvNo="select invoice_no from purchase_invoice_hdr_temp  where purchase_no in (select po_ref_no from Lab_Invoice_Vendor where liv_code=?)";

	public static String getFileList="select file_name as filename,surveyor_no puchaseInvoiceNo from surveyor_files where  surveyor_no=?";

	public static String getFileListDraftPIN=" select file_name as filename,quotation_no as puchaseInvoiceNo from quotation_files  where  quotation_no in (select invoice_no from purchase_invoice_hdr_temp  where  purchase_no  in (?)) ";

	public static String deleteSurveyorFiles="delete from surveyor_files where surveyor_no in (select liv_code from Lab_Invoice_Vendor where po_ref_no=?)";

	public static String deleteDraftPINFiles="delete from quotation_files  where  quotation_no in (select invoice_no from purchase_invoice_hdr_temp  where  purchase_no  in (?))";

//	public static String deleteInPurchaseOrderDtl= "delete from PURCHASE_INVOICE_DTL_TEMP where purchase_inv_no in (select invoice_no from purchase_invoice_hdr_temp where purchase_no = ?)";
//
//	public static String deleteInPurchaseOrderHdr= "delete from purchase_invoice_hdr_temp where purchase_no = ?";

	public static final String Delete_DratPIN_FILES = "delete from quotation_files where quotation_no = ? and file_name= ?  ";

	public static final String GET_BUNKER_CODE =  "select liv_code from Lab_Invoice_Vendor where po_ref_no=?";

	public static final String checkCurrencyLab = "select count(*) from vendor_tariff vt left join vendor_master vm on  vt.vendor = vm.vendor_code where vt.currency = vm.vendor_curr_code and vm.vendor_code  in (select vendor  from vendor_tariff where  vt_code= ? )";
}
