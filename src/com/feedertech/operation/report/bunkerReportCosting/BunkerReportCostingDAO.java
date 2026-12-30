package com.feedertech.operation.report.bunkerReportCosting;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;


public interface BunkerReportCostingDAO {

	public BunkerReportCostingResultBean getvessel(String formCode);

	public BunkerReportCostingResultBean getvoyage(String vesselId);

	public BunkerReportCostingResultBean getvoyageListNew(String vesselId);

	public List getVoyageWise(String vessel) throws CustomException;
	
	public List getbunkerCostStockValues(String voyage) throws CustomException;
	
	public String getPreviousVoyage(String voyage) throws CustomException;
	
	public boolean checkOnHire(String voyage);
	
	public List<Map<String, Object>> getOnHireFoValues(String voyage) throws CustomException;
	
	public List getPreviousVoyFoValues(String voyage) throws CustomException;
	
	public List<Map<String, Object>> getOnHireFoValuesLatest(String voyage);
	
	public List<Map<String, Object>> getonHireFoValuesvoyNullWithRowNum(String voyage) throws CustomException;
	
	public List<Map<String, Object>> getOnHireGoValues(String voyage) throws CustomException;
	
	public List<Map<String, Object>> getonHireGoValuesvoyNull(String voyage) throws CustomException;
	
	public List getPreviousVoyGoValues(String voyage) throws CustomException;
	
	public List<Map<String, Object>> getOnHireGoValuesLatest(String voyage);

	public List bunkerCalcOPFoStock(String PreviousPrePrevoyage,String prePreviousVoy, String prevoyage) throws CustomException;
	
	public List bunkerCalcOPGoStock(String prePreviousVoy, String prevoyage) throws CustomException;
	
	public List bunkerCalcfoSupplied(String voyage) throws CustomException;

	public List bunkerCalcgoSupplied(String voyage) throws CustomException;
	
	public List bunkerfoSuppliedConsum(String voyage) throws CustomException;
	
	public List bunkergoSuppliedConsum(String voyage) throws CustomException;

	public BunkerReportCostingResultBean getServiceList();

	public List<Map<String, Object>> getBunkerConsumptionDetails(String vessel2, String sector, String fromDate, String toDate);

	public Integer getCountBunkerConsumptionDetails(String vessel2, String sector, String fromDate, String toDate);

}
