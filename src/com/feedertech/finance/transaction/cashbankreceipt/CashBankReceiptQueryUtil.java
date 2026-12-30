package com.feedertech.finance.transaction.cashbankreceipt;

public class CashBankReceiptQueryUtil {

	public static final String bankAccountDub = "select Acct_Head_Code id,Acct_Head_Code||'-'||Acct_Head_Name as text from ACCOUNT_HEAD_MASTER  where SUBGROUP_ACCT_CODE=? "
			+ " UNION select Acct_Head_Code id,Acct_Head_Name as text from ACCOUNT_HEAD_MASTER  where Acct_Head_Code='10090004' ";

	public static final String cashAccountDub = "select Acct_Head_Code id,Acct_Head_Code||'-'||Acct_Head_Name as text from ACCOUNT_HEAD_MASTER  where SUBGROUP_ACCT_CODE=? ";

	public static final String onSelectAc = "select acct_currency acctCurrency,currency_default exchangeRate,"
			+ " CURRENCY_CONVER_FROM,CURRENCY_CONVER_TO,Currency_fraction" + " from ACCOUNT_HEAD_MASTER,currency_master where"
			+ " currency_code=acct_currency and acct_Head_code=?";

	public static final String GET_CURR_EXG_FROM_ACCOUNT_CODE = "select coalesce(acct_currency,'') as acctCurrency,currency_default as exchangeRate,"
			+ " CURRENCY_CONVER_FROM as fromCurrency,CURRENCY_CONVER_TO toCurrency,Currency_fraction currencyFraction " + " from ACCOUNT_HEAD_MASTER,currency_master where currency_code=acct_currency and acct_Head_code=?";

	public static final String sGetLocation = "select country as location from company_master where company_code =?";

	/** Currency of a cash/bank account, used to check the header TC of receipts and payments. */
	public static final String GET_ACCOUNT_CURRENCY = "select trim(acct_currency) from account_head_master where acct_head_code = ? limit 1";

	public static final String SAVE_CASHBANK_RECEIPT_HDR = "insert into CASHBANK_RECEIPT_HDR (VOUCHER_NO,voucher_new,"
			+ " VOUCHER_DT,Receipt_TYPE,BANK_ACCT,EXCHANGE_RATE,narration," + "created_by,created_dt,CHEQUE_NO,TC_AMOUNT,BC_AMOUNT,"
			+ "received_from,CHEQUE_DT,COMPANY_CODE,SUB_ACCOUNT_CODE,IS_AGENCY,CURRENCY,REF_NO,trade_flag,local_amt_aed,bank_type) " + " values(?,?,to_date(?,'dd-mm-yy'),?,?,?,?,?,"
			+ "now(),?,?,?,?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?,?,?)";
	
	public static final String SAVE_AGENCY_CASHBANK_RECEIPT_HDR = "insert into CASHBANK_RECEIPT_HDR (VOUCHER_NO,voucher_new,"
			+ " VOUCHER_DT,Receipt_TYPE,BANK_ACCT,EXCHANGE_RATE,narration," + "created_by,created_dt,CHEQUE_NO,TC_AMOUNT,BC_AMOUNT,"
			+ "received_from,CHEQUE_DT,COMPANY_CODE,SUB_ACCOUNT_CODE,IS_AGENCY,CURRENCY,REF_NO,local_amt_aed) " + " values(?,?,to_date(?,'dd-mm-yy'),?,?,?,?,?,"
			+ "now(),?,?,?,?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?)";
	
	public static final String SAVE_AGENCY_CASHBANK_RECEIPT_HDR_SIAR = "insert into CASHBANK_RECEIPT_HDR (VOUCHER_NO,voucher_new,"
			+ " VOUCHER_DT,Receipt_TYPE,BANK_ACCT,EXCHANGE_RATE,narration," + "created_by,created_dt,CHEQUE_NO,TC_AMOUNT,BC_AMOUNT,"
			+ "received_from,CHEQUE_DT,COMPANY_CODE,SUB_ACCOUNT_CODE,IS_AGENCY,CURRENCY,REF_NO,trade_flag) " + " values(?,?,to_date(?,'dd-mm-yy'),?,?,?,?,?,"
			+ "now(),?,?,?,?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?)";

	public static final String SAVE_CASHBANK_RECEIPT_DTL = " insert into CASHBANK_RECEIPT_DTL(VOUCHER_NO,ACCT_HEAD,SHORT_DTL,CHEQUE_NO,CHEQUE_DT,CURRENCY,CONVERSION_RATE,TC_AMOUNT,BC_AMOUNT, "
			+ " DEPT_CODE,VESSEL_ID,VOYAGE_NO,SECTOR_ID,SUB_GROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION,CUSTOMER,SUPPLIER, "
			+ " DESIGNATION,COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,jvtype,local_amt_aed) "
			+ " values(?,?,?,?,to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	
	
	public static final String SAVE_OVER_DUE_HDR = "insert into overduefreight_hdr(VOUCHER_NO,voucher_new,"
			+ " VOUCHER_DT,Receipt_TYPE,BANK_ACCT,EXCHANGE_RATE,narration," + "created_by,created_dt,CHEQUE_NO,TC_AMOUNT,BC_AMOUNT,"
			+ "received_from,CHEQUE_DT,COMPANY_CODE,SUB_ACCOUNT_CODE,IS_AGENCY,CURRENCY,REF_NO) " + " values(?,?,to_date(?,'dd-mm-yy'),?,?,?,?,?,"
			+ "now(),?,?,?,?,to_date(?,'dd-mm-yy'),?,?,?,?,?)";

	public static final String SAVE_OVER_DUE_DTL = " insert into overduefreight_dtl(VOUCHER_NO,ACCT_HEAD,SHORT_DTL,CHEQUE_NO,CHEQUE_DT,CURRENCY,CONVERSION_RATE,TC_AMOUNT,BC_AMOUNT, "
			+ " DEPT_CODE,VESSEL_ID,VOYAGE_NO,SECTOR_ID,SUB_GROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION,CUSTOMER,SUPPLIER, "
			+ " DESIGNATION,COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,jvtype) "
			+ " values(?,?,?,?,to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	

	public static final String bankAccount_Dropdown = "select Acct_Head_Code id,Acct_Head_Code||'-'||Acct_Head_Name as text from ACCOUNT_HEAD_MASTER  where SUBGROUP_ACCT_CODE='1003' and comp_code=?  and acct_head_status='Y' "
			+ " UNION select Acct_Head_Code id,Acct_Head_Name as text from ACCOUNT_HEAD_MASTER  where Acct_Head_Code='10090004'";

	public static final String cashAccount_Dropdown = "select Acct_Head_Code id,Acct_Head_Code||'-'||Acct_Head_Name as text from ACCOUNT_HEAD_MASTER  where SUBGROUP_ACCT_CODE='1002' and comp_code=? and acct_head_status='Y'   "
			+ " UNION select Acct_Head_Code id,Acct_Head_Name as text from ACCOUNT_HEAD_MASTER  where Acct_Head_Code='10090004'";

	
	/*TEMP*/
	public static final String pendingPaymentPopUpSIN = "select invoice_no,curr,rate,amttotal,total,balance,balance_usd from"
			+ " vpending_invoices_link_tab where acct_head_code=? " + "order by invoice_dt";

	public static final String subGroupB = "select sub_group_acct_code,sub_group_acct_name " + "from SUB_GROUP_ACCT_MASTER ";

	public static final String GET_CASHBANK_RCPT_HDR_LIST = "select * from vw_cashbank_receipt_list_2017(?)";

	public static final String GET_CASHBANK_RCPT_ALL_LIST = "select * from vw_cashbank_receipt_list(?) ";

	public static final String GET_CASHBANK_RCPT_SEARCH_LIST ="select * from vw_cashbank_receipt_search_list(?,?)";

	/* reversedBy (the reversal voucher that reversed a row) is populated Java-side from
	 * this small lookup, so we don't depend on the list functions' output column names. */
	public static final String GET_REVERSED_BY_MAP = "select voucher_no, actual_voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no is not null";

	
	
	public static final String GET_CASHBANK_RCPT_AGENCY_LIST_ONLY_SEARCH = ""
			+ "with a as( "
			+ "			select c.VOUCHER_NO "
			+ "			voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, c.created_by, "
			+ "			to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "			(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "			c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "			ur.is_view urIsView from CASHBANK_RECEIPT_HDR c, Vendor_master vm, VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "			where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y' "
			+ "			and form_code = ? and ( c.created_by= ? or c.sub_account_code in (select acct_head_code  from vendor_agent_mapping where emp_id =?) or c.VOUCHER_NO like 'SIAR%') AND user_id = ? and c.VOUCHER_NO=? "
			+ "			order by c.CREATED_DT desc "
			+ "			) "
			+ "			,b as ( "
			+ "			select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from cashbank_receipt_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			) "
			+ "			select a.*,payerName from a left join b on a.id= b.VOUCHER_NO";
	
	
	public static final String GET_ODF_LIST_ONLY_SEARCH = ""
			+ "with a as( "
			+ "			select c.VOUCHER_NO "
			+ "			voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, c.created_by, "
			+ "			to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "			(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "			c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "			ur.is_view urIsView from overduefreight_hdr c, Vendor_master vm, VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "			where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y'"
			+ "			and form_code = ? and ( c.created_by= ? or c.sub_account_code in (select acct_head_code  from vendor_agent_mapping where emp_id =?)) AND user_id = ? and c.VOUCHER_NO=? "
			+ "			order by c.CREATED_DT desc "
			+ "			) "
			+ "			,b as ( "
			+ "			select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from overduefreight_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			) "
			+ "			select a.*,payerName from a left join b on a.id= b.VOUCHER_NO";
	
	
	public static final String GET_CASHBANK_RCPT_AGENCY_LIST_ONLY_CURRENT_YEAR = ""
			+ "with a as( "
			+ "			select c.VOUCHER_NO "
			+ "			voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, c.created_by, "
			+ "			to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "			(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "			c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "			ur.is_view urIsView, c.CREATED_DT from CASHBANK_RECEIPT_HDR c, Vendor_master vm, VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "			where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y' and  date_part('year', c.VOUCHER_DT) = date_part('year', CURRENT_DATE) "
			+ "			and form_code = ? and ( c.created_by= ? or c.sub_account_code in (select acct_head_code  from vendor_agent_mapping where emp_id =?) or c.VOUCHER_NO like 'SIAR%') AND user_id = ? "
			+ "			order by c.CREATED_DT desc "
			+ "			) "
			+ "			,b as ( "
			+ "			select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from cashbank_receipt_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			) "
			+ "			select a.*,payerName from a left join b on a.id= b.VOUCHER_NO order by a.CREATED_DT desc,a.id desc";
	
	
	public static final String GET_OVER_DUE_ONLY_CURRENT_YEAR = ""
			+ "with a as( "
			+ "			select c.VOUCHER_NO "
			+ "			voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, c.created_by, "
			+ "			to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "			(select voucher_no from overduefreight_hdr where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "			c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "			ur.is_view urIsView from overduefreight_hdr c, Vendor_master vm, VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "			where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y' and  date_part('year', c.VOUCHER_DT) = date_part('year', CURRENT_DATE) "
			+ "			and form_code = ? and ( c.created_by= ? or c.sub_account_code in (select acct_head_code  from vendor_agent_mapping where emp_id =?)) AND user_id = ? "
			+ "			order by c.CREATED_DT desc "
			+ "			) "
			+ "			,b as ( "
			+ "			select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from overduefreight_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			) "
			+ "			select a.*,payerName from a left join b on a.id= b.VOUCHER_NO";
	
	public static final String GET_CASHBANK_RCPT_AGENCY_LIST_ONLY = ""
			+ "with a as( "
			+ "			select c.VOUCHER_NO "
			+ "			voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, c.created_by, "
			+ "			to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "			(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "			c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "			ur.is_view urIsView from CASHBANK_RECEIPT_HDR c, Vendor_master vm, VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "			where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y'  "
			+ "			and form_code = ? and ( c.created_by= ? or c.sub_account_code in (select acct_head_code  from vendor_agent_mapping where emp_id =?)  or c.VOUCHER_NO like 'SIAR%' ) AND user_id = ? "
			+ "			order by c.CREATED_DT desc "
			+ "			) "
			+ "			,b as ( "
			+ "			select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from cashbank_receipt_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			) "
			+ "			select a.*,payerName from a left join b on a.id= b.VOUCHER_NO";
	
	/*public static final String GET_CASHBANK_RCPT_AGENCY_LIST_ONLY = "  select * from (select c.VOUCHER_NO "
			+ "voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, c.created_by,"
		+"to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName, "
		+"(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
		+"c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
		+"ur.is_view urIsView from CASHBANK_RECEIPT_HDR c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur "
		+"where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y' "
	  + "   and form_code = ? and ( c.created_by= ?  or "
	   + "   c.sub_account_code in (select acct_head_code  from vendor_agent_mapping where emp_id =?))"
          +   "   AND user_id = ?  "
	+"  order by c.CREATED_DT desc) as t1";*/
	
	
	public static final String GET_CASHBANK_RCPT_AGENCY_LIST_ONLY_MALAYSIA_SEARCH = ""
			+ "with a as( "
			+ "			 select c.VOUCHER_NO "
			+ "			voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, c.created_by, "
			+ "			to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "			(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "			c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "			ur.is_view urIsView from CASHBANK_RECEIPT_HDR c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "			where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y' "
			+ "			  and form_code = ? and 	  ur.user_id=?  and c.VOUCHER_NO=? "
			+ "			  and c.sub_account_code in (select distinct acct_head_code from vendor_agent_mapping where emp_id in (select emp_id from employee_master where company_code='C0029') limit 1) "
			+ "			 order by c.CREATED_DT desc "
			+ "			 ) "
			+ "			 ,b as ( "
			+ "			 select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from cashbank_receipt_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			 where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			 ) "
			+ "			 select a.*,payerName from a left join b on a.id= b.VOUCHER_NO";
	
	
	public static final String GET_ODF_LIST_ONLY_MALAYSIA_SEARCH=""
			+ "with a as( "
			+ "			 select c.VOUCHER_NO "
			+ "			voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, c.created_by, "
			+ "			to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "			(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "			c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "			ur.is_view urIsView from overduefreight_hdr c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "			where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y' "
			+ "			  and form_code = ? and 	  ur.user_id=?  and c.VOUCHER_NO=? "
			+ "			  and c.sub_account_code in (select distinct acct_head_code from vendor_agent_mapping where emp_id in (select emp_id from employee_master where company_code='C0029') limit 1) "
			+ "			 order by c.CREATED_DT desc "
			+ "			 ) "
			+ "			 ,b as ( "
			+ "			 select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from overduefreight_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			 where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			 ) "
			+ "			 select a.*,payerName from a left join b on a.id= b.VOUCHER_NO";
	
	public static final String GET_CASHBANK_RCPT_AGENCY_LIST_ONLY_MALAYSIA_CURRENT_YEAR = ""
			+ "with a as( "
			+ "			 select c.VOUCHER_NO "
			+ "			voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, c.created_by, "
			+ "			to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "			(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "			c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "			ur.is_view urIsView, c.CREATED_DT from CASHBANK_RECEIPT_HDR c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "			where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y' "
			+ "			  and form_code = ? and 	  ur.user_id=? and  date_part('year', c.VOUCHER_DT) = date_part('year', CURRENT_DATE) and "
			+ "			  c.sub_account_code in (select distinct acct_head_code from vendor_agent_mapping where emp_id in (select emp_id from employee_master where company_code='C0029') limit 1) "
			+ "			 order by c.CREATED_DT desc "
			+ "			 ) "
			+ "			 ,b as ( "
			+ "			 select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from cashbank_receipt_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			 where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			 ) "
			+ "			 select a.*,payerName from a left join b on a.id= b.VOUCHER_NO order by a.CREATED_DT desc,a.id desc";
	
	public static final String GET_OVER_DUE_LIST_ONLY_MALAYSIA_CURRENT_YEAR = ""
			+ "with a as( "
			+ "			 select c.VOUCHER_NO "
			+ "			voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, c.created_by, "
			+ "			to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "			(select voucher_no from overduefreight_hdr where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "			c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "			ur.is_view urIsView from overduefreight_hdr c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "			where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y' "
			+ "			  and form_code = ? and 	  ur.user_id=? and  date_part('year', c.VOUCHER_DT) = date_part('year', CURRENT_DATE) and "
			+ "			  c.sub_account_code in (select distinct acct_head_code from vendor_agent_mapping where emp_id in (select emp_id from employee_master where company_code='C0029') limit 1) "
			+ "			 order by c.CREATED_DT desc "
			+ "			 ) "
			+ "			 ,b as ( "
			+ "			 select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from overduefreight_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			 where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			 ) "
			+ "			 select a.*,payerName from a left join b on a.id= b.VOUCHER_NO";
	
	
	public static final String GET_CASHBANK_RCPT_AGENCY_LIST_ONLY_MALAYSIA = ""
			+ "with a as( "
			+ "			 select c.VOUCHER_NO "
			+ "			voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, c.created_by, "
			+ "			to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "			(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "			c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "			ur.is_view urIsView from CASHBANK_RECEIPT_HDR c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "			where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y' "
			+ "			  and form_code = ? and 	  ur.user_id=?  and "
			+ "			  c.sub_account_code in (select distinct acct_head_code from vendor_agent_mapping where emp_id in (select emp_id from employee_master where company_code='C0029') limit 1) "
			+ "			 order by c.CREATED_DT desc "
			+ "			 ) "
			+ "			 ,b as ( "
			+ "			 select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from cashbank_receipt_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			 where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			 ) "
			+ "			 select a.*,payerName from a left join b on a.id= b.VOUCHER_NO";
	
	/*public static final String GET_CASHBANK_RCPT_AGENCY_LIST_ONLY_MALAYSIA = "  select * from (select c.VOUCHER_NO "
			+ "voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, c.created_by,"
		+"to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName, "
		+"(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
		+"c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
		+"ur.is_view urIsView from CASHBANK_RECEIPT_HDR c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur "
		+"where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y' "
	  + "   and form_code = ? and 	  ur.user_id=? and "
	   + "   c.sub_account_code in (select distinct acct_head_code from vendor_agent_mapping where emp_id in (select emp_id from employee_master where company_code='C0029') limit 1)"
	+"  order by c.CREATED_DT desc ) as t1";*/
	
	/*public static final String GET_CASHBANK_RCPT_AGENCY_LIST = "select * from (select c.VOUCHER_NO voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, "
			+ "to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName, "
			+ "(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "ur.is_view urIsView from CASHBANK_RECEIPT_HDR c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y' "
			+ "and form_code = ? and user_id = ? order by c.CREATED_DT desc) as t1 ";*/
	
	
	public static final String GET_CASHBANK_RCPT_AGENCY_LIST_CURRENT_YEAR = ""
			+ "with a as(select c.VOUCHER_NO voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, "
			+ "						to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "						(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "						c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "						ur.is_view urIsView, c.CREATED_DT from CASHBANK_RECEIPT_HDR c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "						where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y'  and  date_part('year', c.VOUCHER_DT) = date_part('year', CURRENT_DATE) "
			+ "						and form_code = ? and user_id = ? order by c.CREATED_DT desc) "
			+ "			,b as ( "
			+ "			select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from cashbank_receipt_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			) "
			+ "			select a.*,payerName from a left join b on a.id= b.VOUCHER_NO order by a.CREATED_DT desc,a.id desc";
	
	public static final String GET_OVERDUE_LIST_CURRENT_YEAR = ""
			+ "with a as(select c.VOUCHER_NO voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, "
			+ "						to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "						(select voucher_no from overduefreight_hdr where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "						c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "						ur.is_view urIsView from overduefreight_hdr c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "						where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y'  and  date_part('year', c.VOUCHER_DT) = date_part('year', CURRENT_DATE) "
			+ "						and form_code = ? and user_id = ? order by c.CREATED_DT desc) "
			+ "			,b as ( "
			+ "			select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from overduefreight_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			) "
			+ "			select a.*,payerName from a left join b on a.id= b.VOUCHER_NO ";

	
	
	public static final String GET_CASHBANK_RCPT_AGENCY_LIST = " with a as(select c.VOUCHER_NO voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, " + 
			"			to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, " + 
			"			(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , " + 
			"			c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, " + 
			"			ur.is_view urIsView from CASHBANK_RECEIPT_HDR c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur " + 
			"			where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y' " + 
			"			and form_code = ? and user_id = ? order by c.CREATED_DT desc) "
			+ ",b as ( "
			+ "select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from cashbank_receipt_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ ") "
			+ "select a.*,payerName from a left join b on a.id= b.VOUCHER_NO ";
	
	public static final String GET_CASHBANK_RCPT_AGENCY_LIST_SERACH = ""
			+ "with a as(select c.VOUCHER_NO voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, "
			+ "						to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "						(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "						c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "						ur.is_view urIsView from CASHBANK_RECEIPT_HDR c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "						where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y'  "
			+ "						and form_code = ? and user_id = ?  and  c.VOUCHER_NO = ? order by c.CREATED_DT desc) "
			+ "			,b as ( "
			+ "			select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from cashbank_receipt_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			) "
			+ "			select a.*,payerName from a left join b on a.id= b.VOUCHER_NO" ;
	
	public static final String GET_ODF_LIST_SERACH = ""
			+ "with a as(select c.VOUCHER_NO voucherNo,c.VOUCHER_NO as id,c.VOUCHER_NO as text, "
			+ "						to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, vm.vendor_name accountName,narration as narration,bc_amount as bcAmountHdr,tc_amount as tcAmountHdr, "
			+ "						(select voucher_no from CASHBANK_RECEIPT_HDR where actual_voucher_no = c.VOUCHER_NO  limit 1 ) as reversedFor , "
			+ "						c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint, "
			+ "						ur.is_view urIsView from overduefreight_hdr c, Vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "						where vm.acct_head_code=c.sub_account_code and c.company_code = ur.company_code and c.is_agency ='Y'  "
			+ "						and form_code = ? and user_id = ?  and  c.VOUCHER_NO = ? order by c.CREATED_DT desc) "
			+ "			,b as ( "
			+ "			select b.VOUCHER_NO ,string_agg(distinct pm.payer_name,' , ') payerName from overduefreight_dtl b left join payer_master pm on pm.acct_head_code = b.sub_account_code "
			+ "			where  b.VOUCHER_NO in ( select VOUCHER_NO from a ) group by b.VOUCHER_NO "
			+ "			) "
			+ "			select a.*,payerName from a left join b on a.id= b.VOUCHER_NO" ;


	public static final String DELETE_CASHBANK_RCPT_DTL = "DELETE FROM CASHBANK_RECEIPT_DTL WHERE VOUCHER_NO=?";
	public static final String DELETE_CASHBANK_RCPT_HDR = "DELETE FROM CASHBANK_RECEIPT_HDR  WHERE VOUCHER_NO=?";
	
	//draft
	public static final String GET_RECEIPT_VOUCHER_HDR = "select VOUCHER_NO as cbReceiptNo,to_char(VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate,voucher_new as voucherNew, "
			+ "RECEIPT_TYPE as paymentMode, BANK_ACCT as accountName,EXCHANGE_RATE as exchangeRate,CHEQUE_NO as chequeNO,  "
			+ "to_char(CHEQUE_DT,'dd/mm/yyyy') as chequeDate,TC_AMOUNT as tcAmountHdr,BC_AMOUNT as bcAmountHdr,NARRATION as narration, "
			+ "cbr.COMPANY_CODE as companyCode, comp.location compLocationName, RECEIVED_FROM as receivedFrom,JV_NO as jvNo,REF_NO as refNo,cbr.CURRENCY as currency,cbr.SUB_ACCOUNT_CODE as subAccountCode,cbr.IS_AGENCY as isAgent,cbr.trade_flag as tradeflag,local_amt_aed as localAmount,bank_type as bankMode   "
			+ "from cashbank_receipt_hdr cbr " + "LEFT JOIN COMPANY_MASTER comp on comp.company_code = cbr.company_code " + "where VOUCHER_NO= ?";
	
	public static final String GET_ODF_VOUCHER_HDR = "select VOUCHER_NO as cbReceiptNo,to_char(VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate,voucher_new as voucherNew, "
			+ "RECEIPT_TYPE as paymentMode, BANK_ACCT as accountName,EXCHANGE_RATE as exchangeRate,CHEQUE_NO as chequeNO,  "
			+ "to_char(CHEQUE_DT,'dd/mm/yyyy') as chequeDate,TC_AMOUNT as tcAmountHdr,BC_AMOUNT as bcAmountHdr,NARRATION as narration, "
			+ "cbr.COMPANY_CODE as companyCode, comp.location compLocationName, RECEIVED_FROM as receivedFrom,JV_NO as jvNo,REF_NO as refNo,cbr.CURRENCY as currency,cbr.SUB_ACCOUNT_CODE as subAccountCode,cbr.IS_AGENCY as isAgent  "
			+ "from overduefreight_hdr cbr " + "LEFT JOIN COMPANY_MASTER comp on comp.company_code = cbr.company_code " + "where VOUCHER_NO= ?";
	
	public static final String GET_RECEIPT_VOUCHER_DTL = " SELECT ACCT_HEAD as acctName,SHORT_DTL as shortDetail,CURRENCY as currency,CONVERSION_RATE as exgRate,TC_AMOUNT as tcamount, "
			+ " BC_AMOUNT as bcamount,DEPT_CODE as departmentCode,VESSEL_ID as vesselCode,VOYAGE_NO as voyageCode,SECTOR_ID as sectorCode, "
			+ " SUB_GROUP_CODE as subgroupcode,SL_NO as siNo,SUB_ACCOUNT_CODE as subAccountCode,EMPLOYEE,PORT as employeeCode,AGENT as agentCode, "
			+ " LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode,local_amt_aed as localAmount, "
			+ " COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO ,PORT_SEQUENCE as portSequence "
			+ " FROM cashbank_receipt_dtl WHERE VOUCHER_NO = ? and is_allocated is false order by SL_NO ASC ";
	
	public static final String GET_ODF_VOUCHER_DTL = " SELECT ACCT_HEAD as acctName,SHORT_DTL as shortDetail,CURRENCY as currency,CONVERSION_RATE as exgRate,TC_AMOUNT as tcamount, "
			+ " BC_AMOUNT as bcamount,DEPT_CODE as departmentCode,VESSEL_ID as vesselCode,VOYAGE_NO as voyageCode,SECTOR_ID as sectorCode, "
			+ " SUB_GROUP_CODE as subgroupcode,SL_NO as siNo,SUB_ACCOUNT_CODE as subAccountCode,EMPLOYEE,PORT as employeeCode,AGENT as agentCode, "
			+ " LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode, "
			+ " COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO ,PORT_SEQUENCE as portSequence "
			+ " FROM overduefreight_dtl WHERE VOUCHER_NO = ? and is_allocated is false order by SL_NO ASC ";
	
	public static final String UPDATE_CBRECEIPT_HDR = " UPDATE CASHBANK_RECEIPT_HDR SET VOUCHER_DT =to_date(? ,'dd-mm-yyyy'),RECEIPT_TYPE =?,BANK_ACCT=?,EXCHANGE_RATE=?, "
			+ " CHEQUE_NO =?,CHEQUE_DT=to_date(? ,'dd-mm-yyyy'),TC_AMOUNT=?,BC_AMOUNT=?,NARRATION=?,COMPANY_CODE=?,RECEIVED_FROM=?, "
			+ " MODIFIED_BY=?,MODIFIED_DT=now() where VOUCHER_NO =?";
	
	public static final String GET_COMPANY_LIST_WITH_USER = "select company_code companyCode, company_name companyName, location compLocationName from company_master where company_code in ('C0001')  "
			+ " order by company_code ";

	public static final String GET_CUSTOMER_LIST = "select MLO_CODE as id,MLO_NAME as text from MLO_MASTER WHERE ROWNUM<100";

	public static final String GET_ADVANCE_RECEIPT_LIST = " select CBD.VOUCHER_NO as id,CBD.VOUCHER_NO as text from CASHBANK_RECEIPT_DTL CBD "
			+ " LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBD.VOUCHER_NO "
			+ " where ACCT_HEAD in('20020002','20020006','20040001') and (CBH.REVERSE_BR ='N' or CBH.REVERSE_BR IS NULL)";

	public static final String GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER = " select CBD.VOUCHER_NO as id,CBD.VOUCHER_NO as text from CASHBANK_RECEIPT_DTL CBD "
			+ " LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBD.VOUCHER_NO " + " where ACCT_HEAD in('20020002','20020006','20040001') and CBD.SUB_ACCOUNT_CODE=?";

	public static final String GET_ADVANCE_RECEIPT_LIST_WITH_COMPANY = " select CBD.VOUCHER_NO as id,CBD.VOUCHER_NO as text from CASHBANK_RECEIPT_DTL CBD "
			+ " LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBD.VOUCHER_NO "
			+ " where ACCT_HEAD in('20020002','20020006','20040001') and (CBH.REVERSE_BR ='N' or CBH.REVERSE_BR IS NULL) AND CBD.COMPANY=? group by CBD.VOUCHER_NO";

	public static final String GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY_OLD = " select CBD.VOUCHER_NO as id,CBD.VOUCHER_NO as text from CASHBANK_RECEIPT_DTL CBD "
			+ " LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBD.VOUCHER_NO " + " where ACCT_HEAD in('20020002','20020006','20040001') and CBD.SUB_ACCOUNT_CODE=? AND CBD.COMPANY=? group by CBD.VOUCHER_NO";
	public static final String GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY = "select * from vw_adv_receipt_allocation(?,?)";
	
	public static final String GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY_PROFORMA = "select * from vw_adv_receipt_allocation_proforma(?,?)";

	public static final String GET_ADVANCE_RECEIPT_LIST_WITH_COMPANY_AGENT = " select CBD.VOUCHER_NO as id,CBD.VOUCHER_NO as text from CASHBANK_RECEIPT_DTL CBD "
			+ " LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBD.VOUCHER_NO "
			+ " where ACCT_HEAD in('20020002','20020006','20040001') and (CBH.REVERSE_BR ='N' or CBH.REVERSE_BR IS NULL) AND CBD.COMPANY=? AND CBH.CREATED_BY=? group by CBD.VOUCHER_NO";

	public static final String GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY_AGENT = " select CBD.VOUCHER_NO as id,CBD.VOUCHER_NO as text from CASHBANK_RECEIPT_DTL CBD "
			+ " LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBD.VOUCHER_NO " + " where ACCT_HEAD in('20020002','20020006','20040001') and CBD.SUB_ACCOUNT_CODE=? AND CBD.COMPANY=? AND CBH.CREATED_BY=? group by CBD.VOUCHER_NO";
	
	public static final String GET_ADVANCE_AMOUNT = " WITH X as (select Coalesce(SUM(BC_AMOUNT),0) as ADVANCE_AMT from CASHBANK_RECEIPT_DTL where ACCT_HEAD='20020002' and VOUCHER_NO= ?) , Y as (select COALESCE(SUM(RCD_AMT_USD),0) as PAID_AMT from CB_RECEIPT_INVOICE_DTL  WHERE RECEIPT_VOUCHER_NO=? ) select Coalesce(X.ADVANCE_AMT,0) - Coalesce(Y.PAID_AMT,0) as AMOUNT from X,Y ";

	
	public static final String GET_TEMP_ADV_AMOUNT = "select * from vw_rec_adv_amount(?,?,?) ";
	
	public static final String GET_TEMP_ADV_AMOUNT_PROFORMA = "select * from vw_rec_adv_amount_proforma(?,?,?) ";

	/*select currency,TC_AMOUNT,AMOUNT,accountCode from ("
			+"select currency,coalesce(SUM(TC_AMOUNT),0) TC_AMOUNT,Coalesce(SUM(BC_AMOUNT),0) as AMOUNT,ACCT_HEAD accountCode "
			+"			from CASHBANK_RECEIPT_DTL where ACCT_HEAD in( '20020002','20020006') "
			+"			and VOUCHER_NO= ? AND SUB_ACCOUNT_CODE=? AND COMPANY=? group by currency,accountCode order by ACCT_HEAD desc"
			+") as temp where TC_AMOUNT > 0.5 or AMOUNT > 0.5
*/
	public static final String GET_CUSTOMER_FROM_RECEIPT = "Select RECEIVED_FROM from CASHBANK_RECEIPT_HDR where VOUCHER_NO=?";

	public static final String GET_PENDING_INVOICE_LIST = "WITH I as ( select * from( "
			+ "select INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,TC_AMOUNT as tcAmount,MLO,GI_COMPANY_CODE COMPANY, "
			+ "currency,exchange_rate from GENERALINVOICE_HDR union "
			+ "select SIH.INVOICE_NO, SIH.INVOICE_DT, SIH.TOTAL,SIH.AMTTOTAL,SIH.AGENT as MLO,SI_COMPANY_CODE, "
			+ "currency,exchange_rate from SINGLEINVOICE_HDR SIH  union "
			+ "select CREDITNOTE_NO as INVOICE_NO, CREDITNOTE_DATE as INVOICE_DT, - BC_AMOUNT,-TC_AMOUNT,CREDITNOTE_ACCOUNT_HEAD as MLO, "
			+ "COMPANY_CODE as COMPANY,creditnote_currency,creditnote_exchange_rate from CREDITNOTE_HDR  union "
			+ "select DEBITNOTE_NO as INVOICE_NO, DEBITNOTE_DATE as INVOICE_DT,  BC_AMOUNT,TC_AMOUNT,DEBITNOTE_ACCOUNT_HEAD as MLO, "
			+ "COMPANY_CODE as COMPANY,debitnote_currency,debitnote_exchange_rate from DEBITNOTE_HDR  union "
			+ "select TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,TC_AMOUNT,NEW_PAYER_CODE, "
			+ "COMPANY_CODE as COMPANY,currency,exchange_rate from TRANSACTIONS_IN_OLD UNION "
			+ "select PH.INVOICE_NO, PH.INVOICE_DT, PH.TOTAL,PH.AMTTOTAL,PH.PAYER as MLO, "
			+ "PHC_COMPANY_CODE,currency,exchange_rate from PHC_INVOICE_HDR PH ) temp WHERE INVOICE_NO NOT IN (select INVOICE_NO from TEMP_INVOICE_SOA) "
			+ "AND MLO = ?),R as( SELECT INVOICE,ACCT_HEAD, SUM(RCD_AMT_USD) RCDAMD ,sum(RCD_AMT_LOCAL) RCDLOC FROM "
			+ "( select INVOICE,D.ACCT_HEAD, VOUCHER_DT, RCD_AMT_USD,RCD_AMT_LOCAL from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN CASHBANK_RECEIPT_HDR H   ON H.VOUCHER_NO  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO not like 'CON%'  and RECEIPT_VOUCHER_NO not like 'SET%' AND "
			+ "D.RECEIPT_VOUCHER_NO  NOT BETWEEN 'SIBR1600001'  AND 'SIBR1600557' union all "
			+ "select INVOICE,D.ACCT_HEAD, contra_dt, RCD_AMT_USD,RCD_AMT_LOCAL from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN contra_entry H   ON H.contra_no  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO like 'CON%' union all select INVOICE,D.ACCT_HEAD, setoff_dt, "
			+ "RCD_AMT_USD,RCD_AMT_LOCAL from CB_RECEIPT_INVOICE_DTL D LEFT OUTER JOIN setoff H "
			+ "ON H.setoff_no  = D.RECEIPT_VOUCHER_NO where RECEIPT_VOUCHER_NO like 'SET%' ) "
			+ "T where  ACCT_HEAD = ?  GROUP BY INVOICE,ACCT_HEAD ), "
			+ "K as (select INVOICE, Sum(RCD_AMT_USD) RCDAMD,sum(RCD_AMT_LOCAL) RCDLOC from CB_RECEIPT_INVOICE_DTL CBI "
			+ "left join CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBI.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO between 'SIBR1600001'  AND 'SIBR1600700' group by INVOICE), "
			+ "Pending as (select INVOICE_NO, INVOICE_DT, INVAMT, COALESCE(RCDAMD,0) RCDAMD , "
			+ "INVAMT - COALESCE(RCDAMD,0) Balance,MLO,COMPANY,tcamount - COALESCE(RCDLOC,0) tcamount,currency,exchange_rate  from I "
			+ "left outer join R on I.INVOICE_NO = R.INVOICE   where INVAMT != COALESCE(RCDAMD,0)) "
			+ "select INVOICE_NO as INVOICENO, round(INVAMT::numeric,2) invoiceAmount, round(RCDAMD::numeric,2) RECEIVEDAMOUNT, round(Balance::numeric,2) BALANCEAMOUNT, "
			+ "round(Balance::numeric,2) as paidBCAmount,round(tcamount::numeric,2) as paidTCAmount,MLO as CustomerCode, COMPANY as company, "
			+ "currency as currencyCode,exchange_rate as exchangeRate from Pending LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE=MLO "
			+ "LEFT JOIN COUNTRY_MASTER CM ON CM.COUNTRY_ID = PM.PAYER_COUNTRY_ID WHERE COMPANY=? "
			+ "AND INVOICE_NO NOT IN (select INVOICE_NO from TEMP_INVOICE_SOA) "
			+ "AND INVOICE_NO NOT IN (SELECT INVOICE_NO FROM I LEFT JOIN K ON K.INVOICE=I.INVOICE_NO WHERE  K.RCDAMD = I.INVAMT) ORDER BY INVOICE_NO ASC";

	public static final String GET_PENDING_INVOICE_LIST_CONTRA = "SELECT invoiceno, invoiceamount,  null acct_head, customercode, company, currencycode, exchangerate, paidbcamount, paidtcamount, balanceamount, balanceamount, blno,localamount as localAmount,receivedamount as receivedAmount FROM vw_pending_inv_receipts(?,?,?) ";
	
	public static final String GET_PENDING_INVOICE_LIST_FOR_SETOFF = "SELECT invoiceno, invoiceamount, invoice_dt as voucher_dt, null acct_head, customercode, company, currencycode, exchangerate, paidbcamount, paidtcamount, balanceamount, balanceamount, blno FROM vw_pending_inv_receipts(?,?,?) " 
			+ " UNION " 
			+ " SELECT voucher_no as invoiceno, voucher_amount as invoiceamount, voucher_dt, acct_head, sub_account_code, company, currency, conversion_rate, bc_amount, rcd_amt_usd, bc_balance, tc_balance, null as blno FROM vw_pending_inv_receipts_freight_rev_adv(?,?,?) order by voucher_dt asc, invoiceno asc ";
	
	public static final String GET_PENDING_INVOICE_LIST_CONTRA_DIS = "select  voucher_no invoiceno,bc_amount as invoiceamount,tc_balance as paidtcamount,bc_balance as paidbcamount,sub_account_code as customercode,company,currency as currencycode,conversion_rate as exchangerate from vw_pending_inv_receipts_disputed_rev(?,?)";

	public static final String GET_PENDING_INVOICE_LIST_CONTRA_FRE = "select  voucher_no invoiceno,bc_amount as invoiceamount,tc_balance as paidtcamount,bc_balance as paidbcamount,sub_account_code as customercode,company,currency as currencycode,conversion_rate as exchangerate from vw_pending_inv_receipts_freight_rec_adv(?,?)";

	
	public static final String GET_PENDING_INVOICE_LIST_CONTRA_OTHER_THAN_DUBAI = "select * from vw_pending_inv_receipts_nondxb(?,?)";

	
	public static final String GET_PENDING_INVOICE_LIST1 = "select * from vw_pending_inv_allocation(?,?)";

	
	public static final String GET_PENDING_PROFORMA_INVOICE_LIST = "select * from vw_pending_proforma_inv_receipts(?,?)";

	
	public static final String ALLOCATE_INVOICE_LIST_ADV_ALLOCATION= "INSERT INTO CB_RECEIPT_INVOICE_DTL (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,acct_head_code,alloted_by,alloted_dt,jvref)values(?,?,?,?,?,?,0.0,?,?,now(),?)";

	public static final String ALLOCATE_INVOICE_LIST_ADV_ALLOCATION1= "INSERT INTO CB_RECEIPT_INVOICE_DTL (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,acct_head_code,alloted_by,alloted_dt,jvref)values(?,?,?,?,?,?,0.0,?,?,to_date(?,'dd/mm/yyyy'),?)";

	public static final String ALLOCATE_INVOICE_LIST_PROFOMA_ALLOCATION= "INSERT INTO CB_RECEIPT_INVOICE_DTL_PROFORMA (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,acct_head_code,alloted_by,alloted_dt,jvref)values(?,?,?,?,?,?,0.0,?,?,now(),?)";

	public static final String ALLOCATE_INVOICE_LIST = "INSERT INTO CB_RECEIPT_INVOICE_DTL (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,acct_head_code,alloted_by,alloted_dt,rcd_amt_aed)values(?,?,?,?,?,?,0.0,?,?,now(),?)";
	
	public static final String ALLOCATE_INVOICE_LIST_DISPUTED = "INSERT INTO cb_receipt_invoice_dtl_disputed_rev (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,acct_head_code,alloted_by,alloted_dt)values(?,?,?,?,?,?,0.0,?,?,now())";

	public static final String ALLOCATE_INVOICE_LIST_FREIGHT = "INSERT INTO cb_receipt_invoice_dtl_freight_rec_adv (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,acct_head_code,alloted_by,alloted_dt)values(?,?,?,?,?,?,0.0,?,?,now())";

	public static final String ALLOCATE_INVOICE_LIST2 = "INSERT INTO CB_RECEIPT_INVOICE_DTL (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,acct_head_code,alloted_by,alloted_dt)values(?,?,?,?,?,?,0.0,?,?,to_date(?,'dd/mm/yyyy')) ";
	
	public static final String ALLOCATE_INVOICE_LIST_PROFOMA_ALLOCATION_LIST = "INSERT INTO CB_RECEIPT_INVOICE_DTL_PROFORMA (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,acct_head_code,alloted_by,alloted_dt)values(?,?,?,?,?,?,0.0,?,?,now())";

//	public static final String ALLOCATE_INVOICE_LIST = "INSERT INTO CB_RECEIPT_INVOICE_DTL (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,acct_head_code)values(?,?,?,?,?,?,0.0,?)";
	
	public static final String ALLOCATE_INVOICE_LIST_DRAFT = "INSERT INTO CB_RECEIPT_INVOICE_DTL_TEMP (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,acct_head_code,rcd_amt_aed)values(?,?,?,?,?,?,0.0,?)";

	public static final String ALLOCATE_INVOICE_LIST1 = "INSERT INTO CB_RECEIPT_INVOICE_DTL (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,sl_no)values(?,?,?,?,?,?,0.0,?)";
	
	public static final String ALLOCATE_INVOICE_LIST_TEMP = "INSERT INTO cb_receipt_invoice_dtl_temp (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE)values(?,?,?,?,?,?,0.0)";

	public static final String GET_RECEIPT_STATUS = "select COALESCE(REVERSE_BR,'N') as ReverseBr from CASHBANK_RECEIPT_HDR WHERE VOUCHER_NO =?";

	public static final String get_br_date = "select to_char(voucher_dt,'dd/mm/yyyy') as invoicedate from CASHBANK_RECEIPT_HDR WHERE VOUCHER_NO =?";
	
	public static final String GET_RECEIPT_STATUS1 = "select COALESCE(REVERSE_BR,'N') as ReverseBr from overduefreight_hdr WHERE VOUCHER_NO =?";
	
	public static final String get_overdue_date = "select to_char(voucher_dt,'dd/mm/yyyy') as invoicedate from overduefreight_hdr WHERE VOUCHER_NO =?";


	public static final String UPDATE_CBRECEIPT_HDR_STATUS = " UPDATE CASHBANK_RECEIPT_HDR SET REVERSE_BR ='Y' WHERE VOUCHER_NO =? ";
	
	public static final String UPDATE_ODF_HDR_STATUS = " UPDATE overduefreight_dtl SET REVERSE_BR ='Y' WHERE VOUCHER_NO =? ";


	public static final String REVERSE_GENERAL_LEDGER_RECORDS = " INSERT INTO GENERAL_LEDGER(LEDGER_DT,ACCOUNT_HEAD,PARTICULARS,DEBIT,CREDIT,BALANCE,FINANCIAL_YEAR, "
			+ " SUB_GROUP_CODE,CURRENCY_CODE,CONVERSION_RATE,LOCAL_DEBIT,LOCAL_CREDIT,SL_NO,COMPANY_CODE,SUB_ACCOUNT_CODE) "
			+ " select LEDGER_DT,ACCOUNT_HEAD,PARTICULARS,CREDIT,DEBIT,BALANCE,FINANCIAL_YEAR,SUB_GROUP_CODE, "
			+ " CURRENCY_CODE,CONVERSION_RATE,LOCAL_CREDIT,LOCAL_DEBIT,SL_NO,COMPANY_CODE,SUB_ACCOUNT_CODE from GENERAL_LEDGER "
			+ " WHERE PARTICULARS= ? ";

	public static final String DELETE_GENERAL_LEDGER = "Delete from GENERAL_LEDGER where PARTICULARS = ?";

	public static final String DELETE_CASHBANK_RCPT_INV_DTL = "Delete from CB_RECEIPT_INVOICE_DTL where RECEIPT_VOUCHER_NO =?";
	
	public static String countcheckproforma = "select count(*) from cb_receipt_invoice_dtl_proforma where RECEIPT_VOUCHER_NO=?";

	public static final String DELETE_CASHBANK_RCPT_PROFORMA = "Delete from cb_receipt_invoice_dtl_proforma where RECEIPT_VOUCHER_NO =?";

	public static final String JV_CASHBANK_RCPT_INV_DTL="select distinct jvref from  cb_receipt_invoice_dtl where receipt_voucher_no=? and not null_or_empty(jvref)";

	public static final String GET_RECEIPT_VOUCHER_VIEW_HDR = ""
			+ "select cbr.VOUCHER_NO as voucherNo,cbr.voucher_new as voucherNew,to_char(cbr.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, "
			+ "			cbr.RECEIPT_TYPE as paymentMode,cbr.BANK_ACCT as accountId,cbr.BANK_ACCT||'-'||Ahm.Acct_Head_Name as accountName,EM.EMP_NAME as createdBy , "
			+ "			ahm.acct_currency as acctCurrency,cbr.EXCHANGE_RATE as exchangeRate,cbr.CHEQUE_NO as chequeNO, "
			+ "			to_char(cbr.CHEQUE_DT,'dd/mm/yyyy') as chequeDate,cbr.TC_AMOUNT as tcAmountHdr,cbr.BC_AMOUNT as bcAmountHdr,cbr.NARRATION as narration, "
			+ "			cbr.COMPANY_CODE as companyCode, cbr.COMPANY_CODE||'-'||comp.company_name as companyName, comp.location compLocationName, comp.address as companyAddress, "
			+ "			 Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, EM.EMAIL_ID as companyEmail, comp.currency as companyCurrency,comp.DISPLAY_NAME as displayName,comp.DISPLAY_ADDRESS as displayAddress,cbr.RECEIVED_FROM as receivedFrom,cbr.JV_NO as jvNo, "
			+ "			 cbr.REF_NO refNo,(select distinct string_agg(jvref, ', ') from  cb_receipt_invoice_dtl where receipt_voucher_no =cbr.VOUCHER_NO and not null_or_empty(jvref)) as allotedJv,cbr.trade_flag as tradeflag,coalesce(to_char(chm.created_dt,'dd/mm/yyyy'),to_char(cbr.created_dt,'dd/mm/yyyy')) as createdt,to_char(cbr.created_dt,'dd/mm/yyyy') as posteddate,cbr.local_amt_aed as localAmount,cbr.bank_type as bankMode "
			+ "			  from CASHBANK_RECEIPT_HDR cbr "
			+ "                          left join CASHBANK_RECEIPT_HDR_temp chm on chm.narration=cbr.narration and chm.bank_acct=cbr.bank_acct "
			+ "			  LEFT JOIN COMPANY_MASTER comp on comp.company_code = cbr.company_code "
			+ "			LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = Cbr.Bank_Acct  LEFT JOIN EMPLOYEE_MASTER EM ON EM.EMP_ID=cbr.CREATED_BY "
			+ "			 where cbr.VOUCHER_NO=?";

	public static final String GET_AGENT_RECEIPT_VIEW_HDR = "select VOUCHER_NO as voucherNo,to_char(VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, "
			+ "RECEIPT_TYPE as paymentMode, BANK_ACCT as accountId, Ahm.Acct_Head_Name as accountName,EM.EMP_NAME as createdBy , "
			+ "cbr.currency as acctCurrency,EXCHANGE_RATE as exchangeRate,CHEQUE_NO as chequeNO,  VM.ACCT_HEAD_CODE||'-'||VM.vendor_name as subAccountName, "
			+ "to_char(CHEQUE_DT,'dd/mm/yyyy') as chequeDate,TC_AMOUNT as tcAmountHdr,BC_AMOUNT as bcAmountHdr,NARRATION as narration, "
			+ "cbr.COMPANY_CODE as companyCode, cbr.COMPANY_CODE||'-'||comp.Company_name as companyName, comp.location compLocationName, comp.address as companyAddress, "
			+ " Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, EM.EMAIL_ID as companyEmail, comp.currency as companyCurrency,comp.DISPLAY_NAME as displayName,comp.DISPLAY_ADDRESS as displayAddress,RECEIVED_FROM as receivedFrom,JV_NO as jvNo,trade_flag as tradeflag,to_char(cbr.created_dt,'dd/mm/yyyy') as createdt,to_char(cbr.created_dt,'dd/mm/yyyy') as posteddate,cbr.local_amt_aed as localAmount "
			+ "from CASHBANK_RECEIPT_HDR cbr   LEFT JOIN COMPANY_MASTER comp on comp.company_code = cbr.company_code "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = Cbr.Bank_Acct "
			+ "LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE = CBR.SUB_ACCOUNT_CODE "
			+ "LEFT JOIN EMPLOYEE_MASTER EM ON EM.EMP_ID=cbr.CREATED_BY where VOUCHER_NO=?";
	
	public static final String GET_OVER_DUE_VIEW_HDR = ""
			+ "select VOUCHER_NO as voucherNo,to_char(VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, "
			+ "			RECEIPT_TYPE as paymentMode, BANK_ACCT as accountId, Ahm.Acct_Head_Name as accountName,EM.EMP_NAME as createdBy , "
			+ "			cbr.currency as acctCurrency,EXCHANGE_RATE as exchangeRate,CHEQUE_NO as chequeNO,  VM.ACCT_HEAD_CODE||'-'||VM.vendor_name as subAccountName, "
			+ "			to_char(CHEQUE_DT,'dd/mm/yyyy') as chequeDate,TC_AMOUNT as tcAmountHdr,BC_AMOUNT as bcAmountHdr,NARRATION as narration, "
			+ "			cbr.COMPANY_CODE as companyCode, cbr.COMPANY_CODE||'-'||comp.Company_name as companyName, comp.location compLocationName, comp.address as companyAddress, "
			+ "			 Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.Email as companyEmail, comp.currency as companyCurrency,comp.DISPLAY_NAME as displayName,comp.DISPLAY_ADDRESS as displayAddress,RECEIVED_FROM as receivedFrom,JV_NO as jvNo, "
			+ "			 vm.vendor_address as vendoraddress,vm.vendor_address1 as vendoraddress1,vm.vendor_off_tel_num as vendoretel,vm.vendor_fax_num as vendorfax,vm.vendor_telex_num, "
			+ "			 vm.vendor_email as vendoremail "
			+ "			from overduefreight_hdr cbr   LEFT JOIN COMPANY_MASTER comp on comp.company_code = cbr.company_code "
			+ "			LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = Cbr.Bank_Acct "
			+ "			LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE = CBR.SUB_ACCOUNT_CODE "
			+ "			LEFT JOIN EMPLOYEE_MASTER EM ON EM.EMP_ID=cbr.CREATED_BY where VOUCHER_NO=?";
	
	public static final String GET_RECEIPT_VOUCHER_VIEW_DTL = "SELECT ACCT_HEAD as acctHeadCode, ACCT_HEAD||'-'||Ahm.Acct_Head_Name as acctName,SHORT_DTL as shortDetail, "
			+ "crd.CURRENCY as currency,crd.CONVERSION_RATE as exgRate,crd.TC_AMOUNT as tcamount, "
			+ "crd.BC_AMOUNT as bcamount,crd.DEPT_CODE as departmentCode,crd.VESSEL_ID as vesselCode,  COALESCE(vess.VESSEL_NAME,'') as vesselName, "
			+ "VOYAGE_NO as voyageCode,SECTOR_ID as sectorCode, COALESCE(sect.SECTOR_NAME,'') as sectorName, "
			+ "SUB_GROUP_CODE as subgroupcode, Sg.Sub_Group_Acct_Name as subGroupAcctName, SL_NO as siNo, "
			+ "SUB_ACCOUNT_CODE as subAccountCode, SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(SM.NAME,'')as subAccountName, "
			+ "EMPLOYEE,PORT as employeeCode,AGENT as agentCode, crd.LOCATION as countryCode, "
			+ "CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode, "
			+ "crd.COMPANY as companyCode,CM.COMPANY_NAME as companyName,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO ,crd.local_amt_aed as localAmount ,"
			+ "PORT_SEQUENCE as portSequence ,crd.COMPANY||'-'||CM.COMPANY_NAME as companyName FROM CASHBANK_RECEIPT_DTL crd "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = SUB_GROUP_CODE "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = ACCT_HEAD "
			+ "LEFT JOIN  MLO_MASTER mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN  PAYER_MASTER payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE " + "LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE=SUB_ACCOUNT_CODE "
			+ "LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=crd.COMPANY  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = crd.VESSEL_ID "
                       			+ "LEFT JOIN Sector_Master sect on sect.Sector_Code = crd.SECTOR_ID WHERE VOUCHER_NO =? and is_allocated is false order by SL_NO ASC";
	
	public static final String GET_OVER_DUE_VIEW_DTL = "SELECT ACCT_HEAD as acctHeadCode, ACCT_HEAD||'-'||Ahm.Acct_Head_Name as acctName,SHORT_DTL as shortDetail, "
			+ "crd.CURRENCY as currency,crd.CONVERSION_RATE as exgRate,crd.TC_AMOUNT as tcamount, "
			+ "crd.BC_AMOUNT as bcamount,crd.DEPT_CODE as departmentCode,crd.VESSEL_ID as vesselCode,  COALESCE(vess.VESSEL_NAME,'') as vesselName, "
			+ "VOYAGE_NO as voyageCode,SECTOR_ID as sectorCode, COALESCE(sect.SECTOR_NAME,'') as sectorName, "
			+ "SUB_GROUP_CODE as subgroupcode, Sg.Sub_Group_Acct_Name as subGroupAcctName, SL_NO as siNo, "
			+ "SUB_ACCOUNT_CODE as subAccountCode, SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(SM.NAME,'')as subAccountName, "
			+ "EMPLOYEE,PORT as employeeCode,AGENT as agentCode, crd.LOCATION as countryCode, "
			+ "CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode, "
			+ "crd.COMPANY as companyCode,CM.COMPANY_NAME as companyName,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO , "
			+ "PORT_SEQUENCE as portSequence ,crd.COMPANY||'-'||CM.COMPANY_NAME as companyName FROM overduefreight_dtl crd "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = SUB_GROUP_CODE "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = ACCT_HEAD "
			+ "LEFT JOIN  MLO_MASTER mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN  PAYER_MASTER payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE " + "LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE=SUB_ACCOUNT_CODE "
			+ "LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=crd.COMPANY  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = crd.VESSEL_ID "
                       			+ "LEFT JOIN Sector_Master sect on sect.Sector_Code = crd.SECTOR_ID WHERE VOUCHER_NO =? and is_allocated is false order by SL_NO ASC";

	public static final String GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL = " SELECT * FROM get_cashBnK_receipt_invoice_dtl(?);";
	
	
	public static final String GET_ODF_VIEW_INVOICE_DTL = "  select INVOICE as invoiceNo, RCD_AMT_LOCAL as receivedAmount,RCD_AMT_USD as receivedAmountUSD from Cb_Receipt_Invoice_Dtl WHERE RECEIPT_VOUCHER_NO=? and not null_or_empty(invoice)";

	public static final String GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL_TEMP = "  select INVOICE as invoiceNo, RCD_AMT_LOCAL as receivedAmount,RCD_AMT_USD as paidBCAmount, RCD_AMT_LOCAL as paidTCAmount,RCD_AMT_USD as paidAmountUSD from Cb_Receipt_Invoice_Dtl_temp WHERE RECEIPT_VOUCHER_NO=? and not null_or_empty(invoice)";

	public static final String GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL_TEMP_NEW =  "select INVOICE as invoiceNo, RCD_AMT_LOCAL as receivedAmount,RCD_AMT_USD as paidBCAmount, RCD_AMT_LOCAL as paidTCAmount,RCD_AMT_USD as paidAmountUSD from Cb_Receipt_Invoice_Dtl_temp WHERE RECEIPT_VOUCHER_NO=? and acct_head = ?  and not null_or_empty(invoice) and currency=? and acct_head_code=?";
	public static final String GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL_JV_CREATE = "  select INVOICE as invoiceNo, RCD_AMT_LOCAL as receivedAmount,RCD_AMT_USD as paidBCAmount, RCD_AMT_LOCAL as paidTCAmount,RCD_AMT_USD as paidAmountUSD from Cb_Receipt_Invoice_dtl WHERE RECEIPT_VOUCHER_NO=? and not null_or_empty(invoice)";

	
	public static final String GET_RECEIPT_VOUCHER_EDIT_INVOICE_DTL = "  select INVOICE as invoiceNo, RCD_AMT_LOCAL as receivedAmount,RCD_AMT_USD as receivedAmountUSD from Cb_Receipt_Invoice_Dtl WHERE RECEIPT_VOUCHER_NO=? and sl_no=? and not null_or_empty(invoice)";

	public static String UPDATE_JVNO_CASHBANK_HDR = "UPDATE CASHBANK_RECEIPT_HDR SET JV_NO = ? WHERE VOUCHER_NO=?";

	public static String UPDATE_ACTUALNO_CASHBANK_HDR = "UPDATE CASHBANK_RECEIPT_HDR SET ACTUAL_VOUCHER_NO = ? WHERE VOUCHER_NO=?";
	
	public static String UPDATE_ACTUALNO_CASHBANK_HDR_REVERSE = "UPDATE CASHBANK_RECEIPT_HDR SET narration = ? WHERE VOUCHER_NO=?";

	
	public static String UPDATE_JVNO_OVERDUE_HDR = "UPDATE overduefreight_hdr SET JV_NO = ? WHERE VOUCHER_NO=?";

	public static String UPDATE_ACTUALNO_OVERDUE_HDR = "UPDATE overduefreight_hdr SET ACTUAL_VOUCHER_NO = ? WHERE VOUCHER_NO=?";

	public static String GET_RECEIPT_VOUCHER_VIEW_DTL_PRINT1 = " select * from vw_get_brcr_print_dtls(?) ";

	 public static String GET_RECEIPT_VOUCHER_VIEW_DTL_PRINT =  "SELECT ACCT_HEAD as acctHeadCode, Ahm.Acct_Head_Name as acctName,SHORT_DTL as shortDetail, "
	   + "    crd.CURRENCY as currency,crd.CONVERSION_RATE as exgRate,crd.TC_AMOUNT as tcamount, "
	   + "    crd.BC_AMOUNT as bcamount,crd.DEPT_CODE as departmentCode,crd.VESSEL_ID as vesselCode,  COALESCE(vess.VESSEL_NAME,'') as vesselName, "
	   + "    VOYAGE_NO as voyageCode,SECTOR_ID as sectorCode, COALESCE(sect.SECTOR_NAME,'') as sectorName,COALESCE(jvtype.jv_type_name,'') as jvTypeName,crd.jvtype as jvType, "
	   + "    SUB_GROUP_CODE as subgroupcode, Sg.Sub_Group_Acct_Name as subGroupAcctName, SL_NO as siNo, "
	   + "    SUB_ACCOUNT_CODE as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(SM.NAME,'')as subAccountName, "
	   + "    EMPLOYEE,PORT as employeeCode,AGENT as agentCode, crd.LOCATION as countryCode, "
	   + "    CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode, "
	   + "    crd.COMPANY as companyCode,CM.COMPANY_NAME as companyName,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO , "
	   + "    PORT_SEQUENCE as portSequence ,CM.SHORT_NAME as companyName FROM CASHBANK_RECEIPT_DTL crd "
	   + "    LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = SUB_GROUP_CODE "
	   + "    LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = ACCT_HEAD "
	   + "    LEFT JOIN  MLO_MASTER mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
	   + "    LEFT JOIN  PAYER_MASTER payer on payer.acct_head_code = SUB_ACCOUNT_CODE  "
	   + "    LEFT JOIN  jv_type_master jvtype on jvtype.jv_type_code = jvtype  "
	   + "    LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE   LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE=SUB_ACCOUNT_CODE "
	   + "    LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=crd.COMPANY  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = crd.VESSEL_ID "
	   + "    LEFT JOIN Sector_Master sect on sect.Sector_Code = crd.SECTOR_ID WHERE VOUCHER_NO = ? and is_allocated is false "
	   + "    union "
	   + "    SELECT crd.ACCT_HEAD as acctHeadCode, Ahm.Acct_Head_Name as acctName,SHORT_DTL as shortDetail, "
	   + "    crd.CURRENCY as currency,crd.CONVERSION_RATE as exgRate,0-crd.TC_AMOUNT as tcamount, "
	   + "    0-crd.BC_AMOUNT as bcamount,crd.DEPT_CODE as departmentCode,crd.VESSEL_ID as vesselCode,  COALESCE(vess.VESSEL_NAME,'') as vesselName, "
	   + "    VOYAGE_NO as voyageCode,SECTOR_ID as sectorCode, COALESCE(sect.SECTOR_NAME,'') as sectorName, COALESCE(jvtype.jv_type_name,'') as jvTypeName,crd.jvtype as jvType,"
	   + "    SUB_GROUP_CODE as subgroupcode, Sg.Sub_Group_Acct_Name as subGroupAcctName, crd.SL_NO as siNo, "
	   + "    SUB_ACCOUNT_CODE as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(SM.NAME,'')as subAccountName, "
	   + "    EMPLOYEE,PORT as employeeCode,AGENT as agentCode, crd.LOCATION as countryCode, "
	   + "    CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode,  "
	   + "    crd.COMPANY as companyCode,CM.COMPANY_NAME as companyName,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO , "
	   + "    PORT_SEQUENCE as portSequence ,CM.SHORT_NAME as companyName FROM CASHBANK_RECEIPT_DTL crd "
	   + "    LEFT JOIN CB_RECEIPT_INVOICE_DTL cb ON crd.voucher_no = cb.receipt_voucher_no "
	   + "    LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = SUB_GROUP_CODE "
	   + "    LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = crd.ACCT_HEAD "
	   + "    LEFT JOIN  MLO_MASTER mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
	   + "    LEFT JOIN  PAYER_MASTER payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
	   + "    LEFT JOIN  jv_type_master jvtype on jvtype.jv_type_code = jvtype  "

	   + "    LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE   LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE=SUB_ACCOUNT_CODE "
	   + "    LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=crd.COMPANY  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = crd.VESSEL_ID "
	   + "    LEFT JOIN Sector_Master sect on sect.Sector_Code = crd.SECTOR_ID WHERE VOUCHER_NO = ? and "
	   + "    cb.acct_head_code='20020002' and crd.acct_head='20020002' and "
	   + "   invoice_amt !=0 and (rcd_amt_usd != crd.bc_amount or rcd_amt_usd = crd.bc_amount ) and VOUCHER_NO not in ('SIBR1800788','SIBR1800773','SIBR1800762','SIBR1800738','SIBR1800726','SIBR1800725','SIBR1800710','SIBR1800695','SIBR1800693','SIBR1800686','SIBR1800658','SIBR1800644','SIBR1800637','SIBR1800628')"
	   + "    union "
	   + "    select case when rcd_amt_usd < 0 then '70000002' else '70000001' end acct_head, "
	   + " case when crd.acct_head = '70000002' then 'EXCHANGE LOSS' else 'EXCHANGE GAIN' end acctName, "
	   + "    case when crd.acct_head = '70000002' then 'Exchange Loss' else 'Exchange Gain' end shortDetail ,crd.currency as currency, crd.conversion_rate as exgRate,"
	   + "   round(rcd_amt_usd* crd.conversion_rate,2) as tcamount, "
	   + "   rcd_amt_usd as bcamount,crd.dept_code as departmentCode,'' as vesselCode, "
	   + "    '' as vesselName,'' as voyageCode,'' as sectorCode, '' as sectorName,'' as jvTypeName,'' as jvType, "
	   + "    '7000' as subgroupcode, '' as subGroupAcctName, 1 as siNo, "
	   + "    sub_account_code as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(SM.NAME,'') as subAccountName, "
	   + "   employee as EMPLOYEE,'' as employeeCode,'' as agentCode, '' as countryCode, "
	   + "    '' as customerCode,'' as supplierCode,'' as designationCode, "
	   + "    crd.company as companyCode,CM.COMPANY_NAME as companyName,'' as costCenter,'' as quantityGO,'' as quantityFO , "
	   + "    '' as portSequence ,CM.SHORT_NAME as companyName "
	   + "    from CB_RECEIPT_INVOICE_DTL cb "
	   + "  LEFT JOIN  (select distinct voucher_no,acct_head,conversion_rate,currency,dept_code,company,SUB_ACCOUNT_CODE,employee,bc_amount from cashbank_receipt_dtl) crd ON cb.receipt_voucher_no  = crd.voucher_no "
	   + "    LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=crd.COMPANY "
	   + "    LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = cb.ACCT_HEAD "
	   + "    LEFT JOIN  MLO_MASTER mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
	   + "    LEFT JOIN  PAYER_MASTER payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
	   + "    LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE "
	   + "    LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE=SUB_ACCOUNT_CODE "
	   + "    where receipt_voucher_no = ? and  null_or_empty (invoice)  and receipt_voucher_no not in ('SIBR1800788','SIBR1800773','SIBR1800762','SIBR1800738','SIBR1800726','SIBR1800725','SIBR1800710','SIBR1800695','SIBR1800693','SIBR1800686','SIBR1800658','SIBR1800644','SIBR1800637','SIBR1800628')"
	   + "    union "
	   + "    select '10080001', 'TRADE DEBTORS','Allocation of Invoices' || ' / ' || cb.invoice,"
	   + "    crd.currency as currency, crd.conversion_rate as exgRate,round(rcd_amt_usd* crd.conversion_rate,2) as tcamount, "
	   + "    rcd_amt_usd as bcamount,crd.dept_code as departmentCode,'' as vesselCode, "
	   + "    '' as vesselName,'' as voyageCode,'' as sectorCode, '' as sectorName,'' as jvTypeName,'' as jvType, "
	   + "    '1008' as subgroupcode, '' as subGroupAcctName, 1 as siNo, "
	   + "    sub_account_code as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(SM.NAME,'') as subAccountName, "
	   + "   employee as EMPLOYEE,'' as employeeCode,'' as agentCode, '' as countryCode, "
	   + "    '' as customerCode,'' as supplierCode,'' as designationCode, "
	   + "    crd.company as companyCode,CM.COMPANY_NAME as companyName,'' as costCenter,'' as quantityGO,'' as quantityFO , "
	   + "    '' as portSequence ,CM.SHORT_NAME as companyName "
	   + "    from CB_RECEIPT_INVOICE_DTL cb "
	   + "    	       LEFT JOIN  (select distinct voucher_no,acct_head,conversion_rate,currency,dept_code,company,SUB_ACCOUNT_CODE,employee,bc_amount from cashbank_receipt_dtl) crd ON cb.receipt_voucher_no  = crd.voucher_no  "
	   + "    LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=crd.COMPANY "
	   + "    LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = cb.ACCT_HEAD "
	   + "    LEFT JOIN  MLO_MASTER mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
	   + "    LEFT JOIN  PAYER_MASTER payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
	   + "    LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE "
	   + "    LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE=SUB_ACCOUNT_CODE "
	   + "    where receipt_voucher_no = ? and  cb.acct_head_code='20020002' and crd.acct_head='20020002'"
	   + "    and not null_or_empty(invoice) and "
	   + "    (rcd_amt_usd != crd.bc_amount or rcd_amt_usd = crd.bc_amount ) and  receipt_voucher_no not in ('SIBR1800788','SIBR1800773','SIBR1800762','SIBR1800738','SIBR1800726','SIBR1800725','SIBR1800710','SIBR1800695','SIBR1800693','SIBR1800686','SIBR1800658','SIBR1800644','SIBR1800637','SIBR1800628')";
	   
	 
	 
	 public static String GET_OVER_DUE_PRINT_DTL =  ""
			 + "SELECT ACCT_HEAD as acctHeadCode, Ahm.Acct_Head_Name as acctName,SHORT_DTL as shortDetail, "
			 + "			      crd.CURRENCY as currency,crd.CONVERSION_RATE as exgRate,crd.TC_AMOUNT as tcamount, "
			 + "			      crd.BC_AMOUNT as bcamount,crd.DEPT_CODE as departmentCode,crd.VESSEL_ID as vesselCode,  COALESCE(vess.VESSEL_NAME,'') as vesselName, "
			 + "			      VOYAGE_NO as voyageCode,SECTOR_ID as sectorCode, COALESCE(sect.SECTOR_NAME,'') as sectorName,COALESCE(jvtype.jv_type_name,'') as jvTypeName,crd.jvtype as jvType, "
			 + "			      SUB_GROUP_CODE as subgroupcode, Sg.Sub_Group_Acct_Name as subGroupAcctName, SL_NO as siNo, "
			 + "			      SUB_ACCOUNT_CODE as subAccountCode, SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(SM.NAME,'')as subAccountName, "
			 + "			      EMPLOYEE,PORT as employeeCode,AGENT as agentCode, crd.LOCATION as countryCode, "
			 + "			      CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode, "
			 + "			      crd.COMPANY as companyCode,CM.COMPANY_NAME as companyName,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO , "
			 + "			      PORT_SEQUENCE as portSequence ,CM.SHORT_NAME as companyName FROM overduefreight_dtl crd "
			 + "			      LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = SUB_GROUP_CODE "
			 + "			      LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = ACCT_HEAD "
			 + "			      LEFT JOIN  MLO_MASTER mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
			 + "			      LEFT JOIN  PAYER_MASTER payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
			 + "			      LEFT JOIN  jv_type_master jvtype on jvtype.jv_type_code = jvtype "
			 + "			      LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE   LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE=SUB_ACCOUNT_CODE "
			 + "			      LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=crd.COMPANY  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = crd.VESSEL_ID "
			 + "			      LEFT JOIN Sector_Master sect on sect.Sector_Code = crd.SECTOR_ID WHERE VOUCHER_NO = ? and is_allocated is false "
			 + "			      union "
			 + "			      SELECT crd.ACCT_HEAD as acctHeadCode, Ahm.Acct_Head_Name as acctName,SHORT_DTL as shortDetail, "
			 + "			      crd.CURRENCY as currency,crd.CONVERSION_RATE as exgRate,0-crd.TC_AMOUNT as tcamount, "
			 + "			      0-crd.BC_AMOUNT as bcamount,crd.DEPT_CODE as departmentCode,crd.VESSEL_ID as vesselCode,  COALESCE(vess.VESSEL_NAME,'') as vesselName, "
			 + "			      VOYAGE_NO as voyageCode,SECTOR_ID as sectorCode, COALESCE(sect.SECTOR_NAME,'') as sectorName, COALESCE(jvtype.jv_type_name,'') as jvTypeName,crd.jvtype as jvType, "
			 + "			      SUB_GROUP_CODE as subgroupcode, Sg.Sub_Group_Acct_Name as subGroupAcctName, crd.SL_NO as siNo, "
			 + "			      SUB_ACCOUNT_CODE as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(SM.NAME,'')as subAccountName, "
			 + "			      EMPLOYEE,PORT as employeeCode,AGENT as agentCode, crd.LOCATION as countryCode, "
			 + "			      CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode, "
			 + "			      crd.COMPANY as companyCode,CM.COMPANY_NAME as companyName,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO , "
			 + "			      PORT_SEQUENCE as portSequence ,CM.SHORT_NAME as companyName FROM overduefreight_dtl crd "
			 + "			      LEFT JOIN CB_RECEIPT_INVOICE_DTL cb ON crd.voucher_no = cb.receipt_voucher_no "
			 + "			      LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = SUB_GROUP_CODE "
			 + "			      LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = crd.ACCT_HEAD "
			 + "			      LEFT JOIN  MLO_MASTER mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
			 + "			      LEFT JOIN  PAYER_MASTER payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
			 + "			      LEFT JOIN  jv_type_master jvtype on jvtype.jv_type_code = jvtype "
			 + " "
			 + "			      LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE   LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE=SUB_ACCOUNT_CODE "
			 + "			      LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=crd.COMPANY  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = crd.VESSEL_ID "
			 + "			      LEFT JOIN Sector_Master sect on sect.Sector_Code = crd.SECTOR_ID WHERE VOUCHER_NO = ? and "
			 + "			      cb.acct_head_code='20020002' and crd.acct_head='20020002' and "
			 + "			     invoice_amt !=0 and (rcd_amt_usd != crd.bc_amount or rcd_amt_usd = crd.bc_amount ) "
			 + "			      union "
			 + "			      select case when rcd_amt_usd < 0 then '70000002' else '70000001' end acct_head, "
			 + "			   case when crd.acct_head = '70000002' then 'EXCHANGE LOSS' else 'EXCHANGE GAIN' end acctName, "
			 + "			      case when crd.acct_head = '70000002' then 'Exchange Loss' else 'Exchange Gain' end shortDetail ,crd.currency as currency, crd.conversion_rate as exgRate, "
			 + "			     round(rcd_amt_usd* crd.conversion_rate,2) as tcamount, "
			 + "			     rcd_amt_usd as bcamount,crd.dept_code as departmentCode,'' as vesselCode, "
			 + "			      '' as vesselName,'' as voyageCode,'' as sectorCode, '' as sectorName,'' as jvTypeName,'' as jvType, "
			 + "			      '7000' as subgroupcode, '' as subGroupAcctName, 1 as siNo, "
			 + "			      sub_account_code as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(SM.NAME,'') as subAccountName, "
			 + "			     employee as EMPLOYEE,'' as employeeCode,'' as agentCode, '' as countryCode, "
			 + "			      '' as customerCode,'' as supplierCode,'' as designationCode, "
			 + "			      crd.company as companyCode,CM.COMPANY_NAME as companyName,'' as costCenter,'' as quantityGO,'' as quantityFO , "
			 + "			      '' as portSequence ,CM.SHORT_NAME as companyName "
			 + "			      from CB_RECEIPT_INVOICE_DTL cb "
			 + "			    LEFT JOIN  (select distinct voucher_no,acct_head,conversion_rate,currency,dept_code,company,SUB_ACCOUNT_CODE,employee,bc_amount from cashbank_receipt_dtl) crd ON cb.receipt_voucher_no  = crd.voucher_no "
			 + "			      LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=crd.COMPANY "
			 + "			      LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = cb.ACCT_HEAD "
			 + "			      LEFT JOIN  MLO_MASTER mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
			 + "			      LEFT JOIN  PAYER_MASTER payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
			 + "			      LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE "
			 + "			      LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE=SUB_ACCOUNT_CODE "
			 + "			      where receipt_voucher_no = ? and  null_or_empty (invoice) "
			 + "			      union "
			 + "			      select '10080001', 'TRADE DEBTORS','Allocation of Invoices' || ' / ' || cb.invoice, "
			 + "			      crd.currency as currency, crd.conversion_rate as exgRate,round(rcd_amt_usd* crd.conversion_rate,2) as tcamount, "
			 + "			      rcd_amt_usd as bcamount,crd.dept_code as departmentCode,'' as vesselCode, "
			 + "			      '' as vesselName,'' as voyageCode,'' as sectorCode, '' as sectorName,'' as jvTypeName,'' as jvType, "
			 + "			      '1008' as subgroupcode, '' as subGroupAcctName, 1 as siNo, "
			 + "			      sub_account_code as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(SM.NAME,'') as subAccountName, "
			 + "			     employee as EMPLOYEE,'' as employeeCode,'' as agentCode, '' as countryCode, "
			 + "			      '' as customerCode,'' as supplierCode,'' as designationCode, "
			 + "			      crd.company as companyCode,CM.COMPANY_NAME as companyName,'' as costCenter,'' as quantityGO,'' as quantityFO , "
			 + "			      '' as portSequence ,CM.SHORT_NAME as companyName "
			 + "			      from CB_RECEIPT_INVOICE_DTL cb "
			 + "			      	       LEFT JOIN  (select distinct voucher_no,acct_head,conversion_rate,currency,dept_code,company,SUB_ACCOUNT_CODE,employee,bc_amount from cashbank_receipt_dtl) crd ON cb.receipt_voucher_no  = crd.voucher_no "
			 + "			      LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=crd.COMPANY "
			 + "			      LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = cb.ACCT_HEAD "
			 + "			      LEFT JOIN  MLO_MASTER mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
			 + "			      LEFT JOIN  PAYER_MASTER payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
			 + "			      LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE "
			 + "			      LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE=SUB_ACCOUNT_CODE "
			 + "			      where receipt_voucher_no = ? and  cb.acct_head_code='20020002' and crd.acct_head='20020002' "
			 + "			      and not null_or_empty(invoice) and "
			 + "			      (rcd_amt_usd != crd.bc_amount or rcd_amt_usd = crd.bc_amount );";
			   
	   
	public static String GET_REF_NO_BANK_FEEDER = "select replace( 'GBR18' || to_char( COALESCE(max(substr(REF_NO,7,5)):: int,0) +1,'00000'),' ','') from CASHBANK_RECEIPT_HDR where substr(REF_NO,0,6) like 'GBR18%'";

	public static String GET_REF_NO_BANK_OWNERS = "select replace( 'OBR18' || to_char( COALESCE(max(substr(REF_NO,7,5)):: int,0) +1,'00000'),' ','') from CASHBANK_RECEIPT_HDR where substr(REF_NO,0,6) like 'OBR18%'";

	public static String GET_REF_NO_CASH_FEEDER = "select replace( 'GCR18' || to_char( COALESCE(max(substr(REF_NO,7,5)):: int,0) +1,'00000'),' ','') from CASHBANK_RECEIPT_HDR where substr(REF_NO,0,6) like 'GCR18%'";

	public static String GET_REF_NO_CASH_OWNERS = "select replace( 'OCR18' || to_char( COALESCE(max(substr(REF_NO,7,5)):: int,0) +1,'00000'),' ','') from CASHBANK_RECEIPT_HDR where substr(REF_NO,0,6) like 'OCR18%'";

	public static String GET_REF_NO_AGENT_FEEDER = "select replace( 'GAR18' || to_char( COALESCE(max(substr(REF_NO,7,5)):: int,0) +1,'00000'),' ','') from CASHBANK_RECEIPT_HDR where substr(REF_NO,0,6) like 'GAR18%'";

	public static String GET_REF_NO_AGENT_OWNERS = "select replace( 'OAR18' || to_char( COALESCE(max(substr(REF_NO,7,5)):: int,0) +1,'00000'),' ','') from CASHBANK_RECEIPT_HDR where substr(REF_NO,0,6) like 'OAR18%'";
	
	public static String UPDATE_ADVANCE_TO_DETORS = "UPDATE CASHBANK_RECEIPT_DTL SET ACCT_HEAD='10080001',SUB_GROUP_CODE='1008',company=?,SHORT_DTL=? WHERE ACCT_HEAD = ? AND SUB_ACCOUNT_CODE=? AND VOUCHER_NO=? AND company=?";

	/*public static String UPDATE_ADVANCE_TO_DETORS = "UPDATE CASHBANK_RECEIPT_DTL SET ACCT_HEAD='10080001',SUB_GROUP_CODE='1008',company=?,SHORT_DTL=? WHERE ACCT_HEAD='20020002' AND SUB_ACCOUNT_CODE=? AND VOUCHER_NO=? AND company=?";*/
	
	public static String UPDATE_ADVANCE_TO_DETORS_VOY = "UPDATE CASHBANK_RECEIPT_DTL SET ACCT_HEAD='10080001',SUB_GROUP_CODE='1008',company=?,SHORT_DTL=? WHERE ACCT_HEAD='20020002' AND SUB_ACCOUNT_CODE=? AND VOUCHER_NO=? AND company=? AND VOYAGE_NO=? ";

	public static String UPDATE_GENERAL_LEDGER = "UPDATE GENERAL_LEDGER SET ACCOUNT_HEAD='10080001',SUB_GROUP_CODE='1008',company_code=?,NARRATION=? WHERE ACCOUNT_HEAD = ? AND SUB_ACCOUNT_CODE=? AND PARTICULARS=? AND company_code=? ";
	
	public static String UPDATE_GENERAL_LEDGER_VOY = "UPDATE GENERAL_LEDGER SET ACCOUNT_HEAD='10080001',SUB_GROUP_CODE='1008',company_code=?,NARRATION=? WHERE ACCOUNT_HEAD='20020002' AND SUB_ACCOUNT_CODE=? AND PARTICULARS=? AND company_code=? AND VOYAGE_CODE=?";

	public static String UPDATE_ADVANCE_TO_DETORS_WITH_EX_LOSS = "UPDATE CASHBANK_RECEIPT_DTL SET ACCT_HEAD='10080001',SUB_GROUP_CODE='1008',company=?,SHORT_DTL=?,BC_AMOUNT=?,TC_AMOUNT=? WHERE ACCT_HEAD='20020002' AND SUB_ACCOUNT_CODE=? AND VOUCHER_NO=? AND company=?";
	
	public static String UPDATE_ADVANCE_TO_DETORS_WITH_EX_LOSS2 = "UPDATE CASHBANK_RECEIPT_DTL SET ACCT_HEAD='10080001',SUB_GROUP_CODE='1008',company=?,SHORT_DTL=? WHERE ACCT_HEAD='20020002' AND SUB_ACCOUNT_CODE=? AND VOUCHER_NO=? AND company=?";
	
	public static String UPDATE_ADVANCE_TO_DETORS_WITH_EX_LOSS_VOY = "UPDATE CASHBANK_RECEIPT_DTL SET ACCT_HEAD='10080001',SUB_GROUP_CODE='1008',company=?,SHORT_DTL=? WHERE ACCT_HEAD='20020002' AND SUB_ACCOUNT_CODE=? AND VOUCHER_NO=? AND company=? AND VOYAGE_NO=?";

	public static String UPDATE_GENERAL_LEDGER_WITH_EX_LOSS = "UPDATE GENERAL_LEDGER SET ACCOUNT_HEAD='10080001',SUB_GROUP_CODE='1008',company_code=?,NARRATION=?,CREDIT=?,LOCAL_CREDIT=? WHERE ACCOUNT_HEAD='20020002' AND SUB_ACCOUNT_CODE=? AND PARTICULARS=? AND company_code=? ";
	
	public static String UPDATE_GENERAL_LEDGER_WITH_EX_LOSS2 = "UPDATE GENERAL_LEDGER SET ACCOUNT_HEAD='10080001',SUB_GROUP_CODE='1008',company_code=?,NARRATION=? WHERE ACCOUNT_HEAD='20020002' AND SUB_ACCOUNT_CODE=? AND PARTICULARS=? AND company_code=? ";
	
	public static String UPDATE_GENERAL_LEDGER_WITH_EX_LOSS_VOY = "UPDATE GENERAL_LEDGER SET ACCOUNT_HEAD='10080001',SUB_GROUP_CODE='1008',company_code=?,NARRATION=? WHERE ACCOUNT_HEAD='20020002' AND SUB_ACCOUNT_CODE=? AND PARTICULARS=? AND company_code=? AND VOYAGE_CODE=?";
	
	public static String GET_CONTRA_LIST = " with t as (select case when cn.creditnote_no like any(array['%CN%']) then get_company_master(cn.company_code) " 
			+ "		when si.invoice_no like any(array['MIN%','SSI%']) then get_company_master(si_company_code) " 
			+ "		when gi.invoice_no like any(array['MGI%','SIGI%','MAGI%']) then get_company_master(gi_company_code) " 
			+ "		when dn.debitnote_no like  any(array['MDN%','SIDN%']) then get_company_master(dn.company_code) " 
			+ "		when phc.invoice_no like  any(array['PHC%']) then get_company_master(phc.phc_company_code) " 
			+ "		when rcp.voucher_no like  any(array['BR%', 'CR%']) then get_company_master(rcp.company_code) " 
			+ "		end as company,receipt_voucher_no " 
			+ "		from cb_receipt_invoice_dtl cr " 
			+ "		left join creditnote_hdr cn on cn.creditnote_no = cr.invoice " 
			+ "		left join singleinvoice_hdr si on si.invoice_no = cr.invoice " 
			+ "		left join generalinvoice_hdr gi on gi.invoice_no = cr.invoice " 
			+ "		left join debitnote_hdr dn on dn.debitnote_no =cr.invoice " 
			+ "		left join phc_invoice_hdr phc on phc.invoice_no =cr.invoice " 
			+ "		left join cashbank_receipt_hdr rcp on rcp.voucher_no =cr.invoice " 
			+ "		where receipt_voucher_no like  'CON%' " 
			+ "		order by receipt_voucher_no desc) " 
			+ "		,cmp as (select max(company) as company,receipt_voucher_no from t group by receipt_voucher_no ) " 
			+ "		select CONTRA_NO as contraNo,TO_CHAR(CONTRA_DT,'DD-MM-YYYY') as contraDate,CE.PAYER_CODE as payerCode,CE.PAYER_CODE||'-'||PM.PAYER_NAME as payerName,case when null_or_empty(CMP.company)=false then cm.company_code ||'-'||CMP.company else ce.company ||'-'||get_company_master(ce.company) end as company,COALESCE(payer_dispute,0.0) as amount,CE.created_by||'-'||coalesce(GET_EMPNAME(CE.created_by),'') createdby from CONTRA_ENTRY CE " 
			+ "		LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = CE.PAYER_CODE " 
			+ "		LEFT JOIN COMPANY_MASTER cm on cm.company_code = CE.company" 
			+ "		left join cmp on ce.CONTRA_NO = cmp.receipt_voucher_no where date_part('year', CONTRA_DT) = date_part('year', CURRENT_DATE) order by CONTRA_NO desc";
	
	
	public static String GET_CONTRA_ALL_LIST=""
			+ "with t as (select case when cn.creditnote_no like any(array['%CN%']) then get_company_master(cn.company_code) "
			+ "			when si.invoice_no like any(array['MIN%','SSI%']) then get_company_master(si_company_code) "
			+ "			when gi.invoice_no like any(array['MGI%','SIGI%','MAGI%']) then get_company_master(gi_company_code) "
			+ "			when dn.debitnote_no like  any(array['MDN%','SIDN%']) then get_company_master(dn.company_code) "
			+ "			when phc.invoice_no like  any(array['PHC%']) then get_company_master(phc.phc_company_code) "
			+ "			when rcp.voucher_no like  any(array['BR%', 'CR%']) then get_company_master(rcp.company_code) "
			+ "			end as company,receipt_voucher_no "
			+ "			from cb_receipt_invoice_dtl cr "
			+ "			left join creditnote_hdr cn on cn.creditnote_no = cr.invoice "
			+ "			left join singleinvoice_hdr si on si.invoice_no = cr.invoice "
			+ "			left join generalinvoice_hdr gi on gi.invoice_no = cr.invoice "
			+ "			left join debitnote_hdr dn on dn.debitnote_no =cr.invoice "
			+ "			left join phc_invoice_hdr phc on phc.invoice_no =cr.invoice "
			+ "			left join cashbank_receipt_hdr rcp on rcp.voucher_no =cr.invoice "
			+ "			where receipt_voucher_no like  'CON%' "
			+ "			order by receipt_voucher_no desc) "
			+ "			,cmp as (select max(company) as company,receipt_voucher_no from t group by receipt_voucher_no ) "
			+ "			select CONTRA_NO as contraNo,TO_CHAR(CONTRA_DT,'DD-MM-YYYY') as contraDate,CE.PAYER_CODE as payerCode,CE.PAYER_CODE||'-'||PM.PAYER_NAME as payerName,case when null_or_empty(CMP.company)=false then cm.company_code ||'-'||CMP.company else ce.company ||'-'||get_company_master(ce.company) end as company,COALESCE(payer_dispute,0.0) as amount,CE.created_by||'-'||coalesce(GET_EMPNAME(CE.created_by),'') createdby from CONTRA_ENTRY CE "
			+ "			LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = CE.PAYER_CODE "
			+ " 		LEFT JOIN COMPANY_MASTER cm on cm.company_code = CE.company "
			+ "			left join cmp on ce.CONTRA_NO = cmp.receipt_voucher_no  order by CONTRA_NO desc";
	
	public static String GET_CONTRA_SEARCH_LIST = " with t as (select case when cn.creditnote_no like any(array['%CN%']) then get_company_master(cn.company_code)  " + 
			"when si.invoice_no like any(array['MIN%','SSI%']) then get_company_master(si_company_code) " + 
			"when gi.invoice_no like any(array['MGI%','SIGI%','MAGI%']) then get_company_master(gi_company_code)  " + 
			"when dn.debitnote_no like  any(array['MDN%','SIDN%']) then get_company_master(dn.company_code) " + 
			"when phc.invoice_no like  any(array['PHC%']) then get_company_master(phc.phc_company_code) " + 
			"when rcp.voucher_no like  any(array['BR%', 'CR%']) then get_company_master(rcp.company_code)  " + 
			"end as company,receipt_voucher_no " + 
			"from cb_receipt_invoice_dtl cr " + 
			"left join creditnote_hdr cn on cn.creditnote_no = cr.invoice " + 
			"left join singleinvoice_hdr si on si.invoice_no = cr.invoice " + 
			"left join generalinvoice_hdr gi on gi.invoice_no = cr.invoice " + 
			"left join debitnote_hdr dn on dn.debitnote_no =cr.invoice " + 
			"left join phc_invoice_hdr phc on phc.invoice_no =cr.invoice " + 
			"left join cashbank_receipt_hdr rcp on rcp.voucher_no =cr.invoice " + 
			"where receipt_voucher_no like  'CON%'  " + 
			"order by receipt_voucher_no desc) " + 
			",cmp as (select max(company) as company,receipt_voucher_no from t group by receipt_voucher_no ) " + 
			"select CONTRA_NO as contraNo,TO_CHAR(CONTRA_DT,'DD-MM-YYYY') as contraDate,CE.PAYER_CODE as payerCode,CE.PAYER_CODE||'-'||PM.PAYER_NAME as payerName,case when null_or_empty(CMP.company)=false then cm.company_code ||'-'||CMP.company else ce.company ||'-'||get_company_master(ce.company) end as company,COALESCE(payer_dispute,0.0) as amount,CE.created_by||'-'||coalesce(GET_EMPNAME(CE.created_by),'') createdby from CONTRA_ENTRY CE  " + 
			"LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = CE.PAYER_CODE  " + 
			" LEFT JOIN COMPANY_MASTER cm on cm.company_code = CE.company "+
			"left join cmp on ce.CONTRA_NO = cmp.receipt_voucher_no where  CONTRA_NO=? order by CONTRA_NO desc";

	public static String SAVE_CONTRA_ENTRY ="INSERT INTO CONTRA_ENTRY VALUES(?,current_date,?,?)";
	
//	public static String SAVE_CONTRA_ENTRY_CBR_ID_ADDED ="insert into contra_entry(contra_no,contra_dt,payer_code,is_receipt,created_by)values(?,current_date,?,?,?)";

	
	public static String SAVE_CONTRA_ENTRY_ID_ADDED ="INSERT INTO CONTRA_ENTRY VALUES(?,current_date,?,?,?)";

	public static String SAVE_CONTRA_ENTRY_ID_ADDED_NEW ="INSERT INTO CONTRA_ENTRY VALUES(?,current_date,?,?,?,?,?)";

	public static String SAVE_SETOFF_ENTRY ="INSERT INTO SETOFF VALUES(?,TO_DATE(?,'DD/MM/YYYY'),?,?,?,?,?)";
	
	public static String SAVE_SETOFF_ENTRY_ID_ADDED ="INSERT INTO SETOFF VALUES(?,TO_DATE(?,'DD/MM/YYYY'),?,?,?,?,?,?,?)";


	//public static String GET_CONTRA_NO= "select replace( 'CON16' || to_char( COALESCE(max(substr(CONTRA_NO,7,5))::int,0) +1,'00000'),' ','') from CONTRA_ENTRY where substr(CONTRA_NO,0,6) like 'CON16%'";
	
	public static String GET_SETOFF_NO= "select replace( ? || to_char( COALESCE(max(substr(SETOFF_NO,7,5))::int,0) +1,'00000'),' ','') as setoff_no from SETOFF where substr(SETOFF_NO,0,6) like ?";
	public static String GET_CONTRA_NO=  "select replace( ? || to_char( COALESCE(max(substr(CONTRA_NO,7,5))::int,0) +1,'00000'),' ','') as contra_no from CONTRA_ENTRY where substr(CONTRA_NO,0,6) like ?";
	public static String GET_CONTRA="select contra_no as id ,contra_no as text from CONTRA_ENTRY";
	
	public static String GET_SET="select SETOFF_NO as id,SETOFF_NO as text from SETOFF";


	public static String GET_SET_OFF_LIST = ""
			+ "with a as ( "
			+ "			 select particulars,sum(debit) bcAmt  from general_ledger where particulars like 'SET%' and coalesce(debit,0)<>0 group by particulars "
			+ "			 ) "
			+ "			 select SETOFF_NO as setOffNo,TO_CHAR(SETOFF_DT,'DD-MM-YYYY') as setOffDate,SF.PAYER_CODE as payerCode,SF.SUPPLIER_CODE as supplierCode, "
			+ "			 PM.Payer_name as payerName , VM.Vendor_name as supplierName,coalesce(bcAmt,0) as bcAmt,PM1.Payer_name as payerNamefil from SETOFF SF "
			+ "			 left join a on SETOFF_NO=particulars "
			+ "				 LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = SF.PAYER_CODE "
			+ "				 LEFT JOIN PAYER_MASTER PM1 ON PM1.ACCT_HEAD_CODE = SF.payerfil_code "
			+ "			 LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE = SF.SUPPLIER_CODE  WHERE date_part('year', SETOFF_DT) = date_part('year', CURRENT_DATE)  order by SETOFF_NO desc";
	
	public static String GET_SET_OFF_ALL_LIST = ""
			+ "with a as ( "
			+ "			 select particulars,sum(debit) bcAmt  from general_ledger where particulars like 'SET%' and coalesce(debit,0)<>0 group by particulars "
			+ "			 ) "
			+ "			 select SETOFF_NO as setOffNo,TO_CHAR(SETOFF_DT,'DD-MM-YYYY') as setOffDate,SF.PAYER_CODE as payerCode,SF.SUPPLIER_CODE as supplierCode, "
			+ "			 PM.Payer_name as payerName , VM.Vendor_name as supplierName,coalesce(bcAmt,0) as bcAmt from SETOFF SF "
			+ "			 left join a on SETOFF_NO=particulars "
			+ "				 LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = SF.PAYER_CODE "
			+ "			 LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE = SF.SUPPLIER_CODE  order by SETOFF_NO desc";
	
	
	public static String GET_SET_OFF_SEARCH_LIST = ""
			+ "with a as ( "
			+ "			 select particulars,sum(debit) bcAmt  from general_ledger where particulars like 'SET%' and coalesce(debit,0)<>0 group by particulars "
			+ "			 ) "
			+ "			 select SETOFF_NO as setOffNo,TO_CHAR(SETOFF_DT,'DD-MM-YYYY') as setOffDate,SF.PAYER_CODE as payerCode,SF.SUPPLIER_CODE as supplierCode, "
			+ "			 PM.Payer_name as payerName , VM.Vendor_name as supplierName,coalesce(bcAmt,0) as bcAmt from SETOFF SF "
			+ "			 left join a on SETOFF_NO=particulars "
			+ "				 LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = SF.PAYER_CODE "
			+ "			 LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE = SF.SUPPLIER_CODE where SETOFF_NO=? order by SETOFF_NO desc";
			
			/*"select SETOFF_NO as setOffNo,TO_CHAR(SETOFF_DT,'DD-MM-YYYY') as setOffDate,SF.PAYER_CODE as payerCode,SF.SUPPLIER_CODE as supplierCode, "
			+ "PM.Payer_name as payerName , VM.Vendor_name as supplierName from SETOFF SF "
			+ "LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = SF.PAYER_CODE "
			+ "LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE = SF.SUPPLIER_CODE order by SETOFF_NO desc";
			*/

	public static String GET_MAPPED_PAYER_LIST ="select  DISTINCT(ACCT_HEAD_CODE) as id, ACCT_HEAD_CODE||'-'||PAYER_NAME as text from PAYER_MASTER "
			+ "LEFT JOIN PAYER_SUPPLIER_MAPPING ON PAYER_ACCT_CODE = ACCT_HEAD_CODE "
			+ "WHERE ACCT_HEAD_CODE IN ( SELECT PAYER_ACCT_CODE from PAYER_SUPPLIER_MAPPING)";
	
	public static String GET_MAPPED_PAYER_FILTER_LIST ="select  DISTINCT(ACCT_HEAD_CODE) as id, ACCT_HEAD_CODE||'-'||PAYER_NAME as text from PAYER_MASTER "
			+ "LEFT JOIN PAYER_SUPPLIER_MAPPING ON PAYER_ACCT_CODE = ACCT_HEAD_CODE "
			+ "WHERE ACCT_HEAD_CODE IN ( SELECT PAYER_ACCT_CODE from PAYER_SUPPLIER_MAPPING) and ACCT_HEAD_CODE not in (?)";

	public static String GET_MAPPED_SUPPLIER_LIST ="select  DISTINCT(ACCT_HEAD_CODE) as id, ACCT_HEAD_CODE||'-'||VENDOR_NAME as text from VENDOR_MASTER "
			+ "LEFT JOIN PAYER_SUPPLIER_MAPPING ON SUPPLIER_ACCT_CODE = ACCT_HEAD_CODE "
			+ "WHERE ACCT_HEAD_CODE IN ( SELECT SUPPLIER_ACCT_CODE from PAYER_SUPPLIER_MAPPING) AND PAYER_ACCT_CODE=? ";

	public static String GET_CONTRA_DTL_VIEW =" select ACCT_HEAD as payerCode,ACCT_HEAD ||'-'|| PM.PAYER_NAME as payerName,INVOICE as invoiceNo,RCD_AMT_LOCAL tcAmount,RCD_AMT_USD as bcAmount, " 
			+ " INVOICE_AMT as invoiceAmount,to_char(CONTRA_DT,'dd/mm/yyyy') as contraDate,CN.created_by||'-'||coalesce(GET_EMPNAME(CN.created_by),'') createdby,CN.COMPANY||'-'||cm.company_name COMPANY,CN.contra_no as contraNo,COALESCE(rcd_amt_aed,0) as localAmount from CB_RECEIPT_INVOICE_DTL  " 
			+ " LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD  " 
			+ " LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO= CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO  " 
			+ " LEFT JOIN CONTRA_ENTRY CN ON CN.contra_no = RECEIPT_VOUCHER_NO  "
			+ " LEFT JOIN COMPANY_MASTER cm on cm.company_code = CN.company "
			+ "			where RECEIPT_VOUCHER_NO = ? and not null_or_empty(invoice)";
	
	
	public static String GET_CONTRA_DTL_FILTER_VIEW=""
	+ "select ACCT_HEAD as payerCode,ACCT_HEAD ||'-'|| PM.PAYER_NAME as payerName,INVOICE as invoiceNo,RCD_AMT_LOCAL tcAmount,RCD_AMT_USD as bcAmount, "
	+ "			 INVOICE_AMT as invoiceAmount,to_char(setoff_dt,'dd/mm/yyyy') as contraDate,CN.created_by||'-'||coalesce(GET_EMPNAME(CN.created_by),'') createdby from CB_RECEIPT_INVOICE_DTL "
	+ "			 LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD "
	+ "			 LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO= CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO "
	+ "			 JOIN SETOFF CN ON CN.setoff_no = RECEIPT_VOUCHER_NO and CN.payer_code=acct_head "
	+ "						where RECEIPT_VOUCHER_NO = ? and not null_or_empty(invoice)";
	
	public static String GET_CONTRA_DTL_FILTER_VIEW1=""
			+ "select ACCT_HEAD as payerCode,ACCT_HEAD ||'-'|| PM.PAYER_NAME as payerName,INVOICE as invoiceNo,RCD_AMT_LOCAL tcAmount,RCD_AMT_USD as bcAmount, "
			+ "						 INVOICE_AMT as invoiceAmount,to_char(setoff_dt,'dd/mm/yyyy') as contraDate,CN.created_by||'-'||coalesce(GET_EMPNAME(CN.created_by),'') createdby from CB_RECEIPT_INVOICE_DTL "
			+ "						 LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD "
			+ "						 LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO= CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO "
			+ "						 JOIN SETOFF CN ON CN.setoff_no = RECEIPT_VOUCHER_NO and CN.payerfil_code=acct_head "
			+ "									where RECEIPT_VOUCHER_NO = ? and not null_or_empty(invoice) "
			+ "									union "
			+ "										select ACCT_HEAD as payerCode,ACCT_HEAD ||'-'|| PM.PAYER_NAME as payerName,INVOICE as invoiceNo,RCD_AMT_LOCAL tcAmount,RCD_AMT_USD as bcAmount, "
			+ "						 INVOICE_AMT as invoiceAmount,to_char(setoff_dt,'dd/mm/yyyy') as contraDate,CN.created_by||'-'||coalesce(GET_EMPNAME(CN.created_by),'') createdby from cb_receipt_invoice_dtl_disputed_rev "
			+ "						 LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD "
			+ "						 LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO= cb_receipt_invoice_dtl_disputed_rev.RECEIPT_VOUCHER_NO "
			+ "						 JOIN SETOFF CN ON CN.setoff_no = RECEIPT_VOUCHER_NO and CN.payerfil_code=acct_head "
			+ "									where RECEIPT_VOUCHER_NO = ? and not null_or_empty(invoice)"
			+ "                        union "
			+ "										select ACCT_HEAD as payerCode,ACCT_HEAD ||'-'|| PM.PAYER_NAME as payerName,INVOICE as invoiceNo,RCD_AMT_LOCAL tcAmount,RCD_AMT_USD as bcAmount, "
			+ "						 INVOICE_AMT as invoiceAmount,to_char(setoff_dt,'dd/mm/yyyy') as contraDate,CN.created_by||'-'||coalesce(GET_EMPNAME(CN.created_by),'') createdby from cb_receipt_invoice_dtl_freight_rec_adv "
			+ "						 LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD "
			+ "						 LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO= cb_receipt_invoice_dtl_freight_rec_adv.RECEIPT_VOUCHER_NO "
			+ "						 JOIN SETOFF CN ON CN.setoff_no = RECEIPT_VOUCHER_NO and CN.payerfil_code=acct_head "
			+ "									where RECEIPT_VOUCHER_NO = ? and not null_or_empty(invoice)";
	
	public static String GET_CONTRA_DTL_VIEW1 =" select ACCT_HEAD as payerCode,ACCT_HEAD ||'-'|| PM.PAYER_NAME as payerName,INVOICE as invoiceNo,RCD_AMT_LOCAL tcAmount,RCD_AMT_USD as bcAmount,  " 
			+ "	INVOICE_AMT as invoiceAmount,to_char(voucher_dt,'dd/mm/yyyy') as contraDate,CBH.created_by||'-'||coalesce(GET_EMPNAME(CBH.created_by),'') createdby,CBH.COMPANY_code||'-'||cm.company_name COMPANY,ce.contra_no as contraNo,COALESCE(rcd_amt_aed) as localAmount from CB_RECEIPT_INVOICE_DTL   " 
			+ "	LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD   " 
			+ "	LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO= CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO   " 
			+ "	LEFT JOIN COMPANY_MASTER cm on cm.company_code = CBH.company_code " 
			+ " LEFT JOIN CONTRA_ENTRY ce on ce.is_receipt = RECEIPT_VOUCHER_NO "
			+ "	where RECEIPT_VOUCHER_NO = ? and not null_or_empty(invoice)";

	/*
	 * public static String GET_CONTRA_DTL_VIEW
	 * ="with t as (select case when cn.creditnote_no like any(array['%CN%']) then get_company_master(cn.company_code)  "
	 * +
	 * "when si.invoice_no like any(array['MIN%','SSI%']) then get_company_master(si_company_code) "
	 * +
	 * "when gi.invoice_no like any(array['MGI%','SIGI%','MAGI%']) then get_company_master(gi_company_code)  "
	 * +
	 * "when dn.debitnote_no like  any(array['MDN%','SIDN%']) then get_company_master(dn.company_code) "
	 * +
	 * "when phc.invoice_no like  any(array['%PHC%']) then get_company_master(phc.phc_company_code) "
	 * +
	 * "when rcp.voucher_no like  any(array['%BR%', '%CR%']) then get_company_master(rcp.company_code)  "
	 * +
	 * "end as company,receipt_voucher_no,INVOICE as invoiceNo,RCD_AMT_LOCAL tcAmount,RCD_AMT_USD as bcAmount,  "
	 * + "INVOICE_AMT as invoiceAmount " + "from cb_receipt_invoice_dtl cr " +
	 * "left join creditnote_hdr cn on cn.creditnote_no = cr.invoice " +
	 * "left join singleinvoice_hdr si on si.invoice_no = cr.invoice " +
	 * "left join generalinvoice_hdr gi on gi.invoice_no = cr.invoice " +
	 * "left join debitnote_hdr dn on dn.debitnote_no =cr.invoice " +
	 * "left join phc_invoice_hdr phc on phc.invoice_no =cr.invoice " +
	 * "left join cashbank_receipt_hdr rcp on rcp.voucher_no =cr.invoice " +
	 * "where receipt_voucher_no like  'CON%'  and RECEIPT_VOUCHER_NO =? " +
	 * "order by receipt_voucher_no desc) " +
	 * ",cmp as (select max(company) as company,receipt_voucher_no from t group by receipt_voucher_no ) "
	 * +
	 * "select CONTRA_NO as contraNo,TO_CHAR(CONTRA_DT,'DD-MM-YYYY') as contraDate,CE.PAYER_CODE as payerCode,PM.PAYER_NAME as payerName,cmp.company,payer_dispute as amount,t.invoiceNo, t.tcAmount,t.bcAmount,t.invoiceAmount from CONTRA_ENTRY CE  "
	 * + "LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = CE.PAYER_CODE  " +
	 * "left join cmp on ce.CONTRA_NO = cmp.receipt_voucher_no  " +
	 * "left join t on ce.contra_no = t.receipt_voucher_no " +
	 * "where not null_or_empty(t.invoiceNo)  " + "order by CONTRA_NO desc";
	 */

	public static String GET_SETOFF_DTL_VIEW= "select SF.supplier_code as supplierCode,VM.VENDOR_NAME as supplierName,pur_inv_no as invoiceNo,pay_amountusd tcAmount, "
			+ "pay_amount as bcAmount  from payment_order LEFT JOIN SETOFF SF ON SF.setoff_no = payment_order.payment_order_no "
			+ "LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE = SF.supplier_code where payment_order_no = ?";

	public final static String GET_SUPPLIER_LIST = "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE||'-'||vendor_name as text,VENDOR_CURR_CODE as currencyCode,CURRENCY_DEFAULT as exchangeRate from vendor_master,currency_master WHERE VENDOR_CURR_CODE=CURRENCY_CODE and vendor_type like '%A%' order by  vendor_name ";
	
	public final static String GET_SUPPLIER_FOR_AGENT = "select v.ACCT_HEAD_CODE as id,v.ACCT_HEAD_CODE||'-'||v.vendor_name as text,v.VENDOR_CURR_CODE as currencyCode,c.CURRENCY_DEFAULT as exchangeRate "
			+ " from vendor_master v,currency_master c,vendor_agent_mapping va "
			+ " WHERE VENDOR_CURR_CODE=CURRENCY_CODE and vendor_type like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE and va.EMP_ID=? order by  vendor_name ";

	public static final String GET_CUSTOMER_CODE = "select acct_head_code from payer_master where payer_name=?";
	
	
	public static final String AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO ="SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),6,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),6)) as int)+1 as text),4,'0') END AS VOUCHER_NO "
			+ "FROM cashbank_receipt_hdr where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	public static final String AUTOGEN_FOR_SING_MALAYSIA ="SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),9)) as int)+1 as text),5,'0') END AS VOUCHER_NO "
			+ "FROM cashbank_receipt_hdr where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	public static final String AR_AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI = "SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),5,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),5)) as int)+1 as text),4,'0') END AS VOUCHER_NO "
			+ "FROM cashbank_receipt_hdr where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	public static final String AR_AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_SING = "SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),7)) as int)+1 as text),4,'0') END AS VOUCHER_NO "
			+ "FROM cashbank_receipt_hdr where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	public static final String AR_AUTOGEN_FOR_OVER_DUE_CASHBANK_VOUCHER_NO_SING = "SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),7)) as int)+1 as text),4,'0') END AS VOUCHER_NO "
			+ "FROM overduefreight_hdr where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";

	public static final String AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI = "SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),6,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),6)) as int)+1 as text),4,'0') END AS VOUCHER_NO "
			+ "FROM cashbank_receipt_hdr where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	public static final String AUTOGEN_FOR_OD_CASHBANK_VOUCHER_NO_DUBAI = "SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),6,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),6)) as int)+1 as text),4,'0') END AS VOUCHER_NO "
			+ "FROM overduefreight_hdr where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";

	public static final String AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_TEMP ="SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),7)) as int)+1 as text),4,'0') END AS VOUCHER_NO "
			+ "FROM cashbank_receipt_hdr_temp where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
	
	public static final String AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI_TEMP = "SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL THEN ? ELSE rpad(MAX(VOUCHER_NO),5,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),5)) as int)+1 as text),4,'0') END AS VOUCHER_NO "
			+ "FROM cashbank_receipt_hdr_temp where VOUCHER_NO like ? AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";

	
	public static String INSERT_CB_DETAIL = "insert into CASHBANK_RECEIPT_DTL(VOUCHER_NO,ACCT_HEAD,SHORT_DTL,CURRENCY,CONVERSION_RATE,TC_AMOUNT,BC_AMOUNT, "
			+ "SUB_GROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,COMPANY,REF_NO,is_allocated) values(?,?,?,?,?,?,?,?,?,?,?,?,true)";

	public static String GET_ROW_NUM ="select max(SL_NO)+1 as ROW_NUM from CASHBANK_RECEIPT_DTL where voucher_no=?";

	public static String GET_SUB_ACCOUNT_CURRENCY_EXRATE = " SELECT CURRENCY as currency,CONVERSION_RATE as exgRate,SUB_ACCOUNT_CODE as subAccountCode,ref_no as refNo  "
			+ " FROM CASHBANK_RECEIPT_DTL where voucher_no=? and sub_account_code = ? and company=? ";
	
	public static String GET_SUB_ACCOUNT_CURRENCY_EXRATE_NEW = " SELECT CURRENCY as currency,CONVERSION_RATE as exgRate,SUB_ACCOUNT_CODE as subAccountCode,ref_no as refNo,short_dtl as narration,bc_amount as bcAmount,  "
			+ "tc_amount as tcAmount,sub_group_code as subgroupcode,acct_head as accountCode  "
			+ " FROM CASHBANK_RECEIPT_DTL where voucher_no=? and sub_account_code = ? and company=? and acct_head in ('20020002','20040001') ";

	/*public static String GET_BALANCE_AMT_CURRENT_ROW ="select tc_amount tcAmount,bc_amount bcAmount from CASHBANK_RECEIPT_DTL WHERE ACCT_HEAD='20020002'"
			+ " AND SUB_ACCOUNT_CODE=? AND VOUCHER_NO=? AND COMPANY=? ";
*/	
	public static String UPDATE_BALANCE_AMT_CURRENT_ROW ="UPDATE CASHBANK_RECEIPT_DTL SET TC_AMOUNT=?,BC_AMOUNT=? WHERE ACCT_HEAD='20020002'"
			+ " AND SUB_ACCOUNT_CODE=? AND VOUCHER_NO=? AND COMPANY=? ";

	public static String UPDATE_GL_WITH_BALANCE_AMT = " UPDATE GENERAL_LEDGER SET LOCAL_CREDIT=?,CREDIT=? WHERE ACCOUNT_HEAD='20020002' "
			+ "AND SUB_ACCOUNT_CODE=? AND PARTICULARS=? AND COMPANY_CODE=? ";

	public static String GET_JOURNAL_REF_NO ="select ref_no from journalvoucher_hdr  where journal_no=?";

	public static String GET_SETOFF_HDR =""
			+ "select pm.payer_name as payerCode,pm1.payer_name payerNameFil,vm.Vendor_name as supplierCode,payer_dispute as payerDisputedRevenue, "
			+ "			 supplier_dispute as supplierDisputedRevenue,acct_head_name as accountCode from setoff "
			+ "			 left join account_head_master on acct_head_code=account_code "
			+ "			 left join payer_master pm on pm.acct_head_code=setoff.payer_code "
			+ "			 left join payer_master pm1 on pm1.acct_head_code=setoff.payerfil_code "
			+ "			 left join vendor_master vm on vm.acct_head_code=supplier_code where setoff_no=?";

	public static String INSERT_GL = "INSERT INTO general_ledger(ledger_dt, account_head, particulars, debit, credit, balance, "
			+ " financial_year, sub_group_code, currency_code, conversion_rate, local_debit, local_credit, sl_no, "
			+ " company_code, sub_account_code,narration,created_dt,local_amt_debit_aed,local_amt_credit_aed) VALUES(TO_DATE(?,'DD/MM/YYYY'),?,?,?,?,?,(SELECT MAX(FINYEAR_ID) FROM FINYEAR_DEFN),substr(?,1,4),?,?,?,?,?,?,?,?,now(),?,?) ";
	
	public static String DRAFT_VOUCHER = "SELECT CASE WHEN MAX(VOUCHER_NO) IS NULL  THEN 'DCB0001' ELSE rpad(MAX(VOUCHER_NO),3,'DCB')|| lpad(cast(cast((SUBSTRING(MAX(VOUCHER_NO),4)) as int)+1  as text),4,'0') END FROM cashbank_receipt_hdr_temp";
	
	/*TEMP*/
	public static final String SAVE_CASHBANK_RECEIPT__HDR_TEMP = "insert into cashbank_receipt_hdr_temp (VOUCHER_NO,"
			+ " VOUCHER_DT,Receipt_TYPE,BANK_ACCT,EXCHANGE_RATE,narration," + "created_by,created_dt,CHEQUE_NO,TC_AMOUNT,BC_AMOUNT,"
			+ "received_from,CHEQUE_DT,COMPANY_CODE,SUB_ACCOUNT_CODE,IS_AGENCY,CURRENCY,REF_NO, draft_mode,trade_flag,local_amt_aed,bank_type) " + " values(?,to_date(?,'dd-mm-yy'),?,?,?,?,?,"
			+ "now(),?,?,?,?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?,?,?,?)";

	public static final String SAVE_CASHBANK_RECEIPT_DTL_TEMP = " insert into cashbank_receipt_dtl_temp(VOUCHER_NO,ACCT_HEAD,SHORT_DTL,CHEQUE_NO,CHEQUE_DT,CURRENCY,CONVERSION_RATE,TC_AMOUNT,BC_AMOUNT, "
			+ " DEPT_CODE,VESSEL_ID,VOYAGE_NO,SECTOR_ID,SUB_GROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION,CUSTOMER,SUPPLIER, "
			+ " DESIGNATION,COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,local_amt_aed) "
			+ " values(?,?,?,?,to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

//	public static final String GET_CASHBANK_RCPT_HDR_LIST_DRAFT = "select * from (select c.VOUCHER_NO as  draftNo,draft_mode as draftMode ,c.CHEQUE_NO as chequeNO,c.VOUCHER_NO as id,c.VOUCHER_NO as text, to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, ahm.acct_head_name accountName,"
//			+ "c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint,ur.is_view urIsView from CASHBANK_RECEIPT_HDR_TEMP c, ACCOUNT_HEAD_MASTER ahm,VIEW_USER_RIGHTS_FOR_LIST ur	where ahm.acct_head_code=c.BANK_ACCT and c.company_code = ur.company_code and c.is_agency is null and form_code = ? and user_id = ? order by c.CREATED_DT desc)  AS T1";
	
	public static final String GET_CASHBANK_RCPT_HDR_LIST_DRAFT = "with filecount as (select quotation_no,count(*) filecount from quotation_files where quotation_no in(select voucher_no from cashbank_receipt_hdr_temp)group by quotation_no) "
			+ " select * from (select c.VOUCHER_NO as  draftNo,draft_mode as draftMode ,c.CHEQUE_NO as chequeNO,c.VOUCHER_NO as id,c.VOUCHER_NO as text, to_char(c.VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, ahm.acct_head_name accountName,c.approved_by approvedBy,ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint,ur.is_view urIsView, "
			+ " (select count(*) from quotation_files f where f.quotation_no=c.voucher_no) as filecount from cashbank_receipt_hdr_temp c "
			+ " inner join account_head_master ahm on ahm.acct_head_code=c.bank_acct "
			+ " inner join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = c.company_code where c.is_agency is null "
			+ " and form_code = ? and user_id = ? order by c.CREATED_DT desc) as T1 ";

	public static final String INSERT_PENDING_LIST = "insert into cashbank_pending values(?,?,?)";
	
	public static final String EDIT_PENDING_LIST = "select invoice_no invoiceNo from cashbank_pending where voucher_no=? and sl_no=?";
	
	public static final String DELETE_PENDING = "delete from cashbank_pending where voucher_no=?";
	
	//draft
	public static final String DELETE_CASHBANK_RCPT_DTL_TEMP = "DELETE FROM cashbank_receipt_dtl_temp WHERE VOUCHER_NO=?";
	public static final String DELETE_CASHBANK_RCPT_HDR_TEMP = "DELETE FROM cashbank_receipt_hdr_temp  WHERE VOUCHER_NO=?";
	public static final String DELETE_CASHBANK_RCPT_INV_DTL_TEMP = "Delete from cb_receipt_invoice_dtl_temp where RECEIPT_VOUCHER_NO =?";
	
	public static final String GET_RECEIPT_VOUCHER_HDR_TEMP = "select VOUCHER_NO as cbReceiptNo,VOUCHER_NO as draftNo,to_char(VOUCHER_DT,'dd/mm/yyyy') as cbReceiptDate, "
			+ "RECEIPT_TYPE as paymentMode, BANK_ACCT as accountName,EXCHANGE_RATE as exchangeRate,CHEQUE_NO as chequeNO,draft_mode as draftMode,  "
			+ "to_char(CHEQUE_DT,'dd/mm/yyyy') as chequeDate,TC_AMOUNT as tcAmountHdr,BC_AMOUNT as bcAmountHdr,NARRATION as narration, "
			+ "cbr.COMPANY_CODE as companyCode, comp.location compLocationName, RECEIVED_FROM as receivedFrom,JV_NO as jvNo,REF_NO as refNo,cbr.CURRENCY as currency,cbr.SUB_ACCOUNT_CODE as subAccountCode,cbr.IS_AGENCY as isAgent  "
			+ "from cashbank_receipt_hdr_temp cbr " + "LEFT JOIN COMPANY_MASTER comp on comp.company_code = cbr.company_code " + "where VOUCHER_NO= ?";

	public static final String GET_RECEIPT_VOUCHER_DTL_TEMP = " SELECT ACCT_HEAD as acctName,SHORT_DTL as shortDetail,CURRENCY as currency,CONVERSION_RATE as exgRate,TC_AMOUNT as tcamount, "
			+ " BC_AMOUNT as bcamount,DEPT_CODE as departmentCode,VESSEL_ID as vesselCode,VOYAGE_NO as voyageCode,SECTOR_ID as sectorCode, "
			+ " SUB_GROUP_CODE as subgroupcode,SL_NO as siNo,SUB_ACCOUNT_CODE as subAccountCode,EMPLOYEE,PORT as employeeCode,AGENT as agentCode, "
			+ " LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode, "
			+ " COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO ,PORT_SEQUENCE as portSequence "
			+ " FROM cashbank_receipt_dtl_temp WHERE VOUCHER_NO = ? order by SL_NO ASC ";


	public static final String GET_RECEIPT_VOUCHER_DTL_TEMP_NEW = " SELECT ACCT_HEAD as acctName,SHORT_DTL as shortDetail,CURRENCY as currency,CONVERSION_RATE as exgRate,TC_AMOUNT as tcamount, "
			+ " BC_AMOUNT as bcamount,DEPT_CODE as departmentCode,VESSEL_ID as vesselCode,VOYAGE_NO as voyageCode,SECTOR_ID as sectorCode, "
			+ " SUB_GROUP_CODE as subgroupcode,SL_NO as siNo,SUB_ACCOUNT_CODE as subAccountCode,EMPLOYEE,PORT as employeeCode,AGENT as agentCode, "
			+ " LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode, "
			+ " COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO ,PORT_SEQUENCE as portSequence "
			+ " FROM cashbank_receipt_dtl_temp WHERE VOUCHER_NO = ? order by SL_NO ASC ";
	
	public static final String UPDATE_CBRECEIPT_HDR_TEMP = " UPDATE CASHBANK_RECEIPT_HDR_TEMP SET VOUCHER_DT =to_date(? ,'dd-mm-yyyy'),RECEIPT_TYPE =?,BANK_ACCT=?,EXCHANGE_RATE=?, "
			+ " CHEQUE_NO =?,CHEQUE_DT=to_date(? ,'dd-mm-yyyy'),TC_AMOUNT=?,BC_AMOUNT=?,NARRATION=?,COMPANY_CODE=?,RECEIVED_FROM=?, "
			+ " MODIFIED_BY=?,local_amt_aed=?,bank_type=?,MODIFIED_DT=now() where VOUCHER_NO =?";
	
	public static final String CHECK_DUPLICATION_CHECK="select count(*) from overduefreight_hdr where voucher_dt=to_date(?,'dd-mm-yyyy') and cheque_no=? and"+ 
					  " exchange_rate=? and bc_amount =? and narration=? and company_code=?";
	
	public static final String GET_ACCOUNT_INTRA="select account_head,intra_name,company_code||'-'||short_name as short_name from company_master where company_code=?";
	
//	public static final String CLOSING_DATE_OLD = "select count(*) from closing_account where company_code = ? and todate >= to_date(?,'dd/mm/yyyy')";
	public static final String CLOSING_DATE = " select count(*) from closing_account  where company_code = ? and to_date(?,'dd/mm/yyyy') between fromdate and todate ";
	
	public static final String CLOSING_DATE1 ="with a as( "+
			"	select max(todate)::date maxdate,company_code company   from closing_account group by company_code) "+ 
			"	select count(*) from  a "+
	        " where  maxdate >= to_date(?,'dd/mm/yyyy') and a.company =?";
           
	
	public static String SAVE_CONTRA_ENTRY_CBR ="insert into contra_entry(contra_no,contra_dt,payer_code,is_receipt)values(?,current_date,?,?)";
	
	public static String SAVE_CONTRA_ENTRY_CBR_ID_ADDED ="insert into contra_entry(contra_no,contra_dt,payer_code,is_receipt,created_by,company)values(?,current_date,?,?,?,?)";

	public static String GET_CONTRA_ENTRY_CBR ="select is_receipt from contra_entry where contra_no = ?";
	
	public static String GET_CONTRA_ENTRY_CBR_ ="select count(is_receipt) from contra_entry where is_receipt = ?";
	
	//public static String DELETE_CONTRA_ENTRY_CBR ="delete from cb_receipt_invoice_dtl where VOUCHER_NO = ? ";
 
	public static final String  GET_VOUCHERNO  = "SELECT voucher_no AS voucherNo,voucher_no as id,voucher_no as text from cashbank_receipt_hdr  ";

	public static final String GET_PENDING_PROFORMA_INVOICE_LIST_AGENT = "select * from vw_pending_proforma_inv_receipts_agent(?,?) where (pol in (?) or pod in (?))";
//where pol in (?)";
	
	public static String GET_SET_OFF_LIST_NEW ="select SETOFF_NO as setOffNo,TO_CHAR(SETOFF_DT,'DD-MM-YYYY') as setOffDate,SF.PAYER_CODE as payerCode,SF.SUPPLIER_CODE as supplierCode, "
			+ "PM.Payer_name as payerName , VM.Vendor_name as supplierName,payer_dispute as payerDisputedRevenue, "
			+ "supplier_dispute as supplierDisputedRevenue,acct_head_name as accountCode  from SETOFF SF "
			+ "LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = SF.PAYER_CODE "
			+ " LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE = SF.SUPPLIER_CODE"
			+ " left join account_head_master on account_head_master.acct_head_code=account_code "

			+ "  where SETOFF_DT between to_date(?,'dd/mm/yyyy') and to_date(?,'dd/mm/yyyy')order by SETOFF_NO desc";

	
	public static String GET_CONTRA_LIST_NEW ="select contra_no as setOffNo,TO_CHAR(contra_dt,'DD-MM-YYYY') as setOffDate,SF.PAYER_CODE as payerCode, "
			+ "PM.Payer_name as payerName , COALESCE(payer_dispute,0) as payerDisputedRevenue "
			+ " from contra_entry SF "
			+ "LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = SF.PAYER_CODE "

			+ "  where contra_dt between to_date(?,'dd/mm/yyyy') and to_date(?,'dd/mm/yyyy')order by contra_no desc";



	public static  String GET_ACCT_PAYABLE_SETTLED_REPORT_DATA = "	WITH X as (SELECT INVOICE_NO,INVOICE_DT,COMPANY_CODE FROM PURCHASE_INVOICE_HDR " 
			+ " UNION SELECT PUR_CREDITNOTE_NO,PUR_CREDITNOTE_DATE,PUR_COMPANY_CODE from PURCHASE_CREDITNOTE_HDR "
			+ "  UNION SELECT invoice_no,invoice_dt,company_code from voyage_provi_alloc)  "
			+ " select ACCT_HEAD as supplierCode,ven.VENDOR_NAME as supplierName,Cb_Payment_Invoice_Dtl.INVOICE as invoiceNo,  "
			+ " TO_CHAR(X.INVOICE_DT,'DD-MM-YYYY') as docDate,  PAYMENT_VOUCHER_NO as recNo, "
          + "               COALESCE(TO_CHAR(CBP.VOUCHER_DT,'DD-MM-YYYY'),TO_CHAR(SF.setoff_dt,'DD-MM-YYYY'))  as docDate, "
 			+ " COALESCE(CBP.CHEQUE_NO,'NA') as chqNo,  "
		+ " 	COALESCE(TO_CHAR(CBP.CHEQUE_DT,'DD-MM-YYYY'),'NA') as chqDt, " 
			+ " COALESCE(Cb_Payment_Invoice_Dtl.RCD_AMT_USD,0.0) as bcAmount,COALESCE(Cb_Payment_Invoice_Dtl.RCD_AMT_LOCAL,0.0) as tcAmount,  "
			+ " COALESCE(LPO.LPO_NO,'NA') as lpoNo,COALESCE(LPO.AMOUNT_USD,0.0) as lpoBCAmount,COALESCE(LPO.AMOUNT_LOCAL,0.0) as lpoTCAmount,  "
		+ " 	COALESCE(PIH.BC_AMOUNT,0.0) as bcAmount1,COALESCE(PIH.TC_AMOUNT,0.0) as tcAmount1  "
		+ " 	from Cb_Payment_Invoice_Dtl LEFT JOIN VENDOR_MASTER ven ON ven.ACCT_HEAD_CODE = ACCT_HEAD  "
		+ " 	LEFT JOIN Cashbank_Pay_Hdr CBP ON CBP.VOUCHER_NO=Cb_Payment_Invoice_Dtl.PAYMENT_VOUCHER_NO   "
		+ " 	LEFT JOIN X ON X.INVOICE_NO = Cb_Payment_Invoice_Dtl.INVOICE  "
		+ " 	LEFT JOIN SETOFF SF ON SF.setoff_no = Cb_Payment_Invoice_Dtl.PAYMENT_VOUCHER_NO  "
		+ " 	LEFT JOIN PURCHASE_INVOICE_HDR PIH ON PIH.INVOICE_No = Cb_Payment_Invoice_Dtl.INVOICE  "
		+ " 	LEFT JOIN voyage_provi_alloc vpa ON vpa.INVOICE_No = Cb_Payment_Invoice_Dtl.INVOICE  "
		+ "	LEFT JOIN LPO_HDR LPO ON LPO.LPO_NO =PIH.PURCHASE_NO where Cb_Payment_Invoice_Dtl.PAYMENT_VOUCHER_NO=?";
	

	public static String GET_CONTRA_DTL_VIEW_REC_PAYABLE_EXPORT ="WITH VESSELINFO as (select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a, singleinvoice_bl_dtl b, "
			+ "	vessel_master c where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no  "
		+ "	UNION select invoice_no,vessel as vessel_name,VOYAGE_CODE as voyage  from GENERALINVOICE_HDR  "
		+ "	UNION select transaction_no, '' as vessel,Voyage from transactions_in_old  "
		+ "	Union select invoice_no, vessel AS vessel_name, VOYAGE AS voyage  from phc_invoice_bl_dtl ),  "
		+ "	X as (select INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,TC_AMOUNT as tcAmount,MLO,VESSEL,VOYAGE_CODE,POL,POD,GI_COMPANY_CODE COMPANY,  "
		+ "	'' as sailingDate,SECTOR as service from GENERALINVOICE_HDR union  "
		+ "	select SIH.INVOICE_NO, SIH.INVOICE_DT, SIH.TOTAL,SIH.AMTTOTAL,SIH.AGENT as MLO,SBL.VESSEL as VESSEL,SBL.VOYAGE as VOYAGE ,  "
		+ "	BLH.POL as POL,BLH.POD as POD,SI_COMPANY_CODE,TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service  "
		+ "	from SINGLEINVOICE_HDR SIH LEFT JOIN SINGLEINVOICE_BL_DTL SBL ON SBL.INVOICE_NO =SIH.INVOICE_NO  "
					+ "	LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =SBL.BL_NO LEFT JOIN VOYAGE ON SBL.VOYAGE = VOYAGE_ID  "
			+ "LEFT JOIN LOADING_SUMMARY LS ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND SBL.VOYAGE=LS.VOYAGE_ID  "
			+ "AND BLH.LOADING_NO =LS.LOADING_ID ) union  "
		+ "	select INVOICE_NO, INVOICE_DT, TOTAL,AMTTOTAL,PAYER as MLO ,'' as VESSEL,'' as VOYAGE ,'' as POL,'' as POD,'' as COMPANY,  "
			+ " '' as sailingDate,'' as service from PHC_INVOICE_HDR union  "
			+ "	select CREDITNOTE_NO as INVOICE_NO, CREDITNOTE_DATE as INVOICE_DT, - BC_AMOUNT,-TC_AMOUNT,CREDITNOTE_ACCOUNT_HEAD as MLO,  "
			+ " vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD,COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from CREDITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=CREDITNOTE_INVOICE_NO union  "
			+ " select DEBITNOTE_NO as INVOICE_NO, DEBITNOTE_DATE as INVOICE_DT,  BC_AMOUNT,TC_AMOUNT,DEBITNOTE_ACCOUNT_HEAD as MLO,  "
			+ " vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD,COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from DEBITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=DEBITNOTE_INVOICE_NO union  "
			+ " select TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,TC_AMOUNT,NEW_PAYER_CODE,'' as VESSEL,VOYAGE ,POL, POD ,  "
			+ " COMPANY_CODE as COMPANY,TO_CHAR(SAILING_DATE,'DD-MM-YYYY') as sailingDate,SECTOR as service  from TRANSACTIONS_IN_OLD UNION  "
			+ " select CBD.Voucher_NO,CBH.VOUCHER_DT,-CBD.BC_AMOUNT,-CBD.TC_AMOUNT,CBD.SUB_ACCOUNT_CODE,'' as VESSEL,'' as VOYAGE,'' as POL,  "
			+ " '' as POD,COMPANY,'' as sailingdate,sector_id from CASHBANK_RECEIPT_DTL CBD LEFT JOIN CASHBANK_RECEIPT_HDR  "
			+ " CBH ON CBH.Voucher_NO =CBD.Voucher_NO where CBD.SUB_ACCOUNT_CODE is not null and CBD.ACCT_HEAD='20020002' " 
			+ " UNION select PH.INVOICE_NO, PH.INVOICE_DT, PH.TOTAL,PH.AMTTOTAL,PH.PAYER as MLO,PHCBL.VESSEL as VESSEL,PHCBL.VOYAGE as VOYAGE ,  "
			+ " BLH.POL as POL,BLH.POD as POD,PHC_COMPANY_CODE,TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service  "
			+ " from PHC_INVOICE_HDR PH LEFT JOIN PHC_INVOICE_BL_DTL PHCBL ON PHCBL.INVOICE_NO =PH.INVOICE_NO  "
			+ " LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =PHCBL.BL_NO LEFT JOIN VOYAGE ON PHCBL.VOYAGE = VOYAGE_ID  "
			+ " LEFT JOIN LOADING_SUMMARY LS ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND PHCBL.VOYAGE=LS.VOYAGE_ID  "
			+ " AND BLH.LOADING_NO =LS.LOADING_ID )  "
			+ " UNION SELECT INVOICE_NO,INVOICE_DT,0.0 as BC_TOTAL,0.0 as TC_TOTAL,'' as MLO,'' as VESSEL,'' as VOYAGE ,  "
			+ " '' as POL,'' as POD,COMPANY_CODE,'' as sailingDate,'' as service  FROM OLD_SIN_INV_ALLOCATED_IN_NEW)  "
			+ " select ACCT_HEAD  as payerCode,PM.PAYER_NAME as payerName,CB_RECEIPT_INVOICE_DTL.INVOICE as invoiceNo, "
			+ " COALESCE(TO_CHAR(X.INVOICE_DT,'DD-MM-YYYY'),'NA') as docDate,  "
			+ " RECEIPT_VOUCHER_NO as recNo, COALESCE(TO_CHAR(CBR.VOUCHER_DT,'DD-MM-YYYY'),TO_CHAR(sof.setoff_dt,'DD-MM-YYYY')) recDt,COALESCE(CBR.CHEQUE_NO,'NA') as chqNo,COALESCE(TO_CHAR(CBR.CHEQUE_DT,'DD-MM-YYYY'),'NA') as chqDt,  "
			+ " CB_RECEIPT_INVOICE_DTL.RCD_AMT_USD as bcAmount,CB_RECEIPT_INVOICE_DTL.RCD_AMT_LOCAL as tcAmount ,X.POL,X.POD,X.SERVICE,X.VOYAGE_CODE as VOYAGE,X.sailingDate,EM.EMP_NAME as postedName  "
			+ " from CB_RECEIPT_INVOICE_DTL LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD  "
			+ " LEFT JOIN CASHBANK_RECEIPT_HDR CBR ON CBR.VOUCHER_NO =CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO  "
			+ "  LEFT JOIN setoff sof ON sof.setoff_no =CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO "
			+ " LEFT JOIN EMPLOYEE_MASTER EM ON sof.CREATED_BY = EM.EMP_ID  "
			+ " LEFT JOIN X ON X.INVOICE_NO = CB_RECEIPT_INVOICE_DTL.INVOICE "
			+ "  where RECEIPT_VOUCHER_NO=?";
	
	
	public static String GET_CONTRA_DTL_INVOICE_LIST="WITH VESSELINFO as (select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a, singleinvoice_bl_dtl b, "
			+ "	vessel_master c where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no  "
		+ "	UNION select invoice_no,vessel as vessel_name,VOYAGE_CODE as voyage  from GENERALINVOICE_HDR  "
		+ "	UNION select transaction_no, '' as vessel,Voyage from transactions_in_old  "
		+ "	Union select invoice_no, vessel AS vessel_name, VOYAGE AS voyage  from phc_invoice_bl_dtl ),  "
		+ "	X as (select INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,TC_AMOUNT as tcAmount,MLO,VESSEL,VOYAGE_CODE,POL,POD,GI_COMPANY_CODE COMPANY,  "
		+ "	'' as sailingDate,SECTOR as service from GENERALINVOICE_HDR union  "
		+ "	select SIH.INVOICE_NO, SIH.INVOICE_DT, SIH.TOTAL,SIH.AMTTOTAL,SIH.AGENT as MLO,SBL.VESSEL as VESSEL,SBL.VOYAGE as VOYAGE ,  "
		+ "	BLH.POL as POL,BLH.POD as POD,SI_COMPANY_CODE,TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service  "
		+ "	from SINGLEINVOICE_HDR SIH LEFT JOIN SINGLEINVOICE_BL_DTL SBL ON SBL.INVOICE_NO =SIH.INVOICE_NO  "
					+ "	LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =SBL.BL_NO LEFT JOIN VOYAGE ON SBL.VOYAGE = VOYAGE_ID  "
			+ "LEFT JOIN LOADING_SUMMARY LS ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND SBL.VOYAGE=LS.VOYAGE_ID  "
			+ "AND BLH.LOADING_NO =LS.LOADING_ID ) union  "
		+ "	select INVOICE_NO, INVOICE_DT, TOTAL,AMTTOTAL,PAYER as MLO ,'' as VESSEL,'' as VOYAGE ,'' as POL,'' as POD,'' as COMPANY,  "
			+ " '' as sailingDate,'' as service from PHC_INVOICE_HDR union  "
			+ "	select CREDITNOTE_NO as INVOICE_NO, CREDITNOTE_DATE as INVOICE_DT, - BC_AMOUNT,-TC_AMOUNT,CREDITNOTE_ACCOUNT_HEAD as MLO,  "
			+ " vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD,COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from CREDITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=CREDITNOTE_INVOICE_NO union  "
			+ " select DEBITNOTE_NO as INVOICE_NO, DEBITNOTE_DATE as INVOICE_DT,  BC_AMOUNT,TC_AMOUNT,DEBITNOTE_ACCOUNT_HEAD as MLO,  "
			+ " vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD,COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from DEBITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=DEBITNOTE_INVOICE_NO union  "
			+ " select TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,TC_AMOUNT,NEW_PAYER_CODE,'' as VESSEL,VOYAGE ,POL, POD ,  "
			+ " COMPANY_CODE as COMPANY,TO_CHAR(SAILING_DATE,'DD-MM-YYYY') as sailingDate,SECTOR as service  from TRANSACTIONS_IN_OLD UNION  "
			+ " select CBD.Voucher_NO,CBH.VOUCHER_DT,-CBD.BC_AMOUNT,-CBD.TC_AMOUNT,CBD.SUB_ACCOUNT_CODE,'' as VESSEL,'' as VOYAGE,'' as POL,  "
			+ " '' as POD,COMPANY,'' as sailingdate,sector_id from CASHBANK_RECEIPT_DTL CBD LEFT JOIN CASHBANK_RECEIPT_HDR  "
			+ " CBH ON CBH.Voucher_NO =CBD.Voucher_NO where CBD.SUB_ACCOUNT_CODE is not null and CBD.ACCT_HEAD='20020002' " 
			+ " UNION select PH.INVOICE_NO, PH.INVOICE_DT, PH.TOTAL,PH.AMTTOTAL,PH.PAYER as MLO,PHCBL.VESSEL as VESSEL,PHCBL.VOYAGE as VOYAGE ,  "
			+ " BLH.POL as POL,BLH.POD as POD,PHC_COMPANY_CODE,TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service  "
			+ " from PHC_INVOICE_HDR PH LEFT JOIN PHC_INVOICE_BL_DTL PHCBL ON PHCBL.INVOICE_NO =PH.INVOICE_NO  "
			+ " LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =PHCBL.BL_NO LEFT JOIN VOYAGE ON PHCBL.VOYAGE = VOYAGE_ID  "
			+ " LEFT JOIN LOADING_SUMMARY LS ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND PHCBL.VOYAGE=LS.VOYAGE_ID  "
			+ " AND BLH.LOADING_NO =LS.LOADING_ID )  "
			+ " UNION SELECT INVOICE_NO,INVOICE_DT,0.0 as BC_TOTAL,0.0 as TC_TOTAL,'' as MLO,'' as VESSEL,'' as VOYAGE ,  "
			+ " '' as POL,'' as POD,COMPANY_CODE,'' as sailingDate,'' as service  FROM OLD_SIN_INV_ALLOCATED_IN_NEW)  "
			+ " select ACCT_HEAD  as payerCode,PM.PAYER_NAME as payerName,CB_RECEIPT_INVOICE_DTL.INVOICE as invoiceNo, "
			+ " COALESCE(TO_CHAR(X.INVOICE_DT,'DD-MM-YYYY'),'NA') as docDate,  "
			+ " RECEIPT_VOUCHER_NO as recNo, COALESCE(TO_CHAR(CBR.VOUCHER_DT,'DD-MM-YYYY'),TO_CHAR(sof.contra_dt,'DD-MM-YYYY')) recDt,COALESCE(CBR.CHEQUE_NO,'NA') as chqNo,COALESCE(TO_CHAR(CBR.CHEQUE_DT,'DD-MM-YYYY'),'NA') as chqDt,  "
			+ " CB_RECEIPT_INVOICE_DTL.RCD_AMT_USD as bcAmount,CB_RECEIPT_INVOICE_DTL.RCD_AMT_LOCAL as tcAmount ,X.POL,X.POD,X.SERVICE,X.VOYAGE_CODE as VOYAGE,X.sailingDate,EM.EMP_NAME as postedName  "
			+ " from CB_RECEIPT_INVOICE_DTL LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD  "
			+ " LEFT JOIN CASHBANK_RECEIPT_HDR CBR ON CBR.VOUCHER_NO =CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO  "
			+ "  LEFT JOIN contra_entry sof ON sof.contra_no =CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO "
			+ " LEFT JOIN EMPLOYEE_MASTER EM ON sof.CREATED_BY = EM.EMP_ID  "
			+ " LEFT JOIN X ON X.INVOICE_NO = CB_RECEIPT_INVOICE_DTL.INVOICE "
			+ "  where RECEIPT_VOUCHER_NO=?";
	
	
	public static String Get_Voucher_Date ="select to_char(voucher_dt,'DD/MM/YYYY') from cashbank_receipt_hdr where voucher_no = ?" ;
	
	public static String GET_CONTRA_COMPANY = ""
			+ "select distinct case when cn.creditnote_no like any(array['%CN%']) then cn.company_code "
			+ "			 when si.invoice_no like any(array['MIN%','SSI%']) then si.si_company_code "
			+ "			 when gi.invoice_no like any(array['MGI%','SIGI%','MAGI%']) then gi.gi_company_code "
			+ "			 when dn.debitnote_no like  any(array['MDN%','SIDN%']) then dn.company_code "
			+ "			 when phc.invoice_no like  any(array['%PHC%']) then phc.phc_company_code "
			+ "			 when rcp.voucher_no like  any(array['%BR%', '%CR%']) then rcp.company_code "
			+ "			 when sih.invoice_no like  any(array['%GINSF%']) then sih.si_company_code "
			+ "			 when ssih.invoice_no like  any(array['%SINSF%']) then ssih.si_company_code "
			+ "			 when ssigh.invoice_no like  any(array['%SINSG%']) then ssigh.gi_company_code "
			+ "			 when ssch.invoice_no like  any(array['%SINCN%']) then ssch.company_code "
			+ "			 when sphc.invoice_no like  any(array['%SFPHC%']) then sphc.phc_company_code "
			+ "			 end as companyCode "
			+ "			 from cb_receipt_invoice_dtl cr "
			+ "			 left join creditnote_hdr cn on cn.creditnote_no = cr.invoice "
			+ "			 left join singleinvoice_hdr si on si.invoice_no = cr.invoice "
			+ "			 left join generalinvoice_hdr gi on gi.invoice_no = cr.invoice "
			+ "			 left join debitnote_hdr dn on dn.debitnote_no =cr.invoice "
			+ "			 left join phc_invoice_hdr phc on phc.invoice_no =cr.invoice "
			+ "			 left join cashbank_receipt_hdr rcp on rcp.voucher_no =cr.invoice "
			+ "			 left join safeen_invoice_hdr sih on sih.INVOICE_NO=cr.invoice "
			+ "			 left join safeen_sin_invoice_hdr ssih on ssih.INVOICE_NO=cr.invoice "
			+ "			 left join safeen_sin_generalinvoice_hdr ssigh on ssigh.invoice_no=cr.invoice "
			+ "			 left join safeen_sin_creditnote_hdr ssch on ssch.invoice_no=cr.invoice "
			+ "			 left join safeen_phc_invoice_hdr sphc on sphc.invoice_no=cr.invoice "
			+ "			 where receipt_voucher_no like  'CON%' and receipt_voucher_no =? limit 1 ";
	
	public static String GET_Agencynumber="select VOUCHER_NO as id ,VOUCHER_NO as text from  CASHBANK_RECEIPT_HDR";
	
	public static String  GET_odfnumber="select VOUCHER_NO as id ,VOUCHER_NO as text from  overduefreight_hdr";
	
	public static final String UPDATE_COMPANY_CONTRA = " UPDATE contra_entry SET company =? WHERE contra_no =? ";
	
	public static String CHECK_INV_AMT_FULLY_ALLOCAED="with a as( select distinct invoice,round(sum(rcd_amt_usd),2) bcamt, round(sum(invoice_amt),2) invamt from cb_receipt_invoice_dtl  group by invoice) "
			+ " select round((bcamt-invamt),2) diff from a where invoice=?";
	
	public static final String getDraftFileCount = "select count(*) from quotation_files where quotation_no = ?";
	
	public static final String deleteQuotationFiles = "delete from quotation_files where quotation_no=?";

	public static final String GETCOMPANYUSERLIST = "select distinct cu.company_code as id,"
			+ "cu.company_code ||'-'|| cm.SHORT_NAME  as text from company_user cu  join company_master cm "
			+ "on cm.company_code = cu.company_code "
			+ "join user_rights_new urn "
			+ "on urn.company_user_id = cu.company_user_id "
			+ "join form_property fp on fp.form_property_id  = urn.form_property_id where fp.form_code = ? and cu.user_id = ? and  cm.active='Y'  ";
	
	public static String getFileList = " select file_name as filename,quotation_no invoiceno from quotation_files where quotation_no= ? ";

	public static String emp ="select emp_id ||'-'|| emp_name as emp_name from employee_master where emp_id =?";

	public static String accname ="select acct_head_code ||'-'||acct_head_name as acct_head_name from ACCOUNT_HEAD_MASTER "
			+ "where acct_head_code =?"  ;

	public static String crtDate="select to_char(created_dt,'dd/MM/yyyy hh:mm:ss') as createdate from CASHBANK_RECEIPT_HDR where voucher_no=?";
	
	public static String get_setoff_vendor_currency ="select distinct vendor_curr_code,vendor_exg_rate from vendor_master  where acct_head_code =? ";
	
	public static String get_setoff_payer_currency  ="select distinct payer_curr_code,payer_exg_rate from payer_master  where acct_head_code =? ";
	
	public static String GET_SETOFF_HDR_FOR_PRINT = "select distinct payer_name as payerCode,vm.Vendor_name as supplierCode,payer_dispute as payerDisputedRevenue, "
			+ " supplier_dispute as supplierDisputedRevenue,acct_head_name as accountCode, setoff_no as setOffNo, "
			+ " TO_CHAR(setoff_dt,'DD/MM/YYYY') as setOffDate, e.emp_name as createdBy, gl.company_code as companyCode, comp.address as companyAddress, "
			+ " comp.currency as companyCurrency, Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.Email as companyEmail, "
			+ " comp.DISPLAY_NAME as displayName,DISPLAY_ADDRESS as displayAddress from setoff "
			+ " left join account_head_master on acct_head_code=account_code "
			+ " left join payer_master pm on pm.acct_head_code=setoff.payer_code "
			+ " left join vendor_master vm on vm.acct_head_code=supplier_code "
			+ " left outer join employee_master e on e.emp_id = setoff.created_by "
			+ " inner join general_ledger gl on gl.particulars = setoff.setoff_no "
			+ " left join company_master comp on comp.company_code = gl.company_code where setoff_no = ? ";
	
	/*public static final String GET_SETOFF_DETAILS_FOR_PRINT = "select particulars,gl.account_head as acctHeadCode,ah.acct_head_name,gl.account_head||' - '||ah.acct_head_name accountName,"
			+ " debit as tcDebitAmount,credit as tcCreditAmount, (debit-credit) as tcAmountForSetOff,currency_code as currency,conversion_rate as exgRate,"
			+ " local_debit as bcDebitAmount,local_credit as bcCreditAmount, (local_debit-local_credit) as bcAmountForSetOff,sl_no,gl.company_code as companyCode,"
			+ " c.short_name as shortName,gl.company_code||' - '||c.short_name company, case when sub_account_code like 'P%' then sub_account_code||' - '||p.payer_name when sub_account_code like 'V%' then sub_account_code||' - '||v.vendor_name else sub_account_code end as subAcctCode, "
			+ " to_char(setoff_dt,'dd/mm/yyyy') setOffDate,s.created_by||' - '||e.emp_name createdBy from general_ledger gl "
			+ " inner join setoff s on s.setoff_no=gl.particulars left outer join account_head_master ah on ah.acct_head_code=gl.account_head "
			+ " left outer join company_master c on c.company_code=gl.company_code left outer join payer_master p on p.acct_head_code=gl.sub_account_code "
			+ " left outer join vendor_master v on v.acct_head_code=gl.sub_account_code left outer join employee_master e on e.emp_id=s.created_by "
			+ " where upper(particulars) like 'SET%' and s.setoff_no = ? ";*/
	
	public static final String GET_SETOFF_DETAILS_FOR_PRINT =  ""
			+ "select particulars,gl.account_head as acctHeadCode,ah.acct_head_name,gl.account_head||' - '||ah.acct_head_name accountName, "
			+ "			 local_debit as tcDebitAmount,local_credit as tcCreditAmount, (local_debit-local_credit) as tcAmountForSetOff,currency_code as currency,conversion_rate as exgRate, "
			+ "			  debit as bcDebitAmount, credit as bcCreditAmount, (debit-credit) as bcAmountForSetOff,gl.sl_no,gl.company_code as companyCode, "
			+ "			  c.short_name as shortName,gl.company_code||' - '||c.short_name company, case when sub_account_code like 'P%' then sub_account_code||' - '||p.payer_name when sub_account_code like 'V%' then sub_account_code||' - '||v.vendor_name else sub_account_code end as subAcctCode, "
			+ "			  to_char(setoff_dt,'dd/mm/yyyy') setOffDate,s.created_by||' - '||e.emp_name createdBy, string_agg(distinct cbr.invoice,' , ')||','|| string_agg(distinct cbp.invoice,' , ') cb_setoff_alloc_Inv from general_ledger gl "
			+ "			  inner join setoff s on s.setoff_no=gl.particulars left outer join account_head_master ah on ah.acct_head_code=gl.account_head "
			+ "			  left outer join cb_receipt_invoice_dtl cbr on cbr.receipt_voucher_no=s.setoff_no "
			+ "			  left outer join cb_payment_invoice_dtl cbp on cbp.payment_voucher_no=s.setoff_no "
			+ "			  left outer join company_master c on c.company_code=gl.company_code left outer join payer_master p on p.acct_head_code=gl.sub_account_code "
			+ "			  left outer join vendor_master v on v.acct_head_code=gl.sub_account_code left outer join employee_master e on e.emp_id=s.created_by "
			+ "			  where upper(particulars) like 'SET%' and s.setoff_no = ? "
			+ "			 group by particulars, gl.account_head, ah.acct_head_name, gl.debit, gl.credit, gl.currency_code, gl.conversion_rate, gl.local_debit, gl.local_credit, gl.sl_no, gl.company_code, c.short_name, gl.sub_account_code, "
			+ "			 p.payer_name, v.vendor_name, s.setoff_dt, s.created_by, e.emp_name";
	
	
	
	public static String getFileCount="select count(*) from quotation_files where quotation_no = ?";

	public static String getFileName="select case when file_name is null then '-' else (case when file_name <> '' then file_name else '-' end )end as file_name from  quotation_files where quotation_no=?";

	public static String FILE_UPLOAD_CHECK="select count(*) from quotation_files where quotation_no=?";
	
	public static String getreversevoucher="select voucher_no from cashbank_receipt_hdr where narration=?";
	
	public static String UPDATE_TRADE_FLAG_AR_TRANSACTION="update cashbank_receipt_hdr set trade_flag = true where voucher_no = ? ";
	public static String UPDATE_TRADE_FLAG_AR_LEDGER=" update general_ledger set trade_flag = true where particulars = ? ";
	
	public static String countcheck="select count(*) from cb_receipt_invoice_dtl_disputed_rev where receipt_voucher_no=?";

	public static String countcheckfre="select count(*) from cb_receipt_invoice_dtl_freight_rec_adv where receipt_voucher_no=?";
	
	public static final String Check_SubAcct = "select case when is_subaccount_code ='Y' then true else false end checkAcct from account_head_master where acct_head_code =?";
	
	public static String count_DET ="select count(*) from detention_invoice_hdr where detention_code =?";

	public static final String ALLOCATE_INVOICE_LIST_DETENTION  = "INSERT INTO cb_receipt_detentioninvoice_dtl (RECEIPT_VOUCHER_NO,INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,acct_head_code,alloted_by,alloted_dt,container_no,container_type,sl_no)values(?,?,?,?,?,?,0.0,?,?,to_date(?,'DD/MM/YYYY'),?,?,?)";
	
	public static final String ALLOCATE_CB_INVOICE_LIST = "INSERT INTO CB_RECEIPT_INVOICE_DTL (RECEIPT_VOUCHER_NO,"
			+ "INVOICE,INVOICE_AMT,RCD_AMT_LOCAL,RCD_AMT_USD,ACCT_HEAD,ADVANCE,acct_head_code,alloted_by,alloted_dt,sl_no)"
			+ "values(?,?,?,?,?,?,0.0,?,?,to_date(?,'DD/MM/YYYY'),?)";

	public static final String GET_PRIORLOADING_INVALLOCATE_CHECK = "select * from check_proforma_invoice_sailing_time( ? )";
	 
	public static final String GET_CB_RECEIPT_INVOICE_DTL_FOR_LIST = "select * from vw_invoice_allocation_dtl(?)";
	public static final String GET_CBR_HDR_WITH_SUBACCOUNT_BY_DATE ="select * from vw_cb_receipt_hdr_dtl(?,?)";
}

