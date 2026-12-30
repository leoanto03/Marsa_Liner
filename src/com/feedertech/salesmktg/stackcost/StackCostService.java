package com.feedertech.salesmktg.stackcost;

import java.util.List;

public interface StackCostService {

	List<StackCostBean> viewData(int limit, int offset) throws Exception;

	public StackCostResultBean save(StackCostBean bean, String userId) throws Exception;

	List getcustomerList();

	public boolean update(StackCostBean bean, String userId);

	StackCostResultBean delete(String stackCostId);

	StackCostBean editStackCost(String stackCostId);


	void excellexport(String filepath, String fileNme);

	public boolean deactivate(StackCostBean bean, String userId);

	public void sendMail(StackCostBean bean, String userId) throws Exception;

}
