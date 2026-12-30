package com.feedertech.operations.vesselreport.weeklyperformance;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class WeeklyPerformanceResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<WeeklyPerformanceBean> lWeeklyPerformanceBean;
	private List<WeeklyPerformanceBean> tpWeeklyPerformanceBean;
	private WeeklyPerformanceBean weeklyPerformanceBean;
	private List<SelectivityBean> yearList;
	private List<SelectivityBean> statusList;
	public List<SelectivityBean> getStatusList() {
		return statusList;
	}

	public void setStatusList(List<SelectivityBean> statusList) {
		this.statusList = statusList;
	}

	private String voyageList;
	private Boolean isReviewed;
	private Boolean isDatewise;
	private Boolean approve;
	private Boolean FinReviewSaved;
	private Boolean OpsReviewSaved;
	private Boolean FinalReviewSaved;
	private String saveFlag;
	private List<WprCostDtlBean> costDtlList;
	private double costTotal;
	private List<WprCostSplitBean> costSplitList;
	private List<CharterHireSplitBean> charterSplitList;
	private List<BunkerCostSplitBean> bunkerSplitList;
	private List<BunkerCostSplitBean> bunkerVoyageList;
	private List<VoyageUtilizationBean> utilizationList;
	private List<WprPortCostBean> portCostList;
	private List<VoyageCycleBean> cycleList;


	public List<WprPortCostBean> getPortCostList() {
		return portCostList;
	}

	public void setPortCostList(List<WprPortCostBean> portCostList) {
		this.portCostList = portCostList;
	}

	public List<VoyageCycleBean> getCycleList() {
		return cycleList;
	}

	public void setCycleList(List<VoyageCycleBean> cycleList) {
		this.cycleList = cycleList;
	}

	public List<WprCostDtlBean> getCostDtlList() {
		return costDtlList;
	}

	public void setCostDtlList(List<WprCostDtlBean> costDtlList) {
		this.costDtlList = costDtlList;
	}

	public double getCostTotal() {
		return costTotal;
	}

	public void setCostTotal(double costTotal) {
		this.costTotal = costTotal;
	}

	public List<WprCostSplitBean> getCostSplitList() {
		return costSplitList;
	}

	public void setCostSplitList(List<WprCostSplitBean> costSplitList) {
		this.costSplitList = costSplitList;
	}

	public List<CharterHireSplitBean> getCharterSplitList() {
		return charterSplitList;
	}

	public void setCharterSplitList(List<CharterHireSplitBean> charterSplitList) {
		this.charterSplitList = charterSplitList;
	}

	public List<BunkerCostSplitBean> getBunkerSplitList() {
		return bunkerSplitList;
	}

	public void setBunkerSplitList(List<BunkerCostSplitBean> bunkerSplitList) {
		this.bunkerSplitList = bunkerSplitList;
	}

	public List<BunkerCostSplitBean> getBunkerVoyageList() {
		return bunkerVoyageList;
	}

	public void setBunkerVoyageList(List<BunkerCostSplitBean> bunkerVoyageList) {
		this.bunkerVoyageList = bunkerVoyageList;
	}

	public List<VoyageUtilizationBean> getUtilizationList() {
		return utilizationList;
	}

	public void setUtilizationList(List<VoyageUtilizationBean> utilizationList) {
		this.utilizationList = utilizationList;
	}

	public Boolean getApprove() {
		return approve;
	}

	public void setApprove(Boolean approve) {
		this.approve = approve;
	}

	private String tpFlag;

	public List<WeeklyPerformanceBean> getlWeeklyPerformanceBean() {
		return lWeeklyPerformanceBean;
	}

	public void setlWeeklyPerformanceBean(List<WeeklyPerformanceBean> lWeeklyPerformanceBean) {
		this.lWeeklyPerformanceBean = lWeeklyPerformanceBean;
	}

	public WeeklyPerformanceBean getWeeklyPerformanceBean() {
		return weeklyPerformanceBean;
	}

	public void setWeeklyPerformanceBean(WeeklyPerformanceBean weeklyPerformanceBean) {
		this.weeklyPerformanceBean = weeklyPerformanceBean;
	}

	public List<SelectivityBean> getYearList() {
		return yearList;
	}

	public void setYearList(List<SelectivityBean> yearList) {
		this.yearList = yearList;
	}

	public String getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(String voyageList) {
		this.voyageList = voyageList;
	}

	public List<WeeklyPerformanceBean> getTpWeeklyPerformanceBean() {
		return tpWeeklyPerformanceBean;
	}

	public void setTpWeeklyPerformanceBean(List<WeeklyPerformanceBean> tpWeeklyPerformanceBean) {
		this.tpWeeklyPerformanceBean = tpWeeklyPerformanceBean;
	}

	public Boolean getIsDatewise() {
		return isDatewise;
	}

	public void setIsDatewise(Boolean isDatewise) {
		this.isDatewise = isDatewise;
	}

	public Boolean getIsReviewed() {
		return isReviewed;
	}

	public void setIsReviewed(Boolean isReviewed) {
		this.isReviewed = isReviewed;
	}

	public Boolean getFinReviewSaved() {
		return FinReviewSaved;
	}

	public void setFinReviewSaved(Boolean finReviewSaved) {
		FinReviewSaved = finReviewSaved;
	}

	public Boolean getFinalReviewSaved() {
		return FinalReviewSaved;
	}

	public void setFinalReviewSaved(Boolean finalReviewSaved) {
		FinalReviewSaved = finalReviewSaved;
	}

	public Boolean getOpsReviewSaved() {
		return OpsReviewSaved;
	}

	public void setOpsReviewSaved(Boolean opsReviewSaved) {
		OpsReviewSaved = opsReviewSaved;
	}

	public String getSaveFlag() {
		return saveFlag;
	}

	public void setSaveFlag(String saveFlag) {
		this.saveFlag = saveFlag;
	}

	public String getTpFlag() {
		return tpFlag;
	}

	public void setTpFlag(String tpFlag) {
		this.tpFlag = tpFlag;
	}


}
