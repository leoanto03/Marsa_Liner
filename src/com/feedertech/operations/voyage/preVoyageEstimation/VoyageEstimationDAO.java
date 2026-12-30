package com.feedertech.operations.voyage.preVoyageEstimation;

public interface VoyageEstimationDAO {

	public Boolean isExist(String vesselCode, String voyageNo);
	
	public Boolean saveVoyEstimation(VoyageEstimationResultBean voyageEstimation);

	public VoyageEstimationResultBean getList(VoyageEstimationResultBean bean);

	public VoyageEstimationResultBean getEditData(String id);
	
	public VoyageEstimationResultBean getDeleteData(String id);
		
	public Boolean updateVoyEstimation(VoyageEstimationResultBean resultBean);

	public VoyageEstimationResultBean getActuals(String voyageId);

	public java.util.Map<String, String> getPortIsoMap(java.util.List<String> portCodes);

	public VoyageEstimationHeaderBean duplicateVoyEstimation(String sourceId);

	public void finalizeVoyEstimation(String id);

	public void saveMgmtReview(String id, String status, String remarks);

}
