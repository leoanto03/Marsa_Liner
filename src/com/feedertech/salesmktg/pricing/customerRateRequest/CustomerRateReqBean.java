package com.feedertech.salesmktg.pricing.customerRateRequest;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "CUST_RATE_REQ", formCode = "F0224")
public class CustomerRateReqBean {

	private String custReqId;
	private String custName;
	private String status;
	private String mloCode;
	private int vesselMasterId;
	private String vesselCode;
	private String quotatondt1;
	private String vesselName;
	private String owner;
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
	private int noOfCrew;
	private int freshWaterCapacity;
	private int foCapacity;
	private String fuelOilType;
	private String portFoConsumSpeed;
	private int gasOilCapacity;
	private String gasOilType;
	private String portGasOilConsumDay;
	private double vesselSpeed;
	private double vesselCapacity;
	private int craneCapacity;
	private int noRefPoints;
	private String highCubeLoad;
	private int swlOfCranes;
	private int noOfCranes;
	private String steamFoConsum;
	private String steamGasOilConsumDay;
	private String isActive;
	private double grossReg;
	private String isFlag;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;
	private double d20;
	private double d40;
	private double d45;
	private double m20;
	private double m40;
	private double m45;
	private String dataOfIssue;
	private String remarks;
	private String currencyCode;
	private String exchangeRate;
	private String vessel;
	private String voyage;
	private String quotationType;
	private String custEmailId;
	private String pol;
	private String pod;
	private String sectorCode;
	private String validFrom;
	private String validTill;
	private String payerCode;
	private String termsofshipment;
	private int qpp_id;
	
	private String eta;
	private String etd;
	private String sectorid;
	
	private String service;

	@AuditLoggable(fieldName = "mlo_id", displayName = "Customer")
	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	
	@AuditLoggable(fieldName = "quotation_dt", displayName = "Date Of Issue")
	public String getDataOfIssue() {
		return dataOfIssue;
	}

	public void setDataOfIssue(String dataOfIssue) {
		this.dataOfIssue = dataOfIssue;
	}

	@AuditLoggable(fieldName = "remarks", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	@AuditLoggable(fieldName = "rate", displayName = "Exchange Rate")
	public String getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "vessel", displayName = "Vessel")
	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	@AuditLoggable(fieldName = "voyage", displayName = "Voyage")
	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	@AuditLoggable(fieldName = "quotation_type", displayName = "Quotation Type")
	public String getQuotationType() {
		return quotationType;
	}

	public void setQuotationType(String quotationType) {
		this.quotationType = quotationType;
	}

	@AuditLoggable(fieldName = "EMAIL_ID", displayName = "Email")
	public String getCustEmailId() {
		return custEmailId;
	}

	public void setCustEmailId(String custEmailId) {
		this.custEmailId = custEmailId;
	}

	@AuditLoggable(fieldName = "pol", displayName = "POL")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	@AuditLoggable(fieldName = "pod", displayName = "POD")
	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	@AuditLoggable(fieldName = "sector", displayName = "Service")
	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	@AuditLoggable(fieldName = "valid_from", displayName = "Valid From")
	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	@AuditLoggable(fieldName = "valid_till", displayName = "Valid To")
	public String getValidTill() {
		return validTill;
	}

	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}

	@AuditLoggable(fieldName = "shipper_id", displayName = "Payer")
	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	@AuditLoggable(fieldName = "terms_of_shipment", displayName = "Terms of Shipment")
	public String getTermsofshipment() {
		return termsofshipment;
	}

	public void setTermsofshipment(String termsofshipment) {
		this.termsofshipment = termsofshipment;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}



	private String gear;

	private boolean isEdit; // Button Change While Adding and Updating

	public boolean getisEdit() {
		return isEdit;
	}

	public void setisEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getGear() {
		return gear;
	}

	public void setGear(String gear) {
		this.gear = gear;
	}

	private String deck;

	// drop down fields

	private String vendorCode;

	// drop down fields

	public int getVesselMasterId() {
		return vesselMasterId;
	}

	public String getFlagOfficialNumber() {
		return flagOfficialNumber;
	}

	public void setFlagOfficialNumber(String flagOfficialNumber) {
		this.flagOfficialNumber = flagOfficialNumber;
	}

	public String getCallSign() {
		return callSign;
	}

	public void setCallSign(String callSign) {
		this.callSign = callSign;
	}

	public String getYearPlace() {
		return yearPlace;
	}

	public void setYearPlace(String yearPlace) {
		this.yearPlace = yearPlace;
	}

	public String getLoaLBP() {
		return loaLBP;
	}

	public void setLoaLBP(String loaLBP) {
		this.loaLBP = loaLBP;
	}

	public double getBeam() {
		return beam;
	}

	public void setBeam(double beam) {
		this.beam = beam;
	}

	public double getNetRegdTonnage() {
		return netRegdTonnage;
	}

	public void setNetRegdTonnage(double netRegdTonnage) {
		this.netRegdTonnage = netRegdTonnage;
	}

	public String getSummerDwtDraft() {
		return summerDwtDraft;
	}

	public void setSummerDwtDraft(String summerDwtDraft) {
		this.summerDwtDraft = summerDwtDraft;
	}

	public int getNoOfCrew() {
		return noOfCrew;
	}

	public void setNoOfCrew(int noOfCrew) {
		this.noOfCrew = noOfCrew;
	}

	public int getFreshWaterCapacity() {
		return freshWaterCapacity;
	}

	public void setFreshWaterCapacity(int freshWaterCapacity) {
		this.freshWaterCapacity = freshWaterCapacity;
	}

	public int getFoCapacity() {
		return foCapacity;
	}

	public void setFoCapacity(int foCapacity) {
		this.foCapacity = foCapacity;
	}

	public String getFuelOilType() {
		return fuelOilType;
	}

	public void setFuelOilType(String fuelOilType) {
		this.fuelOilType = fuelOilType;
	}

	public String getPortFoConsumSpeed() {
		return portFoConsumSpeed;
	}

	public void setPortFoConsumSpeed(String portFoConsumSpeed) {
		this.portFoConsumSpeed = portFoConsumSpeed;
	}

	public int getGasOilCapacity() {
		return gasOilCapacity;
	}

	public void setGasOilCapacity(int gasOilCapacity) {
		this.gasOilCapacity = gasOilCapacity;
	}

	public String getGasOilType() {
		return gasOilType;
	}

	public void setGasOilType(String gasOilType) {
		this.gasOilType = gasOilType;
	}

	public String getPortGasOilConsumDay() {
		return portGasOilConsumDay;
	}

	public void setPortGasOilConsumDay(String portGasOilConsumDay) {
		this.portGasOilConsumDay = portGasOilConsumDay;
	}

	public double getVesselSpeed() {
		return vesselSpeed;
	}

	public void setVesselSpeed(double vesselSpeed) {
		this.vesselSpeed = vesselSpeed;
	}

	public double getVesselCapacity() {
		return vesselCapacity;
	}

	public void setVesselCapacity(double vesselCapacity) {
		this.vesselCapacity = vesselCapacity;
	}

	public int getCraneCapacity() {
		return craneCapacity;
	}

	public void setCraneCapacity(int craneCapacity) {
		this.craneCapacity = craneCapacity;
	}

	public int getNoRefPoints() {
		return noRefPoints;
	}

	public void setNoRefPoints(int noRefPoints) {
		this.noRefPoints = noRefPoints;
	}

	public String getHighCubeLoad() {
		return highCubeLoad;
	}

	public void setHighCubeLoad(String highCubeLoad) {
		this.highCubeLoad = highCubeLoad;
	}

	public int getSwlOfCranes() {
		return swlOfCranes;
	}

	public void setSwlOfCranes(int swlOfCranes) {
		this.swlOfCranes = swlOfCranes;
	}

	public int getNoOfCranes() {
		return noOfCranes;
	}

	public void setNoOfCranes(int noOfCranes) {
		this.noOfCranes = noOfCranes;
	}

	public String getSteamFoConsum() {
		return steamFoConsum;
	}

	public void setSteamFoConsum(String steamFoConsum) {
		this.steamFoConsum = steamFoConsum;
	}

	public String getSteamGasOilConsumDay() {
		return steamGasOilConsumDay;
	}

	public void setSteamGasOilConsumDay(String steamGasOilConsumDay) {
		this.steamGasOilConsumDay = steamGasOilConsumDay;
	}

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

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

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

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

	public String getDeck() {
		return deck;
	}

	public void setDeck(String deck) {
		this.deck = deck;
	}

	public String getIsFlag() {
		return isFlag;
	}

	public void setIsFlag(String isFlag) {
		this.isFlag = isFlag;
	}

	public String getCustReqId() {
		return custReqId;
	}

	public void setCustReqId(String custReqId) {
		this.custReqId = custReqId;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@AuditLoggable(fieldName = "d20", displayName = "D20")
	public double getD20() {
		return d20;
	}

	public void setD20(double d20) {
		this.d20 = d20;
	}

	@AuditLoggable(fieldName = "d40", displayName = "D40")
	public double getD40() {
		return d40;
	}

	public void setD40(double d40) {
		this.d40 = d40;
	}

	@AuditLoggable(fieldName = "d45", displayName = "D45")
	public double getD45() {
		return d45;
	}

	public void setD45(double d45) {
		this.d45 = d45;
	}

	@AuditLoggable(fieldName = "m20", displayName = "M20")
	public double getM20() {
		return m20;
	}

	public void setM20(double m20) {
		this.m20 = m20;
	}

	@AuditLoggable(fieldName = "m40", displayName = "M40")
	public double getM40() {
		return m40;
	}

	public void setM40(double m40) {
		this.m40 = m40;
	}

	@AuditLoggable(fieldName = "m45", displayName = "M45")
	public double getM45() {
		return m45;
	}

	public void setM45(double m45) {
		this.m45 = m45;
	}

	public int getQpp_id() {
		return qpp_id;
	}

	public void setQpp_id(int qpp_id) {
		this.qpp_id = qpp_id;
	}

	public String getQuotatondt1() {
		return quotatondt1;
	}

	public void setQuotatondt1(String quotatondt1) {
		this.quotatondt1 = quotatondt1;
	}

	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	public String getEtd() {
		return etd;
	}

	public void setEtd(String etd) {
		this.etd = etd;
	}

	public String getSectorid() {
		return sectorid;
	}

	public void setSectorid(String sectorid) {
		this.sectorid = sectorid;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	
}