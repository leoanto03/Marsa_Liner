package com.feedertech.commercial.bunkerRequestDetailedReport;

public class BunkerReqDetailReprtQueryUtil {
	
	public static String getExcelExportData = " select null_or_empty(br.request_id,'-') as requestNo, coalesce(to_char(br.request_date,'DD/MM/YYYY'),'-') as requestDate, coalesce(bunkerreqdetail.bunkertype,'-') as bunkertype,null_or_empty(bunkerreqdetail.quantity,0) as quantity, null_or_empty(br.vessel_id,'-') vessel, null_or_empty(br.voyage_id,'-') voyageID, coalesce(concat(br.created_by,'-',em.emp_name),'-') as requestedBy, null_or_empty(br.place_of_supply,'-') as locationNew, coalesce(concat(bq.supplier_id,' - ',vm.vendor_name),'-') as supplier, null_or_empty(bunkerreqdetail.quantity,0) confirmedQty, null_or_empty(bunkerQuotedetail.quantity,0) confirmedRate, coalesce(to_char(bq.approved_dt,'DD/MM/YYYY'),'-') as confirmedDate, null_or_empty(poDetail.quantitySupplied,0) as suppliedQty, coalesce(to_char(pbs.supplied_dt,'DD/MM/YYYY'),'-') as suppliedDt, null_or_empty(poDetail.amountUsd,0) as poAmount, coalesce(to_char(pbs.created_dt,'DD/MM/YYYY'),'-') as poDate, null_or_empty(pbs.purchase_inv_no,'-') purchaseInvNo, coalesce(to_char(pih.created_dt,'DD/MM/YYYY'),'-') purchaseInvDt, null_or_empty(quantitySupplied,0) as purchaseInvQty, null_or_empty(pih.tc_amount,0) as purchaseInvAmt, null_or_empty(vd.fovls_consumption,0) as vlsfoConsQty, null_or_empty(vd.fovls_bunker_consumption_cost,0) vlsfoConsAmt, null_or_empty(vd.lsmgo_consumption,0) as lsmgoConsQty,null_or_empty(vd.gols_bunker_consumption_cost,0) as lsmgoConsAmt "
			+ " from bunker_request br "
			+ " left join (select request_id, string_agg(bt.bunker_description,', ') bunkertype, sum(quantity) quantity from bunker_request_dtl brd left join bunker_type bt on bt.bunker_id=brd.bunker_type_id group by request_id) bunkerreqdetail on bunkerreqdetail.request_id=br.request_id "
			+ " left join employee_master em on em.emp_id=br.created_by "
			+ " left join bunker_quotation bq on bq.request_no=br.request_id and bq.status='Approved' "
			+ " left join (select supplier_quot_id, sum(rate_usd) quantity from bunker_quotation_dtl bqd  group by supplier_quot_id) bunkerQuotedetail on bunkerQuotedetail.supplier_quot_id=bq.bunker_quot_id "
			+ " left join vendor_master vm on vm.vendor_code=bq.supplier_id "
			+ " left join po_bunker_supplied pbs on pbs.request_no=br.request_id "
			+ " left join (select purchase_order_no, sum(quantity) quantityReq,sum(case when quantity_delivered=0 then quantity else quantity_delivered end) quantitySupplied,sum(amount_usd) amountUsd from po_bunker_supplied_dtl pbsd group by purchase_order_no) podetail on podetail.purchase_order_no=pbs.purchase_order_no "
			+ " left join purchase_invoice_hdr pih on pih.invoice_no=pbs.purchase_inv_no "
			+ " left join voyage_details vd on vd.voyage=br.voyage_id "
			+ " where to_date(?,'DD/MM/YYYY')<=pbs.supplied_dt and to_date(?,'DD/MM/YYYY')>=pbs.supplied_dt order by pbs.supplied_dt desc ";
	
	public static String getExcelExportData_FromFn = " select * from get_bunker_req_Detailed_rept(?,?) ";

}
