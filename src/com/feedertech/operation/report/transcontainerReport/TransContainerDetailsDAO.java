package com.feedertech.operation.report.transcontainerReport;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public interface TransContainerDetailsDAO {
	public List<CommonUtilityBean> getVessel();

	public List<CommonUtilityBean> getVoyage(String vessel);

	public List<CommonUtilityBean> getVoyagePort(String voyage);

	public List<TransContainerDetailsBean> getData(TransContainerDetailsBean bean);

	public List<TransContainerDetailsBean> getTransTrace(TransContainerDetailsBean bean);
	
	public List<TransVolumeReportBean> getTransVolumeReport(TransContainerDetailsBean bean);

}
