package com.feedertech.finance.transaction.paymentInformation;

public class PaymentInformationQueryUtil {
	
	public static String GET_COMPANY_LIST = "select company_code as id,short_name as text from company_master where is_operation='Y' and company_code = 'C0001' order by short_name";

	public static String GET_PAYMENT_INFO_LIST_COMPANY = " select * from(select distinct PAY_ORDER_NO as PaymentInformationNo ,CREATED_DT as PaymentInformationDate, "
			+ " VENDOR_NAME SupplierName,CREATED_DT as CreatedDate,APPROVED_BY as approvedBy from VIEW_PAYMENT_INFO_SEARCH "
			+ " where company_code =? and PAY_ORDER_NO NOT IN (SELECT SETOFF_NO FROM SETOFF)) as temp1 ORDER BY PaymentInformationNo desc";

	public static String GET_COMPANY_LIST_NEW = " select distinct cm.company_code as id,cm.company_code||'-'||cm.short_name as text"
			+ " from company_user a "
			+ " join company_master cm on cm.company_code = a.company_code" 
	 + " inner join user_rights_new c on  a.company_user_id=c.company_user_id"

	+ "  inner join form_property b on b.form_property_id=c.form_property_id  where user_id=? and   form_code = 'F0257' and cm.active='Y' order by id ";

	public static String GET_PAYMENT_INFO_LIST_LOCATION = " select * from(select distinct PAY_ORDER_NO as PaymentInformationNo ,PAY_ORDER_DT as PaymentInformationDate, "
			+ " vendor_code as supplierCode, VENDOR_NAME SupplierName,vps.CREATED_DT as CreatedDate,vps.APPROVED_BY as approvedBy, vps.rejected_by as rejectedBy,case when vps.rejected_by is not null then 'Rejected' when vps.APPROVED_BY is null and vps.rejected_by is null then 'Pending'    else 'Approved' end as statusName,"
			+ " COMPANY_NAME companyName,(select sum(pay_amountusd)  from payment_order where payment_order_no=po.payment_order_no) "
			+ "   AS totalTC,(select sum(pay_amount)  from payment_order where payment_order_no=po.payment_order_no) as totalBC from VIEW_PAYMENT_INFO_SEARCH vps "
			+ " 	 left join payment_order po on po.payment_order_no = vps.pay_order_no "
			+ " where PAY_ORDER_NO like ? and PAY_ORDER_NO NOT IN (SELECT SETOFF_NO FROM SETOFF)  ) as temp1 ORDER BY PaymentInformationNo desc";

	public static String GET_COMPANY_ID = "select COMPANY_CODE from employee_master where emp_id = ? ";

	public static String GET_LOCATION = "select COUNTRY as location from company_master where company_code = ?";

	public static String GET_SUPPLIER_LIST = " select acct_head_code as supplierCode , vendor_name as supplierName,acct_head_code as id , CASE WHEN VENDOR_SHORT_NAME IS NOT NULL THEN  acct_head_code||'-'||VENDOR_SHORT_NAME || '-' || VENDOR_NAME "
			+ " ELSE acct_head_code||'-'||VENDOR_NAME END AS   text from vendor_master "
			+ " where  acct_head_code is not null order by vendor_name ";

	public static String GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER = " SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,COALESCE(LOCAL_AMOUNT) bcAmount ,RATE exchangeRate ,LOCAL_AMOUNT_USD as tcAmount, VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode,localaedAmount as localAmountAed FROM VIEW_PAYMENT_INFO_SUBMIT_TEST_NEW(?,?,?,?) WHERE (COALESCE(PENDING_AMT,LOCAL_AMOUNT) !=0 AND (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) !=0) AND "
			+ " (pending_amt IS NULL OR (abs(LOCAL_AMOUNT) > (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) and COALESCE(PENDING_AMT,LOCAL_AMOUNT) > 0.1 )  ) " + " and DUE_DT between to_date(? ,'dd-mm-yyyy') and to_date(? ,'dd-mm-yyyy') "
			+ " and supplier = ? and COMPANY_CODE=? ORDER BY DUE_DT";
	
	public static String GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_SEETOFF = " SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,COALESCE(PENDING_AMT,LOCAL_AMOUNT) bcAmount ,RATE exchangeRate ,LOCAL_AMOUNT_USD as tcAmount, VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode,localaedAmount as localAmountAed FROM VIEW_PAYMENT_INFO_SUBMIT_TEST_NEW(?,?,?,?) WHERE (COALESCE(PENDING_AMT,LOCAL_AMOUNT) !=0 AND (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) !=0) AND "
			+ " (pending_amt IS NULL OR (abs(LOCAL_AMOUNT) > (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) and COALESCE(PENDING_AMT,LOCAL_AMOUNT) > 0.1 )  ) " + " and DUE_DT between to_date(? ,'dd-mm-yyyy') and to_date(? ,'dd-mm-yyyy') "
			+ " and supplier = ? and COMPANY_CODE=? ORDER BY DUE_DT";

	public static String GET_PENDING_PAYMENT_INFO_LIST_DATE_RANGE = " SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,COALESCE(LOCAL_AMOUNT) bcAmount ,RATE exchangeRate ,LOCAL_AMOUNT_USD as tcAmount, VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode,localaedAmount as localAmountAed FROM VIEW_PAYMENT_INFO_SUBMIT_TEST_NEW(?,?,?,?) WHERE (COALESCE(PENDING_AMT,LOCAL_AMOUNT) !=0 AND (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) !=0) AND  "
			+ " (pending_amt IS NULL OR (abs(LOCAL_AMOUNT) > (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) and COALESCE(PENDING_AMT,LOCAL_AMOUNT) > 0.1 )  ) "
			+ " and DUE_DT between to_date(? ,'dd-mm-yyyy') and to_date(? ,'dd-mm-yyyy') and COMPANY_CODE=? ORDER BY DUE_DT";
	
	public static String GET_PENDING_PAYMENT_INFO_LIST_DATE_RANGE_SETOFF = " SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,COALESCE(PENDING_AMT,LOCAL_AMOUNT) bcAmount ,RATE exchangeRate ,LOCAL_AMOUNT_USD as tcAmount, VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode,localaedAmount as localAmountAed FROM VIEW_PAYMENT_INFO_SUBMIT_TEST_NEW(?,?,?,?) WHERE (COALESCE(PENDING_AMT,LOCAL_AMOUNT) !=0 AND (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) !=0) AND  "
			+ " (pending_amt IS NULL OR (abs(LOCAL_AMOUNT) > (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) and COALESCE(PENDING_AMT,LOCAL_AMOUNT) > 0.1 )  ) "
			+ " and DUE_DT between to_date(? ,'dd-mm-yyyy') and to_date(? ,'dd-mm-yyyy') and COMPANY_CODE=? ORDER BY DUE_DT";

	public static String GET_PENDING_PAYMENT_INFO_LIST_ALL = " SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,COALESCE(LOCAL_AMOUNT) bcAmount ,RATE exchangeRate ,LOCAL_AMOUNT_USD as tcAmount, VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode,localaedAmount as localAmountAed FROM VIEW_PAYMENT_INFO_SUBMIT_TEST_NEW(?,?,?,?) WHERE (COALESCE(PENDING_AMT,LOCAL_AMOUNT) !=0 AND (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) !=0) AND "
			+ " (COALESCE(PENDING_AMT,LOCAL_AMOUNT) > 0.1 OR pending_amt <-1 ) and COMPANY_CODE=? ORDER BY DUE_DT";
	
	public static String GET_PENDING_PAYMENT_INFO_LIST_ALL_SETOFF = " SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,COALESCE(PENDING_AMT,LOCAL_AMOUNT) bcAmount ,RATE exchangeRate ,LOCAL_AMOUNT_USD as tcAmount, VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode,localaedAmount as localAmountAed FROM VIEW_PAYMENT_INFO_SUBMIT_TEST_NEW(?,?,?,?) WHERE (COALESCE(PENDING_AMT,LOCAL_AMOUNT) !=0 AND (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) !=0) AND "
			+ " (COALESCE(PENDING_AMT,LOCAL_AMOUNT) > 0.1 OR pending_amt <-1 ) and COMPANY_CODE=? ORDER BY DUE_DT";

	public static String GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_ONLY = " SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,COALESCE(LOCAL_AMOUNT) bcAmount ,RATE exchangeRate ,LOCAL_AMOUNT_USD as tcAmount, VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode,localaedAmount as localAmountAed FROM VIEW_PAYMENT_INFO_SUBMIT_TEST_NEW(?,?,?,?) WHERE (COALESCE(PENDING_AMT,LOCAL_AMOUNT) !=0 AND (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) !=0) AND "
 			+ " (pending_amt IS NULL OR (abs(LOCAL_AMOUNT) > (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) and COALESCE(PENDING_AMT,LOCAL_AMOUNT) > 0.1 ) or COALESCE(PENDING_AMT,LOCAL_AMOUNT) < -0.1  ) " +
			" and supplier = ? and COMPANY_CODE=? and (null_or_empty(?) or invoice_dt >= to_date(?, 'DD/MM/YYYY')) and (null_or_empty(?) or invoice_dt <= to_date(?, 'DD/MM/YYYY'))  ORDER BY DUE_DT";

	/** Same list, from the 5-argument function that leaves one JV draft's own allocation out (see PaymentInformationDaoImpl.pendingBySupplierOnly). */
	public static String GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_ONLY_EXJV = GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_ONLY
			.replace("VIEW_PAYMENT_INFO_SUBMIT_TEST_NEW(?,?,?,?)", "VIEW_PAYMENT_INFO_SUBMIT_TEST_NEW(?,?,?,?,?)");

	/**
	 * Invoices of one supplier/company that live JV drafts (other than the one named) already allocate.
	 * Approved drafts are skipped (isallocated = true: their approved copy is in jv_creditor_inv_dtl).
	 * Params: acct_head (supplier), company_code, draft number to leave out ('' = none).
	 */
	public static final String JV_CREDITOR_DRAFT_HOLDS =
			"SELECT t.invoice AS invoice, string_agg(DISTINCT t.jvno, ', ' ORDER BY t.jvno) AS drafts "
			+ "FROM jv_creditor_inv_dtl_temp t JOIN journalvoucher_hdr_temp h ON h.journal_no = t.jvno "
			+ "WHERE COALESCE(h.isallocated, false) = false AND t.acct_head = ? AND t.company_code = ? AND t.jvno <> ? "
			+ "GROUP BY t.invoice";

	public static String GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_ONLY_SETOFF =" SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,COALESCE(PENDING_AMT,LOCAL_AMOUNT) bcAmount ,RATE exchangeRate ,coalesce(round(PENDING_AMT * RATE,2),LOCAL_AMOUNT_USD) as tcAmount, VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode,localaedAmount as localAmountAed FROM VIEW_PAYMENT_INFO_SUBMIT_TEST_NEW(?,?,?,?) WHERE (COALESCE(PENDING_AMT,LOCAL_AMOUNT) !=0 AND (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) !=0) AND "
 			+ " (pending_amt IS NULL OR (abs(LOCAL_AMOUNT) > (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) and COALESCE(PENDING_AMT,LOCAL_AMOUNT) > 0.1 ) or COALESCE(PENDING_AMT,LOCAL_AMOUNT) < -0.1  ) " +
			" and supplier = ? and COMPANY_CODE=? and (null_or_empty(?) or invoice_dt >= to_date(?, 'DD/MM/YYYY')) and (null_or_empty(?) or invoice_dt <= to_date(?, 'DD/MM/YYYY'))  ORDER BY DUE_DT";
	
	public static String GET_PENDING_PAYMENT_INFO_LIST = " SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,LOCAL_AMOUNT bcAmount ,RATE exchangeRate ,LOCAL_AMOUNT_USD as tcAmount, VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode,localaedAmount as localAmountAed FROM VIEW_PAYMENT_INFO_SUBMIT_TEST_NEW(?,?,?,?) WHERE (COALESCE(PENDING_AMT,LOCAL_AMOUNT) !=0 AND (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) !=0) AND "
			+ " (pending_amt IS NULL OR (abs(LOCAL_AMOUNT) > (LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) and COALESCE(PENDING_AMT,LOCAL_AMOUNT) > 0.1 ) ) ";

	
	public static String SAVE_PAYMENT_ORDER = "insert into payment_order values (?, ?,TO_DATE(?,'dd-mm-yyyy'), ?, ?, now(), null, null, null, null, ?,?,?,?,null,null,?)";

	public static String SAVE_ADVANCE_PAYMENT_ORDER = "insert into payment_order values (?, ?,TO_DATE(?,'dd-mm-yyyy'), ?, ?, now(), '', null, ?, now(), ?,?)";

	public static String GENERATE_PAYMENT_NO = "SELECT CASE WHEN MAX(payment_order_no) IS NULL THEN ? ELSE rpad(MAX(payment_order_no),?,?)|| "
			+ " lpad(cast(cast((SUBSTRING(MAX(payment_order_no),?)) as int)+1 as text),4,'0') END AS PONUMBER "
			+ " FROM payment_order where payment_order_no like ? ";

	public static String GET_PAYMENT_ORDER_HDR = "select DISTINCT PAY_ORDER_NO as paymentInformationNo,CREATED_DT as paymentInformationDate,VENDOR_NAME as supplierName,vendor_code vendorCode, "
			+ "c.address as address ,c.PH_NO as phoneNo ,c.FAX_NO as faxNo, c.EMAIL as email,v.APPROVED_BY as approvedBy,v.rejected_BY as rejectedBy,get_empname(v.APPROVED_BY) approvedByName ,get_empname(v.createdby) createdByName,get_empname(v.rejected_BY) rejected_BYName, v.company_code companyCode,short_name companyName, "
			+ " (select max(po.draft_no) from payment_order po where po.payment_order_no = v.pay_order_no) as draftNo  from VIEW_PAYMENT_INFO_SEARCH v, "
			+ " company_master c WHERE c.company_code = v.company_code and pay_order_no=?";
	
	public static String GET_PAYMENT_ORDER_HDR_OUT_ATS = "select acct_head_name outAcct, coalesce(sum(debit) - sum(credit),0) outAmount from general_ledger join  account_head_master on account_head = acct_head_code where sub_account_code = ? and account_head in ('10070002') and company_code = ? group by acct_head_name order by acct_head_name asc";
	
	public static String GET_PAYMENT_ORDER_HDR_OUT_AC = "select acct_head_name outAcct, coalesce(sum(debit) - sum(credit),0) outAmount from general_ledger join  account_head_master on account_head = acct_head_code where sub_account_code = ? and account_head in ('10090017') and company_code = ? group by acct_head_name order by acct_head_name asc";

	public static String GET_PAYMENT_ORDER_HDR_OUT = "select * from payment_info(?,?)";


	public static String GET_PAYMENT_ORDER_HDR_OUT_TC = "select acct_head_name outAcct, coalesce(sum(debit) - sum(credit),0) outAmount from general_ledger join  account_head_master on account_head = acct_head_code where sub_account_code = ? and account_head in ('20010001') and company_code = ? group by acct_head_name order by acct_head_name asc";

	public static String GET_PAYMENT_ORDER_DTL = " SELECT row_number() OVER (ORDER BY INVOICE_NO) as slNo,DUE_DT dueDate, PARTY_INVOICE_NO partyInvoiceNo , "
			+ " PARTY_INV_DT partyInvoiceDate , INVOICE_NO invoiceNo , INVOICE_DT invoiceDate , CURRENCY currency, LOCAL_AMOUNT bcAmount, "
			+ " LOCAL_AMOUNT1 pendingAmount,PAY_AMT payAmount ,RATE exchangeRate,tc_amount as  tcAmount,USD as payTCAmount,FRACTION currencyFraction,localAmountAed as localAmountAed FROM  "
			+ " VIEW_PAYMENT_INFO_VIEW_TEST where PAY_INV_NO=?";

	public static String DELETE_PAYMENT_ORDER = "delete from payment_order where payment_order_no = ?";

	public static String UPDATE_PAYMENT_ORDER = " update payment_order set pay_amount = ?, PAY_AMOUNTUSD = ?  where payment_order_no = ? and pur_inv_no = ? ";

	public static String APPROVE_PAYMENT_ORDER = "  update payment_order set approved_by = ?,approved_dt = now(), modified_by=?, modified_dt = now() where payment_order_no = ? and null_or_empty(draft_no) ";

	public static String REJECT_PAYMENT_ORDER= "  update payment_order set rejected_by = ?,rejected_dt = now(), modified_by=?, modified_dt = now(), approved_by=null, approved_dt= null where payment_order_no = ? and null_or_empty(draft_no)  ";
	
	public static String UPDATE_CBP_DTL = "UPDATE CASHBANK_PAY_DTL SET ALLOCATED_BILL=? WHERE ALLOCATED_BILL=? AND SUB_ACCOUNT_CODE=? AND VOUCHER_NO=?";

	public static final String GET_PAYMENT_VOUCHER_VIEW_DTL = "select SUB_GROUP_CODE as cbpdtlSubgroupCode,Sg.Sub_Group_Acct_Name as subGroupAcctName, ACCT_HEAD as cbpdtlAccountHead, ACCT_HEAD||'-'||ahm.ACCT_HEAD_NAME accountHeadName, "
			+ "SUB_ACCOUNT_CODE as cbdtlsubAccountCode,SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(SM.NAME,'')as subAccountName, "
			+ "ALLOCATED_BILL as cbpdtlPmtOrderNo,  CB.CURRENCY as cbpdtlCurrencyCode,CONVERSION_RATE as cbpdtlExgRate,BC_AMOUNT as cbpDtlBcAmount, "
			+ "TC_AMOUNT as cbpDtlTcAmount ,VESSEL_ID as vesselCode,COALESCE(vess.VESSEL_NAME,'') as vesselName, VOYAGE_NO as voyageCode ,COALESCE(SECTOR_ID,'') as sectorCode, "
			+ "COALESCE(sect.SECTOR_NAME,'') as sectorName,EMPLOYEE as employeeCode,CB.PORT as portCode,AGENT as agentCode,CB.LOCATION as countryCode, "
			+ "CUSTOMER as customerCode,COALESCE(mlo.mlo_name,'') customerName, SUPPLIER as supplierCode, COALESCE(vm.vendor_name,'') as supplierName, "
			+ "DESIGNATION as designationCode, CB.COMPANY as companyCode, CM.SHORT_NAME as companyName, "
			+ "COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence "
			+ ",DEPT_CODE as departmentCode,COALESCE(local_amt_aed,0) as localAmount from  CASHBANK_PAY_DTL CB "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = SUB_GROUP_CODE "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = ACCT_HEAD "
			+ " LEFT JOIN  MLO_MASTER mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN  payer_Master payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE=SUB_ACCOUNT_CODE " + "LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN COMPANY_MASTER CM on CM.COMPANY_CODE = CB.COMPANY "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = CB.VESSEL_ID LEFT JOIN Sector_Master sect on sect.Sector_Code = CB.SECTOR_ID "
			+ "where VOUCHER_NO=? order by SL_NO asc";
	
	//set off for supplier
	
	public static String GET_PENDING_PAYMENT_INFO_LIST_ALL_SET = " SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,COALESCE(PENDING_AMT,local_amount) bcAmount ,COALESCE(PENDING_AMT,local_amount) payAmount,RATE exchangeRate ,COALESCE(pending_amt_usd,local_amount_usd) as tcAmount,COALESCE(pending_amt_usd,local_amount_usd) payTCAmount, VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode FROM VIEW_PAYMENT_INFO_SUBMIT_TEST WHERE "
			+ " (pending_amt IS NULL OR pending_amt > 0.1 OR pending_amt <-1 ) and COMPANY_CODE=? ORDER BY DUE_DT";
	
	public static String GET_PENDING_PAYMENT_INFO_LIST_DATE_RANGE_SET = " SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,COALESCE(PENDING_AMT,local_amount) bcAmount ,COALESCE(PENDING_AMT,local_amount) payAmount,RATE exchangeRate ,COALESCE(pending_amt_usd,local_amount_usd) as tcAmount, COALESCE(pending_amt_usd,local_amount_usd) payTCAmount,VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode FROM VIEW_PAYMENT_INFO_SUBMIT_TEST WHERE "
			+ " (pending_amt IS NULL OR pending_amt > 0.1 ) "
			+ " and DUE_DT between to_date(? ,'dd-mm-yyyy') and to_date(? ,'dd-mm-yyyy') and COMPANY_CODE=? ORDER BY DUE_DT";
	
	public static String GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_SET = " SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,COALESCE(PENDING_AMT,local_amount) bcAmount ,COALESCE(PENDING_AMT,local_amount) payAmount,RATE exchangeRate ,COALESCE(pending_amt_usd,local_amount_usd) as tcAmount, COALESCE(pending_amt_usd,local_amount_usd) payTCAmount,VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode FROM VIEW_PAYMENT_INFO_SUBMIT_TEST WHERE "
			+ " (pending_amt IS NULL OR pending_amt > 0.1 ) " + " and DUE_DT between to_date(? ,'dd-mm-yyyy') and to_date(? ,'dd-mm-yyyy') "
			+ " and supplier = ? and COMPANY_CODE=? ORDER BY DUE_DT";
	
	public static String GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_ONLY_SET = " SELECT to_char(DUE_DT, 'dd-mm-yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ " to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo, " + " to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ " CURRENCY currency ,COALESCE(PENDING_AMT,local_amount) bcAmount ,COALESCE(PENDING_AMT,local_amount) payAmount,RATE exchangeRate ,COALESCE(pending_amt_usd,local_amount_usd) as tcAmount, COALESCE(pending_amt_usd,local_amount_usd) payTCAmount,VENDOR_NAME supplierName ,CURRENCY_FRACTION currencyFraction, "
			+ " COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount,(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode FROM VIEW_PAYMENT_INFO_SUBMIT_TEST WHERE "
			+ " (pending_amt IS NULL OR pending_amt > 0.1 ) " + " and supplier = ? and COMPANY_CODE=? ORDER BY DUE_DT";


	public static String GET_COMPANY_NAME="select short_name as shortname  from company_master where company_code = ? ";
		
	public static String GET_PENDING_PAYMENT_ORDER_BY_SUPPLIER = "select * from GET_PENDING_PAYMENT_INFO_LIST_ALL_SET(?)";


	public static String GET_SUPPLIER_NAME="select concat(acct_head_code,'-',Vendor_name) as text from vendor_master where acct_head_code=? ";
}
