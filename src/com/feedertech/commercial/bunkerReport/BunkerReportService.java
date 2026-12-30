package com.feedertech.commercial.bunkerReport;

import java.util.List;

import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public interface BunkerReportService {

	public List<BunkerReportBean> getBunkerCostList(List<ReportHeaderBean> reportHeaderList,String year);

	public List<BunkerReportBean> getBunkerQtyList(List<ReportHeaderBean> reportHeaderList,String year);

	public List<BunkerReportBean> getBunkerPlattsRateValues(String year,String port);
	
	public List<BunkerReportBean> getBunkerRegionReportValues(String year, String bunkerType);
	
	public List<BunkerReportBean> getBunkerRegionReportRateValues(String year, String bunkerType);
	
	public ChartBean getFoBunkerRptValues(String year, String bunkerType);
	
	public ChartBean getBunkerRateGarphValues(String year,String port,String portIsoCode, String bunkerType);

	public ChartBean getBunkerRateSupplierWise(String year, String bunkerType);

	public ChartBean getBunkerQtySupplierWise(String year, String bunkerType);

	public ChartBean bunkerVesselReportGraphVal(BunkerReportBean bunkerReportBean);

	public ChartBean bunkerVesselFoRateGraph(BunkerReportBean bunkerReportBean);

	public ChartBean bunkerVesselRateGraph(BunkerReportBean bunkerReportBean);
	
	boolean exportRegionWiseBunkerForQty(String exportFilesPath, String year, String bunkerType);
	
	boolean exportRegionWiseBunkerForUSD(String exportFilesPath, String year, String bunkerType);

	public BunkerReportResultBean getvessel(String formCode);

	public ChartBean bunkerConsumptionValues(BunkerReportBean bunkerReportBean);
}

