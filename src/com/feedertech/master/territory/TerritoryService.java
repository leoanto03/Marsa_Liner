package com.feedertech.master.territory;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;






public interface TerritoryService {

	TerritoryResultBean insertTerritory(TerritoryBean bean);

	TerritoryResultBean getList(TerritoryBean bean);

	public String getExportExcel(TerritoryBean bean, String exportFilesPath);

	TerritoryResultBean edit(String territoryCode);

	TerritoryResultBean delete(String territoryCode);
	
	TerritoryResultBean delete1(String territoryPerson, String territoryCode);

	TerritoryResultBean update(TerritoryBean bean);

	TerritoryResultBean changesalesperson(TerritoryBean bean);

	List<TerritoryBean> getTerritoryList(String territoryHead);

	List<TerritoryBean> getTerritoryHead(String region);

	List<TerritoryBean> getTerritorySales(String territoryCode);

	List<TerritoryBean> getSalesPerson(String salesPerson, String year, String month, String territoryCode, String type,String location);

	List<TerritoryBean> getSalesPersonInactiveCust(String salesPerson, String year, String month, String territoryCode, String type);

	List<SelectivityBean> countryList(String region);

	List<SelectivityBean> territoryList(String country);

	TerritoryResultBean meetingDetails(String customerCode);

	TerritoryResultBean salesPersonlist();

	List<SelectivityBean> portList(String country);

	List<SelectivityBean> containercountryList(String region);

	List<SelectivityBean> budgetComparisonCountry(String region);

	List<TerritoryBean> getTerritoryHeadCoun(String country,String region);

	List<TerritoryBean> getTerritoryCodeHead(String terriCode);

	List<TerritoryBean> custListSalesPers(String salesPerson);

	boolean ExportExcel(TerritoryBean bean, String exportFilesPath)throws Exception;

	List<TerritoryBean> getSalesPersonCoun(String salesPerson, String year, String month, String type, String country);

	List<TerritoryBean> getSalesPersonReg(String salesPerson, String year, String month, String type, String region);
	
	List<TerritoryBean> getSalesPersonCounInactiveCust(String salesPerson, String year, String month, String type, String country);

	List<TerritoryBean> getSalesPersonRegInactiveCust(String salesPerson, String year, String month, String type, String region);

	TerritoryResultBean salesPersonTerritorylist(String country);

	TerritoryResultBean salesPersonLocationlist(String location, String country);

	TerritoryResultBean salesPersonHeadTerritorylist(String country);

	TerritoryResultBean getportList(String region, String country);

	List<TerritoryBean> getTerritoryCodeBaseLoc(String locationcode, String propCode);

	List<SelectivityBean> territoryLocation(String location);
	
	List<SelectivityBean> customerBasedOnTerri(String territoryCode);
	
	List<SelectivityBean> customer(String customerName);

	List<TerritoryBean> getlocationTerrHead(String territoryHead, String propCode);

	List<TerritoryBean> getSalesPersonOutlook(String salesPerson, String year, String month);

	List<SelectivityBean> territoryListNew(String polregion);
	
	TerritoryResultBean getTerritoryCode(String location);
	
	TerritoryResultBean getLocationCategory(String location);
	
	TerritoryResultBean getListTerritoryUsers(TerritoryBean bean);
	
	TerritoryResultBean getAgentLocList(TerritoryBean bean);
	
	TerritoryResultBean countryListProperty(TerritoryBean bean);
	
	List<TerritoryBean> getTerritoryHeadCounProperty(String country,String region, String userId);
	
	TerritoryResultBean regList(TerritoryBean bean);
	
	List<TerritoryBean> getTerritoryHeadCounNew(String country,String region);

	List<TerritoryBean> getSalesPersonACTcus(String salesPerson, String year, String month, String territoryCode,
			String type);

	TerritoryResultBean getListTerritoryUsersMob(TerritoryBean bean);

	TerritoryResultBean regListMob(TerritoryBean bean);
	
	List<SelectivityBean> allCountryList(String region);

	TerritoryResultBean getportListRRR(String region);

	TerritoryResultBean getportListNew(String region, String country);

}
