package com.feedertech.mis.completedVoyageList;

public class CompletedVoyageListQueryUtil {
	
	public static final String GET_COMPANY_LIST = " select distinct company_code as id, company_code||'-'||short_name as text from company_master where active = 'Y' order by company_code asc ";
	
	public static String GET_COMPLETED_VOYAGE_LIST_OWN = " select * from fn_completed_voyage_list_own(?,?,?) ";
	
	public static String GET_COMPLETED_VOYAGE_LIST_THIRD_PARTY = " select * from fn_completed_voyage_list_third_party(?,?,?) ";

}
