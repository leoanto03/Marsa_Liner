package com.feedertech.finance.controlscreen.accountingyearclose;

import java.util.List;

public interface AccountingYearCloseService {

	AccountingYearCloseResultBean save(AccountingYearCloseBean objAccountingYearCloseBean);
	public List<AccountingYearCloseBean> getList();
	
	//public boolean update(AccountingYearCloseBean objAccountingYearCloseBean);
	
	public AccountingYearCloseResultBean update(AccountingYearCloseBean objAccountingYearCloseBean);

}
