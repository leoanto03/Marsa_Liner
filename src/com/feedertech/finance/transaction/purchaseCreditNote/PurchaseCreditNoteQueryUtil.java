package com.feedertech.finance.transaction.purchaseCreditNote;

public class PurchaseCreditNoteQueryUtil {

	public static final String sGetAcctHeadDropDown = " select ACCT_HEAD_CODE as id, ACCT_HEAD_CODE||'-'||VENDOR_NAME as text,VENDOR_CURR_CODE as currencyCode , COALESCE(VENDOR_EXG_RATE,1.0) as exchangeRate from vendor_master order by VENDOR_NAME ";

	public static final String sgetSupplierCurExg = " select COALESCE(VENDOR_CURR_CODE,'USD') as currencyCode , COALESCE(VENDOR_EXG_RATE,1.0) as exchangeRate from vendor_master where ACCT_HEAD_CODE =? ";

	public static final String sGetInvoiceNumber = " select INVOICE_NO,TO_CHAR(INVOICE_DT,'DD-MM-YYYY') as INVOICE_DT from PURCHASE_INVOICE_HDR   where SUPPLIER = ? union select invoice_no,TO_CHAR(INVOICE_DT,'DD-MM-YYYY') as INVOICE_DT from VOYAGE_PROVI_ALLOC  where SUPPLIER = ? order by INVOICE_NO desc";

	public static final String sGetCreditNoteList = "  SELECT CREDITNOTE_NO,CREDITNOTE_DATE,PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO, APPROVE_STATUS,LOCATION, COMPANY_NAME,  CR_AMOUNT,CR_AMOUNTUSD, fileexist, " + 
			"  ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView,createdby,approvedby FROM ( " + 
			"with filecount as ( " + 
			"  select quotation_no,count(*) filecount from quotation_files where quotation_no  in (select PUR_CREDITNOTE_NO from PURCHASE_CREDITNOTE_hdr ) group by quotation_no " + 
			"  ) " + 
			"select cn.PUR_CREDITNOTE_NO CREDITNOTE_NO,  " + 
			"   to_char(CN.PUR_CREDITNOTE_DATE, 'dd/mm/yyyy') CREDITNOTE_DATE,  buss.VENDOR_NAME PAYER_SHORT_NAME,  " + 
			" CN.PUR_CREDITNOTE_PURCHASE_NO CREDITNOTE_INVOICE_NO,  " + 
			" CN.approve_status,c.location, c.company_name, SUM(PUR_CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(PUR_CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code  " + 
			" ,case when coalesce(filecount,0) >0 then true else false end as fileexist,get_empname(pur_created_by) as createdby,get_empname(pur_approved_by) as approvedby " + 
			" from PURCHASE_CREDITNOTE_hdr cn LEFT JOIN PURCHASE_CREDITNOTE_dtl CND ON  CND.PUR_CREDITNOTE_NO = CN.PUR_CREDITNOTE_NO  " + 
			"  LEFT JOIN vendor_master buss ON buss.acct_head_code=cn.PUR_CREDITNOTE_ACCT_HEAD  " + 
			" LEFT JOIN company_master c ON c.company_code=cn.PUR_COMPANY_CODE  " + 
			" left join filecount on quotation_no=cn.PUR_CREDITNOTE_NO " + 
			"  GROUP BY CN.PUR_CREDITNOTE_NO, PUR_CREDITNOTE_DATE,buss.VENDOR_NAME, CN.PUR_CREDITNOTE_PURCHASE_NO,approve_status,c.location,c.company_name,c.company_code,cn.PUR_CREATED_DATE ,filecount " + 
			" Order by cn.PUR_CREATED_DATE desc " + 
			") t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code  " + 
			" where form_code = ? and user_id = ? and to_char(CREDITNOTE_DATE::date,'YYYY') >=extract('Year' from current_date)::varchar";
	
	public static final String eGetCreditNoteList = " SELECT vm.vendor_name,pur_creditnote_no,TO_CHAR(pur_creditnote_date, 'DD-MM-YYYY') pur_creditnote_date,CASE WHEN uuid IS NULL OR TRIM(uuid) = '' THEN 'N' ELSE 'Y' END AS uuidcheck,"
			+ " CASE WHEN e_inv_dt_submitted IS NOT NULL AND e_inv_dt_submitted <= NOW() - INTERVAL '72 hours' THEN 'Y' ELSE 'N' END AS is72HoursPassed,status,"
			+ " CASE WHEN prod_uuid IS NULL OR TRIM(prod_uuid) = '' THEN 'N' ELSE 'Y' END AS produuidcheck,CASE WHEN prod_e_inv_dt_submitted IS NOT null "
			+ " AND prod_e_inv_dt_submitted <= NOW() - INTERVAL '72 hours' THEN 'Y' ELSE 'N' END AS is72HoursPassedProd,prod_status prodstatus,submissionUid, uuid,"
			+ " prod_submissionUid prodsubmissionUid,prod_uuid produuid,tc_amount  tcamount "
			+ " FROM PURCHASE_CREDITNOTE_hdr  "
			+ " LEFT JOIN vendor_master vm on vm.acct_head_code=pur_creditnote_acct_head "
			+ " WHERE pur_creditnote_no like '%MAPDN25%' "
			+ " and  pur_created_date >= DATE '2025-07-01'  "
			+ " ORDER BY pur_creditnote_date::date desc";
	
	public static final String sGetCreditNoteListall = "  SELECT CREDITNOTE_NO,CREDITNOTE_DATE,PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO, APPROVE_STATUS,LOCATION, COMPANY_NAME,  CR_AMOUNT,CR_AMOUNTUSD, fileexist, " + 
			"  ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView,createdby,approvedby FROM ( " + 
			"with filecount as ( " + 
			"  select quotation_no,count(*) filecount from quotation_files where quotation_no  in (select PUR_CREDITNOTE_NO from PURCHASE_CREDITNOTE_hdr ) group by quotation_no " + 
			"  ) " + 
			"select cn.PUR_CREDITNOTE_NO CREDITNOTE_NO,  " + 
			"   to_char(CN.PUR_CREDITNOTE_DATE, 'dd/mm/yyyy') CREDITNOTE_DATE,  buss.VENDOR_NAME PAYER_SHORT_NAME,  " + 
			" CN.PUR_CREDITNOTE_PURCHASE_NO CREDITNOTE_INVOICE_NO,  " + 
			" CN.approve_status,c.location, c.company_name, SUM(PUR_CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(PUR_CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code  " + 
			" ,case when coalesce(filecount,0) >0 then true else false end as fileexist,get_empname(pur_created_by) as createdby,get_empname(pur_approved_by) as approvedby " + 
			" from PURCHASE_CREDITNOTE_hdr cn LEFT JOIN PURCHASE_CREDITNOTE_dtl CND ON  CND.PUR_CREDITNOTE_NO = CN.PUR_CREDITNOTE_NO  " + 
			"  LEFT JOIN vendor_master buss ON buss.acct_head_code=cn.PUR_CREDITNOTE_ACCT_HEAD  " + 
			" LEFT JOIN company_master c ON c.company_code=cn.PUR_COMPANY_CODE  " + 
			" left join filecount on quotation_no=cn.PUR_CREDITNOTE_NO " + 
			"  GROUP BY CN.PUR_CREDITNOTE_NO, PUR_CREDITNOTE_DATE,buss.VENDOR_NAME, CN.PUR_CREDITNOTE_PURCHASE_NO,approve_status,c.location,c.company_name,c.company_code,cn.PUR_CREATED_DATE ,filecount " + 
			" Order by cn.PUR_CREATED_DATE desc " + 
			") t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code  " + 
			" where form_code = ? and user_id = ?";
	
	
	
	public static final String sGetCreditNoteSearchList = "  SELECT CREDITNOTE_NO,CREDITNOTE_DATE,PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO, APPROVE_STATUS,LOCATION, COMPANY_NAME,  CR_AMOUNT,CR_AMOUNTUSD, fileexist, " + 
			"  ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView,createdby,approvedby FROM ( " + 
			"with filecount as ( " + 
			"  select quotation_no,count(*) filecount from quotation_files where quotation_no  in (select PUR_CREDITNOTE_NO from PURCHASE_CREDITNOTE_hdr ) group by quotation_no " + 
			"  ) " + 
			"select cn.PUR_CREDITNOTE_NO CREDITNOTE_NO,  " + 
			"   to_char(CN.PUR_CREDITNOTE_DATE, 'dd/mm/yyyy') CREDITNOTE_DATE,  buss.VENDOR_NAME PAYER_SHORT_NAME,  " + 
			" CN.PUR_CREDITNOTE_PURCHASE_NO CREDITNOTE_INVOICE_NO,  " + 
			" CN.approve_status,c.location, c.company_name, SUM(PUR_CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(PUR_CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code  " + 
			" ,case when coalesce(filecount,0) >0 then true else false end as fileexist,get_empname(pur_created_by) as createdby,get_empname(pur_approved_by) as approvedby " + 
			" from PURCHASE_CREDITNOTE_hdr cn LEFT JOIN PURCHASE_CREDITNOTE_dtl CND ON  CND.PUR_CREDITNOTE_NO = CN.PUR_CREDITNOTE_NO  " + 
			"  LEFT JOIN vendor_master buss ON buss.acct_head_code=cn.PUR_CREDITNOTE_ACCT_HEAD  " + 
			" LEFT JOIN company_master c ON c.company_code=cn.PUR_COMPANY_CODE  " + 
			" left join filecount on quotation_no=cn.PUR_CREDITNOTE_NO " + 
			"  GROUP BY CN.PUR_CREDITNOTE_NO, PUR_CREDITNOTE_DATE,buss.VENDOR_NAME, CN.PUR_CREDITNOTE_PURCHASE_NO,approve_status,c.location,c.company_name,c.company_code,cn.PUR_CREATED_DATE ,filecount " + 
			" Order by cn.PUR_CREATED_DATE desc " + 
			") t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code  " + 
			" where form_code = ? and user_id = ? and CREDITNOTE_NO=?  ";
	
	public static final String autoGenCreditNoteNo = "select ? || nvl(lpad(to_char(max(to_number("
			+ "substr(PUR_CREDITNOTE_NO,7)))+1), decode(length(to_char(max(to_number("
			+ "substr(PUR_CREDITNOTE_NO,7)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max("
			+ "to_number(substr(PUR_CREDITNOTE_NO,7)))+1))),'0'),'00001') as CREDITNOTE_NO from "
			+ "purchase_creditnote_hdr where PUR_CREDITNOTE_NO like ? ORDER BY CREDITNOTE_NO DESC";

	public static final String autoGenCreditNoteNoDUBAI = "select ? || nvl(lpad(to_char(max(to_number(substr("
			+ "PUR_CREDITNOTE_NO,7)))+1), decode(length(to_char(max(to_number("
			+ "substr(PUR_CREDITNOTE_NO,7)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char"
			+ "(max(to_number(substr(PUR_CREDITNOTE_NO,7)))+1))),'0'),'00001') as CREDITNOTE_NO "
			+ "from purchase_creditnote_hdr	where PUR_CREDITNOTE_NO like ? ORDER BY CREDITNOTE_NO DESC";


	public static final String AUTO_GEN_FOR_PG_CREDITNOTE_NO = "SELECT CASE WHEN MAX(PUR_CREDITNOTE_NO) IS NULL THEN ? ELSE rpad(MAX(PUR_CREDITNOTE_NO),6,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(PUR_CREDITNOTE_NO),7)) as int)+1 as text),5,'0') END AS PUR_CREDITNOTE_NO "
			+ "FROM purchase_creditnote_hdr where PUR_CREDITNOTE_NO like ?";
	
	public static final String AUTO_GEN_FOR_PG_CREDITNOTE_NO_DUBAI ="SELECT CASE WHEN MAX(PUR_CREDITNOTE_NO) IS NULL THEN ? ELSE rpad(MAX(PUR_CREDITNOTE_NO),6,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(PUR_CREDITNOTE_NO),7)) as int)+1 as text),5,'0') END AS PUR_CREDITNOTE_NO "
			+ "FROM purchase_creditnote_hdr where PUR_CREDITNOTE_NO like ?";
	
	public static final String saveCreditNoteData = "Insert into purchase_creditnote_hdr (PUR_CREDITNOTE_NO,PUR_CREDITNOTE_DATE,PUR_CREDITNOTE_ACCT_HEAD, "
			+ "PUR_CREDITNOTE_CURRENCY,PUR_CREDITNOTE_RATE,PUR_CREDITNOTE_PURCHASE_NO,PUR_CREDITNOTE_NARRATION,"
			+ "PUR_COMPANY_CODE,PUR_CREATED_BY,PUR_CREATED_DATE,Approve_status,PUR_CN_VOYAGE,bc_amount,tc_amount,main_acct_head_code,main_sub_group_code,PUR_CN_REF_NO,ref_no,local_amt_aed) "
			+ " values (?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?)";
	public static final String saveCreditNoteData_owner = "Insert into purchase_creditnote_hdr (PUR_CREDITNOTE_NO,PUR_CREDITNOTE_DATE,PUR_CREDITNOTE_ACCT_HEAD, "
			+ "PUR_CREDITNOTE_CURRENCY,PUR_CREDITNOTE_RATE,PUR_CREDITNOTE_PURCHASE_NO,PUR_CREDITNOTE_NARRATION,"
			+ "PUR_COMPANY_CODE,PUR_CREATED_BY,PUR_CREATED_DATE,Approve_status,PUR_CN_VOYAGE,bc_amount,tc_amount,"
			+ "main_acct_head_code,main_sub_group_code,PUR_CN_REF_NO) "
			+ " values (?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?)";

	public static final String sGetLocationWithInvoiceNo = "select COUNTRY as LOCATION FROM COMPANY_MASTER where COMPANY_CODE=?";

	public static final String saveCreditNoteDetailData = " INSERT INTO purchase_creditnote_dtl(PUR_CREDITNOTE_NO,PUR_CREDITNOTE_ACCT_HEAD,PUR_CREDITNOTE_CURRENCY,PUR_CREDITNOTE_RATE, "
			+ " PUR_CREDITNOTE_AMOUNT,PUR_CREDITNOTE_NARRATION,PUR_CREDITNOTE_AMOUNTUSD,PUR_CREDITNOTE_SLNO ,PUR_CREDITNOTE_SUB_GRP_CODE ,sub_account_code,EMPLOYEE,PORT,AGENT , "
			+ " LOCATION,CUSTOMER ,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE ,DEPARTMENT, "
			+ " VOYAGE,VESSEL,SECTOR,company_code,ref_no,local_amt_aed)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	public static final String saveCreditNoteDetailData_owner = " INSERT INTO purchase_creditnote_dtl(PUR_CREDITNOTE_NO,PUR_CREDITNOTE_ACCT_HEAD,PUR_CREDITNOTE_CURRENCY,PUR_CREDITNOTE_RATE, "
			+ " PUR_CREDITNOTE_AMOUNT,PUR_CREDITNOTE_NARRATION,PUR_CREDITNOTE_AMOUNTUSD,PUR_CREDITNOTE_SLNO ,PUR_CREDITNOTE_SUB_GRP_CODE ,sub_account_code,EMPLOYEE,PORT,AGENT , "
			+ " LOCATION,CUSTOMER ,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE ,DEPARTMENT, "
			+ " VOYAGE,VESSEL,SECTOR,company_code)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String updateStatusCreditNoteTempHdrData = "UPDATE purchase_creditnote_hdr set APPROVE_STATUS=?,PUR_APPROVED_BY=?, PUR_APPROVED_DATE=now() where PUR_CREDITNOTE_NO=? ";

	public static final String GET_CREDIT_HDR_EDIT = " select PUR_CREDITNOTE_NO CREDITNOTE_NO ,TO_CHAR(PUR_CREDITNOTE_DATE,'DD/MM/YYYY') creditNoteDate ,PUR_CREDITNOTE_ACCT_HEAD accountName ,PUR_CREDITNOTE_CURRENCY currencyCode,PUR_CREDITNOTE_RATE exgRate ,PUR_CREDITNOTE_PURCHASE_NO invoiceNo, PUR_CREDITNOTE_NARRATION narration, PUR_COMPANY_CODE companyCode,PUR_COMPANY_CODE company,PUR_CN_VOYAGE voyageId,PUR_CN_REF_NO creditNoteNo,bc_amount bcAmount,tc_amount tcAmount,local_amt_aed as localAmount from PURCHASE_CREDITNOTE_hdr where PUR_CREDITNOTE_NO= ? ";

	public static final String GET_CREDIT_DTL_EDIT = "select PUR_CREDITNOTE_ACCT_HEAD as crdtlAccountHead,PUR_CREDITNOTE_AMOUNT as tcamount,PUR_CREDITNOTE_NARRATION as narration,  "
			+ "PUR_CREDITNOTE_AMOUNTUSD as bcamount,PUR_CREDITNOTE_SLNO as slNo,SUB_ACCOUNT_CODE as subAcctCode,EMPLOYEE as employeeCode,  "
			+ " PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,  "
			+ " QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,DEPARTMENT as departmentCode,pur_creditnote_rate  exchangeRate,PUR_CREDITNOTE_AMOUNT tcAmount,"
			+" PUR_CREDITNOTE_AMOUNTUSD bcAmount,local_amt_aed as localAmount , "
			+ "VOYAGE as voyageCode,VESSEL as vesselCode,SECTOR as sectorCode,company_code as company_id_dtl,pur_creditnote_currency currency FROM PURCHASE_CREDITNOTE_dtl WHERE PUR_CREDITNOTE_NO= ?";

	public static final String UPDATE_CREDIT_HDR = " update purchase_creditnote_hdr set PUR_CREDITNOTE_DATE = to_timestamp(?, 'dd-mm-yy'),PUR_CREDITNOTE_ACCT_HEAD =?,PUR_CREDITNOTE_CURRENCY =?,PUR_CREDITNOTE_RATE =?,PUR_CREDITNOTE_PURCHASE_NO =?,PUR_CREDITNOTE_NARRATION =?,PUR_COMPANY_CODE =?,PUR_MODIFIED_BY=?,PUR_MODIFIED_DATE=current_timestamp,BC_AMOUNT=?,TC_AMOUNT=? ,PUR_CN_VOYAGE=?,PUR_CN_REF_NO =? where PUR_CREDITNOTE_NO = ? ";

	public static final String sDeleteCreditNoteDtl = "delete from purchase_creditnote_dtl where PUR_CREDITNOTE_NO =?";

	public static final String sDeleteCreditNote = "delete from purchase_creditnote_hdr where PUR_CREDITNOTE_NO =?";
	
	public static final String DeleteGL = "delete from general_ledger where particulars =?";


	public static final String selectCreditNoteViewData =""
			+ "select cnhdr.PUR_CREDITNOTE_NO creditNoteCode,TO_CHAR(cnhdr.PUR_CREDITNOTE_DATE,'DD/MM/YYYY') creditNoteDate, "
			+ "			cnhdr.main_acct_head_code as subAccountCode, (select acct_head_name from account_head_master where acct_head_code =cnhdr.main_acct_head_code) as subAcctName, "
			+ "			 vendor.vendor_name accountName,cnhdr.PUR_CREDITNOTE_CURRENCY currencyCode,cnhdr.PUR_CREDITNOTE_RATE exgRate, "
			+ "			 cnhdr.PUR_CREDITNOTE_PURCHASE_NO invoiceNo,invoice_dt invoiceDate,cnhdr.PUR_CREDITNOTE_NARRATION narration,cnhdr.pur_cn_ref_no as partyno, "
			+ "			 comp.COMPANY_CODE companyCode,comp.COMPANY_CODE||'-'||comp.COMPANY_NAME company,comp.CURRENCY as companyCurrency , "
			+ "			 cnhdr.PUR_CN_VOYAGE voyageId,cnhdr.PUR_CN_REF_NO creditNoteNo,get_empname( cnhdr.pur_created_by) as invCreatedUser,cnhdr.tc_amount tcAmount,cnhdr.bc_amount bcAmount,cnhdr.trade_flag as tradeFlag,cnhdr.local_amt_aed as localAmount, "
			+ "                         coalesce(to_char(phm.pur_created_date,'dd/mm/yyyy'),to_char(cnhdr.pur_created_date,'dd/mm/yyyy')) as createdt,to_char(cnhdr.pur_created_date,'dd/mm/yyyy') as posteddate,eis.qr_code_path qrcodepath "
			+ "			  from PURCHASE_CREDITNOTE_hdr cnhdr "
			+ "			 left join purchase_creditnote_hdr_temp phm on phm.pur_creditnote_narration=cnhdr.pur_creditnote_narration "
			+ "			 left join vendor_MASTER vendor on vendor.ACCT_HEAD_CODE = cnhdr.PUR_CREDITNOTE_ACCT_HEAD "
			+ "			 left join VIEW_PCN_INV_NO geninv on geninv.INVOICE_NO = cnhdr.PUR_CREDITNOTE_PURCHASE_NO "
			+ "			 left join company_master comp on comp.company_code = cnhdr.PUR_COMPANY_CODE "
			+ "          left join E_INVOICE_SUBMISSION eis on eis.invoice_no =cnhdr.pur_creditnote_no where cnhdr.PUR_CREDITNOTE_NO= ?";
	
	/*public static final String selectCreditNoteViewData =  "with a as(select PUR_CREDITNOTE_NO creditNoteCode,TO_CHAR(PUR_CREDITNOTE_DATE,'DD/MM/YYYY') creditNoteDate, "
			+ "main_acct_head_code as subAccountCode, (select acct_head_name from account_head_master where acct_head_code =main_acct_head_code) as subAcctName, "
			+ "vendor.vendor_name accountName, PUR_CREDITNOTE_CURRENCY currencyCode,PUR_CREDITNOTE_RATE exgRate, "
			+ "PUR_CREDITNOTE_PURCHASE_NO invoiceNo,  invoice_dt invoiceDate, PUR_CREDITNOTE_NARRATION narration,pur_cn_ref_no as partyno, "
			+ "comp.COMPANY_CODE companyCode,comp.COMPANY_NAME company,comp.CURRENCY as companyCurrency , "
			+ "PUR_CN_VOYAGE voyageId,PUR_CN_REF_NO creditNoteNo,get_empname(pur_created_by) as invCreatedUser,tc_amount tcAmount,bc_amount bcAmount from PURCHASE_CREDITNOTE_hdr cnhdr "
			+ "left join vendor_MASTER vendor on vendor.ACCT_HEAD_CODE = cnhdr.PUR_CREDITNOTE_ACCT_HEAD "
			+ "left join VIEW_PCN_INV_NO geninv on geninv.INVOICE_NO = cnhdr.PUR_CREDITNOTE_PURCHASE_NO "
			+ "left join company_master comp on comp.company_code = cnhdr.PUR_COMPANY_CODE where PUR_CREDITNOTE_NO= ? ) "
			+ ",b as ( "
			+ "select b.PUR_CREDITNOTE_NO ,string_agg(distinct pm.payer_name,' , ') as payerName from PURCHASE_CREDITNOTE_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "where  b.PUR_CREDITNOTE_NO in ( select PUR_CREDITNOTE_NO from a ) and not null_or_empty(b.sub_account_code) group by b.PUR_CREDITNOTE_NO,pm.payer_name "
			+ ") "
			+ "select a.*,payerName from a left join b on a.creditNoteCode= b.PUR_CREDITNOTE_NO";*/

	/*public static final String selectCrediteDetailViewData = "select cndtl.PUR_CREDITNOTE_ACCT_HEAD as crdtlAccountHead, ahm.ACCT_HEAD_NAME as accountHeadName,PUR_CREDITNOTE_AMOUNT as tcamount,PUR_CREDITNOTE_NARRATION as narration, "
			+ " PUR_CREDITNOTE_AMOUNTUSD as bcamount,PUR_CREDITNOTE_SLNO as slNo, cndtl.SUB_ACCOUNT_CODE as subAcctCode, (coalesce(mlo.mlo_name,ven.vendor_name,payer.payer_name,stf.name,'')) as subAcctName,  "
			+ " EMPLOYEE as employeeCode,  "
			+ " PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode,   "
			+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, QUANTITY_FO as quantityFO,  "
			+ " PORT_SEQUENCE as portSequence,DEPARTMENT as departmentCode,VOYAGE as voyageCode,VESSEL as vesselCode,vess.VESSEL_NAME as vesselName,SECTOR as sectorCode, sect.SECTOR_NAME as sectorName,GET_COMPANY_MASTER(company_code) as company_id_dtl  "
			+ " 	FROM PURCHASE_CREDITNOTE_dtl cndtl  left join account_head_master ahm on ahm.ACCT_HEAD_CODE = cndtl.PUR_CREDITNOTE_ACCT_HEAD  "
			+ " left join mlo_master mlo on mlo.acct_head_code = cndtl.SUB_ACCOUNT_CODE   "
			+ " left join vendor_master ven on ven.acct_head_code = cndtl.SUB_ACCOUNT_CODE   "
			+  "left join staff_master stf on stf.acct_code = cndtl.SUB_ACCOUNT_CODE "        
			+ " left join payer_master payer on payer.acct_head_code = cndtl.SUB_ACCOUNT_CODE  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = cndtl.VESSEL  "
			+ " LEFT JOIN Sector_Master sect on sect.Sector_Code = cndtl.SECTOR WHERE cndtl.PUR_CREDITNOTE_NO =? ";*/
	
	public static final String selectCrediteDetailViewData =  "select cndtl.PUR_CREDITNOTE_ACCT_HEAD as crdtlAccountHead, "
			+ "cndtl.PUR_CREDITNOTE_ACCT_HEAD||'-'||ahm.ACCT_HEAD_NAME as accountHeadName,PUR_CREDITNOTE_AMOUNT "
			+ " as tcamount,PUR_CREDITNOTE_NARRATION as narration,        "
  + " PUR_CREDITNOTE_AMOUNTUSD as bcamount,PUR_CREDITNOTE_SLNO as slNo, cndtl.SUB_ACCOUNT_CODE as subAcctCode, "
  + " cndtl.SUB_ACCOUNT_CODE||'-'||(coalesce(mlo.mlo_name,ven.vendor_name,payer.payer_name,stf.name,'')) as subAcctName,   "      
 + " EMPLOYEE as employeeCode,   "      
 + " PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode,       "   
 + " DESIGNATION as designationCode,cndtl.COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
 + " QUANTITY_FO as quantityFO,      "  
 + " PORT_SEQUENCE as portSequence,cndtl.DEPARTMENT as departmentCode,VOYAGE as voyageCode,VOYAGE as voyageCode1,VESSEL as vesselCode,PORT as portCode1, "
 + " vess.VESSEL_NAME as vesselName,SECTOR as sectorCode, sect.SECTOR_NAME as sectorName,cndtl.company_code||'-'||GET_COMPANY_MASTER(cndtl.company_code) "
 + "  as company_id_dtl,pur_creditnote_currency currencyCode,pur_creditnote_rate exchangeRate,local_amt_aed as localAmount         "
  + "	FROM PURCHASE_CREDITNOTE_dtl cndtl  left join account_head_master ahm on ahm.ACCT_HEAD_CODE = cndtl.PUR_CREDITNOTE_ACCT_HEAD     "    
+ "  left join mlo_master mlo on mlo.acct_head_code = cndtl.SUB_ACCOUNT_CODE   "       
 + " left join vendor_master ven on ven.acct_head_code = cndtl.SUB_ACCOUNT_CODE    "
 + " left join staff_master stf on stf.acct_code = cndtl.SUB_ACCOUNT_CODE         " 
 + " left join payer_master payer on payer.acct_head_code = cndtl.SUB_ACCOUNT_CODE  LEFT JOIN VESSEL_MASTER vess on "
 + " vess.vessel_code = cndtl.VESSEL       "  
 + " LEFT JOIN Sector_Master sect on sect.Sector_Code = cndtl.SECTOR WHERE cndtl.PUR_CREDITNOTE_NO = ? ";

	public static final String saveCreditNoteMainHdrDataSign = "INSERT INTO CREDITNOTE_HDR (CREDITNOTE_NO, CREDITNOTE_DATE, CREDITNOTE_ACCOUNT_HEAD, "
			+ "CREDITNOTE_CURRENCY, CREDITNOTE_EXCHANGE_RATE, CREDITNOTE_INVOICE_NO,CREDITNOTE_NARRATION, CREATED_BY, CREATED_DATE, MODIFIED_BY, "
			+ "MODIFIED_DATE, APPROVED_BY,APPROVED_DATE,COMPANY_CODE,BC_AMOUNT,TC_AMOUNT)  "
			+ "SELECT CREDITNOTE_NO, CREDITNOTE_DATE, CREDITNOTE_ACCOUNT_HEAD, CREDITNOTE_CURRENCY, CREDITNOTE_EXCHANGE_RATE, "
			+ "CREDITNOTE_INVOICE_NO,CREDITNOTE_NARRATION, CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE, ?, current_timestamp, COMPANY_CODE,BC_AMOUNT,TC_AMOUNT "
			+ "FROM CREDITNOTE_TEMP_HDR WHERE CREDITNOTE_NO=? ";

	public static final String GET_CREDIT_HDR_FOR_GI_INSERT = " select CH.CREDITNOTE_NO creditNoteCode,TO_CHAR(CH.CREDITNOTE_DATE,'DD/MM/YYYY') creditNoteDate, "
			+ " CH.CREDITNOTE_ACCOUNT_HEAD accountName ,CH.CREDITNOTE_CURRENCY currencyCode,CH.CREDITNOTE_EXCHANGE_RATE exgRate , "
			+ " CH.CREDITNOTE_INVOICE_NO invoiceNo, CH.CREDITNOTE_NARRATION narration, CH.COMPANY_CODE companyCode, "
			+ " coalesce(sum(CD.CREDITNOTE_AMOUNT),0) creditAmount,coalesce(sum(CD.CREDITNOTE_AMOUNTUSD),0) creditAmountUSD "
			+ " from creditnote_hdr CH LEFT JOIN creditnote_dtl CD on CD.CREDITNOTE_NO = CH.CREDITNOTE_NO "
			+ " where CH.CREDITNOTE_NO= ? group by CH.CREDITNOTE_NO,CH.CREDITNOTE_DATE,CH.CREDITNOTE_ACCOUNT_HEAD, "
			+ " CH.CREDITNOTE_CURRENCY,CH.CREDITNOTE_EXCHANGE_RATE,CH.CREDITNOTE_INVOICE_NO,CH.CREDITNOTE_NARRATION,CH.COMPANY_CODE ";

	// public static final String selectVoyageVesselByInvoice =
	// "select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a,
	// singleinvoice_bl_dtl b, vessel_master c where b.vessel = c.vessel_code
	// and a.invoice_no = b.invoice_no and a.invoice_no=?";

	public static final String selectVoyageVesselByInvoice = " select invoiceno,voyage,  vessel_name from (select INVOICE_NO  invoiceno,PUR_CN_VOYAGE voyage,VM.VESSEL_NAME vessel_name "
			+ " from vendor_master vmm INNER JOIN  VIEW_PCN_INV_NO SH ON vmm.acct_head_code = sh.ACCT_HEAD_CODE  "
			+ " INNER JOIN PURCHASE_CREDITNOTE_hdr pch ON  pch.PUR_CREDITNOTE_PURCHASE_NO=INVOICE_NO "
			+ " LEFT JOIN voyage v ON v.voyage_id=PCH.PUR_CN_VOYAGE "
			+ " LEFT JOIN VESSEL_MASTER VM ON VM.VESSEL_CODE=V.VESSEL_ID ) t where   invoiceno = ? ";
	
	
	public static String GetInvoiceAddresList =  " select invoiceno,InvoiceDate,slInvLocation,get_company_master_name(slInvLocation) companyName,company_name as officeName,ADDRESS1,ADDRESS2,faxno,officeTelephone,CURRENCY,EXCHANGE_RATE,TOTAL,AMTTOTAL,agent,customer,emp_name as invCreatedUser "+
			 "   from (select pur_creditnote_no as invoiceno, TO_CHAR(pur_creditnote_date,'DD-MM-YYYY') as InvoiceDate,pur_company_code as slInvLocation,   "+
			 "  company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone,   "+
			 "  sh.pur_creditnote_CURRENCY as CURRENCY,sh.pur_creditnote_RATE as EXCHANGE_RATE,round(bc_amount::decimal,2) as  total,round(tc_amount::decimal,2) as  amttotal, GET_COMPANY_NAME(v.company_code)  customer, v.company_code  as agent,v.company_code,e.emp_name "+ 
			 "  from vbusiness_associate v,purchase_creditnote_hdr SH, employee_master e where e.emp_id = SH.pur_created_by  and v.acct_head_code = pur_creditnote_acct_head) temp where   invoiceno = ? "; 

	public static String getCompanyAddres = " select LOCATION as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "+  
	"  fax_no as footerfaxno,email as footermail ,c.COMPANY_CODE as locationId, SUBSTR(pur_creditnote_no, 0, 4)  as invoiceId   "+
  " from PURCHASE_CREDITNOTE_hdr g, company_master c where  g.pur_COMPANY_CODE=c.COMPANY_CODE and pur_creditnote_no= ? ";

	
	public static final String ADD_JOURNAL_VOUCHER_HEADER = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?) ";
	
	public static final String ADD_JOURNAL_VOUCHER_DTL = " INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, "
			+ " COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,ASSET_CODE)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String UPDATE_JVNO_PCN_HDR = " UPDATE PURCHASE_CREDITNOTE_hdr SET JV_NO = ? WHERE PUR_CREDITNOTE_NO=? ";
	
	
	public static String GET_Purchase="select pur_creditnote_no as id,pur_creditnote_no as text from PURCHASE_CREDITNOTE_hdr";

	public static String GET_REF_NO_FEEDER = "select replace( 'GPCN18' || to_char( COALESCE(max(substr(REF_NO,7,5)):: int ,0) +1,'00000'),' ','') from PURCHASE_CREDITNOTE_hdr where REF_NO like 'GPCN18%'";

//	public static String GET_REF_NO_OWNERS = "select replace( 'OPIN16' || to_char( nvl(max(substr(REF_NO,7,5)),0) +1,'00000'),' ','') from PURCHASE_INVOICE_HDR where substr(REF_NO,0,6) like 'OPIN16%'";
	
	public static String GET_REF_NO_OWNERS = "select replace( 'OPCN18' || to_char( COALESCE(max(substr(REF_NO,7,5))::int,0) +1,'00000'),' ','') from PURCHASE_CREDITNOTE_hdr where REF_NO like 'OPCN18%'";

	public static String GET_REVERSE_LIST = "select pur_creditnote_no as id,pur_creditnote_no as text from purchase_creditnote_hdr where (reverse_pcn is null or reverse_pcn!='Y')";
	
	public static String GET_PCN_STATUS = "select COALESCE(REVERSE_PCN,'N') as ReverseBr from purchase_creditnote_hdr WHERE pur_creditnote_no = ?";
	
	public static String get_pcn_date = "select to_char(pur_creditnote_date,'dd/mm/yyyy') as invoicedate from purchase_creditnote_hdr WHERE pur_creditnote_no =?";

	
	public static String UPDATE_PCN_STATUS = "update purchase_creditnote_hdr set REVERSE_PCN = 'Y' WHERE pur_creditnote_no = ?";
	
	public static String UPDATE_ACTUALNO_PCN_HDR = "update purchase_creditnote_hdr set actual_pcn_no = ? WHERE pur_creditnote_no = ?";

	public static String GET_REVERSE_LIST_FOR_AGENTS= ""
			+ "select id,text,t.company_code from (select cn.PUR_CREDITNOTE_NO as id,cn.PUR_CREDITNOTE_NO as text,c.company_code from PURCHASE_CREDITNOTE_hdr cn "
			+ "			LEFT JOIN company_master c ON c.company_code=cn.PUR_COMPANY_CODE where (cn.reverse_pcn is null or cn.reverse_pcn!='Y') order by cn.PUR_CREDITNOTE_NO desc) t "
			+ "			inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code "
			+ "			where form_code = 'F0312' and user_id = ?";
	
	public static final String AUTO_GEN_FOR_PG_CREDITNOTE_NO_DRAFT = "SELECT CASE WHEN MAX(PUR_CREDITNOTE_NO) IS NULL THEN ? ELSE rpad(MAX(PUR_CREDITNOTE_NO),6,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(PUR_CREDITNOTE_NO),7)) as int)+1 as text),5,'0') END AS PUR_CREDITNOTE_NO "
			+ "FROM purchase_creditnote_hdr_temp where PUR_CREDITNOTE_NO like ?";
	
	public static final String AUTO_GEN_FOR_PG_CREDITNOTE_NO_DRAFT_DUBAI ="SELECT CASE WHEN MAX(PUR_CREDITNOTE_NO) IS NULL THEN ? ELSE rpad(MAX(PUR_CREDITNOTE_NO),6,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(PUR_CREDITNOTE_NO),7)) as int)+1 as text),5,'0') END AS PUR_CREDITNOTE_NO "
			+ "FROM purchase_creditnote_hdr_temp where PUR_CREDITNOTE_NO like ?";
	
	public static final String saveCreditNoteData_Draft = "Insert into purchase_creditnote_hdr_temp (PUR_CREDITNOTE_NO,PUR_CREDITNOTE_DATE,PUR_CREDITNOTE_ACCT_HEAD, "
			+ "PUR_CREDITNOTE_CURRENCY,PUR_CREDITNOTE_RATE,PUR_CREDITNOTE_PURCHASE_NO,PUR_CREDITNOTE_NARRATION,"
			+ "PUR_COMPANY_CODE,PUR_CREATED_BY,PUR_CREATED_DATE,Approve_status,PUR_CN_VOYAGE,bc_amount,tc_amount,main_acct_head_code,main_sub_group_code,PUR_CN_REF_NO,ref_no,local_amt_aed) "
			+ " values (?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?)";
	
	public static final String saveCreditNoteDetail_DraftData = " INSERT INTO purchase_creditnote_dtl_temp (PUR_CREDITNOTE_NO,PUR_CREDITNOTE_ACCT_HEAD,PUR_CREDITNOTE_CURRENCY,PUR_CREDITNOTE_RATE, "
			+ " PUR_CREDITNOTE_AMOUNT,PUR_CREDITNOTE_NARRATION,PUR_CREDITNOTE_AMOUNTUSD,PUR_CREDITNOTE_SLNO ,PUR_CREDITNOTE_SUB_GRP_CODE ,sub_account_code,EMPLOYEE,PORT,AGENT , "
			+ " LOCATION,CUSTOMER ,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE ,DEPARTMENT, "
			+ " VOYAGE,VESSEL,SECTOR,company_code,ref_no,local_amt_aed)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static final String sGetPurchaseCreditNoteList_draft = ""
			+ "select creditNoteNo,creditNoteDate,supplier,bcAmount,tcAmount,narration,createdName,createdDt,filecount "
			+ "from (select pur_creditnote_no as creditNoteNo, to_char(pur_creditnote_date,'dd/mm/yyyy') as creditNoteDate, vm.VENDOR_NAME as supplier, "
			+ "bc_amount as bcAmount, tc_amount as tcAmount, "
			+ "pur_creditnote_narration as narration, coalesce(GET_EMPNAME(pur_created_by),'')  as createdName,to_char(pur_created_date,'dd/mm/yyyy') as createdDt,c.company_code,pcnhd.approve_status "
			+ ",(select count(*) from quotation_files f where f.quotation_no=pur_creditnote_no) as filecount from PURCHASE_CREDITNOTE_HDR_TEMP pcnhd "
			+ "LEFT JOIN vendor_master vm on vm.acct_head_code = pcnhd.PUR_CREDITNOTE_ACCT_HEAD "
			+ "LEFT JOIN company_master c ON c.company_code = pcnhd.PUR_COMPANY_CODE )t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code "
			+ "where form_code = ? and user_id = ? and approve_status = 'N' ";
	
	public static final String selectCreditNoteViewData_PendingDraft = "select PUR_CREDITNOTE_NO creditNoteCode,TO_CHAR(PUR_CREDITNOTE_DATE,'DD/MM/YYYY') creditNoteDate, "
			+ "main_acct_head_code as subAccountCode, (select acct_head_name from account_head_master where acct_head_code =main_acct_head_code) as subAcctName, "
			+ " vendor.vendor_name accountName, PUR_CREDITNOTE_CURRENCY currencyCode,PUR_CREDITNOTE_RATE exgRate,  "
			+ " PUR_CREDITNOTE_PURCHASE_NO invoiceNo,  invoice_dt invoiceDate, PUR_CREDITNOTE_NARRATION narration,pur_cn_ref_no as partyno,  "
			+ " comp.COMPANY_CODE companyCode,comp.COMPANY_CODE||'-'||comp.COMPANY_NAME company,comp.CURRENCY as companyCurrency , "
			+ " PUR_CN_VOYAGE voyageId,PUR_CN_REF_NO creditNoteNo,get_empname(pur_created_by) as invCreatedUser,tc_amount tcAmount,bc_amount bcAmount,case when null_or_empty(QF.FILE_PATH)=false then 'YES' else 'NO' end as countcheck from PURCHASE_CREDITNOTE_HDR_TEMP cnhdr  "
			+ " left join vendor_MASTER vendor on vendor.ACCT_HEAD_CODE = cnhdr.PUR_CREDITNOTE_ACCT_HEAD  "
			+ " left join VIEW_PCN_INV_NO geninv on geninv.INVOICE_NO = cnhdr.PUR_CREDITNOTE_PURCHASE_NO  "
			+ " left join company_master comp on comp.company_code = cnhdr.PUR_COMPANY_CODE"
			+ " left join quotation_files QF on QF.quotation_no = cnhdr.PUR_CREDITNOTE_NO where PUR_CREDITNOTE_NO= ? limit 1 ";
	
	public static final String selectCrediteDetailViewData_PendingDraft = "select cndtl.PUR_CREDITNOTE_ACCT_HEAD as crdtlAccountHead, "
			+ "cndtl.PUR_CREDITNOTE_ACCT_HEAD||'-'||ahm.ACCT_HEAD_NAME as accountHeadName,PUR_CREDITNOTE_AMOUNT " + " as tcAmount,PUR_CREDITNOTE_NARRATION as narration,        "
			+ " PUR_CREDITNOTE_AMOUNTUSD as bcAmount,PUR_CREDITNOTE_SLNO as slNo, cndtl.SUB_ACCOUNT_CODE as subAcctCode, "
			+ " cndtl.SUB_ACCOUNT_CODE||'-'||(coalesce(mlo.mlo_name,ven.vendor_name,payer.payer_name,stf.name,'')) as subAcctName,   " + " EMPLOYEE as employeeCode,   "
			+ " case when null_or_empty(PORT_SEQUENCE)=false then PORT_SEQUENCE||'-'||PORT else PORT end as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode,       "
			+ " DESIGNATION as designationCode,cndtl.COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, " + " QUANTITY_FO as quantityFO,      "
			+ " PORT_SEQUENCE as portSequence,cndtl.DEPARTMENT as departmentCode,VOYAGE as voyageCode,VOYAGE as voyageCode1,VESSEL as vesselCode, "
			+ " vess.VESSEL_NAME as vesselName,SECTOR as sectorCode, sect.SECTOR_NAME as sectorName,cndtl.company_code||'-'||GET_COMPANY_MASTER(cndtl.company_code) "
			+ "  as company_id_dtl,pur_creditnote_currency currencyCode,pur_creditnote_rate exchangeRate         "
			+ "	FROM PURCHASE_CREDITNOTE_DTL_TEMP cndtl  left join account_head_master ahm on ahm.ACCT_HEAD_CODE = cndtl.PUR_CREDITNOTE_ACCT_HEAD     "
			+ "  left join mlo_master mlo on mlo.acct_head_code = cndtl.SUB_ACCOUNT_CODE   " + " left join vendor_master ven on ven.acct_head_code = cndtl.SUB_ACCOUNT_CODE    "
			+ " left join staff_master stf on stf.acct_code = cndtl.SUB_ACCOUNT_CODE         "
			+ " left join payer_master payer on payer.acct_head_code = cndtl.SUB_ACCOUNT_CODE  LEFT JOIN VESSEL_MASTER vess on " + " vess.vessel_code = cndtl.VESSEL       "
			+ " LEFT JOIN Sector_Master sect on sect.Sector_Code = cndtl.SECTOR WHERE cndtl.PUR_CREDITNOTE_NO = ? ";
	
	public static final String update_purchasecreditnote_hdr_temp = "UPDATE PURCHASE_CREDITNOTE_HDR_TEMP set APPROVE_STATUS=?,PUR_APPROVED_BY=?, PUR_APPROVED_DATE=now() where PUR_CREDITNOTE_NO=? ";
	
	public static final String GET_PCN_HDR_FOR_GL = " select pur_creditnote_no as creditNoteNo,  to_char(pur_creditnote_date,'DD/MM/YYYY') as creditNoteDate,  "
			+ " pur_creditnote_acct_head as accountName,  pur_creditnote_currency as currencyCode,  pur_creditnote_rate as exchangeRate,  pur_creditnote_purchase_no ,  "
			+ " pur_creditnote_narration as narration, pur_created_by ,  pur_created_date ,  pur_modified_by ,  pur_modified_date ,  pur_approved_by ,  pur_approved_date ,  "
			+ " pur_company_code as companyCode,  pur_cn_ref_no ,  pur_cn_voyage ,  approve_status ,  bc_amount as bcAmount,  "
			+ " tc_amount as tcAmount,  main_acct_head_code ,  main_sub_group_code ,  jv_no ,  ref_no as refNo,  reverse_pcn ,  actual_pcn_no from purchase_creditnote_hdr_temp where pur_creditnote_no = ?";
	
	public static final String saveCreditNoteData_ForPending = "Insert into purchase_creditnote_hdr (PUR_CREDITNOTE_NO,PUR_CREDITNOTE_DATE,PUR_CREDITNOTE_ACCT_HEAD, "
			+ " PUR_CREDITNOTE_CURRENCY,PUR_CREDITNOTE_RATE,PUR_CREDITNOTE_PURCHASE_NO,PUR_CREDITNOTE_NARRATION, "
			+ " PUR_COMPANY_CODE,PUR_CREATED_BY,PUR_CREATED_DATE,Approve_status,PUR_CN_VOYAGE,bc_amount,tc_amount,main_acct_head_code,main_sub_group_code,PUR_CN_REF_NO,ref_no,pur_approved_by) "
			+ " select ?,to_date(?,'dd/mm/yyyy'),PUR_CREDITNOTE_ACCT_HEAD,PUR_CREDITNOTE_CURRENCY,PUR_CREDITNOTE_RATE,PUR_CREDITNOTE_PURCHASE_NO,PUR_CREDITNOTE_NARRATION, "
			+ " PUR_COMPANY_CODE,PUR_CREATED_BY,PUR_CREATED_DATE,Approve_status,PUR_CN_VOYAGE,bc_amount,tc_amount,main_acct_head_code,main_sub_group_code,PUR_CN_REF_NO,ref_no,?"
			+ " from purchase_creditnote_hdr_temp where PUR_CREDITNOTE_NO = ?";

	public static final String SELECT_PURCHASE_CREDITNOTE_DRAFT = " select pur_creditnote_acct_head as crdtlAccountHead, pur_creditnote_currency as currency, pur_creditnote_rate as exchangeRate, pur_creditnote_amount as tcamount, pur_creditnote_narration as narration, pur_creditnote_amountusd as bcamount, pur_creditnote_slno as slNo, pur_creditnote_sub_grp_code as subGroupCode,"
			+ " sub_account_code as subAcctCode,employee as employeeCode, port as portCode,  agent as agentCode,  location ,  "
			+ " customer as customerCode,  supplier as supplierCode,  designation as designationCode, cost_center as costCenter,  quantity_go as quantityGO, "
			+ " quantity_fo as quantityFO,  port_sequence as portSequence,  department as departmentCode ,  voyage as voyageCode, vessel as vesselCode,  sector as sectorCode,  company_code as company_id_dtl ,  ref_no from purchase_creditnote_dtl_temp where pur_creditnote_no = ?";
	
	public static final String selectCreditNoteDraftViewData = "select PUR_CREDITNOTE_NO creditNoteCode,TO_CHAR(PUR_CREDITNOTE_DATE,'DD/MM/YYYY') creditNoteDate, "
			+ "main_acct_head_code as subAccountCode, (select acct_head_name from account_head_master where acct_head_code =main_acct_head_code) as subAcctName, "
			+ " vendor.ACCT_HEAD_CODE accountName, PUR_CREDITNOTE_CURRENCY currencyCode,PUR_CREDITNOTE_RATE exchangeRate,  "
			+ " PUR_CREDITNOTE_PURCHASE_NO invoiceNo,  invoice_dt invoiceDate, PUR_CREDITNOTE_NARRATION narration,pur_cn_ref_no as partyno,  "
			+ " comp.COMPANY_CODE companyCode,comp.COMPANY_CODE||'-'||comp.COMPANY_NAME company,comp.CURRENCY as companyCurrency , "
			+ " PUR_CN_VOYAGE voyageId,PUR_CN_REF_NO creditNoteNo,get_empname(pur_created_by) as invCreatedUser,tc_amount tcAmount,bc_amount bcAmount,local_amt_aed localAmount from PURCHASE_CREDITNOTE_hdr_temp cnhdr  "
			+ " left join vendor_MASTER vendor on vendor.ACCT_HEAD_CODE = cnhdr.PUR_CREDITNOTE_ACCT_HEAD  "
			+ " left join VIEW_PCN_INV_NO geninv on geninv.INVOICE_NO = cnhdr.PUR_CREDITNOTE_PURCHASE_NO  "
			+ " left join company_master comp on comp.company_code = cnhdr.PUR_COMPANY_CODE where PUR_CREDITNOTE_NO= ?";
	
	public static final String selectCrediteDetailDraftViewData = "select cndtl.PUR_CREDITNOTE_ACCT_HEAD as crdtlAccountHead, "
			+ "cndtl.PUR_CREDITNOTE_ACCT_HEAD||'-'||ahm.ACCT_HEAD_NAME as accountHeadName,PUR_CREDITNOTE_AMOUNT " + " as tcAmount,PUR_CREDITNOTE_NARRATION as narration,        "
			+ " PUR_CREDITNOTE_AMOUNTUSD as bcAmount,PUR_CREDITNOTE_SLNO as slNo, cndtl.SUB_ACCOUNT_CODE as subAcctCode, "
			+ " cndtl.SUB_ACCOUNT_CODE||'-'||(coalesce(mlo.mlo_name,ven.vendor_name,payer.payer_name,stf.name,'')) as subAcctName,   " + " EMPLOYEE as employeeCode,   "
			+ " PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode,       "
			+ " DESIGNATION as designationCode,cndtl.COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, " + " QUANTITY_FO as quantityFO,      "
			+ " PORT_SEQUENCE as portSequence,cndtl.DEPARTMENT as departmentCode,VOYAGE as voyageCode,VOYAGE as voyageCode1,VESSEL as vesselCode, "
			+ " vess.VESSEL_NAME as vesselName,SECTOR as sectorCode, sect.SECTOR_NAME as sectorName,cndtl.company_code||'-'||GET_COMPANY_MASTER(cndtl.company_code) as company, "  
			+ " cndtl.company_code as company_id_dtl,pur_creditnote_currency currency,pur_creditnote_rate as exchangeRate,local_amt_aed as localAmount         "
			+ "	FROM PURCHASE_CREDITNOTE_dtl_temp cndtl  left join account_head_master ahm on ahm.ACCT_HEAD_CODE = cndtl.PUR_CREDITNOTE_ACCT_HEAD     "
			+ "  left join mlo_master mlo on mlo.acct_head_code = cndtl.SUB_ACCOUNT_CODE   " + " left join vendor_master ven on ven.acct_head_code = cndtl.SUB_ACCOUNT_CODE    "
			+ " left join staff_master stf on stf.acct_code = cndtl.SUB_ACCOUNT_CODE         "
			+ " left join payer_master payer on payer.acct_head_code = cndtl.SUB_ACCOUNT_CODE  LEFT JOIN VESSEL_MASTER vess on " + " vess.vessel_code = cndtl.VESSEL       "
			+ " LEFT JOIN Sector_Master sect on sect.Sector_Code = cndtl.SECTOR WHERE cndtl.PUR_CREDITNOTE_NO = ? ";
	
	public static final String sGetPurchasecreditnoteList_draft = ""
			+ "SELECT CREDITNOTE_NO,CREDITNOTE_DATE,PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO,LOCATION, COMPANY_NAME,  CR_AMOUNT,CR_AMOUNTUSD,createdName,createdDt,filecount "
			+ "FROM ( select cn.PUR_CREDITNOTE_NO CREDITNOTE_NO, " + "to_char(CN.PUR_CREDITNOTE_DATE, 'dd/mm/yyyy') CREDITNOTE_DATE,  buss.VENDOR_NAME PAYER_SHORT_NAME, "
			+ "CN.PUR_CREDITNOTE_PURCHASE_NO CREDITNOTE_INVOICE_NO, "
			+ "CN.approve_status,c.location, c.company_name, SUM(PUR_CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(PUR_CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code,pur_created_by as createdBy,E.EMP_NAME as createdName,to_char(pur_created_date,'dd/mm/yyyy') as createdDt, cn.APPROVE_STATUS as approveStatus "
			+ ",(select count(*) from quotation_files f where f.quotation_no=cn.PUR_CREDITNOTE_NO) as filecount from PURCHASE_CREDITNOTE_hdr_TEMP cn LEFT JOIN PURCHASE_CREDITNOTE_dtl_TEMP CND ON CND.PUR_CREDITNOTE_NO = CN.PUR_CREDITNOTE_NO "
			+ "LEFT JOIN vendor_master buss ON buss.acct_head_code=cn.PUR_CREDITNOTE_ACCT_HEAD " + "LEFT JOIN company_master c ON c.company_code=cn.PUR_COMPANY_CODE "
			+ "	  LEFT JOIN EMPLOYEE_MASTER E ON E.EMP_ID =cn.pur_created_by "
			+ "GROUP BY CN.PUR_CREDITNOTE_NO, PUR_CREDITNOTE_DATE,buss.VENDOR_NAME, CN.PUR_CREDITNOTE_PURCHASE_NO,approve_status,c.location,c.company_name,c.company_code,E.EMP_NAME,cn.PUR_CREATED_DATE "
			+ "Order by cn.PUR_CREATED_DATE desc " + ") t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code " + "where form_code =? and user_id =? and approveStatus = 'N'";
	
	public static final String GET_CREDIT_HDR_EDIT_DRAFT = " select PUR_CREDITNOTE_NO CREDITNOTE_NO ,TO_CHAR(PUR_CREDITNOTE_DATE,'DD/MM/YYYY') creditNoteDate ,PUR_CREDITNOTE_ACCT_HEAD accountName ,PUR_CREDITNOTE_CURRENCY currencyCode,PUR_CREDITNOTE_RATE exgRate ,PUR_CREDITNOTE_PURCHASE_NO invoiceNo, PUR_CREDITNOTE_NARRATION narration, PUR_COMPANY_CODE companyCode,PUR_COMPANY_CODE company,PUR_CN_VOYAGE voyageId,PUR_CN_REF_NO creditNoteNo,bc_amount bcAmount,tc_amount tcAmount from PURCHASE_CREDITNOTE_hdr_temp where PUR_CREDITNOTE_NO= ? ";

	public static final String GET_CREDIT_DTL_EDIT_DRAFT = "select PUR_CREDITNOTE_ACCT_HEAD as crdtlAccountHead,PUR_CREDITNOTE_AMOUNT as tcamount,PUR_CREDITNOTE_NARRATION as narration,  "
			+ "PUR_CREDITNOTE_AMOUNTUSD as bcamount,PUR_CREDITNOTE_SLNO as slNo,SUB_ACCOUNT_CODE as subAcctCode,EMPLOYEE as employeeCode,  "
			+ " PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,  "
			+ " QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,DEPARTMENT as departmentCode,pur_creditnote_rate  exchangeRate,PUR_CREDITNOTE_AMOUNT tcAmount,"
			+" PUR_CREDITNOTE_AMOUNTUSD bcAmount,  "
			+ "VOYAGE as voyageCode,VESSEL as vesselCode,SECTOR as sectorCode,company_code as company_id_dtl,pur_creditnote_currency currency FROM PURCHASE_CREDITNOTE_dtl_temp WHERE PUR_CREDITNOTE_NO= ?";
	
	public static String getFileList = " select file_name as filename,quotation_no invoiceno from quotation_files where quotation_no= ? ";
	
	public static String FILE_UPLOAD_CHECK = "select count(*) from quotation_files where quotation_no = ?";
	
	public static final String GET_Files_COUNT =" select count(*) from quotation_files where quotation_no= ?  ";
	
	public static final String deleteQuotationFiles = "delete from quotation_files where quotation_no=?";
	
	public static final String deletePurchaseCreditNoteTempDtl = " delete from PURCHASE_CREDITNOTE_DTL_TEMP where pur_creditnote_no = ? ";
	
	public static final String deletePurchaseCreditNoteTempHdr = " delete from PURCHASE_CREDITNOTE_HDR_TEMP where pur_creditnote_no = ? ";
	
	public static String sUpdatePurchaseCreditNoteTempHdr = " UPDATE PURCHASE_CREDITNOTE_HDR_TEMP SET PUR_CREDITNOTE_DATE = to_date(? ,'dd-mm-yyyy'), "
			+ " PUR_CREDITNOTE_ACCT_HEAD = ?,PUR_CREDITNOTE_CURRENCY = ?, PUR_CREDITNOTE_RATE = ?, PUR_CN_REF_NO = ?, PUR_CREDITNOTE_PURCHASE_NO = ?, PUR_CREDITNOTE_NARRATION = ?, "
			+ " PUR_COMPANY_CODE = ?, PUR_MODIFIED_BY = ?, PUR_MODIFIED_DATE = now(), Approve_status = ?, "
			+ " PUR_CN_VOYAGE = ?, bc_amount = ?, tc_amount = ?,local_amt_aed = ? WHERE PUR_CREDITNOTE_NO = ?";
	
	public static final String getRefNo = "select ref_no from PURCHASE_CREDITNOTE_HDR_TEMP where pur_creditnote_no = ?";
	
	public static final String getDraftFileCount = "select count(*) from quotation_files where quotation_no = ?";
	
	public static final String getFileListPurchasecreditnotefileList = ""
			+ "select file_name as filename,file_path as filepath from quotation_files where quotation_no=?";
	
	public static final String GET_MAX_PCN_DU=" select max(pur_creditnote_no) from PURCHASE_CREDITNOTE_hdr where pur_creditnote_no like '%GPCN%'";
	
	public static final String GET_MAX_PCN_DU1=" select max(pur_creditnote_no) from PURCHASE_CREDITNOTE_hdr where pur_creditnote_no like '%MAPDN%'";
	
	public static final String GET_MAX_PCN_SIN="select max(pur_creditnote_no) from PURCHASE_CREDITNOTE_hdr where pur_creditnote_no like '%PDN%'";
	
	public static final String GET_MAX_PCN_SIN1="select max(pur_creditnote_no) from PURCHASE_CREDITNOTE_hdr where pur_creditnote_no like '%MAPDN%'";
	
	public static String UPDATE_PCN_HDR_THROUGH_MSA = " update purchase_creditnote_hdr set bc_amount = ?, tc_amount = ? where pur_creditnote_no = ? ";

	public static String UPDATE_GL_HDR_THROUGH_MSA = " update general_ledger set debit = ?, local_debit = ? where particulars = ? and sl_no = 0 ";
	
	public static final String UPDATE_TRADE_FLAG_TRANSACTION = " update purchase_creditnote_hdr set trade_flag = true where pur_creditnote_no = ? ";
	
	public static final String ADD_JOURNAL_VOUCHER_HEADER_MSA = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, "
			+ " JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO,TRADE_FLAG) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?,?) ";
	
	public static String getCNHeaders =""
			+ "SELECT pur_creditnote_no invoiceno, to_char(pur_created_date,'YYYY-MM-DD') invoicedate, CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.payer_name ELSE vm.vendor_name END AS payer, "
			+ "LEFT(CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.payer_address ELSE vm.vendor_address END, 50) AS payeraddress,"
			+ "COALESCE((SUBSTRING(CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.payer_address ELSE vm.vendor_address END FROM 51 FOR 50)), '') AS payeraddress1, "
			+ "COALESCE((SUBSTRING(CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.payer_address ELSE vm.vendor_address END FROM 101)), '') AS payeraddress2,"
			+ "CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN REPLACE(pm.payer_off_tel_num, ' ', '') ELSE REPLACE(vm.vendor_off_tel_num, ' ', '') END AS payerphno,"
			+ "CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.payer_email ELSE vm.vendor_email END AS payeremail, "
			+ "CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.tin ELSE vm.tin END AS payertin, "
			+ "'NA' AS payersst,CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.city_name ELSE vm.city_name END AS cityname,"
			+ "CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.post_code ELSE vm.post_code END AS postcode,"
			+ "CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.country_code ELSE vm.country_code END AS countrycode, "
			+ "CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.state_code ELSE vm.state_code END AS statecode,"
			+ "CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.idtype ELSE vm.idtype END AS idtype, "
			+ "CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.idtypedesc ELSE vm.idtypedesc END AS idtypedesc,"
			+ "CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.idtype ELSE vm.idtype END AS payerbrn,"
			+ "CASE WHEN pcn.pur_creditnote_acct_head  LIKE 'P%' THEN pm.sst_number ELSE vm.sst_number END AS sstnumber "
			+ "FROM purchase_creditnote_hdr pcn "
			+ "LEFT JOIN payer_master pm ON pm.acct_head_code = pcn.pur_creditnote_acct_head "
			+ "LEFT JOIN vendor_master vm ON vm.acct_head_code = pcn.pur_creditnote_acct_head "
			+ "WHERE pur_creditnote_no = ?";

	public static String getCNDetails =" SELECT pcd.pur_creditnote_no, ROUND(SUM(CASE WHEN pcd.pur_creditnote_acct_head NOT LIKE '2002%' THEN pcd.pur_creditnote_amount ELSE 0 END), 2) AS taxableamount, ROUND(SUM(CASE WHEN pcd.pur_creditnote_acct_head LIKE '2002%' THEN pcd.pur_creditnote_amount ELSE 0 END), 2) AS taxamount, ROUND(SUM(pcd.pur_creditnote_amount), 2) AS totalPayableAmount, pch.pur_creditnote_narration AS description FROM purchase_creditnote_dtl pcd LEFT JOIN purchase_creditnote_hdr pch ON pch.pur_creditnote_no = pcd.pur_creditnote_no LEFT JOIN account_head_master ahm ON ahm.acct_head_code = pcd.pur_creditnote_narration WHERE pcd.pur_creditnote_no = ? GROUP BY pcd.pur_creditnote_no, pch.pur_creditnote_narration ";

	public static String insertLog ="insert into invoice_myr_submission_log_detail(invoice_no,payloadjson,finaljson,status,resp_description,service,created_dt) values(?,?,?,?,?,?,now())";

	public static String insertLog1 ="insert into invoice_myr_submission_log_detail(invoice_no,submissionUid,uuid,payloadjson,finaljson,status,resp_description,service,created_dt) values(?,?,?,?,?,?,?,?,now())";

	public static String updateGLInvoice ="update PURCHASE_CREDITNOTE_HDR set submissionuid=?,uuid =?,e_inv_dt_submitted=now() where pur_creditnote_no =?";
	
	public static String updateGLInvoiceProd ="update PURCHASE_CREDITNOTE_HDR set prod_submissionUid=?,prod_uuid =?,prod_e_inv_dt_submitted=now() where pur_creditnote_no =?";

	public static String insertException ="insert into invoice_myr_submission_log_detail(invoice_no,service,created_dt) values(?,?,now())";

	public static String insertErrorLog ="insert into invoice_myr_submission_log_detail(uuid,status,resp_description,error_code,description,service,created_dt) values(?,?,?,?,?,?,now())";

	public static String insertCancelLog ="insert into invoice_myr_submission_log_detail(uuid,status,resp_description,error_code,service,created_dt) values(?,?,?,?,?,now())";

	public static String updateGeneralInvoiceCancel ="update PURCHASE_CREDITNOTE_HDR set status=?,e_inv_dt_submitted=now() where uuid=?";
	
	public static String updateGeneralInvoiceInsert ="update PURCHASE_CREDITNOTE_HDR set status=?,e_inv_dt_submitted=now() where pur_creditnote_no=?";
	
    public static String updateGeneralInvoiceCancelProd ="update PURCHASE_CREDITNOTE_HDR set prod_status=?,prod_e_inv_dt_submitted=now() where prod_uuid=?";
	
	public static String updateGeneralInvoiceInsertProd ="update PURCHASE_CREDITNOTE_HDR set prod_status=?,prod_e_inv_dt_submitted=now() where pur_creditnote_no=?";

	public static String insertExceptionTIN ="insert into invoice_myr_submission_log_detail(invoice_no,resp_description,status,service,created_dt) values(?,?,?,?,now())";

	public static String insertExceptionDetails ="insert into invoice_myr_submission_log_detail(invoice_no,service,resp_description,created_dt) values(?,?,?,now())";

}
