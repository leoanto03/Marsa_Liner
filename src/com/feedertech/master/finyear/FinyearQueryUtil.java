package com.feedertech.master.finyear;

public class FinyearQueryUtil {

	public static String sGetFinyearValues = "select finyear_id as finyearId, TO_CHAR(finyear_start_dt,'DD/MM/YYYY') as finyearStart, TO_CHAR(finyear_end_dt,'DD/MM/YYYY') as finyearEnd, finyear_short_id as finyearShortId from finyear_defn";
}