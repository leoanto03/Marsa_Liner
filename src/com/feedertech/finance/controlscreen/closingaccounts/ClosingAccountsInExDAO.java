package com.feedertech.finance.controlscreen.closingaccounts;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface ClosingAccountsInExDAO {
	public List<ClosingAccountsInExBean> viewAccountdetalis(ClosingAccountsInExBean bean);

	public boolean saveList(ClosingAccountsInExBean bean);

	public List<ClosingAccountsInExBean> getClosingList();

	public boolean delete(String closingAccountCode);
	
	public List<SelectivityBean> groupHeadList();

	public boolean saveListNew(ClosingAccountsInExBean bean);
	
}
