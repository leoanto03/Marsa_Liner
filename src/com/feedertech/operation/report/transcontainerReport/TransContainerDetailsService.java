package com.feedertech.operation.report.transcontainerReport;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public interface TransContainerDetailsService {
	public List<CommonUtilityBean> getVessel();

	public List<CommonUtilityBean> getVoyage(String vessel);

	public List<CommonUtilityBean> getVoyagePort(String voyage);

	public List<TransContainerDetailsBean> getData(TransContainerDetailsBean bean);

	public void excellexport(TransContainerDetailsResultBean lTransContainerDetailsBean, String filepath, String fileNme);

	public List<TransContainerDetailsBean> getTransTrace(TransContainerDetailsBean bean);
	
	public void getTransVolumeReport(TransContainerDetailsBean details, String filepath, String fileNme);

}
