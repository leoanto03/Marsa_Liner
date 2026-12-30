package com.feedertech.operations.vesselreport.departurecorrectionreport;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VESSEL_DEPARTURE_HDR", formCode = "F0122")
public class DepartureCorrectionReportBean {

	private Integer crreqid;
	private String vesselCode;
	private String voyageId;
	private String port;
	private String departureId;
	private String departureIdCR;
	private String	departure_id;
	private String vesselName;
	private String portCode;
	private String portSeq;
	private String commencedDischarge;
	private String completedDischarge = null;
	private String commencedLoading = null;
	private String completedLoading = null;
	private String vesselReadyForSail = null;
	private String pobForSailing = null;
	private int noOfTugsForSailing;
	private String vesselUnberthed = null;
	private String cosp = null;
	private String nextport = null;
	private String etaNextPort = null;
	private String dftAft = null;
	private String dftFwd = null;
	private String hatchCoverMoves = null;
	private int usedCranes;
	private String totalCraneWrkHrs = "00:00";
	private int totalMoves;
	private float netProductvity;
	private String remarks = null;
	private String gearBox;
	private String tugUnBirthTime;
	private String estimatestatus;
	
	private String speed;
	private String miscellaneousCost;
	private String slotLoss;
	private String departureDate;
	private int countStatus = 0;
	private String dummy;
	private String operationalDelayHrs = null;
	private String vesselRelatedHrs = null;
	private String sailingDelayHrs = "";
	private String operationalDelayMin = null;
	private String vesselRelatedMin = null;
	private String sailingDelayMin = "";
	private String ancillaries;
	private String portstay;
	private String tug1Hour;
	private String tug1Min;
	private String tug2Hour;
	private String tug2Min;
	private String tug3Hour;
	private String tug3Min;
	private String tug4Hour;
	private String tug4Min;
	private Integer totalHatchCoverMoves;
	private String createdBy;
	private String operationalDelay = null;
	private String vesselRelatedDelay = null;
	private String sailingDelay = "";
	private String tug1;
	private String tug2;
	private String tug3;
	private String tug4;
	private String totalUnBerthingTime;
    private Double underDeck;
    private Double onDeck;    
	private String foConsumpionQty;
	private String goConsumptionQty;
	private String fuelSuppliedDate;
	private String foSuppliedQty;
	private String foSuppliedRate;
	private String goSuppliedQty;
	private String goSuppliedRate;
	private double robQuantity;
	private String eStatus;
	private String goStatus;
	private String foStatus;
	private String level1Approval;
	private String level2Approval;
	private String status;
	private Integer estimateOverTime;
	private Double pilotHrs;
	private String moorBoattHrs;
	private String company;
	private Double numOfBerth;
	
	private String fromDate;
	private String toDate;
	List<DepartureCorrectionReportBean> correctionList;
	private String departureDateCR;
	private String portCodeCR;
	private String voyageIdCR;
	private String vesselNameCR;
	private String vesselCodeCR;
	private String commencedDischargeCR;
	private String completedDischargeCR;
	private String commencedLoadingCR;
	private String completedLoadingCR;
	private String vesselReadyForSailCR;
	private String pobForSailingCR;
	private String vesselUnberthedCR;
	private String cospCR;
	private String etaNextPortCR;
	private String sailingDelayCR;
	private String operationalDelayCR;
	private String vesselRelatedDelayCR;
	private String nextportCR;
	private String dftAftCR;
	private String dftFwdCR;
	private String noOfTugsForSailingCR;
	private String remarksCR;
	private String totalMovesCR;
	private String totalUnBerthingTimeCR;
	private String netProductvityCR;
	private String totalCraneWrkHrsCR;
	private String speedCR;
	private String hatchCoverMovesCR;
	private String totalHatchCoverMovesCR;
	private String portSeqCR;
	private String portCR;
	private String miscellaneousCostCR;
	private String slotLossCR;
	private String gearBoxCR;
	private String portStayHoursCR;
	private String portStayMinsCR;
	private String tug1HourCR;
	private String tug1MinCR;
	private String tug2HourCR;
	private String tug2MinCR;
	private String tug3HourCR;
	private String tug3MinCR;
	private String tug4HourCR;
	private String tug4MinCR;
	private String fuelSuppliedDateCR;
	private String estimateOverTimeCR;
	private String 	pilotHrsCR;
	private String numOfBerthCR;
	
	
	public Double getUnderDeck() {
		return underDeck;
	}

	public void setUnderDeck(Double underDeck) {
		this.underDeck = underDeck;
	}

	public Double getOnDeck() {
		return onDeck;
	}

	public void setOnDeck(Double onDeck) {
		this.onDeck = onDeck;
	}

	public String getMoorBoattHrs() {
		return moorBoattHrs;
	}

	public void setMoorBoattHrs(String moorBoattHrs) {
		this.moorBoattHrs = moorBoattHrs;
	}

	public String getOperationalDelayMin() {
		return operationalDelayMin;
	}

	public void setOperationalDelayMin(String operationalDelayMin) {
		this.operationalDelayMin = operationalDelayMin;
	}

	public String getVesselRelatedMin() {
		return vesselRelatedMin;
	}

	public void setVesselRelatedMin(String vesselRelatedMin) {
		this.vesselRelatedMin = vesselRelatedMin;
	}

	public String getSailingDelayMin() {
		return sailingDelayMin;
	}

	public void setSailingDelayMin(String sailingDelayMin) {
		this.sailingDelayMin = sailingDelayMin;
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

	@AuditLoggable(fieldName = "tug_2_min", displayName = "Tug-2 Min")
	public String getTug2Min() {
		return tug2Min;
	}

	public void setTug2Min(String tug2Min) {
		this.tug2Min = tug2Min;
	}

	@AuditLoggable(fieldName = "tug_3_hour", displayName = "Tug-3 Hour")
	public String getTug3Hour() {
		return tug3Hour;
	}

	public void setTug3Hour(String tug3Hour) {
		this.tug3Hour = tug3Hour;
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

	public String getPortstay() {
		return portstay;
	}

	public void setPortstay(String portstay) {
		this.portstay = portstay;
	}

	private List<BunkerTypeBean> bunkerTypeList;
	private List<Integer> containerLoadList;

	private List<Integer> containerDischargeList;

	private List<Integer> containerBoardList;

	private List<Integer> noOfTugsForSailingList;
	private List<DepartureCorrectionCraneBean> craneList = new ArrayList<DepartureCorrectionCraneBean>();

	private Integer portStayMins;
	private Integer portStayHours;
	private List<Integer> portStayDaysList;
	private List<Integer> portStayTimeList;
	private boolean isEdit = false;

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "voyage_no", displayName = "Voyage")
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

	@AuditLoggable(fieldName = "vessel_name", displayName = "Vessel")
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

	@AuditLoggable(fieldName = "port_id", displayName = "Port")
	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public List<BunkerTypeBean> getBunkerTypeList() {
		return bunkerTypeList;
	}

	public void setBunkerTypeList(List<BunkerTypeBean> bunkerTypeList) {
		this.bunkerTypeList = bunkerTypeList;
	}

	public boolean getIsEdit() {
		return isEdit;
	}

	public void setIsEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getDepartureId() {
		return departureId;
	}

	public void setDepartureId(String departureId) {
		this.departureId = departureId;
	}

	@AuditLoggable(fieldName = "commenced_discharge", displayName = "Commenced Discharge")
	public String getCommencedDischarge() {
		return commencedDischarge;
	}

	public void setCommencedDischarge(String commencedDischarge) {
		this.commencedDischarge = commencedDischarge;
	}

	@AuditLoggable(fieldName = "completed_discharge", displayName = "Completed Discharge")
	public String getCompletedDischarge() {
		return completedDischarge;
	}

	public void setCompletedDischarge(String completedDischarge) {
		this.completedDischarge = completedDischarge;
	}

	@AuditLoggable(fieldName = "commenced_loading", displayName = "Commenced Loading")
	public String getCommencedLoading() {
		return commencedLoading;
	}

	public void setCommencedLoading(String commencedLoading) {
		this.commencedLoading = commencedLoading;
	}

	@AuditLoggable(fieldName = "completed_loading", displayName = "Completed Loading")
	public String getCompletedLoading() {
		return completedLoading;
	}

	public void setCompletedLoading(String completedLoading) {
		this.completedLoading = completedLoading;
	}

	@AuditLoggable(fieldName = "contacted_pilot_for_sail", displayName = "Vessel Ready for Sailing")
	public String getVesselReadyForSail() {
		return vesselReadyForSail;
	}

	public void setVesselReadyForSail(String vesselReadyForSail) {
		this.vesselReadyForSail = vesselReadyForSail;
	}

	@AuditLoggable(fieldName = "pob_for_sailing", displayName = "P.O.B for Sailing")
	public String getPobForSailing() {
		return pobForSailing;
	}

	public void setPobForSailing(String pobForSailing) {
		this.pobForSailing = pobForSailing;
	}

	public int getNoOfTugsForSailing() {
		return noOfTugsForSailing;
	}

	public void setNoOfTugsForSailing(int noOfTugsForSailing) {
		this.noOfTugsForSailing = noOfTugsForSailing;
	}

	@AuditLoggable(fieldName = "vessel_sailed", displayName = "Vessel Unberthed")
	public String getVesselUnberthed() {
		return vesselUnberthed;
	}

	public void setVesselUnberthed(String vesselUnberthed) {
		this.vesselUnberthed = vesselUnberthed;
	}

	@AuditLoggable(fieldName = "cosp", displayName = "Commencement of Sea Passage(COSP)")
	public String getCosp() {
		return cosp;
	}

	public void setCosp(String cosp) {
		this.cosp = cosp;
	}

	public String getOperationalDelayHrs() {
		return operationalDelayHrs;
	}

	public void setOperationalDelayHrs(String operationalDelayHrs) {
		this.operationalDelayHrs = operationalDelayHrs;
	}

	public String getVesselRelatedHrs() {
		return vesselRelatedHrs;
	}

	public void setVesselRelatedHrs(String vesselRelatedHrs) {
		this.vesselRelatedHrs = vesselRelatedHrs;
	}

	@AuditLoggable(fieldName = "next_port", displayName = "Next Port")
	public String getNextport() {
		return nextport;
	}

	public void setNextport(String nextport) {
		this.nextport = nextport;
	}

	@AuditLoggable(fieldName = "eta_next_port", displayName = "ETA Next Port")
	public String getEtaNextPort() {
		return etaNextPort;
	}

	public void setEtaNextPort(String etaNextPort) {
		this.etaNextPort = etaNextPort;
	}

	@AuditLoggable(fieldName = "Draft_Aft", displayName = "Draft Aft")
	public String getDftAft() {
		return dftAft;
	}

	public void setDftAft(String dftAft) {
		this.dftAft = dftAft;
	}

	@AuditLoggable(fieldName = "Draft_Fwd", displayName = "Draft Fwd")
	public String getDftFwd() {
		return dftFwd;
	}

	public void setDftFwd(String dftFwd) {
		this.dftFwd = dftFwd;
	}

	@AuditLoggable(fieldName = "hatch_cover_moves", displayName = "Hatch Cover Moves")
	public String getHatchCoverMoves() {
		return hatchCoverMoves;
	}

	public void setHatchCoverMoves(String hatchCoverMoves) {
		this.hatchCoverMoves = hatchCoverMoves;
	}

	public int getUsedCranes() {
		return usedCranes;
	}

	public void setUsedCranes(int usedCranes) {
		this.usedCranes = usedCranes;
	}

	@AuditLoggable(fieldName = "TOTAL_HRS_MIN", displayName = "Total Crane Working Hours")
	public String getTotalCraneWrkHrs() {
		return totalCraneWrkHrs;
	}

	public void setTotalCraneWrkHrs(String totalCraneWrkHrs) {
		this.totalCraneWrkHrs = totalCraneWrkHrs;
	}

	@AuditLoggable(fieldName = "TOTAL_MOVES", displayName = "Total Moves")
	public int getTotalMoves() {
		return totalMoves;
	}

	public void setTotalMoves(int totalMoves) {
		this.totalMoves = totalMoves;
	}

	@AuditLoggable(fieldName = "NET_PRODUCTIVITY", displayName = "Net Productivity")
	public float getNetProductvity() {
		return netProductvity;
	}

	public void setNetProductvity(float netProductvity) {
		this.netProductvity = netProductvity;
	}

	@AuditLoggable(fieldName = "remarks", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@AuditLoggable(fieldName = "gear_box", displayName = "Gearbox")
	public String getGearBox() {
		return gearBox;
	}

	public void setGearBox(String gearBox) {
		this.gearBox = gearBox;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	@AuditLoggable(fieldName = "tug_unberthing_hrs", displayName = "Tug UnBerth Time")
	public String getTugUnBirthTime() {
		return tugUnBirthTime;
	}

	public void setTugUnBirthTime(String tugUnBirthTime) {
		this.tugUnBirthTime = tugUnBirthTime;
	}

	@AuditLoggable(fieldName = "Speed", displayName = "speed")
	public String getSpeed() {
		return speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

	@AuditLoggable(fieldName = "MISC_COST", displayName = "Miscellaneous Cost")
	public String getMiscellaneousCost() {
		return miscellaneousCost;
	}

	public void setMiscellaneousCost(String miscellaneousCost) {
		this.miscellaneousCost = miscellaneousCost;
	}

	@AuditLoggable(fieldName = "SLOT_LOSS", displayName = "Slot Loss")
	public String getSlotLoss() {
		return slotLoss;
	}

	public void setSlotLoss(String slotLoss) {
		this.slotLoss = slotLoss;
	}

	public List<Integer> getContainerLoadList() {
		return containerLoadList;
	}

	public void setContainerLoadList(List<Integer> containerLoadList) {
		this.containerLoadList = containerLoadList;
	}

	public List<Integer> getContainerDischargeList() {
		return containerDischargeList;
	}

	public void setContainerDischargeList(List<Integer> containerDischargeList) {
		this.containerDischargeList = containerDischargeList;
	}

	public List<Integer> getContainerBoardList() {
		return containerBoardList;
	}

	public void setContainerBoardList(List<Integer> containerBoardList) {
		this.containerBoardList = containerBoardList;
	}

	@AuditLoggable(fieldName = "departure_dt", displayName = "Departure Date")
	public String getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(String departureDate) {
		this.departureDate = departureDate;
	}

	public int getCountStatus() {
		return countStatus;
	}

	public void setCountStatus(int countStatus) {
		this.countStatus = countStatus;
	}

	public String getDummy() {
		return dummy;
	}

	public void setDummy(String dummy) {
		this.dummy = dummy;
	}

	public String getSailingDelayHrs() {
		return sailingDelayHrs;
	}

	public void setSailingDelayHrs(String sailingDelayHrs) {
		this.sailingDelayHrs = sailingDelayHrs;
	}

	public List<Integer> getNoOfTugsForSailingList() {
		return noOfTugsForSailingList;
	}

	public void setNoOfTugsForSailingList(List<Integer> noOfTugsForSailingList) {
		this.noOfTugsForSailingList = noOfTugsForSailingList;
	}

	public List<DepartureCorrectionCraneBean> getCraneList() {
		return craneList;
	}

	public void setCraneList(List<DepartureCorrectionCraneBean> craneList) {
		this.craneList = craneList;
	}

	public List<Integer> getPortStayDaysList() {
		return portStayDaysList;
	}

	public void setPortStayDaysList(List<Integer> portStayDaysList) {
		this.portStayDaysList = portStayDaysList;
	}

	public List<Integer> getPortStayTimeList() {
		return portStayTimeList;
	}

	public void setPortStayTimeList(List<Integer> portStayTimeList) {
		this.portStayTimeList = portStayTimeList;
	}

	@AuditLoggable(fieldName = "Ancillaries", displayName = "No. Of Auxillaries")
	public String getAncillaries() {
		return ancillaries;
	}

	public void setAncillaries(String ancillaries) {
		this.ancillaries = ancillaries;
	}

	@AuditLoggable(fieldName = "port_stay", displayName = "Port Stay Min")
	public Integer getPortStayMins() {
		return portStayMins;
	}

	public void setPortStayMins(Integer portStayMins) {
		this.portStayMins = portStayMins;
	}

	@AuditLoggable(fieldName = "port_stay", displayName = "Port Stay Hour")
	public Integer getPortStayHours() {
		return portStayHours;
	}

	public void setPortStayHours(Integer portStayHours) {
		this.portStayHours = portStayHours;
	}

	@AuditLoggable(fieldName = "total_hatch_cover_moves", displayName = "Total Hatch Cover Moves")
	public Integer getTotalHatchCoverMoves() {
		return totalHatchCoverMoves;
	}

	public void setTotalHatchCoverMoves(Integer totalHatchCoverMoves) {
		this.totalHatchCoverMoves = totalHatchCoverMoves;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	@AuditLoggable(fieldName = "Operational_Delay", displayName = "Operational Delay")
	public String getOperationalDelay() {
		return operationalDelay;
	}

	public void setOperationalDelay(String operationalDelay) {
		this.operationalDelay = operationalDelay;
	}

	@AuditLoggable(fieldName = "VesselRelated_Delay", displayName = "Vessel Related Delay")
	public String getVesselRelatedDelay() {
		return vesselRelatedDelay;
	}

	public void setVesselRelatedDelay(String vesselRelatedDelay) {
		this.vesselRelatedDelay = vesselRelatedDelay;
	}

	@AuditLoggable(fieldName = "berthing_Delay", displayName = "Sailing Delay")
	public String getSailingDelay() {
		return sailingDelay;
	}

	public void setSailingDelay(String sailingDelay) {
		this.sailingDelay = sailingDelay;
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

	public String getTotalUnBerthingTime() {
		return totalUnBerthingTime;
	}

	public void setTotalUnBerthingTime(String totalUnBerthingTime) {
		this.totalUnBerthingTime = totalUnBerthingTime;
	}

	@AuditLoggable(fieldName = "foConsumpionQty", displayName = "Fo Consumption Qty")
	public String getFoConsumpionQty() {
		return foConsumpionQty;
	}

	public void setFoConsumpionQty(String foConsumpionQty) {
		this.foConsumpionQty = foConsumpionQty;
	}

	@AuditLoggable(fieldName = "goConsumptionQty", displayName = "Go Consumption Qty")
	public String getGoConsumptionQty() {
		return goConsumptionQty;
	}

	public void setGoConsumptionQty(String goConsumptionQty) {
		this.goConsumptionQty = goConsumptionQty;
	}

	@AuditLoggable(fieldName = "fuelSuppliedDate", displayName = "Fuel Supplied Date")
	public String getFuelSuppliedDate() {
		return fuelSuppliedDate;
	}

	public void setFuelSuppliedDate(String fuelSuppliedDate) {
		this.fuelSuppliedDate = fuelSuppliedDate;
	}

	@AuditLoggable(fieldName = "foSuppliedQty", displayName = "Fo Supplied Qty")
	public String getFoSuppliedQty() {
		return foSuppliedQty;
	}

	public void setFoSuppliedQty(String foSuppliedQty) {
		this.foSuppliedQty = foSuppliedQty;
	}

	@AuditLoggable(fieldName = "foSuppliedRate", displayName = "Fo Supplied Rate")
	public String getFoSuppliedRate() {
		return foSuppliedRate;
	}

	public void setFoSuppliedRate(String foSuppliedRate) {
		this.foSuppliedRate = foSuppliedRate;
	}

	@AuditLoggable(fieldName = "goSuppliedQty", displayName = "Go Supplied Qty")
	public String getGoSuppliedQty() {
		return goSuppliedQty;
	}

	public void setGoSuppliedQty(String goSuppliedQty) {
		this.goSuppliedQty = goSuppliedQty;
	}

	@AuditLoggable(fieldName = "goSuppliedRate", displayName = "Go Supplied Rate")
	public String getGoSuppliedRate() {
		return goSuppliedRate;
	}

	public void setGoSuppliedRate(String goSuppliedRate) {
		this.goSuppliedRate = goSuppliedRate;
	}

	public Integer getEstimateOverTime() {
		return estimateOverTime;
	}

	public void setEstimateOverTime(Integer estimateOverTime) {
		this.estimateOverTime = estimateOverTime;
	}

	public double getRobQuantity() {
		return robQuantity;
	}

	public void setRobQuantity(double robQuantity) {
		this.robQuantity = robQuantity;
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

	public Double getPilotHrs() {
		return pilotHrs;
	}

	public void setPilotHrs(Double pilotHrs) {
		this.pilotHrs = pilotHrs;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public Double getNumOfBerth() {
		return numOfBerth;
	}

	public void setNumOfBerth(Double numOfBerth) {
		this.numOfBerth = numOfBerth;
	}

	public Integer getCrreqid() {
		return crreqid;
	}

	public void setCrreqid(Integer crreqid) {
		this.crreqid = crreqid;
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

	public String getDepartureIdCR() {
		return departureIdCR;
	}

	public void setDepartureIdCR(String departureIdCR) {
		this.departureIdCR = departureIdCR;
	}

	public String getDeparture_id() {
		return departure_id;
	}

	public void setDeparture_id(String departure_id) {
		this.departure_id = departure_id;
	}

	public String getEstimatestatus() {
		return estimatestatus;
	}

	public void setEstimatestatus(String estimatestatus) {
		this.estimatestatus = estimatestatus;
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


	public List<DepartureCorrectionReportBean> getCorrectionList() {
		return correctionList;
	}

	public void setCorrectionList(List<DepartureCorrectionReportBean> correctionList) {
		this.correctionList = correctionList;
	}

	public String getDepartureDateCR() {
		return departureDateCR;
	}

	public void setDepartureDateCR(String departureDateCR) {
		this.departureDateCR = departureDateCR;
	}

	public String getPortCodeCR() {
		return portCodeCR;
	}

	public void setPortCodeCR(String portCodeCR) {
		this.portCodeCR = portCodeCR;
	}

	public String getVoyageIdCR() {
		return voyageIdCR;
	}

	public void setVoyageIdCR(String voyageIdCR) {
		this.voyageIdCR = voyageIdCR;
	}

	public String getVesselNameCR() {
		return vesselNameCR;
	}

	public void setVesselNameCR(String vesselNameCR) {
		this.vesselNameCR = vesselNameCR;
	}

	public String getVesselCodeCR() {
		return vesselCodeCR;
	}

	public void setVesselCodeCR(String vesselCodeCR) {
		this.vesselCodeCR = vesselCodeCR;
	}

	public String getCommencedDischargeCR() {
		return commencedDischargeCR;
	}

	public void setCommencedDischargeCR(String commencedDischargeCR) {
		this.commencedDischargeCR = commencedDischargeCR;
	}

	public String getCompletedDischargeCR() {
		return completedDischargeCR;
	}

	public void setCompletedDischargeCR(String completedDischargeCR) {
		this.completedDischargeCR = completedDischargeCR;
	}

	public String getCommencedLoadingCR() {
		return commencedLoadingCR;
	}

	public void setCommencedLoadingCR(String commencedLoadingCR) {
		this.commencedLoadingCR = commencedLoadingCR;
	}

	public String getCompletedLoadingCR() {
		return completedLoadingCR;
	}

	public void setCompletedLoadingCR(String completedLoadingCR) {
		this.completedLoadingCR = completedLoadingCR;
	}

	public String getVesselReadyForSailCR() {
		return vesselReadyForSailCR;
	}

	public void setVesselReadyForSailCR(String vesselReadyForSailCR) {
		this.vesselReadyForSailCR = vesselReadyForSailCR;
	}

	public String getPobForSailingCR() {
		return pobForSailingCR;
	}

	public void setPobForSailingCR(String pobForSailingCR) {
		this.pobForSailingCR = pobForSailingCR;
	}

	public String getVesselUnberthedCR() {
		return vesselUnberthedCR;
	}

	public void setVesselUnberthedCR(String vesselUnberthedCR) {
		this.vesselUnberthedCR = vesselUnberthedCR;
	}

	public String getCospCR() {
		return cospCR;
	}

	public void setCospCR(String cospCR) {
		this.cospCR = cospCR;
	}

	public String getEtaNextPortCR() {
		return etaNextPortCR;
	}

	public void setEtaNextPortCR(String etaNextPortCR) {
		this.etaNextPortCR = etaNextPortCR;
	}

	public String getSailingDelayCR() {
		return sailingDelayCR;
	}

	public void setSailingDelayCR(String sailingDelayCR) {
		this.sailingDelayCR = sailingDelayCR;
	}

	public String getOperationalDelayCR() {
		return operationalDelayCR;
	}

	public void setOperationalDelayCR(String operationalDelayCR) {
		this.operationalDelayCR = operationalDelayCR;
	}

	public String getVesselRelatedDelayCR() {
		return vesselRelatedDelayCR;
	}

	public void setVesselRelatedDelayCR(String vesselRelatedDelayCR) {
		this.vesselRelatedDelayCR = vesselRelatedDelayCR;
	}

	public String getNextportCR() {
		return nextportCR;
	}

	public void setNextportCR(String nextportCR) {
		this.nextportCR = nextportCR;
	}

	public String getDftAftCR() {
		return dftAftCR;
	}

	public void setDftAftCR(String dftAftCR) {
		this.dftAftCR = dftAftCR;
	}

	public String getDftFwdCR() {
		return dftFwdCR;
	}

	public void setDftFwdCR(String dftFwdCR) {
		this.dftFwdCR = dftFwdCR;
	}

	public String getNoOfTugsForSailingCR() {
		return noOfTugsForSailingCR;
	}

	public void setNoOfTugsForSailingCR(String noOfTugsForSailingCR) {
		this.noOfTugsForSailingCR = noOfTugsForSailingCR;
	}

	public String getRemarksCR() {
		return remarksCR;
	}

	public void setRemarksCR(String remarksCR) {
		this.remarksCR = remarksCR;
	}

	public String getTotalMovesCR() {
		return totalMovesCR;
	}

	public void setTotalMovesCR(String totalMovesCR) {
		this.totalMovesCR = totalMovesCR;
	}

	public String getTotalUnBerthingTimeCR() {
		return totalUnBerthingTimeCR;
	}

	public void setTotalUnBerthingTimeCR(String totalUnBerthingTimeCR) {
		this.totalUnBerthingTimeCR = totalUnBerthingTimeCR;
	}

	public String getNetProductvityCR() {
		return netProductvityCR;
	}

	public void setNetProductvityCR(String netProductvityCR) {
		this.netProductvityCR = netProductvityCR;
	}

	public String getTotalCraneWrkHrsCR() {
		return totalCraneWrkHrsCR;
	}

	public void setTotalCraneWrkHrsCR(String totalCraneWrkHrsCR) {
		this.totalCraneWrkHrsCR = totalCraneWrkHrsCR;
	}

	public String getSpeedCR() {
		return speedCR;
	}

	public void setSpeedCR(String speedCR) {
		this.speedCR = speedCR;
	}

	public String getHatchCoverMovesCR() {
		return hatchCoverMovesCR;
	}

	public void setHatchCoverMovesCR(String hatchCoverMovesCR) {
		this.hatchCoverMovesCR = hatchCoverMovesCR;
	}

	public String getTotalHatchCoverMovesCR() {
		return totalHatchCoverMovesCR;
	}

	public void setTotalHatchCoverMovesCR(String totalHatchCoverMovesCR) {
		this.totalHatchCoverMovesCR = totalHatchCoverMovesCR;
	}

	public String getPortSeqCR() {
		return portSeqCR;
	}

	public void setPortSeqCR(String portSeqCR) {
		this.portSeqCR = portSeqCR;
	}

	public String getPortCR() {
		return portCR;
	}

	public void setPortCR(String portCR) {
		this.portCR = portCR;
	}

	public String getMiscellaneousCostCR() {
		return miscellaneousCostCR;
	}

	public void setMiscellaneousCostCR(String miscellaneousCostCR) {
		this.miscellaneousCostCR = miscellaneousCostCR;
	}

	public String getSlotLossCR() {
		return slotLossCR;
	}

	public void setSlotLossCR(String slotLossCR) {
		this.slotLossCR = slotLossCR;
	}

	public String getGearBoxCR() {
		return gearBoxCR;
	}

	public void setGearBoxCR(String gearBoxCR) {
		this.gearBoxCR = gearBoxCR;
	}

	public String getPortStayHoursCR() {
		return portStayHoursCR;
	}

	public void setPortStayHoursCR(String portStayHoursCR) {
		this.portStayHoursCR = portStayHoursCR;
	}

	public String getPortStayMinsCR() {
		return portStayMinsCR;
	}

	public void setPortStayMinsCR(String portStayMinsCR) {
		this.portStayMinsCR = portStayMinsCR;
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

	public String getFuelSuppliedDateCR() {
		return fuelSuppliedDateCR;
	}

	public void setFuelSuppliedDateCR(String fuelSuppliedDateCR) {
		this.fuelSuppliedDateCR = fuelSuppliedDateCR;
	}

	public String getEstimateOverTimeCR() {
		return estimateOverTimeCR;
	}

	public void setEstimateOverTimeCR(String estimateOverTimeCR) {
		this.estimateOverTimeCR = estimateOverTimeCR;
	}

	public String getPilotHrsCR() {
		return pilotHrsCR;
	}

	public void setPilotHrsCR(String pilotHrsCR) {
		this.pilotHrsCR = pilotHrsCR;
	}

	public String getNumOfBerthCR() {
		return numOfBerthCR;
	}

	public void setNumOfBerthCR(String numOfBerthCR) {
		this.numOfBerthCR = numOfBerthCR;
	}
	
	
	

}
