package com.feedertech.finance.transaction.approvals.ownerExpense;

public class OwnersExpenseQueryUtil {
	

	public static final String Excel = "select da_no as daCode,to_char(da_dt,'DD-MM-YYYY') as daDate,pcn_no as pcnNo,vessel_code as vessel, "
			+ "vessel_owner as vesselOwnerCode,vm.vendor_name as vesselOwnerName from da_accts "
			+ "left join vendor_master vm on vm.acct_head_code=vessel_owner order by da_no desc ";;

	public static String GET_OWNER_EXP_LIST = "select * from (select pd.company as companyCode,cm.short_name as companyName,purchase_inv_no as invoiceNo, "
			+ "pd.currency as currencyCode,sht_details as description,exchange_rate as exchangeRate,tc_amount as tcAmount, "
			+ "bc_amount as bcAmount,vessel,sub_account_code vesselOwnerCode,vm.vendor_name as vesselOwnerName "
			+ "from purchase_invoice_dtl pd left join company_master cm on cm.company_code= pd.company "
			+ "left join vendor_master vm on vm.acct_head_code=pd.sub_account_code "
			+ "where act_name='10120001' and company='C0001' and (purchase_inv_no,sht_details) "
			+ "not in (select invoiceNo,description from owners_expenses) UNION "
			+ "select jd.company,cm.short_name,journal_no,jd.journal_currency,journal_narration, "
			+ "journal_exchange_rate,journal_debit,journal_debitusd,journal_vessel,jd.sub_account_code,vm.vendor_name "
			+ " from journalvoucher_dtl jd left join company_master cm on cm.company_code= jd.company "
			+ "left join vendor_master vm on vm.acct_head_code=jd.sub_account_code "
			+ " where journal_account_head='10120001' and company='C0001' and (journal_no,journal_narration) "
			+ "not in (select invoiceNo,description from owners_expenses)) temp ";
	
	public static String GET_INVOICE_NO =  "select invoice_no as invoiceNo from da_accts_dtl where da_no = ? and invoice_no != ''";
	public static String UPDATE_INVOICE_ALLOCATED =  "update general_ledger set  allocated_to = ?  " ;
	
/*	public static String GET_SUPPLIER_INFO = "select vendor_curr_code as vendorCurrencyCode , vendor_exg_rate as exchangeRate , vendor_country_id as countryCode"
			           + "   from  vendor_master  where acct_head_code = ? ";*/
	

	public static String GET_SUPPLIER_INFO = "select vendor_curr_code as vendorCurrencyCode , currency_default as exchangeRate "
           +   "   from  vendor_master "
           +   "  left join currency_master"
           +   "  on  vendor_master.vendor_curr_code = currency_master.currency_code "
           +   "  where acct_head_code = ?  ";
              
	
	public static String INSERT_GL_PCN = "INSERT INTO general_ledger(ledger_dt, account_head, particulars, debit, credit, balance, "
			+ " financial_year, sub_group_code, currency_code, conversion_rate, local_debit, local_credit, sl_no, "
			+ " company_code, sub_account_code,created_dt) VALUES(to_date(?,'dd-mm-yyyy'),?,?,?,?,?,(SELECT MAX(FINYEAR_ID) FROM FINYEAR_DEFN),substr(?,1,4),?,?,?,?,?,?,?,now()) ";
	
	
	public static String SAVE_OWNERS_EXPENSE = " insert into owners_expenses (companyName,invoiceNo,currencyCode,description,exchangeRate,tcAmount,bcAmount,vessel,is_approved) "
			+ "values(?,?,?,?,?,?,?,?,'N')" ;

	public static String GET_APPROVED_OWNER_EXP_LIST=" select cm.company_code as companyCode,companyName,invoiceNo,currencyCode,description,exchangeRate,tcAmount,bcAmount,vessel,is_approved "
												+" from owners_expenses left join company_master cm on cm.company_code= companyName where is_approved='Y' ";
	
	public static String GET_UNAPPROVED_OWNER_EXP_LIST=" select cm.company_code as companyCode,companyName,invoiceNo,currencyCode,description,exchangeRate,tcAmount,bcAmount,vessel,is_approved "
			+" from owners_expenses left join company_master cm on cm.company_code= companyName where is_approved='N' ";


	public static String GET_DA_LIST= "select da_no as daCode,to_char(da_dt,'DD-MM-YYYY') as daDate,pcn_no as pcnNo,vessel_code as vessel, "
			+ "vessel_owner as vesselOwnerCode,vm.vendor_name as vesselOwnerName,description hdrDescription from da_accts "
			+ "left join vendor_master vm on vm.acct_head_code=vessel_owner order by da_no desc ";
	
	public static String GET_UNALLOCATED_LIST =  "";
	/*public static String GET_UNALLOCATED_LIST = "select * from (select pd.company as companyCode,cm.short_name as companyName,purchase_inv_no as invoiceNo, "
			+ "pd.currency as currencyCode,sht_details as description,exchange_rate as exchangeRate,tc_amount as tcAmount, "
			+ "bc_amount as bcAmount,vessel,sub_account_code vesselOwnerCode,vm.vendor_name as vesselOwnerName "
			+ "from purchase_invoice_dtl pd left join company_master cm on cm.company_code= pd.company "
			+ "left join vendor_master vm on vm.acct_head_code=pd.sub_account_code "
			+ "where act_name='10120001' and company='C0001' and (purchase_inv_no,sht_details) "
			+ "not in (select invoiceNo,description from owners_expenses) UNION "
			+ "select jd.company,cm.short_name,journal_no,jd.journal_currency,journal_narration, "
			+ "journal_exchange_rate,journal_debit,journal_debitusd,journal_vessel,jd.sub_account_code,vm.vendor_name "
			+ " from journalvoucher_dtl jd left join company_master cm on cm.company_code= jd.company "
			+ "left join vendor_master vm on vm.acct_head_code=jd.sub_account_code "
			+ " where journal_account_head='10120001' and company='C0001' and (journal_no,journal_narration) "
			+ "not in (select invoiceNo,description from owners_expenses)) temp where vesselOwnerCode is not null";*/


	public static String SAVE_DA_HDR = "insert into da_accts(da_no,da_dt,vessel_code,vessel_owner,description) values(?,to_date(?,'dd-mm-yy'),?,?,?)";


	public static String SAVE_DA_DTL =" insert into da_accts_dtl values (?,?,?,?,?,?,?,?)";
	
	public static String SAVE_DA = "select invoice_no as invoiceNo from da_accts_dtl where da_no = 'DA1600002' and invoice_no != '' ";


	public static String UPDATE_PCN_HDR =" update da_accts set pcn_no=? where da_no=?";


/*	public static String GET_DA_NO= "SELECT CASE WHEN MAX(da_no) IS NULL THEN ? ||'00001' ELSE rpad(MAX(da_no),6,'DA17')|| "
			+ "lpad(cast(cast(null_or_empty(SUBSTRING(MAX(da_no),5 0,'0'))  as int)+1 as text),3,'0') END AS da_no "
			+ "FROM da_accts where da_no like ?";
	*/
	public static String GET_DA_NO= 	 "SELECT CASE WHEN MAX(da_no) IS NULL THEN ? ||'00001'  ELSE rpad(MAX(da_no),4,'DA17')|| "
		+" lpad(cast(cast((null_or_empty(SUBSTRING(MAX(da_no),5),'0')) as int)+1 as text),5,'0') END AS da_no "
	   +"	FROM da_accts where da_no like ? ";

}
