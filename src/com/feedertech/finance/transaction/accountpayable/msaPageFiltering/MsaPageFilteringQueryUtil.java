package com.feedertech.finance.transaction.accountpayable.msaPageFiltering;

public class MsaPageFilteringQueryUtil {
	
	public static final String SELECT_COMPANY_LIST = " select company_code as id, short_name as text from company_master where active = 'Y' order by company_code asc ";
	
	public static final String SELECT_AGENT_LIST = " select * from company_based_active_agents(?) ";

}
