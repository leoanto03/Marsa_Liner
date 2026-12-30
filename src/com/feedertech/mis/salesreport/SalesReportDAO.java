package com.feedertech.mis.salesreport;

import java.util.List;

public interface SalesReportDAO {
	public List<SalesReportBean> getBocData();

	public List<SalesReportBean> getVesselData(String formCode, String userId);

	public List<SalesReportBean> getVoyageData(String vessel);

	public List<SalesReportBean> getCustomerData();

	public List<SalesReportBean> getPortData();

	public List<SalesReportBean> getUserData();

	public List<SalesReportBean> getCompanyData();

	public List<SalesReportBean> getSectorData();

	public List<SalesReportBean> getSectorVoyageData(String sectorId);

	public List<SalesReportBean> getVesselSectorData(String vessel);

	public List<SalesReportBean> getBocCountData(String bocdat, String year, String sectora);

	public List<SalesReportBean> getActualProject(String vessel, String year, String sector);

	public List<SalesReportBean> getCostofvoyage(String vessel);

	public List<SalesReportBean> getVendorData();

	public List<SalesReportBean> getVesselPunctual(String vessel, String year);

	public List<SalesReportBean> getBunkerPunctual(String supplier, String year);

	public List<SalesReportBean> getChartHireCost(String vessel, String year);

	public List<SalesReportBean> getBunkerCost(String month, String year);

	public List<SalesReportBean> getPortandAgentCost(String month, String year, String vessel);

	public List<SalesReportBean> getMiscellaneCost(String month, String year, String vessel);

	public List<SalesReportBean> getBunkerCOnsumption(String month, String year, String vessel);

	public List<SalesReportBean> getPortStay(String month, String year, String vessel);

	public List<SalesReportBean> getBerthStay(String month, String year, String vessel);

	public List<SalesReportBean> getRoundVoyage(String month, String year, String vessel);

	public List<SalesReportBean> getNoOfMoves(String month, String year);

	public List<SalesReportBean> geNoofMoveVoyage();

	public List<SalesReportBean> getSpeed(String vessel, String sector, String year);

	public List<SalesReportBean> getBerthProd(String year, String vessel);

	public List<SalesReportBean> getCostPerTeu(String voyage, String year);

	public List<SalesReportBean> getPortToPortStay(String pol, String pod, String year, String customer);

	public List<SalesReportBean> getMloPortToPortStay(String customer, String pol, String pod, String year);

	public List<SalesReportBean> getRateandTeus(String customer, String pol, String pod, String fromdate, String todate);

	public List<SalesReportBean> getTeusUtilization(String vessel, String year);

	public List<SalesReportBean> getEWUtilization(String vessel, String year, String direction);

	public List<SalesReportBean> getCustomPerform(String company, String year);

	public List<SalesReportBean> getCustomSupport(String company, String year);

	public List<SalesReportBean> getBillPerformance(String user, String year);

	public List<SalesReportBean> getTdrPerformance(String company, String vessel, String year);

	public List<SalesReportBean> getflsPerformance(String company, String vessel, String year);

	public List<SalesReportBean> getflsApprovalUnlock(String year, String month, String approval, String unlock);

	public List<SalesReportBean> getIncomeAccountCode();

	public List<SalesReportBean> getExpenseAccountCode();

	public List<SalesReportBean> getIncomeData(String year, String month, String account);

	public List<SalesReportBean> getExPenseData(String year, String month, String account);

	public List<SalesReportBean> getScroing(String year, String month, String customer);

	public List<SalesReportBean> getTopTeus(String year, String month);

	public List<SalesReportBean> getFeetAvail(SalesReportBean ibean);

	public List<SalesReportBean> getCapacityAvail(SalesReportBean bean);

	public List<SalesReportBean> getLadenAvail(SalesReportBean bean);

	public List<SalesReportBean> getCostPerTeusMilaha(SalesReportBean bean);
}
