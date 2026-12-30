package com.feedertech.controlscreen.closingaccounts;

public class ClosingAccountsQueryUtil {

	public static final String GETCLOSINGACCOUNTLIST = /*"select to_char(fromDate,'dd/mm/yyyy') "
			+ "as fromDate, to_char(toDate,'dd/mm/yyyy') as toDate , status ,ca.created_by as closedBy,c.short_name companyName  from  closing_account ca inner join company_master c on ca.company_code = c.company_code ";
*/
			"with a as (select reverse(substr(reverse(journal_narration),1,6)) as jn, "
			+ "journal_no from journalvoucher_hdr where journal_narration ilike '%CA0%') "
			+ "select distinct closing_acc_code,to_char(from_date,'dd/mm/yyyy') fromDate, "
			+ "to_char(to_date,'dd/mm/yyyy') toDate,company_code || '-' ||short_name companyName, "
			+ "a.created_by||'-'||get_empname(a.created_by) closedBy,b.journal_no as journalno from closing_account_head A "
			+ "inner join company_master using(company_code) "
			+ "left join a  b on  b.jn = a.closing_acc_code  order by closing_acc_code desc";
	
	public static final String DELETECLOSINGACCOUNT = "delete from closing_account where"
			+ "fromDate "
			+ "  <= to_date(?,'dd/mm/yyyy') and toDate >= to_date(?,'dd/mm/yyyy') "; 


	public static final String SAVE_CLOSING_ACCOUNT_HEAD = "insert into closing_account "
			+  "  (fromDate,toDate"
			+ ",created_by,company_code,created_dt,status) values(to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,now(),?)";
	
	public static final String CHK = "select count(*) from closing_account  where fromDate "
			+ "  <= to_date(?,'dd/mm/yyyy') and toDate >= to_date(?,'dd/mm/yyyy') "; 

	
}