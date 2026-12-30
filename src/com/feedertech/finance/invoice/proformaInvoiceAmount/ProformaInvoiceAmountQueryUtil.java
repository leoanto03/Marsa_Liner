package com.feedertech.finance.invoice.proformaInvoiceAmount;

public class ProformaInvoiceAmountQueryUtil {
	
//	public static final String BookingList = " SELECT book_dtl_id, quotation, vesselid, voyageno, pol, pod FROM (SELECT  bd.book_dtl_id, "
//			+ " get_quote_by_booking(bd.book_dtl_id) AS quotation, bh.vessel_id AS vesselid, bh.voyage_no AS voyageno, bd.pol, bd.pod, "
//			+ " ROW_NUMBER() OVER (PARTITION BY bd.book_dtl_id ORDER BY get_quote_by_booking(bd.book_dtl_id)) AS serial_no "
//			+ " FROM booking_request_header bh INNER JOIN  booking_request_detail bd  ON  bd.book_req_id = bh.book_req_id WHERE "
//			+ " bd.created_date::date >= (now() - interval '7 day')::date ) ranked_books "
//			+ " WHERE serial_no = 1 ";

//	public static final String BookingList = " WITH book AS (SELECT bd.book_dtl_id,bh.vessel_id vesselid,bh.voyage_no voyageno,bd.pol,bd.pod  FROM booking_request_header bh "
//			+ " INNER JOIN booking_request_detail bd ON bd.book_req_id = bh.book_req_id "
//			+ " left join loading_summary ls on ls.book_dtl_id=bd.book_dtl_id  "
//			+ " WHERE  bd.created_date ::date>=(now()-interval'7 day')::date "
//			+ " and bd.slot='BA1000' and bd.billing_terms not in ('Not to be Invoiced') and null_or_empty(ls.approved_by) "
//			+ " AND bd.book_dtl_id NOT IN (SELECT bd_no_prov FROM prof_pro_amt_voyage)),"
//			+ " bookQuote as (select b.book_dtl_id,get_quote_by_booking(b.book_dtl_id) AS quotation,b.vesselid,b.voyageno,b.pol,b.pod FROM book b ORDER BY quotation),"
//			+ " finalbook as (SELECT ROW_NUMBER() OVER (PARTITION BY book_dtl_id ORDER BY quotation) AS serial_no,book_dtl_id, quotation,vesselid,voyageno,pol,pod "
//			+ " from bookQuote ORDER BY book_dtl_id,quotation)"
//			+ " select * from finalbook where serial_no=1;";
	
	public static final String BookingList  = " select * from get_bookings_quotation_prov_amount()";
	
	
	public static final String ADD_PROFORMA_PRO_AMOUNT = " insert into  prof_pro_amt_voyage (bd_no_prov,vessel,voyage,inv_amount,billing_description,pro_quot_no,created_by,created_date) values (?,?,?,?,?,?,?,now()) ";
	
	public static String getQuote = " select get_quote_by_booking(?) ";
	

	public final static String GET_PHC_PAYER_MISMATCH_for_CRR = "select phc_payer  from cust_rate_req_port_pair where phc_payer is not null and phc_payer !='' " +
			" and shipper_id != phc_payer and quotation_no = ? and pol = ? and pod = ? " ;


	public static String getQuotSector_for_CRR = "select distinct sector from cust_rate_req_port_pair where quotation_no = ? " +
			" and POL = ? and pod = ? and sector = ? ";
	
	public static final String GET_thc_payer_for_CRR = " select coalesce(nullif(thc_uqr_payer,''),'') thc_uqr_payer,coalesce(nullif(thc_qahmd_payer,''),'') thc_qahmd_payer,coalesce(nullif(phc_payer,''),'') phc_payer from cust_rate_req_port_pair where quotation_no= ? and pol=? and pod=? ";

	public static final String GET_thc_payer_Iso_for_CRR = " select coalesce(nullif(thc_uqr_payer,''),'') thc_uqr_payer,coalesce(nullif(thc_qahmd_payer,''),'') thc_qahmd_payer,coalesce(nullif(phc_payer,''),'') phc_payer from cust_rate_req_port_pair where quotation_no= ? and get_port_iso(pol)=get_port_iso(?) and get_port_iso(pod)=get_port_iso(?) ";

	public final static String surchargeWithoutThcSector_for_CRR = "select surcharge_id from (select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no like '%RR%' and qpp.quotation_no=? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEKLF') "
			+ ")) as temp where temp.surcharge_id not in (select sur_code from surcharge_master where sur_desc like '%TRANSHIPMENT THC AT JAL%') order by surcharge_id";

	
	public final static String surchargeWithoutThcSector_Iso_for_CRR = "select surcharge_id from (select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no like '%RR%' and qpp.quotation_no=? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEKLF') "
			+ ")) as temp where temp.surcharge_id not in (select sur_code from surcharge_master where sur_desc like '%TRANSHIPMENT THC AT JAL%') order by surcharge_id";

	
	public static String surchargeWithoutThc_for_CRR = "select surcharge_id from (select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no like '%RR%' and qpp.quotation_no=? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEKLF') "
			+ ")) as temp where temp.surcharge_id not in (select sur_code from surcharge_master where sur_desc like '%TRANSHIPMENT THC AT JAL%') order by surcharge_id";


	public static String surchargeWithoutThc_Iso_for_CRR = "select surcharge_id from (select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no like '%RR%' and qpp.quotation_no=? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEKLF') "
			+ ")) as temp where temp.surcharge_id not in (select sur_code from surcharge_master where sur_desc like '%TRANSHIPMENT THC AT JAL%') order by surcharge_id";
	
	public final static String surchargeNewSector_for_CRR = "select surcharge_id from (select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no like '%RR%' and qpp.quotation_no=? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.sector = ? and  qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEKLF') "
			+ ")) as temp order by surcharge_id";
	
	public final static String surchargeNewSector_Iso_for_CRR = "select surcharge_id from (select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no like '%RR%' and qpp.quotation_no=? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.sector = ? and  qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from cust_rate_req_total_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEKLF') "
			+ ")) as temp order by surcharge_id";
	
	
	public final static String surchargeNew_for_CRR = "select surcharge_id from (select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no like '%RR%' and qpp.quotation_no=? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEKLF') "
			+ ")) as temp order by surcharge_id";
	
	public static String surchargeNew_Iso_for_CRR = "select surcharge_id from (select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no like '%RR%' and qpp.quotation_no=? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from cust_rate_req_charges qc, cust_rate_req_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEKLF') "
			+ ")) as temp order by surcharge_id";

	public final static String getLumpSumRateSector_for_CRR = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from cust_rate_req_port_pair where quotation_no = ? and pol = ? and pod = ? and sector = ? ";
	
	public static String getLumpSumRateSector_Iso_for_CRR = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from cust_rate_req_port_pair where quotation_no = ? and get_port_iso(pol) = get_port_iso(?) and get_port_iso(pod) = get_port_iso(?) and sector = ? ";


	public static String getLumpSumRate_for_CRR = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from cust_rate_req_port_pair where quotation_no = ? and pol = ? and pod = ? ";


	public static String getLumpSumRate_Iso_for_CRR = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from cust_rate_req_port_pair where quotation_no = ? and get_port_iso(pol) = get_port_iso(?) and get_port_iso(pod) = get_port_iso(?) ";


	public static String quoteChargesNewSector_for_CRR = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  cust_rate_req_charges qc,cust_rate_req_port_pair qpp where qpp.QUOTATION_NO like '%RR%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND (QPP.POD = ? or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? and QPP.sector = ? "
			+ " UNION ALL "
			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  cust_rate_req_total_charges qc,cust_rate_req_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=? and QPP.sector = ? "
			+ " UNION "
			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ "from  cust_rate_req_total_charges qc,cust_rate_req_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or  QPP.POL = 'AEKLF') "
			+ "and qc.SURCHARGE_ID=?)";


	public static String quoteChargesNewSector_Iso_for_CRR = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  cust_rate_req_charges qc,cust_rate_req_port_pair qpp where qpp.QUOTATION_NO like '%RR%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND (get_port_iso(QPP.POD) = get_port_iso(?) or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? and QPP.sector = ? "
			+ " UNION ALL "
			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  cust_rate_req_total_charges qc,cust_rate_req_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND get_port_iso(QPP.POD) = get_port_iso(?) and qc.SURCHARGE_ID=? and QPP.sector = ? "
			+ " UNION "
			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ "from  cust_rate_req_total_charges qc,cust_rate_req_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or  QPP.POL = 'AEKLF') "
			+ "and qc.SURCHARGE_ID=?)";


	public static String quoteChargesNew_for_CRR = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  cust_rate_req_charges qc,cust_rate_req_port_pair qpp where qpp.QUOTATION_NO like '%RR%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND (QPP.POD = ? or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? "
			+ " UNION ALL "
			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  cust_rate_req_total_charges qc,cust_rate_req_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=? "
			+ " UNION "
			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ "from  cust_rate_req_total_charges qc,cust_rate_req_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or  QPP.POL = 'AEKLF') "
			+ "and qc.SURCHARGE_ID=?)";


	public static String quoteChargesNew_ISO_for_CRR = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  cust_rate_req_charges qc,cust_rate_req_port_pair qpp where qpp.QUOTATION_NO like '%RR%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND (get_port_iso(QPP.POD) = get_port_iso(?) or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? "
			+ " UNION ALL "
			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  cust_rate_req_total_charges qc,cust_rate_req_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND get_port_iso(QPP.POD) = get_port_iso(?) and qc.SURCHARGE_ID=? "
			+ " UNION "
			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ "from  cust_rate_req_total_charges qc,cust_rate_req_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or  QPP.POL = 'AEKLF') "
			+ "and qc.SURCHARGE_ID=?)";
	
	public static String getTHCRate_for_CRR = "select sum(coalesce(M20,0)) as M20, sum(coalesce(M40,0)) as M40,sum(coalesce(M45,0)) as M45, " +
			" sum(coalesce(D20,0)) as D20, sum(coalesce(D40,0)) as D40, sum(coalesce(D45,0)) as D45, sur_name as surchargename  "
			+ " from  cust_rate_req_charges qc,cust_rate_req_total_charges qpp,surcharge_master " +
			" where qpp.QUOTATION_NO like 'RR%' and qpp.QUOTATION_NO = ? " +
			" and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ?  and sur_code=qc.SURCHARGE_ID  and qc.SURCHARGE_ID= ?   group by sur_name ";
	
	
	

}
