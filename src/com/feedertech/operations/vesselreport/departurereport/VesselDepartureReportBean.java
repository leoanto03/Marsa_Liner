package com.feedertech.operations.vesselreport.departurereport;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.finance.controlscreen.estimates.Estimates;

@AuditLoggableType(tableName = "VESSEL_DEPARTURE_HDR", formCode = "F0122")
public class VesselDepartureReportBean {

	private Integer crreqid;
	private String vesselCode;
	private String activeStatus;
	private String tuesCheck;
	
	private String tugOvertime="NO";
	
	public String getTugOvertime() {
		return tugOvertime;
	}

	public void setTugOvertime(String tugOvertime) {
		this.tugOvertime = tugOvertime;
	}

	public String getTuesCheck() {
		return tuesCheck;
	}

	public void setTuesCheck(String tuesCheck) {
		this.tuesCheck = tuesCheck;
	}

	private String voyageId;
	private String companyId;
	private boolean success;
	
	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}

	public String getActiveStatus() {
		return activeStatus;
	}

	public void setActiveStatus(String activeStatus) {
		this.activeStatus = activeStatus;
	}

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
	private String sdremarks = null;
	private String gearBox;
	private Integer gearBox20;
	private Integer gearBox40;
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
	private Double noofTractor;
	private Double lsFoqty;
	private Double lsFoRate;
	private Double lsMgoQty;
	private Double lsMgoRate;
	private Double hsFoQty;
	private Double hsFoRate;
	private Double vlsFoQty;
	private Double vlsFoRate;
	private String tonnageDues;
	private String holiday;
	private String opremarks;
	private MandatoryTugsUsedBean tugsMand;
	
	private String bunkerSupplyDate;
	private String bunkerSupplyFoQty;
	private String bunkerSupplyDoQty;
	private String bunkerSupplyDoDate;

	// 2. Vessel Ready for Sailing (OLD EVENT - 3 fields)
	// Note: Event Date is already mapped as 'vesselReadyForSail'
	private String vesselReadyForSailFoQty;
	private String vesselReadyForSailDoQty;
	private String vesselReadyForSailDoDate;

	// 3. Pilot on Board for Sailing (OLD EVENT - 3 fields)
	// Note: Event Date is already mapped as 'pobForSailing'
	private String pobForSailingFoQty;
	private String pobForSailingDoQty;
	private String pobForSailingDoDate;

	// 4. Vessel unberthed (OLD EVENT - 3 fields)
	// Note: Event Date is already mapped as 'vesselUnberthed'
	private String vesselUnberthedFoQty;
	private String vesselUnberthedDoQty;
	private String vesselUnberthedDoDate;

	// 5. BOSP (NEW EVENT - 4 fields)
	private String bospDate;
	private String bospFoQty;
	private String bospDoQty;
	private String bospDoDate;
	
	
	public String getBunkerSupplyDate() {
		return bunkerSupplyDate;
	}

	public void setBunkerSupplyDate(String bunkerSupplyDate) {
		this.bunkerSupplyDate = bunkerSupplyDate;
	}

	public String getBunkerSupplyFoQty() {
		return bunkerSupplyFoQty;
	}

	public void setBunkerSupplyFoQty(String bunkerSupplyFoQty) {
		this.bunkerSupplyFoQty = bunkerSupplyFoQty;
	}

	public String getBunkerSupplyDoQty() {
		return bunkerSupplyDoQty;
	}

	public void setBunkerSupplyDoQty(String bunkerSupplyDoQty) {
		this.bunkerSupplyDoQty = bunkerSupplyDoQty;
	}

	public String getBunkerSupplyDoDate() {
		return bunkerSupplyDoDate;
	}

	public void setBunkerSupplyDoDate(String bunkerSupplyDoDate) {
		this.bunkerSupplyDoDate = bunkerSupplyDoDate;
	}

	public String getVesselReadyForSailFoQty() {
		return vesselReadyForSailFoQty;
	}

	public void setVesselReadyForSailFoQty(String vesselReadyForSailFoQty) {
		this.vesselReadyForSailFoQty = vesselReadyForSailFoQty;
	}

	public String getVesselReadyForSailDoQty() {
		return vesselReadyForSailDoQty;
	}

	public void setVesselReadyForSailDoQty(String vesselReadyForSailDoQty) {
		this.vesselReadyForSailDoQty = vesselReadyForSailDoQty;
	}

	public String getVesselReadyForSailDoDate() {
		return vesselReadyForSailDoDate;
	}

	public void setVesselReadyForSailDoDate(String vesselReadyForSailDoDate) {
		this.vesselReadyForSailDoDate = vesselReadyForSailDoDate;
	}

	public String getPobForSailingFoQty() {
		return pobForSailingFoQty;
	}

	public void setPobForSailingFoQty(String pobForSailingFoQty) {
		this.pobForSailingFoQty = pobForSailingFoQty;
	}

	public String getPobForSailingDoQty() {
		return pobForSailingDoQty;
	}

	public void setPobForSailingDoQty(String pobForSailingDoQty) {
		this.pobForSailingDoQty = pobForSailingDoQty;
	}

	public String getPobForSailingDoDate() {
		return pobForSailingDoDate;
	}

	public void setPobForSailingDoDate(String pobForSailingDoDate) {
		this.pobForSailingDoDate = pobForSailingDoDate;
	}

	public String getVesselUnberthedFoQty() {
		return vesselUnberthedFoQty;
	}

	public void setVesselUnberthedFoQty(String vesselUnberthedFoQty) {
		this.vesselUnberthedFoQty = vesselUnberthedFoQty;
	}

	public String getVesselUnberthedDoQty() {
		return vesselUnberthedDoQty;
	}

	public void setVesselUnberthedDoQty(String vesselUnberthedDoQty) {
		this.vesselUnberthedDoQty = vesselUnberthedDoQty;
	}

	public String getVesselUnberthedDoDate() {
		return vesselUnberthedDoDate;
	}

	public void setVesselUnberthedDoDate(String vesselUnberthedDoDate) {
		this.vesselUnberthedDoDate = vesselUnberthedDoDate;
	}

	public String getBospDate() {
		return bospDate;
	}

	public void setBospDate(String bospDate) {
		this.bospDate = bospDate;
	}

	public String getBospFoQty() {
		return bospFoQty;
	}

	public void setBospFoQty(String bospFoQty) {
		this.bospFoQty = bospFoQty;
	}

	public String getBospDoQty() {
		return bospDoQty;
	}

	public void setBospDoQty(String bospDoQty) {
		this.bospDoQty = bospDoQty;
	}

	public String getBospDoDate() {
		return bospDoDate;
	}

	public void setBospDoDate(String bospDoDate) {
		this.bospDoDate = bospDoDate;
	}

	public MandatoryTugsUsedBean getTugsMand() {
		return tugsMand;
	}

	public void setTugsMand(MandatoryTugsUsedBean tugsMand) {
		this.tugsMand = tugsMand;
	}

	public String getOpremarks() {
		return opremarks;
	}

	public void setOpremarks(String opremarks) {
		this.opremarks = opremarks;
	}

	public String getSdremarks() {
		return sdremarks;
	}

	public void setSdremarks(String sdremarks) {
		this.sdremarks = sdremarks;
	}

	public Integer getGearBox20() {
		return gearBox20;
	}

	public void setGearBox20(Integer gearBox20) {
		this.gearBox20 = gearBox20;
	}

	public Integer getGearBox40() {
		return gearBox40;
	}

	public void setGearBox40(Integer gearBox40) {
		this.gearBox40 = gearBox40;
	}

	public Double getNoofTractor() {
		return noofTractor;
	}

	public void setNoofTractor(Double noofTractor) {
		this.noofTractor = noofTractor;
	}

	private String level1Approval;
	private String level2Approval;
	public Double getTug1hp() {
		return tug1hp;
	}

	public void setTug1hp(Double tug1hp) {
		this.tug1hp = tug1hp;
	}

	public Double getTug2hp() {
		return tug2hp;
	}

	public void setTug2hp(Double tug2hp) {
		this.tug2hp = tug2hp;
	}

	public Double getTug3hp() {
		return tug3hp;
	}

	public void setTug3hp(Double tug3hp) {
		this.tug3hp = tug3hp;
	}

	public Double getTug4hp() {
		return tug4hp;
	}

	public void setTug4hp(Double tug4hp) {
		this.tug4hp = tug4hp;
	}

	private String status;
	private Integer estimateOverTime;
	private Double pilotHrs;
	private Double tug1hp;
	private Double tug2hp;
	private Double tug3hp;
	private Double tug4hp;
	private String moorBoattHrs;
	private String company;
	private Double numOfBerth;
	private String cntype;
	private String remarks_first_approval;
	private String remarks_second_approval;
	private double cost=0;
	private double pilotageRiverHrs = 0;
	private double pilotageSeaHrs = 0;
	
	public double getPilotageRiverHrs() {
		return pilotageRiverHrs;
	}

	public void setPilotageRiverHrs(double pilotageRiverHrs) {
		this.pilotageRiverHrs = pilotageRiverHrs;
	}

	public double getPilotageSeaHrs() {
		return pilotageSeaHrs;
	}

	public void setPilotageSeaHrs(double pilotageSeaHrs) {
		this.pilotageSeaHrs = pilotageSeaHrs;
	}

	
	
	
	
	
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
	private List<DepartureCraneBean> craneList = new ArrayList<>();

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

	public List<DepartureCraneBean> getCraneList() {
		return craneList;
	}

	public void setCraneList(List<DepartureCraneBean> craneList) {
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

	public String getCntype() {
		return cntype;
	}

	public void setCntype(String cntype) {
		this.cntype = cntype;
	}

	public String getRemarks_first_approval() {
		return remarks_first_approval;
	}

	public void setRemarks_first_approval(String remarks_first_approval) {
		this.remarks_first_approval = remarks_first_approval;
	}

	public String getRemarks_second_approval() {
		return remarks_second_approval;
	}

	public void setRemarks_second_approval(String remarks_second_approval) {
		this.remarks_second_approval = remarks_second_approval;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}

	public Double getLsFoqty() {
		return lsFoqty;
	}

	public void setLsFoqty(Double lsFoqty) {
		this.lsFoqty = lsFoqty;
	}

	public Double getLsFoRate() {
		return lsFoRate;
	}

	public void setLsFoRate(Double lsFoRate) {
		this.lsFoRate = lsFoRate;
	}

	public Double getLsMgoQty() {
		return lsMgoQty;
	}

	public void setLsMgoQty(Double lsMgoQty) {
		this.lsMgoQty = lsMgoQty;
	}

	public Double getLsMgoRate() {
		return lsMgoRate;
	}

	public void setLsMgoRate(Double lsMgoRate) {
		this.lsMgoRate = lsMgoRate;
	}

	public Double getHsFoQty() {
		return hsFoQty;
	}

	public void setHsFoQty(Double hsFoQty) {
		this.hsFoQty = hsFoQty;
	}

	public Double getHsFoRate() {
		return hsFoRate;
	}

	public void setHsFoRate(Double hsFoRate) {
		this.hsFoRate = hsFoRate;
	}

	public Double getVlsFoQty() {
		return vlsFoQty;
	}

	public void setVlsFoQty(Double vlsFoQty) {
		this.vlsFoQty = vlsFoQty;
	}

	public Double getVlsFoRate() {
		return vlsFoRate;
	}

	public void setVlsFoRate(Double vlsFoRate) {
		this.vlsFoRate = vlsFoRate;
	}

	public String getTonnageDues() {
		return tonnageDues;
	}

	public void setTonnageDues(String tonnageDues) {
		this.tonnageDues = tonnageDues;
	}

	public String getHoliday() {
		return holiday;
	}

	public void setHoliday(String holiday) {
		this.holiday = holiday;
	}

	private Estimates estimatescharterHireCost;
	private Estimates estimatesbunkerFOCost;
	private Estimates estimatesbunkerGOCost;
	private Estimates estimates;

	public Estimates getEstimates() {
		return estimates;
	}

	public void setEstimates(Estimates estimates) {
		this.estimates = estimates;
	}

	public Estimates getEstimatescharterHireCost() {
		return estimatescharterHireCost;
	}

	public void setEstimatescharterHireCost(Estimates estimatescharterHireCost) {
		this.estimatescharterHireCost = estimatescharterHireCost;
	}

	public Estimates getEstimatesbunkerFOCost() {
		return estimatesbunkerFOCost;
	}

	public void setEstimatesbunkerFOCost(Estimates estimatesbunkerFOCost) {
		this.estimatesbunkerFOCost = estimatesbunkerFOCost;
	}

	public Estimates getEstimatesbunkerGOCost() {
		return estimatesbunkerGOCost;
	}

	public void setEstimatesbunkerGOCost(Estimates estimatesbunkerGOCost) {
		this.estimatesbunkerGOCost = estimatesbunkerGOCost;
	}
	
	private double charterHireCost;
	private double charterHireCostcrt;
	private double charterHireCostbalance;
	private double fuelOilCost;
	private double fuelOilCostcrt;
	private double fuelOilCostbalance;
	private double gasOilCost;
	private double gasOilCostcrt;
	private double gasOilCostbalance;
	private double bcAmount;
	private double bcAmountbal;
	private double bcAmountcrt;

	public double getCharterHireCost() {
		return charterHireCost;
	}

	public void setCharterHireCost(double charterHireCost) {
		this.charterHireCost = charterHireCost;
	}

	public double getCharterHireCostcrt() {
		return charterHireCostcrt;
	}

	public void setCharterHireCostcrt(double charterHireCostcrt) {
		this.charterHireCostcrt = charterHireCostcrt;
	}

	public double getCharterHireCostbalance() {
		return charterHireCostbalance;
	}

	public void setCharterHireCostbalance(double charterHireCostbalance) {
		this.charterHireCostbalance = charterHireCostbalance;
	}

	public double getFuelOilCost() {
		return fuelOilCost;
	}

	public void setFuelOilCost(double fuelOilCost) {
		this.fuelOilCost = fuelOilCost;
	}

	public double getFuelOilCostcrt() {
		return fuelOilCostcrt;
	}

	public void setFuelOilCostcrt(double fuelOilCostcrt) {
		this.fuelOilCostcrt = fuelOilCostcrt;
	}

	public double getFuelOilCostbalance() {
		return fuelOilCostbalance;
	}

	public void setFuelOilCostbalance(double fuelOilCostbalance) {
		this.fuelOilCostbalance = fuelOilCostbalance;
	}

	public double getGasOilCost() {
		return gasOilCost;
	}

	public void setGasOilCost(double gasOilCost) {
		this.gasOilCost = gasOilCost;
	}

	public double getGasOilCostcrt() {
		return gasOilCostcrt;
	}

	public void setGasOilCostcrt(double gasOilCostcrt) {
		this.gasOilCostcrt = gasOilCostcrt;
	}

	public double getGasOilCostbalance() {
		return gasOilCostbalance;
	}

	public void setGasOilCostbalance(double gasOilCostbalance) {
		this.gasOilCostbalance = gasOilCostbalance;
	}

	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	public double getBcAmountbal() {
		return bcAmountbal;
	}

	public void setBcAmountbal(double bcAmountbal) {
		this.bcAmountbal = bcAmountbal;
	}

	public double getBcAmountcrt() {
		return bcAmountcrt;
	}

	public void setBcAmountcrt(double bcAmountcrt) {
		this.bcAmountcrt = bcAmountcrt;
	}
	
	
	private String noOfPilotage;

	public String getNoOfPilotage() {
		return noOfPilotage;
	}

	public void setNoOfPilotage(String noOfPilotage) {
		this.noOfPilotage = noOfPilotage;
	}
	
	private String dieselPrice;

	public String getDieselPrice() {
		return dieselPrice;
	}

	public void setDieselPrice(String dieselPrice) {
		this.dieselPrice = dieselPrice;
	}
	
	private String customsOvertimeHrsLoading;
	private String customsOvertimeHrsDischarge;
	private String lashingUnlashingEmptyCont;
	private String lashingUnlashingFullCont;
	
	

	public String getLashingUnlashingEmptyCont() {
		return lashingUnlashingEmptyCont;
	}

	public void setLashingUnlashingEmptyCont(String lashingUnlashingEmptyCont) {
		this.lashingUnlashingEmptyCont = lashingUnlashingEmptyCont;
	}

	public String getLashingUnlashingFullCont() {
		return lashingUnlashingFullCont;
	}

	public void setLashingUnlashingFullCont(String lashingUnlashingFullCont) {
		this.lashingUnlashingFullCont = lashingUnlashingFullCont;
	}

	public String getCustomsOvertimeHrsLoading() {
		return customsOvertimeHrsLoading;
	}

	public void setCustomsOvertimeHrsLoading(String customsOvertimeHrsLoading) {
		this.customsOvertimeHrsLoading = customsOvertimeHrsLoading;
	}

	public String getCustomsOvertimeHrsDischarge() {
		return customsOvertimeHrsDischarge;
	}

	public void setCustomsOvertimeHrsDischarge(String customsOvertimeHrsDischarge) {
		this.customsOvertimeHrsDischarge = customsOvertimeHrsDischarge;
	}
	
	private String shifting = "NO";

	public String getShifting() {
		return shifting;
	}

	public void setShifting(String shifting) {
		this.shifting = shifting;
	}
	
	private String additionalShifting = "NO";

	public String getAdditionalShifting() {
		return additionalShifting;
	}

	public void setAdditionalShifting(String additionalShifting) {
		this.additionalShifting = additionalShifting;
	}
	
	private String itt20Container;
	private String itt40Container;
	private String itt45Container;
	private String ittEmpty20Container;
	private String ittEmpty40Container;

	public String getItt20Container() {
		return itt20Container;
	}

	public void setItt20Container(String itt20Container) {
		this.itt20Container = itt20Container;
	}

	public String getItt40Container() {
		return itt40Container;
	}

	public void setItt40Container(String itt40Container) {
		this.itt40Container = itt40Container;
	}

	public String getIttEmpty20Container() {
		return ittEmpty20Container;
	}

	public void setIttEmpty20Container(String ittEmpty20Container) {
		this.ittEmpty20Container = ittEmpty20Container;
	}

	public String getIttEmpty40Container() {
		return ittEmpty40Container;
	}

	public void setIttEmpty40Container(String ittEmpty40Container) {
		this.ittEmpty40Container = ittEmpty40Container;
	}

	public String getItt45Container() {
		return itt45Container;
	}

	public void setItt45Container(String itt45Container) {
		this.itt45Container = itt45Container;
	}
	
	private String hkgTugInTime;
	private String hkgTugOutTime;

	public String getHkgTugInTime() {
		return hkgTugInTime;
	}

	public void setHkgTugInTime(String hkgTugInTime) {
		this.hkgTugInTime = hkgTugInTime;
	}

	public String getHkgTugOutTime() {
		return hkgTugOutTime;
	}

	public void setHkgTugOutTime(String hkgTugOutTime) {
		this.hkgTugOutTime = hkgTugOutTime;
	}
	
	private String dardanellesPassage = "NO";

	public String getDardanellesPassage() {
		return dardanellesPassage;
	}

	public void setDardanellesPassage(String dardanellesPassage) {
		this.dardanellesPassage = dardanellesPassage;
	}
	
	private String bunkerAdjHours;

	public String getBunkerAdjHours() {
		return bunkerAdjHours;
	}

	public void setBunkerAdjHours(String bunkerAdjHours) {
		this.bunkerAdjHours = bunkerAdjHours;
	}
	
	private String tugServiceWithoutShipAid = "NO";
	private String tugPushing = "NO";

	public String getTugServiceWithoutShipAid() {
		return tugServiceWithoutShipAid;
	}

	public void setTugServiceWithoutShipAid(String tugServiceWithoutShipAid) {
		this.tugServiceWithoutShipAid = tugServiceWithoutShipAid;
	}

	public String getTugPushing() {
		return tugPushing;
	}

	public void setTugPushing(String tugPushing) {
		this.tugPushing = tugPushing;
	}
	
	private String lashingUnlashing;

	public String getLashingUnlashing() {
		return lashingUnlashing;
	}

	public void setLashingUnlashing(String lashingUnlashing) {
		this.lashingUnlashing = lashingUnlashing;
	}
	
	private String nmOverTenMiles;

	public String getNmOverTenMiles() {
		return nmOverTenMiles;
	}

	public void setNmOverTenMiles(String nmOverTenMiles) {
		this.nmOverTenMiles = nmOverTenMiles;
	}
	
	private String noOfWatchman;
	private String noOfShift;

	public String getNoOfWatchman() {
		return noOfWatchman;
	}

	public void setNoOfWatchman(String noOfWatchman) {
		this.noOfWatchman = noOfWatchman;
	}

	public String getNoOfShift() {
		return noOfShift;
	}

	public void setNoOfShift(String noOfShift) {
		this.noOfShift = noOfShift;
	}
	
	private String doubleBanging = "NO";
	private String nsdIdleBerthDate;
	private String nsdIdleUnberthDate;

	public String getDoubleBanging() {
		return doubleBanging;
	}

	public void setDoubleBanging(String doubleBanging) {
		this.doubleBanging = doubleBanging;
	}

	public String getNsdIdleBerthDate() {
		return nsdIdleBerthDate;
	}

	public void setNsdIdleBerthDate(String nsdIdleBerthDate) {
		this.nsdIdleBerthDate = nsdIdleBerthDate;
	}

	public String getNsdIdleUnberthDate() {
		return nsdIdleUnberthDate;
	}

	public void setNsdIdleUnberthDate(String nsdIdleUnberthDate) {
		this.nsdIdleUnberthDate = nsdIdleUnberthDate;
	}
	
	private String craneOtHours;

	public String getCraneOtHours() {
		return craneOtHours;
	}

	public void setCraneOtHours(String craneOtHours) {
		this.craneOtHours = craneOtHours;
	}
	
	private String suezCanalTransitCharges;

	public String getSuezCanalTransitCharges() {
		return suezCanalTransitCharges;
	}

	public void setSuezCanalTransitCharges(String suezCanalTransitCharges) {
		this.suezCanalTransitCharges = suezCanalTransitCharges;
	}
	
	private String lastLineAshore;

	public String getLastLineAshore() {
		return lastLineAshore;
	}

	public void setLastLineAshore(String lastLineAshore) {
		this.lastLineAshore = lastLineAshore;
	}

	private List<MiscellaneousBean> miscelList;
	private double reStowCost;
	private double reeferPlug;
	private double hazardousSurcharge;
	private List<MiscellaneousBean> miscelListCr;
	private double others;
	private double lashingunlashingCharge;
	private double ittCost;

	public double getReStowCost() {
		return reStowCost;
	}

	public void setReStowCost(double reStowCost) {
		this.reStowCost = reStowCost;
	}

	public double getReeferPlug() {
		return reeferPlug;
	}

	public void setReeferPlug(double reeferPlug) {
		this.reeferPlug = reeferPlug;
	}

	public double getHazardousSurcharge() {
		return hazardousSurcharge;
	}

	public void setHazardousSurcharge(double hazardousSurcharge) {
		this.hazardousSurcharge = hazardousSurcharge;
	}

	public List<MiscellaneousBean> getMiscelList() {
		return miscelList;
	}

	public void setMiscelList(List<MiscellaneousBean> miscelList) {
		this.miscelList = miscelList;
	}

	public List<MiscellaneousBean> getMiscelListCr() {
		return miscelListCr;
	}

	public void setMiscelListCr(List<MiscellaneousBean> miscelListCr) {
		this.miscelListCr = miscelListCr;
	}

	public double getOthers() {
		return others;
	}

	public void setOthers(double others) {
		this.others = others;
	}

	public double getIttCost() {
		return ittCost;
	}

	public void setIttCost(double ittCost) {
		this.ittCost = ittCost;
	}

	private String currency;
	private double fromCurrency;
	private double toCurrency;
	private double defExchangeRate;
	

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public double getFromCurrency() {
		return fromCurrency;
	}

	public void setFromCurrency(double fromCurrency) {
		this.fromCurrency = fromCurrency;
	}

	public double getToCurrency() {
		return toCurrency;
	}

	public void setToCurrency(double toCurrency) {
		this.toCurrency = toCurrency;
	}

	public double getDefExchangeRate() {
		return defExchangeRate;
	}

	public void setDefExchangeRate(double defExchangeRate) {
		this.defExchangeRate = defExchangeRate;
	}

	public double getLashingunlashingCharge() {
		return lashingunlashingCharge;
	}

	public void setLashingunlashingCharge(double lashingunlashingCharge) {
		this.lashingunlashingCharge = lashingunlashingCharge;
	}
	
	private String berthOneAndTwo = "NO";

	public String getBerthOneAndTwo() {
		return berthOneAndTwo;
	}

	public void setBerthOneAndTwo(String berthOneAndTwo) {
		this.berthOneAndTwo = berthOneAndTwo;
	}
	
	private String departureSpeedBoatHrs;

	public String getDepartureSpeedBoatHrs() {
		return departureSpeedBoatHrs;
	}

	public void setDepartureSpeedBoatHrs(String departureSpeedBoatHrs) {
		this.departureSpeedBoatHrs = departureSpeedBoatHrs;
	}
	
	private String shorePowerUsage;

	public String getShorePowerUsage() {
		return shorePowerUsage;
	}

	public void setShorePowerUsage(String shorePowerUsage) {
		this.shorePowerUsage = shorePowerUsage;
	}
	
	private String lashingUnlashingContainerCountOnHoliday;
	private String reHatchCover;

	public String getLashingUnlashingContainerCountOnHoliday() {
		return lashingUnlashingContainerCountOnHoliday;
	}

	public void setLashingUnlashingContainerCountOnHoliday(String lashingUnlashingContainerCountOnHoliday) {
		this.lashingUnlashingContainerCountOnHoliday = lashingUnlashingContainerCountOnHoliday;
	}

	public String getReHatchCover() {
		return reHatchCover;
	}

	public void setReHatchCover(String reHatchCover) {
		this.reHatchCover = reHatchCover;
	}
	
	private String additionalTugUsed = "NO";

	public String getAdditionalTugUsed() {
		return additionalTugUsed;
	}

	public void setAdditionalTugUsed(String additionalTugUsed) {
		this.additionalTugUsed = additionalTugUsed;
	}
	
	private String motorBoatUsedDays;

	public String getMotorBoatUsedDays() {
		return motorBoatUsedDays;
	}

	public void setMotorBoatUsedDays(String motorBoatUsedDays) {
		this.motorBoatUsedDays = motorBoatUsedDays;
	}
	
	private String lashingUnlashingContainerCountAfterMidNight;
	private String hatchCoverMovesDuringTheHoliday;
	private String hatchCoverMovesAfterMidNight;

	public String getLashingUnlashingContainerCountAfterMidNight() {
		return lashingUnlashingContainerCountAfterMidNight;
	}

	public void setLashingUnlashingContainerCountAfterMidNight(String lashingUnlashingContainerCountAfterMidNight) {
		this.lashingUnlashingContainerCountAfterMidNight = lashingUnlashingContainerCountAfterMidNight;
	}

	public String getHatchCoverMovesDuringTheHoliday() {
		return hatchCoverMovesDuringTheHoliday;
	}

	public void setHatchCoverMovesDuringTheHoliday(String hatchCoverMovesDuringTheHoliday) {
		this.hatchCoverMovesDuringTheHoliday = hatchCoverMovesDuringTheHoliday;
	}

	public String getHatchCoverMovesAfterMidNight() {
		return hatchCoverMovesAfterMidNight;
	}

	public void setHatchCoverMovesAfterMidNight(String hatchCoverMovesAfterMidNight) {
		this.hatchCoverMovesAfterMidNight = hatchCoverMovesAfterMidNight;
	}
	
	private String noOfGangsUsed;

	public String getNoOfGangsUsed() {
		return noOfGangsUsed;
	}

	public void setNoOfGangsUsed(String noOfGangsUsed) {
		this.noOfGangsUsed = noOfGangsUsed;
	}
	
	private double etsEmissionTradingScheme;

	public double getEtsEmissionTradingScheme() {
		return etsEmissionTradingScheme;
	}

	public void setEtsEmissionTradingScheme(double etsEmissionTradingScheme) {
		this.etsEmissionTradingScheme = etsEmissionTradingScheme;
	}
	
	private String numberOfMarineEventAlert;

	public String getNumberOfMarineEventAlert() {
		return numberOfMarineEventAlert;
	}

	public void setNumberOfMarineEventAlert(String numberOfMarineEventAlert) {
		this.numberOfMarineEventAlert = numberOfMarineEventAlert;
	}
	
	private String shipGarbageVolume;

	public String getShipGarbageVolume() {
		return shipGarbageVolume;
	}

	public void setShipGarbageVolume(String shipGarbageVolume) {
		this.shipGarbageVolume = shipGarbageVolume;
	}
	
	private String numberOfRopesUsed;

	public String getNumberOfRopesUsed() {
		return numberOfRopesUsed;
	}

	public void setNumberOfRopesUsed(String numberOfRopesUsed) {
		this.numberOfRopesUsed = numberOfRopesUsed;
	}
	
	private String totalOilConsumption;

	public String getTotalOilConsumption() {
		return totalOilConsumption;
	}

	public void setTotalOilConsumption(String totalOilConsumption) {
		this.totalOilConsumption = totalOilConsumption;
	}
	
	private double scnt;
	private double sdrRate;
	private String southBondVessel;
	private String northBondVessel;
	private int tiresOnDeck;

	public double getScnt() {
		return scnt;
	}

	public void setScnt(double scnt) {
		this.scnt = scnt;
	}

	public double getSdrRate() {
		return sdrRate;
	}

	public void setSdrRate(double sdrRate) {
		this.sdrRate = sdrRate;
	}

	public String getSouthBondVessel() {
		return southBondVessel;
	}

	public void setSouthBondVessel(String southBondVessel) {
		this.southBondVessel = southBondVessel;
	}

	public String getNorthBondVessel() {
		return northBondVessel;
	}

	public void setNorthBondVessel(String northBondVessel) {
		this.northBondVessel = northBondVessel;
	}

	public int getTiresOnDeck() {
		return tiresOnDeck;
	}

	public void setTiresOnDeck(int tiresOnDeck) {
		this.tiresOnDeck = tiresOnDeck;
	}
	
	private String berthToBerthShifting;

	public String getBerthToBerthShifting() {
		return berthToBerthShifting;
	}

	public void setBerthToBerthShifting(String berthToBerthShifting) {
		this.berthToBerthShifting = berthToBerthShifting;
	}
	
	private String hatchCoverCbmM3;
	
	public String getHatchCoverCbmM3() {
		return hatchCoverCbmM3;
	}

	public void setHatchCoverCbmM3(String hatchCoverCbmM3) {
		this.hatchCoverCbmM3 = hatchCoverCbmM3;
	}
	
	private String reason;

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}
	
	private String fuelPriceForMgo;
	private String lashingUnlashingCtnr;

	public String getFuelPriceForMgo() {
		return fuelPriceForMgo;
	}

	public void setFuelPriceForMgo(String fuelPriceForMgo) {
		this.fuelPriceForMgo = fuelPriceForMgo;
	}

	public String getLashingUnlashingCtnr() {
		return lashingUnlashingCtnr;
	}

	public void setLashingUnlashingCtnr(String lashingUnlashingCtnr) {
		this.lashingUnlashingCtnr = lashingUnlashingCtnr;
	}
	
	private String noOfOvertimeHatchesShift1;
	private String noOfOvertimeHatchesShift2;
	private String noOfOvertimeHatchesShift3;
	private String noOfOvertimeHatchesShift4;
	private String hatchCoverOvertimeShiftStr;
	private List<String> hatchCoverOvertimeShift;

	public String getNoOfOvertimeHatchesShift1() {
		return noOfOvertimeHatchesShift1;
	}

	public void setNoOfOvertimeHatchesShift1(String noOfOvertimeHatchesShift1) {
		this.noOfOvertimeHatchesShift1 = noOfOvertimeHatchesShift1;
	}

	public String getNoOfOvertimeHatchesShift2() {
		return noOfOvertimeHatchesShift2;
	}

	public void setNoOfOvertimeHatchesShift2(String noOfOvertimeHatchesShift2) {
		this.noOfOvertimeHatchesShift2 = noOfOvertimeHatchesShift2;
	}

	public String getNoOfOvertimeHatchesShift3() {
		return noOfOvertimeHatchesShift3;
	}

	public void setNoOfOvertimeHatchesShift3(String noOfOvertimeHatchesShift3) {
		this.noOfOvertimeHatchesShift3 = noOfOvertimeHatchesShift3;
	}

	public String getNoOfOvertimeHatchesShift4() {
		return noOfOvertimeHatchesShift4;
	}

	public void setNoOfOvertimeHatchesShift4(String noOfOvertimeHatchesShift4) {
		this.noOfOvertimeHatchesShift4 = noOfOvertimeHatchesShift4;
	}

	public String getHatchCoverOvertimeShiftStr() {
		return hatchCoverOvertimeShiftStr;
	}

	public void setHatchCoverOvertimeShiftStr(String hatchCoverOvertimeShiftStr) {
		this.hatchCoverOvertimeShiftStr = hatchCoverOvertimeShiftStr;
	}

	public List<String> getHatchCoverOvertimeShift() {
		return hatchCoverOvertimeShift;
	}

	public void setHatchCoverOvertimeShift(List<String> hatchCoverOvertimeShift) {
		this.hatchCoverOvertimeShift = hatchCoverOvertimeShift;
	}

}
