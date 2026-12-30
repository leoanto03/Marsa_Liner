package com.feedertech.finance.transaction.approvals.prepaidexpenses;

import java.util.List;
import java.util.Map;


public interface PrepaidExpensesDAO {

	PrepaidExpensesResultBean getListValue();

	PrepaidExpensesResultBean createJvForPrepaidExpenses(PrepaidExpensesResultBean prepaidExpensesBean);

	void prepaidExpenseAutoJV();
	
	List<Map<String, Object>> generateExcelExport();

}
