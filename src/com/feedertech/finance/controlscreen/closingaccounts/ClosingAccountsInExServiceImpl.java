package com.feedertech.finance.controlscreen.closingaccounts;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;

@Transactional
@Service
public class ClosingAccountsInExServiceImpl implements ClosingAccountsInExService {

	@Autowired
	ClosingAccountsInExDAO objClosingAccountsInExDAO;

	@Override
	public List<ClosingAccountsInExBean> viewAccountdetalis(ClosingAccountsInExBean bean) {
		return objClosingAccountsInExDAO.viewAccountdetalis(bean);
	}

	@Override
	public boolean saveList(ClosingAccountsInExBean bean) {
		return objClosingAccountsInExDAO.saveListNew(bean);
	}

	@Override
	public List<ClosingAccountsInExBean> getClosingList() {
		return objClosingAccountsInExDAO.getClosingList();
	}

	@Override
	public boolean delete(String closingAccountCode) {
		return objClosingAccountsInExDAO.delete(closingAccountCode);
	}

	@Override
	public List<SelectivityBean> groupHeadList(){
		return objClosingAccountsInExDAO.groupHeadList();
	}
	
}
