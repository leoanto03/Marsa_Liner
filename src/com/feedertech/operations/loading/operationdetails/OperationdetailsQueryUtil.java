package com.feedertech.operations.loading.operationdetails;

public class OperationdetailsQueryUtil {

	public static String sOperationdetailsList = "select brh.book_req_id  as bookrequesetid ,brh.vessel_id as vesselid,vs.vessel_name as vesselname, brh.voyage_no as voyageno,brd.book_dtl_id as bookdetailsid,mlo.mlo_name as mloname,brd.mlo as mloid,  concat(brd.pol,'-',brd.polseq) as pol, concat(brd.pod,'-',brd.podseq) as pod,brd.fpod as fpod,ls.loading_id as loadingid,bolh.bl_no as billno,bolh.dummy_bl_no as dummybillno,null_or_empty(si.invoice_no,gib.invoice_no) as invoiceno,si.invoice_dt as invoicedetails,sih.quotation_no as quotationNo from booking_request_header brh left join booking_request_detail brd on brh.book_req_id=brd.book_req_id left join loading_summary ls on  ls.book_dtl_id= brd.book_dtl_id left join bill_of_lading_hdr bolh on  bolh.loading_no = ls.loading_id left join singleinvoice_bl_dtl si on  bolh.bl_no = si.bl_no left join singleinvoice_hdr sih on  sih.invoice_no = si.invoice_no left join general_invoice_bl gib on  gib.bl_no = bolh.bl_no  left join vessel_master vs on  vs.vessel_code= brh.vessel_id left join mlo_master mlo on  mlo.mlo_code = brd.mlo  where 1=1  ";

}

