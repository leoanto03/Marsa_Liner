package com.feedertech.master.vessel;

import java.io.Serializable;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.UserRightsProperties;

@AuditLoggableType(tableName = "vessel_master", formCode = "F0046")

public class VesselMasterBean extends UserRightsProperties implements Serializable {

	private static final long serialVersionUID = 1L;

	private int vesselMasterId;
	private String vesselCode;
	private String vesselName;
	private String owner;
	private String fuelOilCst;
	private String deck;
	private String vendorCode;
	private String empName;
	private String imoNumber;
	private boolean isCompany;
	private int returnVal;
	private String flagOfficialNumber;
	private String callSign;
	private String yearPlace;
	private String loaLBP;
	private double beam;
	private double netRegdTonnage;
	private String summerDwtDraft;
	private String summerDraft;
	private Long noOfCrew;
	private Long freshWaterCapacity;
	private Integer foCapacity;
	private String fuelOilType;
	private String portFoConsumSpeed;
	private Integer gasOilCapacity;
	private String gasOilType;
	private String portGasOilConsumDay;
	private double vesselSpeed;
	private double vesselCapacity;
	private Integer craneCapacity;
	private Long noRefPoints;
	private Long noRefPointsUnder;
	private String highCubeLoad;
	private Integer swlOfCranes;
	private Long noOfCranes;
	private String steamFoConsum;
	private String steamGasOilConsumDay;
	private String isActive;
	private double grossReg;
	private String isFlag;
	private String createdBy;
	private String createdByName;
	private String createdDate;
	private String modifiedBy;
	private String modifiedByName;
	private String modifiedDate;
	private String status;
	private String draftId;
	private Long vesAppId;
	private String fromDate;
	private String toDate;
	private String comCategory;
	private String commVesselType;
	private String charteredType;
	private String requestedId;
	private String status2;
	private String status1;
	private int id;
	private int id1;

	private String departureDate;
	private String port;
	private String portSeq;
	private String voyageId;

	private String approvedBy;
	private String approvedByName;
	private String approvedDate;
	private String purchasedate;
	private String typFromDate;
	private String oldVesselType;
	private boolean checkType;
	private String vesselEmailID;
	
	
	private String fomeCons8Kts;
	private String fomeCons9Kts;
	private String fomeCons10Kts;
	private String fomeCons11Kts;
	private String fomeCons18Kts;
	private String foPortCons8Kts;
	private String foPortCons9Kts;
	private String foPortCons10Kts;
	public String getFomeCons8Kts() {
		return fomeCons8Kts;
	}

	public void setFomeCons8Kts(String fomeCons8Kts) {
		this.fomeCons8Kts = fomeCons8Kts;
	}

	public String getFomeCons9Kts() {
		return fomeCons9Kts;
	}

	public void setFomeCons9Kts(String fomeCons9Kts) {
		this.fomeCons9Kts = fomeCons9Kts;
	}

	public String getFomeCons10Kts() {
		return fomeCons10Kts;
	}

	public void setFomeCons10Kts(String fomeCons10Kts) {
		this.fomeCons10Kts = fomeCons10Kts;
	}

	public String getFomeCons11Kts() {
		return fomeCons11Kts;
	}

	public void setFomeCons11Kts(String fomeCons11Kts) {
		this.fomeCons11Kts = fomeCons11Kts;
	}

	public String getFomeCons18Kts() {
		return fomeCons18Kts;
	}

	public void setFomeCons18Kts(String fomeCons18Kts) {
		this.fomeCons18Kts = fomeCons18Kts;
	}

	public String getFoPortCons8Kts() {
		return foPortCons8Kts;
	}

	public void setFoPortCons8Kts(String foPortCons8Kts) {
		this.foPortCons8Kts = foPortCons8Kts;
	}

	public String getFoPortCons9Kts() {
		return foPortCons9Kts;
	}

	public void setFoPortCons9Kts(String foPortCons9Kts) {
		this.foPortCons9Kts = foPortCons9Kts;
	}

	public String getFoPortCons10Kts() {
		return foPortCons10Kts;
	}

	public void setFoPortCons10Kts(String foPortCons10Kts) {
		this.foPortCons10Kts = foPortCons10Kts;
	}

	public String getFoPortCons11Kts() {
		return foPortCons11Kts;
	}

	public void setFoPortCons11Kts(String foPortCons11Kts) {
		this.foPortCons11Kts = foPortCons11Kts;
	}

	public String getFoPortCons12Kts() {
		return foPortCons12Kts;
	}

	public void setFoPortCons12Kts(String foPortCons12Kts) {
		this.foPortCons12Kts = foPortCons12Kts;
	}

	public String getFoPortCons13Kts() {
		return foPortCons13Kts;
	}

	public void setFoPortCons13Kts(String foPortCons13Kts) {
		this.foPortCons13Kts = foPortCons13Kts;
	}

	public String getFoPortCons14Kts() {
		return foPortCons14Kts;
	}

	public void setFoPortCons14Kts(String foPortCons14Kts) {
		this.foPortCons14Kts = foPortCons14Kts;
	}

	public String getFoPortCons15Kts() {
		return foPortCons15Kts;
	}

	public void setFoPortCons15Kts(String foPortCons15Kts) {
		this.foPortCons15Kts = foPortCons15Kts;
	}

	public String getFoPortCons16Kts() {
		return foPortCons16Kts;
	}

	public void setFoPortCons16Kts(String foPortCons16Kts) {
		this.foPortCons16Kts = foPortCons16Kts;
	}

	public String getFoPortCons17Kts() {
		return foPortCons17Kts;
	}

	public void setFoPortCons17Kts(String foPortCons17Kts) {
		this.foPortCons17Kts = foPortCons17Kts;
	}

	public String getFoPortCons18Kts() {
		return foPortCons18Kts;
	}

	public void setFoPortCons18Kts(String foPortCons18Kts) {
		this.foPortCons18Kts = foPortCons18Kts;
	}

	private String foPortCons11Kts;
	private String foPortCons12Kts;
	private String foPortCons13Kts;
	private String foPortCons14Kts;
	private String foPortCons15Kts;
	private String foPortCons16Kts;
	private String foPortCons17Kts;
	private String foPortCons18Kts;

	

	public String getVesselEmailID() {
		return vesselEmailID;
	}

	public void setVesselEmailID(String vesselEmailID) {
		this.vesselEmailID = vesselEmailID;
	}

	public boolean isCheckType() {
		return checkType;
	}

	public void setCheckType(boolean checkType) {
		this.checkType = checkType;
	}

	public String getOldVesselType() {
		return oldVesselType;
	}

	public void setOldVesselType(String oldVesselType) {
		this.oldVesselType = oldVesselType;
	}

	public String getTypFromDate() {
		return typFromDate;
	}

	public void setTypFromDate(String typFromDate) {
		this.typFromDate = typFromDate;
	}

	public Long getNoRefPointsUnder() {
		return noRefPointsUnder;
	}

	public void setNoRefPointsUnder(Long noRefPointsUnder) {
		this.noRefPointsUnder = noRefPointsUnder;
	}

	public String getFuelOilCst() {
		return fuelOilCst;
	}

	public void setFuelOilCst(String fuelOilCst) {
		this.fuelOilCst = fuelOilCst;
	}

	public String getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(String departureDate) {
		this.departureDate = departureDate;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public boolean isDraft() {
		return isDraft;
	}

	public void setDraft(boolean isDraft) {
		this.isDraft = isDraft;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getRequestedId() {
		return requestedId;
	}

	public void setRequestedId(String requestedId) {
		this.requestedId = requestedId;
	}

	public String getStatus2() {
		return status2;
	}

	public void setStatus2(String status2) {
		this.status2 = status2;
	}

	public String getStatus1() {
		return status1;
	}

	public void setStatus1(String status1) {
		this.status1 = status1;
	}

	@AuditLoggable(fieldName = "from_date", displayName = "From Date")
	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	@AuditLoggable(fieldName = "to_date", displayName = "To Date")
	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	private String gear;

	private String classCode;

	private String dwt;
	private String registry;
	private String nominalTeus;
	private String satcNo;

	private String fomeCons12Kts;
	private String fomeCons13Kts;
	private String fomeCons14Kts;

	public String getFomeCons14Kts() {
		return fomeCons14Kts;
	}

	public void setFomeCons14Kts(String fomeCons14Kts) {
		this.fomeCons14Kts = fomeCons14Kts;
	}

	private String fomeCons15Kts;
	private String fomeCons16Kts;
	private String fomeCons17Kts;
	private String perAuxConsSea;

	private String portConsWithCranes;
	private String portConsWithoutCranes;
	private String perReeferConsSea;
	private String perReeferConsPort;
	private String mobNo;

	private boolean isEdit; // Button Change While Adding and Updating
	private boolean isDraft;

	public boolean getisEdit() {
		return isEdit;
	}

	public void setisEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getGear() {
		return gear;
	}

	@AuditLoggable(fieldName = "geared", displayName = "Geared/Not Geared")
	public void setGear(String gear) {
		this.gear = gear;
	}

	// drop down fields

	public int getVesselMasterId() {
		return vesselMasterId;
	}

	@AuditLoggable(fieldName = "flagofficial_no", displayName = "Flag/Official Number")
	public String getFlagOfficialNumber() {
		return flagOfficialNumber;
	}

	public void setFlagOfficialNumber(String flagOfficialNumber) {
		this.flagOfficialNumber = flagOfficialNumber;
	}

	@AuditLoggable(fieldName = "call_sign", displayName = "Call Sign")
	public String getCallSign() {
		return callSign;
	}

	public void setCallSign(String callSign) {
		this.callSign = callSign;
	}

	@AuditLoggable(fieldName = "year_place_build", displayName = "Year/Place")
	public String getYearPlace() {
		return yearPlace;
	}

	public void setYearPlace(String yearPlace) {
		this.yearPlace = yearPlace;
	}

	@AuditLoggable(fieldName = "loa_lbp", displayName = "LOA/LBO")
	public String getLoaLBP() {
		return loaLBP;
	}

	public void setLoaLBP(String loaLBP) {
		this.loaLBP = loaLBP;
	}

	@AuditLoggable(fieldName = "beam", displayName = "Beam")
	public double getBeam() {
		return beam;
	}

	public void setBeam(double beam) {
		this.beam = beam;
	}

	@AuditLoggable(fieldName = "net_reg_ton", displayName = "Net Registered Tonnage")
	public double getNetRegdTonnage() {
		return netRegdTonnage;
	}

	public void setNetRegdTonnage(double netRegdTonnage) {
		this.netRegdTonnage = netRegdTonnage;
	}

	@AuditLoggable(fieldName = "summer_dwt", displayName = "Summer DWT")
	public String getSummerDwtDraft() {
		return summerDwtDraft;
	}

	public void setSummerDwtDraft(String summerDwtDraft) {
		this.summerDwtDraft = summerDwtDraft;
	}

	@AuditLoggable(fieldName = "f_o_capacity", displayName = "F.O Capacity")
	public Integer getFoCapacity() {
		return foCapacity;
	}

	public void setFoCapacity(Integer foCapacity) {
		this.foCapacity = foCapacity;
	}

	@AuditLoggable(fieldName = "fuel_oil_type", displayName = "Fuel Oil Type")
	public String getFuelOilType() {
		return fuelOilType;
	}

	public void setFuelOilType(String fuelOilType) {
		this.fuelOilType = fuelOilType;
	}

	@AuditLoggable(fieldName = "f_o_consum_speed", displayName = "In Port F.O Consum")
	public String getPortFoConsumSpeed() {
		return portFoConsumSpeed;
	}

	public void setPortFoConsumSpeed(String portFoConsumSpeed) {
		this.portFoConsumSpeed = portFoConsumSpeed;
	}

	@AuditLoggable(fieldName = "g_o_capacity", displayName = "Gas Oil Capacity")
	public Integer getGasOilCapacity() {
		return gasOilCapacity;
	}

	public void setGasOilCapacity(Integer gasOilCapacity) {
		this.gasOilCapacity = gasOilCapacity;
	}

	@AuditLoggable(fieldName = "gas_oil_type", displayName = "Gas Oil Type")
	public String getGasOilType() {
		return gasOilType;
	}

	public void setGasOilType(String gasOilType) {
		this.gasOilType = gasOilType;
	}

	@AuditLoggable(fieldName = "g_o_consum", displayName = "Port Gas Oil Company")

	public String getPortGasOilConsumDay() {
		return portGasOilConsumDay;
	}

	public void setPortGasOilConsumDay(String portGasOilConsumDay) {
		this.portGasOilConsumDay = portGasOilConsumDay;
	}

	@AuditLoggable(fieldName = "vessel_speed", displayName = "Vessel Speed")
	public double getVesselSpeed() {
		return vesselSpeed;
	}

	public void setVesselSpeed(double vesselSpeed) {
		this.vesselSpeed = vesselSpeed;
	}

	@AuditLoggable(fieldName = "vessel_capacity", displayName = "Vessel Capacity")
	public double getVesselCapacity() {
		return vesselCapacity;
	}

	public void setVesselCapacity(double vesselCapacity) {
		this.vesselCapacity = vesselCapacity;
	}

	@AuditLoggable(fieldName = "crane_capacity", displayName = "Crane Capacity")
	public Integer getCraneCapacity() {
		return craneCapacity;
	}

	public void setCraneCapacity(Integer craneCapacity) {
		this.craneCapacity = craneCapacity;
	}

	@AuditLoggable(fieldName = "high_cube_load", displayName = "High Cube Load")
	public String getHighCubeLoad() {
		return highCubeLoad;
	}

	public void setHighCubeLoad(String highCubeLoad) {
		this.highCubeLoad = highCubeLoad;
	}

	@AuditLoggable(fieldName = "swl_capacity", displayName = "SWL Of Capacity")
	public Integer getSwlOfCranes() {
		return swlOfCranes;
	}

	public void setSwlOfCranes(Integer swlOfCranes) {
		this.swlOfCranes = swlOfCranes;
	}

	@AuditLoggable(fieldName = "steaming_fuel", displayName = "Steeming F.O Consume")
	public String getSteamFoConsum() {
		return steamFoConsum;
	}

	public void setSteamFoConsum(String steamFoConsum) {
		this.steamFoConsum = steamFoConsum;
	}

	@AuditLoggable(fieldName = "steaming_gas ", displayName = "Steaming Gas Oil Consumption Per Day")
	public String getSteamGasOilConsumDay() {
		return steamGasOilConsumDay;
	}

	public void setSteamGasOilConsumDay(String steamGasOilConsumDay) {
		this.steamGasOilConsumDay = steamGasOilConsumDay;
	}

	@AuditLoggable(fieldName = "vessel_active", displayName = "Active")
	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	@AuditLoggable(fieldName = "gt_nt", displayName = "Gross Registered Tonnage")
	public double getGrossReg() {
		return grossReg;
	}

	public void setGrossReg(double grossReg) {
		this.grossReg = grossReg;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public void setVesselMasterId(int vesselMasterId) {
		this.vesselMasterId = vesselMasterId;
	}

	@AuditLoggable(fieldName = "vessel_code", displayName = "Vessel Code")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "vessel_name", displayName = "Vessel Name")
	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	@AuditLoggable(fieldName = "owners", displayName = "Owners")
	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	@AuditLoggable(fieldName = "imo_no", displayName = "MNO Number")
	public String getImoNumber() {
		return imoNumber;
	}

	public void setImoNumber(String imoNumber) {
		this.imoNumber = imoNumber;
	}

	public int getReturnVal() {
		return returnVal;
	}

	public void setReturnVal(int returnVal) {
		this.returnVal = returnVal;
	}

	public boolean isCompany() {
		return isCompany;
	}

	public void setCompany(boolean isCompany) {
		this.isCompany = isCompany;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	@AuditLoggable(fieldName = "deck", displayName = "Deck")
	public String getDeck() {
		return deck;
	}

	public void setDeck(String deck) {
		this.deck = deck;
	}

	@AuditLoggable(fieldName = "isFlag", displayName = "Type Of Operation")
	public String getIsFlag() {
		return isFlag;
	}

	public void setIsFlag(String isFlag) {
		this.isFlag = isFlag;
	}

	@AuditLoggable(fieldName = "class_code", displayName = "Class")
	public String getClassCode() {
		return classCode;
	}

	public void setClassCode(String classCode) {
		this.classCode = classCode;
	}

	@AuditLoggable(fieldName = "summer_draft", displayName = "Summer Draft")
	public String getSummerDraft() {
		return summerDraft;
	}

	public void setSummerDraft(String summerDraft) {
		this.summerDraft = summerDraft;
	}

	public boolean isEdit() {
		return isEdit;
	}

	@AuditLoggable(fieldName = "dwt", displayName = "DWT")
	public String getDwt() {
		return dwt;
	}

	@AuditLoggable(fieldName = "registry", displayName = "Registry")
	public String getRegistry() {
		return registry;
	}

	@AuditLoggable(fieldName = "nominal_tues", displayName = "Nominal Tues")
	public String getNominalTeus() {
		return nominalTeus;
	}

	@AuditLoggable(fieldName = "satc_no", displayName = "SATC No")
	public String getSatcNo() {
		return satcNo;
	}

	@AuditLoggable(fieldName = "fo_me_cons_12_kts", displayName = "Fo ME Cons @ 12kts")
	public String getFomeCons12Kts() {
		return fomeCons12Kts;
	}

	@AuditLoggable(fieldName = "fo_me_cons_13_kts", displayName = "Fo ME Cons @ 13kts")
	public String getFomeCons13Kts() {
		return fomeCons13Kts;
	}

	@AuditLoggable(fieldName = "fo_me_cons_15_kts", displayName = "Fo ME Cons @ 15kts")
	public String getFomeCons15Kts() {
		return fomeCons15Kts;
	}

	@AuditLoggable(fieldName = "fo_me_cons_16_kts", displayName = "Fo ME Cons @ 16kts")
	public String getFomeCons16Kts() {
		return fomeCons16Kts;
	}

	@AuditLoggable(fieldName = "fo_me_cons_17_kts", displayName = "Fo ME Cons @ 17kts")
	public String getFomeCons17Kts() {
		return fomeCons17Kts;
	}

	@AuditLoggable(fieldName = "per_aux_cons_sea", displayName = "Per Aux Cons @ Sea")
	public String getPerAuxConsSea() {
		return perAuxConsSea;
	}

	@AuditLoggable(fieldName = "port_cons_with_cranes", displayName = "Port Cons With Cranes")
	public String getPortConsWithCranes() {
		return portConsWithCranes;
	}

	@AuditLoggable(fieldName = "port_cons_without_cranes", displayName = "Port Cons Without Cranes")
	public String getPortConsWithoutCranes() {
		return portConsWithoutCranes;
	}

	@AuditLoggable(fieldName = "per_reefer_cons_sea", displayName = "Per Reefer Cons @ Sea")
	public String getPerReeferConsSea() {
		return perReeferConsSea;
	}

	@AuditLoggable(fieldName = "per_reefer_cons_port", displayName = "Per Reefer Cons @ Port")
	public String getPerReeferConsPort() {
		return perReeferConsPort;
	}

	@AuditLoggable(fieldName = "mobile_number", displayName = "Mobile Number")
	public String getMobNo() {
		return mobNo;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public void setDwt(String dwt) {
		this.dwt = dwt;
	}

	public void setRegistry(String registry) {
		this.registry = registry;
	}

	public void setNominalTeus(String nominalTeus) {
		this.nominalTeus = nominalTeus;
	}

	public void setSatcNo(String satcNo) {
		this.satcNo = satcNo;
	}

	public void setFomeCons12Kts(String fomeCons12Kts) {
		this.fomeCons12Kts = fomeCons12Kts;
	}

	public void setFomeCons13Kts(String fomeCons13Kts) {
		this.fomeCons13Kts = fomeCons13Kts;
	}

	public void setFomeCons15Kts(String fomeCons15Kts) {
		this.fomeCons15Kts = fomeCons15Kts;
	}

	public void setFomeCons16Kts(String fomeCons16Kts) {
		this.fomeCons16Kts = fomeCons16Kts;
	}

	public void setFomeCons17Kts(String fomeCons17Kts) {
		this.fomeCons17Kts = fomeCons17Kts;
	}

	public void setPerAuxConsSea(String perAuxConsSea) {
		this.perAuxConsSea = perAuxConsSea;
	}

	public void setPortConsWithCranes(String portConsWithCranes) {
		this.portConsWithCranes = portConsWithCranes;
	}

	public void setPortConsWithoutCranes(String portConsWithoutCranes) {
		this.portConsWithoutCranes = portConsWithoutCranes;
	}

	public void setPerReeferConsSea(String perReeferConsSea) {
		this.perReeferConsSea = perReeferConsSea;
	}

	public void setPerReeferConsPort(String perReeferConsPort) {
		this.perReeferConsPort = perReeferConsPort;
	}

	public void setMobNo(String mobNo) {
		this.mobNo = mobNo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDraftId() {
		return draftId;
	}

	public void setDraftId(String draftId) {
		this.draftId = draftId;
	}

	public boolean getisDraft() {
		return isDraft;
	}

	public void setisDraft(boolean isDraft) {
		this.isDraft = isDraft;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	@AuditLoggable(fieldName = "no_crew", displayName = "No Of Crew")
	public Long getNoOfCrew() {
		return noOfCrew;
	}

	public void setNoOfCrew(Long noOfCrew) {
		this.noOfCrew = noOfCrew;
	}

	@AuditLoggable(fieldName = "f_w_capacity", displayName = "Fresh Water Capacity")
	public Long getFreshWaterCapacity() {
		return freshWaterCapacity;
	}

	public void setFreshWaterCapacity(Long freshWaterCapacity) {
		this.freshWaterCapacity = freshWaterCapacity;
	}

	@AuditLoggable(fieldName = "no_of_reefer", displayName = "No Of Refer Points")
	public Long getNoRefPoints() {
		return noRefPoints;
	}

	public void setNoRefPoints(Long noRefPoints) {
		this.noRefPoints = noRefPoints;
	}

	@AuditLoggable(fieldName = "no_of_cranes", displayName = "No Of Cranes")
	public Long getNoOfCranes() {
		return noOfCranes;
	}

	public void setNoOfCranes(Long noOfCranes) {
		this.noOfCranes = noOfCranes;
	}

	public Long getVesAppId() {
		return vesAppId;
	}

	public void setVesAppId(Long vesAppId) {
		this.vesAppId = vesAppId;
	}

	@AuditLoggable(fieldName = "commercial_category", displayName = "Commercial Category")
	public String getComCategory() {
		return comCategory;
	}

	public void setComCategory(String comCategory) {
		this.comCategory = comCategory;
	}

	public String getCommVesselType() {
		return commVesselType;
	}

	public void setCommVesselType(String commVesselType) {
		this.commVesselType = commVesselType;
	}

	public String getCharteredType() {
		return charteredType;
	}

	public void setCharteredType(String charteredType) {
		this.charteredType = charteredType;
	}

	public int getId1() {
		return id1;
	}

	public void setId1(int id1) {
		this.id1 = id1;
	}

	public String getCreatedByName() {
		return createdByName;
	}

	public void setCreatedByName(String createdByName) {
		this.createdByName = createdByName;
	}

	public String getModifiedByName() {
		return modifiedByName;
	}

	public void setModifiedByName(String modifiedByName) {
		this.modifiedByName = modifiedByName;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getApprovedByName() {
		return approvedByName;
	}

	public void setApprovedByName(String approvedByName) {
		this.approvedByName = approvedByName;
	}

	public String getApprovedDate() {
		return approvedDate;
	}

	public void setApprovedDate(String approvedDate) {
		this.approvedDate = approvedDate;
	}

	@AuditLoggable(fieldName = "purchase_date", displayName = "Purchase Date")
	public String getPurchasedate() {
		return purchasedate;
	}

	public void setPurchasedate(String purchasedate) {
		this.purchasedate = purchasedate;
	}

}