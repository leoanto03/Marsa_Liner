package com.feedertech.salesmktg.stackcost;

import java.util.List;
import java.util.Map;

public interface StackCostDAO {

	List<StackCostBean> viewData(int limit, int offset) throws Exception;

	public StackCostResultBean addStackCost(StackCostBean objCurrencyBean, String userId) throws Exception;

	List getCustomerList();

	StackCostBean editStackCost(String stackCostId);

	boolean updateStackCost(StackCostBean bean, String userId);

	StackCostResultBean delete(String stackCostId);
	
	List<Map<String, Object>> generateExcelExport();

	public boolean deactivate(StackCostBean bean, String userId);

	public List<StackCostBean> getMailId(String userId);

	public String getText(String MloorPayer);

}
