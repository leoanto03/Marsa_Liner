package com.feedertech.finance.controlscreen.estimates;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.transaction.approvals.agentCorrection.AgentCorrectionResultBean;

public interface EstimatesService {

	public EstimatesResultBean getEstimatesList() throws CustomException;
	
	public EstimatesResultBean getJVList() throws CustomException;


	public EstimatesResultBean getVesselList() throws CustomException;

	public EstimatesResultBean getVoyageList(String vesselCode) throws CustomException;

	public EstimatesResultBean getVoyageDetails(String voyageCode) throws CustomException;
	
	public EstimatesResultBean voyageHeaderdetails(String voyageCode) throws CustomException; 

	
	public EstimatesResultBean getVoyageDetailsView(String voyageCode, boolean isEdit,String estimateCode) throws CustomException;
	
	

	public List<SelectivityBean> getCurrencyList() throws CustomException;

	public List<SelectivityBean> getCompanyList() throws CustomException;

	public EstimatesResultBean saveEstimates(Estimates estimatesObj) throws CustomException;

	public Estimates editEstimates(String userId, String estimateCode);

	public EstimatesResultBean updateEstimates(Estimates estimatesObj);

	public boolean deleteEstimatesData(String estimateCode);

	public EstimatesResultBean approveEstimates(Estimates estimatesObj,String approveFrom) throws CustomException;

	public List<SelectivityBean> getVoyagePort(String voyage) throws CustomException;

	public EstimatesResultBean getPortPerformanceCost(String voyage);
	public EstimatesResultBean saveThirdPartyEstimates(Estimates estimatesObj) throws CustomException;
	public EstimatesResultBean updateThirdPartyEstimates(Estimates estimatesObj);
	public EstimatesResultBean approveThirdPartyEstimates(Estimates estimatesObj,String approveFrom) throws CustomException;

	public Estimates viewEstimates(String userId, String estimateCode);
	
	public AgentCorrectionResultBean insertFilescorrection(String id, List<String>  filename,String  path);
	
	public void updateFiles(String truckId, List<String>  filename,String  path,List<String> filepaths);
	
	public Estimates viewEstimatesNew(String userId, String estimateCode);
	
	
	public List<EstimatesSlotDtl> getSlotCostDtl(Estimates estimates) throws CustomException;
	public List<EstimatesSlotDtl> getSlotCostDtl1(Estimates estimates) throws CustomException;
	public EstimatesResultBean getEstimatesThirdPartyList() throws CustomException;

	public EstimatesResultBean slotcostExcel(Estimates  estimatesObj);
	
	public String getVesselDetails(String voyageid);
	public Estimates getVoyageCode(String estimateCode);
	public EstimatesResultBean saveThirdPartyEstimatesAuto(Estimates estimatesObj) throws CustomException;
	public EstimatesResultBean updateThirdPartyEstimatesAuto(Estimates estimatesObj);
	public EstimatesResultBean approveThirdPartyEstimatesAuto(Estimates estimatesObj,String approveFrom) throws CustomException;
	
	public List<Estimates>  getestimateapproveVoyage() throws Exception;
	public List<Estimates>  getlogindetails() throws Exception;

	public List<Estimates> getestimatependingVoyage();

	public EstimatesResultBean getAmount(Estimates estimatesObj);
	
	public EstimatesResultBean checkShiftBooking(Estimates estimatesObj,String approveFrom) throws CustomException;
	
	public Estimates getCompanyCode(String voyageId);

	public Estimates viewEstimatesOptimized(String userId, String estimateCode);

	public List<Estimates> listOtherCost(int limit, int offset);

	public Estimates getEditList(String estidcode);

	public EstimatesResultBean saveothercostestimate(Estimates estimatesObj);

	public EstimatesResultBean updateothercostestimate(Estimates estimatesObj);

	public EstimatesResultBean approveothercostEstimates(Estimates estimatesObj);
	
	public EstimatesResultBean saveAsDraftOtherCostEstimates(Estimates estimatesObj);

	public EstimatesResultBean voyagedetailsNew1(String voyageId, boolean isEdit,String estimateCode);
	
	public void saveUploadFiles(List<String> fileNames, String folderPath, String estimateCode, Integer otherCostId);
	
	public String checkAlreadyApproved(Estimates estimateObj);
	
}