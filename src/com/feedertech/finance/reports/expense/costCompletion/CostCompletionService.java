package com.feedertech.finance.reports.expense.costCompletion;

import java.text.ParseException;
import java.util.List;

public interface CostCompletionService {

	List<CostCompletionBean> getList(CostCompletionBean objBean);

	CostCompletionResultBean closeProvision(CostCompletionBean objBean) throws ParseException;

	CostCompletionResultBean saveRemarks(CostCompletionBean objBean);

	List<CostCompletionBean> getBreakUp(CostCompletionBean objBean);

	CostCompletionResultBean voyageHide(CostCompletionBean objBean);

	List<CostCompletionBean> getBalanceList(CostCompletionBean objBean);

	CostCompletionResultBean getBrkList(CostCompletionBean objBean);

}
