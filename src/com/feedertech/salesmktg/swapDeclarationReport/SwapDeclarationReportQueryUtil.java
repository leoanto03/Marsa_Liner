package com.feedertech.salesmktg.swapDeclarationReport;

public class SwapDeclarationReportQueryUtil {

	public static final String GET_DF_VALUES = "with A as(select get_customer_account_name(customer) as dfCustomer,v.sector_id as dfSector, dq.df_voyage as dfVoyage, "
			+ " df_teus as bsa, dqpp.pol||'-'||dqpp.pod as leg from df_quotation dq join df_quotation_port_pair dqpp on dqpp.quotation_no =dq.quotation_no "
			+ "join voyage v on v.voyage_id =dq.df_voyage where date_part('year', dq.df_sailing_date)= ?::double precision and date_part('month', dq.df_sailing_date)= ?::double precision   order by get_customer_account_name(customer) asc ),"
			+ "B as(select voyage_id,mlo_short_name,no_of_teus as teus from loading_summary "
			+ "left join mlo_master m on mlo_code = mlo where billing_terms = 'DF' ) "
			+ "select A.*,sum(B.teus) as allocated,(sum(B.teus)- A.bsa::numeric) as exces "
			+ " from A left join B on B.voyage_id = A.dfVoyage and  A.dfCustomer = B.mlo_short_name "
			+ "group by dfCustomer,dfSector,dfVoyage,bsa,leg order by dfcustomer asc";

	public static final String GET_SWAP_VALUES = " with first_part as ( select v.voyage_id,spp.sector,mlo.mlo_short_name,swap_hdr_code from voyage v "
			+ " inner join swap_port_pair spp on spp.sector = v.sector_id inner join mlo_master mlo on mlo.mlo_code = spp.slot_code "
			+ " where to_date(?,'mm/yyyy') between v.sch_start_date and v.sch_end_date group by voyage_id,sector,mlo_short_name,swap_hdr_code order by voyage_id asc "
			+ " ),secondpart as (select voyage_id,swap_sector,mlo_short_name,swap_hdr_code from voyage v " + "inner join swap_port_pair spp on spp.swap_sector = v.sector_id "
			+ " inner join mlo_master mlo on mlo.mlo_code = spp.slot_code where to_date(?,'mm/yyyy') between v.sch_start_date and v.sch_end_date "
			+ " group by voyage_id,swap_sector,mlo_short_name,swap_hdr_code order by voyage_id asc)"
			+ " select fp.mlo_short_name as swapCustomer,fp.sector as swapSector, sp.swap_sector as swapSwapSector, fp.voyage_id as swapVoyage,sp.voyage_id as swapSwapVoyage "
			+ " from first_part fp join secondpart sp on fp.mlo_short_name=sp.mlo_short_name and fp.swap_hdr_code=sp.swap_hdr_code order by fp.mlo_short_name,fp.sector asc ";

}
