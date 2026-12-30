package com.feedertech.finance.openingBalance;


public class OpeningBalanceQueryUtil {

//	public static final String GET_OpeningBalance_LIST = "select  am.acct_head_name as accountHead,transaction_no as invoiceNo,to_char(transaction_dt,'dd/mm/yyyy') as invoiceDate,bc_amount as bcAmount,tc_amount as tcAmount,transaction_id as transactionid,currency as currency,exchange_rate as exchangeRate,cm.mlo_name as customerName,(select company_name from company_master where company_code=t.company_code) as companyName from transactions_in_old t left join account_head_master am on acct_head_code = t.account_head_code left join mlo_master cm on cm.mlo_code = t.new_payer_code order by t.created_dt desc";

	//public static final String GET_OpeningBalance_LIST = "select am.acct_head_name as accountHead, transaction_no as invoiceNo, to_char(transaction_dt, 'dd/mm/yyyy') as invoiceDate, bc_amount as bcAmount, tc_amount as tcAmount, transaction_id as transactionid, currency as currency, exchange_rate as exchangeRate, cm.acct_head_code || ' - ' || cm.payer_name as customerName, (select company_code || ' - ' || company_name from company_master where company_code = t.company_code) as companyName from transactions_in_old t left join account_head_master am on acct_head_code = t.account_head_code left join payer_master cm on cm.ACCT_HEAD_CODE = t.new_payer_code order by t.created_dt desc";
	
	public static final String GET_OpeningBalance_LIST ="select * from  vw_get_OpeningBalance_List";
	public static final String GETCURRENCY ="select currency_code as id,currency_name as text from currency_master";
	public static final String GETCOMPANY="select company_code as id,company_name as text from company_master";
/*	public static final String GETCUSTOMER="select '0' as id, '' as text union all  select mlo_code as id,concat(mlo_code,'-',mlo_name) as text from mlo_master";*/

	public static final String GETCUSTOMER=
	""
	+ "select ACCT_HEAD_CODE as id ,ACCT_HEAD_CODE ||  ' - ' || "
	+ "			 PAYER_NAME as text from payer_master where PAYER_CODE is not null  and payer_active='Y' "
	//+ "			 --union  "
	//+ "			 --select ACCT_HEAD_CODE as id ,ACCT_HEAD_CODE ||  ' - ' || mlo_name as text from mlo_master where mlo_code  is not null  and   ACCT_HEAD_CODE in ('CPER0005',  "
	//+ "			--'CINT0011','CABU0001','CNYK0001','CSML0001','CINT0002')	 "
	+ "			order by ACCT_HEAD_CODE";
	
	/*public static final String GETVendor="select '0' as id, '' as text union all  select vendor_code as id,concat(vendor_code,'-',vendor_name) as text from vendor_master";*/
	public static final String GETVendor="select ACCT_HEAD_CODE id, (ACCT_HEAD_CODE ||  ' - ' || VENDOR_NAME) as text from vendor_master where vendor_active='Y' ";
	public static final String CUSTOMERVendor="select  srvc_prtnr_nam  from service_partner   where srvc_prtnr_cd =?";
	public static final String CUSTOMERVendor1="   select  srvc_prtnr_nam  from vendor_master_new  where srvc_prtnr_cd =?";

	public static final String SAVE="insert into transactions_in_old(transaction_no,transaction_dt,bc_amount,tc_amount,currency,exchange_rate,mlo_code,new_mlo_code,new_payer_code,payer_short_name,company_code,sundry_status,account_head_code,sub_account_code,created_by,created_dt,is_flag,vendor_code)values(?,to_timestamp(?,'dd/MM/yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?)";
	public static final String CUSTOMER="select  srvc_prtnr_nam  from service_partner where srvc_prtnr_cd =?";
	public static final String CUSTOMER1="select  srvc_prtnr_cd  from service_partner where srvc_prtnr_bin =?";
	public static final String EDIT="select is_flag isFlag, new_payer_code as vendor,mlo_code as mloCode1,transaction_id as transactionid,transaction_no as invoiceNo,to_char(transaction_dt,'dd/mm/yyyy') as invoiceDate,bc_amount as bcAmount,tc_amount as tcAmount,currency as currency,exchange_rate as exchangeRate,new_payer_code as customer,mlo_code as mloCode,company_code as companyId,sundry_status as sundryStatus,account_head_code as accountHead,sub_account_code  as subAccount,vendor_code as vendor   from transactions_in_old where transaction_id=?";

	public static final String Get_Count_With_Sub_Group_Code="select count(*) from journalvoucher_hdr jh inner join journalvoucher_dtl jd on jd.JOURNAL_NO=jh.JOURNAL_NO where jh.journal_company_code =? and jd.journal_account_head=? and jd.sub_group_code=?";
	public static final String Get_Count_WithOut_Sub_Group_Code="select count(*) from journalvoucher_hdr jh inner join journalvoucher_dtl jd on jd.JOURNAL_NO=jh.JOURNAL_NO where jh.journal_company_code =? and jd.journal_account_head=? ";
	public static final String Get_JVNo_WithOut_Sub_Group_Code = "	select jh.JOURNAL_NO from journalvoucher_hdr jh inner join journalvoucher_dtl jd on jd.JOURNAL_NO=jh.JOURNAL_NO where jh.journal_company_code =? and jd.journal_account_head=? limit 1";
	public static final String Get_JVNo_With_Sub_Group_Code = "	select jh.JOURNAL_NO from journalvoucher_hdr jh inner join journalvoucher_dtl jd on jd.JOURNAL_NO=jh.JOURNAL_NO where jh.journal_company_code =? and jd.journal_account_head=? and jd.sub_group_code=? limit 1";
	public static final String Update = "update  transactions_in_old  set transaction_no=?,transaction_dt=to_timestamp(?,'dd/MM/yyyy'),bc_amount=?,tc_amount=?,currency=?,exchange_rate=?,mlo_code=?,new_mlo_code=?,new_payer_code=?,payer_short_name=?,company_code=?,sundry_status=?,account_head_code=?,sub_account_code=?,is_flag=?,vendor_code=? where transaction_id=? ";
	public static final String Get_Account_Code1 = "select  acct_head_code  from vendor_master where vendor_code = ?";
	/*public static final String GET_OpeningBalance_LIST_COMPANY_LIST = "	select transaction_no as invoiceNo,to_char(transaction_dt,'dd/mm/yyyy') as invoiceDate,bc_amount as bcAmount,tc_amount as tcAmount,transaction_id as transactionid,currency as currency,exchange_rate as exchangeRate,cm.mlo_name as customerName,(select company_name "
			+ " company_master where company_code=t.company_code) as companyName from transactions_in_old t left join mlo_master cm on cm.mlo_code = t.new_payer_code where company_code=?  order by payer_short_name ";*/
	
	public static final String GET_OpeningBalance_LIST_COMPANY_LIST_excel_export ="select * from  vw_get_OpeningBalance_List where split_part(companyname, ' - ', 1)=?";
	
	public static final String GET_Supplier_LIST = "select srvc_prtnr_cd, trim(srvc_prtnr_nam) as srvc_prtnr_nam  from service_partner where cstmr_bt ='1'";
	public static final String CHECK_CREDIT = "with t as ( " + "select case when sundry_status='D' then bc_amount  else 0 end as debit, case when sundry_status='C' then bc_amount  else 0 end as credit ,company_code from transactions_in_old t) " + "select sum(credit) as credit from t";
	public static final String CHECK_DEBIT = "with t as ( " + "select case when sundry_status='D' then bc_amount  else 0 end as debit, case when sundry_status='C' then bc_amount  else 0 end as credit,company_code  from transactions_in_old t) " + "select sum(debit) as debit from t ";
	public static final String ADD_JOURNAL_VOUCHER_DTL = " INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, " + " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, " + " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, " + " COMPANY,COST_CENTER)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	public static final String UPDATE_SUNDRY_STATUS = "update transactions_in_old set op_flag='Y' where transaction_id=?";
	public static final String Get_Account_Code = "select  acct_head_code  from service_partner   where srvc_prtnr_cd =?";
	public static final String GETACCOUNT = "select acct_head_code as id , concat(acct_head_code,'-',acct_head_name) as text from account_head_master order by acct_head_name asc";

	 static final String EDIT_GL = "select is_flag isFlag, new_payer_code as vendor,mlo_code as mloCode1,transaction_id as transactionid,transaction_no as invoiceNo,to_char(transaction_dt,'dd/mm/yyyy') as invoiceDate,bc_amount as bcAmount,tc_amount as tcAmount,currency as currency,exchange_rate as exchangeRate,new_payer_code as customer,mlo_code as mloCode,company_code as companyId,sundry_status as sundryStatus,account_head_code as accountHead,sub_account_code  as subAccount,vendor_code as vendor   from transactions_in_old where transaction_no=?";

	}
