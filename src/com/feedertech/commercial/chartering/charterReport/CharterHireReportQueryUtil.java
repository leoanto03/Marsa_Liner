package com.feedertech.commercial.chartering.charterReport;

public class CharterHireReportQueryUtil {

	public static final String active_charter_report = "with a as (select d.invoice_no drafts, d.draft_mode as draftMode ,(d.invoice_dt::date-d.due_dt::date) as delaydays , to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.purchase_no purchaseNo,  to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo,   to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,  d.supplier supplier, d.charter_hirecode charterHire,  d.charter_name as charterName,d.vessel_name as vesselName,d.statement_code as statemnetCode,  COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,  d.TC_AMOUNT tcAmount,d.company_code company ,to_char(cs.charter_from_period,'dd/mm/yyyy') charterFrom,to_char(cs.charter_to_period,'dd/mm/yyyy') charterTo ,vmm.vendor_code||'-'||vmm.vendor_short_name as owner , (d.BC_AMOUNT/(cs.charter_to_period::date-cs.charter_from_period::date))::numeric(18,2) charterPerDay,piht.original_pin as voucher,charter_name as operator,piht.bc_amount as paymentMade  " + 
			"			from PURCHASE_INVOICE_HDR_TEMPCHA d  " + 
			"			join charterhire_statement cs on cs.charterhire_code =d.charter_hirecode  and cs.charterstmtcode =d.statement_code  " + 
			"  join vessel_approval_chrtrhire_hdr vach on vach.charter_hire_code=d.charter_hirecode   " + 
			"  join vendor_master vmm on vach.ownr=vmm.vendor_code " + 
			"  join vessel_approval va on va.vessel_code=vach.vessel_code " + 
			"  left join vendor_master vm on vm.acct_head_code = d.supplier      " + 
			"  left join mlo_master mlo on mlo.mlo_code=d.supplier   " + 
			"  left join purchase_invoice_hdr_temp piht on piht.ref_no=d.ref_no " + 
			"  where pin_no is null and redelivered='N' and d.company_code='C0001'   and (d.invoice_no,d.charter_hirecode) not in (select draftinv,chrtcode from  exclude_charter_hire_dashboard)      " + 
			"  )    ";
	
	public static final String redelivered_charter_report = "with a as (select d.invoice_no drafts, d.draft_mode as draftMode ,(d.invoice_dt::date-d.due_dt::date) as delaydays , to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.purchase_no purchaseNo,  to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo,   to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,  d.supplier supplier, d.charter_hirecode charterHire,  d.charter_name as charterName,d.vessel_name as vesselName,d.statement_code as statemnetCode,  COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,  d.TC_AMOUNT tcAmount,d.company_code company ,to_char(cs.charter_from_period,'dd/mm/yyyy') charterFrom,to_char(cs.charter_to_period,'dd/mm/yyyy') charterTo ,vmm.vendor_code||'-'||vmm.vendor_short_name as owner , (d.BC_AMOUNT/(cs.charter_to_period::date-cs.charter_from_period::date))::numeric(18,2) charterPerDay,piht.original_pin as voucher,charter_name as operator,piht.bc_amount as paymentMade   " + 
			" 			from PURCHASE_INVOICE_HDR_TEMPCHA d " + 
			" 			join charterhire_statement cs on cs.charterhire_code =d.charter_hirecode  and cs.charterstmtcode =d.statement_code  " + 
			"   join vessel_approval_chrtrhire_hdr vach on vach.charter_hire_code=d.charter_hirecode " + 
			"   join vendor_master vmm on vach.ownr=vmm.vendor_code  " + 
			"   join vessel_approval va on va.vessel_code=vach.vessel_code " + 
			"   left join vendor_master vm on vm.acct_head_code = d.supplier " + 
			"   left join mlo_master mlo on mlo.mlo_code=d.supplier  " + 
			"   left join purchase_invoice_hdr_temp piht on piht.ref_no=d.ref_no " + 
			"   where pin_no is null and redelivered='Y' and d.company_code='C0001'   and (d.invoice_no,d.charter_hirecode) not in (select draftinv,chrtcode from  exclude_charter_hire_dashboard)  " + 
			"  ) ";
}
