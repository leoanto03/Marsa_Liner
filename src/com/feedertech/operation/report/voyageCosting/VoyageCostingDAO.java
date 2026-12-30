package com.feedertech.operation.report.voyageCosting;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;

public interface VoyageCostingDAO {

	public VoyageCostingResultBean getvessel(String formCode);

	public VoyageCostingResultBean getvoyage(String vesselId);
	
	public VoyageCostingResultBean getRvcRemarks(String voyage);
	
	public VoyageCostingResultBean updateRemarks(VoyageCosting objDisbursementInvoiceBean);

	public List<VoyageCosting> excelExport(String voyage) throws CustomException;

	public List getStatementOfFactsValues(String voyage) throws CustomException;
	
	public List getVoyageWiseCost(String fromDate,String  toDate, String service) throws CustomException;
	
	public List getPortRotation(String fromDate,String  toDate, String service, String vessel, String voyage) throws CustomException;
	
	public List getVoyageWiseCostProforma(String voyage) throws CustomException;
	
	public List getConsumptionCost(String voyage) throws CustomException;

	public List getRVDaysValues(String voyage) throws CustomException;

	public List getCharterOperationalValues(String voyage) throws CustomException;
	
	public List<Map<String, Object>> getCharterOperationalValuesProform(String voyage,String type) throws CustomException;
	
	public List<Map<String, Object>> getCharterOperationalValues(String voyage,String type) throws CustomException;

	public List getbunkerCostStockValues(String voyage) throws CustomException;

	public List getPortPerformanceCostValues(String voyage) throws CustomException;

	public List getTeusMtyLadenVal(String voyage) throws CustomException;

	public List getVesselUtilizationValues(String voyage) throws CustomException;

	public List getremarks(String voyage) throws CustomException;

	public List getPortCostingVal(String voyage) throws CustomException;

	public List calculateFoOPeningStock(String voyage) throws CustomException;

	public List calculateGoOPeningStock(String voyage) throws CustomException;

	public String getVesseSailedDt(String voyage, String port) throws CustomException;

	public String getVesseBerthedDt(String voyage, String port) throws CustomException;
	
	public String getPobDt(String voyage, String port) throws CustomException;

	public String getVesseUnBerthedDt(String voyage, String port) throws CustomException;

	public String getVesseArrivedDt(String voyage, String port) throws CustomException;

	public List singleInvoiceRevenueDetails(String voyage) throws CustomException;
	
	
	public List gettsthccostValues(String voyage) throws CustomException;


	public List generalInvoiceRevenueDetails(String voyage) throws CustomException;

	public List phcInvoiceRevenueDetails(String voyage) throws CustomException;

	public List cnRevenueDetails(String voyage) throws CustomException;

	public List dnRevenueDetails(String voyage) throws CustomException;

	public List jvRevenueDetails(String voyage) throws CustomException;

	public String getPreviousVoyage(String voyage) throws CustomException;

	public String getPreviousPreVoyage(String voyage) throws CustomException;

	public Double getPreVoyRateFo(String voyage) throws CustomException;

	public Double getFoRate(String voyage) throws CustomException;

	public Double getPreVoyRateGo(String voyage) throws CustomException;

	public Double getGoRate(String voyage) throws CustomException;

	public List bunkerFoOPeningStock(String voyage) throws CustomException;

	public List bunkerGoOPeningStock(String voyage) throws CustomException;

	public List bunkerFoSupplied(String voyage) throws CustomException;

	public List bunkerGoSupplied(String voyage) throws CustomException;

	public List getSuppliedPresentVoyRateFo(String voyage) throws CustomException;

	public List getSuppliedPresentVoyRateGo(String voyage) throws CustomException;

	public List bunkerCalcOPFoStock(String PreviousPrePrevoyage,String prePreviousVoy, String prevoyage) throws CustomException;

	public List bunkerCalcOPGoStock(String prePreviousVoy, String prevoyage) throws CustomException;

	public List bunkerCalcfoSupplied(String fueltype,String voyage,String bunkerType) throws CustomException;

	public List bunkerCalcgoSupplied(String fueltype,String voyage,String bunkerType) throws CustomException;

	public List bunkerfoSuppliedConsum(String fueltype,String voyage,String bunkerType) throws CustomException;

	public List bunkergoSuppliedConsum(String fueltype,String voyage,String bunkerType) throws CustomException;

	public List getPreviousPreFoValues(String voyage) throws CustomException;

	public List getPreviousVoyFoValues(String voyage,String fueltype,String bunkerType) throws CustomException;

	public List getPreviousPreGoValues(String voyage) throws CustomException;

	public List getPreviousVoyGoValues(String voyage,String fueltype,String bunkerType) throws CustomException;

	public List<PortTariffDetailsBean> getPortDetails(String voyageCode, String vesselCode);

	public List<Map<String, Object>> getCharterAmt(String voyage) throws CustomException;
	
	public List<Map<String, Object>> getCharterAmtForCellComments(String voyage)  throws CustomException;

	public boolean checkOnHire(String voyage);
	
	public boolean checkOffHire(String voyage);

	public List<Map<String, Object>> getOnHireFoValues(String voyage,String bunkerType) throws CustomException;

	public List<Map<String, Object>> getonHireFoValuesvoyNull(String voyage) throws CustomException;
	
	public List<Map<String, Object>> getonHireFoValuesvoyNullWithRowNum(String voyage, String completionDate,String fuelType,String bunkerType) throws CustomException;
	
	public List<Map<String, Object>> getonHireFoValuesvoyNullWithRowNum(String voyage,String completionDate) throws CustomException;
	
	public List<Map<String, Object>> getonHireGoValuesvoyNullWithRowNum(String voyage, String completionDate,String fuelType,String bunkerType) throws CustomException;
	
	public List<Map<String, Object>> getonHireGoValuesvoyNullWithRowNum(String voyage,String completionDate) throws CustomException;

	public List<Map<String, Object>> getOnHireGoValues(String voyage,String bunkerType) throws CustomException;

	public List<Map<String, Object>> getonHireGoValuesvoyNull(String voyage) throws CustomException;
	
	public List<Map<String, Object>> getThcUQRCost(String voyage);
	
	public List<Map<String, Object>> getOnHireFoValuesLatest(String voyage);
	
	public List<Map<String, Object>> getOnHireGoValuesLatest(String voyage);

	public void insertValues(String vessel, String voyage, double hFo_Opening_Stock, double hGo_Opening_Stock, double fo_supply, double go_supply, double hFo_Closing_Stock,
			double hGo_Closing_Stock, double fOCONS, double dOCON, double charterHireCost, double opeartionalCost, double portCost, double maintotal, double totFOConsumptionRate,
			double totgOConsumptionRate,double totFOVLSConsumptionRate,double totgOLSConsumptionRate, String commenceDate, String completionDate, String charerHireCostPerDay, double jvCharterHire, 
			double clamount, double awrpamount,	double ewriamount, double kramount, double lohamount,double Agamount,double Cbamount,double miscamount,double FOVLSCONS,double DOLSCON, double bunkerFOVLSRate, double bunkerFOHSRate, double bunkerGORate, double bunkerGOLSRate );
	
	public void insert_RVC_Review_Values(String vessel, String voyage, String commenceDate, String completionDate);
	
	public void insertValuesSummary(String vessel, String voyage,VoyageCosting bean);

	public VoyageCostingResultBean checkNextVoyageArrivalReport(String voyage);
	
	public VoyageCostingResultBean checkRVCReviewVoyageApproval(String voyage);
	
	public VoyageCostingResultBean getPendingWPRVoyageCosting(String voyage);


	public List<Map<String, Object>> getoffhireDaysForCellComments(String voyage);
	public List<Map<String, Object>> getVoyageInsuranceDetails(String voyage);

	public VoyageCostingResultBean checkTdrApproved(String voyage);

	public VoyageCostingResultBean getvoyageListNew(String vesselId);

	public String getService(String voyageid);

	public String getVslOperator(String voyageid);

	double getChinaPortCosts(String cost, String port, String portSeq, String voyage);
	
	public List<VoyageCosting> terminalStevedore(VoyageCosting objVoyageCosting);
	
	public List<VoyageCosting> terminalStevedore1(String voyageCode, String port);
	public List<VoyageCosting> tallyList(VoyageCosting objVoyageCosting);
	public List<VoyageCosting> agencycrc(VoyageCosting objVoyageCosting);
	public List<VoyageCosting> lashing(VoyageCosting objVoyageCosting);
	public List<VoyageCosting> additionalChargelist(VoyageCosting objVoyageCosting);
	public List<VoyageCosting> additionalChargelistChina(VoyageCosting objVoyageCosting);
	
	public String getNextVoyage(String voyage) throws CustomException;
	
	public String getVoyagePortRotation(String voyage) throws CustomException;
	
	public VoyageCostingResultBean updateRVCReviewHOD(VoyageCosting objVoyageCosting) throws CustomException;
	
	public VoyageCostingResultBean updateRVCReviewCapt(VoyageCosting objVoyageCosting) throws CustomException;
	
	public VoyageCostingResultBean approveVoyage(VoyageCosting objVoyageCosting) throws CustomException;

	public VoyageCosting getrvcdetails(String voyage) throws CustomException;

	public VoyageCosting getrvcdetailsReviewed(String voyage) throws CustomException;
	
	public List<String> getIPAStevedoringlist();
	
    public double getAVTGOLSrate(String voyage);
	
	public double getAVTFOLSrate(String voyage);
	
	public double getAVTFOrate(String voyage);
	
	public double getAVTGOrate(String voyage);

	public VoyageCostingResultBean getChartValues(String fromDate, String toDate, String service, String vessel, String voyage);

	public VoyageCostingResultBean getSearchValues(String fromDate, String toDate, String service, String vessel, String voyage);
	
	public VoyageCostingResultBean getCostDetails(String voyageId) throws Exception;
	
	public VoyageCostingResultBean getButtonUserRights();

	public List<VoyageCosting> getRvcVoyageCloseList();
		
}
