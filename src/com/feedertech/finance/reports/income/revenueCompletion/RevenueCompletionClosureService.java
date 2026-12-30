package com.feedertech.finance.reports.income.revenueCompletion;

import java.util.List;

public interface RevenueCompletionClosureService {
	public List<RevenueCompletionClosureBean> getVesselData();

	public List<RevenueCompletionClosureBean> getVoyageData(String vessel);

	public List<RevenueCompletionClosureBean> getPortData(String voyage);

	public List<RevenueCompletionClosureBean> getServiceData();

	public List<RevenueCompletionClosureBean> getSlotData();

	public List<RevenueCompletionClosureBean> getAddData(RevenueCompletionClosureBean ibean);

	public boolean insertData(List<RevenueCompletionClosureBean> bean);

	public List<RevenueCompletionClosureBean> getEditData(RevenueCompletionClosureBean ibean);

	public List<RevenueCompletionClosureBean> getViewData(RevenueCompletionClosureBean ibean);

	public void excellexport(RevenueCompletionClosureResultBean objWholeData, String filepath, String fileNme);
}
