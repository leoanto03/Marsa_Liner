package com.feedertech.operations.voyage.preVoyageEstimation;

import java.util.List;
import java.util.Map;

public interface VoyageEstimationService {

	public Boolean isExist(String vesselCode, String voyageNo);
	public Boolean saveVoyEstimation(VoyageEstimationResultBean voyageEstimation);
	
	public VoyageEstimationResultBean getList(VoyageEstimationResultBean bean);

	public VoyageEstimationResultBean getEditData(String id);
	
	public VoyageEstimationResultBean getDeleteData(String id);
	
	public Boolean updateVoyEstimation(VoyageEstimationResultBean resultBean);
	
	public void excelExport(VoyageEstimationResultBean payload, String filePath, String imagePath) throws Exception;

	public VoyageEstimationResultBean getActuals(String vesselCode, String voyageNo, String poc);

	public VoyageEstimationHeaderBean duplicateVoyEstimation(String sourceId);

	public void finalizeVoyEstimation(String id);

	public Map<String, Object> getRvcBunker(String voyage);

	public void saveMgmtReview(String id, String status, String remarks);

	public String exportList(List<String> estimateIds) throws Exception;
}
