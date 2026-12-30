package com.feedertech.finance.controlscreen.accountingyearclose;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountingYearCloseServiceImpl implements AccountingYearCloseService {

	@Autowired
	AccountingYearCloseDAO objAccountingYearCloseDAO;

	@Override
	public AccountingYearCloseResultBean save(AccountingYearCloseBean objAccountingYearCloseBean) {
		// TODO Auto-generated method stub
		return objAccountingYearCloseDAO.save(objAccountingYearCloseBean);
	}

	@Override
	public List<AccountingYearCloseBean> getList() {
		// TODO Auto-generated method stub
		return objAccountingYearCloseDAO.getList();
	}
	
	@Override
	public AccountingYearCloseResultBean update(AccountingYearCloseBean objAccountingYearCloseBean) {
		// TODO Auto-generated method stub
		return objAccountingYearCloseDAO.update(objAccountingYearCloseBean);
	}

	/*@Override
	public boolean update(AccountingYearCloseBean objAccountingYearCloseBean) {
		// TODO Auto-generated method stub
		return objAccountingYearCloseDAO.update(objAccountingYearCloseBean);
	}*/
	
	
}
