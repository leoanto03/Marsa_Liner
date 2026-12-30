package com.feedertech.commercial.purchaseOrder;

public class PurchaseOrderQueryUtil {

	//@formatter:off
//	public final static String getPurchaseOrderList = "SELECT a.PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, "
//			+ " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName , "
//			+ " (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, VOYAGE_ID AS voyage, "
//			+ " SUPPLIED_PORT AS port, FO_QTY AS foQty, GO_QTY AS goQty, FO_PRICE AS foPrice, GO_PRICE AS goPrice, FO_QTY * FO_PRICE AS foValue , "
//			+ " GO_QTY * GO_PRICE AS goValue , ROUND( (FO_QTY * FO_PRICE) + (GO_QTY * GO_PRICE),2) AS totalBunkerValue FROM po_bunker_supplied a "
//			+ " JOIN (SELECT PURCHASE_ORDER_NO, ( CASE WHEN BUNKER_TYPE_ID ='BT001' THEN quantity ELSE 0 END ) AS FO_QTY, "
//			+ " ( CASE WHEN BUNKER_TYPE_ID ='BT002' THEN quantity ELSE 0 END ) AS GO_QTY, "
//			+ " ( CASE WHEN BUNKER_TYPE_ID ='BT001' THEN AMOUNT_LOCAL  ELSE 0 END ) AS FO_PRICE, "
//			+ " ( CASE WHEN BUNKER_TYPE_ID ='BT002' THEN AMOUNT_LOCAL ELSE 0 END ) AS GO_PRICE "
//			+ " FROM po_bunker_supplied_dtl ) b ON a.PURCHASE_ORDER_NO=b.PURCHASE_ORDER_NO";
	
//	public final static String getPurchaseOrderList = "SELECT a.PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, REQUEST_NO as requestNo, "
//			+ " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, "
//			+ " (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, VOYAGE_ID AS voyage, CONTACT_PERSON as contactPerson, "
//			+ " (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, remarks as remarks, "
//			+ " SUPPLIED_PORT AS port, FO_QTY AS foQty, GO_QTY AS goQty, FO_PRICE AS foPrice, GO_PRICE AS goPrice, ROUND( FO_QTY * FO_PRICE,2) foValue , "
//			+ " ROUND( GO_QTY * GO_PRICE,2) AS goValue , ROUND( (FO_QTY) + (GO_QTY),2) AS totalBunkerQty, ROUND( (FO_QTY * FO_PRICE) + (GO_QTY * GO_PRICE),2) AS totalBunkerValue FROM po_bunker_supplied a "
//			+ " JOIN (select PURCHASE_ORDER_NO,sum(FO_QTY) FO_QTY,sum(GO_QTY) GO_QTY,sum(FO_PRICE) FO_PRICE,sum(GO_PRICE) GO_PRICE from( "
//			+ " SELECT PURCHASE_ORDER_NO, ( CASE WHEN BUNKER_TYPE_ID ='BT001' THEN quantity ELSE 0 END ) AS FO_QTY, "
//			+ " ( CASE WHEN BUNKER_TYPE_ID ='BT002' THEN quantity ELSE 0 END ) AS GO_QTY, "
//			+ " ( CASE WHEN BUNKER_TYPE_ID ='BT001' THEN AMOUNT_LOCAL  ELSE 0 END ) AS FO_PRICE, "
//			+ " ( CASE WHEN BUNKER_TYPE_ID ='BT002' THEN AMOUNT_LOCAL ELSE 0 END ) AS GO_PRICE "
//			+ " FROM po_bunker_supplied_dtl ) group by PURCHASE_ORDER_NO) b ON a.PURCHASE_ORDER_NO=b.PURCHASE_ORDER_NO";
	
	
	
	public final static String getPurchaseOrderList = "SELECT PURCHASE_ORDER_NO as purchaseOrderNo,sum(bqd.quantity) as initial,PURCHASE_REF_NO AS bunkerConf,pbs.PHYSICAL_SUPPLIER as phySupplier, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, REQUEST_NO as requestNo, "
			+ " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, bca.BUN_QUO_NO as bunkerQuotId, "
			+ " (SELECT coalesce(vessel_email_id,'') FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vesselemailID, (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, VESSEL_ID as vesselId, VOYAGE_ID AS voyage,  (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, remarks as remarks, VERIFY_REMARKS as verifyRemarks, VERIFY_FLAG as verifyFlag, "
			+ " (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, "
			+ " SUPPLIED_PORT AS port,case when (select count(*) from voyagecompletionDate where (status ='A' or status='PA')"
            + "	and completion_date is not null and pbs.VOYAGE_ID=voyage_id) >0 and purchase_inv_no is not null and purchase_inv_no<>'' then '' else '' end eStatus,(select STRING_AGG (bt.bunker_description, ', ') from po_bunker_supplied_dtl pod left join bunker_type bt on bt.bunker_id=pod.bunker_type_id where purchase_order_no=pbs.purchase_order_no) bunkerType,(select concat (emp_id ,' - ',emp_name) from employee_master  where   emp_id =pbs.approved_by) as verified_by,(select coalesce(sum(QUANTITY),0) from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no) as quantity,(select coalesce(sum(quantity_delivered),0) from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no) as quantityDelivered,(select coalesce(sum(AMOUNT_USD),0) from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no ) as amount,(select coalesce(sum(RATE_LOCAL_CUR ):: DECIMAL(9,4),'0') from bunker_quotation_dtl WHERE BUNKER_TYPE_ID in (select distinct bunker_type_id  from po_bunker_supplied_dtl  where quantity!=0 and purchase_order_no=pbs.purchase_order_no) and SUPPLIER_QUOT_ID=bca.BUN_QUO_NO) as price,pbs.bnd_no,coalesce(pbs.credit_no,'') as credite_note_no,"
            + " (select count(*) from mail_sent_bunker_feedback msbf where msbf.po_number=pbs.PURCHASE_ORDER_NO) feedbackMailCount, (select count(*) from po_bunker_supplied_feedback pbsf where pbsf.purchase_order_no=pbs.PURCHASE_ORDER_NO) feedbackSubmitCount "
            + " FROM po_bunker_supplied pbs inner join bunkerconfirm_approve bca on bca.BUN_REF_NO = pbs.PURCHASE_REF_NO inner join bunker_request_dtl bqd on pbs.request_no = bqd.request_id"
            + " and (VERIFY_FLAG is  null and  PO_CANCEL is   null)"
            + " group by PURCHASE_ORDER_NO,PHYSICAL_SUPPLIER,PURCHASE_REF_NO,PURCHASE_ORDER_DT,REQUEST_NO,BUN_QUO_NO,VESSEL_ID,VOYAGE_ID,remarks,VERIFY_REMARKS,VERIFY_FLAG,SUPPLIED_PORT order by right(purchase_ref_no,5)::int desc";   
             	 
		  
             	
             	
             	
	
	public final static String getPurchaseOrderConfirmList = "SELECT PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, REQUEST_NO as requestNo, "
			+ " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, bca.BUN_QUO_NO as bunkerQuotId, "
			+ " (SELECT vessel_email_id FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vesselEmailID, (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, VESSEL_ID as vesselId, VOYAGE_ID AS voyage,  (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, remarks as remarks, VERIFY_REMARKS as verifyRemarks, VERIFY_FLAG as verifyFlag, "
			+ " (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, "
			+ " SUPPLIED_PORT AS port,(select STRING_AGG (bt.bunker_description, ', ') from po_bunker_supplied_dtl pod left join bunker_type bt on bt.bunker_id=pod.bunker_type_id where purchase_order_no=pbs.purchase_order_no) bunkerType,(select concat (emp_id ,' - ',emp_name) from employee_master  where   emp_id =pbs.approved_by) as verified_by,(select sum(QUANTITY)  from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no) as quantity,(select sum(AMOUNT_USD)  from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no) as amount,(select coalesce(sum(RATE_LOCAL_CUR ):: DECIMAL(9,4),'0') from bunker_quotation_dtl WHERE BUNKER_TYPE_ID in (select distinct bunker_type_id  from po_bunker_supplied_dtl  where  purchase_order_no=pbs.purchase_order_no) and SUPPLIER_QUOT_ID=bca.BUN_QUO_NO) as price,pbs.bnd_no,(select count(*) from mail_sent_bunker_feedback msbf where msbf.po_number=pbs.PURCHASE_ORDER_NO) feedbackMailCount, (select count(*) from po_bunker_supplied_feedback pbsf where pbsf.purchase_order_no=pbs.PURCHASE_ORDER_NO) feedbackSubmitCount FROM po_bunker_supplied pbs, bunkerconfirm_approve bca where bca.BUN_REF_NO = pbs.PURCHASE_REF_NO   and (VERIFY_FLAG is not null or PO_CANCEL is not null) order by right(purchase_ref_no,5)::int desc";
	
	public final static String searchQtyQuery = "select QUANTITY as quantity, quantity_delivered as quantityDelivered,BUNKER_TYPE_ID as bunkerId,case when  BUNKER_TYPE_ID = 'BT013' then -(ABS(amount_usd)) else amount_usd end as totalAmount, market_rate as marketRateDtl, bw_port as bwPlattsPort from po_bunker_supplied_dtl where purchase_order_no=? order by BUNKER_TYPE_ID";
	
	public final static String searchQtyPrintQuery = "select QUANTITY as quantity,case when quantity_delivered=0 then QUANTITY else quantity_delivered end as quantityDelivered,BUNKER_TYPE_ID as bunkerId,case when  BUNKER_TYPE_ID = 'BT013' then -(ABS(amount_usd)) else amount_usd end as totalAmount, market_rate as marketRateDtl, bw_port as bwPlattsPort from po_bunker_supplied_dtl where purchase_order_no= ? order by BUNKER_TYPE_ID";

	public final static String selectPrice = "select coalesce(RATE_LOCAL_CUR :: DECIMAL(9,4),'0') from bunker_quotation_dtl WHERE BUNKER_TYPE_ID=? and SUPPLIER_QUOT_ID=?";
	
	public final static String getVoyageList = " select voyage_id as id, voyage_id as text from voyage union all select voyage as id ,voyage as text from (	SELECT regexp_split_to_table('TP_VOYAGE,ADHOC,REPOSITION', E',') AS voyage) t "; 
					  
			//"  select voyage_id as id, voyage_id as text from voyage union all select 'TP_VOYAGE' as id, 'TP_VOYAGE' as text   ";
	
	public final static String getDate = "select to_char(current_date,'dd/mm/yyyy') as date ";


//	public final static String getEditPurchaseOrder = "SELECT a.PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, REQUEST_NO as requestNo, "
//			+ " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode, SUPPLIED_DT AS supplyDate, "
//			+ " (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, VESSEL_ID as vesselId, VOYAGE_ID AS voyage, CONTACT_PERSON as contactPerson, remarks as remarks,"
//			+ " (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, "
//			+ " SUPPLIED_PORT AS port, FO_QTY AS foQty, GO_QTY AS goQty, FO_PRICE AS foPrice, GO_PRICE AS goPrice, ROUND( FO_QTY * FO_PRICE,2) AS foValue, "
//			+ " ROUND( GO_QTY * GO_PRICE,2) AS goValue , ROUND( (FO_QTY) + (GO_QTY),2) AS totalBunkerQty, ROUND( (FO_QTY * FO_PRICE) + (GO_QTY * GO_PRICE),2) AS totalBunkerValue FROM po_bunker_supplied a "
//			+ " JOIN (select PURCHASE_ORDER_NO,sum(FO_QTY) FO_QTY,sum(GO_QTY) GO_QTY,sum(FO_PRICE) FO_PRICE,sum(GO_PRICE) GO_PRICE from( "
//			+ " SELECT PURCHASE_ORDER_NO, ( CASE WHEN BUNKER_TYPE_ID ='BT001' THEN quantity ELSE 0 END ) AS FO_QTY, "
//			+ " ( CASE WHEN BUNKER_TYPE_ID ='BT002' THEN quantity ELSE 0 END ) AS GO_QTY, "
//			+ " ( CASE WHEN BUNKER_TYPE_ID ='BT001' THEN AMOUNT_LOCAL  ELSE 0 END ) AS FO_PRICE, "
//			+ " ( CASE WHEN BUNKER_TYPE_ID ='BT002' THEN AMOUNT_LOCAL ELSE 0 END ) AS GO_PRICE "
//			+ " FROM po_bunker_supplied_dtl ) group by PURCHASE_ORDER_NO) b ON a.PURCHASE_ORDER_NO=b.PURCHASE_ORDER_NO where a.PURCHASE_ORDER_NO=?";
	
	public final static String getEditPurchaseOrder = "SELECT PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, REQUEST_NO as requestNo, "
			+ " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, bca.BUN_QUO_NO as bunkerQuotId, "
			+ " (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, VESSEL_ID as vesselId, VOYAGE_ID AS voyage, (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, remarks as remarks, "
			+ " (SELECT (VENDOR_ADDRESS||' '||VENDOR_ADDRESS1) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address,  (select concat(em.emp_id,' - ',em.emp_name) from employee_master em where em.emp_id=pbs.created_by) as createdBy, to_char(created_dt,'dd/mm/yyyy') as createdDate, (select concat(em.emp_id,' - ',em.emp_name) from employee_master em where em.emp_id=pbs.MODIFIED_BY) as modifyBy, to_char(MODIFIED_DT,'dd/mm/yyyy') as modifyDate,"
			+ " SUPPLIED_PORT AS port, pbs.Physical_Supplier ,to_char(pbs.nominated_date,'dd/mm/yyyy') nominated_date, coalesce(pbs.market_rate,'0') market_rate,coalesce(pbs.bnd_no,'') as bnd_no,coalesce(pbs.credit_no,'') as credite_note_no,due_days,"
			+ " case when (select count(*) from voyagecompletionDate where (status ='A' or status='PA') "+ 
	" and completion_date is not null and pbs.VOYAGE_ID=voyage_id) >0 and nullif(purchase_inv_no,'') is not null  then 'A' else '' end eStatus,purchase_inv_no,port_sub_field FROM po_bunker_supplied pbs, bunkerconfirm_approve bca where bca.BUN_REF_NO = pbs.PURCHASE_REF_NO and pbs.PURCHASE_ORDER_NO=?";
	
	public final static String getEditFuelList="select bunker_id as bunkerId, BUNKER_DESCRIPTION as typeOfFuel, QUANTITY as qtyReq,GRADE_REQ as grade from bunker_request_dtl, "
			+ "bunker_type where bunker_id=bunker_type_id and REQUEST_ID = ? and bunker_id=?";
	
	public final static String getBunkerQuotId = "select BUN_QUO_NO from bunkerconfirm_approve where BUN_REF_NO=?";
	
	public final static String getCurCode = "Select VENDOR_NAME,VENDOR_CODE,VENDOR_ADDRESS,VENDOR_ADDRESS1,VENDOR_CURR_CODE as currencyCode,VENDOR_EXG_RATE as exgRate,VENDOR_CONTACT_TEL_NUM, "
			+ " VENDOR_CONTACT_FAX_NUM,VENDOR_CONTACT_PERSON,supplier_id as supplierId,to_char(approved_dt,'dd/mm/yyyy') as suppliedDate from vendor_master, "
			+ " bunker_quotation where supplier_id=VENDOR_CODE and BUNKER_QUOT_ID = ?";
	
	public final static String getInvoiceNo = "SELECT invoice_no FROM purchase_invoice_hdr WHERE PURCHASE_NO=?";
	
	public final static String getDraftInvoiceNo = "SELECT invoice_no FROM purchase_invoice_hdr_temp WHERE PURCHASE_NO=?";

	public final static String getCreditTerms = "select VENDOR_CREDIT_PERIOD from vendor_master where VENDOR_CODE= ?";
	
	public final static String update_po_bunker_supplied = "update po_bunker_supplied set bnd_no=?,credit_no=?, PURCHASE_ORDER_DT = TO_timestamp(?,'dd/mm/yyyy hh24:mi'),"
			+ "SUPPLIED_DT=TO_date(?,'dd/mm/yyyy'),MODIFIED_BY = ?,MODIFIED_DT=current_date,REMARKS = ?,PURCHASE_INV_NO=?,PHYSICAL_SUPPLIER=?,nominated_date= to_date(?,'dd/mm/yyyy'),market_rate=?,due_days=?,port_sub_field=? where PURCHASE_ORDER_NO = ?";
	
	public final static String update_po_bunker_supplied_pin = "update po_bunker_supplied set REMARKS = ?, PURCHASE_INV_NO=? where PURCHASE_ORDER_NO = ?";
	
	public final static String vendorAcctHeadCode = "select acct_head_code from vendor_master where VENDOR_CODE =?";
	
	public final static String vendorName = "select vendor_name from vendor_master where VENDOR_CODE =?";

	public final static String vesselAcctHeadCode = "select ACCT_HEAD_CODE from vessel_master where VESSEL_CODE = ?";
	
	public final static String getSectorCode = "SELECT SECTOR_ID FROM VOYAGE WHERE VOYAGE_ID=?";
	
	public final static String insertPurchaseInvoiceHdr = "insert into purchase_invoice_hdr (invoice_no,invoice_dt,purchase_no,supplier,due_dt, currency, "
			+ " Exchange_Rate,description,partyinvoice_no,partyinvoice_dt, BC_AMOUNT,TC_AMOUNT,company_code,created_by,approved_by,created_dt,approved_date,status,VESSEL,VOYAGE,SECTOR,REF_NO,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE, local_amt_aed) values "
			+ " (?,current_date,?,?,to_date(?,'dd/mm/yyyy hh12:mi AM'),?,?,?,?, "
			+ " to_date(?,'dd/mm/yyyy hh12:mi AM'),?,?,?,?,?,current_date,now(),'NULL',?,?,?,?,?,?,?)"; 
	
	public final static String update_po_bunker_supplied_Dtl = "update po_bunker_supplied_dtl set QUANTITY = ?,quantity_delivered=?, AMOUNT_LOCAL= ?, "
				+ "AMOUNT_USD = ?, market_rate=?, bw_port=? where PURCHASE_ORDER_NO = ? and BUNKER_TYPE_ID = ?";
	
	public final static String insertPurchaseInvoiceDTL = "insert into purchase_invoice_dtl(PURCHASE_INV_NO, ACT_NAME, SHT_DETAILS, CURRENCY, EXCHANGE_RATE, "
			+ "TC_AMOUNT, BC_AMOUNT, VESSEL, VOYAGE, SECTOR, SUBGROUP_CODE, SL_NO, Company, SUB_ACCOUNT_CODE,REF_NO,local_amt_aed) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
//	public final static String insertPurchaseInvoiceDTL="insert into purchase_invoice_dtl values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public final static String insert_voyage_vessel_qty = "insert into voyage_vessel_qty (VOUCHER_NO,VOUCHER_DATE,VOYAGE_ID,vessel_id,ESTIMATED_LOCAL, "
			+ "ESTIMATED_USD,CURRENCY,EXCH_RATE,QTY,sub_group,acct_head,sl_no) values(?,to_date(?,'dd/mm/yyyy hh12:mi AM'),?,?,?,?,?,?,?,?,?,?)";
	
	public final static String delete_purchase_invoice_dtl = "delete from purchase_invoice_dtl where purchase_inv_no = ?";
	
	public final static String delete_purchase_invoice_hdr = "delete from purchase_invoice_hdr where invoice_no=?";

	public final static String delete_draft_purchase_invoice_dtl = "delete from purchase_invoice_dtl_temp where purchase_inv_no = ?";
	
	public final static String delete_draft_purchase_invoice_hdr = "delete from purchase_invoice_hdr_temp where invoice_no=?";
	
	public final static String delete_voyage_vessel_qty = "delete from voyage_vessel_qty where VOUCHER_NO = ?";
	
	public final static String checkPOCancel = "SELECT coalesce(PO_CANCEL,'0') FROM PO_BUNKER_SUPPLIED where PURCHASE_ORDER_NO=?";
	
	public final static String updateVerifyRemarks = "update PO_BUNKER_SUPPLIED set VERIFY_REMARKS=?,VERIFY_FLAG=?,APPROVED_BY=? where PURCHASE_ORDER_NO=?";
	
	public final static String getCompanyCode = " SELECT company_code FROM PO_BUNKER_SUPPLIED where PURCHASE_ORDER_NO=?"; 
			//"select SEC_COMPANY_CODE from sector_master s , voyage v where  s.SECTOR_CODE=v.SECTOR_ID and v.VOYAGE_ID=(SELECT VOYAGE_ID FROM PO_BUNKER_SUPPLIED where PURCHASE_ORDER_NO=?)";
	
	public final static String countofRevJV = "select count(*) from JOURNALVOUCHER_HDR where JOURNAL_NARRATION=? and null_or_empty(reverse_jv)=false ";
			
	public final static String getJVNo = "select JOURNAL_NO as jvNo,JOURNAL_NARRATION as jvNarration from JOURNALVOUCHER_HDR where JOURNAL_NARRATION=?";
	
	public final static String insertJVHdr = "insert into journalvoucher_hdr (journal_no,journal_date,journal_narration,journal_company_code, "
						+ " journal_created_by,  journal_created_dt) values(?,to_date(?,'mm/dd/yyyy'),?,?,?,current_date)";
	
	public final static String getJVHdrdetails="select JOURNAL_NO journalNo,JOURNAL_ACCOUNT_HEAD JAcctHead,JOURNAL_CURRENCY JCur,JOURNAL_EXCHANGE_RATE JExgRate,JOURNAL_DEBIT JDebit,"
			+ " JOURNAL_CREDIT JCredit, JOURNAL_NARRATION JNarration,JOURNAL_DEPARTMENT JDepartment,JOURNAL_VOYAGE JVoyage,JOURNAL_VESSEL Jvessel,JOURNAL_SECTOR JSector, "
			+ " SUB_GROUP_CODE subGrpCode,JOURNAL_DEBITUSD JDbtUSD,journal_creditusd JCrdtUSD,SL_NO slNo,SUB_ACCOUNT_CODE from JOURNALVOUCHER_dtl where JOURNAL_NARRATION like ? ";
	
	public final static String insertJVDtl="insert into journalvoucher_dtl (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,"
			+ "JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT,JOURNAL_CREDIT, JOURNAL_NARRATION ,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,"
			+ "JOURNAL_VESSEL ,JOURNAL_SECTOR ,SUB_GROUP_CODE,journal_debitusd, journal_creditusd, sl_no) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static final String saveCreditNoteData = "Insert into purchase_creditnote_hdr (PUR_CREDITNOTE_NO,PUR_CREDITNOTE_DATE,PUR_CREDITNOTE_ACCT_HEAD, "
			+ "PUR_CREDITNOTE_CURRENCY,PUR_CREDITNOTE_RATE,PUR_CREDITNOTE_PURCHASE_NO,PUR_CREDITNOTE_NARRATION,"
			+ "PUR_COMPANY_CODE,PUR_CREATED_BY,PUR_CREATED_DATE,Approve_status,PUR_CN_VOYAGE,bc_amount,tc_amount,main_acct_head_code,main_sub_group_code,PUR_CN_REF_NO,ref_no) "
			+ " values (?,to_date(?,'mm/dd/yyyy'),?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?)";
	
	public final static String getVoyageVesselQty = "select VOYAGE_ID,VESSEL_ID,ESTIMATED_LOCAL,ESTIMATED_USD,"
					+ "CURRENCY,EXCH_RATE,QTY,SUB_GROUP,ACCT_HEAD,SL_NO from voyage_vessel_qty where voucher_no=?";
	
	public final static String insertVoyageVesselQty = "insert into voyage_vessel_qty (VOUCHER_NO,VOUCHER_DATE,VOYAGE_ID,"
					+ "VESSEL_ID,ESTIMATED_LOCAL,ESTIMATED_USD, CURRENCY,EXCH_RATE,QTY, SUB_GROUP,ACCT_HEAD,SL_NO)"
					+ "values(?,to_date(?,'mm/dd/yyyy'),?,?,?,?,?,?,?,?,?,?)";
	
	public final static String getPurchaseInvNo = "select coalesce(PURCHASE_INV_NO,'0') from PO_BUNKER_SUPPLIED where PURCHASE_ORDER_NO=?";
	
	public final static String getInvNo = "select coalesce(INVOICE_NO,'0') from PURCHASE_INVOICE_hdr where purchase_NO =?";
	
	public final static String getPurchaseOrderHdr = "SELECT ACCT_HEAD_CODE as acctHead,HDR.CURRENCY as cur,HDR.EXCHANGE_RATE as exgRt, INVOICE_NO as invNo,HDR.COMPANY_CODE as comCode,BC_AMOUNT as localAmt,TC_AMOUNT as usdAmt,hdr.description as desc "
						+ " FROM PURCHASE_INVOICE_HDR HDR,VBUSINESS_ASSOCIATE V where V.acct_head_code=SUPPLIER AND INVOICE_NO=?";
	
	public final static String getPurchaseInvDtl = "select ACT_NAME as actName, BC_AMOUNT as amtLC,TC_AMOUNT as amtUsd,"
			+ "VOYAGE as voyage,VESSEL as vessel,SUBGROUP_CODE as subGrp,SL_NO as slNo,type as type,currency,exchange_rate::text,sub_account_code,sht_details from PURCHASE_INVOICE_dtl,SUB_GROUP_ACCT_MASTER where SUB_GROUP_ACCT_CODE=SUBGROUP_CODE and PURCHASE_INV_NO=?";
	
	public final static String insertCreditHdr = "Insert into purchase_creditnote_hdr (PUR_CREDITNOTE_NO,PUR_CREDITNOTE_DATE,PUR_CREDITNOTE_ACCT_HEAD,"
			+ " pur_creditnote_currency,pur_creditnote_Rate, pur_creditnote_purchase_no,PUR_CREDITNOTE_NARRATION, pur_company_code,PUR_CN_REF_NO,PUR_CN_VOYAGE,PUR_CN_VESSEL,"
			+ " pur_Created_By,PUR_CREATED_DATE) values (?,to_date(?,'mm/dd/yyyy'),?,?,?,?,?,?,?,?,?,?,current_date)";
	
	public final static String insertCreditDtl = "insert into purchase_creditnote_Dtl (PUR_CREDITNOTE_NO,PUR_CREDITNOTE_ACCT_HEAD,pur_creditnote_amount,"
			+ "PUR_CREDITNOTE_NARRATION,pur_creditnote_amountusd,pur_creditnote_slno, pur_creditnote_currency,PUR_CREDITNOTE_RATE,"
			+ "PUR_CREDITNOTE_SUB_GRP_CODE,PUR_CREDITNOTE_SUB_GRP_TYPE) values (?,?,?,?,?,?,?,?,?,?)";
	
	public final static String updatePOCancel = "UPDATE PO_BUNKER_SUPPLIED SET PO_CANCEL=? WHERE PURCHASE_ORDER_NO=?";

	public static final String GET_PHYSICAL_SUPPLIER_LIST = "SELECT Physical_Supplier_Name AS id, Physical_Supplier_Name as text FROM PHYSICAL_SUPPLIER ORDER BY Physical_Supplier_Name ASC ";

	public static final String INSERT_PHYSICAL_SUPPLIER = "INSERT INTO PHYSICAL_SUPPLIER (Physical_Supplier_Name) VALUES (?) ";

	public static final String GET_PHYSICAL_SUPPLIER_COUNT = "SELECT COUNT(Physical_Supplier_Name) FROM PHYSICAL_SUPPLIER where Physical_Supplier_Name=? ";
	
	public static final String GET_BUNKER_DTL = " select pbs.purchase_order_no, pbs.voyage_id, pbs.vessel_id, pbs.supplied_port, bca.bun_req_no, bca.bun_ref_no, bca.bun_quo_no, "
			+" pbs.supplier_id, bca.bun_ref_no, bca.bun_req_no,pbsd.bunker_type_id,pbsd.quantity::varchar as quantity_delivered,bqd.rate_local_cur::varchar,bqd.rate_usd::varchar, vm.vendor_curr_code, pbs.company_code from po_bunker_supplied pbs " 
			+" inner join po_bunker_supplied_dtl pbsd on pbs.purchase_order_no = pbsd.purchase_order_no "
			+" inner join bunkerconfirm_approve bca on pbs.request_no = bca.bun_req_no and pbs.purchase_ref_no = bca.bun_ref_no "
			+" inner join bunker_quotation_dtl bqd on bca.bun_quo_no = bqd.supplier_quot_id and pbsd.bunker_type_id= bqd.bunker_type_id "
			+" inner join bunker_request_dtl brd on brd.request_id = bca.bun_req_no and pbsd.bunker_type_id= brd.bunker_type_id "
			+" inner join vendor_master vm on pbs.supplier_id = vm.vendor_code "
			+" where pbs.purchase_order_no = ? and (bqd.bunker_type_id != 'BT005' and bqd.bunker_type_id != 'BT006' and bqd.bunker_type_id != 'BT004' and bqd.bunker_type_id != 'BT013' and bqd.bunker_type_id != 'BT015') "
			+" union "
			+" select pbs.purchase_order_no, pbs.voyage_id, pbs.vessel_id, pbs.supplied_port, bca.bun_req_no, bca.bun_ref_no, bca.bun_quo_no, "
			+" pbs.supplier_id, bca.bun_ref_no, bca.bun_req_no,pbsd.bunker_type_id,1::varchar,bqd.rate_local_cur::varchar,bqd.rate_usd::varchar, vm.vendor_curr_code, pbs.company_code from po_bunker_supplied pbs " 
			+" inner join po_bunker_supplied_dtl pbsd on pbs.purchase_order_no = pbsd.purchase_order_no "
			+" inner join bunkerconfirm_approve bca on pbs.request_no = bca.bun_req_no and pbs.purchase_ref_no = bca.bun_ref_no "
			+" inner join bunker_quotation_dtl bqd on bca.bun_quo_no = bqd.supplier_quot_id and pbsd.bunker_type_id= bqd.bunker_type_id "
			+" inner join vendor_master vm on pbs.supplier_id = vm.vendor_code "
			+" where pbs.purchase_order_no = ? and (bqd.bunker_type_id = 'BT005' or bqd.bunker_type_id = 'BT006' or bqd.bunker_type_id = 'BT004' or bqd.bunker_type_id = 'BT013' or bqd.bunker_type_id = 'BT015') ";

	public static final String getPurchaseOrderList_WITHOUT_TB_VOY="SELECT (select sum(quantity) from bunker_request_dtl where request_id=pbs.request_no) as initial,PURCHASE_ORDER_NO as purchaseOrderNo,pbs.PHYSICAL_SUPPLIER as phySupplier,PURCHASE_REF_NO AS bunkerConf, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, REQUEST_NO as requestNo, "
			+ " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, bca.BUN_QUO_NO as bunkerQuotId, "
			+ " (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, VESSEL_ID as vesselId, VOYAGE_ID AS voyage,  (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, remarks as remarks, VERIFY_REMARKS as verifyRemarks, VERIFY_FLAG as verifyFlag, "
			+ " (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, "
			+ " SUPPLIED_PORT AS port,case when (select count(*) from voyagecompletionDate where (status ='A' or status='PA')"
            + "	and completion_date is not null and pbs.VOYAGE_ID=voyage_id) >0 and purchase_inv_no is not null and purchase_inv_no<>'' then '' else '' end eStatus,(select STRING_AGG (bt.bunker_description, ', ') from po_bunker_supplied_dtl pod left join bunker_type bt on bt.bunker_id=pod.bunker_type_id where purchase_order_no=pbs.purchase_order_no) bunkerType,(select concat (emp_id ,' - ',emp_name) from employee_master  where   emp_id =pbs.approved_by) as verified_by,(select coalesce(sum(QUANTITY),0) from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no) as quantity,"
            + "(select coalesce(sum(quantity_delivered),0) from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no) as quantityDelivered,"
            + "(select coalesce(sum(AMOUNT_USD),0) from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no and bunker_type_id not in ('BT005','BT006')) as amount,(select coalesce(sum(RATE_LOCAL_CUR ):: DECIMAL(9,4),'0') from bunker_quotation_dtl WHERE BUNKER_TYPE_ID in (select distinct bunker_type_id  from po_bunker_supplied_dtl  where quantity!=0 and purchase_order_no=pbs.purchase_order_no) and SUPPLIER_QUOT_ID=bca.BUN_QUO_NO) as price,pbs.bnd_no FROM po_bunker_supplied pbs, bunkerconfirm_approve bca where VOYAGE_ID not in('TP_VOYAGE') and bca.BUN_REF_NO = pbs.PURCHASE_REF_NO  and (VERIFY_FLAG is  null and  PO_CANCEL is   null) order by right(purchase_ref_no,5)::int desc";
	public static final String UPDATE_PO = "update po_surveyor_supplied  set nominated_date = to_timestamp(?,'dd/mm/yyyy')  , purchase_inv_no=? where purchase_order_no=?";

	public static final String ApprovePurchaseInvoice ="update PURCHASE_INVOICE_HDR_TEMP set approve_status=?,approved_date=now(),approved_by=? where purchase_no= ?";

	public static final String UPDATE_surveyor = "update surveyor set surveyor_fee=?,quantity=?,sfoquantity=?,sgoquantity=?,vlsfoquantity=?,lsmgoquantity=?,surveyor_date = to_timestamp(?,'dd/mm/yyyy'), remarks= ? , inv_no = ? where po_ref_no=?";


	public static final String updateVerifyRemarksLabInvConfPO = "update po_labinvoice_supplied set VERIFY_REMARKS=?,VERIFY_FLAG=?,APPROVED_BY=? where PURCHASE_ORDER_NO=?";

	public static final String ApproveLabInvConfPurchaseInvoice = "update purchase_invoice_hdr_temp set approve_status=?,approved_date=now(),approved_by=? where purchase_no= ?";

	public static final String getbunkerValuesLabInvConfPO = " SELECT distinct pin.invoice_no purchaseDraftNo,liv.liv_code as bunkerSurveyNo,PURCHASE_ORDER_NO as purchaseOrderNo,(SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel,VOYAGE_ID AS voyage,SUPPLIED_PORT AS port,(SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName,TO_CHAR(nominated_date,'dd/mm/yyyy') AS supplierDate,PURCHASE_REF_NO AS bunkerConf,pls.purchase_inv_no as invoiceNo,liv.vendor_fee :: text as surveyorFees, liv.quantity, liv.bc_number as bunkerNo  FROM po_labinvoice_supplied pls join  lab_invoice_vendor liv  on pls.PURCHASE_REF_NO=liv.po_ref_no join vendor_tariff vt on vt.vt_code=liv.vendor left join purchase_invoice_hdr_temp pin on pin.purchase_no=pls.purchase_ref_no where  PURCHASE_ORDER_NO=? ";

	public static final String checkLabInvConPOCancel = "SELECT coalesce(PO_CANCEL,'0') FROM po_labinvoice_supplied where PURCHASE_ORDER_NO=?";

	public static final String updateVerifyRemarksLabInvConPO = "update po_labinvoice_supplied set VERIFY_REMARKS=?,VERIFY_FLAG=?,APPROVED_BY=? where PURCHASE_ORDER_NO=?";

	public static final String updateLabInvConfPOCancel = "UPDATE po_labinvoice_supplied SET PO_CANCEL=? WHERE PURCHASE_ORDER_NO=?";

//	public static final String UPDATE_PIN = "update purchase_invoice_dtl_temp set ";
	public static String getPurchaseOrderList1=""
				+ "SELECT distinct PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf,bca.bc_number as bunkerNo, bca.surveyor_fee::text as surveyorFee,TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, bca.type as type, "
				+ " 								 (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode,pbs.purchase_inv_no as invoiceNo, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, TO_CHAR(nominated_date,'dd/mm/yyyy') AS nominationDate ,bca.surveyor_fee :: text as surveyorFee, '' :: text  as bunkerQuotId, "
				+ " 								 (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=split_part(VESSEL_ID,'-',1)) AS vessel, split_part(VESSEL_ID,'-',1) as vesselId, VOYAGE_ID AS voyage,  (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, bca.remarks as remarks, VERIFY_REMARKS as verifyRemarks, VERIFY_FLAG as verifyFlag, "
				+ " 								 (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, "
				+ " 								 SUPPLIED_PORT AS port,st.currency currencyCode,bunker_surveyor_code  FROM po_surveyor_supplied pbs join  surveyor bca  on "
				+ " 								 pbs.PURCHASE_REF_NO=bca.po_ref_no  join surveyor_tariff st on st.surveyor=bca.surveyor   where  (VERIFY_FLAG is  null and po_cancel is  null) order by PURCHASE_ORDER_NO desc,PURCHASE_REF_NO desc ";
	public static String getEditPurchaseOrderSurveyor="SELECT PURCHASE_ORDER_NO as purchaseOrderNo,bca.bc_number as bunkerNo, bca.surveyor_fee::text surveyorFee,bca.quantity::text as quantity,bca.sfoquantity::numeric(18,2),bca.sgoquantity::numeric(18,2),bca.vlsfoquantity::numeric(18,2), bca.lsmgoquantity::numeric(18,2),PURCHASE_REF_NO AS bunkerConf, TO_CHAR(nominated_date,'dd/mm/yyyy') AS supplierDate, REQUEST_NO as requestNo, "
			+ " 								 (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, TO_CHAR(nominated_date,'dd/mm/yyyy') AS nominationDate , '' :: text  as bunkerQuotId, "
			+ " 								 (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, VESSEL_ID as vesselId, VOYAGE_ID AS voyage,  (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, purchase_inv_no as invoiceNo, bca.remarks, VERIFY_REMARKS as verifyRemarks, VERIFY_FLAG as verifyFlag, "
			+ " 								 (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, "
			+ " 								 SUPPLIED_PORT AS port,case when (select count(*) from voyagecompletionDate where (status ='A' or status='PA') "
			+ " 					            	and completion_date is not null and pbs.VOYAGE_ID=voyage_id) >0 and purchase_inv_no is not null and purchase_inv_no<>'' then '' else '' end eStatus , inv_no  FROM po_surveyor_supplied pbs, surveyor bca "
			+ " 					            "
			+ " 					            	 where "
			+ " 					            	  pbs.PURCHASE_REF_NO=bca.po_ref_no  and pbs.PURCHASE_ORDER_NO=?";
	public static String selectPricefromPO="select coalesce(quantity :: DECIMAL(9,2),'0') from po_bunker_supplied_dtl   where BUNKER_TYPE_ID=? and purchase_order_no =? limit 1";

	public static String updateVerifySurveyorRemarks="update po_surveyor_supplied set VERIFY_REMARKS=?,VERIFY_FLAG=?,APPROVED_BY=? where PURCHASE_ORDER_NO=?";

	public static String updatePOCancelSurveyor="UPDATE po_surveyor_supplied SET PO_CANCEL=? WHERE PURCHASE_ORDER_NO=?";

	public static String updateVerifyRemarksSurveyor="update po_surveyor_supplied set VERIFY_REMARKS=?,VERIFY_FLAG=?,APPROVED_BY=? where PURCHASE_ORDER_NO=?";

	public static String checkPOCancelSurveyor= "SELECT coalesce(PO_CANCEL,'0') FROM po_surveyor_supplied where PURCHASE_ORDER_NO=?";

	public static String getPurchaseOrderSurveyorConfirmList=""
			+ "SELECT distinct PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, REQUEST_NO as requestNo, "
			+ "			  (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode,pbs.purchase_inv_no as invoiceNo, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, "
			+ "			  (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=split_part(VESSEL_ID,'-',1)) AS vessel, split_part(VESSEL_ID,'-',1) as vesselId, VOYAGE_ID AS voyage,  (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, bca.inv_no as remarks, case when ((select count(*) from PURCHASE_INVOICE_HDR_TEMP where purchase_no=pbs.PURCHASE_REF_NO and pbs.VOYAGE_ID=voyage)>0 and (select approved_date from PURCHASE_INVOICE_HDR_TEMP where purchase_no=pbs.PURCHASE_REF_NO and pbs.VOYAGE_ID=voyage and approved_date is not null limit 1) is not null) then concat(VERIFY_REMARKS,' - ',(select to_char(approved_date,'dd/mm/yyyy hh24:mi') from PURCHASE_INVOICE_HDR_TEMP where purchase_no=pbs.PURCHASE_REF_NO and pbs.VOYAGE_ID=voyage and approved_date is not null limit 1 )) else VERIFY_REMARKS end as verifyRemarks, VERIFY_FLAG as verifyFlag, "
			+ "			  (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, "
			+ "			  SUPPLIED_PORT AS port,bca.surveyor_fee :: text as surveyorFee,pbs.purchase_inv_no as invoiceNo,bca.bc_number as bunkerNo,bunker_surveyor_code FROM po_surveyor_supplied pbs join surveyor bca on bca.po_REF_NO = pbs.PURCHASE_REF_NO   where (VERIFY_FLAG is not null or PO_CANCEL is not null) order by PURCHASE_ORDER_NO desc,PURCHASE_REF_NO desc ";

	public static String getPurchaseOrderList1New=""
			+ " SELECT distinct PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf,bca.bc_number as bunkerNo,bca.surveyor_fee::text as surveyorFee, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, bca.type as type, "
			+ " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode,pbs.purchase_inv_no as invoiceNo, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, TO_CHAR(nominated_date,'dd/mm/yyyy') AS nominationDate ,bca.surveyor_fee :: text as surveyorFee, '' :: text  as bunkerQuotId, "
			+ " (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=split_part(VESSEL_ID,'-',1)) AS vessel, split_part(VESSEL_ID,'-',1) as vesselId, VOYAGE_ID AS voyage,  (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, bca.remarks as remarks, VERIFY_REMARKS as verifyRemarks, VERIFY_FLAG as verifyFlag, "
			+ " (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, "
			+ " SUPPLIED_PORT AS port,'Verify'::text as verifyview,st.currency currencyCode,bunker_surveyor_code "
			+ " FROM po_surveyor_supplied pbs "
			+ " join  surveyor bca  on pbs.PURCHASE_REF_NO=bca.po_ref_no "
			+ " join surveyor_tariff st on st.surveyor=bca.surveyor "
			+ " join surveyor_files sf on sf.surveyor_no=bca.bunker_surveyor_code "
			+ " where  (VERIFY_FLAG is  null and po_cancel is  null) order by PURCHASE_ORDER_NO desc,PURCHASE_REF_NO desc ";


	public static String getbunkerValues ="SELECT distinct String_agg(pin.invoice_no,',') purchaseDraftNo,bca.bunker_surveyor_code as bunkerSurveyNo,PURCHASE_ORDER_NO as purchaseOrderNo,(SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel,VOYAGE_ID AS voyage,SUPPLIED_PORT AS port,(SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName,TO_CHAR(nominated_date,'dd/mm/yyyy') AS supplierDate,PURCHASE_REF_NO AS bunkerConf,pbs.purchase_inv_no as invoiceNo,bca.surveyor_fee :: text as surveyorFees, bca.quantity, bca.bc_number as bunkerNo, (select concat(pbs.approved_by  ,' - ',em.emp_name) from employee_master em where em.emp_id=pbs.approved_by) as approvedBy  FROM po_surveyor_supplied pbs join  surveyor bca  on pbs.PURCHASE_REF_NO=bca.po_ref_no join surveyor_tariff st on st.surveyor=bca.surveyor left join purchase_invoice_hdr_temp pin on pin.purchase_no=pbs.purchase_ref_no where  PURCHASE_ORDER_NO=? group by bca.bunker_surveyor_code,PURCHASE_ORDER_NO ";






	public static String getPurchaseOrderLabInvConf = "SELECT distinct PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf,liv.bc_number as bunkerNo,liv.vendor_fee::text as surveyorFee,"
			+ "	TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, liv.type as type, (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo,"
			+ "	 FAX_NO as faxNo, SUPPLIER_ID as supplierCode,pls.purchase_inv_no as invoiceNo, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, TO_CHAR(nominated_date,'dd/mm/yyyy') AS nominationDate ,"
			+ "	 liv.vendor_fee :: text as surveyorFee, '' :: text  as bunkerQuotId, (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=split_part(VESSEL_ID,'-',1)) AS vessel, split_part(VESSEL_ID,'-',1) as vesselId,"
			+ "	 VOYAGE_ID AS voyage,  (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, liv.remarks as remarks, VERIFY_REMARKS as verifyRemarks,"
			+ "	 VERIFY_FLAG as verifyFlag, (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, SUPPLIED_PORT AS port,'Verify'::text as verifyview,vt.currency currencyCode,liv_code "
			+ "	 FROM po_labinvoice_supplied pls join  lab_invoice_vendor liv  on pls.PURCHASE_REF_NO=liv.po_ref_no join vendor_tariff vt on vt.vt_code=liv.vendor"
			+ "	 where  (VERIFY_FLAG is  null and po_cancel is  null) order by PURCHASE_ORDER_NO desc,PURCHASE_REF_NO desc ";






	public static String getLabInvConfConfirmList = " SELECT distinct PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, "
			+ " REQUEST_NO as requestNo, (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode,"
			+ " pls.purchase_inv_no as invoiceNo, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=split_part(VESSEL_ID,'-',1)) AS vessel, "
			+ " split_part(VESSEL_ID,'-',1) as vesselId, VOYAGE_ID AS voyage, (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, "
			+ " pls.remarks as remarks, case when ((select count(*) from PURCHASE_INVOICE_HDR_TEMP where purchase_no=pls.PURCHASE_REF_NO and pls.VOYAGE_ID=voyage)>0 and (select MAX(approved_date) "
			+ " from purchase_invoice_hdr_temp where purchase_no=pls.PURCHASE_REF_NO and pls.VOYAGE_ID=voyage) is not null) then concat(VERIFY_REMARKS,' - ',(select to_char(approved_dt,'dd/mm/yyyy hh24:mi')"
			+ " from PURCHASE_INVOICE_HDR_TEMP where purchase_no=pls.PURCHASE_REF_NO and pls.VOYAGE_ID=voyage)) else VERIFY_REMARKS end as verifyRemarks, VERIFY_FLAG as verifyFlag, (SELECT (VENDOR_ADDRESS)"
			+ " FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, SUPPLIED_PORT AS port,liv.vendor_fee :: text as surveyorFee,pls.purchase_inv_no as invoiceNo,liv.bc_number as bunkerNo,liv_code "
			+ " FROM po_labinvoice_supplied pls join lab_invoice_vendor liv on liv.po_REF_NO = pls.PURCHASE_REF_NO where (VERIFY_FLAG is not null or PO_CANCEL is not null)"
			+ " GROUP BY PURCHASE_ORDER_NO,PURCHASE_REF_NO,REQUEST_NO,TELE_NO,FAX_NO,SUPPLIER_ID,pls.purchase_inv_no,VOYAGE_ID,pls.remarks,VERIFY_REMARKS,VERIFY_FLAG,SUPPLIED_PORT,liv.vendor_fee,liv.bc_number,liv_code"
			+ " order by PURCHASE_ORDER_NO desc,PURCHASE_REF_NO desc ";

//   public static String detailTableList = " SELECT BUNKER_TYPE_ID AS bunkerId,BUNKER_DESC,GRADE_REQ,QUANTITY AS qtySupplied,QUANTITY AS qtyReq,RATE_LOCAL_CUR AS amountUnit,TOTAL FROM BUNKERCONFIRMCALC WHERE BUNKER_QUOT_ID = ? ";
	
	public static String detailTableList = " select pbsd.bunker_type_id as bunkerId, b.bunker_description as bunker_desc, brd.grade_req as grade_req, coalesce(brd.quantity,0) as qtyReq, bqd.rate_local_cur as amountUnit, pbsd.quantity_delivered as qtySupplied, bqd.rate_local_cur * pbsd.quantity_delivered as total, pbsd.market_rate as marketRateDtl, bw_port as bwPlattsPort from po_bunker_supplied_dtl pbsd inner join po_bunker_supplied pbs on pbs.purchase_order_no = pbsd.purchase_order_no inner join bunker_quotation bqh on bqh.request_no = pbs.request_no left join bunker_quotation_dtl bqd on bqd.request_no = bqh.request_no and bqd.supplier_quot_id = bqh.bunker_quot_id  and bqd.bunker_type_id=pbsd.bunker_type_id left join bunker_request_dtl brd on brd.request_id = pbs.request_no and brd.bunker_type_id=bqd.bunker_type_id inner join bunker_type b on b.bunker_id::text = bqd.bunker_type_id::text where pbs.purchase_order_no = ? and bqh.status = 'Approved' ";

//	public static String bunkerDtlBean = " select pbsd.bunker_type_id as bunkerId, b.bunker_description as bunkerType, pbsd.grade as grade, coalesce(brd.quantity,0) as qtyReq, COALESCE(SUM(pbsd.quantity_delivered), 0) as qtySupplied, case when pbsd.bunker_type_id not in ('BT005','BT006','BT004','BT013','BT015') then bqd.rate_local_cur else 0 end as amountUnit, "
//			+ " case when pbsd.bunker_type_id in ('BT013') then -(ABS(pbsd.amount_usd)) when pbsd.bunker_type_id not in ('BT005','BT006','BT004','BT013','BT015') then pbsd.amount_usd else pbsd.amount_usd end as total, pbsd.market_rate as marketRateDtl, bw_port as bwPlattsPort "
//			+ " from po_bunker_supplied_dtl pbsd "
//			+ " inner join po_bunker_supplied pbs on pbs.purchase_order_no = pbsd.purchase_order_no "
//			+ " inner join bunker_quotation bqh on bqh.request_no = pbs.request_no "
//			+ " left join bunker_quotation_dtl bqd on bqd.request_no = bqh.request_no and bqd.supplier_quot_id = bqh.bunker_quot_id  and bqd.bunker_type_id=pbsd.bunker_type_id "
//			+ " left join bunker_request_dtl brd on brd.request_id = pbs.request_no and brd.bunker_type_id=bqd.bunker_type_id "
//			+ " inner join bunker_type b on b.bunker_id::text = bqd.bunker_type_id::text "
//			+ " where pbs.purchase_order_no =? and bqh.status = 'Approved'"
//			+ " union"
//			+ " select 'BT000' as bunkerId, '' as bunkerType, '' as grade, COALESCE(SUM(coalesce(brd.quantity,0)), 0) as qtyReq, sum(pbsd.quantity_delivered) as qtySupplied, "
//			+ " sum(case when pbsd.bunker_type_id not in ('BT005','BT006','BT004','BT013','BT015') then bqd.rate_local_cur else 0 end) as amountUnit, sum(case when pbsd.bunker_type_id in ('BT013') then -(ABS(pbsd.amount_usd)) when pbsd.bunker_type_id not in ('BT005','BT006','BT004','BT015') then pbsd.amount_usd else pbsd.amount_usd end) as total, sum(pbsd.market_rate) as marketRateDtl, '' as bwPlattsPort "
//			+ " from po_bunker_supplied_dtl pbsd "
//			+ " inner join po_bunker_supplied pbs on pbs.purchase_order_no = pbsd.purchase_order_no "
//			+ " inner join bunker_quotation bqh on bqh.request_no = pbs.request_no "
//			+ " left join bunker_quotation_dtl bqd on bqd.request_no = bqh.request_no and bqd.supplier_quot_id = bqh.bunker_quot_id  and bqd.bunker_type_id=pbsd.bunker_type_id "
//			+ " left join bunker_request_dtl brd on brd.request_id = pbs.request_no and brd.bunker_type_id=bqd.bunker_type_id "
//			+ " inner join bunker_type b on b.bunker_id::text = bqd.bunker_type_id::text "
//			+ " where pbs.purchase_order_no =? and bqh.status = 'Approved' ";
	
	public static String bunkerDtlBean= "	select \r\n" + 
			"    pbsd.\r\n" + 
			"	bunker_type_id as bunkerId,\r\n" + 
			"	b.bunker_description as bunkerType,\r\n" + 
			"	pbsd.grade as grade,\r\n" + 
			"\r\n" + 
			"	COALESCE(SUM(brd.quantity), 0) as qtyReq,          -- ✅ aggregate + COALESCE\r\n" + 
			"    COALESCE(SUM(pbsd.quantity_delivered), 0) as qtySupplied,\r\n" + 
			"    COALESCE(SUM(\r\n" + 
			"        case \r\n" + 
			"            when pbsd.bunker_type_id not in ('BT005','BT006','BT004','BT013','BT015') \r\n" + 
			"            then bqd.rate_local_cur \r\n" + 
			"            else 0 \r\n" + 
			"        end\r\n" + 
			"    ), 0) as amountUnit,\r\n" + 
			"    COALESCE(SUM(\r\n" + 
			"        case \r\n" + 
			"            when\r\n" + 
			"\r\n" + 
			"	pbsd.bunker_type_id in ('BT013') then -(ABS(pbsd.amount_usd)) \r\n" + 
			"            when pbsd.bunker_type_id not in ('BT005','BT006','BT004','BT015') then pbsd.amount_usd \r\n" + 
			"            else pbsd.amount_usd \r\n" + 
			"        end\r\n" + 
			"    ), 0) as total,\r\n" + 
			"    COALESCE(SUM(pbsd.market_rate), 0) as marketRateDtl,\r\n" + 
			"    bw_port as bwPlattsPort\r\n" + 
			"from po_bunker_supplied_dtl pbsd\r\n" + 
			"inner join po_bunker_supplied pbs \r\n" + 
			"    on pbs.purchase_order_no = pbsd.purchase_order_no\r\n" + 
			"inner join bunker_quotation bqh \r\n" + 
			"    on bqh.request_no = pbs.request_no\r\n" + 
			"left join bunker_quotation_dtl bqd \r\n" + 
			"    on bqd.request_no = bqh.request_no \r\n" + 
			"   and bqd.supplier_quot_id = bqh.bunker_quot_id  \r\n" + 
			"   and bqd.bunker_type_id = pbsd.bunker_type_id\r\n" + 
			"left join bunker_request_dtl brd \r\n" + 
			"    on brd.request_id = pbs.request_no \r\n" + 
			"   and brd.bunker_type_id = bqd.bunker_type_id\r\n" + 
			"inner join bunker_type b \r\n" + 
			"    on b.bunker_id::text = bqd.bunker_type_id::text\r\n" + 
			"where pbs.purchase_order_no = ?\r\n" + 
			"  and bqh.status = 'Approved'\r\n" + 
			"group by \r\n" + 
			"    pbsd.bunker_type_id, \r\n" + 
			"    b.bunker_description, \r\n" + 
			"    pbsd.grade, \r\n" + 
			"    bw_port\r\n" + 
			"\r\n" + 
			"union\r\n" + 
			"\r\n" + 
			"select \r\n" + 
			"    'BT000' as bunkerId,\r\n" + 
			"    '' as bunkerType,\r\n" + 
			"    '' as grade,\r\n" + 
			"    COALESCE(SUM(brd.quantity), 0) as qtyReq,\r\n" + 
			"    COALESCE(SUM(pbsd.quantity_delivered), 0) as qtySupplied,\r\n" + 
			"    COALESCE(SUM(\r\n" + 
			"        case \r\n" + 
			"            when pbsd.bunker_type_id not in ('BT005','BT006','BT004','BT013','BT015') \r\n" + 
			"            then bqd.rate_local_cur \r\n" + 
			"            else 0 \r\n" + 
			"        end\r\n" + 
			"    ), 0) as amountUnit,\r\n" + 
			"    COALESCE(SUM(\r\n" + 
			"        case \r\n" + 
			"            when\r\n" + 
			"\r\n" + 
			"	pbsd.bunker_type_id in ('BT013') then -(ABS(pbsd.amount_usd)) \r\n" + 
			"            when pbsd.bunker_type_id not in ('BT005','BT006','BT004','BT015') then pbsd.amount_usd \r\n" + 
			"            else pbsd.amount_usd \r\n" + 
			"        end\r\n" + 
			"    ), 0) as total,\r\n" + 
			"    COALESCE(SUM(pbsd.market_rate), 0) as marketRateDtl,\r\n" + 
			"    '' as bwPlattsPort\r\n" + 
			"from po_bunker_supplied_dtl pbsd\r\n" + 
			"inner join po_bunker_supplied pbs \r\n" + 
			"    on pbs.purchase_order_no = pbsd.purchase_order_no\r\n" + 
			"inner join bunker_quotation bqh \r\n" + 
			"    on bqh.request_no = pbs.request_no\r\n" + 
			"left join bunker_quotation_dtl bqd \r\n" + 
			"    on bqd.request_no = bqh.request_no \r\n" + 
			"   and bqd.supplier_quot_id = bqh.bunker_quot_id  \r\n" + 
			"   and bqd.bunker_type_id = pbsd.bunker_type_id\r\n" + 
			"left join bunker_request_dtl brd \r\n" + 
			"    on brd.request_id = pbs.request_no \r\n" + 
			"   and brd.bunker_type_id = bqd.bunker_type_id\r\n" + 
			"inner join bunker_type b \r\n" + 
			"    on b.bunker_id::text = bqd.bunker_type_id::text\r\n" + 
			"where pbs.purchase_order_no = ?\r\n" + 
			"  and bqh.status = 'Approved'";
	public static String getExcelExportData = " with poDtlVLSFO as ( "
			+ "select pbsd.purchase_order_no,pbsd.bunker_type_id,sum(brd.quantity) as quantity,sum(quantity_delivered) as quantityDelivered, sum(bqd.rate_usd) rateUSD, sum(amount_local) as amountLocal,sum(amount_usd) as amountUSD  "
			+ "from po_bunker_supplied_dtl pbsd  "
			+ "inner join po_bunker_supplied pbs on pbs.purchase_order_no=pbsd.purchase_order_no "
			+ "inner join bunker_quotation bq on bq.request_no=pbs.request_no and bq.status='Approved' "
			+ "inner join bunker_quotation_dtl bqd on bqd.supplier_quot_id=bq.bunker_quot_id and bqd.request_no=pbs.request_no and bqd.bunker_type_id=pbsd.bunker_type_id and bqd.active='Y' "
			+ "inner join bunker_request  br on br.request_id=pbs.request_no  "
			+ "inner join bunker_request_dtl  brd on brd.request_id=br.request_id and brd.bunker_type_id=pbsd.bunker_type_id "
			+ "where pbsd.bunker_type_id in ('BT002','BT010','BT012','BT001','BT009','BT011','BT019') "
			+ "group by pbsd.purchase_order_no,pbsd.bunker_type_id,brd.quantity,quantity_delivered,amount_local,amount_usd order by pbsd.purchase_order_no "
			+ "), "
			+ "poDtlOther as ( "
			+ "select pbsd.purchase_order_no,pbsd.bunker_type_id,sum(brd.quantity) as quantity,sum(quantity_delivered) as quantityDelivered,sum(bqd.rate_usd) rateUSD, sum(amount_local) as amountLocal,sum(amount_usd) as amountUSD  "
			+ "from po_bunker_supplied_dtl pbsd  "
			+ "inner join po_bunker_supplied pbs on pbs.purchase_order_no=pbsd.purchase_order_no "
			+ "inner join bunker_quotation bq on bq.request_no=pbs.request_no and bq.status='Approved' "
			+ "inner join bunker_quotation_dtl bqd on bqd.supplier_quot_id=bq.bunker_quot_id and bqd.request_no=pbs.request_no and bqd.bunker_type_id=pbsd.bunker_type_id and bqd.active='Y' "
			+ "inner join bunker_request  br on br.request_id=pbs.request_no  "
			+ "inner join bunker_request_dtl  brd on brd.request_id=br.request_id and brd.bunker_type_id=pbsd.bunker_type_id "
			+ "where pbsd.bunker_type_id not in ('BT002','BT010','BT012','BT001','BT009','BT011','BT019') "
			+ "group by pbsd.purchase_order_no,pbsd.bunker_type_id,brd.quantity,quantity_delivered,bqd.rate_usd,amount_local,amount_usd order by pbsd.purchase_order_no "
			+ ") "
			+ "select pbs.purchase_ref_no, to_char(br.request_date,'DD/MM/YYYY') as orderDate,vm.vendor_name as trader, vm.vendor_name as supplier,vm1.vessel_name as vesselName, case when po1.bunker_type_id in  ('BT002','BT012','BT001','BT009','BT011','BT019') then 'VLSFO' when po1.bunker_type_id in  ('BT010') then 'LSMGO' else 'Others' end as bunkerType ,pbs.supplied_port  as port, pbs.voyage_id as voyageId, coalesce(to_char(pbs.purchase_order_dt,'DD/MM/YYYY'),'') as supplyDate, coalesce(po1.quantity,0) as nomQuantity, coalesce(po1.quantityDelivered,0) as delQuantity, coalesce(po1.rateUSD,0) rateUSD, coalesce(po1.amountUSD,0) as vlsfoValue, coalesce(po2.amountUSD,0) as otherCost, coalesce((ABS(po1.amountUSD) - ABS(coalesce(po2.amountUSD,0))),0) as totalBunCost,coalesce(pbs.remarks,'') as invoiceNo,coalesce(TO_CHAR(pbs.purchase_order_dt, 'Month'),'') fixtureMont,coalesce(pbs.market_rate,0) as plattBW,coalesce(pbs.port_sub_field,'') as port_sub_field "
			+ "from po_bunker_supplied pbs  "
			+ "inner join bunker_request br on br.request_id=pbs.request_no  "
			+ "inner join vendor_master vm on vm.vendor_code=pbs.supplier_id  "
			+ "inner join vessel_master vm1 on vm1.vessel_code=pbs.vessel_id  "
			+ "left join poDtlVLSFO po1 on po1.purchase_order_no=pbs.purchase_order_no "
			+ "left join poDtlOther po2 on po2.purchase_order_no=pbs.purchase_order_no order by pbs.purchase_ref_no ";

	public final static String GET_PO_DETAIL_FEEDBACK = " select to_char(purchase_order_dt,'DD/MM/YYYY') as supplied_dt,string_agg(bt.bunker_description,', ') fuel_type,string_agg(pbsd.quantity_delivered::text,', ') supplied_qty, vm.vessel_code, vm.vessel_name,vm.vessel_email_id,vm2.vendor_name from po_bunker_supplied pbs "
			+ " left join po_bunker_supplied_dtl pbsd on pbsd.purchase_order_no=pbs.purchase_order_no and pbsd.bunker_type_id in ('BT002','BT010','BT001','BT012','BT019') "
			+ " left join bunker_type bt on bt.bunker_id=pbsd.bunker_type_id "
			+ " left join vessel_master vm on vm.vessel_code=pbs.vessel_id"
			+ " left join vendor_master vm2 on vm2.vendor_code=pbs.supplier_id "
			+ " where pbs.purchase_order_no=? group by pbs.purchase_order_no,vm.vessel_code, vm.vessel_name,vm2.vendor_name ";

	public final static String GET_MAIL_SENT_INVOICE_SEQ = " select nextVal('mail_sent_bunker_feedback_seq') as SEQ_NO";
	
	public final static String INSERT_MAIL_SENT_INVOICE = "insert into mail_sent_bunker_feedback (MAIL_SENT_ID,po_number,SEND_DT,SEND_BY,FROM_EMAIL_ID,TO_EMAIL_ID,ATTACHED_TYPE ) "
			+ " values (?,?,now(),?,?,?,?)";
	
	public final static String UPDATE_MAIL_SENT_INVOICE = "update mail_sent_bunker_feedback set SENT_DT = now(),error_log='SENT SUCCESS' where MAIL_SENT_ID = ?";
	
	public final static String UPDATE_MAIL_ERROR_INVOICE = "update mail_sent_bunker_feedback set error_log = ? where MAIL_SENT_ID = ?";

	public final static String INSERT_FEEDBACK = "INSERT INTO po_bunker_supplied_feedback (purchase_order_no, point_one, point_two, point_three, point_four, point_five, point_six, point_seven, point_eight, point_nine, point_ten, barge, captain_name, captain_rank, remarks, status, created_by, created_dt, modified_by, modified_dt) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, true, ?, now(), '', null) ";

	public static final String CHECK_PO_FEEDBACK_EXIST = "select count(*) from po_bunker_supplied_feedback where purchase_order_no=?";

	public static final String get_feedback_detail = " SELECT purchase_order_no, point_one, point_two, point_three, point_four, point_five, point_six, point_seven, point_eight, point_nine, point_ten, remarks, status,captain_name,captain_rank,barge  FROM po_bunker_supplied_feedback where purchase_order_no=? order by created_dt desc limit 1; ";


	
	public final static String getSupplierFeedbackList = " SELECT PURCHASE_ORDER_NO as purchaseOrderNo,sum(bqd.quantity) as initial,PURCHASE_REF_NO AS bunkerConf,pbs.PHYSICAL_SUPPLIER as phySupplier, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, "
			+ " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, SUPPLIER_ID as supplierCode, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, (SELECT coalesce(vessel_email_id,'') FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vesselemailID, "
			+ " (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, VESSEL_ID as vesselId, VOYAGE_ID AS voyage, SUPPLIED_PORT AS port,(select STRING_AGG (bt.bunker_description, ', ') from po_bunker_supplied_dtl pod "
			+ " left join bunker_type bt on bt.bunker_id=pod.bunker_type_id where purchase_order_no=pbs.purchase_order_no) bunkerType,(select coalesce(sum(QUANTITY),0) from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no) as quantity,"
			+ " (select coalesce(sum(quantity_delivered),0) from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no) as quantityDelivered,(select coalesce(sum(AMOUNT_USD),0) from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no ) as amount,"
			+ " (select coalesce(sum(RATE_LOCAL_CUR ):: DECIMAL(9,4),'0') from bunker_quotation_dtl WHERE BUNKER_TYPE_ID in (select distinct bunker_type_id  from po_bunker_supplied_dtl  where quantity!=0 and purchase_order_no=pbs.purchase_order_no) and SUPPLIER_QUOT_ID=bca.BUN_QUO_NO) as price,"
			+ " pbs.bnd_no,(select count(*) from mail_sent_bunker_feedback msbf where msbf.po_number=pbs.PURCHASE_ORDER_NO) feedbackMailCount, (select count(*) from po_bunker_supplied_feedback pbsf where pbsf.purchase_order_no=pbs.PURCHASE_ORDER_NO) feedbackSubmitCount,"
			+ " (select to_char(msbf.sent_dt,'dd/mm/yyyy') from mail_sent_bunker_feedback msbf where msbf.po_number=pbs.purchase_order_no and msbf.error_log='SENT SUCCESS' order by msbf.mail_sent_id desc limit 1) as feedback_date, "
			+ " (select em.emp_name from mail_sent_bunker_feedback msbf inner join employee_master em on em.emp_id=msbf.send_by where msbf.po_number=pbs.purchase_order_no and msbf.error_log='SENT SUCCESS' order by msbf.mail_sent_id desc limit 1) as feedback_sentBy "
			+ " FROM po_bunker_supplied pbs inner join bunkerconfirm_approve bca on bca.BUN_REF_NO = pbs.PURCHASE_REF_NO "
			+ " inner join bunker_request_dtl bqd on pbs.request_no = bqd.request_id "
			+ " inner join mail_sent_bunker_feedback msbf on msbf.po_number = pbs.purchase_order_no and msbf.error_log='SENT SUCCESS' "
			+ " where pbs.purchase_order_no not in (select pbsf.purchase_order_no from po_bunker_supplied_feedback pbsf) "
			+ " group by PURCHASE_ORDER_NO,PHYSICAL_SUPPLIER,PURCHASE_REF_NO,PURCHASE_ORDER_DT,REQUEST_NO,BUN_QUO_NO,VESSEL_ID,VOYAGE_ID,remarks,VERIFY_REMARKS,VERIFY_FLAG,SUPPLIED_PORT order by right(purchase_ref_no,5)::int desc ";   
             	 
	
	public final static String getSupplierFeedbackConfirmList = " SELECT pbs.PURCHASE_ORDER_NO as purchaseOrderNo,sum(bqd.quantity) as initial,PURCHASE_REF_NO AS bunkerConf,pbs.PHYSICAL_SUPPLIER as phySupplier, "
			+ "TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, SUPPLIER_ID as supplierCode, "
			+ "TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, (SELECT coalesce(vessel_email_id,'') FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vesselemailID, (SELECT vessel_name "
			+ "FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, VESSEL_ID as vesselId, VOYAGE_ID AS voyage, SUPPLIED_PORT AS port,(select STRING_AGG (bt.bunker_description, ', ') "
			+ "from po_bunker_supplied_dtl pod left join bunker_type bt on bt.bunker_id=pod.bunker_type_id where purchase_order_no=pbs.purchase_order_no) bunkerType,(select coalesce(sum(QUANTITY),0) "
			+ "from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no) as quantity, (select coalesce(sum(quantity_delivered),0) from po_bunker_supplied_dtl "
			+ "where purchase_order_no=pbs.purchase_order_no) as quantityDelivered,(select coalesce(sum(AMOUNT_USD),0) from po_bunker_supplied_dtl where purchase_order_no=pbs.purchase_order_no ) as amount, "
			+ "(select coalesce(sum(RATE_LOCAL_CUR ):: DECIMAL(9,4),'0') from bunker_quotation_dtl WHERE BUNKER_TYPE_ID in (select distinct bunker_type_id  from po_bunker_supplied_dtl "
			+ " where quantity!=0 and purchase_order_no=pbs.purchase_order_no) and SUPPLIER_QUOT_ID=bca.BUN_QUO_NO) as price, pbs.bnd_no,(select count(*) from mail_sent_bunker_feedback msbf "
			+ "where msbf.po_number=pbs.PURCHASE_ORDER_NO) feedbackMailCount, (select count(*) from po_bunker_supplied_feedback pbsf where pbsf.purchase_order_no=pbs.PURCHASE_ORDER_NO) feedbackSubmitCount, "
			+ "(select to_char(pbsf.created_dt,'dd/mm/yyyy') from po_bunker_supplied_feedback pbsf where pbsf.purchase_order_no=pbs.purchase_order_no and  pbsf.status=true order by pbsf.created_dt  desc limit 1) as feedback_submitted_date, "
			+ "(select pbsf.captain_name  from po_bunker_supplied_feedback pbsf where pbsf.purchase_order_no=pbs.purchase_order_no and  pbsf.status=true order by pbsf.created_dt desc limit 1) as feedback_submitted_by,pbsf.barge,"
			+ " (select (pbsf.point_one::int + pbsf.point_two::int + pbsf.point_three::int + pbsf.point_four::int + pbsf.point_five::int + pbsf.point_six::int + pbsf.point_seven::int + pbsf.point_eight::int + pbsf.point_nine::int + pbsf.point_ten::int)::int  from po_bunker_supplied_feedback pbsf where pbsf.purchase_order_no=pbs.purchase_order_no and  pbsf.status=true order by pbsf.created_dt desc limit 1) as total_rating,"
			+ " (select (pbsf.point_one::int + pbsf.point_two::int + pbsf.point_three::int + pbsf.point_four::int + pbsf.point_five::int + pbsf.point_six::int + pbsf.point_seven::int + pbsf.point_eight::int + pbsf.point_nine::int + pbsf.point_ten::int)::int / 10  from po_bunker_supplied_feedback pbsf where pbsf.purchase_order_no=pbs.purchase_order_no and  pbsf.status=true order by pbsf.created_dt desc limit 1) as average_rating "
			+ " FROM po_bunker_supplied pbs "
			+ " inner join bunkerconfirm_approve bca on bca.BUN_REF_NO = pbs.PURCHASE_REF_NO "
			+ " inner join bunker_request_dtl bqd on pbs.request_no = bqd.request_id "
			+ " inner join mail_sent_bunker_feedback msbf on msbf.po_number = pbs.purchase_order_no and msbf.error_log='SENT SUCCESS' "
			+ " inner join po_bunker_supplied_feedback pbsf on pbsf.purchase_order_no = pbs.purchase_order_no and pbsf.status=true "
			+ " group by pbs.PURCHASE_ORDER_NO,PHYSICAL_SUPPLIER,PURCHASE_REF_NO,PURCHASE_ORDER_DT,REQUEST_NO,BUN_QUO_NO,VESSEL_ID,VOYAGE_ID,pbs.remarks,VERIFY_REMARKS,VERIFY_FLAG,SUPPLIED_PORT,pbsf.barge order by right(purchase_ref_no,5)::int desc ";   
          	  
	public final static String delete_supplier_feedback = " delete from po_bunker_supplied_feedback where purchase_order_no=? ";   
	
	public static String getPurchaseOrderCreatedBy = " select created_by from po_bunker_supplied where purchase_order_no =? ";

	
	public final static String getSupplierMonthlyFeedbackList = " select * from get_supplier_monthly_percent(?,?) ";   
             	 
	public static String INSERT_FILES = "insert into po_bunker_supplied_files(purchase_order_no, file_name, file_path, created_by, created_dt) values(?, ?, ?, ?, now())";
	
	public static String getFileList = "select file_name as filename, purchase_order_no as purchaseOrderNo, file_path as filepath from po_bunker_supplied_files where purchase_order_no = ?";

	public static String DELETE_FILE = "delete from po_bunker_supplied_files where purchase_order_no = ? and upper(file_name) = upper(?) ";

	public static String CHECK_PIN_FILE_EXISTS = "select count(*) from quotation_files where quotation_no = ? and upper(file_name) = upper(?) ";

	public static String GET_PIN_FOR_PO_FILES = "select distinct h.invoice_no as invoiceNo, h.purchase_no as purchaseOrderNo from purchase_invoice_hdr h "
			+ " where h.purchase_no in (select purchase_order_no from po_bunker_supplied_files) order by h.purchase_no, h.invoice_no ";

	public static String GET_PIN_FOR_PO_FILES_BY_PO = "select distinct h.invoice_no as invoiceNo, h.purchase_no as purchaseOrderNo from purchase_invoice_hdr h "
			+ " where h.purchase_no = ? and h.purchase_no in (select purchase_order_no from po_bunker_supplied_files) order by h.purchase_no, h.invoice_no ";
	
          	  
}
