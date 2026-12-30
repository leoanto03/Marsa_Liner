package com.feedertech.danaos.cashtomaster;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.danaostosimamigration.DanaosToSimaMigrationBean;

public interface CashToMasterDAO {
	public List<DanaosToSimaMigrationBean> getLpoList() throws CustomException;

	public CashToMasterBean viewData(CashToMasterBean cashToMasterBean) throws CustomException;

	public CashToMasterResultBean saveCashToMaster(CashToMasterBean cashToMasterBean) throws CustomException, Exception;
	List<CashToMasterBean> getCashToMasterList() throws CustomException;

}
