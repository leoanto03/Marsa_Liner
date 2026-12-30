package com.feedertech.operation.report.voyageCosting;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VoyageCostingResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private VoyageCosting objVoyageCosting;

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
	private List<VoyageCosting> summaryList;
	public String hodReviewd;
	public String captReviewed;
	private String draftRvcExportUsers;
	private String voyageWithoutApproveRvcUsers;
	
	private List<VoyageCosting> searchChartList;

	
	public List<VoyageCosting> getSearchChartList() {
		return searchChartList;
	}

	public void setSearchChartList(List<VoyageCosting> searchChartList) {
		this.searchChartList = searchChartList;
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

	public List<VoyageCosting> getSummaryList() {
		return summaryList;
	}

	public void setSummaryList(List<VoyageCosting> summaryList) {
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
	
	
	
	public VoyageCosting getObjVoyageCosting() {
		return objVoyageCosting;
	}

	public void setObjVoyageCosting(VoyageCosting objVoyageCosting) {
		this.objVoyageCosting = objVoyageCosting;
	}

	public VoyageCosting getVoyageCosting() {
		return voyageCosting;
	}

	public void setVoyageCosting(VoyageCosting voyageCosting) {
		this.voyageCosting = voyageCosting;
	}

	private String userId;
	
	private VoyageCosting voyageCosting ;
	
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

	private List<VoyageCosting> costList = new ArrayList<>();

	public List<VoyageCosting> getCostList() {
		return costList;
	}

	public void setCostList(List<VoyageCosting> costList) {
		this.costList = costList;
	}

	public String getDraftRvcExportUsers() {
		return draftRvcExportUsers;
	}

	public void setDraftRvcExportUsers(String draftRvcExportUsers) {
		this.draftRvcExportUsers = draftRvcExportUsers;
	}

	public String getVoyageWithoutApproveRvcUsers() {
		return voyageWithoutApproveRvcUsers;
	}

	public void setVoyageWithoutApproveRvcUsers(String voyageWithoutApproveRvcUsers) {
		this.voyageWithoutApproveRvcUsers = voyageWithoutApproveRvcUsers;
	}

}
