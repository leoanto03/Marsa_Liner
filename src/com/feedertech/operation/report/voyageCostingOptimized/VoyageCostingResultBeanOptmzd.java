package com.feedertech.operation.report.voyageCostingOptimized;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VoyageCostingResultBeanOptmzd extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private VoyageCostingOptmzd objVoyageCosting;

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
	private List<VoyageCostingOptmzd> summaryList;
	public String hodReviewd;
	public String captReviewed;
	
	private List<FrightTaxBrackupBean> dfList;
	private List<FrightTaxBrackupBean> invoceamountList;
	private List<FrightTaxBrackupBean> notuesinvoiceList;
	
	private List<AqabaPortCalBreackupBean> importBlist;
	private List<AqabaPortCalBreackupBean> exportBlist;
	private List<AqabaPortCalBreackupBean> importClist;
	private List<AqabaPortCalBreackupBean> exportClist;
	private List<AqabaPortCalBreackupBean> totalrebatelist;
	private String filePath;
	
	private List<BunkerConsumptionBean> bunkerComsumption_dlt;
	private List<BunkerConsumptionBean> distance_dlt;
	
	private double pre_rob;
	
	private List<BunkerConsumptionBean> current_reefer_loading;
	
	private List<BunkerConsumptionBean> current_reefer_discharge;
	
	private List<BunkerConsumptionBean> previous_reefer_discharge;
	
	

	public List<BunkerConsumptionBean> getBunkerComsumption_dlt() {
		return bunkerComsumption_dlt;
	} 

	public void setBunkerComsumption_dlt(List<BunkerConsumptionBean> bunkerComsumption_dlt) {
		this.bunkerComsumption_dlt = bunkerComsumption_dlt;
	}

	public List<BunkerConsumptionBean> getDistance_dlt() {
		return distance_dlt;
	}

	public void setDistance_dlt(List<BunkerConsumptionBean> distance_dlt) {
		this.distance_dlt = distance_dlt;
	}

	public List<AqabaPortCalBreackupBean> getImportBlist() {
		return importBlist;
	}

	public void setImportBlist(List<AqabaPortCalBreackupBean> importBlist) {
		this.importBlist = importBlist;
	}

	public List<AqabaPortCalBreackupBean> getExportBlist() {
		return exportBlist;
	}

	public void setExportBlist(List<AqabaPortCalBreackupBean> exportBlist) {
		this.exportBlist = exportBlist;
	}

	public List<AqabaPortCalBreackupBean> getImportClist() {
		return importClist;
	}

	public void setImportClist(List<AqabaPortCalBreackupBean> importClist) {
		this.importClist = importClist;
	}

	public List<AqabaPortCalBreackupBean> getExportClist() {
		return exportClist;
	}

	public void setExportClist(List<AqabaPortCalBreackupBean> exportClist) {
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

	public List<VoyageCostingOptmzd> getSummaryList() {
		return summaryList;
	}

	public void setSummaryList(List<VoyageCostingOptmzd> summaryList) {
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
	
	
	
	public VoyageCostingOptmzd getObjVoyageCosting() {
		return objVoyageCosting;
	}

	public void setObjVoyageCosting(VoyageCostingOptmzd objVoyageCosting) {
		this.objVoyageCosting = objVoyageCosting;
	}

	public VoyageCostingOptmzd getVoyageCosting() {
		return VoyageCostingOptmzd;
	}

	public void setVoyageCosting(VoyageCostingOptmzd VoyageCostingOptmzd) {
		this.VoyageCostingOptmzd = VoyageCostingOptmzd;
	}

	private String userId;
	
	private VoyageCostingOptmzd VoyageCostingOptmzd ;
	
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

	public List<FrightTaxBrackupBean> getDfList() {
		return dfList;
	}

	public void setDfList(List<FrightTaxBrackupBean> dfList) {
		this.dfList = dfList;
	}

	public List<FrightTaxBrackupBean> getInvoceamountList() {
		return invoceamountList;
	}

	public void setInvoceamountList(List<FrightTaxBrackupBean> invoceamountList) {
		this.invoceamountList = invoceamountList;
	}

	public List<FrightTaxBrackupBean> getNotuesinvoiceList() {
		return notuesinvoiceList;
	}

	public void setNotuesinvoiceList(List<FrightTaxBrackupBean> notuesinvoiceList) {
		this.notuesinvoiceList = notuesinvoiceList;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List<AqabaPortCalBreackupBean> getTotalrebatelist() {
		return totalrebatelist;
	}

	public void setTotalrebatelist(List<AqabaPortCalBreackupBean> totalrebatelist) {
		this.totalrebatelist = totalrebatelist;
	}

	public List<BunkerConsumptionBean> getCurrent_reefer_loading() {
		return current_reefer_loading;
	}

	public void setCurrent_reefer_loading(List<BunkerConsumptionBean> current_reefer_loading) {
		this.current_reefer_loading = current_reefer_loading;
	}

	public double getPre_rob() {
		return pre_rob;
	}

	public void setPre_rob(double pre_rob) {
		this.pre_rob = pre_rob;
	}

	public List<BunkerConsumptionBean> getCurrent_reefer_discharge() {
		return current_reefer_discharge;
	}

	public void setCurrent_reefer_discharge(List<BunkerConsumptionBean> current_reefer_discharge) {
		this.current_reefer_discharge = current_reefer_discharge;
	}

	public List<BunkerConsumptionBean> getPrevious_reefer_discharge() {
		return previous_reefer_discharge;
	}

	public void setPrevious_reefer_discharge(List<BunkerConsumptionBean> previous_reefer_discharge) {
		this.previous_reefer_discharge = previous_reefer_discharge;
	}


	private List<BunkerConsumptionBean> portWiseBunkerConsumption_VSLFO;
	private List<BunkerConsumptionBean> portWiseBunkerConsumption_LSMGO;
	private List<BunkerConsumptionBean> portWiseCharterHireCost;

	public List<BunkerConsumptionBean> getPortWiseBunkerConsumption_VSLFO() {
		return portWiseBunkerConsumption_VSLFO;
	}

	public void setPortWiseBunkerConsumption_VSLFO(List<BunkerConsumptionBean> portWiseBunkerConsumption_VSLFO) {
		this.portWiseBunkerConsumption_VSLFO = portWiseBunkerConsumption_VSLFO;
	}

	public List<BunkerConsumptionBean> getPortWiseBunkerConsumption_LSMGO() {
		return portWiseBunkerConsumption_LSMGO;
	}

	public void setPortWiseBunkerConsumption_LSMGO(List<BunkerConsumptionBean> portWiseBunkerConsumption_LSMGO) {
		this.portWiseBunkerConsumption_LSMGO = portWiseBunkerConsumption_LSMGO;
	}

	public List<BunkerConsumptionBean> getPortWiseCharterHireCost() {
		return portWiseCharterHireCost;
	}

	public void setPortWiseCharterHireCost(List<BunkerConsumptionBean> portWiseCharterHireCost) {
		this.portWiseCharterHireCost = portWiseCharterHireCost;
	}

	
}
