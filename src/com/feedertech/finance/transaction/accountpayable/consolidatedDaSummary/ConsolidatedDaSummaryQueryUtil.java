package com.feedertech.finance.transaction.accountpayable.consolidatedDaSummary;

public class ConsolidatedDaSummaryQueryUtil {

	public static final String SELECT_AGENT_LIST = " select * from  vw_msa_con_supplier_list";

	public static final String SELECT_COMPANY_LIST = " select company_code as id, short_name as text from company_master where active = 'Y' order by company_code asc ";

	public static String GET_DA_SUMMARY_LIST_20050017 = " select * from da_consolidated_other_expenses(?,?,?,?) ";

	public static String GET_DA_SUMMARY_LIST = " select * from da_consolidated_port_agency_expenses(?,?,?,?,?) ";

	public static String GET_AGENT_NAME = " select vendor_name from vendor_master where acct_head_code = ? ";

	public static String GET_COMPANY_NAME = " select short_name from company_master where company_code = ? ";
	
	public static String GET_CLAIM_SUMMARY_LIST = " select * from consolidated_unbudgeted_list(?,?,?,?) ";

}
