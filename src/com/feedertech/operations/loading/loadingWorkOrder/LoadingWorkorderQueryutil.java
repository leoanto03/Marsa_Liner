package com.feedertech.operations.loading.loadingWorkOrder;

public class LoadingWorkorderQueryutil {

	public static final String LIST = "select distinct l.loading_id as loadingID,bl.bl_no as blNo,to_char(sailing_dt,'DD-MM-YYYY') as sailingDate,l.pol,l.pod,l.voyage_id as voyage,v.vessel_id as vessel,l.book_dtl_id as bookingID,mm.mlo_name as mloname,wo_no as workOrder from loading_summary l inner join mlo_master mm on mm.mlo_code=l.mlo inner join voyage v on v.voyage_id=l.voyage_id left join bill_of_lading_hdr bl on bl.loading_no=l.loading_id where l.mlo in ('C00207','C00234','C01027','C00148','C02375','C00044','C00130')  "; // 'C01280',
	
	public static final String UPDATE_WORK_NO = "update loading_summary set wo_no=?,modified_by=?,modified_dt=now() where loading_id=?";

	public static final String get_wo_no_exist_count = " select count(*) from loading_summary ls where upper(ls.wo_no) not in ('TBA','0','1') and trim(ls.wo_no) like trim(?) and LS.voyage_id!=? ";

	public static final String get_wo_no_exist_voyage = " select string_agg(distinct voyage_id,', ') from loading_summary ls where upper(ls.wo_no) not in ('TBA','0','1') and trim(ls.wo_no) like trim(?) and LS.voyage_id!=? ";

	public static final String check_cosco = "select case when l.mlo = 'C00130' then 0 else 1 end as mlocheck from loading_summary l where l.loading_id = ?";

}
