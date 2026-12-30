package com.feedertech.commercial.bunkerReport;

import java.text.ParseException;
import java.util.List;

import com.feedertech.dashboardscreen.ChartBean;

public interface BunkerReportDao {

	public List<BunkerReportBean> getBunkerCostList(String selectQuery, String groupByQuery, String orderByQuery, String totalSelectQuery,
			String totalGroupByQuery, String totalSelectOuter,String pivotQuery,String year);

	public List<BunkerReportBean> getBunkerQuantityList(String selectQuery, String groupByQuery, String orderByQuery, String whereQuery,
			String totalSelectQuery, String totalGroupByQuery, String totalOuterSelect,String pivotQuery,String year);

	public List<BunkerReportBean> getBunkerPlattsRateValues(String year, String port);

	List<BunkerReportBean> getBunkerRegionReportValues(String year, String bunkerType);
	
	List<BunkerReportBean> getBunkerRegionReportRateValues(String year, String bunkerType);
	
	public ChartBean getFoBunkerRptValues(String year, String bunkerType) throws ParseException;
	
	public ChartBean getBunkerRateGarphValues(String year,String port,String portIsoCode, String bunkerType)throws ParseException;

	public ChartBean getBunkerRateSupplierWise(String year, String bunkerType) throws ParseException;

	public ChartBean getBunkerQtySupplierWise(String year, String bunkerType) throws ParseException;

	public ChartBean bunkerVesselReportGraphVal(BunkerReportBean bunkerReportBean)throws ParseException;

	public ChartBean bunkerVesselFoRateGraph(BunkerReportBean bunkerReportBean)throws ParseException;

	public ChartBean bunkerVesselRateGraph(BunkerReportBean bunkerReportBean)throws ParseException;

	public BunkerReportResultBean getvessel(String formCode);

	public ChartBean bunkerConsumptionValues(BunkerReportBean bunkerReportBean) ;

	
}
