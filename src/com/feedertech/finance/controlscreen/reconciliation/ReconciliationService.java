package com.feedertech.finance.controlscreen.reconciliation;

import java.util.List;


public interface ReconciliationService {

	List<Reconciliation> getList(Reconciliation reconciliation) throws Exception;

	boolean save(Reconciliation reconciliation) throws Exception;
	
}