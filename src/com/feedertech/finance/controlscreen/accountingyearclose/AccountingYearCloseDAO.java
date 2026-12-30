package com.feedertech.finance.controlscreen.accountingyearclose;

import java.util.List;

public interface AccountingYearCloseDAO {

	AccountingYearCloseResultBean save(AccountingYearCloseBean objAccountingYearCloseBean);
	
	public List<AccountingYearCloseBean> getList();
	
	public AccountingYearCloseResultBean update(AccountingYearCloseBean objAccountingYearCloseBean);


}
