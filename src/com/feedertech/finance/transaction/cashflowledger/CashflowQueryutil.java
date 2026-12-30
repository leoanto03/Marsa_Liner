package com.feedertech.finance.transaction.cashflowledger;

public class CashflowQueryutil {
	
	public static final String unique_code ="SELECT CASE WHEN MAX(cashflowlegder_code) IS NULL  THEN 'GCF0001' ELSE rpad(MAX(cashflowlegder_code),3,'GCF')|| lpad(cast(cast((SUBSTRING(MAX(cashflowlegder_code),4)) as int)+1 as text),4,'0') END FROM cashflowlegder";
	
	public static final String list ="select vm.vendor_name,voucher_no as voucherNo,company_code as companyCode,cashflowlegder_code as cashflowlegderCode,cl.legder_date as legderDate,cl.cashflowlegder_id as rowId,cl.supplier as vendorCode,vm.vendor_name as vendorName,cl.expense_type as expenseCode,cl.mode_of_payment as paymode,cl.check_no as checkNo,cl.amt_usd as amountUsd from cashflowlegder cl left join vendor_master vm on vm.vendor_code = cl.supplier  order by cl.cashflowlegder_id desc";
	
	public static final String listSearch ="select cl.voucher_no as voucherNo,cashflowlegder_code as cashflowlegderCode,cl.legder_date as legderDate,cl.cashflowlegder_id as rowId,cl.supplier as vendorCode,vm.vendor_name as vendorName,cl.expense_type as expenseCode,cl.mode_of_payment as paymode,cl.check_no as checkNo,cl.amt_usd as amountUsd from cashflowlegder cl left join vendor_master vm on vm.vendor_code = cl.supplier ";
	
	public static final String save ="insert into cashflowlegder(cashflowlegder_code,voucher_no,legder_date,supplier,expense_type,mode_of_payment,check_no,amt_usd,create_by,create_date,company_code) values (?,?,?,?,UPPER(?),?,?,?,?,now(),?)";
	
	public static final String edit ="select voucher_no as voucherNo,company_code as companyCode,cashflowlegder_code as cashflowlegderCode,legder_date as legderDate,cashflowlegder_id as rowId,supplier as vendorCode,expense_type as expenseCode,mode_of_payment as paymode,check_no as checkNo,amt_usd as amountUsd from cashflowlegder where cashflowlegder_id=?";

	public static final String update ="update cashflowlegder set voucher_no=?,legder_date=?,supplier = ?,expense_type=UPPER(?),mode_of_payment=?,check_no=?,amt_usd=?,modified_by=?,modified_date=now(),company_code=? where cashflowlegder_id=?";
	
	public static String expense_type = "select distinct expense_type from cashflowlegder where expense_type not in ('') order by expense_type asc";
																				                                            
	public static String delete = "delete from cashflowlegder where cashflowlegder_id =?";
	
	public static String SELECT_PREVIOUS_ID = "select max(cashflowlegder_id) as id from cashflowlegder";
	
	public static String supplier = "select vendor_code as id ,vendor_name as text,acct_head_code as company from vendor_master order by vendor_name asc"; 	

	//public static String payment_List = "select distinct hdr.voucher_no as id,hdr.voucher_no as text from cashbank_pay_hdr  hdr left join cashbank_pay_dtl dtl on dtl.voucher_no = hdr.voucher_no   order by hdr.voucher_no desc"; 	
	
	public static String payment_List = " select * from ( "+
			" select distinct hdr.voucher_no as id,hdr.voucher_no as text  from remittance_paid_hdr hdr left join remittance_paid_dtl using(voucher_no) "+
			" union "+
			" select distinct hdr.voucher_no as id,hdr.voucher_no as text from cashbank_pay_hdr  hdr  left join cashbank_pay_dtl dtl on dtl.voucher_no = hdr.voucher_no  "+
			" ) t  order by 1 desc ";

	/*	public static String payment_Dtls= "select distinct hdr.voucher_no as voucherNo,dtl.sub_account_code as id,vm.vendor_name as text,to_char(voucher_dt,'dd/mm/yyyy') as date,"
		+ " hdr.bc_amount as amountUsd,hdr.tc_amount as amountKsh,  hdr.exchange_rate as exchangeRate "
		+"      from cashbank_pay_hdr hdr left join cashbank_pay_dtl dtl on dtl.voucher_no = hdr.voucher_no"
		+ "  left join vendor_master vm on vm.acct_head_code =dtl.sub_account_code "
		+"  where hdr.voucher_no =? ";	
		*/
	
	public static String payment_Dtls= " select distinct hdr.voucher_no as voucherNo,dtl.sub_account_code as id,vm.vendor_name as text,to_char(voucher_dt,'dd/mm/yyyy') as date, "+
			 " hdr.bc_amount as amountUsd,hdr.tc_amount as amountKsh,  hdr.exchange_rate as exchangeRate  "+
			 "  from cashbank_pay_hdr hdr left join cashbank_pay_dtl dtl on dtl.voucher_no = hdr.voucher_no "+
			 " left join vendor_master vm on vm.acct_head_code =dtl.sub_account_code  "+
			 "  where hdr.voucher_no = ?  "+
			 "  union "+
			 "   select distinct hdr.voucher_no as voucherNo,dtl.sub_account_code as id,vm.vendor_name as text,to_char(voucher_dt,'dd/mm/yyyy') as date, "+
			 "  hdr.bc_amount as amountUsd,hdr.tc_amount as amountKsh,  hdr.exchange_rate as exchangeRate  "+
			 "   from remittance_paid_hdr hdr left join remittance_paid_dtl dtl on dtl.voucher_no = hdr.voucher_no "+
			 "  left join vendor_master vm on vm.acct_head_code =dtl.sub_account_code  "+
			 "  where hdr.voucher_no = ? ";

	/*
	public static String payment_Dtls_SUPPLIER_CODE= "select distinct hdr.voucher_no as voucherNo,dtl.sub_account_code as id,vm.vendor_name as text,to_char(voucher_dt,'dd/mm/yyyy') as date,"
			+ "dtl.bc_amount as amountUsd,dtl.tc_amount as amountKsh, hdr.exchange_rate as exchangeRate "
             +" from cashbank_pay_hdr hdr "
				+"  left join cashbank_pay_dtl dtl on dtl.voucher_no = hdr.voucher_no"
				+ "  left join vendor_master vm on vm.acct_head_code =dtl.sub_account_code "
				+"  where dtl.sub_account_code =? and  hdr.voucher_no = ? ";	
				*/
	

	public static String payment_Dtls_SUPPLIER_CODE= " select distinct hdr.voucher_no as voucherNo,dtl.sub_account_code as id,vm.vendor_name as text, "+
			" to_char(voucher_dt,'dd/mm/yyyy') as date, dtl.bc_amount as amountUsd,dtl.tc_amount as amountKsh, "+
			" hdr.exchange_rate as exchangeRate  from cashbank_pay_hdr hdr  "+
			"  left join cashbank_pay_dtl dtl on dtl.voucher_no = hdr.voucher_no "+
			" left join vendor_master vm on vm.acct_head_code =dtl.sub_account_code  "+
			"   where dtl.sub_account_code =? and  hdr.voucher_no = ?  "+
			"  union "+
			"  	 select distinct hdr.voucher_no as voucherNo,dtl.sub_account_code as id,vm.vendor_name as text, "+
			"  to_char(voucher_dt,'dd/mm/yyyy') as date, dtl.bc_amount as amountUsd,dtl.tc_amount as amountKsh, "+
			"   hdr.exchange_rate as exchangeRate  from remittance_paid_hdr hdr  "+
			"    left join remittance_paid_dtl dtl on dtl.voucher_no = hdr.voucher_no "+
			"   left join vendor_master vm on vm.acct_head_code =dtl.sub_account_code  "+
			"    where dtl.sub_account_code =? and  hdr.voucher_no = ?  ";

	
	public static String payment_Dtls_DROPDOWN= "select dtl.sub_account_code as id,vm.vendor_name as text   from cashbank_pay_dtl dtl "
			+ "  left join vendor_master vm on vm.acct_head_code =dtl.sub_account_code "
				+"  where dtl.voucher_no =? ";
	
}
