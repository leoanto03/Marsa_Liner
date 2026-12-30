package com.feedertech.salesmktg.consolidatePL;

public class ConsolidatedPLQueryUtil {
	
	
	public static final String MONTH_LIST = "select '01' as id ,'January' as text union select'02' as id,'February' as text union select'03' as id,'March' as text union select'04' as id,'April' as text union select'05' as id,'May' as text union select'06' as id,'June' as text union select'07' as id,'July' as text union select'08' as id,'August ' as text union select'09' as id,'September' as text union select'10' as id,'October' as text union select'11' as id,'November' as text union select'12' as id,'December' as text order by id";

	public static final String YEAR_LIST = "SELECT extract(year from dt) as id, extract(year from dt) as text FROM generate_series( now() - interval '9 year', now(), '1 year'::interval) dt order by dt desc";

	
	public static String getProfitAndLossQuery(String companyCode, String month, String year){
		String query = "select (COALESCE(sum(coalesce(credit,0.0))-sum(coalesce(debit,0.0)),0.0)) as amount ,sub_group_code as subGroupCode,account_head accountHeadCode, "
				+ "ah.acct_head_name as accountHeadName from general_ledger gl "
				+ "inner join account_head_master ah on ah.acct_head_code = gl.account_head "
				+ "where to_char(gl.ledger_dt,'MM') = '"+month+"' and  to_char(gl.ledger_dt,'yyyy') = '"+year+"' "
				+ "and  trim(gl.company_code) ='"+companyCode+"' "
				+ "group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0))  != 0 order by sub_group_code";
		return query;
	}
   

}
