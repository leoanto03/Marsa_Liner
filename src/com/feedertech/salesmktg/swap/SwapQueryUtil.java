package com.feedertech.salesmktg.swap;


public class SwapQueryUtil {
	
	public static final String SELECT_SWAP_LIST_DTL = ""
			+ "select sh.month,sh.year,sd.vessel,sd.voyage,sd.swapqty as qty,sd.swaprate as rate from swaprob_quote sh join swaprob_quote_dtl sd on sd.swaprobquote=sh.swaprobquote "
			+ "			order by sh.swaprobquote";
	public static final String INSERT_SWR_MASTER = "insert into swaprob_quote"
			+ "(swaprobquote,month,year) "
			+ "values(:swapCode,:month,:year) ";
	
	public static final String UPDATE_LOAN_MASTER = "update loan_master set "
			+ "loan_ref_no=:loanRefNo,loan_amount=:loanAmount,start_dt=to_date(:startDate,'dd/mm/yyyy hh24:mi'),end_dt=to_date(:endDate,'dd/mm/yyyy hh24:mi') where "
			+ "loan_code=:loanCode";
	
	public static final String DELETE_LOAN_INTEREST_DTL = "delete from loan_intrest_dtl where loan_code=?";
	
	public static final String DELETE_LOAN_REPAYMENT_DTL = "delete from loan_repayment_dtl where loan_code=?";
	
	public static final String INSERT_DFR_REPAYMENT_DTL = "insert into loan_repayment_dtl(loan_code,repay_dt,repay_amt)"
			+ "values(?,to_date(?,'dd/mm/yyyy hh24:mi'),?)";
	
	public static final String INSERT_SWR_DTL = "insert into swaprob_quote_dtl "
			+ "(swaprobquote,vessel,voyage,swapqty,swaprate) "
			+ "values(?,?,?,?,?)";


	public static final String GENERATE_SWAPROB_CODE = "SELECT CASE WHEN MAX(swaprobquote) IS NULL THEN 'SWR00001'  ELSE 'SWR' || lpad(cast(cast((SUBSTRING(MAX(swaprobquote),4)) as int)+1 as text),5,'0') END As swapCode "
			+ "FROM swaprob_quote where swaprobquote like 'SWR%'";


	public static final String SELECT_LOAN_MASTER_BY_LOAN_CODE = "select loan_code loanCode,lm.company_code||'-'||c.short_name companyCode,"
			+ "loan_ref_no loanRefNo,round(loan_amount::numeric,2) loanAmount1,to_char(start_dt,'dd/mm/yyyy') startDate,to_char(end_dt,'dd/mm/yyyy') endDate  "
			+ "from loan_master lm inner join company_master c on lm.company_code=c.company_code where loan_code =?";


	public static final String SELECT_LOAN_INTEREST_BY_LOAN_CODE = "select loan_code loanCode,intrest_percentage "
			+ "interestPercentage,to_char(from_dt,'dd/mm/yyyy') interestFromDate,to_char(to_dt,'dd/mm/yyyy')  interestToDate  "
			+ "from loan_intrest_dtl where loan_code =?";

	
	public static final String SELECT_LOAN_REPAY_BY_LOAN_CODE = "select loan_code loanCode ,to_char(repay_dt,'dd/mm/yyyy') repaymentDate,repay_amt repaymentAmount from loan_repayment_dtl  where loan_code =?";
	
	public static final String GET_SERVICE_LIST=""
			+ "select distinct s.sector_code as id,s.sector_code as text from loading_summary ls inner join voyage v on v.voyage_id=ls.voyage_id "
			+ "inner join sector_master s on s.sector_code=v.sector_id "
			+ "where special in('DF','D/F') or billing_terms in('DF','D/F')";
	
	public static final String GET_Customer_LIST="select acct_head_code as id,mlo_name as text from mlo_master where mlo_active='Y'";
		
	
}

