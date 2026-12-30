package com.feedertech.salesmktg.reportBuilder;

import java.util.List;

import com.feedertech.commercial.chartering.charterReport.CharterHireReportBean;
import com.feedertech.common.util.CustomException;

public interface ReportBuilderService {
	public List<ReportBuilderBean> getVesselData(String formCode);

	public List<ReportBuilderBean> getVoyageData(String vessel);

	public List<ReportBuilderBean> getLocationData();

	public List<ReportBuilderBean> getActivityData();

	public List<ReportBuilderBean> getPortData();

	public List<ReportBuilderBean> getCostCenterData();

	public List<ReportBuilderBean> getServiceData();

	public List<ReportBuilderBean> getSlotData();

	public List<ReportBuilderBean> getCustomerData();

	public List<ReportBuilderBean> viewReport(ReportBuilderBean reportBuilderBean);

	public	List<ReportBuilderBean> getList(ReportBuilderBean list) throws CustomException;

	void excellExport(List<CharterHireReportBean> reportBuilderBeanList, CharterHireReportBean reportBuilderBean, String filePath);

	void excellExportNew(List<ReportBuilderBean> reportBuilderBeanList, ReportBuilderBean reportBuilderBean, String filePath);
	
}
