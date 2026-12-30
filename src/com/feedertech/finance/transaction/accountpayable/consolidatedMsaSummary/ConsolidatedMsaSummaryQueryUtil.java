package com.feedertech.finance.transaction.accountpayable.consolidatedMsaSummary;

public class ConsolidatedMsaSummaryQueryUtil {

	//public static final String SELECT_AGENT_LIST = " select distinct acct_head_code as id,vendor_name as text from vendor_master where vendor_active = 'Y' order by vendor_name ";
	
	public static final String SELECT_AGENT_LIST = " select * from  vw_msa_con_supplier_list";

	public static final String SELECT_COMPANY_LIST = " select company_code as id, short_name as text from company_master where active = 'Y' order by company_code asc ";

	public static String GET_MDA_DTL = "select * from msa_consolidated_dtl_new_temp(?,?,?,?);";
	
	public static String GET_EXCHANGE_RATE_DTL = " select 'EM' as type, coalesce(exg_amount,0) as bcAmount, coalesce(exg_amount_tc,0) as tcAmount, year as year, concat(to_char(to_date(month::text,'MM'),'Mon'),'-',right(year::text,2))::varchar as month, 'Exchange Gain/Loss' as description from mda_hdr mh where mda_no in (select mdano from msa_consolidated_hdr(?,?,?,?)) order by mh.month,mh.year asc ";
	
	public static String GET_AGENT_NAME = " select vendor_name from vendor_master where acct_head_code = ? ";
	
	public static String GET_COMPANY_NAME = " select short_name from company_master where company_code = ? ";
	
	//public static String GET_MINIMUM_MONTH = " select min(month) as month from mda_hdr where supplier_code = ? and month > ? and year > ? and company_code = ? ";

	//public static String GET_MINIMUM_YEAR = " select min(year) as year from mda_hdr where supplier_code = ? and month > ? and year > ? and company_code = ? ";

	public static String GET_MINIMUM_MONTH = " select min(month) as month from mda_hdr where supplier_code = ? and company_code = ? and year = ? ";
	
	public static String GET_MINIMUM_YEAR = " select min(year) as year from mda_hdr where supplier_code = ? and company_code = ? ";
	
	public static String GET_MONTH_NAME = " select to_char(to_date(?,'MM'),'Month')::varchar ";

}
