package com.feedertech.finance.controlscreen.conscyclecosts;

import java.text.ParseException;

import com.feedertech.common.util.CustomException;


public interface ConsortiumCycleCostService {
	 
	public ConsortiumCycleCostResultBean insert(ConsortiumCycleCostBean bean);
	public ConsortiumCycleCostResultBean getData();
	public ConsortiumCycleCostResultBean editData(String cyclenumber);
	public ConsortiumCycleCostResultBean update(ConsortiumCycleCostBean bean) throws CustomException, ParseException;;
	public boolean deleteData(String subAcctHeadMstrCode) throws Exception;

}
