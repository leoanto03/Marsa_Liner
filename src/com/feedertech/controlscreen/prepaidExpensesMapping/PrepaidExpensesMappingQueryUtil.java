package com.feedertech.controlscreen.prepaidExpensesMapping;


public class PrepaidExpensesMappingQueryUtil {

	public static final String GET_PREEXPCODE = "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||'-'||ACCT_HEAD_NAME as text from ACCOUNT_HEAD_MASTER where SUBGROUP_ACCT_CODE='1006' and"
			+ " ACCT_HEAD_CODE NOT IN (select PREPAID_EXP_CODE from PREPAID_EXPENSES_MAPPING)";
	
	public static final String GET_EXPCODE = "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||'-'||ACCT_HEAD_NAME as text from ACCOUNT_HEAD_MASTER where SUBGROUP_ACCT_CODE like '60%'  or SUBGROUP_ACCT_CODE like '50%' "
			+ "and  ACCT_HEAD_CODE NOT IN (select EXPENSE_CODE from PREPAID_EXPENSES_MAPPING)";

	public static final String INSERT_EXPCODE = "insert into PREPAID_EXPENSES_MAPPING (PREPAID_EXP_CODE,EXPENSE_CODE) values (?,?)";

	public static final String GET_LISTVALUE = "select PREPAID_EXP_CODE preExpCode,EXPENSE_CODE expCode,ahm.ACCT_HEAD_NAME preExpName,bhm.ACCT_HEAD_NAME expName from PREPAID_EXPENSES_MAPPING pem "
			+ "left join ACCOUNT_HEAD_MASTER ahm on pem.PREPAID_EXP_CODE=ahm.ACCT_HEAD_CODE left join ACCOUNT_HEAD_MASTER bhm on  pem.EXPENSE_CODE=bhm.ACCT_HEAD_CODE";

}
