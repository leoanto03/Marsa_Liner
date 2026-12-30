package com.feedertech.reports.finance.soaAdvtoSupp;

public class SoaAdvtoSuppQueryUtil {

	
	public static final String GET_SOA_ADV_TO_SUPP_REPORT_DATA = "SELECT * FROM fn_soa_ageing_summary(?, to_date(?,'dd/mm/yyyy'), to_date(?,'dd/mm/yyyy'),?)";
}
