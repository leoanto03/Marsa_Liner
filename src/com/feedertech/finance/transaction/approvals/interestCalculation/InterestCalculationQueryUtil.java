package com.feedertech.finance.transaction.approvals.interestCalculation;


public class InterestCalculationQueryUtil {

	public static final String GET_LOAN_INTERVAL ="select to_char(date_trunc('month', current_date::date - 1) :: date,'DD-MM-YYYY') as fromDate,"
			+ " to_char((date_trunc('month', current_date::date -1 ):: date+'1month'::interval-'1day'::interval)::date,'DD-MM-YYYY') as toDate";
	
	public static final String GET_LOAN_CURRENT_MONTH = "select loan_code as loanCode,company_code companyCode,loan_ref_no narration,to_char(from_dt,'DD-MM-YYYY') fromDate,to_char(to_dt,'DD-MM-YYYY') toDate , "
			+ "os_amt outStandingAmount,intrest_percentage interestPercentage,days dayCount,interest interestAmount "
			+ "from calculate_interest(to_date(?,'DD-MM-YYYY'),to_date(?,'DD-MM-YYYY'))";

	public static String ADD_INTEREST_CALCULATION_ENTRY ="INSERT INTO intrest_calculation_entry(loan_no,debit_code,credit_code,loanamount,intrest_amount,from_date,to_date, "
			+ "narration,currency_code,exchange_rate,is_approved,created_date,company_code,day_count,interest_percentage) values(?,?,?,?,?,to_date(?,'DD-MM-YYYY'),to_date(?,'DD-MM-YYYY'),?,?,?,?,now(),?,?,?)";

	public static String GET_LOAN_LIST="SELECT intrest_calc_id as interestCalculationId, loan_no as loanCode, debit_code debitCode, credit_code creditCode, "
			+ "loanamount outStandingAmount, intrest_amount interestAmount, to_char(from_date,'DD-MM-YYYY') as fromDate, "
			+ "to_char(to_date,'DD-MM-YYYY') as toDate,narration, currency_code currencyCode, exchange_rate exchangeRate, "
			+ "is_approved as isApproved, ic.created_date, ic.company_code as companyCode,cm.company_name as companyName,day_count as dayCount,interest_percentage as interestPercentage "
			+ "FROM intrest_calculation_entry ic left join company_master cm on cm.company_code=ic.company_code where is_approved ='N'";
	
	public static String UPDATE_STATUS_LOAN = " update intrest_calculation_entry set is_approved ='Y' where intrest_calc_id =? " ;
	
	public static final String ADD_JOURNAL_VOUCHER_HEADER = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?) ";
	

	public static final String ADD_JOURNAL_VOUCHER_DTL = " INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, "
			+ " COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,ASSET_CODE,LOAN_CODE)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	
	public static final String Excel = "SELECT intrest_calc_id as interestCalculationId, loan_no as loanCode, debit_code debitCode, credit_code creditCode, "
			+ "loanamount outStandingAmount, intrest_amount interestAmount, to_char(from_date,'DD-MM-YYYY') as fromDate, "
			+ "to_char(to_date,'DD-MM-YYYY') as toDate,narration, currency_code currencyCode, exchange_rate exchangeRate, "
			+ "is_approved as isApproved, ic.created_date, ic.company_code as companyCode,cm.company_name as companyName,day_count as dayCount,interest_percentage as interestPercentage "
			+ "FROM intrest_calculation_entry ic left join company_master cm on cm.company_code=ic.company_code where is_approved ='N'";
	
}
