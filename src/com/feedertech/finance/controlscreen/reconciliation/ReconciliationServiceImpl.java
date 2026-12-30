package com.feedertech.finance.controlscreen.reconciliation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReconciliationServiceImpl implements ReconciliationService {

	@Autowired
	ReconciliationDAO objReconciliation;
	
	@Override
	public List<Reconciliation> getList(Reconciliation reconciliation) throws Exception{
		return objReconciliation.getList(reconciliation);
	}

	@Override
	public boolean save(Reconciliation reconciliation) throws Exception {
		// TODO Auto-generated method stub
		return objReconciliation.save(reconciliation);
	}
	

}