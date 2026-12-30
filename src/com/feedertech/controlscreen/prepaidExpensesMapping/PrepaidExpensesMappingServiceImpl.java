package com.feedertech.controlscreen.prepaidExpensesMapping;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PrepaidExpensesMappingServiceImpl implements PrepaidExpensesMappingService {
	@Autowired
	private PrepaidExpensesMappingDAO prepaidExpensesMappingDAO;

	@Override
	public PrepaidExpensesMappingResultBean getDropValue() {
		// TODO Auto-generated method stub
		return prepaidExpensesMappingDAO.getDropValue();
	}

	@Override
	public PrepaidExpensesMappingResultBean savePreExp(PrepaidExpensesMappingBean objPreExpMappingBean) {
		// TODO Auto-generated method stub
		return prepaidExpensesMappingDAO.savePreExp(objPreExpMappingBean);
	}

	@Override
	public PrepaidExpensesMappingResultBean getList() {
		// TODO Auto-generated method stub
		return prepaidExpensesMappingDAO.getList();
	}

}
