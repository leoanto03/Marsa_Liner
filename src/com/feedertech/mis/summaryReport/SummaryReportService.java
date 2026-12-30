package com.feedertech.mis.summaryReport;

import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

public interface SummaryReportService {

	public List<SelectivityBean> getVesselList(SummaryReportBean summaryBean);

	public List<SelectivityBean> getVoyageList(SummaryReportBean summaryBean);

	public List<SelectivityBean> getServiceList(SummaryReportBean summaryBean);

	public SummaryReportResultBean getMainReport(SummaryReportBean summaryBean);

	public List<SelectivityBean> getCompanyList(SummaryReportBean summaryBean);

	
	public boolean exportExcel(String sFilePath, SummaryReportBean summaryBean);

}
