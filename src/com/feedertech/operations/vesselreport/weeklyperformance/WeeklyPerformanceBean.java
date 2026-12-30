package com.feedertech.operations.vesselreport.weeklyperformance;

import java.util.List;

import com.feedertech.finance.reports.analytical.operatingExpenses.OperatingExpensesBean;

public class WeeklyPerformanceBean {

	public String COMPLETION_DATE;
	public String slot;
	public String slotTues;
	public String SECTOR_ID;
	public String voyageId;
	public String pendingId;
	public String status="";
	public String mode;
	
	// Sector filter value (sector_code) coming from the WPR list-page search field.
		// Empty / "ALL" means no sector filter (current behaviour).
	public String sector="";

	
	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String vessel;
	
	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getPendingId() {
		return pendingId;
	}

	public void setPendingId(String pendingId) {
		this.pendingId = pendingId;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	private boolean success;
	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getSlotTues() {
		return slotTues;
	}

	public void setSlotTues(String slotTues) {
		this.slotTues = slotTues;
	}

	public String VOYAGE_ID;
	public String vesselCode;
	public String vesselName;
	public String companyCode;
	public String THIRD_PARTY;
	public String PERFORMED;
	public String PROFORMA;
	public String PORT_ROTATION;
	public String portRotation;
	public String TEUS;
	public String Revenue;
	public String currRevenue;
	public String cost;
	private boolean costFromProforma;
	public String currCost;
	public String profitLoss;
	public String actualPl;
	public String companyName;
	public String id;
	public String text;
	public String week;
	public String fromDate;
	public String toDate;
	public String selectedDate;
	public String year;
	public String vesselOptr;	
	public String operType;
	public String voyage;
	public String completionFlag;
	public String vesselOperator;
	public String activity;
	public String sectorName;
	public String provisionAmt;
	private String sectorCode;
	private double eb;
	private double wb;
	private double nb;
	private double sb;
	private double eb_w;
	private double wb_w;
	private double nb_w;
	private double sb_w;
	
	
	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public boolean isCostFromProforma() {
		return costFromProforma;
	}

	public void setCostFromProforma(boolean costFromProforma) {
		this.costFromProforma = costFromProforma;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getPortRotation() {
		return portRotation;
	}

	public List<OperatingExpensesBean> getMainaccountRev() {
		return mainaccountRev;
	}

	public void setMainaccountRev(List<OperatingExpensesBean> mainaccountRev) {
		this.mainaccountRev = mainaccountRev;
	}

	public List<OperatingExpensesBean> getMainaccountCost() {
		return mainaccountCost;
	}

	public void setMainaccountCost(List<OperatingExpensesBean> mainaccountCost) {
		this.mainaccountCost = mainaccountCost;
	}

	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}

	public String getProvisionAmt() {
		return provisionAmt;
	}

	public void setProvisionAmt(String provisionAmt) {
		this.provisionAmt = provisionAmt;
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

	public List<OperatingExpensesBean>  mainaccount;
	
	public List<OperatingExpensesBean>  mainaccountRev;
	public List<OperatingExpensesBean>  mainaccountCost;
	
	public List<OperatingExpensesBean>  mainaccountRevJv;
	public List<OperatingExpensesBean>  mainaccountCostJv;
	
	public List<OperatingExpensesBean> getMainaccountRevJv() {
		return mainaccountRevJv;
	}

	public void setMainaccountRevJv(List<OperatingExpensesBean> mainaccountRevJv) {
		this.mainaccountRevJv = mainaccountRevJv;
	}

	public List<OperatingExpensesBean> getMainaccountCostJv() {
		return mainaccountCostJv;
	}

	public void setMainaccountCostJv(List<OperatingExpensesBean> mainaccountCostJv) {
		this.mainaccountCostJv = mainaccountCostJv;
	}

	public List<OperatingExpensesBean>  subaccount;
	public List<WeeklyPerformanceBean>  slotTueslist;
	public List<WeeklyPerformanceBean> getSlotTueslist() {
		return slotTueslist;
	}

	public void setSlotTueslist(List<WeeklyPerformanceBean> slotTueslist) {
		this.slotTueslist = slotTueslist;
	}

	public double provisionalRevenue;
	public double totalRevenue;
	public double currTotalRevenue;
	public double provisionalCost;
	public double totalCost;
	public double currTotalCost;
	public String portSequence;
	public String reviewRemarks;
	public String reviewRemarksOps;
	public String reviewRemarksFinal;
	public String ownThirdFlag;
	public Integer wprDtlId;
	private String changeRevComment;
	private String changeCostComment;
	private String type;
	private String tpFlag;

	public Integer getWprDtlId() {
		return wprDtlId;
	}

	public void setWprDtlId(Integer wprDtlId) {
		this.wprDtlId = wprDtlId;
	}

	public String getOwnThirdFlag() {
		return ownThirdFlag;
	}

	public void setOwnThirdFlag(String ownThirdFlag) {
		this.ownThirdFlag = ownThirdFlag;
	}

	public String getReviewRemarks() {
		return reviewRemarks;
	}

	public void setReviewRemarks(String reviewRemarks) {
		this.reviewRemarks = reviewRemarks;
	}

	public String getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getProfitLoss() {
		return profitLoss;
	}

	public void setProfitLoss(String profitLoss) {
		this.profitLoss = profitLoss;
	}

	public String getCOMPLETION_DATE() {
		return COMPLETION_DATE;
	}

	public void setCOMPLETION_DATE(String cOMPLETION_DATE) {
		COMPLETION_DATE = cOMPLETION_DATE;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getSECTOR_ID() {
		return SECTOR_ID;
	}

	public void setSECTOR_ID(String sECTOR_ID) {
		SECTOR_ID = sECTOR_ID;
	}

	public String getVOYAGE_ID() {
		return VOYAGE_ID;
	}

	public void setVOYAGE_ID(String vOYAGE_ID) {
		VOYAGE_ID = vOYAGE_ID;
	}

	public String getTHIRD_PARTY() {
		return THIRD_PARTY;
	}

	public void setTHIRD_PARTY(String tHIRD_PARTY) {
		THIRD_PARTY = tHIRD_PARTY;
	}

	public String getPERFORMED() {
		return PERFORMED;
	}

	public void setPERFORMED(String pERFORMED) {
		PERFORMED = pERFORMED;
	}

	public String getPROFORMA() {
		return PROFORMA;
	}

	public void setPROFORMA(String pROFORMA) {
		PROFORMA = pROFORMA;
	}

	public String getPORT_ROTATION() {
		return PORT_ROTATION;
	}

	public void setPORT_ROTATION(String pORT_ROTATION) {
		PORT_ROTATION = pORT_ROTATION;
	}

	public String getTEUS() {
		return TEUS;
	}

	public void setTEUS(String tEUS) {
		TEUS = tEUS;
	}

	public String getRevenue() {
		return Revenue;
	}

	public void setRevenue(String revenue) {
		Revenue = revenue;
	}

	public String getCost() {
		return cost;
	}

	public void setCost(String cost) {
		this.cost = cost;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getWeek() {
		return week;
	}

	public void setWeek(String week) {
		this.week = week;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getSelectedDate() {
		return selectedDate;
	}

	public void setSelectedDate(String selectedDate) {
		this.selectedDate = selectedDate;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getVesselOptr() {
		return vesselOptr;
	}

	public void setVesselOptr(String vesselOptr) {
		this.vesselOptr = vesselOptr;
	}

	public String getOperType() {
		return operType;
	}

	public void setOperType(String operType) {
		this.operType = operType;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public List<OperatingExpensesBean> getMainaccount() {
		return mainaccount;
	}

	public void setMainaccount(List<OperatingExpensesBean> mainaccount) {
		this.mainaccount = mainaccount;
	}

	public List<OperatingExpensesBean> getSubaccount() {
		return subaccount;
	}

	public void setSubaccount(List<OperatingExpensesBean> subaccount) {
		this.subaccount = subaccount;
	}

	public String getCompletionFlag() {
		return completionFlag;
	}

	public void setCompletionFlag(String completionFlag) {
		this.completionFlag = completionFlag;
	}

	public double getProvisionalCost() {
		return provisionalCost;
	}

	public void setProvisionalCost(double provisionalCost) {
		this.provisionalCost = provisionalCost;
	}

	public double getTotalCost() {
		return totalCost;
	}

	public void setTotalCost(double totalCost) {
		this.totalCost = totalCost;
	}

	public double getProvisionalRevenue() {
		return provisionalRevenue;
	}

	public void setProvisionalRevenue(double provisionalRevenue) {
		this.provisionalRevenue = provisionalRevenue;
	}

	public double getTotalRevenue() {
		return totalRevenue;
	}

	public void setTotalRevenue(double totalRevenue) {
		this.totalRevenue = totalRevenue;
	}

	public String getReviewRemarksOps() {
		return reviewRemarksOps;
	}

	public void setReviewRemarksOps(String reviewRemarksOps) {
		this.reviewRemarksOps = reviewRemarksOps;
	}

	public String getReviewRemarksFinal() {
		return reviewRemarksFinal;
	}

	public void setReviewRemarksFinal(String reviewRemarksFinal) {
		this.reviewRemarksFinal = reviewRemarksFinal;
	}

	public String getChangeRevComment() {
		return changeRevComment;
	}

	public void setChangeRevComment(String changeRevComment) {
		this.changeRevComment = changeRevComment;
	}

	public String getChangeCostComment() {
		return changeCostComment;
	}

	public void setChangeCostComment(String changeCostComment) {
		this.changeCostComment = changeCostComment;
	}

	public String getCurrRevenue() {
		return currRevenue;
	}

	public void setCurrRevenue(String currRevenue) {
		this.currRevenue = currRevenue;
	}

	public String getCurrCost() {
		return currCost;
	}

	public void setCurrCost(String currCost) {
		this.currCost = currCost;
	}

	public double getCurrTotalRevenue() {
		return currTotalRevenue;
	}

	public void setCurrTotalRevenue(double currTotalRevenue) {
		this.currTotalRevenue = currTotalRevenue;
	}

	public double getCurrTotalCost() {
		return currTotalCost;
	}

	public void setCurrTotalCost(double currTotalCost) {
		this.currTotalCost = currTotalCost;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getTpFlag() {
		return tpFlag;
	}

	public void setTpFlag(String tpFlag) {
		this.tpFlag = tpFlag;
	}

	public double getEb() {
		return eb;
	}

	public void setEb(double eb) {
		this.eb = eb;
	}

	public double getWb() {
		return wb;
	}

	public void setWb(double wb) {
		this.wb = wb;
	}

	public double getNb() {
		return nb;
	}

	public void setNb(double nb) {
		this.nb = nb;
	}

	public double getSb() {
		return sb;
	}

	public void setSb(double sb) {
		this.sb = sb;
	}

	public double getEb_w() {
		return eb_w;
	}

	public void setEb_w(double eb_w) {
		this.eb_w = eb_w;
	}

	public double getWb_w() {
		return wb_w;
	}

	public void setWb_w(double wb_w) {
		this.wb_w = wb_w;
	}

	public double getNb_w() {
		return nb_w;
	}

	public void setNb_w(double nb_w) {
		this.nb_w = nb_w;
	}

	public double getSb_w() {
		return sb_w;
	}

	public void setSb_w(double sb_w) {
		this.sb_w = sb_w;
	}

	public String getActualPl() {
		return actualPl;
	}

	public void setActualPl(String actualPl) {
		this.actualPl = actualPl;
	}
	
}
