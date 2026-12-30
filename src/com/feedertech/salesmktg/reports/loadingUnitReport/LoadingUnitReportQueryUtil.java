package com.feedertech.salesmktg.reports.loadingUnitReport;

public class LoadingUnitReportQueryUtil {


	public static final String GET_COUNT = " select count(*) from get_loading_unit_with_rate(?, ?) ";

	public static final String GET_DATA = " select * from get_loading_unit_with_rate(?, ?) ";

	public static final String GET_Search_List = "select r_voyage as voyageNo, r_mlo as mlo, r_pol as pol, r_pod as pod, r_fpod as fpod, m20,m40,m45,d20,d40,dh40,d45,r20,r40,"
			+ " tot as teus, weight, ofm20 as ofmtwenty, ofm40 as ofmforty, ofd20 as ofdtwenty, ofd40 ofdforty, "
			+ " coalesce(quotationno,'-') raterequestno, coalesce(remarks,'-') remarks, coalesce(createdby,'-') createdby, book_dtlid as bookdtlid, createddt as bookingdate, coalesce(brs.brs_updatecount,0) updateCount "
			+ " from get_booking_unit_with_rate(?,?,?,?) "
			+ " left outer join booking_revenue_summary brs on brs.brs_raterequestno = quotationno "
			+ " where book_dtlid not in (select brs_bookdtlid from booking_revenue_summary where brs_status in ('ACCEPTED','REJECTED')) ";

	public static final String UPDATE_CUST_RATE_REQ_OF_CHARGES = "update cust_rate_req_charges set m20=?,m40=?,d20=?,d40=? where quotation_no = ? and surcharge_id = 'SC0001' and qpp_id in (select qpp_id from cust_rate_req_port_pair where quotation_no = ? and pol = ? and pod = ?)";
	
	public static final String UPDATE_CUST_RATE_REQ_OF_CHARGES_ISO = "update cust_rate_req_charges set m20=?,m40=?,d20=?,d40=? where quotation_no = ? and surcharge_id = 'SC0001' and qpp_id in (select qpp_id from cust_rate_req_port_pair where quotation_no = ? and get_port_iso(pol) = get_port_iso(?) and get_port_iso(pod) = get_port_iso(?))";

	public static final String INSERT_REF_TABLE_APPROVE = "insert into booking_revenue_summary (brs_voyage, brs_pol, brs_pod, brs_fpod, brs_mlo, brs_bookdtlid, brs_m20, brs_m40, brs_m45, brs_d20, brs_d40, brs_d45,"
			+ " brs_r20, brs_r40, brs_teus, brs_weight, brs_raterequestno, brs_ofm20, brs_ofm40, brs_ofd20, brs_ofd40, brs_remarks, brs_status, brs_generatedquote,  brs_created_by, brs_created_dt) "
			+ " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now());";

	public static final String INSERT_REF_TABLE_REJECT = "insert into booking_revenue_summary (brs_voyage, brs_pol, brs_pod, brs_fpod, brs_mlo, brs_bookdtlid, brs_m20, brs_m40, brs_m45, brs_d20, brs_d40, brs_d45, "
			+ " brs_r20, brs_r40, brs_teus, brs_weight, brs_raterequestno, brs_ofm20, brs_ofm40, brs_ofd20, brs_ofd40, brs_remarks, brs_status, brs_created_by, brs_created_dt) "
			+ " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now())";

	public static final String INSERT_REF_TABLE_UPDATE_1 = "insert into booking_revenue_summary (brs_voyage, brs_pol, brs_pod, brs_fpod, brs_mlo, brs_bookdtlid, brs_m20, brs_m40, brs_m45, brs_d20, brs_d40, brs_d45,"
			+ " brs_r20, brs_r40, brs_teus, brs_weight, brs_raterequestno, brs_ofm20, brs_ofm40, brs_ofd20, brs_ofd40, brs_remarks, brs_status, brs_updatecount, "
			+ " brs_created_by, brs_created_dt, brs_updated_by_one, brs_updated_dt_one) "
			+ " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,now())";

	public static final String getUpdateCount = "select count(*) from booking_revenue_summary where brs_raterequestno = ?";

	public static final String UPDATE_CUST_RATE_REQ_REMARKS = "update cust_rate_req_port_pair set remarks = remarks ||''|| ? where quotation_no  = ? and pol = ? and pod = ?";
	
	public static final String UPDATE_CUST_RATE_REQ_REMARKS_ISO = "update cust_rate_req_port_pair set remarks = remarks ||''|| ? where quotation_no  = ? and get_port_iso(pol) = get_port_iso(?) and get_port_iso(pod) = get_port_iso(?)";

}