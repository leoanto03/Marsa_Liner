package com.feedertech.operations.vesselreport.arrivalcorrectionreport;

import java.util.List;

import com.feedertech.commercial.bunkerType.ArrivalBunkerTypeBean;
import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VESSEL_ARRIVAL_HDR", formCode = "F0117")
public class ArrivalCorrectionReportBean {
private String estimatestatus;
	private String vesselCode;
	private String voyageId;
	private String port;
	private String arrivalId;
	private String rowId1;
	private String arrivalIdCR;
	private String vesselName;
	private String	arrival_id;
	private String portCode;
	private String portSeq;
	private String vesselFlag;
	private String callSign;
	private String harbourDate;
	private String pilotStationDate;
	private String anchoredDate;
	private String anchoredAwayDate;
	private String pilotOnBoardDate;
	private String birthedOnDate;
	private String birthNo;
	private String noOfTugs;
	private String forward;
	private String after;
	private String expectDepartDate;
	private String berthingDelay;
	private String berthingDelayHour;
	private String berthingDelayMin;
	private String comments;
	private String tugBirthTime;
	private String flagOfficialNo;
	private List<ArrivalBunkerTypeBean> bunkerTypeList;
	private boolean isEdit = false;
	private String tug1Hour;
	private String tug1Min;
	private String tug2Hour;
	private String tug2Min;
	private String tug3Hour;
	private String tug3Min;
	private String tug4Hour;
	private String tug4Min;
	private String tug1;
	private String tug2;
	private String tug3;
	private String tug4;
	private String createdBy;
	private String pilotAway;
	private double prevDeptQuantity;
	private String eStatus;
	private String goStatus;
	private String foStatus;
	private Integer crcount;
	private String correctionId;
	
	private String voyageIdCR;
	private String vesselCodeCR;
	private String vesselFlagCR;
	private String portCR;
	private String portCodeCR;
	private String harbourDateCR;
	private String pilotStationDateCR;
	private String pilotAwayCR;
	private String anchoredDateCR;
	private String anchoredAwayDateCR;
	private String pilotOnBoardDateCR;
	private String birthedOnDateCR;
	private String birthNoCR;
	private String noOfTugsCR;
	private String forwardCR;
	private String afterCR;
	private String expectDepartDateCR;
	private String berthingDelayHourCR;
	private String berthingDelayMinCR;
	private String commentsCR;
	private String 	callSignCR;
	private String portSeqCR;
	private String tugBirthTimeCR;
	private String tug1HourCR;
	private String tug1MinCR;
	private String tug2HourCR;
	private String tug2MinCR;
	private String tug3HourCR;
	private String tug3MinCR;
	private String tug4HourCR;
	private String tug4MinCR;
	private Integer pilotHrsCR;
	private String berthingDelayCR;
	private String tug1CR;
	private String tug2CR;
	private String tug3CR;
	private String tug4CR;
	private String vesselNameCR;
	private String goStatusCR;
	private String foStatusCR;
	
	private List<ArrivalCorrectionReportBean> correctionList;


	
	//vessel performance
	private String voyageCode;
	private String fromDate;
	private String toDate;
	private String eosp;
	private String pilotStation;
	private String anchored;
	private String anchoredAway;
	private String pilotOnBoard;
	private String berthed;
	private String berthNo;
	private String draftFwd;
	private String draftAwt;
	private String etd;	
	
	private String departureDate;
	private String comLoading;
	private String compLoading;
	private String cmDischarged;
	private String pobForSail;
	private String vesselSail;
	private String compDischarge;
	private String cosp;
	private String vesselUnBerth;
	private String nxtPort;
	private String draftAf;
	private String draftFw;
	private String etaNxtPort;
	private String speed;
	private String miscCost;
	private String noOfHatches;
	private String totalHatches;
	private String gearBox;
	private double portStay;
	private String ancillaries;
	private String slotLoss;
	private String foConsumpionQty;
	private String goConsumptionQty;
	private String fuelSuppliedDate;
	private String foSuppliedQty;
	private String foSuppliedRate;
	private String goSuppliedQty;
	private String goSuppliedRate;
	
	private Integer slNo;
	private Integer noOfCalls;
	private String service;
	private String rot;
	private Integer weekNo;
	private String month;
	private Integer totalMoves;
	private String arrived;
	private Integer loading;
	private Integer dish;
	private String rotationNo;
	private String arrivedMonth;
	private Integer crans;
	private double berthStay;
	private double productivity;
	private Integer week;
	private String portISO;
	private double berthingDelay1;
	private String portCodeISO;
	private Integer pilotHrs;
	private String company;
	
	private String level1Approval;
	private String level2Approval;
	private String status;

	@AuditLoggable(fieldName = "vessel", displayName = "Vessel")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "voyage_id", displayName = "Voyage")
	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getArrivalId() {
		return arrivalId;
	}

	public void setArrivalId(String arrivalId) {
		this.arrivalId = arrivalId;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	@AuditLoggable(fieldName = "port_sequence", displayName = "Port Sequence")
	public String getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}

	@AuditLoggable(fieldName = "vessel_flag", displayName = "Vessel Flag")
	public String getVesselFlag() {
		return vesselFlag;
	}

	public void setVesselFlag(String vesselFlag) {
		this.vesselFlag = vesselFlag;
	}

	@AuditLoggable(fieldName = "to_port", displayName = "Port")
	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getCallSign() {
		return callSign;
	}

	public void setCallSign(String callSign) {
		this.callSign = callSign;
	}

	@AuditLoggable(fieldName = "vessel_arrived_harbour", displayName = "Vessel Arrived Outer Harbour(EOSP) ON")
	public String getHarbourDate() {
		return harbourDate;
	}

	public void setHarbourDate(String harbourDate) {
		this.harbourDate = harbourDate;
	}

	@AuditLoggable(fieldName = "vessel_pilot_station", displayName = "Vessel Arrived Pilot Station ON")
	public String getPilotStationDate() {
		return pilotStationDate;
	}

	public void setPilotStationDate(String pilotStationDate) {
		this.pilotStationDate = pilotStationDate;
	}

	@AuditLoggable(fieldName = "anchored", displayName = "Anchored ON")
	public String getAnchoredDate() {
		return anchoredDate;
	}

	public void setAnchoredDate(String anchoredDate) {
		this.anchoredDate = anchoredDate;
	}

	@AuditLoggable(fieldName = "pilot_on_board", displayName = "Pilot On Board ON")
	public String getPilotOnBoardDate() {
		return pilotOnBoardDate;
	}

	public void setPilotOnBoardDate(String pilotOnBoardDate) {
		this.pilotOnBoardDate = pilotOnBoardDate;
	}

	@AuditLoggable(fieldName = "berthed", displayName = "Berthed ON")
	public String getBirthedOnDate() {
		return birthedOnDate;
	}

	public void setBirthedOnDate(String birthedOnDate) {
		this.birthedOnDate = birthedOnDate;
	}

	@AuditLoggable(fieldName = "draff_fwd", displayName = "Arrival Draft FWD")
	public String getForward() {
		return forward;
	}

	public void setForward(String forward) {
		this.forward = forward;
	}

	@AuditLoggable(fieldName = "draff_aft", displayName = "Arrival Draft AFT")
	public String getAfter() {
		return after;
	}

	public void setAfter(String after) {
		this.after = after;
	}

	@AuditLoggable(fieldName = "etd", displayName = "Expected Time of Departure")
	public String getExpectDepartDate() {
		return expectDepartDate;
	}

	public void setExpectDepartDate(String expectDepartDate) {
		this.expectDepartDate = expectDepartDate;
	}

	
	

	public String getBerthingDelay() {
		return berthingDelay;
	}

	public void setBerthingDelay(String berthingDelay) {
		this.berthingDelay = berthingDelay;
	}

	@AuditLoggable(fieldName = "comments", displayName = "Comments")
	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public List<ArrivalBunkerTypeBean> getBunkerTypeList() {
		return bunkerTypeList;
	}

	public void setBunkerTypeList(List<ArrivalBunkerTypeBean> bunkerTypeList) {
		this.bunkerTypeList = bunkerTypeList;
	}

	public String getTugBirthTime() {
		return tugBirthTime;
	}

	public void setTugBirthTime(String tugBirthTime) {
		this.tugBirthTime = tugBirthTime;
	}

	public boolean getIsEdit() {
		return isEdit;
	}

	public void setIsEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	@AuditLoggable(fieldName = "berth_no", displayName = "Berth No")
	public String getBirthNo() {
		return birthNo;
	}

	public void setBirthNo(String birthNo) {
		this.birthNo = birthNo;
	}

	public String getNoOfTugs() {
		return noOfTugs;
	}

	public void setNoOfTugs(String noOfTugs) {
		this.noOfTugs = noOfTugs;
	}

	public String getFlagOfficialNo() {
		return flagOfficialNo;
	}

	public void setFlagOfficialNo(String flagOfficialNo) {
		this.flagOfficialNo = flagOfficialNo;
	}

	@AuditLoggable(fieldName = "anchored_away", displayName = "Anchor Aweigh")
	public String getAnchoredAwayDate() {
		return anchoredAwayDate;
	}

	public void setAnchoredAwayDate(String anchoredAwayDate) {
		this.anchoredAwayDate = anchoredAwayDate;
	}

	@AuditLoggable(fieldName = "sailing_delay_hrs", displayName = "Berthing Delay Hour")
	public String getBerthingDelayHour() {
		return berthingDelayHour;
	}

	public void setBerthingDelayHour(String berthingDelayHour) {
		this.berthingDelayHour = berthingDelayHour;
	}

	@AuditLoggable(fieldName = "sailing_delay_min", displayName = "Berthing Delay Min")
	public String getBerthingDelayMin() {
		return berthingDelayMin;
	}

	public void setBerthingDelayMin(String berthingDelayMin) {
		this.berthingDelayMin = berthingDelayMin;
	}

	@AuditLoggable(fieldName = "tug_1_hour", displayName = "Tug-1 Hour")
	public String getTug1Hour() {
		return tug1Hour;
	}

	public void setTug1Hour(String tug1Hour) {
		this.tug1Hour = tug1Hour;
	}

	@AuditLoggable(fieldName = "tug_1_min", displayName = "Tug-1 Min")
	public String getTug1Min() {
		return tug1Min;
	}

	public void setTug1Min(String tug1Min) {
		this.tug1Min = tug1Min;
	}

	@AuditLoggable(fieldName = "tug_2_hour", displayName = "Tug-2 Hour")
	public String getTug2Hour() {
		return tug2Hour;
	}

	public void setTug2Hour(String tug2Hour) {
		this.tug2Hour = tug2Hour;
	}

	@AuditLoggable(fieldName = "tug_3_hour", displayName = "Tug-3 Hour")
	public String getTug3Hour() {
		return tug3Hour;
	}

	public void setTug3Hour(String tug3Hour) {
		this.tug3Hour = tug3Hour;
	}

	@AuditLoggable(fieldName = "tug_2_min", displayName = "Tug-2 Min")
	public String getTug2Min() {
		return tug2Min;
	}

	public void setTug2Min(String tug2Min) {
		this.tug2Min = tug2Min;
	}

	@AuditLoggable(fieldName = "tug_3_min", displayName = "Tug-3 Min")
	public String getTug3Min() {
		return tug3Min;
	}

	public void setTug3Min(String tug3Min) {
		this.tug3Min = tug3Min;
	}

	@AuditLoggable(fieldName = "tug_4_hour", displayName = "Tug-4 Hour")
	public String getTug4Hour() {
		return tug4Hour;
	}

	public void setTug4Hour(String tug4Hour) {
		this.tug4Hour = tug4Hour;
	}

	@AuditLoggable(fieldName = "tug_4_min", displayName = "Tug-4 Min")
	public String getTug4Min() {
		return tug4Min;
	}

	public void setTug4Min(String tug4Min) {
		this.tug4Min = tug4Min;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getTug1() {
		return tug1;
	}

	public void setTug1(String tug1) {
		this.tug1 = tug1;
	}

	public String getTug2() {
		return tug2;
	}

	public void setTug2(String tug2) {
		this.tug2 = tug2;
	}

	public String getTug3() {
		return tug3;
	}

	public void setTug3(String tug3) {
		this.tug3 = tug3;
	}

	public String getTug4() {
		return tug4;
	}

	public void setTug4(String tug4) {
		this.tug4 = tug4;
	}

	@AuditLoggable(fieldName = "pilot_away", displayName = "Pilot Away/FEW")
	public String getPilotAway() {
		return pilotAway;
	}

	public void setPilotAway(String pilotAway) {
		this.pilotAway = pilotAway;
	}

	public double getPrevDeptQuantity() {
		return prevDeptQuantity;
	}

	public void setPrevDeptQuantity(double prevDeptQuantity) {
		this.prevDeptQuantity = prevDeptQuantity;
	}

	public String geteStatus() {
		return eStatus;
	}

	public void seteStatus(String eStatus) {
		this.eStatus = eStatus;
	}

	public String getGoStatus() {
		return goStatus;
	}

	public void setGoStatus(String goStatus) {
		this.goStatus = goStatus;
	}

	public String getFoStatus() {
		return foStatus;
	}

	public void setFoStatus(String foStatus) {
		this.foStatus = foStatus;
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

	public String getEosp() {
		return eosp;
	}

	public void setEosp(String eosp) {
		this.eosp = eosp;
	}

	public String getPilotStation() {
		return pilotStation;
	}

	public void setPilotStation(String pilotStation) {
		this.pilotStation = pilotStation;
	}

	public String getAnchored() {
		return anchored;
	}

	public void setAnchored(String anchored) {
		this.anchored = anchored;
	}

	public String getAnchoredAway() {
		return anchoredAway;
	}

	public void setAnchoredAway(String anchoredAway) {
		this.anchoredAway = anchoredAway;
	}

	public String getPilotOnBoard() {
		return pilotOnBoard;
	}

	public void setPilotOnBoard(String pilotOnBoard) {
		this.pilotOnBoard = pilotOnBoard;
	}

	public String getBerthed() {
		return berthed;
	}

	public void setBerthed(String berthed) {
		this.berthed = berthed;
	}

	public String getBerthNo() {
		return berthNo;
	}

	public void setBerthNo(String berthNo) {
		this.berthNo = berthNo;
	}

	public String getDraftFwd() {
		return draftFwd;
	}

	public void setDraftFwd(String draftFwd) {
		this.draftFwd = draftFwd;
	}

	public String getDraftAwt() {
		return draftAwt;
	}

	public void setDraftAwt(String draftAwt) {
		this.draftAwt = draftAwt;
	}

	public String getEtd() {
		return etd;
	}

	public void setEtd(String etd) {
		this.etd = etd;
	}

	public String getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(String departureDate) {
		this.departureDate = departureDate;
	}

	public String getComLoading() {
		return comLoading;
	}

	public void setComLoading(String comLoading) {
		this.comLoading = comLoading;
	}

	public String getCompLoading() {
		return compLoading;
	}

	public void setCompLoading(String compLoading) {
		this.compLoading = compLoading;
	}

	public String getCmDischarged() {
		return cmDischarged;
	}

	public void setCmDischarged(String cmDischarged) {
		this.cmDischarged = cmDischarged;
	}

	public String getPobForSail() {
		return pobForSail;
	}

	public void setPobForSail(String pobForSail) {
		this.pobForSail = pobForSail;
	}

	public String getVesselSail() {
		return vesselSail;
	}

	public void setVesselSail(String vesselSail) {
		this.vesselSail = vesselSail;
	}

	public String getCompDischarge() {
		return compDischarge;
	}

	public void setCompDischarge(String compDischarge) {
		this.compDischarge = compDischarge;
	}

	public String getCosp() {
		return cosp;
	}

	public void setCosp(String cosp) {
		this.cosp = cosp;
	}

	public String getVesselUnBerth() {
		return vesselUnBerth;
	}

	public void setVesselUnBerth(String vesselUnBerth) {
		this.vesselUnBerth = vesselUnBerth;
	}

	public String getNxtPort() {
		return nxtPort;
	}

	public void setNxtPort(String nxtPort) {
		this.nxtPort = nxtPort;
	}

	public String getDraftAf() {
		return draftAf;
	}

	public void setDraftAf(String draftAf) {
		this.draftAf = draftAf;
	}

	public String getDraftFw() {
		return draftFw;
	}

	public void setDraftFw(String draftFw) {
		this.draftFw = draftFw;
	}

	public String getEtaNxtPort() {
		return etaNxtPort;
	}

	public void setEtaNxtPort(String etaNxtPort) {
		this.etaNxtPort = etaNxtPort;
	}

	public String getSpeed() {
		return speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

	public String getMiscCost() {
		return miscCost;
	}

	public void setMiscCost(String miscCost) {
		this.miscCost = miscCost;
	}

	public String getNoOfHatches() {
		return noOfHatches;
	}

	public void setNoOfHatches(String noOfHatches) {
		this.noOfHatches = noOfHatches;
	}

	public String getTotalHatches() {
		return totalHatches;
	}

	public void setTotalHatches(String totalHatches) {
		this.totalHatches = totalHatches;
	}

	public String getGearBox() {
		return gearBox;
	}

	public void setGearBox(String gearBox) {
		this.gearBox = gearBox;
	}

	

	public double getPortStay() {
		return portStay;
	}

	public void setPortStay(double portStay) {
		this.portStay = portStay;
	}

	public String getAncillaries() {
		return ancillaries;
	}

	public void setAncillaries(String ancillaries) {
		this.ancillaries = ancillaries;
	}

	public String getSlotLoss() {
		return slotLoss;
	}

	public void setSlotLoss(String slotLoss) {
		this.slotLoss = slotLoss;
	}

	public String getFoConsumpionQty() {
		return foConsumpionQty;
	}

	public void setFoConsumpionQty(String foConsumpionQty) {
		this.foConsumpionQty = foConsumpionQty;
	}

	public String getGoConsumptionQty() {
		return goConsumptionQty;
	}

	public void setGoConsumptionQty(String goConsumptionQty) {
		this.goConsumptionQty = goConsumptionQty;
	}

	public String getFuelSuppliedDate() {
		return fuelSuppliedDate;
	}

	public void setFuelSuppliedDate(String fuelSuppliedDate) {
		this.fuelSuppliedDate = fuelSuppliedDate;
	}

	public String getFoSuppliedQty() {
		return foSuppliedQty;
	}

	public void setFoSuppliedQty(String foSuppliedQty) {
		this.foSuppliedQty = foSuppliedQty;
	}

	public String getFoSuppliedRate() {
		return foSuppliedRate;
	}

	public void setFoSuppliedRate(String foSuppliedRate) {
		this.foSuppliedRate = foSuppliedRate;
	}

	public String getGoSuppliedQty() {
		return goSuppliedQty;
	}

	public void setGoSuppliedQty(String goSuppliedQty) {
		this.goSuppliedQty = goSuppliedQty;
	}

	public String getGoSuppliedRate() {
		return goSuppliedRate;
	}

	public void setGoSuppliedRate(String goSuppliedRate) {
		this.goSuppliedRate = goSuppliedRate;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public Integer getNoOfCalls() {
		return noOfCalls;
	}

	public void setNoOfCalls(Integer noOfCalls) {
		this.noOfCalls = noOfCalls;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getRot() {
		return rot;
	}

	public void setRot(String rot) {
		this.rot = rot;
	}

	public Integer getWeekNo() {
		return weekNo;
	}

	public void setWeekNo(Integer weekNo) {
		this.weekNo = weekNo;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public Integer getSlNo() {
		return slNo;
	}

	public void setSlNo(Integer slNo) {
		this.slNo = slNo;
	}

	

	public Integer getTotalMoves() {
		return totalMoves;
	}

	public void setTotalMoves(Integer totalMoves) {
		this.totalMoves = totalMoves;
	}

	public String getArrived() {
		return arrived;
	}

	public void setArrived(String arrived) {
		this.arrived = arrived;
	}

	public Integer getLoading() {
		return loading;
	}

	public void setLoading(Integer loading) {
		this.loading = loading;
	}

	public Integer getDish() {
		return dish;
	}

	public void setDish(Integer dish) {
		this.dish = dish;
	}

	

	public String getRotationNo() {
		return rotationNo;
	}

	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}

	public String getArrivedMonth() {
		return arrivedMonth;
	}

	public void setArrivedMonth(String arrivedMonth) {
		this.arrivedMonth = arrivedMonth;
	}

	public Integer getCrans() {
		return crans;
	}

	public void setCrans(Integer crans) {
		this.crans = crans;
	}

	public double getBerthStay() {
		return berthStay;
	}

	public void setBerthStay(double berthStay) {
		this.berthStay = berthStay;
	}

	public double getProductivity() {
		return productivity;
	}

	public void setProductivity(double productivity) {
		this.productivity = productivity;
	}

	public Integer getWeek() {
		return week;
	}

	public void setWeek(Integer week) {
		this.week = week;
	}

	public String getPortISO() {
		return portISO;
	}

	public void setPortISO(String portISO) {
		this.portISO = portISO;
	}

	public double getBerthingDelay1() {
		return berthingDelay1;
	}

	public void setBerthingDelay1(double berthingDelay1) {
		this.berthingDelay1 = berthingDelay1;
	}

	public String getPortCodeISO() {
		return portCodeISO;
	}

	public void setPortCodeISO(String portCodeISO) {
		this.portCodeISO = portCodeISO;
	}

	public Integer getPilotHrs() {
		return pilotHrs;
	}

	public void setPilotHrs(Integer pilotHrs) {
		this.pilotHrs = pilotHrs;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getArrivalIdCR() {
		return arrivalIdCR;
	}

	public void setArrivalIdCR(String arrivalIdCR) {
		this.arrivalIdCR = arrivalIdCR;
	}

	public String getLevel1Approval() {
		return level1Approval;
	}

	public void setLevel1Approval(String level1Approval) {
		this.level1Approval = level1Approval;
	}

	public String getLevel2Approval() {
		return level2Approval;
	}

	public void setLevel2Approval(String level2Approval) {
		this.level2Approval = level2Approval;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getArrival_id() {
		return arrival_id;
	}

	public void setArrival_id(String arrival_id) {
		this.arrival_id = arrival_id;
	}

	public String getEstimatestatus() {
		return estimatestatus;
	}

	public void setEstimatestatus(String estimatestatus) {
		this.estimatestatus = estimatestatus;
	}

	public Integer getCrcount() {
		return crcount;
	}

	public void setCrcount(Integer crcount) {
		this.crcount = crcount;
	}

	public String getCorrectionId() {
		return correctionId;
	}

	public void setCorrectionId(String correctionId) {
		this.correctionId = correctionId;
	}

	public String getVoyageIdCR() {
		return voyageIdCR;
	}

	public void setVoyageIdCR(String voyageIdCR) {
		this.voyageIdCR = voyageIdCR;
	}

	public String getVesselCodeCR() {
		return vesselCodeCR;
	}

	public void setVesselCodeCR(String vesselCodeCR) {
		this.vesselCodeCR = vesselCodeCR;
	}

	public String getVesselFlagCR() {
		return vesselFlagCR;
	}

	public void setVesselFlagCR(String vesselFlagCR) {
		this.vesselFlagCR = vesselFlagCR;
	}

	public String getPortCR() {
		return portCR;
	}

	public void setPortCR(String portCR) {
		this.portCR = portCR;
	}

	public String getHarbourDateCR() {
		return harbourDateCR;
	}

	public void setHarbourDateCR(String harbourDateCR) {
		this.harbourDateCR = harbourDateCR;
	}

	public String getPilotStationDateCR() {
		return pilotStationDateCR;
	}

	public void setPilotStationDateCR(String pilotStationDateCR) {
		this.pilotStationDateCR = pilotStationDateCR;
	}

	public String getPilotAwayCR() {
		return pilotAwayCR;
	}

	public void setPilotAwayCR(String pilotAwayCR) {
		this.pilotAwayCR = pilotAwayCR;
	}

	public String getAnchoredDateCR() {
		return anchoredDateCR;
	}

	public void setAnchoredDateCR(String anchoredDateCR) {
		this.anchoredDateCR = anchoredDateCR;
	}

	public String getAnchoredAwayDateCR() {
		return anchoredAwayDateCR;
	}

	public void setAnchoredAwayDateCR(String anchoredAwayDateCR) {
		this.anchoredAwayDateCR = anchoredAwayDateCR;
	}

	public String getPilotOnBoardDateCR() {
		return pilotOnBoardDateCR;
	}

	public void setPilotOnBoardDateCR(String pilotOnBoardDateCR) {
		this.pilotOnBoardDateCR = pilotOnBoardDateCR;
	}

	public String getBirthedOnDateCR() {
		return birthedOnDateCR;
	}

	public void setBirthedOnDateCR(String birthedOnDateCR) {
		this.birthedOnDateCR = birthedOnDateCR;
	}

	public String getBirthNoCR() {
		return birthNoCR;
	}

	public void setBirthNoCR(String birthNoCR) {
		this.birthNoCR = birthNoCR;
	}

	public String getNoOfTugsCR() {
		return noOfTugsCR;
	}

	public void setNoOfTugsCR(String noOfTugsCR) {
		this.noOfTugsCR = noOfTugsCR;
	}

	public String getForwardCR() {
		return forwardCR;
	}

	public void setForwardCR(String forwardCR) {
		this.forwardCR = forwardCR;
	}

	public String getAfterCR() {
		return afterCR;
	}

	public void setAfterCR(String afterCR) {
		this.afterCR = afterCR;
	}

	public String getExpectDepartDateCR() {
		return expectDepartDateCR;
	}

	public void setExpectDepartDateCR(String expectDepartDateCR) {
		this.expectDepartDateCR = expectDepartDateCR;
	}

	public String getBerthingDelayHourCR() {
		return berthingDelayHourCR;
	}

	public void setBerthingDelayHourCR(String berthingDelayHourCR) {
		this.berthingDelayHourCR = berthingDelayHourCR;
	}

	public String getBerthingDelayMinCR() {
		return berthingDelayMinCR;
	}

	public void setBerthingDelayMinCR(String berthingDelayMinCR) {
		this.berthingDelayMinCR = berthingDelayMinCR;
	}

	public String getCommentsCR() {
		return commentsCR;
	}

	public void setCommentsCR(String commentsCR) {
		this.commentsCR = commentsCR;
	}

	public String getCallSignCR() {
		return callSignCR;
	}

	public void setCallSignCR(String callSignCR) {
		this.callSignCR = callSignCR;
	}

	public String getPortSeqCR() {
		return portSeqCR;
	}

	public void setPortSeqCR(String portSeqCR) {
		this.portSeqCR = portSeqCR;
	}

	public String getTugBirthTimeCR() {
		return tugBirthTimeCR;
	}

	public void setTugBirthTimeCR(String tugBirthTimeCR) {
		this.tugBirthTimeCR = tugBirthTimeCR;
	}

	public String getTug1HourCR() {
		return tug1HourCR;
	}

	public void setTug1HourCR(String tug1HourCR) {
		this.tug1HourCR = tug1HourCR;
	}

	public String getTug1MinCR() {
		return tug1MinCR;
	}

	public void setTug1MinCR(String tug1MinCR) {
		this.tug1MinCR = tug1MinCR;
	}

	public String getTug2HourCR() {
		return tug2HourCR;
	}

	public void setTug2HourCR(String tug2HourCR) {
		this.tug2HourCR = tug2HourCR;
	}

	public String getTug2MinCR() {
		return tug2MinCR;
	}

	public void setTug2MinCR(String tug2MinCR) {
		this.tug2MinCR = tug2MinCR;
	}

	public String getTug3HourCR() {
		return tug3HourCR;
	}

	public void setTug3HourCR(String tug3HourCR) {
		this.tug3HourCR = tug3HourCR;
	}

	public String getTug3MinCR() {
		return tug3MinCR;
	}

	public void setTug3MinCR(String tug3MinCR) {
		this.tug3MinCR = tug3MinCR;
	}

	public String getTug4HourCR() {
		return tug4HourCR;
	}

	public void setTug4HourCR(String tug4HourCR) {
		this.tug4HourCR = tug4HourCR;
	}

	public String getTug4MinCR() {
		return tug4MinCR;
	}

	public void setTug4MinCR(String tug4MinCR) {
		this.tug4MinCR = tug4MinCR;
	}

	public Integer getPilotHrsCR() {
		return pilotHrsCR;
	}

	public void setPilotHrsCR(Integer pilotHrsCR) {
		this.pilotHrsCR = pilotHrsCR;
	}

	public String getPortCodeCR() {
		return portCodeCR;
	}

	public void setPortCodeCR(String portCodeCR) {
		this.portCodeCR = portCodeCR;
	}

	public String getBerthingDelayCR() {
		return berthingDelayCR;
	}

	public void setBerthingDelayCR(String berthingDelayCR) {
		this.berthingDelayCR = berthingDelayCR;
	}

	public String getTug1CR() {
		return tug1CR;
	}

	public void setTug1CR(String tug1cr) {
		tug1CR = tug1cr;
	}

	public String getTug2CR() {
		return tug2CR;
	}

	public void setTug2CR(String tug2cr) {
		tug2CR = tug2cr;
	}

	public String getTug3CR() {
		return tug3CR;
	}

	public void setTug3CR(String tug3cr) {
		tug3CR = tug3cr;
	}

	public String getTug4CR() {
		return tug4CR;
	}

	public void setTug4CR(String tug4cr) {
		tug4CR = tug4cr;
	}

	public String getVesselNameCR() {
		return vesselNameCR;
	}

	public void setVesselNameCR(String vesselNameCR) {
		this.vesselNameCR = vesselNameCR;
	}

	public List<ArrivalCorrectionReportBean> getCorrectionList() {
		return correctionList;
	}

	public void setCorrectionList(List<ArrivalCorrectionReportBean> correctionList) {
		this.correctionList = correctionList;
	}

	public String getGoStatusCR() {
		return goStatusCR;
	}

	public void setGoStatusCR(String goStatusCR) {
		this.goStatusCR = goStatusCR;
	}

	public String getFoStatusCR() {
		return foStatusCR;
	}

	public void setFoStatusCR(String foStatusCR) {
		this.foStatusCR = foStatusCR;
	}

	public String getRowId1() {
		return rowId1;
	}

	public void setRowId1(String rowId1) {
		this.rowId1 = rowId1;
	}
	

	
	
	

}
