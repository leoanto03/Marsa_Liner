package com.feedertech.mis.balanceToLoadReport;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.dashboardscreen.ChartBean;

public interface BalanceToLoadReportService {

	BalanceToLoadReportResultBean btlexport(String vessel, String voyage, String port, String filename, String slot);

	BalanceToLoadReportResultBean viewReport(String vessel, String voyage, String port, String slot);

	List<SelectivityBean> getServiceVoyageList(String serviceId);

	ChartBean getVoyageList(String vesselId, String serviceId);

}
