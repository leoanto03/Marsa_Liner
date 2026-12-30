package com.feedertech.finance.controlscreen.accountingyearclose;

public class AccountingYearCloseQueryUtil {

	public static final String save_bk = "insert into Accounts_Year_Closed (YEAR_END_DATE ,CLOSED_BY ,ACCT_COMPANY_CODE,CLOSED_DATE) values (to_date(?,'dd/mm/yyyy'),?,?,to_date(?,'dd/mm/yyyy'))";
	
	public static final String save = "insert into closing_account (fromdate,todate,created_by,created_dt,company_code,status) "
			+ "values (to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,now(),?,'Closed')";
	public static final String open_account = " delete from closing_account where  company_code=? and fromdate =to_date(?,'dd/mm/yyyy') and  todate=to_date(?,'dd/mm/yyyy') ";
	
	public static final String list ="select to_char(fromdate,'dd/mm/yyyy') fromdate,to_char(todate,'dd/mm/yyyy') todate,closing_account.created_by,closing_account.company_code,closing_account.created_dt,closing_account.company_code||'-'||company_master.short_name as company_name from closing_account,company_master where  closing_account.company_code=company_master.company_code  and closing_account.status='Closed' order by created_dt desc";

	public static String dateExists = "select count(*) from closing_account where (fromdate,todate) overlaps (to_date(?,'dd/mm/yyyy')-interval '1' day,to_date(?,'dd/mm/yyyy')+interval '1' day) and status='Closed' and company_code=?";
	 
	public static String delcheck = ""
			+ "with a as (select max(todate) as maxdate,company_code as company from closing_account group by company_code) "
			+ "select count(*) from a where (to_date(?,'dd/mm/yyyy')) < maxdate and a.company=?";
	
	public static String rangeCheck = ""
			+ "select to_char(fromdate,'dd/mm/yyyy') as fromDate, to_char(todate,'dd/mm/yyyy') as toDate, cm.short_name as shortname, "
			+ "  c.company_code as companyCode from closing_account c "
			+ " inner join company_master  cm on  cm.company_code = c.company_code where c.company_code =? and todate=to_date(?,'dd/mm/yyyy')";
	
	public static  String maxdate = ""
			+ "select to_char(max(todate::date),'dd/mm/yyyy') from closing_account where company_code =?";

}
