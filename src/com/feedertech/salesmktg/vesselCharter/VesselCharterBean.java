package com.feedertech.salesmktg.vesselCharter;

import java.util.List;

public class VesselCharterBean {

	private String vesselCode;
	private String charterfromdate;
	private String chartertodate;
	private double charteramount;;
	private String charterid;

	private boolean isSuccess;
	
	
//	port memo
	
	private String portIso;
	private String portName;
	private String portAuthority;
	private String terminalName;
	private String portOperator;
	private String stevedoringComp;
	private String mlwMeters;
	private String gravityOfWater;
	private String restrictions;
	private String tidalRange;
	private String bridgeName;
	private String tugsAvailable;
	private String minTugsReq;
	private String bollardTugs;
	private String avgBerthDelay;
	private String avgPilotageTime;
	private String restrictionToPilot;
	private String berthingSide;
	private String noOfBerth;
	private String restrictionsOnNbr;
	private String betweenEachBollards;
	private String certifiedBollard ;
	private String yardArea;
	private String reeferPlugs;
	private String RTG;
	
	private String emptyContainer;
	private String reachStacker;
	private String forkLifts;
	private String Trailers;
	private String gateCutOff;
	private String restrictionsOnLDT;
	private String dischargeDirectly;
	private String BBorOOG;
	private String currentWindowCharts;
	private String userName;
	private String createdDate;
 	
	// detail row
	
	private String berthNo;
	private String berthLength;
	private String depth;
	private String permittedWithoutTide;
	private String permittedWithTide;
	private String beamPermitted;
	private String noOfCranes;
	private String typeOfCranes;
	private String outreachOfCranes;
	private String airDraft;
	private String swlUnderHook;
	private String swlUnderSpreader;
	private String twinliftAvl;
	private String tandemLiftAvl;
	private String longitudinalClearance;
	private String cargoWidth;
	private String movesPerHr; 
	
	private String columnName;
	private String valueOne;
	private String valueTwo;
	private String valueThree;
	private String filePath;
	private int countcheck;
	private String errormesage;
	private Integer id;
	
	
	private String vesselid;
	private String sectorid;
	private double effcapacity;
	private double dailyhire;
	private double revisehire;
	private double noticedays;
	private String charterPeriodMinType;
	private String charterPeriodMinCount;
	private String charterPeriodMaxType;
	private String charterPeriodMaxCount;
	private double ewriamount;
	private double vesselcapacity;
	private double charterAmount;
	
	private String versionCount;
	
	
	private String shiftChangeTime;
	private String nightTimeOperationsPossible;
	private String BerthingUnberthing;
	private String overtimeApplicableonNormalDays;
	private String cabotageRestrictions;
	private String craneintheterminal;
	private String generalCargoBerth;
	private String nonCellularVessel;
	private String flagRestrictions;
	private String ballastorDeballast;
	private String armedGuardsWeapononboard;
	private String anchorageChargesapplicable;
	private String whetherBAPLIE22Accepted;
	private String cutOffTimingsloadplansubmission;
	
	
	public String getVersionCount() {
		return versionCount;
	}

	public void setVersionCount(String versionCount) {
		this.versionCount = versionCount;
	}

	public double getVesselcapacity() {
		return vesselcapacity;
	}

	public void setVesselcapacity(double vesselcapacity) {
		this.vesselcapacity = vesselcapacity;
	}

	public double getCharterAmount() {
		return charterAmount;
	}

	public void setCharterAmount(double charterAmount) {
		this.charterAmount = charterAmount;
	}

	private String charfromdate;
	private String chartodate;
	private String charterarrivalid;
	
	

	public String getCharfromdate() {
		return charfromdate;
	}

	public void setCharfromdate(String charfromdate) {
		this.charfromdate = charfromdate;
	}

	public String getChartodate() {
		return chartodate;
	}

	public void setChartodate(String chartodate) {
		this.chartodate = chartodate;
	}

	public String getVesselid() {
		return vesselid;
	}

	public void setVesselid(String vesselid) {
		this.vesselid = vesselid;
	}

	public String getSectorid() {
		return sectorid;
	}

	public void setSectorid(String sectorid) {
		this.sectorid = sectorid;
	}

	public double getEffcapacity() {
		return effcapacity;
	}

	public void setEffcapacity(double effcapacity) {
		this.effcapacity = effcapacity;
	}

	public double getDailyhire() {
		return dailyhire;
	}

	public void setDailyhire(double dailyhire) {
		this.dailyhire = dailyhire;
	}

	public double getRevisehire() {
		return revisehire;
	}

	public void setRevisehire(double revisehire) {
		this.revisehire = revisehire;
	}

	public double getNoticedays() {
		return noticedays;
	}

	public void setNoticedays(double noticedays) {
		this.noticedays = noticedays;
	}

	public String getCharterPeriodMinType() {
		return charterPeriodMinType;
	}

	public void setCharterPeriodMinType(String charterPeriodMinType) {
		this.charterPeriodMinType = charterPeriodMinType;
	}

	public String getCharterPeriodMinCount() {
		return charterPeriodMinCount;
	}

	public void setCharterPeriodMinCount(String charterPeriodMinCount) {
		this.charterPeriodMinCount = charterPeriodMinCount;
	}

	public String getCharterPeriodMaxType() {
		return charterPeriodMaxType;
	}

	public void setCharterPeriodMaxType(String charterPeriodMaxType) {
		this.charterPeriodMaxType = charterPeriodMaxType;
	}

	public String getCharterPeriodMaxCount() {
		return charterPeriodMaxCount;
	}

	public void setCharterPeriodMaxCount(String charterPeriodMaxCount) {
		this.charterPeriodMaxCount = charterPeriodMaxCount;
	}

	public double getEwriamount() {
		return ewriamount;
	}

	public void setEwriamount(double ewriamount) {
		this.ewriamount = ewriamount;
	}

	public int getCountcheck() {
		return countcheck;
	}

	public void setCountcheck(int countcheck) {
		this.countcheck = countcheck;
	}

	public String getErrormesage() {
		return errormesage;
	}

	public void setErrormesage(String errormesage) {
		this.errormesage = errormesage;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getColumnName() {
		return columnName;
	}

	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}

	public String getValueOne() {
		return valueOne;
	}

	public void setValueOne(String valueOne) {
		this.valueOne = valueOne;
	}

	public String getValueTwo() {
		return valueTwo;
	}

	public void setValueTwo(String valueTwo) {
		this.valueTwo = valueTwo;
	}

	public String getValueThree() {
		return valueThree;
	}

	public void setValueThree(String valueThree) {
		this.valueThree = valueThree;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPortIso() {
		return portIso;
	}

	public void setPortIso(String portIso) {
		this.portIso = portIso;
	}

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public String getPortAuthority() {
		return portAuthority;
	}

	public void setPortAuthority(String portAuthority) {
		this.portAuthority = portAuthority;
	}

	public String getTerminalName() {
		return terminalName;
	}

	public void setTerminalName(String terminalName) {
		this.terminalName = terminalName;
	}

	public String getPortOperator() {
		return portOperator;
	}

	public void setPortOperator(String portOperator) {
		this.portOperator = portOperator;
	}

	public String getStevedoringComp() {
		return stevedoringComp;
	}

	public void setStevedoringComp(String stevedoringComp) {
		this.stevedoringComp = stevedoringComp;
	}

	public String getMlwMeters() {
		return mlwMeters;
	}

	public void setMlwMeters(String mlwMeters) {
		this.mlwMeters = mlwMeters;
	}

	public String getGravityOfWater() {
		return gravityOfWater;
	}

	public void setGravityOfWater(String gravityOfWater) {
		this.gravityOfWater = gravityOfWater;
	}

	public String getRestrictions() {
		return restrictions;
	}

	public void setRestrictions(String restrictions) {
		this.restrictions = restrictions;
	}

	public String getTidalRange() {
		return tidalRange;
	}

	public void setTidalRange(String tidalRange) {
		this.tidalRange = tidalRange;
	}

	public String getBridgeName() {
		return bridgeName;
	}

	public void setBridgeName(String bridgeName) {
		this.bridgeName = bridgeName;
	}

	public String getTugsAvailable() {
		return tugsAvailable;
	}

	public void setTugsAvailable(String tugsAvailable) {
		this.tugsAvailable = tugsAvailable;
	}

	public String getMinTugsReq() {
		return minTugsReq;
	}

	public void setMinTugsReq(String minTugsReq) {
		this.minTugsReq = minTugsReq;
	}

	public String getBollardTugs() {
		return bollardTugs;
	}

	public void setBollardTugs(String bollardTugs) {
		this.bollardTugs = bollardTugs;
	}

	public String getAvgBerthDelay() {
		return avgBerthDelay;
	}

	public void setAvgBerthDelay(String avgBerthDelay) {
		this.avgBerthDelay = avgBerthDelay;
	}

	public String getAvgPilotageTime() {
		return avgPilotageTime;
	}

	public void setAvgPilotageTime(String avgPilotageTime) {
		this.avgPilotageTime = avgPilotageTime;
	}

	public String getRestrictionToPilot() {
		return restrictionToPilot;
	}

	public void setRestrictionToPilot(String restrictionToPilot) {
		this.restrictionToPilot = restrictionToPilot;
	}

	public String getBerthingSide() {
		return berthingSide;
	}

	public void setBerthingSide(String berthingSide) {
		this.berthingSide = berthingSide;
	}

	public String getNoOfBerth() {
		return noOfBerth;
	}

	public void setNoOfBerth(String noOfBerth) {
		this.noOfBerth = noOfBerth;
	}

	public String getRestrictionsOnNbr() {
		return restrictionsOnNbr;
	}

	public void setRestrictionsOnNbr(String restrictionsOnNbr) {
		this.restrictionsOnNbr = restrictionsOnNbr;
	}

	public String getBetweenEachBollards() {
		return betweenEachBollards;
	}

	public void setBetweenEachBollards(String betweenEachBollards) {
		this.betweenEachBollards = betweenEachBollards;
	}

	public String getCertifiedBollard() {
		return certifiedBollard;
	}

	public void setCertifiedBollard(String certifiedBollard) {
		this.certifiedBollard = certifiedBollard;
	}

	public String getYardArea() {
		return yardArea;
	}

	public void setYardArea(String yardArea) {
		this.yardArea = yardArea;
	}

	public String getReeferPlugs() {
		return reeferPlugs;
	}

	public void setReeferPlugs(String reeferPlugs) {
		this.reeferPlugs = reeferPlugs;
	}

	public String getRTG() {
		return RTG;
	}

	public void setRTG(String rTG) {
		RTG = rTG;
	}

	public String getEmptyContainer() {
		return emptyContainer;
	}

	public void setEmptyContainer(String emptyContainer) {
		this.emptyContainer = emptyContainer;
	}

	public String getReachStacker() {
		return reachStacker;
	}

	public void setReachStacker(String reachStacker) {
		this.reachStacker = reachStacker;
	}

	public String getForkLifts() {
		return forkLifts;
	}

	public void setForkLifts(String forkLifts) {
		this.forkLifts = forkLifts;
	}

	public String getTrailers() {
		return Trailers;
	}

	public void setTrailers(String trailers) {
		Trailers = trailers;
	}

	public String getGateCutOff() {
		return gateCutOff;
	}

	public void setGateCutOff(String gateCutOff) {
		this.gateCutOff = gateCutOff;
	}

	public String getRestrictionsOnLDT() {
		return restrictionsOnLDT;
	}

	public void setRestrictionsOnLDT(String restrictionsOnLDT) {
		this.restrictionsOnLDT = restrictionsOnLDT;
	}

	public String getDischargeDirectly() {
		return dischargeDirectly;
	}

	public void setDischargeDirectly(String dischargeDirectly) {
		this.dischargeDirectly = dischargeDirectly;
	}

	public String getBBorOOG() {
		return BBorOOG;
	}

	public void setBBorOOG(String bBorOOG) {
		BBorOOG = bBorOOG;
	}

	public String getCurrentWindowCharts() {
		return currentWindowCharts;
	}

	public void setCurrentWindowCharts(String currentWindowCharts) {
		this.currentWindowCharts = currentWindowCharts;
	}

	public String getBerthNo() {
		return berthNo;
	}

	public void setBerthNo(String berthNo) {
		this.berthNo = berthNo;
	}

	public String getBerthLength() {
		return berthLength;
	}

	public void setBerthLength(String berthLength) {
		this.berthLength = berthLength;
	}

	public String getDepth() {
		return depth;
	}

	public void setDepth(String depth) {
		this.depth = depth;
	}

	public String getPermittedWithoutTide() {
		return permittedWithoutTide;
	}

	public void setPermittedWithoutTide(String permittedWithoutTide) {
		this.permittedWithoutTide = permittedWithoutTide;
	}

	public String getPermittedWithTide() {
		return permittedWithTide;
	}

	public void setPermittedWithTide(String permittedWithTide) {
		this.permittedWithTide = permittedWithTide;
	}

	public String getBeamPermitted() {
		return beamPermitted;
	}

	public void setBeamPermitted(String beamPermitted) {
		this.beamPermitted = beamPermitted;
	}

	public String getNoOfCranes() {
		return noOfCranes;
	}

	public void setNoOfCranes(String noOfCranes) {
		this.noOfCranes = noOfCranes;
	}

	public String getTypeOfCranes() {
		return typeOfCranes;
	}

	public void setTypeOfCranes(String typeOfCranes) {
		this.typeOfCranes = typeOfCranes;
	}

	public String getOutreachOfCranes() {
		return outreachOfCranes;
	}

	public void setOutreachOfCranes(String outreachOfCranes) {
		this.outreachOfCranes = outreachOfCranes;
	}

	public String getAirDraft() {
		return airDraft;
	}

	public void setAirDraft(String airDraft) {
		this.airDraft = airDraft;
	}

	public String getSwlUnderHook() {
		return swlUnderHook;
	}

	public void setSwlUnderHook(String swlUnderHook) {
		this.swlUnderHook = swlUnderHook;
	}

	public String getSwlUnderSpreader() {
		return swlUnderSpreader;
	}

	public void setSwlUnderSpreader(String swlUnderSpreader) {
		this.swlUnderSpreader = swlUnderSpreader;
	}

	public String getTwinliftAvl() {
		return twinliftAvl;
	}

	public void setTwinliftAvl(String twinliftAvl) {
		this.twinliftAvl = twinliftAvl;
	}

	public String getTandemLiftAvl() {
		return tandemLiftAvl;
	}

	public void setTandemLiftAvl(String tandemLiftAvl) {
		this.tandemLiftAvl = tandemLiftAvl;
	}

	public String getLongitudinalClearance() {
		return longitudinalClearance;
	}

	public void setLongitudinalClearance(String longitudinalClearance) {
		this.longitudinalClearance = longitudinalClearance;
	}

	public String getCargoWidth() {
		return cargoWidth;
	}

	public void setCargoWidth(String cargoWidth) {
		this.cargoWidth = cargoWidth;
	}

	public String getMovesPerHr() {
		return movesPerHr;
	}

	public void setMovesPerHr(String movesPerHr) {
		this.movesPerHr = movesPerHr;
	}

	private List<VesselCharterBean> vesselcharterbean;

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getCharterfromdate() {
		return charterfromdate;
	}

	public void setCharterfromdate(String charterfromdate) {
		this.charterfromdate = charterfromdate;
	}

	public String getChartertodate() {
		return chartertodate;
	}

	public void setChartertodate(String chartertodate) {
		this.chartertodate = chartertodate;
	}

	public boolean isSuccess() {
		return isSuccess;
	}

	public void setSuccess(boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public List<VesselCharterBean> getVesselcharterbean() {
		return vesselcharterbean;
	}

	public void setVesselcharterbean(List<VesselCharterBean> vesselcharterbean) {
		this.vesselcharterbean = vesselcharterbean;
	}

	public String getCharterid() {
		return charterid;
	}

	public void setCharterid(String charterid) {
		this.charterid = charterid;
	}

	public double getCharteramount() {
		return charteramount;
	}

	public void setCharteramount(double charteramount) {
		this.charteramount = charteramount;
	}

	public String getCharterarrivalid() {
		return charterarrivalid;
	}

	public void setCharterarrivalid(String charterarrivalid) {
		this.charterarrivalid = charterarrivalid;
	}

	public String getShiftChangeTime() {
		return shiftChangeTime;
	}

	public void setShiftChangeTime(String shiftChangeTime) {
		this.shiftChangeTime = shiftChangeTime;
	}

	public String getNightTimeOperationsPossible() {
		return nightTimeOperationsPossible;
	}

	public void setNightTimeOperationsPossible(String nightTimeOperationsPossible) {
		this.nightTimeOperationsPossible = nightTimeOperationsPossible;
	}

	public String getBerthingUnberthing() {
		return BerthingUnberthing;
	}

	public void setBerthingUnberthing(String berthingUnberthing) {
		BerthingUnberthing = berthingUnberthing;
	}

	public String getOvertimeApplicableonNormalDays() {
		return overtimeApplicableonNormalDays;
	}

	public void setOvertimeApplicableonNormalDays(String overtimeApplicableonNormalDays) {
		this.overtimeApplicableonNormalDays = overtimeApplicableonNormalDays;
	}

	public String getCabotageRestrictions() {
		return cabotageRestrictions;
	}

	public void setCabotageRestrictions(String cabotageRestrictions) {
		this.cabotageRestrictions = cabotageRestrictions;
	}

	public String getCraneintheterminal() {
		return craneintheterminal;
	}

	public void setCraneintheterminal(String craneintheterminal) {
		this.craneintheterminal = craneintheterminal;
	}

	public String getGeneralCargoBerth() {
		return generalCargoBerth;
	}

	public void setGeneralCargoBerth(String generalCargoBerth) {
		this.generalCargoBerth = generalCargoBerth;
	}

	public String getNonCellularVessel() {
		return nonCellularVessel;
	}

	public void setNonCellularVessel(String nonCellularVessel) {
		this.nonCellularVessel = nonCellularVessel;
	}

	public String getFlagRestrictions() {
		return flagRestrictions;
	}

	public void setFlagRestrictions(String flagRestrictions) {
		this.flagRestrictions = flagRestrictions;
	}

	public String getBallastorDeballast() {
		return ballastorDeballast;
	}

	public void setBallastorDeballast(String ballastorDeballast) {
		this.ballastorDeballast = ballastorDeballast;
	}

	public String getArmedGuardsWeapononboard() {
		return armedGuardsWeapononboard;
	}

	public void setArmedGuardsWeapononboard(String armedGuardsWeapononboard) {
		this.armedGuardsWeapononboard = armedGuardsWeapononboard;
	}

	public String getAnchorageChargesapplicable() {
		return anchorageChargesapplicable;
	}

	public void setAnchorageChargesapplicable(String anchorageChargesapplicable) {
		this.anchorageChargesapplicable = anchorageChargesapplicable;
	}

	public String getWhetherBAPLIE22Accepted() {
		return whetherBAPLIE22Accepted;
	}

	public void setWhetherBAPLIE22Accepted(String whetherBAPLIE22Accepted) {
		this.whetherBAPLIE22Accepted = whetherBAPLIE22Accepted;
	}

	public String getCutOffTimingsloadplansubmission() {
		return cutOffTimingsloadplansubmission;
	}

	public void setCutOffTimingsloadplansubmission(String cutOffTimingsloadplansubmission) {
		this.cutOffTimingsloadplansubmission = cutOffTimingsloadplansubmission;
	}

}
