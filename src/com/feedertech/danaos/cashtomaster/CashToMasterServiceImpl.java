package com.feedertech.danaos.cashtomaster;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.danaostosimamigration.DanaosToSimaMigrationBean;

@Service
public class CashToMasterServiceImpl implements CashToMasterService {
	@Autowired
	CashToMasterDAO cashToMasterDAO;

	@Override
	public List<DanaosToSimaMigrationBean> getLpoList() throws CustomException {
		return cashToMasterDAO.getLpoList();
	}

	@Override
	public CashToMasterBean viewData(CashToMasterBean cashToMasterBean) throws CustomException {
		return cashToMasterDAO.viewData(cashToMasterBean);
	}

	

	@Override
	public List<CashToMasterBean> getCashToMasterList() throws CustomException {
		return cashToMasterDAO.getCashToMasterList();
	}

	@Override
	@Transactional
	public CashToMasterResultBean saveCashToMaster(CashToMasterBean cashToMasterBean) throws CustomException, Exception{
		return cashToMasterDAO.saveCashToMaster(cashToMasterBean);
	}

	
}
