package com.feedertech.finance.tax.vatreturn;

public class VatReturnQueryUtil {
	
	/*final static String GET_STANDARD_AED_AMOUNT_DUBAI = "select sum(local_credit) from general_ledger where account_head='10090022' and port_code in('AEJE2','AEJE1','AEJE3') ";

	final static String GET_STANDARD_AED_AMOUNT = "select sum(local_credit) from general_ledger where account_head='10090022' and port_code = ?";
	
	final static String GET_STANDARD_DUBAI_VAT_AMOUNT = "select sum(local_credit) from general_ledger where account_head not in(select acct_head_code from account_head_master  where  acct_head_name like '%VAT%' and subgroup_acct_code ='1009' and acct_currency='AED') and account_head not in ('10080001') and port_code in('AEJE2','AEJE1','AEJE3') ";
	
	final static String GET_STANDARD_VAT_AMOUNT = "select sum(local_credit) from general_ledger where account_head not in(select acct_head_code from account_head_master  where  acct_head_name like '%VAT%' and subgroup_acct_code ='1009' and acct_currency='AED') and account_head not in ('10080001') and port_code = ?";
	
	final static String GET_STANDARD_EXPENSE_AED_AMOUNT = "select sum(local_debit) from general_ledger where account_head not in(select acct_head_code from account_head_master  where  acct_head_name like '%VAT%' and subgroup_acct_code ='2002' and acct_currency='AED') and account_head not in ('10080001') and (local_debit)>0 ";

	final static String GET_STANDARD_EXPENSE_VAT_AMOUNT = "select sum(local_debit) from general_ledger where account_head='20020023'";
	*/
	
	
	
	//Box 1b - Dubai figure is the total of the SR-Dubai-Output sheet, so it is summed over the same view/filter as GET_SR_AMOUNT_DTLS_JEA
	final static String GET_STANDARD_AED_AMOUNT_DUBAI = "select coalesce(round(sum(inv_amount)::numeric,2),0) from VW_SR_TAX_DETAILS_NEW where 1=1 ";

	final static String GET_STANDARD_AED_AMOUNT = "select coalesce(round(sum(amount),2),0) from VW_SR_TAX_NEW where port = ? ";
	
	final static String GET_STANDARD_AED_AMOUNT_PORT_NULL = "select coalesce(round(sum(amount),2),0) from VW_SR_TAX_NEW where (port is null or port ='') ";
	
	final static String GET_STANDARD_DUBAI_VAT_AMOUNT = "select coalesce(round(sum(tax_amount)::numeric,2),0) from VW_SR_TAX_DETAILS_NEW where 1=1 ";
	
	final static String GET_STANDARD_VAT_AMOUNT = "select coalesce(round(sum(tax),0),0) from VW_SR_TAX_NEW where port = ? ";
	
	final static String GET_STANDARD_VAT_AMOUNT_PORT_NULL = "select coalesce(round(sum(tax),2),0) from VW_SR_TAX_NEW where (port is null or port ='') ";
	
	final static String GET_RC_VAT_AMOUNT = "select coalesce(round(sum(amount),2),0) from VW_RC_TAX_with_date  where 1=1 ";
	
	final static String GET_ZR_VAT_AMOUNT = "select coalesce(round(sum(amount),2),0) from VW_ZR_TAX_with_date  where 1=1 ";
	
	final static String GET_OS_VAT_AMOUNT = "select coalesce(round(sum(amount),2),0) from vw_os_tax_with_date  where 1=1 ";
	
	final static String GET_RC_AED_AMOUNT = "select coalesce(round(sum(amount),2),0) from vw_rc_amount_with_date  where 1=1 ";
	
	final static String GET_ZR_AED_AMOUNT = "select coalesce(round(sum(amount),2),0) from vw_zr_amount_with_date  where 1=1 ";
	
	final static String GET_OS_AED_AMOUNT = "select coalesce(round(sum(amount),2),0) from vw_os_amount_with_date  where 1=1 ";
	
	//final static String GET_STANDARD_EXPENSE_AED_AMOUNT = "select round(coalesce(sum(dtl.bc_amount),0)*3.6725,2)  from purchase_invoice_dtl dtl,purchase_invoice_hdr hdr where hdr.invoice_no = dtl.purchase_inv_no and vat_percent ='5' and invoice_no like 'PIN%'";
	
	final static String GET_STANDARD_EXPENSE_AED_AMOUNT = "select coalesce(round(sum(amount),2),0) from sr_exp_amount where 1=1 ";

	final static String GET_STANDARD_EXPENSE_VAT_AMOUNT = "select coalesce(round(sum(tax),2),0) from sr_exp_amount where 1=1 ";
	

	//final static String GET_RC_EXPENSE_AED_AMOUNT = "select round(coalesce(sum(dtl.bc_amount),0)*3.6725,2)  from purchase_invoice_dtl dtl,purchase_invoice_hdr hdr where hdr.invoice_no = dtl.purchase_inv_no and vat_percent ='0' and invoice_no like 'PIN%'";

	final static String GET_RC_EXPENSE_AED_AMOUNT = "select coalesce(round(sum(amount),2),0) from zr_exp_amount where 1=1 ";
	
	//final static String GET_RC_EXPENSE_VAT_AMOUNT = "select round(coalesce(sum(vat_bc_amount),0)*3.6725,2)  from purchase_invoice_dtl dtl,purchase_invoice_hdr hdr where hdr.invoice_no = dtl.purchase_inv_no and vat_percent ='0' and invoice_no like 'PIN%'";

	final static String GET_RC_EXPENSE_VAT_AMOUNT = "select round(coalesce((sum(amount)*0)/100,0),2) from zr_exp_amount where 1=1 ";
			
	public static final String getYearList = "SELECT to_char(date_trunc('year', dd):: date, 'YYYY') as id, to_char(date_trunc('year', dd):: date, 'YYYY') as text FROM generate_series( '2000-01-01'::timestamp , '2050-12-01'::timestamp, '1 year'::interval) dd ";
	
	
	public static final String GET_SR_AMOUNT_DTLS = "select invoice_no transactionNo,invoice_dt transactionDt,customer ,narration,voyage,port,inv_amount amount, tax_amount tax, vat_no vatNo from VW_SR_TAX_DETAILS_NEW where port in( ? ) ";
	
	public static final String GET_SR_AMOUNT_DTLS_NO_PORT = "select invoice_no transactionNo,invoice_dt transactionDt,customer ,narration,voyage,port,inv_amount amount, tax_amount tax,vat_no vatNo from VW_SR_TAX_DETAILS_NEW where (port is null or port ='') ";
	
	public static final String GET_SR_AMOUNT_DTLS_JEA = "select invoice_no transactionNo,invoice_dt transactionDt,customer ,narration,voyage,port,inv_amount amount, tax_amount tax ,vat_no vatNo from VW_SR_TAX_DETAILS_NEW ";
	
	public static final String GET_ZR_AMOUNT_DTLS = "select invoice_no transactionNo,invoice_dt transactionDt,customer ,narration,voyage,port,inv_amount amount, tax_amount tax,vat_no vatNo from vw_zr_amount_details  where 1=1 ";
	
	public static final String GET_RC_AMOUNT_DTLS = "select invoice_no transactionNo,invoice_dt transactionDt,customer ,narration,voyage,port,inv_amount amount, tax_amount tax ,vat_no vatNo from vw_rc_amount_details  where 1=1 ";
	
	public static final String GET_OS_AMOUNT_DTLS = "select invoice_no transactionNo,invoice_dt transactionDt,customer ,narration,voyage,port,inv_amount amount, tax_amount tax ,vat_no vatNo from vw_os_amount_details  where 1=1 ";
	
	
	//final static String GET_SR_EXPENSE_DTLS = "select invoice_no transactionNo,invoice_dt transactionDt,vendor_name customer,description narration,hdr.voyage,port,round(coalesce(sum(dtl.bc_amount),0)*3.6725,2) amount,round(((sum(dtl.bc_amount)*3.6725)*5)/100,2) tax  from purchase_invoice_dtl dtl,purchase_invoice_hdr hdr, vendor_master vm where hdr.invoice_no = dtl.purchase_inv_no and hdr.supplier = acct_head_code  and vat_percent ='5' and invoice_no like 'PIN%' ";
	
	final static String GET_SR_EXPENSE_DTLS = "select * from sr_exp_amount_details where 1=1  ";
	
	final static String GET_RC_EXPENSE_DTLS = "select * from rc_exp_amount_details where 1=1  ";
	
	final static String GET_SST0_AMOUNT_DTLS="select invoice_no transactionNo,invoice_dt transactionDt,customer ,narration,voyage,port,inv_amount amount, tax_amount tax ,vat_no vatNo,aftax from vw_sst_tax_0_report where 1=1 ";
	
	final static String GET_SST6_AMOUNT_DTLS="select invoice_no transactionNo,invoice_dt transactionDt,customer ,narration,voyage,port,inv_amount amount, tax_amount tax ,vat_no vatNo,aftax from vw_sst_tax_6_report where 1=1 ";

	
	
}
