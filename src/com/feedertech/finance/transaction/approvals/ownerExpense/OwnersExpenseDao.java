package com.feedertech.finance.transaction.approvals.ownerExpense;

import java.util.List;
import java.util.Map;

public interface OwnersExpenseDao {

	OwnersExpenseResultBean getOwnersExpenseList();

	OwnersExpenseResultBean saveOwnersExpenselist(OwnersExpenseResultBean objOwnersExpenseResultBean);

	OwnersExpenseResultBean getFilterList(String sType);

	List<OwnersExpenseBean> getDAlist();
	
	List<Map<String, Object>> generateExcelExport();

	OwnersExpenseResultBean getUnAllocatedList(OwnersExpenseBean objOwnersExpenseBean);

}
