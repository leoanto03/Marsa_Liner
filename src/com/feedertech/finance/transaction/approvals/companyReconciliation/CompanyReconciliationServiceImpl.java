package com.feedertech.finance.transaction.approvals.companyReconciliation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CompanyReconciliationServiceImpl implements CompanyReconciliationService{

	@Autowired
	CompanyReconciliationDAO companyReconciliationDAO;
	
	@Override
	public CompanyReconciliationResultBean getListOfGL(String companyCode) {
		// TODO Auto-generated method stub
		return companyReconciliationDAO.getListOfGL(companyCode);
	}

}
