package com.feedertech.operations.loading.flsSlotVariance;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;


public interface FlsSlotVarianceService {

	public FlsSlotVarianceResultBean getViewSlotVarianceDetails(FlsSlotVarianceDTOBean viewobjloadingSummaryData);
	
	public FlsSlotVarianceResultBean getViewLsBookVarianceDetails(FlsSlotVarianceDTOBean viewobjloadingSummaryData);
	
	public boolean flsSlotVarianceRefresh();
	
	public String getLastRefreshed();

	public List<CommonUtilityBean> getMLO();
	
	public void excelExportPvesslAndVoyage(FlsSlotVarianceResultBean loadingSummaryMasterDetails, String filepath, String fileName );
}
