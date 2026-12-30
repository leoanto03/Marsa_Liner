package com.feedertech.operations.vesselreport.weeklyperformanceUtilization;

public class WeeklyPerformanceUtilizationBean {
	public String COMPLETION_DATE;
	public String slot;
	public String slotTues;
	public String SECTOR_ID;
	public String voyageId;
	private String type;
	public String getCOMPLETION_DATE() {
		return COMPLETION_DATE;
	}
	public void setCOMPLETION_DATE(String cOMPLETION_DATE) {
		COMPLETION_DATE = cOMPLETION_DATE;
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
	public String getSECTOR_ID() {
		return SECTOR_ID;
	}
	public void setSECTOR_ID(String sECTOR_ID) {
		SECTOR_ID = sECTOR_ID;
	}
	public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}
	public String getPendingId() {
		return pendingId;
	}
	public void setPendingId(String pendingId) {
		this.pendingId = pendingId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String pendingId;
	public String status="";
	
	
	
	
	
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
	public String currCost;
	public String profitLoss;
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

	public String getVOYAGE_ID() {
		return VOYAGE_ID;
	}
	public String getVesselCode() {
		return vesselCode;
	}
	public String getVesselName() {
		return vesselName;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public String getTHIRD_PARTY() {
		return THIRD_PARTY;
	}
	public String getPERFORMED() {
		return PERFORMED;
	}
	public String getPROFORMA() {
		return PROFORMA;
	}
	public String getPORT_ROTATION() {
		return PORT_ROTATION;
	}
	public String getPortRotation() {
		return portRotation;
	}
	public String getTEUS() {
		return TEUS;
	}
	public String getRevenue() {
		return Revenue;
	}
	public String getCurrRevenue() {
		return currRevenue;
	}
	public String getCost() {
		return cost;
	}
	public String getCurrCost() {
		return currCost;
	}
	public String getProfitLoss() {
		return profitLoss;
	}
	public String getCompanyName() {
		return companyName;
	}
	public String getId() {
		return id;
	}
	public String getText() {
		return text;
	}
	public String getWeek() {
		return week;
	}
	public String getFromDate() {
		return fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public String getSelectedDate() {
		return selectedDate;
	}
	public String getYear() {
		return year;
	}
	public String getVesselOptr() {
		return vesselOptr;
	}
	public String getOperType() {
		return operType;
	}
	public String getVoyage() {
		return voyage;
	}
	public String getCompletionFlag() {
		return completionFlag;
	}
	public String getVesselOperator() {
		return vesselOperator;
	}
	public String getActivity() {
		return activity;
	}
	public String getSectorName() {
		return sectorName;
	}
	public String getProvisionAmt() {
		return provisionAmt;
	}
	public String getSectorCode() {
		return sectorCode;
	}
	public double getEb() {
		return eb;
	}
	public double getWb() {
		return wb;
	}
	public double getNb() {
		return nb;
	}
	public double getSb() {
		return sb;
	}
	public double getEb_w() {
		return eb_w;
	}
	public double getWb_w() {
		return wb_w;
	}
	public double getNb_w() {
		return nb_w;
	}
	public double getSb_w() {
		return sb_w;
	}
	public void setVOYAGE_ID(String vOYAGE_ID) {
		VOYAGE_ID = vOYAGE_ID;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public void setTHIRD_PARTY(String tHIRD_PARTY) {
		THIRD_PARTY = tHIRD_PARTY;
	}
	public void setPERFORMED(String pERFORMED) {
		PERFORMED = pERFORMED;
	}
	public void setPROFORMA(String pROFORMA) {
		PROFORMA = pROFORMA;
	}
	public void setPORT_ROTATION(String pORT_ROTATION) {
		PORT_ROTATION = pORT_ROTATION;
	}
	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}
	public void setTEUS(String tEUS) {
		TEUS = tEUS;
	}
	public void setRevenue(String revenue) {
		Revenue = revenue;
	}
	public void setCurrRevenue(String currRevenue) {
		this.currRevenue = currRevenue;
	}
	public void setCost(String cost) {
		this.cost = cost;
	}
	public void setCurrCost(String currCost) {
		this.currCost = currCost;
	}
	public void setProfitLoss(String profitLoss) {
		this.profitLoss = profitLoss;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public void setId(String id) {
		this.id = id;
	}
	public void setText(String text) {
		this.text = text;
	}
	public void setWeek(String week) {
		this.week = week;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public void setSelectedDate(String selectedDate) {
		this.selectedDate = selectedDate;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public void setVesselOptr(String vesselOptr) {
		this.vesselOptr = vesselOptr;
	}
	public void setOperType(String operType) {
		this.operType = operType;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public void setCompletionFlag(String completionFlag) {
		this.completionFlag = completionFlag;
	}
	public void setVesselOperator(String vesselOperator) {
		this.vesselOperator = vesselOperator;
	}
	public void setActivity(String activity) {
		this.activity = activity;
	}
	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}
	public void setProvisionAmt(String provisionAmt) {
		this.provisionAmt = provisionAmt;
	}
	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}
	public void setEb(double eb) {
		this.eb = eb;
	}
	public void setWb(double wb) {
		this.wb = wb;
	}
	public void setNb(double nb) {
		this.nb = nb;
	}
	public void setSb(double sb) {
		this.sb = sb;
	}
	public void setEb_w(double eb_w) {
		this.eb_w = eb_w;
	}
	public void setWb_w(double wb_w) {
		this.wb_w = wb_w;
	}
	public void setNb_w(double nb_w) {
		this.nb_w = nb_w;
	}
	public void setSb_w(double sb_w) {
		this.sb_w = sb_w;
	}
	
	public String getTpFlag() {
		return tpFlag;
	}
	public void setTpFlag(String tpFlag) {
		this.tpFlag = tpFlag;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	private String tpFlag;

}
