package com.feedertech.danaos.portagebill;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.danaostosimamigration.DanaosToSimaMigrationBean;
import com.feedertech.danaos.lpo.DanaosLpoBean;

@Service
public class PortageBillServiceImpl implements PortageBillService {
	@Autowired
	PortageBillDAO portageBillDAO;

	@Override
	public List<DanaosToSimaMigrationBean> getLpoList() throws CustomException {
		return portageBillDAO.getLpoList();
	}

	@Override
	public DanaosLpoBean viewData(String lpoNo) throws CustomException {
		return portageBillDAO.viewData(lpoNo);
	}

	@Override
	@Transactional
	public PortageBillResultBean savePortageBill(DanaosToSimaMigrationBean danaosToSimaMigrationBeanLPO) throws CustomException, Exception {
		return portageBillDAO.savePortageBill(danaosToSimaMigrationBeanLPO);
	}

	
}
