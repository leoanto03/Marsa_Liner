package com.feedertech.finance.controlscreen.conscyclecosts;

import java.text.ParseException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;

@Transactional
@Service
public class ConsortiumCycleCostServiceImpl implements ConsortiumCycleCostService {

	@Autowired
	ConsortiumCycleCostDAO objConsortiumCycleCostDAO;

	@Override
	public ConsortiumCycleCostResultBean insert(ConsortiumCycleCostBean bean) {
	return objConsortiumCycleCostDAO.insert(bean);
		
	}

	@Override
	public ConsortiumCycleCostResultBean getData() {
		// TODO Auto-generated method stub
		return objConsortiumCycleCostDAO.getData();
	}

	@Override
	public ConsortiumCycleCostResultBean editData(String cyclenumber) {
		return objConsortiumCycleCostDAO.editData(cyclenumber);
	}

	@Override
	public ConsortiumCycleCostResultBean update(ConsortiumCycleCostBean bean) throws CustomException, ParseException {
		return objConsortiumCycleCostDAO.update(bean);
	}
	@Override
	public boolean deleteData(String subGrpAcctCode) throws Exception {
		return objConsortiumCycleCostDAO.deleteData(subGrpAcctCode);
	}
	 

}
