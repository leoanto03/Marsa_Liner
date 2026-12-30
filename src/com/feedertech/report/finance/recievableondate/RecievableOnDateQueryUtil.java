package com.feedertech.report.finance.recievableondate;

public class RecievableOnDateQueryUtil {

	public static final String GET_SELECTED_MLO_REPORT="select "
			+ "sum(Total) "
			+ "from "
			+ "VW_MIS_CUSTOMR_SUPPORT "
			+ "where "
			+ "slot_ac=? "
			+ "and "
			+ "MLO=? "
			+ "and "
			+ "YEAR=?";
	public static final String GET_TOTAL_MLO_REPORT="select "
			+ "sum(Total) "
			+ "from "
			+ "VW_MIS_CUSTOMR_SUPPORT "
			+ "where "
			+ "slot_ac=? "
			+ "and "
			+ "MLO<> ? "
			+ "and "
			+ "YEAR=?";
	
	public static final String GET_SELECTED_SSF="select "
			+ "sum(Total) "
			+ "from "
			+ "VW_MIS_CUSTOMR_SUPPORT "
			+ "where "
			+ "MLO=? "
			+ "and "
			+ "slot_ac='MARSALINER' "
			+ "and "
			+ "YEAR=?";
	
	public static final String GET_TOTAL_SSF="select "
			+ "sum(Total) "
			+ "from "
			+ "VW_MIS_CUSTOMR_SUPPORT "
			+ "where "
			+ "MLO<>? and slot_ac='MARSALINER' and YEAR=?";
	
	public static final String GET_MLO_COUNT="select "
			+ "sum(Total) "
			+ "from "
			+ "VW_MIS_"
			+ "CUSTOMR_SUPPORT "
			+ "where "
			+ "YEAR=? and slot_ac=?";
	
	public static final String GET_SSF_COUNT="select "
			+ "sum(Total) "
			+ "from "
			+ "VW_MIS_CUSTOMR_SUPPORT "
			+ "where "
			+ "slot_ac='MARSALINER' and YEAR=?";
	
	public static final String GET_SLOT_LIST="select "
			+ "MLO_SHORT_NAME as mloShortName,"
			+ "MLO_CODE as mloCode "
			+ "from "
			+ "mlo_master "
			+ "where Upper(SLOT_TYPE) ='Y' ORDER BY mloShortName";
	
	public static final String GET_SELECTED_MLO_COUNT="select "
			+ "count(*) "
			+ "from "
			+ "VW_MIS_CUSTOMR_SUPPORT "
			+ "where "
			+ "slot_ac=? "
			+ "and "
			+ "MLO=? "
			+ "and "
			+ "YEAR=?";
	
	public static final String GET_SELECTED_SSF_COUNT ="select "
			+ "count(*) "
			+ "from "
			+ "VW_MIS_CUSTOMR_SUPPORT "
			+ "where "
			+ "MLO=? "
			+ "and "
			+ "slot_ac='MARSALINER' "
			+ "and "
			+ "YEAR=?";
}
