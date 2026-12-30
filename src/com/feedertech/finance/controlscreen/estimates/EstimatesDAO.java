package com.feedertech.finance.controlscreen.estimates;

import java.util.List;
import java.util.Map;
import java.util.Set;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.transaction.approvals.agentCorrection.AgentCorrectionResultBean;

public interface EstimatesDAO {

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

	EstimatesResultBean approveEstimates(Estimates estimatesObj,String approveFrom) throws CustomException;

	List<SelectivityBean> getVoyagePort(String voyage) throws CustomException;

	EstimatesResultBean getPortPerformanceCost(String voyage);

	EstimatesResultBean saveThirdPartyEstimates(Estimates estimatesObj) throws CustomException;

	EstimatesResultBean updateThirdPartyEstimates(Estimates estimatesObj);

	EstimatesResultBean approveThirdPartyEstimates(Estimates estimatesObj ,String approveFrom) throws CustomException;

	Estimates viewEstimates(String userId, String estimateCode);
	
	public AgentCorrectionResultBean insertFilescorrection(String id,List<String>  filename,String  path);

	public void updateFiles(String truckId, List<String>  filename,String  path,List<String> filepaths);
	
	Estimates viewEstimatesNew(String userId, String estimateCode);


	List<EstimatesSlotDtl> getSlotCostDtl(Estimates estimates) throws CustomException;
	
	List<EstimatesSlotDtl> getSlotCostDtl1(Estimates estimates) throws CustomException;

	Estimates getVoyageCode(String estimateCode);

	EstimatesResultBean getEstimatesThirdPartyList() throws CustomException;
	public List<Map<String, Object>> getExcelSlotCost(Estimates estimates) throws CustomException;
	
	public String getVesselDetails(String voyageid);

	public EstimatesResultBean saveThirdPartyEstimatesAuto(Estimates estimatesObj);

	public EstimatesResultBean updateThirdPartyEstimatesAuto(Estimates estimatesObj);

	public EstimatesResultBean approveThirdPartyEstimatesAuto(Estimates estimatesObj, String approveFrom);
	
	public List<Estimates>  getestimateapproveVoyage() throws Exception;

	public List<Estimates> getestimatependingVoyage();

	public List<Estimates> getlogindetails()throws Exception;

	public EstimatesResultBean getAmount(Estimates estimates);
	
	EstimatesResultBean checkShiftBooking(Estimates estimatesObj,String approveFrom) throws CustomException;
	
	public Estimates getCompanyCode(String voyageId);
	
	Estimates viewEstimatesOptimized(String userId, String estimateCode);

	public List<Estimates> listOtherCost(int limit, int offset);

	public Estimates getEditList(String estidcode);

	public EstimatesResultBean saveothercostestimate(Estimates estimatesObj);

	public EstimatesResultBean updateothercostestimate(Estimates estimatesObj);

	public EstimatesResultBean approveothercostEstimates(Estimates estimatesObj);
	
	public EstimatesResultBean saveAsDraftOtherCostEstimates(Estimates estimatesObj);

	public EstimatesResultBean voyagedetailsNew1(String voyageId, boolean isEdit, String estimateCode);
	
	public void saveUploadFiles(List<String> fileNames, String folderPath, String estimateCode, Integer otherCostId);
	
	public void addAgencyCostBreakup(String voyageId, int portSeq, String userId);
	
	public void approveOtherCostDraft(String draftJvNumber, String jvNumber);
	
	public double getReeferAllowanceCost(String voyage);

	public String checkAlreadyApproved(Estimates estimateObj);
	
	public void approveAdditionalSlotPosting(Set<String> approvedSlotEntries);
	
	public String insertEstimatesHdr(Estimates bean);
	
	public boolean insertEstimatesDtl(EstimatesDtlBean bean);
	
	public void updateApproveStatus(EstimatesDtlBean estimatesDtlBean);
}