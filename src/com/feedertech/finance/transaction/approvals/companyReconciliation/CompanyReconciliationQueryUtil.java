package com.feedertech.finance.transaction.approvals.companyReconciliation;


public class CompanyReconciliationQueryUtil {

	public static final String SELECT_GL_DTL = "select ledger_no ledgerNo,account_head accountHead,particulars,c.SHORT_NAME company,currency_code currency, "
			+ "conversion_rate exRate,debit bcDebit,credit bcCredit,local_debit tcDebit,"
			+ "local_credit tcCredit,allocated_amount allocatedAmount from general_ledger gl "
			+ "left join company_master c on gl.company_code=c.company_code "
			+ "where reconciliation_state is null and account_head=? ";

}
