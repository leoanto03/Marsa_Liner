package com.feedertech.finance.transaction.cashbankpayment;

/**
 * 
 * @author raghavan
 *
 *         This class contains the query execution statements which will do the
 *         operations like insert,delete,update,view,viewAll and select
 *         accordingly.
 * 
 * @version 1.0
 * @revision 8-July-2015; Created
 */
public class CashBankPaymentQueryUtil {

	public static final String GET_BANK_ACCOUNT_HEAD_LIST = "select * from GET_BANK_ACCOUNT_HEAD_LIST(?)";
	
	
	public static final String GET_BANK_ACCOUNT_NEW_LIST = "select * from GET_BANK_ACCOUNT_NEW_LIST(?, ?)";

	public static final String GET_CASH_ACCOUNT_HEAD_LIST = "select * from GET_CASH_ACCOUNT_HEAD_LIST(?)" + 
			"";

	public static final String GET_EXCHANGE_RATE_WITH_CURRENCY = "select currency_default exchangeRate,CURRENCY_CONVER_FROM fromCurrency, CURRENCY_CONVER_TO toCurrency from currency_master  where currency_code=? ";

	public static final String getVoyageVesselSectorList = "SELECT voy.VOYAGE_ID voyageCode, vessel.VESSEL_CODE vesselCode,vessel.vessel_name vesselName, "
			+ "voy.SECTOR_ID sectorId, sector.SECTOR_NAME sectorName FROM VOYAGE voy "
			+ "left join vessel_master vessel on vessel.VESSEL_CODE = voy.VESSEL_ID "
			+ "left join SECTOR_MASTER sector on sector.SECTOR_CODE = voy.SECTOR_ID where rownum<100";

	public static final String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";

	public static final String AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO ="SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),6)) as int)+1 as text),3,'0') END AS VOUCHER_NO "
			+ "FROM CASHBANK_PAY_HDR where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	public static final String AUTOGEN_FOR_SINGAPORE ="SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),9)) as int)+1 as text),5,'0') END AS VOUCHER_NO "
			+ "FROM CASHBANK_PAY_HDR where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	public static final String AUTOGEN_FOR_MALAYSIA ="SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),6,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),8)) as int)+1 as text),5,'0') END AS VOUCHER_NO "
			+ "FROM CASHBANK_PAY_HDR where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	
	public static final String AUTOGEN_FOR_CHINA ="SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),9)) as int)+1 as text),5,'0') END AS VOUCHER_NO "
			+ "FROM CASHBANK_PAY_HDR where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	public static final String AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI_OLD = "SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),5,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),5)) as int)+1 as text),4,'0') END AS VOUCHER_NO "
			+ "FROM CASHBANK_PAY_HDR where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	
	public static final String AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI = "SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),5,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),6)) as int)+1 as text),5,'0') END AS VOUCHER_NO "
			+ "FROM CASHBANK_PAY_HDR where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	public static final String AUTOGEN_CASHBANK_VOUCHER_NO = " select ? || nvl(lpad(to_char(max(to_number(substr(VOUCHER_NO,?)))+1), "
			+ "decode(length(to_char(max(to_number(substr(VOUCHER_NO,?)))+1)),1,5,2,5,3,5,4,5,5,5,  "
			+ "length(to_char(max(to_number(substr(VOUCHER_NO,?)))+1))),'0'),'00001') AS VOUCHER_NO "
			+ "from CASHBANK_PAY_HDR where VOUCHER_NO like ? " + "AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";

	public static final String AUTOGEN_CASHBANK_VOUCHER_NO_DUBAI = " select ? || nvl(lpad(to_char(max(to_number(substr(VOUCHER_NO,?)))+1), "
			+ " decode(length(to_char(max(to_number(substr(VOUCHER_NO,?)))+1)),1,5,2,5,3,5,4,5,5,5, "
			+ " length(to_char(max(to_number(substr(VOUCHER_NO,?)))+1))),'0'),'00001') AS VOUCHER_NO "
			+ " from CASHBANK_PAY_HDR	where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	public static final String CHECK_COUNT1 = "select count(*) from cashbank_pay_hdr where voucher_dt  = to_date(? , 'DD/MM/YYYY') and bc_amount = ? and narration = ? and cheque_no = ?";
	
	public static final String CHECK_COUNT2 = "select count(*) from cashbank_pay_hdr where voucher_dt  = to_date(? , 'DD/MM/YYYY') and bc_amount = ? and narration = ? and null_or_empty(cheque_no)";

	/**
	 * Balance of one account head up to today, in the account's own currency. That is the ledger's
	 * TC (local_debit/local_credit); a row booked in some other currency is converted from BC.
	 * A blank row currency is the voucher header line, whose TC is already in the account currency.
	 * usd_balance is the ledger's BC, the figure the Trial Balance shows.
	 */
	public static final String GET_ACCOUNT_AVAILABLE_BALANCE = "select a.currency, a.rate, a.subgroup, "
			+ "coalesce(sum(case when coalesce(nullif(trim(g.currency_code),''), a.currency) = a.currency "
			+ "then coalesce(g.local_debit,0) - coalesce(g.local_credit,0) "
			+ "else (coalesce(g.debit,0) - coalesce(g.credit,0)) * a.rate end), 0) as balance, "
			+ "coalesce(sum(coalesce(g.debit,0) - coalesce(g.credit,0)), 0) as usd_balance "
			+ "from (select m.acct_head_code, trim(m.acct_currency) as currency, trim(m.subgroup_acct_code) as subgroup, "
			+ "case trim(m.acct_currency) when 'USD' then 1 when 'AED' then 3.6725 else coalesce(c.currency_default, 1) end as rate "
			+ "from account_head_master m left join currency_master c on c.currency_code = m.acct_currency "
			+ "where m.acct_head_code = ?) a "
			+ "left join general_ledger g on g.account_head = a.acct_head_code and g.ledger_dt::date <= current_date "
			+ "group by a.currency, a.rate, a.subgroup";

	/** Held until commit, so two payments posting from one account cannot both pass the balance check. */
	public static final String LOCK_ACCOUNT_FOR_PAYMENT = "select pg_advisory_xact_lock(hashtext('cbp-balance-' || ?))";

	public static final String SAVE_CASH_BANK_PMT_HDR = "INSERT into cashbank_pay_hdr(VOUCHER_NO, VOUCHER_DT,PAYMENT_TYPE, BANK_ACCT, EXCHANGE_RATE,CHEQUE_NO, CHEQUE_DT, BC_AMOUNT,TC_AMOUNT, "
			+ "NARRATION, created_by,created_dt,Paid_to, COMPANY_CODE,REF_NO,trade_flag,local_amt_aed,bank_type,draft_no) values(?,to_date(?,'dd-mm-yy'),?,?,?,COALESCE(?,'NA'),to_date(?,'dd-mm-yy'),?,?,?,?,now(),?,?,?,?,?,?,?)";

	public static final String GET_CASHBANK_PMT_HDR_LIST = " with filecount as ( " + 
			"select quotation_no,count(*) filecnt from quotation_files where quotation_no in (select voucher_no from cashbank_pay_hdr) group by quotation_no " + 
			")               " + 
			"select cbp.VOUCHER_NO cbVoucherNo,cbp.VOUCHER_NO as id,cbp.VOUCHER_NO as text,cbp.NARRATION as narration, TO_CHAR(cbp.VOUCHER_DT, 'DD/MM/YYYY') cashbankPmtDate, case when cbp.PAYMENT_TYPE = 'B' then 'Bank' when cbp.PAYMENT_TYPE = 'C' then 'Cash' else cbp.PAYMENT_TYPE end as paymentType,  " +
			"ahm.acct_head_code acctHeadCode, ahm.acct_head_name accountName, cbp.BC_AMOUNT bcAmountHdr, cbp.TC_AMOUNT tcAmountHdr, " + 
			"coalesce(GET_EMPNAME(cbp.CREATED_BY),'') createdBy, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView  " + 
			" ,  case when coalesce(filecnt,0)>0 then true else false end  as fileexist,cbp.cheque_no as chequeno,cbp.actual_voucher_no as reversedBy,revhdr.voucher_no as reversedFor  " +
			" from  CASHBANK_PAY_HDR cbp   left join account_head_master ahm on ahm.ACCT_HEAD_CODE=cbp.BANK_ACCT  left join CASHBANK_PAY_HDR revhdr on revhdr.actual_voucher_no = cbp.VOUCHER_NO " +
			" left join filecount on quotation_no=cbp.VOUCHER_NO " + 
			"  left join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = cbp.company_code where form_code= ? and user_id = ? and to_char( cbp.created_dt::date,'YYYY') >=extract('Year' from current_date)::varchar order by cbp.created_dt desc ";
	
	
	public static final String GET_CASHBANK_PMT_HDR_LIST_ALL = " with filecount as ( " + 
			"select quotation_no,count(*) filecnt from quotation_files where quotation_no in (select voucher_no from cashbank_pay_hdr) group by quotation_no " + 
			")               " + 
			"select cbp.VOUCHER_NO cbVoucherNo,cbp.VOUCHER_NO as id,cbp.VOUCHER_NO as text,cbp.NARRATION as narration, TO_CHAR(cbp.VOUCHER_DT, 'DD/MM/YYYY') cashbankPmtDate, case when cbp.PAYMENT_TYPE = 'B' then 'Bank' when cbp.PAYMENT_TYPE = 'C' then 'Cash' else cbp.PAYMENT_TYPE end as paymentType,  " +
			"ahm.acct_head_code acctHeadCode, ahm.acct_head_name accountName,cbp.bank_type as bankMode ,cbp.BC_AMOUNT bcAmountHdr, cbp.TC_AMOUNT tcAmountHdr, " + 
			"coalesce(GET_EMPNAME(cbp.CREATED_BY),'') createdBy, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView  " + 
			" ,  case when coalesce(filecnt,0)>0 then true else false end  as fileexist,cbp.cheque_no as chequeno,cbp.actual_voucher_no as reversedBy,revhdr.voucher_no as reversedFor  " +
			" from  CASHBANK_PAY_HDR cbp   left join account_head_master ahm on ahm.ACCT_HEAD_CODE=cbp.BANK_ACCT  left join CASHBANK_PAY_HDR revhdr on revhdr.actual_voucher_no = cbp.VOUCHER_NO " +
			" left join filecount on quotation_no=cbp.VOUCHER_NO " + 
			"  left join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = cbp.company_code where form_code= ? and user_id = ? order by cbp.created_dt desc ";
	
	public static final String getCashbanksearchList="select distinct voucher_no as id , voucher_no as text from cashbank_pay_hdr";
	public static final String GET_CASHBANK_PMT_SEARCH_LIST = " with filecount as ( " + 
			"select quotation_no,count(*) filecnt from quotation_files where quotation_no in (select voucher_no from cashbank_pay_hdr) group by quotation_no " + 
			")               " + 
			"select cbp.VOUCHER_NO cbVoucherNo,cbp.VOUCHER_NO as id,cbp.VOUCHER_NO as text,cbp.NARRATION as narration, TO_CHAR(cbp.VOUCHER_DT, 'DD/MM/YYYY') cashbankPmtDate, case when cbp.PAYMENT_TYPE = 'B' then 'Bank' when cbp.PAYMENT_TYPE = 'C' then 'Cash' else cbp.PAYMENT_TYPE end as paymentType,  " +
			"ahm.acct_head_code acctHeadCode, ahm.acct_head_name accountName, cbp.BC_AMOUNT bcAmountHdr, cbp.TC_AMOUNT tcAmountHdr, " + 
			"coalesce(GET_EMPNAME(cbp.CREATED_BY),'') createdBy, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView  " + 
			" ,  case when coalesce(filecnt,0)>0 then true else false end  as fileexist,cbp.cheque_no as chequeno,cbp.actual_voucher_no as reversedBy,revhdr.voucher_no as reversedFor  " +
			" from  CASHBANK_PAY_HDR cbp   left join account_head_master ahm on ahm.ACCT_HEAD_CODE=cbp.BANK_ACCT  left join CASHBANK_PAY_HDR revhdr on revhdr.actual_voucher_no = cbp.VOUCHER_NO " +
			" left join filecount on quotation_no=cbp.VOUCHER_NO " + 
			"  left join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = cbp.company_code where form_code= ? and user_id = ? and cbp.VOUCHER_NO=? order by cbp.created_dt desc ";
			
			/*"select cbp.VOUCHER_NO cbVoucherNo,cbp.VOUCHER_NO as id,cbp.VOUCHER_NO as text,cbp.NARRATION as narration, TO_CHAR(cbp.VOUCHER_DT, 'DD/MM/YYYY') cashbankPmtDate,"
			+ "ahm.acct_head_code acctHeadCode, ahm.acct_head_name accountName, cbp.BC_AMOUNT bcAmountHdr, cbp.TC_AMOUNT tcAmountHdr,coalesce(GET_EMPNAME(cbp.CREATED_BY),'') createdBy, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView"
			+ "  ,(select case when (select count(*) from quotation_files where quotation_no=cbp.VOUCHER_NO )>0 then true else false end) as fileexist from  CASHBANK_PAY_HDR cbp   left join account_head_master ahm on ahm.ACCT_HEAD_CODE=cbp.BANK_ACCT left join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = cbp.company_code where form_code= ? and user_id = ? order by cbp.created_dt desc";
*/
	public static final String SAVE_CASH_BANK_PMT_DTL = " Insert into CASHBANK_PAY_DTL (VOUCHER_NO ,ACCT_HEAD,ALLOCATED_BILL,CURRENCY ,CONVERSION_RATE , "
			+ " BC_AMOUNT ,TC_AMOUNT ,DEPT_CODE ,VESSEL_ID,VOYAGE_NO,SECTOR_ID,SUB_GROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT, "
			+ " AGENT ,LOCATION ,CUSTOMER ,SUPPLIER ,DESIGNATION ,COMPANY ,COST_CENTER ,QUANTITY_GO ,QUANTITY_FO ,PORT_SEQUENCE,FROM_DATE,TO_DATE,REF_NO,ASSET_CODE,jvtype,local_amt_aed,allocated_por) "
			+ " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'DD-MM-YYYY'),to_date(?,'DD-MM-YYYY'),?,?,?,?,?) ";

		public static final String getPmtOrderNoList = "select  id,text,sum(pmtOrderAmount) as pmtOrderAmount,supplier from(select DISTINCT a.payment_order_no as id,a.payment_order_no as text, "
	 + "a.payment_order_no pmtOrderNo,a.payment_order_dt pmtOrderDate ,(select pay_amount from payment_order b  "
	 +  "where b.payment_order_no=a.payment_order_no and pur_inv_no=invoice_no)as pmtOrderAmount,COMPANY_name pmtOrderName,Acct_head_Code acctHeadCode,supplier "
	   + " from payment_order a,VW_ACCOUNT_CODES V ,purchase_invoice_hdr where a.approved_by is not null and "
	    + "  a.payment_order_no not in(select ALLOCATED_BILL from CASHBANK_PAY_DTL) and V.COMPANY_code=supplier and pur_inv_no=invoice_no)   as aa "
	   +  "  where supplier= ? group by id,text,acctHeadcode,supplier";


	public static final String GET_PAYMENT_VOUCHER_HDR = "select VOUCHER_NO as cbVoucherNo,VOUCHER_NO as draftNo,to_char(VOUCHER_DT,'dd/mm/yyyy') as cashbankPmtDate,PAYMENT_TYPE as pmtType,COMPANY_CODE as companyName, "
			+ " BANK_ACCT as accountName,EXCHANGE_RATE as exchange_rate,PAID_TO as paidTo,"
			+ " CHEQUE_NO as chequeNo,to_char(CHEQUE_DT,'dd/mm/yyyy') as chequeDate,BC_AMOUNT as bcAmountHdr, "
			+ " NARRATION as narration,TC_AMOUNT as tcAmountHdr,JV_NO as jvNo,trade_flag as tradeflag,local_amt_aed as localAmount,bank_type as bankMode from cashbank_pay_hdr where VOUCHER_NO=? ";

	// exchangeRate/exchangerate collide in CashBankPaymentBean under BeanPropertyRowMapper when
	// the alias is "exchangeRate" (both lowercase to "exchangerate"). The header queries above
	// alias it "exchange_rate", which only exchangeRate answers to. Kept for the edit screen's
	// separate rate call.
	public static final String GET_PAYMENT_VOUCHER_HDR_EXCHANGE_RATE_ONLY =
			"select EXCHANGE_RATE from cashbank_pay_hdr where VOUCHER_NO=? ";

	// The header has no currency column - its currency is the bank/cash account's currency,
	// the same value get_bank_account_head_list gives the form.
	public static final String GET_ACCOUNT_HEAD_CURRENCY =
			"select acct_currency from account_head_master where acct_head_code=? ";

	public static final String GET_PAYMENT_VOUCHER_DTL = " select SUB_GROUP_CODE as cbpdtlSubgroupCode,ACCT_HEAD as cbpdtlAccountHead, "
			+ " SUB_ACCOUNT_CODE as cbdtlsubAccountCode,ALLOCATED_BILL as cbpdtlPmtOrderNo, "
			+ " CURRENCY as cbpdtlCurrencyCode,CONVERSION_RATE as cbpdtlExgRate,BC_AMOUNT as cbpDtlBcAmount, "
			+ " TC_AMOUNT as cbpDtlTcAmount,VESSEL_ID as vesselCode,VOYAGE_NO as voyageCode ,SECTOR_ID as sectorCode "
			+ " ,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode, "
			+ " CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode, "
			+ " COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence "
			+ "  ,DEPT_CODE as departmentCode,TO_CHAR(FROM_DATE,'dd-mm-yyyy') as fromDate,TO_CHAR(TO_DATE,'dd-mm-yyyy') as toDate,local_amt_aed as localAmount from  cashbank_pay_dtl where VOUCHER_NO=? order by SL_NO asc";
	
	public static final String DELETE_CBPAYMENT_DTL = " DELETE FROM CASHBANK_PAY_DTL where VOUCHER_NO=?";

	public static final String DELETE_CBPAYMENT_HDR = " DELETE FROM CASHBANK_PAY_HDR where VOUCHER_NO=?";

	public static final String UPDATE_CBPAYMENT_HDR = " UPDATE CASHBANK_PAY_HDR SET VOUCHER_DT =to_date(? ,'dd-mm-yyyy'),PAYMENT_TYPE=?,BANK_ACCT=?,EXCHANGE_RATE=?, "
			+ " CHEQUE_NO =?,CHEQUE_DT=to_date(? ,'dd-mm-yyyy'),BC_AMOUNT=?,TC_AMOUNT=?,NARRATION=?,MODIFIED_BY=?,MODIFIED_DT=now(), "
			+ " PAID_TO=?,COMPANY_CODE=? where VOUCHER_NO=? ";

	public static String DELETE_CBP_HEADER = "DELETE FROM CASHBANK_PAY_HDR WHERE VOUCHER_NO=?";

	public static String DELETE_CBP_DTL = "DELETE FROM CASHBANK_PAY_DTL WHERE VOUCHER_NO=?";

	public static String UPDATE_CBPAYMENT_HDR_STATUS = "UPDATE CASHBANK_PAY_HDR SET REVERSE_BB='Y' WHERE VOUCHER_NO=?";

	public static String REVERSE_GENERAL_LEDGER_RECORDS = " INSERT INTO GENERAL_LEDGER(LEDGER_DT,ACCOUNT_HEAD,PARTICULARS,DEBIT,CREDIT,BALANCE,FINANCIAL_YEAR, "
			+ " SUB_GROUP_CODE,CURRENCY_CODE,CONVERSION_RATE,LOCAL_DEBIT,LOCAL_CREDIT,SL_NO,COMPANY_CODE,SUB_ACCOUNT_CODE) "
			+ " select LEDGER_DT,ACCOUNT_HEAD,PARTICULARS,CREDIT,DEBIT,BALANCE,FINANCIAL_YEAR,SUB_GROUP_CODE, "
			+ " CURRENCY_CODE,CONVERSION_RATE,LOCAL_CREDIT,LOCAL_DEBIT,SL_NO,COMPANY_CODE,SUB_ACCOUNT_CODE from GENERAL_LEDGER "
			+ " WHERE PARTICULARS= ? ";

	public static String GET_PAYMENT_STATUS = "select COALESCE(REVERSE_BB,'N') as ReverseBB from CASHBANK_PAY_HDR WHERE VOUCHER_NO =?";
	
	public static String get_bp_date = "select to_char(voucher_dt,'dd/mm/yyyy') as invoicedate from CASHBANK_PAY_HDR WHERE VOUCHER_NO =?";


	public static String SAVE_CASH_BANK_PMT_INV_DTL = ""
			+ "INSERT INTO CB_PAYMENT_INVOICE_DTL (PAYMENT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,PAYMENT_ORDER_NO,PAYMENT_ORDER_DT,rcd_amt_aed) "
			+ "select ?,case when strpos(PO.PUR_INV_NO, '_') > 0 THEN substr(PO.PUR_INV_NO, 1, strpos(PO.PUR_INV_NO, '_') -1) Else PO.PUR_INV_NO "
			+ "end as INVOICE_NO, "
			+ "COALESCE(PI.BC_AMOUNT, PCN.BC_AMOUNT,va.BC_AMOUNT) as INVOICE_AMT,coalesce(PO.PAY_AMOUNTUSD,0) - coalesce(cpid.rcd_amt_local,0)   as RCD_AMT_USD,  coalesce(PO.PAY_AMOUNT,0) - coalesce(cpid.rcd_amt_usd,0)  as RCD_AMT_LOCAL, "
			+ "COALESCE(PI.SUPPLIER,PCN.pur_creditnote_acct_head,va.supplier,debitnote_dtl.sub_account_code) as ACCT_HEAD,0.0 as ADVANCE,?,TO_DATE(?,'DD-MM-YYYY'),coalesce(po.local_amt_aed,0) - coalesce(cpid.rcd_amt_aed,0) from PAYMENT_ORDER PO "
			+ "left join PURCHASE_INVOICE_HDR PI ON  case when strpos(PO.PUR_INV_NO, '_') > 0 THEN substr(PO.PUR_INV_NO, 1, strpos(PO.PUR_INV_NO, '_') -1) "
			+ "Else PO.PUR_INV_NO end = PI.INVOICE_NO "
			+ "left join PURCHASE_CREDITNOTE_HDR PCN ON case when strpos(PO.PUR_INV_NO, '_') > 0 "
			+ " THEN substr(PO.PUR_INV_NO, 1, strpos(PO.PUR_INV_NO, '_') -1) "
			+ " Else PO.PUR_INV_NO end = PCN.PUR_CREDITNOTE_NO "
			+ " left join voyage_provi_alloc va ON case when strpos(PO.PUR_INV_NO, '_') > 0 "
			+ " THEN substr(PO.PUR_INV_NO, 1, strpos(PO.PUR_INV_NO, '_') -1) "
			+ " Else PO.PUR_INV_NO end = va.invoice_no "
			+ " left join debitnote_dtl on debitnote_no = PO.PUR_INV_NO "
			+ "LEFT JOIN ( "
			+ "SELECT payment_order_no,invoice,SUM(rcd_amt_usd) AS rcd_amt_usd, "
			+ "SUM(rcd_amt_local) AS rcd_amt_local,sum(rcd_amt_aed) as rcd_amt_aed "
			+ "FROM cb_payment_invoice_dtl GROUP BY payment_order_no,invoice "
			+ ") cpid ON cpid.payment_order_no = po.payment_order_no and cpid.invoice = po.pur_inv_no "
			+ "where po.PAYMENT_ORDER_NO=? and (coalesce(PO.PAY_AMOUNTUSD,0) - coalesce(cpid.rcd_amt_local,0)) !=0.0";
	
	/*
	 * Live allocations, written when a voucher is posted. No status column here: a row in
	 * cb_payment_invoice_dtl is an actual allocation by definition. The draft/actual flag
	 * lives on cb_payment_invoice_dtl_temp, where a row starts 'D' and is flipped to 'A'
	 * by MARK_CBP_INV_DTL_TEMP_ACTUAL once the draft posts.
	 */
	public static String SAVE_CASH_BANK_PMT_INV_DTL_ALLOCATION_NEW = "INSERT INTO CB_PAYMENT_INVOICE_DTL (PAYMENT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,PAYMENT_ORDER_NO,PAYMENT_ORDER_DT,rcd_amt_aed)"
			+ "values(?,?,?,?,?,?,?,?,TO_DATE(?,'DD-MM-YYYY'),?)";
	
	public static String SAVE_CASH_BANK_PMT_INV(String paymentOrderNo,String voucherNo,String userId) {
		String query = "select sp_add_payment_allocation('" + paymentOrderNo + "','"+voucherNo+ "','"+userId+"')";
		return query;
	}

	public static String SAVE_CASH_BANK_PMT_INV_DTL_CURRENTDT = "INSERT INTO CB_PAYMENT_INVOICE_DTL (PAYMENT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,PAYMENT_ORDER_NO,PAYMENT_ORDER_DT,rcd_amt_aed) "
			+ "select ?,case when strpos(PO.PUR_INV_NO, '_') > 0 THEN substr(PO.PUR_INV_NO, 1, strpos(PO.PUR_INV_NO, '_') -1) Else PO.PUR_INV_NO "
			+ "end as INVOICE_NO, "
			+ "COALESCE(PI.BC_AMOUNT, PCN.BC_AMOUNT,va.bc_amount) as INVOICE_AMT,PO.PAY_AMOUNTUSD as RCD_AMT_USD,PO.PAY_AMOUNT as RCD_AMT_LOCAL, "
			+ "COALESCE(PI.SUPPLIER,PCN.pur_creditnote_acct_head,va.supplier) as ACCT_HEAD,0.0 as ADVANCE,?,now(),COALESCE(po.local_amt_aed,0) from PAYMENT_ORDER PO "
			+ "left join PURCHASE_INVOICE_HDR PI ON  case when strpos(PO.PUR_INV_NO, '_') > 0 THEN substr(PO.PUR_INV_NO, 1, strpos(PO.PUR_INV_NO, '_') -1) "
			+ "Else PO.PUR_INV_NO end = PI.INVOICE_NO "
			+ " left join PURCHASE_CREDITNOTE_HDR PCN ON case when strpos(PO.PUR_INV_NO, '_') > 0 "
			+ " THEN substr(PO.PUR_INV_NO, 1, strpos(PO.PUR_INV_NO, '_') -1) "
			+ " Else PO.PUR_INV_NO end = PCN.PUR_CREDITNOTE_NO "
			+ " left join voyage_provi_alloc va ON case when strpos(PO.PUR_INV_NO, '_') > 0 "
			+ " THEN substr(PO.PUR_INV_NO, 1, strpos(PO.PUR_INV_NO, '_') -1) "
			+ " Else PO.PUR_INV_NO end = va.invoice_no "
			+ " where PAYMENT_ORDER_NO=? ";
	
	public static String DELETE_CBPAYMENTINV_DTL = "DELETE FROM CB_PAYMENT_INVOICE_DTL WHERE PAYMENT_VOUCHER_NO=?";

	public static String GET_LPO_LIST = "select LPO_NO as id,LPO_NO as text from LPO_HDR where LPO_NO NOT IN ( Select PURCHASE_NO from PURCHASE_INVOICE_HDR) AND SUPPLIER=?";

	public static String UPDATE_JVNO_CASHBANK_HDR = " UPDATE CASHBANK_PAY_HDR SET JV_NO = ? WHERE VOUCHER_NO=? ";

	public static String UPDATE_ACTUALNO_CASHBANK_HDR = " UPDATE CASHBANK_PAY_HDR SET ACTUAL_VOUCHER_NO = ? WHERE VOUCHER_NO=? ";

/*	public static String GET_PREPAID_TRANSACTION = "select purchase_inv_no as voucherNo,act_name as prepaidCode,TC_AMOUNT as tcAmount,BC_AMOUNT as bcAmount,"
			+ "TO_CHAR(FROM_DATE,'dd-mm-yyyy') as fromDate,TO_CHAR(TO_DATE,'dd-mm-yyyy') as toDate,COMPANY as companyCode, "
			+ "sht_details AS narration ,CURRENCY as currencyCode,exchange_rate as exchangeRate "
			+ "from purchase_invoice_dtl where  substr(act_name,1,4)=?";*/
	
	public static String GET_PREPAID_TRANSACTION ="select voucherno,prepaidCode,totalAmount,bcAmount,tcAmount,temp2.narration,currencyCode,exchangeRate,fromDate,toDate, "
			+ "dayAmount, max(pe.created_date) maxOfcdate,case when max(pe.created_date) is null "
			+ "then (current_date::date-fromDate::date)::text "
			+ "when extract(month from max(pe.created_date)) = extract(month from toDate::date) "
			+ "then extract(day from toDate::date)::text else (current_date::date-max(pe.created_date)::date)::text end as daysCount, "
			+ "companyCode from ( select pin_no as voucherno,pd.act_name as prepaidCode,pd.bc_amount as totalAmount,sum(balance) as bcAmount, "
			+ "sum(balance)*pd.exchange_rate as tcAmount,pd.sht_details AS narration ,pd.CURRENCY as currencyCode, "
			+ "pd.exchange_rate as exchangeRate ,pd.from_date fromDate,pd.to_date toDate, "
			+ "round(pd.bc_amount/((pd.to_date::date-pd.from_date::date)+1),2) as dayAmount,pd.company as companyCode from "
			+ "(WITH X as (select particulars as pin_no,sum(coalesce(debit,0.0)-coalesce(credit,0.0)) as balance "
			+ "from general_ledger where particulars like '%PIN16%' and sub_group_code =? group by particulars), "
			+ "Y as (select pin_no,sum(coalesce(debit,0.0)-coalesce(credit,0.0)) as balance from general_ledger "
			+ "where pin_no in (select particulars from general_ledger where particulars like '%PIN16%' and sub_group_code =?) "
			+ "and sub_group_code=? group by pin_no) select pin_no,balance from X union select pin_no,balance "
			+ "from Y order by pin_no desc ) temp left join purchase_invoice_dtl pd on pin_no = pd.purchase_inv_no "
			+ "where pd.from_date is not null and pd.to_date is not null group by pin_no,pd.from_date,pd.to_date, "
			+ "pd.bc_amount,pd.act_name, pd.sht_details,pd.CURRENCY,pd.exchange_rate,pd.company) temp2 left join prepaid_expense_entry pe "
			+ "on voucherno=pe.voucher_no group by voucherno,prepaidCode,totalAmount,bcAmount,tcAmount,temp2.narration, "
			+ "currencyCode,exchangeRate,fromDate,toDate,dayAmount,companyCode";

	public static String GET_PREPAID_EXPENSE_MAPPING = "select EXPENSE_CODE as expenseCode from PREPAID_EXPENSES_MAPPING where PREPAID_EXP_CODE=?";

	public static String GET_REF_NO_BANK_FEEDER = "select replace( 'GBP18' || to_char( COALESCE(max(substr(REF_NO,7,5)):: int,0) +1,'00000'),' ','') from CASHBANK_PAY_HDR where substr(REF_NO,0,6) like 'GBP18%'";

	public static String GET_REF_NO_BANK_OWNERS = "select replace( 'OBP18' || to_char( COALESCE(max(substr(REF_NO,7,5)):: int,0) +1,'00000'),' ','') from CASHBANK_PAY_HDR where substr(REF_NO,0,6) like 'OBP18%'";

	public static String GET_REF_NO_CASH_FEEDER = "select replace( 'GCP18' || to_char( COALESCE(max(substr(REF_NO,7,5)):: int,0) +1,'00000'),' ','') from CASHBANK_PAY_HDR where substr(REF_NO,0,6) like 'GCP18%'";

	public static String GET_REF_NO_CASH_OWNERS = "select replace( 'OCP18' || to_char( COALESCE(max(substr(REF_NO,7,5)):: int,0) +1,'00000'),' ','') from CASHBANK_PAY_HDR where substr(REF_NO,0,6) like 'OCP18%'";

	public static String GET_ASSET_DEPRECIATION_CURRENT_MONTH="select assetNo,accountHeadCode,bcAmount,currentAssetValue,TO_CHAR(startDate,'dd-mm-yyyy') startDate, "
			+ "TO_CHAR(endDate,'dd-mm-yyyy') endDate,companyCode,currencyCode,exchangeRate, "
			+ "round(bcAmount/((endDate::date-startDate::date)+1),2) as dayAmount, "
			+ "case when max(ad.created_date) is null "
			+ "then (current_date::date-startDate::date)::text "
			+ "when extract(month from max(ad.created_date)) = extract(month from endDate::date) "
			+ "then extract(day from endDate::date)::text else (current_date::date-max(ad.created_date)::date)::text end as daysCount from ( "
			+ "with current as( "
			+ "with x as(select total_bc_amount,asset_no from asset_master_new),y as (select credit-debit as acc_dep_value,asset_code  from ( "
			+ "select COALESCE(sum(credit),0.0) as credit,COALESCE(sum(debit),0.0) as debit,asset_code from general_ledger "
			+ "where  sub_group_code='1001' and asset_code is not null group by asset_code) as temp) "
			+ "select (x.total_bc_amount - y.acc_dep_value) as current_asset_value,asset_no from y left join x on x.asset_no=y.asset_code "
			+ "union select total_bc_amount,asset_no from asset_master_new where asset_no not in(select asset_code  from ( "
			+ "select COALESCE(sum(credit),0.0) as credit,COALESCE(sum(debit),0.0) as debit,asset_code from general_ledger "
			+ "where  sub_group_code='1001' and asset_code is not null group by asset_code) as temp) ) "
			+ "select amn.asset_no as assetNo,account_head_code as accountHeadCode,total_bc_amount bcAmount,current_asset_value as currentAssetValue, "
			+ "dep_start_dt startDate,dep_end_dt as endDate,company_code as companyCode , amn.currency_code currencyCode,amn.ex_rate exchangeRate "
			+ "from asset_master_new amn left join current cur on cur.asset_no = amn.asset_no "
			+ "where current_date between dep_start_dt and dep_end_dt and is_invoiced ='Y' and is_sale_scrapped is null) temp "
			+ "left join asset_depreciation ad on ad.asset_code=temp.assetno "
			+ "group by assetNo,accountHeadCode,bcAmount,currentAssetValue,startDate,endDate,companyCode,endDate,startDate,currencyCode,exchangeRate";

	public static String GET_DEP_AND_ACC_DEP_CODE ="select depreciation_code,acc_depreciation_code from asset_depreciation_mapping  where account_code =?";

	public static String ADD_ASSET_DEPRACIATION =" insert into asset_depreciation  (asset_code ,account_head_code,dep_start_dt, dep_end_dt, "
			+ " depreciation_code , acc_depreciation_code,created_date,company_code,currency_code,bc_amount,tc_amount,exchange_rate) values (?,?,to_date(?,'DD-MM-YYYY'),to_date(?,'DD-MM-YYYY'),?,?,current_date,?,?,?,?,?)";

	public static String ADD_PREPAID_EXPENSE_CODE =" insert into prepaid_expense_entry(voucher_no,prepaid_code,prepaid_trn_tc_amount,prepaid_trn_bc_amount,from_date, "
			+ " to_date,posting_code,narration,currency_code,exchange_rate,is_approved,created_date,company_code) "
			+ " values(?,?,?,?,TO_DATE(?,'DD-MM-YYYY'),TO_DATE(?,'DD-MM-YYYY'),?,?,?,?,?,now(),?)";

	public static final String getAttributeList = "SELECT ACCOUNT_CODE acctHeadCode, ATTRIBUTE_NAME attributeName FROM ACCOUNT_ATTRIBUTE_MAPPING WHERE ACCOUNT_CODE=? ";

	public static final String GET_PAYMENT_VOUCHER_VIEW_HDR = ""
			+ "select Cpayhdr.VOUCHER_NO as cbVoucherNo,to_char(Cpayhdr.VOUCHER_DT,'dd/mm/yyyy') as cashbankPmtDate,cpayhdr.PAYMENT_TYPE as pmtType, "
			+ "			Cpayhdr.COMPANY_CODE as companyCode, Cpayhdr.COMPANY_CODE||'-'||Comp.Company_Name as companyName,comp.display_name as displayName, Comp.address as companyAddress,Comp.display_address as displayAddress, Comp.CURRENCY as companyCurrency, "
			+ "			cpayhdr.BANK_ACCT as acctHeadCode, cpayhdr.BANK_ACCT||'-'||ahm.acct_head_name accountName,ahm.acct_currency as acctCurrency,COALESCE(cpayhdr.EXCHANGE_RATE,0) as exchangeRate,cpayhdr.draft_no as draftNo,COALESCE(em1.EMP_NAME,cpayhdr.level1_approved_by) as level1ApprovedBy,COALESCE(em2.EMP_NAME,cpayhdr.level2_approved_by) as level2ApprovedBy,cpayhdr.level1_remarks as level1Remarks,cpayhdr.level2_remarks as level2Remarks,cpayhdr.PAID_TO as paidTo, "
			+ "			cpayhdr.CHEQUE_NO as chequeNo,to_char(cpayhdr.CHEQUE_DT,'dd/mm/yyyy') as chequeDate,cpayhdr.BC_AMOUNT as bcAmountHdr, "
			+ "			cpayhdr.NARRATION as narration,cpayhdr.TC_AMOUNT as tcAmountHdr,cpayhdr.jv_no as jvNo,EM.EMP_NAME as createdBy, case when Cpayhdr.COMPANY_CODE ='C0001' then cpayhdr.jv_no else cpayhdr.REF_NO end as refNo,cpayhdr.trade_flag as tradeflag,cpayhdr.jv_no as intercompanyJv,coalesce(to_char(chm.created_dt,'dd/mm/yyyy'),to_char(cpayhdr.created_dt,'dd/mm/yyyy')) as createddate,to_char(cpayhdr.created_dt,'dd/mm/yyyy') as approveddate,COALESCE(cpayhdr.local_amt_aed,0) as localAmount,Cpayhdr.bank_type as bankMode from CASHBANK_PAY_HDR cpayhdr "
			// Joined on draft_no, not on narration as it used to be. Matching free text was
			// always loose - two vouchers with the same wording matched each other's drafts -
			// but it was survivable while this table only held drafts still in the chain.
			// Now that posting retires a draft instead of deleting it the table keeps every
			// draft ever raised, so narration collisions (recurring monthly payments, copied
			// vouchers) would multiply this into several rows and queryForObject would throw,
			// leaving the View / Print screen blank. draft_no is the exact key.
			+ "			left join CASHBANK_pay_hdr_temp chm on chm.VOUCHER_NO = cpayhdr.draft_no "
			+ "			LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = Cpayhdr.Company_Code "
			+ "			LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = cpayhdr.BANK_ACCT "
			+ "			LEFT JOIN EMPLOYEE_MASTER EM on EM.EMP_ID= Cpayhdr.CREATED_BY LEFT JOIN EMPLOYEE_MASTER em1 on em1.EMP_ID = cpayhdr.level1_approved_by LEFT JOIN EMPLOYEE_MASTER em2 on em2.EMP_ID = cpayhdr.level2_approved_by  where cpayhdr.VOUCHER_NO=?";
	
	public static final String GET_PAYMENT_VOUCHER_VIEW_INVOICE_DTL = "  select INVOICE as invoiceNo, RCD_AMT_LOCAL as receivedAmount,RCD_AMT_USD as receivedAmountUSD,payment_order_no as payOrderNo from cb_payment_invoice_dtl WHERE PAYMENT_VOUCHER_NO=? and not null_or_empty(invoice)";

	public static final String GET_PAYMENT_VOUCHER_VIEW_INVOICE_DTL_PRINT ="SELECT DISTINCT\r\n" +
			"    cpid.INVOICE as invoiceNo,\r\n" +
			"    vpiv.party_invoice_no as partyInvoiceNo,\r\n" +
			"    COALESCE(cpid.RCD_AMT_LOCAL,0) as receivedAmount,\r\n" +
			"    COALESCE(cpid.RCD_AMT_USD,0) as receivedAmountUSD,\r\n" +
			"    cpid.payment_order_no as payOrderNo,\r\n" +
			"    vpiv.invoice_dt InvoiceDate,\r\n" +
			"    vpiv.CURRENCY currency,\r\n" +
			"    COALESCE(vpiv.RATE,0) exchangeRate\r\n" +
			"FROM cb_payment_invoice_dtl cpid\r\n" +
			"LEFT JOIN VIEW_PAYMENT_INFO_VIEW_TEST vpiv \r\n" +
			"       ON vpiv.invoice_no = cpid.invoice\r\n" +
			"WHERE PAYMENT_VOUCHER_NO=? \r\n" +
			"    AND NOT null_or_empty(invoice); ";

	public static final String GET_PAYMENT_ORDER_NO = "  select distinct(payment_order_no) as payOrderNo from cb_payment_invoice_dtl WHERE PAYMENT_VOUCHER_NO=? and not null_or_empty(invoice)";

	public static final String GET_ADVANCE_PAYMENT_LIST_WITH_CUSTOMER_AND_COMPANY = " select CPD.VOUCHER_NO as id,CPD.VOUCHER_NO as text from cashbank_pay_dtl CPD "
			+ " LEFT JOIN cashbank_pay_hdr CPH ON CPH.VOUCHER_NO = CPD.VOUCHER_NO "
			+ " where ACCT_HEAD ='10070002' and CPD.SUB_ACCOUNT_CODE=? AND CPD.COMPANY=? and cpd.allocated_to is null group by CPD.VOUCHER_NO";
	
	public static final String GET_TEMP_ADV_AMOUNT = " select currency,coalesce(SUM(b.TC_AMOUNT),0) TC_AMOUNT,Coalesce(SUM(b.BC_AMOUNT),0) as AMOUNT ,to_char(voucher_dt, 'dd/mm/yyyy') voucherdt  " + 
			"from cashbank_pay_hdr a join cashbank_pay_dtl b using(voucher_no) where ACCT_HEAD='10070002'   " + 
			"	 and a.VOUCHER_NO= ? AND SUB_ACCOUNT_CODE=? AND COMPANY=? group by currency,voucher_dt ";
			
			/*"select currency,coalesce(SUM(TC_AMOUNT),0) TC_AMOUNT,Coalesce(SUM(BC_AMOUNT),0) as AMOUNT "
			+ "from cashbank_pay_dtl where ACCT_HEAD='10070002' "
			+ "and VOUCHER_NO= ? AND SUB_ACCOUNT_CODE=? AND COMPANY=? group by currency ";*/

	public static final String ALLOCATE_INVOICE_LIST = "INSERT INTO CB_PAYMENT_INVOICE_DTL (PAYMENT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE) values (?,?,?,?,?,?,0.0)";
	
	public static final String UPDATE_CASHBANK_PAY_DTL="UPDATE cashbank_pay_dtl SET Allocated_to=? where ACCT_HEAD='10070002' and VOUCHER_NO = ?";

	/*TEMP*/
	
	/**
	 * Next draft number, from a sequence so it can never repeat.
	 *
	 * This used to be MAX(voucher_no)+1 over cashbank_pay_hdr_temp. That table only holds
	 * drafts still in the approval chain - posting deletes the row - so the maximum fell
	 * back as drafts completed and the next draft was handed a number an earlier one had
	 * already used. DCBP0005 ended up naming five unrelated payments that way.
	 *
	 * It matters because the draft number is the only link between a draft and its
	 * notifications, its payment orders and the voucher it becomes. Reusing it silently
	 * merges records belonging to different payments.
	 *
	 * nextval only ever moves forward, including across rollbacks - a draft that fails to
	 * save burns its number instead of handing it to the next one. Section 6 of
	 * cbp_two_level_approval.sql creates the sequence and sets it past every number
	 * already issued.
	 */
	public static String DRAFT_VOUCHER = "SELECT 'DCBP' || lpad(v::text, GREATEST(4, length(v::text)), '0') "
			+ " FROM (SELECT nextval('cbp_draft_no_seq') AS v) s";
	
	public static final String GET_CASHBANK_PMT_HDR_LIST_DRAFT = "select cbp.VOUCHER_NO draftNo,cbp.VOUCHER_NO as id,cbp.VOUCHER_NO as text,cbp.NARRATION as narration, TO_CHAR(cbp.VOUCHER_DT, 'DD/MM/YYYY') cashbankPmtDate,"
			+ "ahm.acct_head_code acctHeadCode, ahm.acct_head_name accountName, cbp.BC_AMOUNT bcAmountHdr, cbp.TC_AMOUNT tcAmountHdr, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView"
			+ ", COALESCE(cbp.approval_level,0) approvalLevel, COALESCE(cbp.approval_status,'PENDING') approvalStatus, cbp.PAYMENT_TYPE as pmtType, cbp.created_by as createdBy, cbp.level1_approver as level1Approver, cbp.level1_approved_by as level1ApprovedBy, TO_CHAR(cbp.level1_approved_dt, 'DD/MM/YYYY HH24:MI') level1ApprovedDt, cbp.rejected_by as rejectedBy, TO_CHAR(cbp.rejected_dt, 'DD/MM/YYYY HH24:MI') rejectedDt, COALESCE(cbp.rejected_level,0) as rejectedLevel, cbp.reject_remarks as rejectRemarks, cbp.level1_remarks as level1Remarks, cbp.level2_remarks as level2Remarks from  cashbank_pay_hdr_temp cbp   left join account_head_master ahm on ahm.ACCT_HEAD_CODE=cbp.BANK_ACCT left join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = cbp.company_code where form_code= ? and user_id = ? and COALESCE(cbp.is_deleted,'N') = 'N' order by cbp.created_dt desc";

	public static final String GET_PAYMENT_VOUCHER_HDR_TEMP = "select VOUCHER_NO as cbVoucherNo,VOUCHER_NO as draftNo,draft_mode draftMode,to_char(VOUCHER_DT,'dd/mm/yyyy') as cashbankPmtDate,PAYMENT_TYPE as pmtType,COMPANY_CODE as companyName, "
			+ " BANK_ACCT as accountName,EXCHANGE_RATE as exchange_rate,PAID_TO as paidTo,"
			+ " CHEQUE_NO as chequeNo,to_char(CHEQUE_DT,'dd/mm/yyyy') as chequeDate,BC_AMOUNT as bcAmountHdr, "
			+ " NARRATION as narration,TC_AMOUNT as tcAmountHdr,JV_NO as jvNo,draft_mode draftMode,bank_type as bankMode,level1_approver as level1Approver,COALESCE(local_amt_aed,0) as localAmount,created_by as createdBy,COALESCE(approval_level,0) as approvalLevel,COALESCE(approval_status,'PENDING') as approvalStatus,level1_approved_by as level1ApprovedBy,TO_CHAR(level1_approved_dt,'DD/MM/YYYY HH24:MI') as level1ApprovedDt,rejected_by as rejectedBy,TO_CHAR(rejected_dt,'DD/MM/YYYY HH24:MI') as rejectedDt,COALESCE(rejected_level,0) as rejectedLevel,reject_remarks as rejectRemarks from cashbank_pay_hdr_temp where VOUCHER_NO=? and COALESCE(is_deleted,'N') = 'N' ";
	
	public static String getFileList = " select file_name as filename,quotation_no invoiceno from quotation_files where quotation_no= ? ";

	public static final String GET_PAYMENT_VOUCHER_DTL_TEMP = " select SUB_GROUP_CODE as cbpdtlSubgroupCode,ACCT_HEAD as cbpdtlAccountHead, "
			+ " SUB_ACCOUNT_CODE as cbdtlsubAccountCode,ALLOCATED_BILL as cbpdtlPmtOrderNo, "
			+ " CURRENCY as cbpdtlCurrencyCode,CONVERSION_RATE as cbpdtlExgRate,BC_AMOUNT as cbpDtlBcAmount, "
			+ " TC_AMOUNT as cbpDtlTcAmount,VESSEL_ID as vesselCode,VOYAGE_NO as voyageCode ,SECTOR_ID as sectorCode "
			+ " ,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode, "
			+ " CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode, "
			+ " COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence,ASSET_CODE as assetCode,COALESCE(local_amt_aed,0) as localAmount "
			+ "  ,DEPT_CODE as departmentCode,TO_CHAR(FROM_DATE,'dd-mm-yyyy') as fromDate,TO_CHAR(TO_DATE,'dd-mm-yyyy') as toDate from  cashbank_pay_dtl_temp where VOUCHER_NO=? order by SL_NO asc";

	public static final String UPDATE_CBPAYMENT_HDR_TEMP = " UPDATE cashbank_pay_hdr_temp SET VOUCHER_DT =to_date(? ,'dd-mm-yyyy'),PAYMENT_TYPE=?,BANK_ACCT=?,EXCHANGE_RATE=?, "
			+ " CHEQUE_NO =?,CHEQUE_DT=to_date(? ,'dd-mm-yyyy'),BC_AMOUNT=?,TC_AMOUNT=?,NARRATION=?,MODIFIED_BY=?,MODIFIED_DT=now(), "
			+ " PAID_TO=?,COMPANY_CODE=?,local_amt_aed=?,bank_type=?,level1_approver=? "
			+ " where VOUCHER_NO=? and COALESCE(is_deleted,'N') = 'N' ";
	
	/**
	 * Retires a draft instead of deleting it.
	 *
	 * Drafts used to be removed outright once level 2 posted them, which threw away the
	 * approval trail and - because the draft number came from MAX+1 over this table - freed
	 * the number for the next draft to reuse. DCBP0005 ended up naming five unrelated
	 * payments that way.
	 *
	 * actual_voucher_no records what the draft became, so a retired row says which of the
	 * two ways it ended: posted if it is set, deleted by the maker if it is not.
	 */
	public static String RETIRE_CBP_HEADER_TEMP = "UPDATE CASHBANK_PAY_HDR_TEMP "
			+ " SET is_deleted = 'Y', actual_voucher_no = ? WHERE VOUCHER_NO = ?";

	/**
	 * Retires a draft the maker deleted. Separate from the statement above rather than
	 * passing a null through it: JdbcTemplate cannot infer the SQL type of a bare null, and
	 * leaving actual_voucher_no empty is the whole point here - it is what says this draft
	 * was abandoned rather than posted.
	 */
	public static String RETIRE_CBP_HEADER_TEMP_DELETED = "UPDATE CASHBANK_PAY_HDR_TEMP "
			+ " SET is_deleted = 'Y', actual_voucher_no = NULL WHERE VOUCHER_NO = ?";

	/**
	 * Detail rows of a live draft, cleared so an edit can rewrite them. This one is still a
	 * real delete: it removes the rows of a draft that is being re-saved, not a finished
	 * one. A retired draft keeps its details - they are the record of what was approved.
	 */
	public static String DELETE_CBP_DTL_TEMP = "DELETE FROM CASHBANK_PAY_DTL_TEMP WHERE VOUCHER_NO=?";


	public static String getMaerskGroupInvoiceNo = " select single_inv_no from  group_invoice_mapping_gi where general_inv_no =? ";
	
	public static final String getDraftFileCount = "select count(*) from quotation_files where quotation_no = ?";
	public static final String SAVE_CASH_BANK_PMT_HDR_DRAFT = "INSERT into cashbank_pay_hdr_temp (VOUCHER_NO, VOUCHER_DT,PAYMENT_TYPE, BANK_ACCT, EXCHANGE_RATE,CHEQUE_NO, CHEQUE_DT, BC_AMOUNT,TC_AMOUNT, "
			+ "NARRATION, created_by,created_dt,Paid_to, COMPANY_CODE,REF_NO,draft_mode,local_amt_aed,bank_type,level1_approver) values(?,to_date(?,'dd-mm-yyyy'),?,?,?,COALESCE(?,'NA'),to_date(?,'dd-mm-yyyy'),?,?,?,?,now(),?,?,?,'D',?,?,?)";

	public static final String SAVE_CASH_BANK_PMT_DTL_DRAFT = " Insert into cashbank_pay_dtl_temp (VOUCHER_NO ,ACCT_HEAD,ALLOCATED_BILL,CURRENCY ,CONVERSION_RATE , "
			+ " BC_AMOUNT ,TC_AMOUNT ,DEPT_CODE ,VESSEL_ID,VOYAGE_NO,SECTOR_ID,SUB_GROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT, "
			+ " AGENT ,LOCATION ,CUSTOMER ,SUPPLIER ,DESIGNATION ,COMPANY ,COST_CENTER ,QUANTITY_GO ,QUANTITY_FO ,PORT_SEQUENCE,FROM_DATE,TO_DATE,REF_NO,ASSET_CODE,local_amt_aed ) "
			+ " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'DD-MM-YYYY'),to_date(?,'DD-MM-YYYY'),?,?,?) ";

	public static final String SELECT_UNALLOCATED_LIST = "select CPD.VOUCHER_NO paymentNo,vm.vendor_name vendorName,"
			+ "vm.acct_head_code acctHeadCode,CPD.bc_amount bcAmount,CPD.tc_amount tcAmount,CPD.COMPANY companyCode "
			+ "from cashbank_pay_dtl CPD LEFT JOIN cashbank_pay_hdr CPH ON CPH.VOUCHER_NO = CPD.VOUCHER_NO  "
			+ "left join vendor_master vm on vm.acct_head_code=CPD.sub_account_code "
			+ "where ACCT_HEAD ='10070002' and CPD.COMPANY=? "
			+ "and cpd.allocated_to is null and CPD.sub_account_code is not null";
	
	public static final String checkReverseExistOrNot = " select voucher_no,reverse_bb, actual_voucher_no from cashbank_pay_hdr  where voucher_no = ? ";


	public static final String checkPORCount = " select count(*) from payment_order where payment_order_no = ? ";


	public static final String checkRejectPORCount = " select count(*) from payment_order where payment_order_no = ? and rejected_by is not null ";


	public static final String fileuploadinvoicelistsetoff = " select file_name as filename,file_path as filepath from quotation_files where quotation_no  =? ";

	public static final String sGetNarNo="select voucher_no from cashbank_pay_hdr where narration  =?";


	public static final String SAVE_CASH_BANK_PMT_INV_DTL_ALLOCATION_DRAFT = "INSERT INTO cb_payment_invoice_dtl_temp (PAYMENT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,PAYMENT_ORDER_NO,PAYMENT_ORDER_DT,rcd_amt_aed,status)"
			+ "values(?,?,?,?,?,?,?,?,TO_DATE(?,'DD-MM-YYYY'),?,'D')";
	
	public static final String GET_PAYMENT_INVOICE_DTL_TEMP =
		    "SELECT payment_voucher_no, acct_head, invoice, " +
		    "rcd_amt_local, rcd_amt_usd, advance, sl_no, " +
		    "invoice_amt, payment_order_no, to_char(payment_order_dt,'dd/mm/yyyy') payment_order_dt, rcd_amt_aed " +
		    "FROM cb_payment_invoice_dtl_temp " +
		    "WHERE payment_voucher_no = ? and acct_head = ? and payment_order_no = ? AND status = 'D' " +
		    "ORDER BY sl_no";
	
	public static final String GET_PAYMENT_INVOICE_DTL_TEMP_VIEW =
		    "SELECT payment_voucher_no, acct_head, invoice, " +
		    "rcd_amt_local, rcd_amt_usd, advance, sl_no, " +
		    "invoice_amt, payment_order_no, to_char(payment_order_dt,'dd/mm/yyyy') payment_order_dt, rcd_amt_aed " +
		    "FROM cb_payment_invoice_dtl_temp " +
		    "WHERE payment_voucher_no = ?  AND status = 'D' " +
		    "ORDER BY sl_no";

	/*
	 * ===================================================================================
	 * Payment-type-filtered list queries (used by the separate Cash Payment / Bank
	 * Payment modules). These are exact clones of the base list queries above with an
	 * additional "and cbp.PAYMENT_TYPE = ?" predicate. The base queries are left
	 * untouched so the combined Cash Bank Payment module keeps its original behaviour.
	 * PAYMENT_TYPE is 'C' (Cash) or 'B' (Bank).
	 * ===================================================================================
	 */
	public static final String GET_CASHBANK_PMT_HDR_LIST_BYTYPE = GET_CASHBANK_PMT_HDR_LIST
			.replace("order by cbp.created_dt desc", "and cbp.PAYMENT_TYPE = ? order by cbp.created_dt desc");

	public static final String GET_CASHBANK_PMT_HDR_LIST_ALL_BYTYPE = GET_CASHBANK_PMT_HDR_LIST_ALL
			.replace("order by cbp.created_dt desc", "and cbp.PAYMENT_TYPE = ? order by cbp.created_dt desc");

	public static final String GET_CASHBANK_PMT_SEARCH_LIST_BYTYPE = GET_CASHBANK_PMT_SEARCH_LIST
			.replace("order by cbp.created_dt desc", "and cbp.PAYMENT_TYPE = ? order by cbp.created_dt desc");

	/**
	 * Cash / Bank draft list, restricted to the drafts this user has any business seeing:
	 *
	 *   - the maker, for their own drafts
	 *   - the level 1 approver the draft was routed to
	 *   - a level 2 approver, once the draft has cleared level 1
	 *   - an oversight approver (configured at level 1 but not selectable in the dropdown,
	 *     i.e. Admin), who sees everything
	 *
	 * Applied only to this by-type variant. The combined Cash Bank Payment module has no
	 * approval chain, so its draft list is deliberately left unfiltered.
	 *
	 * Parameter order after the replace: formCode, userId, paymentType, userId x3.
	 */
	public static final String GET_CASHBANK_PMT_HDR_LIST_DRAFT_BYTYPE = GET_CASHBANK_PMT_HDR_LIST_DRAFT
			.replace("order by cbp.created_dt desc",
					"and cbp.PAYMENT_TYPE = ? "
					+ " and ( cbp.created_by = ? "
					+ "        or cbp.level1_approver = ? "
					+ "        or exists ( select 1 from cbp_approval_config c "
					+ "                     where c.user_id = ? and c.is_active = 'Y' "
					+ "                       and (c.payment_type is null or c.payment_type = cbp.PAYMENT_TYPE) "
					+ "                       and ( c.approval_level = 2 "
					+ "                             or ( c.approval_level = 1 "
					+ "                                  and c.user_id not in (select user_id from view_cbp_level1_approver) ) ) ) ) "
					+ " order by cbp.created_dt desc");

	/* Unallocated-advance / manual-allocation lists scoped to the module's Cash/Bank type.
	 * Both base queries join cashbank_pay_hdr (alias CPH), so we filter on CPH.PAYMENT_TYPE. */
	public static final String SELECT_UNALLOCATED_LIST_BYTYPE = SELECT_UNALLOCATED_LIST + " and CPH.PAYMENT_TYPE = ? ";

	public static final String GET_ADVANCE_PAYMENT_LIST_WITH_CUSTOMER_AND_COMPANY_BYTYPE =
			GET_ADVANCE_PAYMENT_LIST_WITH_CUSTOMER_AND_COMPANY
			.replace("group by CPD.VOUCHER_NO", "and CPH.PAYMENT_TYPE = ? group by CPD.VOUCHER_NO");

	/* =====================================================================================
	 * Two-level draft approval (Cash Payment / Bank Payment).
	 *
	 * A draft lives in cashbank_pay_hdr_temp until Level 2 approves it; only then is it
	 * promoted into cashbank_pay_hdr / cashbank_pay_dtl and the draft rows removed.
	 *
	 *   approval_level  0 = awaiting Level 1, 1 = Level 1 done / awaiting Level 2
	 *   approval_status PENDING | REJECTED
	 *
	 * Schema for these lives in resources/sql/cbp_two_level_approval.sql.
	 * ===================================================================================== */

	/** Levels the given user may approve. payment_type NULL in config = both modules. */
	public static final String GET_CBP_APPROVER_LEVELS = "select approval_level from cbp_approval_config "
			+ " where user_id = ? and is_active = 'Y' and (payment_type is null or payment_type = ?) order by approval_level";

	/**
	 * The levels a user holds anywhere, across both payment types.
	 *
	 * Deliberately not filtered on payment_type: this drives the Stage dropdown on the
	 * notifications screen, which spans Cash and Bank together. Someone configured for
	 * level 1 on Cash only still needs "Awaiting Approval 1" among their choices.
	 */
	public static final String GET_CBP_APPROVER_LEVELS_ANY_TYPE = "select distinct approval_level "
			+ " from cbp_approval_config where user_id = ? and is_active = 'Y' order by approval_level";

	/** Guard query: is this user configured for this level? Drives the server-side check. */
	public static final String COUNT_CBP_APPROVER_FOR_LEVEL = "select count(*) from cbp_approval_config "
			+ " where user_id = ? and approval_level = ? and is_active = 'Y' and (payment_type is null or payment_type = ?)";

	/** Current approval state of one draft, read before any approve/reject is allowed. */
	public static final String GET_CBP_DRAFT_APPROVAL_STATE = "select VOUCHER_NO as draftNo, PAYMENT_TYPE as pmtType, "
			+ " COMPANY_CODE as companyName, created_by as createdBy, COALESCE(approval_level,0) as approvalLevel, "
			+ " COALESCE(approval_status,'PENDING') as approvalStatus, level1_approver as level1Approver, level1_remarks as level1Remarks from cashbank_pay_hdr_temp "
			+ " where VOUCHER_NO = ? and COALESCE(is_deleted,'N') = 'N'";

	/** Level 1 sign-off. Guarded on the current level so a double-click cannot skip Level 2. */
	public static final String APPROVE_CBP_DRAFT_LEVEL1 = "update cashbank_pay_hdr_temp set approval_level = 1, "
			+ " approval_status = 'PENDING', level1_approved_by = ?, level1_approved_dt = now(), level1_remarks = ?, "
			+ " rejected_by = null, rejected_dt = null, rejected_level = null, reject_remarks = null "
			+ " where VOUCHER_NO = ? and COALESCE(is_deleted,'N') = 'N' and COALESCE(approval_level,0) = 0 and COALESCE(approval_status,'PENDING') <> 'REJECTED'";

	/** Level 2 sign-off. Stamped before promotion so the audit trail survives in the log table. */
	public static final String APPROVE_CBP_DRAFT_LEVEL2 = "update cashbank_pay_hdr_temp set approval_level = 2, "
			+ " level2_approved_by = ?, level2_approved_dt = now(), level2_remarks = ? "
			+ " where VOUCHER_NO = ? and COALESCE(is_deleted,'N') = 'N' and COALESCE(approval_level,0) = 1 and COALESCE(approval_status,'PENDING') <> 'REJECTED'";

	/** Reject at either level: the draft drops back to the maker with the approver's remark. */
	public static final String REJECT_CBP_DRAFT = "update cashbank_pay_hdr_temp set approval_level = 0, "
			+ " approval_status = 'REJECTED', rejected_by = ?, rejected_dt = now(), rejected_level = ?, reject_remarks = ?, "
			+ " level1_approved_by = null, level1_approved_dt = null, "
			+ " level1_remarks = case when ?::int = 1 then ? else level1_remarks end, "
			+ " level2_remarks = case when ?::int = 2 then ? else null end "
			+ " where VOUCHER_NO = ? and COALESCE(is_deleted,'N') = 'N'";

	/** Editing a draft restarts the chain, so an approved voucher cannot be altered after sign-off. */
	public static final String RESET_CBP_DRAFT_APPROVAL = "update cashbank_pay_hdr_temp set approval_level = 0, "
			+ " approval_status = 'PENDING', level1_approved_by = null, level1_approved_dt = null, "
			+ " level2_approved_by = null, level2_approved_dt = null, rejected_by = null, rejected_dt = null, "
			+ " rejected_level = null, reject_remarks = null, level1_remarks = null, level2_remarks = null "
			+ " where VOUCHER_NO = ? and COALESCE(is_deleted,'N') = 'N'";

	/** Reuses the existing draft log table rather than introducing another audit table. */
	public static final String SAVE_CBP_APPROVAL_LOG = "insert into cbp_draft_logs (draft_no, log, user_id, type) values (?,?,?,?)";

	/* -------------------------------------------------------------------------------------
	 * Draft voucher, shaped for the View screen.
	 *
	 * The approval popup reuses views/finance/transaction/cashbankPaymentView, which binds
	 * friendly names (accountName, accountHeadName, subAccountName, companyName) that the
	 * plain draft-edit queries never selected. These two mirror GET_PAYMENT_VOUCHER_VIEW_HDR
	 * and PaymentInformationQueryUtil.GET_PAYMENT_VOUCHER_VIEW_DTL against the _temp tables
	 * so a draft renders in that screen exactly like a posted voucher does.
	 * ------------------------------------------------------------------------------------- */

	public static final String GET_DRAFT_VOUCHER_VIEW_HDR = ""
			+ "select Cpayhdr.VOUCHER_NO as cbVoucherNo,Cpayhdr.VOUCHER_NO as draftNo,to_char(Cpayhdr.VOUCHER_DT,'dd/mm/yyyy') as cashbankPmtDate,cpayhdr.PAYMENT_TYPE as pmtType, "
			+ " Cpayhdr.COMPANY_CODE as companyCode, Cpayhdr.COMPANY_CODE||'-'||Comp.Company_Name as companyName,comp.display_name as displayName, Comp.address as companyAddress,Comp.display_address as displayAddress, Comp.CURRENCY as companyCurrency, "
			+ " cpayhdr.BANK_ACCT as acctHeadCode, cpayhdr.BANK_ACCT||'-'||ahm.acct_head_name accountName,ahm.acct_currency as acctCurrency,COALESCE(NULLIF(cpayhdr.EXCHANGE_RATE,0)::numeric, ROUND((cpayhdr.TC_AMOUNT/NULLIF(cpayhdr.BC_AMOUNT,0))::numeric,2), 0) as exchange_rate,cpayhdr.PAID_TO as paidTo, "
			+ " cpayhdr.CHEQUE_NO as chequeNo,to_char(cpayhdr.CHEQUE_DT,'dd/mm/yyyy') as chequeDate,cpayhdr.BC_AMOUNT as bcAmountHdr, "
			+ " cpayhdr.NARRATION as narration,cpayhdr.TC_AMOUNT as tcAmountHdr,cpayhdr.jv_no as jvNo,COALESCE(EM.EMP_NAME,cpayhdr.CREATED_BY) as createdBy,cpayhdr.REF_NO as refNo, "
			+ " to_char(cpayhdr.created_dt,'dd/mm/yyyy') as createddate,COALESCE(cpayhdr.local_amt_aed,0) as localAmount,Cpayhdr.bank_type as bankMode,cpayhdr.draft_mode as draftMode, "
			+ " COALESCE(cpayhdr.approval_level,0) as approvalLevel,COALESCE(cpayhdr.approval_status,'PENDING') as approvalStatus, "
			+ " cpayhdr.level1_approved_by as level1ApprovedBy,TO_CHAR(cpayhdr.level1_approved_dt,'DD/MM/YYYY HH24:MI') as level1ApprovedDt, "
			+ " cpayhdr.rejected_by as rejectedBy,TO_CHAR(cpayhdr.rejected_dt,'DD/MM/YYYY HH24:MI') as rejectedDt, "
			+ " COALESCE(cpayhdr.rejected_level,0) as rejectedLevel,cpayhdr.reject_remarks as rejectRemarks, "
			+ " cpayhdr.level1_remarks as level1Remarks,cpayhdr.level2_remarks as level2Remarks "
			+ " from CASHBANK_PAY_HDR_TEMP cpayhdr "
			+ " LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = Cpayhdr.Company_Code "
			+ " LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = cpayhdr.BANK_ACCT "
			+ " LEFT JOIN EMPLOYEE_MASTER EM on EM.EMP_ID= Cpayhdr.CREATED_BY where cpayhdr.VOUCHER_NO=?";

	public static final String GET_DRAFT_VOUCHER_VIEW_DTL = "select SUB_GROUP_CODE as cbpdtlSubgroupCode,Sg.Sub_Group_Acct_Name as subGroupAcctName, ACCT_HEAD as cbpdtlAccountHead, ACCT_HEAD||'-'||COALESCE(ahm.ACCT_HEAD_NAME,'') accountHeadName, "
			+ "SUB_ACCOUNT_CODE as cbdtlsubAccountCode,COALESCE(SUB_ACCOUNT_CODE,'')||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(SM.NAME,'') as subAccountName, "
			+ "ALLOCATED_BILL as cbpdtlPmtOrderNo,  CB.CURRENCY as cbpdtlCurrencyCode,CONVERSION_RATE as cbpdtlExgRate,BC_AMOUNT as cbpDtlBcAmount, "
			+ "TC_AMOUNT as cbpDtlTcAmount ,VESSEL_ID as vesselCode,COALESCE(vess.VESSEL_NAME,'') as vesselName, VOYAGE_NO as voyageCode ,COALESCE(SECTOR_ID,'') as sectorCode, "
			+ "COALESCE(sect.SECTOR_NAME,'') as sectorName,EMPLOYEE as employeeCode,CB.PORT as portCode,AGENT as agentCode,CB.LOCATION as countryCode, "
			+ "CUSTOMER as customerCode,COALESCE(mlo.mlo_name,'') customerName, SUPPLIER as supplierCode, COALESCE(vm.vendor_name,'') as supplierName, "
			+ "DESIGNATION as designationCode, CB.COMPANY as companyCode, CM.SHORT_NAME as companyName, "
			+ "COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence "
			+ ",DEPT_CODE as departmentCode,ASSET_CODE as assetCode,COALESCE(local_amt_aed,0) as localAmount from  CASHBANK_PAY_DTL_TEMP CB "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = SUB_GROUP_CODE "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = ACCT_HEAD "
			+ "LEFT JOIN  MLO_MASTER mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN  payer_Master payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE=SUB_ACCOUNT_CODE "
			+ "LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN COMPANY_MASTER CM on CM.COMPANY_CODE = CB.COMPANY "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = CB.VESSEL_ID LEFT JOIN Sector_Master sect on sect.Sector_Code = CB.SECTOR_ID "
			+ "where VOUCHER_NO=? order by SL_NO asc";

	/**
	 * Invoice allocations for a draft, shaped exactly like GET_PAYMENT_VOUCHER_VIEW_INVOICE_DTL_PRINT
	 * so the approval popup can render the same Invoice Details table the View screen shows.
	 * Same aliases, against cb_payment_invoice_dtl_temp.
	 */
	public static final String GET_DRAFT_VOUCHER_VIEW_INVOICE_DTL = "SELECT DISTINCT "
			+ "    cpid.INVOICE as invoiceNo, "
			+ "    vpiv.party_invoice_no as partyInvoiceNo, "
			+ "    COALESCE(cpid.RCD_AMT_LOCAL,0) as receivedAmount, "
			+ "    COALESCE(cpid.RCD_AMT_USD,0) as receivedAmountUSD, "
			+ "    cpid.payment_order_no as payOrderNo, "
			+ "    to_char(cpid.payment_order_dt,'dd/mm/yyyy') as paymentOrderDt, "
			+ "    vpiv.invoice_dt InvoiceDate, "
			+ "    vpiv.CURRENCY currency, "
			+ "    COALESCE(vpiv.RATE,0) exchangeRate, cpid.status as allocStatus "
			+ "FROM cb_payment_invoice_dtl_temp cpid "
			+ "LEFT JOIN VIEW_PAYMENT_INFO_VIEW_TEST vpiv ON vpiv.invoice_no = cpid.invoice "
			+ "WHERE cpid.PAYMENT_VOUCHER_NO=? AND cpid.status = 'D' AND NOT null_or_empty(cpid.invoice)";

	/**
	 * Draft allocations are kept when a draft is posted - flipped to 'A' instead of deleted -
	 * so the invoice-allocation trail outlives the draft header and detail rows.
	 */
	public static final String MARK_CBP_INV_DTL_TEMP_ACTUAL =
			"UPDATE cb_payment_invoice_dtl_temp SET status = 'A', actual_voucher_no = ? WHERE payment_voucher_no = ? AND status = 'D'";

	/** Re-saving a draft replaces only its live rows; retained 'A' history is left alone. */
	public static final String DELETE_CBP_INV_DTL_TEMP_DRAFT =
			"DELETE FROM cb_payment_invoice_dtl_temp WHERE payment_voucher_no = ? AND status = 'D'";

	/**
	 * Stamps the approvers onto the posted voucher, run straight after promotion.
	 *
	 * cashbank_pay_hdr_temp holds the approval trail but is deleted as part of posting, so
	 * without this the printed voucher could not name who reviewed or approved it.
	 */
	public static final String STAMP_CBP_HDR_APPROVERS = "UPDATE cashbank_pay_hdr SET level1_approved_by = ?, "
			+ " level1_approved_dt = to_timestamp(?, 'DD/MM/YYYY HH24:MI'), level2_approved_by = ?, level2_approved_dt = now(), "
			+ " level1_remarks = ?, level2_remarks = ? WHERE VOUCHER_NO = ?";

	/* =====================================================================================
	 * Approval notifications
	 *
	 * One row per recipient per event, so read state is per person. Schema lives in
	 * resources/sql/cbp_two_level_approval.sql (section 1e).
	 * ===================================================================================== */

	/** Everyone configured to approve a level for a payment type - the fan-out list. */
	public static final String GET_CBP_APPROVERS_FOR_LEVEL = "select user_id from cbp_approval_config "
			+ " where approval_level = ? and is_active = 'Y' and (payment_type is null or payment_type = ?)";

	public static final String INSERT_CBP_NOTIFICATION = "insert into cbp_notification "
			+ " (module, draft_no, voucher_no, payment_type, recipient_user_id, raised_by, message) "
			+ " values ('CASHBANK_PAYMENT', ?, ?, ?, ?, ?, ?)";

	/**
	 * One row per draft, newest activity first.
	 *
	 * A draft that was submitted, cleared level 1 and then posted raised three separate
	 * notifications; showing them as three rows made the screen a log rather than a work
	 * list. They roll up into one row here, carrying the latest message and the count of
	 * events behind it.
	 *
	 * The stage is read from the draft itself - cashbank_pay_hdr_temp while it is in the
	 * chain, cashbank_pay_hdr once posted - rather than inferred from the messages, so a
	 * row is right even for an event that was never raised or was cleaned up. A draft in
	 * neither table was deleted, which is REMOVED.
	 *
	 * Level 1 sign-off is read from the temp header while in flight and from the posted
	 * voucher afterwards, because promotion deletes the temp row. That is what the
	 * level1/level2 columns on cashbank_pay_hdr are for.
	 *
	 * Notifications with no draft_no cannot be rolled up, so they group on their own id
	 * and stay one row each.
	 */
	private static final String CBP_NOTIFICATION_BODY = "WITH mine AS ( "
			+ "   SELECT n.notification_id, n.draft_no, n.voucher_no, n.payment_type, n.raised_by, "
			+ "          n.message, n.is_read, n.created_dt, n.recipient_user_id, "
			+ "          COALESCE(n.draft_no, '#' || n.notification_id::text) AS grp "
			+ "     FROM cbp_notification n WHERE n.recipient_user_id = ? "
			+ "), rolled AS ( "
			+ "   SELECT m.grp, MAX(m.draft_no) AS draft_no, MAX(m.voucher_no) AS voucher_no, "
			+ "          MAX(m.payment_type) AS payment_type, MAX(m.recipient_user_id) AS me, MIN(m.created_dt) AS first_dt, "
			+ "          MAX(m.created_dt) AS last_dt, COUNT(*) AS event_count, "
			+ "          SUM(CASE WHEN m.is_read = 'N' THEN 1 ELSE 0 END) AS unread_count, "
			+ "          MIN(m.notification_id) AS first_id, "
			+ "          string_agg(m.notification_id::text, ',') AS ids "
			+ "     FROM mine m GROUP BY m.grp "
			+ "), latest AS ( "
			+ "   SELECT DISTINCT ON (m.grp) m.grp, m.message, m.raised_by "
			+ "     FROM mine m ORDER BY m.grp, m.created_dt DESC, m.notification_id DESC "
			+ "), src AS ( "
			/*
			 * Resolves each draft's ONE authoritative source row.
			 *
			 * A draft number is not a permanent identity - DRAFT_VOUCHER assigns the next
			 * one as MAX(voucher_no)+1 over cashbank_pay_hdr_temp, a table rows are DELETED
			 * from on posting, so once enough drafts have posted the number recycles. "the
			 * SAME text draft number" can therefore legitimately name two unrelated drafts
			 * from two different points in time: an old, already-posted one still sitting
			 * in cashbank_pay_hdr, and a brand new one now live in cashbank_pay_hdr_temp.
			 *
			 * The previous version of this query joined both tables on that text number
			 * with plain LEFT JOINs. Two failures followed: cashbank_pay_hdr is not unique
			 * on draft_no once it is reused, so the join fanned out into one output ROW PER
			 * historical voucher that ever carried the number - the "same draft 3 times"
			 * symptom. And level1Name/level1Dt/level2Name/level2Dt were COALESCE'd from h
			 * and t independently column by column, so a live draft's own (recent, correct)
			 * level 1 signer could be shown next to an unrelated old voucher's stage and
			 * level 2 signer - the "stage says Approved, Level 2 says Pending" symptom.
			 *
			 * Fixed here by resolving ONE row from ONE source per draft, never a blend:
			 *   - if the number is CURRENTLY live in cashbank_pay_hdr_temp, that IS this
			 *     draft right now and wins outright - a recycled number cannot be both
			 *     live and posted at once, so nothing else needs to be considered;
			 *   - otherwise, cashbank_pay_hdr is matched on voucher_no (the exact voucher
			 *     this draft's own "approved and posted" notification recorded - unique,
			 *     unambiguous), falling back to the newest row still sharing the draft
			 *     number only for history predating that voucher_no capture; LATERAL ...
			 *     LIMIT 1 guarantees at most one row however many old postings share it.
			 */
			+ "   SELECT r.grp, "
			+ "          t.VOUCHER_NO AS live_no, t.approval_status AS live_status, "
			+ "          t.approval_level AS live_level, t.CREATED_BY AS live_created_by, "
			+ "          t.level1_approved_by AS live_l1_by, t.level1_approved_dt AS live_l1_dt, "
			+ "          hh.VOUCHER_NO AS posted_no, hh.CREATED_BY AS posted_created_by, "
			+ "          hh.level1_approved_by AS posted_l1_by, hh.level1_approved_dt AS posted_l1_dt, "
			+ "          hh.level2_approved_by AS posted_l2_by, hh.level2_approved_dt AS posted_l2_dt, "
			// Only the posted voucher carries trade_flag - a draft has no such column,
			// because ticking the box hides "Save as Draft" and the payment goes straight
			// to the accounts. So a live draft is never a trade transaction, and a NULL
			// here simply means "not posted yet".
			+ "          hh.trade_flag AS posted_is_trade "
			+ "     FROM rolled r "
			// Retired drafts are still in this table now that posting flags them instead of
			// deleting them, so "live" has to mean is_deleted = 'N' - otherwise every posted
			// draft would read as still sitting in the approval chain.
			+ "     LEFT JOIN cashbank_pay_hdr_temp t ON t.VOUCHER_NO = r.draft_no "
			+ "                                     AND COALESCE(t.is_deleted,'N') = 'N' "
			+ "     LEFT JOIN LATERAL ( "
			+ "         SELECT h1.* FROM cashbank_pay_hdr h1 "
			+ "          WHERE h1.VOUCHER_NO = r.voucher_no "
			+ "             OR (r.voucher_no IS NULL AND h1.DRAFT_NO = r.draft_no) "
			+ "          ORDER BY (CASE WHEN r.voucher_no IS NOT NULL AND h1.VOUCHER_NO = r.voucher_no "
			+ "                         THEN 0 ELSE 1 END), h1.created_dt DESC "
			+ "          LIMIT 1 "
			+ "     ) hh ON true "
			+ "), detail AS ( "
			+ "SELECT r.first_id AS notificationId, r.ids AS notificationIds, r.draft_no AS draftNo, "
			// Only a POSTED voucher has a voucher number. While the draft is still live its
			// "number" is just the draft number again, and any posted_no found alongside it
			// belongs to an older draft that recycled the same text - so blank, not both.
			+ "       CASE WHEN s.live_no IS NOT NULL THEN NULL "
			+ "            ELSE COALESCE(s.posted_no, r.voucher_no) END AS voucherNo, r.payment_type AS paymentType, "
			/*
			 * Raised By is the person who MADE this draft, not whoever acted on it last.
			 *
			 * It used to be latest.raised_by - the actor behind the most recent event - so
			 * a draft raised by Sheena showed "Subhasis" the moment Subhasis approved it at
			 * level 1, because approving raises the next notification and stamps the
			 * approver as its raised_by. Who approved and when is already spelled out by
			 * the Level 1 / Level 2 columns, so that reading was both wrong to the eye and
			 * redundant.
			 *
			 * Read from the draft itself, live row first. The fallback to latest.raised_by
			 * only bites when the draft exists in neither table (deleted), where nothing
			 * authoritative survives; the notification history alone cannot be trusted to
			 * name the maker there, because a recycled number's oldest events belong to a
			 * different draft entirely.
			 */
			+ "       CASE WHEN s.live_no IS NOT NULL   THEN s.live_created_by "
			+ "            WHEN s.posted_no IS NOT NULL THEN s.posted_created_by "
			+ "            ELSE l.raised_by END AS raisedBy, "
			+ "       COALESCE(emr.EMP_NAME, CASE WHEN s.live_no IS NOT NULL   THEN s.live_created_by "
			+ "                                   WHEN s.posted_no IS NOT NULL THEN s.posted_created_by "
			+ "                                   ELSE l.raised_by END) AS raisedByName, "
			+ "       l.message AS message, r.event_count AS eventCount, r.unread_count AS unreadCount, "
			+ "       CASE WHEN r.unread_count > 0 THEN 'N' ELSE 'Y' END AS isRead, "
			+ "       to_char(r.first_dt, 'DD Mon YY HH24:MI') AS createdDt, "
			+ "       to_char(r.last_dt,  'DD Mon YY HH24:MI') AS lastDt, "
			// r.voucher_no is the last-resort fallback, for a draft posted before
			// cashbank_pay_hdr.draft_no existed: src finds nothing on either side, but the
			// level 2 notification itself recorded the voucher number at the time, which is
			// enough to know it was approved. Without it every voucher posted before that
			// column was added reads as "Draft Deleted".
			+ "       CASE WHEN s.live_no IS NOT NULL AND s.live_status = 'REJECTED' THEN 'REJECTED' "
			+ "            WHEN s.live_no IS NOT NULL AND COALESCE(s.live_level,0) >= 1 THEN 'AWAITING2' "
			+ "            WHEN s.live_no IS NOT NULL THEN 'AWAITING1' "
			+ "            WHEN s.posted_no IS NOT NULL THEN 'APPROVED' "
			+ "            WHEN r.voucher_no IS NOT NULL THEN 'APPROVED' "
			+ "            ELSE 'REMOVED' END AS stage, "
			// Both members of each pair come from the SAME src row (live or posted, never
			// mixed) - see the src CTE above for why that matters.
			+ "       COALESCE(em1.EMP_NAME, CASE WHEN s.live_no IS NOT NULL THEN s.live_l1_by ELSE s.posted_l1_by END) AS level1Name, "
			+ "       to_char(CASE WHEN s.live_no IS NOT NULL THEN s.live_l1_dt ELSE s.posted_l1_dt END, 'DD Mon YY HH24:MI') AS level1Dt, "
			// Level 2 is blank while the draft is live. It has by definition not reached
			// level 2 yet - it is still sitting in the temp table - so the only level 2
			// signer reachable from here would be the one belonging to an older draft that
			// recycled this number, which is how a level-1 draft came to display a level 2
			// approver and a date from a voucher it has nothing to do with.
			+ "       CASE WHEN s.live_no IS NOT NULL THEN NULL "
			+ "            ELSE COALESCE(em2.EMP_NAME, s.posted_l2_by) END AS level2Name, "
			+ "       CASE WHEN s.live_no IS NOT NULL THEN NULL "
			+ "            ELSE to_char(s.posted_l2_dt, 'DD Mon YY HH24:MI') END AS level2Dt, "
			// Kept raw for the sort - the displayed lastDt is text and would order 'Aug'
			// before 'Jul'.
			+ "       r.last_dt AS sort_dt, "
			// Entitlement, resolved per row rather than per user: a user configured for
			// Cash only must not have a Bank draft counted as theirs. The maker check keeps
			// their own drafts visible whatever stage those reach - a rejection is only
			// actionable by them, so it can never be filtered away from them.
			+ "       s.posted_is_trade AS is_trade, "
			+ "       CASE WHEN r.me IN (s.posted_l1_by, s.posted_l2_by) THEN 'Y' ELSE 'N' END AS is_signer, "
			+ "       CASE WHEN s.posted_no IS NULL THEN 'N' ELSE 'Y' END AS has_posted, "
			+ "       CASE WHEN (CASE WHEN s.live_no IS NOT NULL THEN s.live_created_by "
			+ "                       ELSE s.posted_created_by END) = ? THEN 'Y' ELSE 'N' END AS is_own, "
			+ "       CASE WHEN EXISTS (SELECT 1 FROM cbp_approval_config c WHERE c.user_id = ? "
			+ "                          AND c.is_active = 'Y' AND c.approval_level = 1 "
			+ "                          AND (c.payment_type IS NULL OR c.payment_type = r.payment_type)) "
			+ "            THEN 'Y' ELSE 'N' END AS can_l1, "
			+ "       CASE WHEN EXISTS (SELECT 1 FROM cbp_approval_config c WHERE c.user_id = ? "
			+ "                          AND c.is_active = 'Y' AND c.approval_level = 2 "
			+ "                          AND (c.payment_type IS NULL OR c.payment_type = r.payment_type)) "
			+ "            THEN 'Y' ELSE 'N' END AS can_l2 "
			+ "  FROM rolled r "
			+ "  JOIN latest l ON l.grp = r.grp "
			+ "  JOIN src s ON s.grp = r.grp "
			+ "  LEFT JOIN EMPLOYEE_MASTER emr ON emr.EMP_ID = CASE WHEN s.live_no IS NOT NULL   THEN s.live_created_by "
			+ "                                                    WHEN s.posted_no IS NOT NULL THEN s.posted_created_by "
			+ "                                                    ELSE l.raised_by END "
			+ "  LEFT JOIN EMPLOYEE_MASTER em1 ON em1.EMP_ID = CASE WHEN s.live_no IS NOT NULL THEN s.live_l1_by ELSE s.posted_l1_by END "
			+ "  LEFT JOIN EMPLOYEE_MASTER em2 ON em2.EMP_ID = s.posted_l2_by "
			+ ") "
			/*
			 * An approver only sees the stages they can act on, plus the outcome.
			 *
			 * A level 2 approver has nothing to do with a draft still at level 1 - it may
			 * never reach them - so listing it is noise they have to read past. APPROVED
			 * stays visible to everyone as the outcome of work they were part of.
			 *
			 * REJECTED and REMOVED reach the maker only: a rejection is the maker's to
			 * correct, and a deleted draft opens nothing when clicked.
			 */
			/*
			 * Trade transactions are excluded outright.
			 *
			 * Ticking "Direct Save (No Approval)" posts the payment straight to the accounts
			 * without entering the chain, so it has no approval to report and no approver
			 * waiting on it - listing it is noise at best. It also reads WRONG: a payment
			 * that skipped approval resolves to stage APPROVED here purely because a posted
			 * voucher exists, which is the opposite of what happened.
			 *
			 * They appear at all only because a draft can be opened, ticked as trade and
			 * then direct-saved - the notifications raised during its earlier life as a
			 * draft outlive it. MBP2600356 and MBP2600370 are both that case: trade, posted,
			 * and with no level 1 or level 2 approver against them.
			 *
			 * NULL means not posted yet, which is never trade - a live draft cannot be one,
			 * since ticking the box withdraws "Save as Draft" entirely.
			 *
			 * The stage filter below is bracketed: without the parentheses the AND would
			 * bind to the first branch only and the other three would let trade rows back in.
			 */
			+ "SELECT * FROM detail d "
			+ " WHERE COALESCE(d.is_trade, false) = false "
			+ "   AND ( d.is_own = 'Y' "
			// APPROVED is the outcome, shown only to those part of it: the maker, whoever signed
			// level 1 or 2 on the voucher, and level 2 approvers (Ashok, Admin). A draft number is
			// reused after posting, so holding an old notification under the same number says
			// nothing about the voucher it now resolves to. No posted row to judge by (history
			// predating draft_no) keeps the old behaviour.
			+ "      OR (d.stage = 'APPROVED' AND (d.is_signer = 'Y' OR d.can_l2 = 'Y' OR d.has_posted = 'N')) "
			+ "      OR (d.stage = 'AWAITING1' AND d.can_l1 = 'Y') "
			+ "      OR (d.stage = 'AWAITING2' AND d.can_l2 = 'Y') ) ";

	/** Takes userId four times, then limit and offset. */
	public static final String GET_CBP_NOTIFICATIONS = CBP_NOTIFICATION_BODY
			+ " ORDER BY d.sort_dt DESC LIMIT ? OFFSET ?";

	/**
	 * Opening a rolled-up row marks every event behind it read, not just the one whose id
	 * the row happens to carry - otherwise a row the user has clearly seen stays bold.
	 * Guarded on the recipient, so a user only ever marks their own.
	 */
	public static final String MARK_CBP_NOTIFICATION_DRAFT_READ = "update cbp_notification "
			+ " set is_read = 'Y', read_dt = now() "
			+ " where recipient_user_id = ? and draft_no = ? and is_read = 'N'";

	/*
	 * Both counts are built on the same body as the list, so the header bell can never
	 * disagree with the screen it opens. Counting cbp_notification directly would badge a
	 * level 2 approver with level 1 drafts they are not shown - a number they cannot
	 * clear, on a screen that does not explain it.
	 *
	 * These count rolled-up drafts, not raw events, for the same reason: one draft that
	 * moved three times is one thing to look at.
	 *
	 * Both take userId four times.
	 */
	public static final String COUNT_CBP_NOTIFICATIONS = "SELECT COUNT(*) FROM ( "
			+ CBP_NOTIFICATION_BODY + " ) x";

	/** Drives the header bell badge. */
	public static final String COUNT_CBP_NOTIFICATIONS_UNREAD = "SELECT COUNT(*) FROM ( "
			+ CBP_NOTIFICATION_BODY + " ) x WHERE x.isread = 'N'";

	/** Guarded on the recipient so a user can only ever mark their own notifications. */
	public static final String MARK_CBP_NOTIFICATION_READ = "update cbp_notification set is_read = 'Y', read_dt = now() "
			+ " where notification_id = ? and recipient_user_id = ? and is_read = 'N'";

	public static final String MARK_ALL_CBP_NOTIFICATIONS_READ = "update cbp_notification set is_read = 'Y', read_dt = now() "
			+ " where recipient_user_id = ? and is_read = 'N'";

	/* =====================================================================================
	 * Draft delete
	 *
	 * Removes a draft outright - header, details, its allocations and its file rows. Only
	 * an un-approved draft can be deleted; once level 1 has signed, the maker must go
	 * through rejection instead. The physical files are archived, not unlinked - see
	 * archiveDraftFiles in the DAO.
	 * ===================================================================================== */

	/** Only this draft's own live allocations; retained 'A' history is never touched. */
	public static final String DELETE_CBP_INV_DTL_TEMP_ALL = "DELETE FROM cb_payment_invoice_dtl_temp "
			+ " WHERE payment_voucher_no = ? AND status = 'D'";

	public static final String DELETE_CBP_DRAFT_FILES = "DELETE FROM quotation_files WHERE quotation_no = ?";

	/* =====================================================================================
	 * Draft / voucher reference on the payment order (payment_order.draft_no)
	 *
	 * Set separately rather than through SAVE_PAYMENT_ORDER: that insert is positional with
	 * no column list and is shared by five modules, so it is left untouched.
	 * ===================================================================================== */

	/** At save time: the POR carries the draft that raised it. */
	public static final String SET_POR_DRAFT_NO = "update payment_order set draft_no = ? where payment_order_no = ?";

	/**
	 * At final approval: rewritten as "draft | voucher" so the draft is kept alongside the
	 * live voucher rather than being overwritten. The value is built in full each time, so
	 * re-running cannot append the voucher twice.
	 *
	 * The allocation rows are the link from draft to POR, and they survive posting.
	 */
	/*
	 * actual_voucher_no pins this to ONE posting.
	 *
	 * Selecting the payment orders by draft number alone matched every allocation ever
	 * made under that number, and draft numbers used to be recycled - so each time a new
	 * draft reused the number and posted, this rewrote the reference on the payment orders
	 * of the earlier, unrelated payments too. POR0144 belongs to MBP2600342 but ended up
	 * claiming MBP2600368 that way, along with three others.
	 *
	 * By the time this runs the allocations of this posting have already been flipped to
	 * 'A' with actual_voucher_no set (MARK_CBP_INV_DTL_TEMP_ACTUAL, during the save), so
	 * that column is an exact key - a posted voucher number is unique and never reused.
	 */
	public static final String SET_POR_DRAFT_AND_VOUCHER = "update payment_order set draft_no = ? "
			+ " where payment_order_no in ( select distinct payment_order_no from cb_payment_invoice_dtl_temp "
			+ "   where payment_voucher_no = ? and actual_voucher_no = ? "
			+ "     and NOT null_or_empty(payment_order_no) )";

	/* =====================================================================================
	 * Level 1 approver routing
	 *
	 * The maker routes each draft to one approver via the Approval Type dropdown. Level 1
	 * visibility is that person PLUS the oversight approvers - the cbp_approval_config
	 * level 1 users who are not themselves in the dropdown view (Admin). Level 2 is
	 * unchanged and still comes purely from cbp_approval_config.
	 * ===================================================================================== */

	/** Populates the Approval Type dropdown. Edit the view to change who appears. */
	public static final String GET_CBP_LEVEL1_APPROVER_LIST =
			"select user_id as id, display_name as text, user_name as userName, approval_type as approvalType "
			+ " from view_cbp_level1_approver order by approval_type";

	/**
	 * Level 1 approvers who see every draft regardless of routing. Deliberately expressed
	 * as "configured at level 1 but not in the dropdown", so adding someone to the dropdown
	 * automatically moves them from oversight to routed without a second change.
	 */
	public static final String GET_CBP_LEVEL1_OVERSIGHT_APPROVERS = "select cfg.user_id from cbp_approval_config cfg "
			+ " where cfg.approval_level = 1 and cfg.is_active = 'Y' "
			+ "   and (cfg.payment_type is null or cfg.payment_type = ?) "
			+ "   and cfg.user_id not in (select user_id from view_cbp_level1_approver)";

	/** Guard: may this user act at level 1 on this particular draft? */
	public static final String COUNT_CBP_LEVEL1_ROUTED = "select count(*) from cashbank_pay_hdr_temp "
			+ " where VOUCHER_NO = ? and level1_approver = ? and COALESCE(is_deleted,'N') = 'N'";

	/**
	 * A POR raised from a Cash / Bank Payment draft is approved by the payment's own final
	 * approval, not in Payment Information. Applied at promotion, attributing it to the
	 * level 2 approver who authorised the payment.
	 */
	/*
	 * Pinned to this posting by actual_voucher_no, for the same reason as the statement
	 * above - and here the stakes are higher than a wrong reference. Matching on the draft
	 * number alone reached the payment orders of every earlier payment that had reused the
	 * number, and would have approved any of them still sitting unapproved. "approved_by is
	 * null" limited that to orders nobody had actioned yet, but an order deliberately left
	 * pending, or orphaned when its draft was deleted, was exactly the kind this would have
	 * signed off in someone else's name.
	 */
	public static final String AUTO_APPROVE_POR_FOR_DRAFT = "update payment_order "
			+ " set approved_by = ?, approved_dt = now(), modified_by = ?, modified_dt = now() "
			+ " where payment_order_no in ( select distinct payment_order_no from cb_payment_invoice_dtl_temp "
			+ "   where payment_voucher_no = ? and actual_voucher_no = ? "
			+ "     and NOT null_or_empty(payment_order_no) ) "
			+ "   and approved_by is null";

	/**
	 * Clears the pending level 1 notifications for a draft before new ones are raised.
	 *
	 * Without this, changing the Approval Type on a re-save leaves the previous approver
	 * holding a notification for a draft that is no longer routed to them - and which they
	 * can no longer see in the draft list, so it could never be cleared.
	 *
	 * Only unread ones go: a notification the user has already opened is history.
	 */
	public static final String DELETE_CBP_PENDING_L1_NOTIFICATIONS = "delete from cbp_notification "
			+ " where draft_no = ? and is_read = 'N' and message like '%First Level Approval Pending%'";

	/** Mail address of the routed level 1 approver (cbp_level1_mail_config, mail_role 'TO'). */
	public static final String GET_CBP_L1_MAIL_TO = "select email_id from cbp_level1_mail_config "
			+ " where mail_role = 'TO' and user_id = ? and is_active = 'Y'";

	/** Display name of an account head, for the approval mail. */
	public static final String GET_CBP_ACCT_HEAD_NAME = "select acct_head_name from account_head_master "
			+ " where acct_head_code = ?";

	/** The creator's own address, from Employee Master. */
	public static final String GET_CBP_MAKER_MAIL = "select email_id from employee_master "
			+ " where emp_id = ? and email_id is not null and trim(email_id) <> ''";

	/** Common CC on every level 1 mail - the Finance Lead (mail_role 'CC', user_id null). */
	public static final String GET_CBP_L1_MAIL_CC = "select email_id from cbp_level1_mail_config "
			+ " where mail_role = 'CC' and is_active = 'Y'";
}
