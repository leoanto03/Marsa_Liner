package com.feedertech.master.territorySales;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;



public interface TerritorySalesDAO {
	
	// RegionToRegionexportExcelDAO
    
	public List<TerritorySummaryReport> RegionToRegionexportExcelDAO(TerritorySalesBean bean) throws Exception;
	
	public List<TerritorySummaryReport> CountryToRegionSummaryexportExcel(TerritorySalesBean bean) throws Exception;
	
	public List<TerritorySummaryReport> CountryTerritorySummaryexportExcel(TerritorySalesBean bean) throws Exception;
	
	public List<TerritorySummaryReport> LocationSummaryExportExcel(TerritorySalesBean bean) throws Exception;
	
	public List<TerritorySummaryReport> TerritorySummaryexportExcel(TerritorySalesBean bean) throws Exception;
	
	TerritorySalesResultBean getList(TerritorySalesBean bean);
	
	TerritorySalesResultBean getExcelDetails(TerritorySalesBean bean);
	
	public TerritorySalesBean insert(TerritorySalesBean bean) throws Exception;
	
	public TerritorySalesBean edit(String blNo) throws Exception;
	
	public TerritorySalesBean update(TerritorySalesBean bean) throws Exception;
	
	public TerritorySalesBean delete(String blNo);
	
	List<SelectivityBean> territoryList(String country);

	public HashMap getTerritoryPortCodePair(TerritorySalesBean tsbean);
	
	public List getTerritoryPortCode(String no);
	
	TerritorySalesResultBean getSummaryList(TerritorySalesBean bean);
	
	public List<TerritorySummaryReport> getTerritorSummaryReport(TerritorySalesBean bean);
	
	public List<TerritorySummaryReport> getLocationSummaryReport(TerritorySalesBean bean);
	
	public List<TerritorySummaryReport> getCountryTerritorySummaryReport(TerritorySalesBean bean);
	
	public List<TerritorySummaryReport> getCountryToRegionSummaryReport(TerritorySalesBean bean);
	
	public List<TerritorySummaryReport> getRegionToRegionSummaryReport(TerritorySalesBean bean);
	
	public LinkedHashMap getTerritorSummaryReport1(TerritorySalesBean bean);

	public TerritoryRevenueBean insertRev1(TerritoryRevenueBean bean);

	public TerritoryRevenueBean insertRev2(TerritoryRevenueBean bean);

	public TerritoryRevenueBean insertRev3(TerritoryRevenueBean bean);
	
	public TerritoryRevenueBean insertRev4(TerritoryRevenueBean bean);

	public TerritoryRevenueBean insertRev5(TerritoryRevenueBean bean);

	public TerritoryRevenueBean insertRev6(TerritoryRevenueBean bean);
	
	public TerritoryRevenueBean insertRev7(TerritoryRevenueBean bean);

	public TerritoryRevenueBean getTerritoryOutlookRevView(TerritoryRevenueBean bean);

	public TerritoryRevenueBean updateRevOutlook(TerritoryRevenueBean bean);

	public TerritoryRevenueBean insertFiles(String code, String originalFilename, String filepath,String pol,String seq,String fromDate,String toDate, String revMonth);
	
	public List<TerritoryRevenueBean> getFileList()  throws Exception;
	
	public List<TerritoryRevenueBean> getFileList1(TerritoryRevenueBean bean)  throws Exception;

	/***********************ALLOCATION*******************************/
	TerritorySalesResultBean getTerritoryAllocationList(TerritorySalesBean bean);

	TerritorySalesResultBean getTerritorycodePair(TerritorySalesBean bean);

	public TerritorySalesBean viewOutlook(TerritorySalesBean bean) throws Exception;
	
	public TerritorySalesBean getCount(TerritorySalesBean bean) throws Exception;
	
	public TerritorySalesBean getterritoryActList(TerritorySalesBean bean) throws Exception;
	
	public TerritorySalesBean saveTerritory(TerritorySalesBean bean) throws Exception;
	
	public TerritorySalesBean updatepreplanTerritory(TerritorySalesBean bean) throws Exception;

	
	public List<LocalDtlBean> territoryList1(String pol) throws Exception;
	
	public List<LocalDtlBean> territoryListCountry(String countrycode) throws Exception;

    public TerritorySalesBean editAllocation(String taCode) throws Exception;
    
    public TerritorySalesBean getTerritoryDetails(String taCode,String Territory_code) throws Exception;
    
    public TerritorySalesBean preplanviewTerritoryDetails(String taCode,String Territory_code) throws Exception;


    
    public TerritorySalesBean getTerritory_Allocation_code(String territoryCode) throws Exception;

    
    public TerritorySalesBean viewAllocation(String taCode) throws Exception;
	
	public TerritorySalesBean updateAllocation(TerritorySalesBean bean) throws Exception;
	
	public List<TerritorySalesBean> getTerritoryAllocationReport(TerritorySalesBean bean);
	
	public TerritorySalesBean getTerritoryAllocationAllReport(TerritorySalesBean bean) throws Exception;
	
	public List<TerritorySalesBean> territory(String pol,String terrcode) throws Exception;
	
	public TerritorySalesBean getTerritoryWiseReport(TerritorySalesBean bean) throws Exception;
	
	public TerritorySalesBean getTerritoryWiseReport1(TerritorySalesBean bean) throws Exception;
	
	public TerritorySalesBean getTerritoryWiseReportex(TerritorySalesBean bean,String terrcode) throws Exception;
	
	/******************************************************/
	public List<TerritorySummaryReport> getLocationSummaryReport2(TerritorySalesBean bean);
	
	public List<TerritorySummaryReport> LocationSummaryExportExcel2(TerritorySalesBean bean) throws Exception;

	public int getFileUploadCount(String fromDate, String toDate, String pol);

	public TerritoryRevenueBean insertFilesNew(String code, String filename, String filepath, String pol, String seq, String fromDate, String toDate, String month);

	public TerritorySalesBean deleteTerritory(String taCode);
	
	TerritorySalesResultBean getPODListForExcel(TerritorySalesBean bean);
 
	//Added 28/11/2023
	public TerritorySalesBean requestSave(TerritorySalesBean bean) throws Exception;
	
	public TerritorySalesBean getRequestVerify(TerritorySalesBean bean) throws Exception;
	
	public TerritorySalesBean getRequestDetails(TerritorySalesBean bean) throws Exception;

	public TerritorySalesBean approve(TerritorySalesBean bean) throws Exception;

	public TerritorySalesBean editCheck(String tsCode) throws Exception;


}
