package com.feedertech.finance.transaction.approvals.prepaidexpenses;

import java.util.List;




public interface PrepaidExpensesService {

	PrepaidExpensesResultBean getListValue();

	PrepaidExpensesResultBean createJvForPrepaidExpenses(PrepaidExpensesResultBean prepaidExpensesBean);

	void prepaidExpenseAutoJV();
	
	void excellexport(List<PrepaidExpensesBean> list,String filepath, String fileNme);

}
