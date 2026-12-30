package com.feedertech.operations.vesselreport.weeklyperformanceUtilization;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public class WeeklyPerformanceUtilizationResultBean {

	private List<WeeklyPerformanceUtilizationBean> lWeeklyPerformanceUtilizationBean;
	private List<WeeklyPerformanceUtilizationBean> lWeeklyPerformanceBean;
	private WeeklyPerformanceUtilizationBean weeklyPerformanceBean;

	public List<WeeklyPerformanceUtilizationBean> getlWeeklyPerformanceBean() {
		return lWeeklyPerformanceBean;
	}

	public WeeklyPerformanceUtilizationBean getWeeklyPerformanceBean() {
		return weeklyPerformanceBean;
	}

	public void setlWeeklyPerformanceBean(List<WeeklyPerformanceUtilizationBean> lWeeklyPerformanceBean) {
		this.lWeeklyPerformanceBean = lWeeklyPerformanceBean;
	}

	public void setWeeklyPerformanceBean(WeeklyPerformanceUtilizationBean weeklyPerformanceBean) {
		this.weeklyPerformanceBean = weeklyPerformanceBean;
	}

	public List<WeeklyPerformanceUtilizationBean> getlWeeklyPerformanceUtilizationBean() {
		return lWeeklyPerformanceUtilizationBean;
	}

	public void setlWeeklyPerformanceUtilizationBean(List<WeeklyPerformanceUtilizationBean> lWeeklyPerformanceUtilizationBean) {
		this.lWeeklyPerformanceUtilizationBean = lWeeklyPerformanceUtilizationBean;
	}

	private List<SelectivityBean> yearList;
	private List<SelectivityBean> statusList;

	private String voyageList;
	private Boolean isReviewed;
	private Boolean isDatewise;
	private Boolean approve;
	private Boolean FinReviewSaved;
	private Boolean OpsReviewSaved;
	private Boolean FinalReviewSaved;
	private String saveFlag;

	public List<SelectivityBean> getYearList() {
		return yearList;
	}

	public List<SelectivityBean> getStatusList() {
		return statusList;
	}

	public String getVoyageList() {
		return voyageList;
	}

	public Boolean getIsReviewed() {
		return isReviewed;
	}

	public Boolean getIsDatewise() {
		return isDatewise;
	}

	public Boolean getApprove() {
		return approve;
	}

	public Boolean getFinReviewSaved() {
		return FinReviewSaved;
	}

	public Boolean getOpsReviewSaved() {
		return OpsReviewSaved;
	}

	public Boolean getFinalReviewSaved() {
		return FinalReviewSaved;
	}

	public String getSaveFlag() {
		return saveFlag;
	}

	public void setYearList(List<SelectivityBean> yearList) {
		this.yearList = yearList;
	}

	public void setStatusList(List<SelectivityBean> statusList) {
		this.statusList = statusList;
	}

	public void setVoyageList(String voyageList) {
		this.voyageList = voyageList;
	}

	public void setIsReviewed(Boolean isReviewed) {
		this.isReviewed = isReviewed;
	}

	public void setIsDatewise(Boolean isDatewise) {
		this.isDatewise = isDatewise;
	}

	public void setApprove(Boolean approve) {
		this.approve = approve;
	}

	public void setFinReviewSaved(Boolean finReviewSaved) {
		FinReviewSaved = finReviewSaved;
	}

	public void setOpsReviewSaved(Boolean opsReviewSaved) {
		OpsReviewSaved = opsReviewSaved;
	}

	public void setFinalReviewSaved(Boolean finalReviewSaved) {
		FinalReviewSaved = finalReviewSaved;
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

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	private String tpFlag;

	private boolean success;
}
