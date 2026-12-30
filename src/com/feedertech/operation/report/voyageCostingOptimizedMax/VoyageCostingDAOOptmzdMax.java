package com.feedertech.operation.report.voyageCostingOptimizedMax;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;


public interface VoyageCostingDAOOptmzdMax {
	
	public String getService(String voyageid);

	public String getVslOperator(String voyageid);

	public List<VoyageCostingOptmzdMax> excelExport(String voyage) throws CustomException;

	public void insertValues(String vessel, String voyage, double hFo_Opening_Stock, double hGo_Opening_Stock, double fo_supply, double go_supply, double hFo_Closing_Stock,
			double hGo_Closing_Stock, double fOCONS, double dOCON, double charterHireCost, double opeartionalCost, double portCost, double maintotal, double totFOConsumptionRate,
			double totgOConsumptionRate,double totFOVLSConsumptionRate,double totgOLSConsumptionRate, String commenceDate, String completionDate, String charerHireCostPerDay, double jvCharterHire, 
			double clamount, double awrpamount,	double ewriamount, double kramount, double lohamount,double Agamount,double Cbamount,double miscamount,double FOVLSCONS,double DOLSCON, double bunkerFOVLSRate, double bunkerFOHSRate, double bunkerGORate, double bunkerGOLSRate, 
			double ittTotal, double bargingTotal, double lashUnlashTotal, double dardanellesTotal, double portChangeChargeTotal, double suezCanalTransitChargesTotal, 
			double reStowCostTotal, double reeferCostTotal, double hazardousSurchargeCostTotal, double lashingUnlashingCostTotal, double ittCostTotal, 
			double othersCostTotal, double reStowCostBudgetedTotal, double ittCostBudgetedTotal, double etsEmissionTradingSchemeTotal, double stateAgentEmptyMonitoringTotal, double reeferAllowanceCost );
	
	public void insert_RVC_Review_Values(String vessel, String voyage, String commenceDate, String completionDate, String estimateParam);
	
	public List getStatementOfFactsValues(String voyage) throws CustomException;

	public List getCharterOperationalValues(String voyage) throws CustomException;
	
	public String getVoyagePortRotation(String voyage) throws CustomException;

	public List<String> getIPAStevedoringlist();

	public List bunkergoSuppliedConsum(String fueltype,String voyage,String bunkerType) throws CustomException;

	public List getRVDaysValues(String voyage) throws CustomException;

	public VoyageCostingResultBeanOptmzdMax checkTdrApproved(String voyage);

	public List<Map<String, Object>> getoffhireDaysForCellComments(String voyage);

//	public List<Map<String, Object>> getCharterAmt(String voyage) throws CustomException;

	public List getTeusMtyLadenVal(String voyage) throws CustomException;

	public List<Map<String, Object>> getCharterOperationalValues(String voyage, String string);

	public List<Map<String, Object>> getCharterOperationalValuesProform(String voyage,String type) throws CustomException;

	public void insertValuesSummary(String vessel, String voyage,VoyageCostingOptmzdMax summary);
	
	public VoyageCostingOptmzdMax getrvcdetailsReviewed(String voyage) throws CustomException;

//	public List<Map<String, Object>> getCharterAmtForCellComments(String voyage)  throws CustomException;

	public String getPreviousVoyage(String voyage) throws CustomException;

	public List getVesselUtilizationValues(String voyage) throws CustomException;

	public List getPortPerformanceCostValues(String voyage) throws CustomException;

	public String getVesseArrivedDt(String voyage, String port) throws CustomException;

	public List<Map<String, Object>> getVoyageInsuranceDetails(String voyage);

	double getChinaPortCosts(String cost, String port, String portSeq, String voyage);

	public List getbunkerCostStockValues(String voyage) throws CustomException;
	
	public String getVesseSailedDt(String voyage, String port) throws CustomException;
	
	public String getVesseUnBerthedDt(String voyage, String port) throws CustomException;

	public String getPobDt(String voyage, String port) throws CustomException;

	public String getVesseBerthedDt(String voyage, String port) throws CustomException;

	public boolean checkOnHire(String voyage);

	public List getremarks(String voyage) throws CustomException;
	
	public List getPortCostingVal(String voyage) throws CustomException;

	public VoyageCostingOptmzdMax getrvcdetails(String voyage, String estimateParam) throws CustomException;

	public List getVoyageWiseCostProforma(String voyage) throws CustomException;

	public List bunkerCalcOPGoStock(String prePreviousVoy, String prevoyage) throws CustomException;

	public List bunkerCalcOPFoStock(String PreviousPrePrevoyage,String prePreviousVoy, String prevoyage) throws CustomException;
	
	public List bunkerCalcOPFoVlsStock(String PreviousPrePrevoyage,String prePreviousVoy, String prevoyage) throws CustomException;

	public List<Map<String, Object>> getOnHireFoValues(String voyage,String bunkerType) throws CustomException;

	public List getPreviousVoyFoValues(String voyage,String fueltype,String bunkerType) throws CustomException;

	public List<Map<String, Object>> getonHireFoValuesvoyNull(String voyage) throws CustomException;
	
	public List<Map<String, Object>> getonHireFoValuesvoyNullWithRowNum(String voyage, String completionDate,String fuelType,String bunkerType) throws CustomException;
	
	public List<Map<String, Object>> getonHireFoValuesvoyNullWithRowNum(String voyage,String completionDate) throws CustomException;
	
	public List<Map<String, Object>> getonHireGoValuesvoyNullWithRowNum(String voyage, String completionDate,String fuelType,String bunkerType) throws CustomException;
	
	public List<Map<String, Object>> getonHireGoValuesvoyNullWithRowNum(String voyage,String completionDate) throws CustomException;

	public List getPreviousVoyGoValues(String voyage,String fueltype,String bunkerType) throws CustomException;
	
	public List<Map<String, Object>> getOnHireGoValues(String voyage,String bunkerType) throws CustomException;

	public List bunkerCalcfoSupplied(String fueltype,String voyage,String bunkerType) throws CustomException;

	public List bunkerCalcgoSupplied(String fueltype,String voyage,String bunkerType) throws CustomException;

	public String getNextVoyage(String voyage) throws CustomException;

	public List bunkerfoSuppliedConsum(String fueltype,String voyage,String bunkerType) throws CustomException;

	public List generalInvoiceRevenueDetails(String voyage) throws CustomException;
	
	public boolean checkOffHire(String voyage);
 
	public double getAVTGOLSrate(String voyage);
	
	public double getAVTFOLSrate(String voyage);
	
	public double getAVTFOrate(String voyage);
	
	public double getAVTGOrate(String voyage);
	
	public List singleInvoiceRevenueDetails(String voyage) throws CustomException;

	public List phcInvoiceRevenueDetails(String voyage) throws CustomException;

	public List cnRevenueDetails(String voyage) throws CustomException;

	public List dnRevenueDetails(String voyage) throws CustomException;
	
	public List jvRevenueDetails(String voyage) throws CustomException;

	public List gettsthccostValues(String voyage) throws CustomException;
	
	public VoyageCostingResultBeanOptmzdMax checkRVCReviewVoyageApproval(String voyage, String estimateParam);

	public int checkIsAdhocService(String voyage);

	public List<Map<String, Object>> getbunkerCostStockValuesAdhoc(String voyage);
	
	public List<Map<String, Object>> getCharterAmt(String voyage, String refId) throws CustomException;
	
	public List<Map<String, Object>> getCharterAmtForCellComments(String voyage, String refId)  throws CustomException;

	public List<Map<String, Object>> bunkerfoSuppliedConsumdesc(String fuelType, String voyage, String string);

	public String getfirstVoyage(String vesselCode);
	
	double getMiscCost(String voyage, String port, String portSeq);

	//public VoyageCostingResultBeanOptmzd invoceamount(String voyage);

	public VoyageCostingResultBeanOptmzdMax notuesinvoice(String voyage);

	public String getVoyageClosingDelayReason(String voyage);

	public VoyageCostingResultBeanOptmzdMax BunkerConsumtionlist(String voyage);

	public int checkIsRepoService(String voyage);

	public double calcFoOPeningStock(String nxtvoyage, String voyage, boolean checkOnHire, double closingStockFOVLS,String string, String string2) throws Exception;

	double calcGoOPeningStock(String voyage, String prevoyage, boolean checkOnHire, double hGo_Opening_Stock,String fuelType, String bunkerType, String completionDate) throws Exception;

	List<Map<String, Object>> getOnHireGoValuesLatest(String voyage);

	List<Map<String, Object>> getOnHireFoValuesLatest(String voyage);

}
