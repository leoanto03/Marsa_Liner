package com.feedertech.operation.report.voyageCostingOptimizedMax;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VoyageCostingResultBeanOptmzdMax extends BasicResultBean {
	
	private static final long serialVersionUID = 1L;

	private VoyageCostingOptmzdMax objVoyageCosting;

	private List vesselList;
	private List voyageList;
	private double amount;
	private String fileName;
	private String tdrApproveStatus;
	private boolean status;
	public String voyage;
	public String completionFlag;
	public String vesselOperator;
	public String vessel;
	public String portRotation;
	private List<VoyageCostingOptmzdMax> summaryList;
	public String hodReviewd;
	public String captReviewed;
	
	private List<FrightTaxBackupBeanMax> dfList;
	private List<FrightTaxBackupBeanMax> invoceamountList;
	private List<FrightTaxBackupBeanMax> notuesinvoiceList;
	
	private List<AqabaPortCalBreakupBeanMax> importBlist;
	private List<AqabaPortCalBreakupBeanMax> exportBlist;
	private List<AqabaPortCalBreakupBeanMax> importClist;
	private List<AqabaPortCalBreakupBeanMax> exportClist;
	private List<AqabaPortCalBreakupBeanMax> totalrebatelist;
	private String filePath;
	
	private List<BunkerConsumptionBeanMax> bunkerComsumption_dlt;
	private List<BunkerConsumptionBeanMax> distance_dlt;
	
	private double pre_rob;
	
	private List<BunkerConsumptionBeanMax> current_reefer_loading;
	
	private List<BunkerConsumptionBeanMax> current_reefer_discharge;
	
	private List<BunkerConsumptionBeanMax> previous_reefer_discharge;
	
	

	public List<BunkerConsumptionBeanMax> getBunkerComsumption_dlt() {
		return bunkerComsumption_dlt;
	}

	public void setBunkerComsumption_dlt(List<BunkerConsumptionBeanMax> bunkerComsumption_dlt) {
		this.bunkerComsumption_dlt = bunkerComsumption_dlt;
	}

	public List<BunkerConsumptionBeanMax> getDistance_dlt() {
		return distance_dlt;
	}

	public void setDistance_dlt(List<BunkerConsumptionBeanMax> distance_dlt) {
		this.distance_dlt = distance_dlt;
	}

	public List<AqabaPortCalBreakupBeanMax> getImportBlist() {
		return importBlist;
	}

	public void setImportBlist(List<AqabaPortCalBreakupBeanMax> importBlist) {
		this.importBlist = importBlist;
	}

	public List<AqabaPortCalBreakupBeanMax> getExportBlist() {
		return exportBlist;
	}

	public void setExportBlist(List<AqabaPortCalBreakupBeanMax> exportBlist) {
		this.exportBlist = exportBlist;
	}

	public List<AqabaPortCalBreakupBeanMax> getImportClist() {
		return importClist;
	}

	public void setImportClist(List<AqabaPortCalBreakupBeanMax> importClist) {
		this.importClist = importClist;
	}

	public List<AqabaPortCalBreakupBeanMax> getExportClist() {
		return exportClist;
	}

	public void setExportClist(List<AqabaPortCalBreakupBeanMax> exportClist) {
		this.exportClist = exportClist;
	}

	public String getHodReviewd() {
		return hodReviewd;
	}

	public void setHodReviewd(String hodReviewd) {
		this.hodReviewd = hodReviewd;
	}

	public String getCaptReviewed() {
		return captReviewed;
	}

	public void setCaptReviewed(String captReviewed) {
		this.captReviewed = captReviewed;
	}

	public List<VoyageCostingOptmzdMax> getSummaryList() {
		return summaryList;
	}

	public void setSummaryList(List<VoyageCostingOptmzdMax> summaryList) {
		this.summaryList = summaryList;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getPortRotation() {
		return portRotation;
	}

	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getCompletionFlag() {
		return completionFlag;
	}

	public void setCompletionFlag(String completionFlag) {
		this.completionFlag = completionFlag;
	}

	public String getVesselOperator() {
		return vesselOperator;
	}

	public void setVesselOperator(String vesselOperator) {
		this.vesselOperator = vesselOperator;
	}

	public String getActivity() {
		return activity;
	}

	public void setActivity(String activity) {
		this.activity = activity;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getProvisionAmt() {
		return provisionAmt;
	}

	public void setProvisionAmt(String provisionAmt) {
		this.provisionAmt = provisionAmt;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String activity;
	public String sectorName;
	public String provisionAmt;
	private String sectorCode;
	
	
	
	public VoyageCostingOptmzdMax getObjVoyageCosting() {
		return objVoyageCosting;
	}

	public void setObjVoyageCosting(VoyageCostingOptmzdMax objVoyageCosting) {
		this.objVoyageCosting = objVoyageCosting;
	}

	public VoyageCostingOptmzdMax getVoyageCosting() {
		return VoyageCostingOptmzd;
	}

	public void setVoyageCosting(VoyageCostingOptmzdMax VoyageCostingOptmzd) {
		this.VoyageCostingOptmzd = VoyageCostingOptmzd;
	}

	private String userId;
	
	private VoyageCostingOptmzdMax VoyageCostingOptmzd ;
	
	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public String getTdrApproveStatus() {
		return tdrApproveStatus;
	}

	public void setTdrApproveStatus(String tdrApproveStatus) {
		this.tdrApproveStatus = tdrApproveStatus;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public List<FrightTaxBackupBeanMax> getDfList() {
		return dfList;
	}

	public void setDfList(List<FrightTaxBackupBeanMax> dfList) {
		this.dfList = dfList;
	}

	public List<FrightTaxBackupBeanMax> getInvoceamountList() {
		return invoceamountList;
	}

	public void setInvoceamountList(List<FrightTaxBackupBeanMax> invoceamountList) {
		this.invoceamountList = invoceamountList;
	}

	public List<FrightTaxBackupBeanMax> getNotuesinvoiceList() {
		return notuesinvoiceList;
	}

	public void setNotuesinvoiceList(List<FrightTaxBackupBeanMax> notuesinvoiceList) {
		this.notuesinvoiceList = notuesinvoiceList;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List<AqabaPortCalBreakupBeanMax> getTotalrebatelist() {
		return totalrebatelist;
	}

	public void setTotalrebatelist(List<AqabaPortCalBreakupBeanMax> totalrebatelist) {
		this.totalrebatelist = totalrebatelist;
	}

	public List<BunkerConsumptionBeanMax> getCurrent_reefer_loading() {
		return current_reefer_loading;
	}

	public void setCurrent_reefer_loading(List<BunkerConsumptionBeanMax> current_reefer_loading) {
		this.current_reefer_loading = current_reefer_loading;
	}

	public double getPre_rob() {
		return pre_rob;
	}

	public void setPre_rob(double pre_rob) {
		this.pre_rob = pre_rob;
	}

	public List<BunkerConsumptionBeanMax> getCurrent_reefer_discharge() {
		return current_reefer_discharge;
	}

	public void setCurrent_reefer_discharge(List<BunkerConsumptionBeanMax> current_reefer_discharge) {
		this.current_reefer_discharge = current_reefer_discharge;
	}

	public List<BunkerConsumptionBeanMax> getPrevious_reefer_discharge() {
		return previous_reefer_discharge;
	}

	public void setPrevious_reefer_discharge(List<BunkerConsumptionBeanMax> previous_reefer_discharge) {
		this.previous_reefer_discharge = previous_reefer_discharge;
	}

}
