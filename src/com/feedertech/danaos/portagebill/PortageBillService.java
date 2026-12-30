package com.feedertech.danaos.portagebill;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.danaostosimamigration.DanaosToSimaMigrationBean;
import com.feedertech.danaos.lpo.DanaosLpoBean;

public interface PortageBillService {
	public List<DanaosToSimaMigrationBean> getLpoList() throws CustomException;
	public DanaosLpoBean viewData(String lpoNo) throws CustomException;
	public PortageBillResultBean savePortageBill(DanaosToSimaMigrationBean danaosToSimaMigrationBeanLPO) throws CustomException, Exception;
}
