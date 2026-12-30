package com.feedertech.salesmktg.swappurchaseExcessReport;

public class SwapPurchaseExcessReportQueryUtil {

	public static final String Swap_LIST_HDR_Excess = "select sea.swap_id as quotNo,sea.sea_id quotType,to_char(now(),'dd/mm/yyyy') puchaseInvoiceDate,'' purchaseNo , "
			+ " to_char(now(),'dd/mm/yyyy') dueDate,'' partyInvoiceNo,to_char(now(),'dd/mm/yyyy') partyInvoiceDate,vm.vendor_curr_code currency, "
			+ " vm.vendor_exg_rate exchangeRate,'SWAP Purchase Excess - '||sea.exc_amt||', Surcharge - '||sea.surcharge_amt||', Total Excess - '||sea.tot_exc_amt||' - '||vm.vendor_short_name description, "
			+ " smpd.non_gfs_mapped_payer, vm.acct_head_code supplier,COALESCE(vm.acct_head_code||'-'||vm.vendor_name,'') supplierName,sea.tot_exc_amt bcAmount,0 tcAmount, v.company_wise company, "
			+ " v.company_wise||'-'||cm.SHORT_NAME as companyName "
			+ "	from swap_excess_amt sea "
			+ "	left join swap_master_declar_cycle_mapping smdcm on smdcm.master_id = sea.swap_id and (substring(sea.swap_cycle,9) = smdcm.cycle_from or substring(sea.swap_cycle,9) = smdcm.cycle_to or case when null_or_empty(smdcm.cycle_to) = false then (substring(sea.swap_cycle,9)::int > smdcm.cycle_from::int and substring(sea.swap_cycle,9)::int < smdcm.cycle_to::int) else (substring(sea.swap_cycle,9)::int >= smdcm.cycle_from::int and null_or_empty(smdcm.cycle_to)) end) "
			+ " left join swap_master_partner_dtl smpd on sea.swap_id = smpd.swap_id and smdcm.master_cycle = non_gfs_cycle and swap_sector = non_gfs_sector and swap_customer = partner_to_gfs  "
			+ "	left join vendor_master vm on vm.vendor_code = smpd.non_gfs_mapped_payer" 
			+ "	left join voyage v on v.voyage_id = sea.swap_voyage "
			+ "	left join company_master cm on cm.COMPANY_CODE=v.company_wise  " 
			+ "	where sea_id= ? and sea.swap_id = ? and swap_cycle = ?";

	public static final String swap_LIST_DTL_Excess = "select jd.journal_account_head as accountHeadCode,jd.journal_account_head||'-'||ahm.ACCT_HEAD_NAME as accountHeadName, "
			+ " vm.vendor_curr_code currency,vm.vendor_exg_rate exchangeRate,0 as tcAmount,0 as bcAmount,jd.port_sequence||'-'||jd.port as portCode, "
			+ " coalesce(jd.journal_credit,0) as estAmount, 'SWAP Purchase Excess - '||sea.exc_amt||', Surcharge - '||sea.surcharge_amt||', Total Excess - '||sea.tot_exc_amt||' - '||vm.vendor_short_name as narration, "
			+ " sea.swap_voyage as voyageCode,v.company_wise companyCode,v.company_wise||'-'||cm.SHORT_NAME as companyName ,'SWAP Purchase Excess' as remarks, "
			+ " coalesce(jd.journal_credit,0) as sysBcAmount, '' as subAccountCode "
			+ "	from  swap_excess_amt sea "
			+ "	left join swap_master_declar_cycle_mapping smdcm on smdcm.master_id = sea.swap_id and (substring(sea.swap_cycle,9) = smdcm.cycle_from or substring(sea.swap_cycle,9) = smdcm.cycle_to or case when null_or_empty(smdcm.cycle_to) = false then (substring(sea.swap_cycle,9)::int > smdcm.cycle_from::int and substring(sea.swap_cycle,9)::int < smdcm.cycle_to::int) else (substring(sea.swap_cycle,9)::int >= smdcm.cycle_from::int and null_or_empty(smdcm.cycle_to)) end) "
			+ " left join swap_master_partner_dtl smpd on sea.swap_id = smpd.swap_id and smdcm.master_cycle = non_gfs_cycle and swap_sector = non_gfs_sector and swap_customer = partner_to_gfs  "
			+ "	left join vendor_master vm on vm.vendor_code = smpd.non_gfs_mapped_payer "
			+ "	left join journalvoucher_dtl jd on jd.journal_no = sea.excess_jv " 
			+ "	left join voyage v on v.voyage_id = sea.swap_voyage  "
			+ "	left join company_master cm on cm.COMPANY_CODE=v.company_wise  "
			+ "	left join account_head_master ahm on ahm.acct_head_code = jd.journal_account_head "
			+ "	where sea_id= ? and sea.swap_id = ? and swap_cycle = ? and jd.journal_account_head in ('20050003') ";

	public static final String GETALLOCATEDCHARGESLIST = "with jvpr as ( "
			+ "			 select jd.journal_no invoiceNO,'SWAP Purchase Excess - '||sea.exc_amt||', Surcharge - '||sea.surcharge_amt||', Total Excess - '||sea.tot_exc_amt||' - '||vm.vendor_short_name as remarks,coalesce(jd.journal_debit,0) as estBcAmountTotal  from swap_excess_amt sea left join swap_master_partner_dtl smpd on sea.swap_id = smpd.swap_id and swap_cycle = non_gfs_cycle and swap_sector = non_gfs_sector and swap_customer = partner_to_gfs left join vendor_master vm on vm.vendor_code = smpd.non_gfs_mapped_payer  left join journalvoucher_dtl jd on jd.journal_no = sea.excess_jv  where  sea_id= ? and sea.swap_id = ? and swap_cycle = ? and jd.journal_account_head in (?) "
			+ "			 )  "
			+ "				, pia as ( "
			+ "				select particulars invoiceNo,narration remarks,debit estBcAmountTotal from general_ledger  where  account_head=?  and voyage_code=?  and port_seq::int=? and particulars ilike '%PIA%' "
			+ "				)  "
			+ "				select 1 as slno,* from jvpr union select 2 as slno,* from pia union  "
			+ "				select 3 as slno,'NET AMOUNT' as invoiceNo,'' as remarks,((select COALESCE(sum(jvpr.estBcAmountTotal),0) from jvpr)-(select COALESCE(sum( pia.estBcAmountTotal),0) from  pia)) as   estBcAmountTotal  "
			+ "				order by slno";

	public static final String updatePIAExcess = "with a as(select invoice_no,invoice_dt,supplier,bc_amount from voyage_provi_alloc where invoice_no = ? ) update swap_excess_amt set gen_invoice_no = (select invoice_no from a) ,gen_inv_amt= (select bc_amount from a),status = 'Approved' where sea_id = ? and swap_id = ? and swap_related_to = 'Partners' ";

	public static final String get_Vendor_count = "select case when (null_or_empty(smpd.non_gfs_mapped_payer) = true or smpd.non_gfs_mapped_payer = '-') then 0 else 1 end as count from swap_excess_amt sea left join swap_master_declar_cycle_mapping smdcm on smdcm.master_id = sea.swap_id and (substring(sea.swap_cycle,9) = smdcm.cycle_from or substring(sea.swap_cycle,9) = smdcm.cycle_to or case when null_or_empty(smdcm.cycle_to) = false then (substring(sea.swap_cycle,9)::int > smdcm.cycle_from::int and substring(sea.swap_cycle,9)::int < smdcm.cycle_to::int) else (substring(sea.swap_cycle,9)::int >= smdcm.cycle_from::int and null_or_empty(smdcm.cycle_to)) end) left join swap_master_partner_dtl smpd on sea.swap_id = smpd.swap_id and smdcm.master_cycle = non_gfs_cycle and swap_sector = non_gfs_sector and swap_customer = partner_to_gfs where sea_id= ? and sea.swap_id = ? and swap_cycle = ?";

	public static String getListForPartnersInvPendingExcessSwap = "select sea_id as excessId, sea.swap_id as swapId, swap_dec as swapDec, swap_type as swapType, swap_cycle as cycles, mm.mlo_name as customer, swap_sector as sector, swap_vessel as vessel, swap_voyage as voyage, exc_amt as excAmt, surcharge_amt as surAmt,case when null_or_empty(excess_jv) =false then jd.journal_credit else tot_exc_amt end as totAmt,case when null_or_empty(gen_invoice_no) = false then gen_invoice_no else '-' end as invoiceNo,coalesce(excess_jv,'-') as jvno, coalesce(verified,'') verified,get_full_vendor_account_name(sp.non_gfs_mapped_payer) as supplier, status "
			+ " from swap_excess_amt sea "
			+ " left join mlo_master mm on mm.mlo_code = sea.swap_partner "
			+ " left join swap_master_partner_dtl sp on sp.swap_id = sea.swap_id and sp.partner_to_gfs = sea.swap_customer and sp.non_gfs_sector = sea.swap_sector and sp.non_gfs_cycle = sea.swap_cycle "
			+ " left join journalvoucher_dtl jd on jd.journal_no = excess_jv "
			+ " where sea.swap_related_to in ('Partners') and case when null_or_empty(excess_jv) =false then jd.journal_account_head = '20050003' else null end  order by sea.swap_id, swap_cycle, swap_voyage ";
			
			
//			"select sea_id as excessId, sea.swap_id as swapId, swap_dec as swapDec, swap_type as swapType, swap_cycle as cycles, "
//			+ "mm.mlo_name as customer, swap_sector as sector, swap_vessel as vessel, swap_voyage as voyage, exc_amt as excAmt, surcharge_amt as surAmt, tot_exc_amt as totAmt,case when   null_or_empty(gen_invoice_no) = false then gen_invoice_no else '-' end as invoiceNo,coalesce(excess_jv,'-') as jvno, coalesce(verified,'') verified, "
//			+ "get_full_vendor_account_name(sp.non_gfs_mapped_payer) as supplier, status " + "from swap_excess_amt sea "
//			+ "left join mlo_master mm on mm.mlo_code = sea.swap_partner "
//			+ "left join swap_master_partner_dtl sp on sp.swap_id = sea.swap_id and sp.partner_to_gfs = sea.swap_customer and sp.non_gfs_sector = sea.swap_sector and sp.non_gfs_cycle = sea.swap_cycle "
//			+ "where sea.swap_related_to in ('Partners') order by sea.swap_id, swap_cycle, swap_voyage ";
	
	public static String getExcelList = "select sea_id as excessId, sea.swap_id as swapId, swap_dec as swapDec, swap_type as swapType, swap_cycle as cycles, mm.mlo_name as customer, swap_sector as sector, swap_vessel as vessel, swap_voyage as voyage, exc_amt as excAmt, surcharge_amt as surAmt,case when null_or_empty(excess_jv) =false then jd.journal_credit else tot_exc_amt end as totAmt,case when null_or_empty(gen_invoice_no) = false then gen_invoice_no else '-' end as invoiceNo,coalesce(excess_jv,'-') as jvno, coalesce(verified,'') verified,get_full_vendor_account_name(sp.non_gfs_mapped_payer) as supplier, status "
			+ " from swap_excess_amt sea "
			+ " left join mlo_master mm on mm.mlo_code = sea.swap_partner "
			+ " left join swap_master_declar_cycle_mapping smdcm on smdcm.master_id = sea.swap_id and (substring(sea.swap_cycle,9) = smdcm.cycle_from or substring(sea.swap_cycle,9) = smdcm.cycle_to or case when null_or_empty(smdcm.cycle_to) = false then (substring(sea.swap_cycle,9)::int > smdcm.cycle_from::int and substring(sea.swap_cycle,9)::int < smdcm.cycle_to::int) else (substring(sea.swap_cycle,9)::int >= smdcm.cycle_from::int and null_or_empty(smdcm.cycle_to)) end) "
			+ "	left join swap_master_partner_dtl sp on sp.swap_id = sea.swap_id and sp.partner_to_gfs = sea.swap_customer and sp.non_gfs_sector = sea.swap_sector and sp.non_gfs_cycle = smdcm.master_cycle  "
			+ " left join journalvoucher_dtl jd on jd.journal_no = excess_jv "
			+ " left join journalvoucher_hdr jh on jh.journal_no=jd.journal_no "
			+ " where sea.swap_related_to in ('Partners') and case when null_or_empty(excess_jv) =false then jd.journal_account_head = '20050003' end   ";
			

}
