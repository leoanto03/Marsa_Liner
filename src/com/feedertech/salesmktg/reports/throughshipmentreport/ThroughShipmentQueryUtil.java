package com.feedertech.salesmktg.reports.throughshipmentreport;

public class ThroughShipmentQueryUtil {

	public static String queryForExcel =" with loaddata as ( "
			+ " select to_char(ls.sailing_dt,'dd/mm/yyyy') as  sailingdt,ls.loading_id loadingno,ls1.loading_id firstlegloadingno,hdr.quotation_no,mm.mlo_short_name,trd.pol,trd.fpod,ls.total_weight totalweight,get_sector(ls.voyage_id) firstlegsec, split_part(ls.voyage_id,'-',1) firstlegves, ls.voyage_id firstlegvoy,trd.pol firstlegpol,trd.pot1 firstlegpod, "
			+ " (COALESCE(ls.M20, 0) + COALESCE(ls.D20, 0) + COALESCE(ls.R20, 0) + COALESCE(ls.OOG20, 0) + COALESCE(ls.RI20, 0) + COALESCE(ls.FLEXI_20, 0) + COALESCE(ls.IMCO_20, 0)) AS total20, "
			+ " (COALESCE(ls.M40, 0) + COALESCE(ls.M45, 0) + COALESCE(ls.D40, 0) + COALESCE(ls.D45, 0) + COALESCE(ls.R40, 0) + COALESCE(ls.OOG40, 0) + COALESCE(ls.RI40, 0) + COALESCE(ls.FLEXI_40, 0) + COALESCE(ls.IMCO_40, 0)) AS total40,trd.pot1 tsport, get_sector(ls1.voyage_id) secondlegsec, "
			+ " split_part(ls1.voyage_id,'-',1) secondlegves, ls1.voyage_id secondlegvoy,trd.pot1 secondlegpol,case when null_or_empty(trd.pot2)=false then trd.pot2 else trd.fpod end as secondlegpod, "
			+ " to_char((select schstartdate from  vw_get_voyage_completion_start_and_end_date(ls.voyage_id)),'dd-mm-yyyy') as schstartdate, "
			+ " to_char((select schenddate from vw_get_voyage_completion_start_and_end_date(ls.voyage_id)), 'dd-mm-yyyy') as schenddate, "
			+ " to_char((select schstartdate from  vw_get_voyage_completion_start_and_end_date(ls1.voyage_id)),'dd-mm-yyyy') as secondlegschstartdate, "
			+ " to_char((select schenddate from vw_get_voyage_completion_start_and_end_date(ls1.voyage_id)), 'dd-mm-yyyy') as secondlegschenddate "
			+ " FROM singleinvoice_bl_dtl dtl "
			+ " join singleinvoice_hdr hdr on dtl.invoice_no::text = hdr.invoice_no::text "
			+ " join bill_of_lading_hdr bl on bl.bl_no= dtl.bl_no "
			+ " join loading_summary ls on ls.loading_id=bl.loading_no "
			+ " left join transhipment_request_detail trd on trd.booking_req_dtl_id  =ls.book_dtl_id "
			+ " left join booking_request_detail brd on brd.transhipment_dtl_id = trd.transhipment_dtl_id "
			+ " left join loading_summary ls1 on ls1.book_dtl_id =brd.book_dtl_id "
			+ " left join mlo_master mm on mm.mlo_code=ls.mlo "
			+ " left join voyage v on v.voyage_id=ls.voyage_id where 1=1 ";


}
