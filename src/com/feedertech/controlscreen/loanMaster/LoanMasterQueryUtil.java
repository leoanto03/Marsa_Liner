package com.feedertech.controlscreen.loanMaster;

public class LoanMasterQueryUtil {
	
	public static final String SELECT_LOAN_MASTER_DTL = "select lm.loan_code loanCode,c.short_name companyName,loan_ref_no loanRefNo,round(loan_amount::numeric,2) loanAmount1,to_char(start_dt,'dd/mm/yyyy') startDate,to_char(end_dt,'dd/mm/yyyy') endDate "
			+ " from loan_master lm inner join company_master c on lm.company_code=c.company_code";


	public static final String INSERT_LOAN_MASTER = "insert into loan_master"
			+ "(loan_code,company_code,loan_ref_no,loan_amount,start_dt,end_dt) "
			+ "values(:loanCode,:companyCode,:loanRefNo,:loanAmount,to_date(:startDate,'dd/mm/yyyy hh24:mi'),to_date(:endDate,'dd/mm/yyyy hh24:mi')) ";
	
	public static final String UPDATE_LOAN_MASTER = "update loan_master set "
			+ "loan_ref_no=:loanRefNo,loan_amount=:loanAmount,start_dt=to_date(:startDate,'dd/mm/yyyy hh24:mi'),end_dt=to_date(:endDate,'dd/mm/yyyy hh24:mi') where "
			+ "loan_code=:loanCode";
	
	public static final String DELETE_LOAN_INTEREST_DTL = "delete from loan_intrest_dtl where loan_code=?";
	
	public static final String DELETE_LOAN_REPAYMENT_DTL = "delete from loan_repayment_dtl where loan_code=?";
	
	public static final String INSERT_LOAN_REPAYMENT_DTL = "insert into loan_repayment_dtl(loan_code,repay_dt,repay_amt)"
			+ "values(?,to_date(?,'dd/mm/yyyy hh24:mi'),?)";
	
	public static final String INSERT_LOAN_INTEREST_DTL = "insert into loan_intrest_dtl "
			+ "(loan_code,intrest_percentage,from_dt,to_dt) "
			+ "values(?,?,to_date(?,'dd/mm/yyyy hh24:mi'),to_date(?,'dd/mm/yyyy hh24:mi'))";


	public static final String GENERATE_LOAN_CODE = "SELECT CASE WHEN MAX(loan_code) IS NULL THEN 'LM00001'  ELSE 'LM' || lpad(cast(cast((SUBSTRING(MAX(loan_code),3)) as int)+1 as text),5,'0') END As loanCode "
			+ "FROM loan_master where loan_code like 'LM%'";


	public static final String SELECT_LOAN_MASTER_BY_LOAN_CODE = "select loan_code loanCode,lm.company_code||'-'||c.short_name companyCode,"
			+ "loan_ref_no loanRefNo,round(loan_amount::numeric,2) loanAmount1,to_char(start_dt,'dd/mm/yyyy') startDate,to_char(end_dt,'dd/mm/yyyy') endDate  "
			+ "from loan_master lm inner join company_master c on lm.company_code=c.company_code where loan_code =?";


	public static final String SELECT_LOAN_INTEREST_BY_LOAN_CODE = "select loan_code loanCode,intrest_percentage "
			+ "interestPercentage,to_char(from_dt,'dd/mm/yyyy') interestFromDate,to_char(to_dt,'dd/mm/yyyy')  interestToDate  "
			+ "from loan_intrest_dtl where loan_code =?";

	
	public static final String SELECT_LOAN_REPAY_BY_LOAN_CODE = "select loan_code loanCode ,to_char(repay_dt,'dd/mm/yyyy') repaymentDate,repay_amt repaymentAmount from loan_repayment_dtl  where loan_code =?";
	
}
