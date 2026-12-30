package com.feedertech.finance.transaction.approvals.ownerExpense;

import java.util.List;

public interface OwnersExpenseService {

	OwnersExpenseResultBean getOwnersExpenseList();

	OwnersExpenseResultBean saveOwnersExpenselist(OwnersExpenseResultBean objOwnersExpenseResultBean);

	OwnersExpenseResultBean getFilterList(String sType);

	List<OwnersExpenseBean> getDAlist();

	OwnersExpenseResultBean getUnAllocatedList(OwnersExpenseBean objOwnersExpenseBean);
	
	void excellexport(List<OwnersExpenseBean> list,String filepath, String fileNme);

}
