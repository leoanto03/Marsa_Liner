package com.feedertech.finance.invoice.dfPendingPurchaseInvoice;

public class DfPendingPurchaseInvoiceQueryUtil {

	public static final String DF_LIST_HDR_Excess = "select dpjv.df_pur_quot as quotNo,to_char(now(),'dd/mm/yyyy') puchaseInvoiceDate,'' purchaseNo"
			+ " ,to_char(now(),'dd/mm/yyyy') dueDate,'' partyInvoiceNo,to_char(now(),'dd/mm/yyyy') partyInvoiceDate,vm.vendor_curr_code currency,"
			+ " vm.vendor_exg_rate exchangeRate,'DF Purchase Excess - '||dpjv.excess_amt||', Surcharge - '||dpjv.surcharge_amt||', Total Excess - '||dpjv.tot_excess_amt||' - '||vm.vendor_short_name description,"
			+ " dpjv.supplier, COALESCE(dpjv.supplier||'-'||vm.vendor_name,'') supplierName,dpjv.tot_excess_amt bcAmount,0 tcAmount, v.company_wise company,v.company_wise||'-'||cm.SHORT_NAME as companyName "
			+ " from df_purchase_excess_jv_posted dpjv "
			+ " left join vendor_master vm on vm.acct_head_code = dpjv.supplier"
			+ " left join voyage v on v.voyage_id = dpjv.voyage "
			+ " left join company_master cm on cm.COMPANY_CODE=v.company_wise  "
			+ " where df_pur_quot=? and supplier = ? and voyage = ? ";
	
	public static final String DF_LIST_DTL_Excess = "select jd.journal_account_head as accountHeadCode,jd.journal_account_head||'-'||ahm.ACCT_HEAD_NAME as accountHeadName,"
			+ " vm.vendor_curr_code currency,vm.vendor_exg_rate exchangeRate,0 as tcAmount,0 as bcAmount,jd.port_sequence||'-'||jd.port as portCode,coalesce(jd.journal_credit,0) as estAmount,"
			+ " 'DF Purchase Excess - '||dpjv.excess_amt||', Surcharge - '||dpjv.surcharge_amt||', Total Excess - '||dpjv.tot_excess_amt||' - '||vm.vendor_short_name as narration,"
			+ " dpjv.VOYAGE as voyageCode,v.company_wise companyCode,v.company_wise||'-'||cm.SHORT_NAME as companyName ,'DF Purchase Excess' as remarks,"
			+ " coalesce(jd.journal_credit,0) as sysBcAmount, '' as subAccountCode "
			+ " from df_purchase_excess_jv_posted dpjv "
			+ " left join vendor_master vm on vm.acct_head_code = dpjv.supplier "
			+ " left join journalvoucher_dtl jd on jd.journal_no = dpjv.df_pur_jv_number "
			+ " left join voyage v on v.voyage_id = dpjv.voyage "
			+ " left join company_master cm on cm.COMPANY_CODE=v.company_wise  "
			+ " left join account_head_master ahm on ahm.acct_head_code = jd.journal_account_head "
			+ " where df_pur_quot= ? and dpjv.supplier = ? and voyage = ? and jd.journal_account_head in ('20050003') ";

	public static final String GETALLOCATEDCHARGESLIST = "with jvpr as (select jd.journal_no invoiceNO,'DF Purchase Excess - '||dpjv.excess_amt||', Surcharge - '||dpjv.surcharge_amt||', Total Excess - '||dpjv.tot_excess_amt||' - '||vm.vendor_short_name as remarks,coalesce(jd.journal_debit,0) as estBcAmountTotal "
			+ "from df_purchase_excess_jv_posted dpjv "
			+ "left join vendor_master vm on vm.acct_head_code = dpjv.supplier "
			+ "left join journalvoucher_dtl jd on jd.journal_no = dpjv.df_pur_jv_number "
			+ "where df_pur_quot= ? and jd.journal_account_head in (?) and dpjv.supplier = ? and dpjv.voyage = ? ) "
			+ "	, pia as (select particulars invoiceNo,narration remarks,debit estBcAmountTotal from general_ledger  where  account_head=?  and voyage_code=?  and port_seq::int=? and particulars ilike '%PIA%') "
			+ "	select 1 as slno,* from jvpr union select 2 as slno,* from pia union "
			+ "	select 3 as slno,'NET AMOUNT' as invoiceNo,'' as remarks,((select COALESCE(sum(jvpr.estBcAmountTotal),0) from jvpr)-(select COALESCE(sum( pia.estBcAmountTotal),0) from  pia)) as   estBcAmountTotal "
			+ "	order by slno";

	public static final String DF_LIST_DTL_DFPROV = "select jd.journal_account_head as accountHeadCode,jd.journal_account_head||'-'||ahm.ACCT_HEAD_NAME as accountHeadName,"
			+ "			 vm.vendor_curr_code currency,vm.vendor_exg_rate exchangeRate,0 as tcAmount,0 as bcAmount,jd.port_sequence||'-'||jd.port as portCode,coalesce(jd.journal_credit,0) as estAmount,"
			+ "			 'DF Purchase Provision - '||jd.journal_credit||' - '||vm.vendor_short_name as narration,"
			+ "			 dpjv.dfp_voyage as voyageCode,v.company_wise companyCode,v.company_wise||'-'||cm.SHORT_NAME as companyName ,'DF Purchase Provision' as remarks,"
			+ "			 coalesce(jd.journal_credit,0) as sysBcAmount, '' as subAccountCode "
			+ "			 from df_purcahse_jv_posted dpjv "
			+ "			 left join vendor_master vm on vm.acct_head_code = dpjv.dfp_customer "
			+ "			 left join journalvoucher_dtl jd on jd.journal_no = dpjv.dfp_jv_no "
			+ "			 left join voyage v on v.voyage_id = dpjv.dfp_voyage "
			+ "			 left join company_master cm on cm.COMPANY_CODE=v.company_wise  "
			+ "			 left join account_head_master ahm on ahm.acct_head_code = jd.journal_account_head "
			+ "			 where quot_no= ? and dfp_customer = ?  and dfp_voyage = ? and jd.journal_account_head in ('20050003')";

	public static final String DF_LIST_HDR_DFPROV = "select dpjv.quot_no as quotNo,to_char(now(),'dd/mm/yyyy') puchaseInvoiceDate,'' purchaseNo"
			+ "			 ,to_char(now(),'dd/mm/yyyy') dueDate,'' partyInvoiceNo,to_char(now(),'dd/mm/yyyy') partyInvoiceDate,vm.vendor_curr_code currency,"
			+ "			 vm.vendor_exg_rate exchangeRate,'DF Purchase Provision - '|| jv.journal_debit ||' - '||vm.vendor_short_name description,"
			+ "			 dpjv.dfp_customer supplier, COALESCE(dpjv.dfp_customer||'-'||vm.vendor_name,'') supplierName,jv.journal_credit bcAmount,0 tcAmount, v.company_wise company,v.company_wise||'-'||cm.SHORT_NAME as companyName "
			+ "			 from df_purcahse_jv_posted dpjv "
			+ "             left join journalvoucher_dtl jv on jv.journal_no = dpjv.dfp_jv_no "
			+ "			 left join vendor_master vm on vm.acct_head_code = dpjv.dfp_customer"
			+ "			 left join voyage v on v.voyage_id = dpjv.dfp_voyage "
			+ "			 left join company_master cm on cm.COMPANY_CODE=v.company_wise  "
			+ "			 where quot_no= ? and dfp_customer = ?  and dfp_voyage = ? and jv.journal_account_head in ('20050003') ";

	public static final String updatePIA = " with a as( "
			+ "			 select invoice_no,invoice_dt,supplier,bc_amount from voyage_provi_alloc where invoice_no = ? "
			+ "			 ) "
			+ "			 update df_purcahse_jv_posted set dfp_invoice = (select invoice_no from a) ,dfp_inv_date = to_timestamp((select to_char(invoice_dt,'dd/mm/yyyy') from a),'dd/mm/yyyy'),dfp_inv_amount= (select bc_amount from a) where quot_no = ? and dfp_customer in (select supplier from a) ";

	public static final String updatePIAExcess = " with a as( "
			+ "			 select invoice_no,invoice_dt,supplier,bc_amount from voyage_provi_alloc where invoice_no = ? "
			+ "			 ) "
			+ "			 update df_purchase_excess_jv_posted set df_pur_inv_number = (select invoice_no from a) ,df_pur_inv_date = to_timestamp((select to_char(invoice_dt,'dd/mm/yyyy') from a),'dd/mm/yyyy'),df_pur_inv_amount= (select bc_amount from a) where df_pur_quot = ? and supplier in (select supplier from a)";

	public static final String GETALLOCATEDCHARGESLIST_Prov = "with jvpr as (select jd.journal_no invoiceNO,'DF Purchase Provision - '||vm.vendor_short_name as remarks,coalesce(jd.journal_credit,0) as estBcAmountTotal "
			+ "from df_purcahse_jv_posted dpjv "
			+ "left join vendor_master vm on vm.acct_head_code = dpjv.dfp_customer "
			+ "left join journalvoucher_dtl jd on jd.journal_no = dpjv.dfp_jv_no "
			+ "where quot_no= ? and jd.journal_account_head in (?) and dpjv.dfp_customer  = ? and dpjv.dfp_voyage = ?) "
			+ ", pia as (select particulars invoiceNo,narration remarks,debit estBcAmountTotal from general_ledger  where  account_head=?  and voyage_code=?  and port_seq::int= ? and particulars ilike '%PIA%') "
			+ "select 1 as slno,* from jvpr union select 2 as slno,* from pia "
			+ "union "
			+ "select 3 as slno,'NET AMOUNT' as invoiceNo,'' as remarks,((select COALESCE(sum(jvpr.estBcAmountTotal),0) from jvpr)-(select COALESCE(sum( pia.estBcAmountTotal),0) from  pia)) as   estBcAmountTotal  order by slno ";

	
}
