package com.feedertech.operations.loading.finalloadingsummary;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDTOBean;

public interface FinalLoadingSummaryService {

	public FinalLoadingSummaryResultBean getViewLoadingSummary(FinalLoadingSummaryDTO objFinalLoadingSummaryDTO);

	public FinalLoadingSummaryResultBean exportLaodingSummary(LoadingSummaryDTOBean obJLoadingSummaryDTOBean, String filepath, String fileName);

	public boolean exportLaodingSummaryHistory(LoadingSummaryDTOBean obJLoadingSummaryDTOBean, String filepath);

	public FinalLoadingSummaryBean getFecthingActivityService(String voyageCode);

	public FinalLoadingSummaryResultBean getcontainerMapValues(FinalLoadingSummaryBean objBean);

	public FinalLoadingSummaryResultBean sUpdateContainerMapDetails(FinalLoadingSummaryDTO objBean);

	public List<LoadingSummaryContainerBean> getUtilizedTeus(FinalLoadingSummaryDTO objFinalLoadingSummaryDTO);

	public FinalLoadingSummaryAuditBean getRowAuditTrail(String loadingId) throws CustomException;
}
