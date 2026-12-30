package com.feedertech.operations.vesselreport.weeklyperformanceUtilization;

public class WeeklyPerformanceUtilizationQueryUtil {

	public static final String get_all_utilizationBreakup = "select ton.voyage_id,teus.sector_id,"
			+ " null_or_empty(robcalc.ebdischargeteus,teus.eb) t_eb, null_or_empty(robcalc.ebdischargetons,ton.eb)  w_eb, "
			+ " null_or_empty(robcalc.wbdischargeteus,teus.wb)  t_wb, null_or_empty(robcalc.wbdischargetons,ton.wb)  w_wb, "
			+ " null_or_empty(robcalc.nbdischargeteus,teus.nb)  t_nb, null_or_empty(robcalc.nbdischargetons,ton.nb)  w_nb, "
			+ " null_or_empty(robcalc.sbdischargeteus,teus.sb)  t_sb, null_or_empty(robcalc.sbdischargetons,ton.sb)  w_sb,"
			+ " eb_allocation,eb_wgt_allocation,wb_allocation,wb_wgt_allocation,nb_allocation,nb_wgt_allocation,sb_allocation,sb_wgt_allocation,"
			+ " null_or_empty(robcalc.ebutilizationteus,eb_utilization_per) eb_utilization_per,null_or_empty(robcalc.ebutilizationtons,eb_wgt_utilization_per) eb_wgt_utilization_per, "
			+ " null_or_empty(robcalc.wbutilizationteus,wb_utilization_per) wb_utilization_per, null_or_empty(robcalc.wbutilizationtons,wb_wgt_utilization_per) wb_wgt_utilization_per, "
			+ " null_or_empty(robcalc.nbutilizationteus,nb_utilization_per) nb_utilization_per, null_or_empty(robcalc.nbutilizationtons,nb_wgt_utilization_per) nb_wgt_utilization_per, "
			+ " null_or_empty(robcalc.sbutilizationteus,sb_utilization_per) sb_utilization_per, null_or_empty(robcalc.sbutilizationtons,sb_wgt_utilization_per) sb_wgt_utilization_per "
			+ " from vw_voyage_direction_utilization(?)  teus "
			+ " join vw_voyage_direction_ton_utilization(?)  ton on teus.voyage_id=ton.voyage_id and teus.sector_id=ton.sector_id "
			+ " left join (select * from vw_voyage_direction_utilization_rob('IG-1',?)) robcalc on robcalc.voyage =ton.voyage_id and robcalc.sector=ton.sector_id ";

}
