package com.feedertech.operation.report.transcontainerCost;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public interface TransContainerCostService {
	public List<CommonUtilityBean> getVessel();

	public List<CommonUtilityBean> getVoyage(String vessel);

	public List<CommonUtilityBean> getVoyagePort(String voyage);

	public List<TransContainerCostBean> getData(TransContainerCostBean bean);

	public boolean insertData(List<TransContainerCostBean> list);

	public boolean approveData(List<TransContainerCostBean> getlTransContainerDetailsBean);

	public void excellexport(TransContainerCostResultBean lTransContainerDetailsBean, String filepath, String fileNme);
	
	public List<CommonUtilityBean> getVoyagePortIso(String voyage);

}
