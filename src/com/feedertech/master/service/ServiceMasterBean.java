package com.feedertech.master.service;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "vessel_master", formCode = "F0043")
public class ServiceMasterBean {

	private String sectorCode;
	private String sectorName;
	private long sectorSlnoNumber;
	private String operationSince;
	private String  serviceLoc;
	private String eqmtCntrlEnable;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;
	private String isActive;
	private String commenceDate;
	private String completionDate;
	private String companyCode;
	private String companyName;
	private String shortName;	
	private String comLocation;
	private String companyLocation;
	private String id;
	
	private boolean isSuccess;
	private String message;
	
	private String malaysia_sector;
	
	//proforma schedule
	private String port;
	private String arrived;
	private String pilotInHrs;
	private String berthed;
	private String unBerthed;
	private String pilotOutHrs;
	private String ETA_sailed;
	private String buffer;
	private String windowHrs;
	private String portStay;
	private String distance;
	private String speed;
	private String steamingHrs;
	private String moves;
	private String filePath;
	private String arrivedDate;
	
	private Double windowcal;
	private Double portcal;
	private Double distancecal;
	private Double steamingHrcal;
	private Double movescal;
	private Double speedcal;
	private Double arrivedcal;
	
	private String validFrom;
	private String validTill;
	private Integer versionNo;
	private List<ServiceMasterBean> files;
	private String filename;
	private String filepath;
	
	
	
	
	

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	public List<ServiceMasterBean> getFiles() {
		return files;
	}

	public void setFiles(List<ServiceMasterBean> files) {
		this.files = files;
	}

	public Integer getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(Integer versionNo) {
		this.versionNo = versionNo;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getValidTill() {
		return validTill;
	}

	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}

	public Double getWindowcal() {
		return windowcal;
	}

	public void setWindowcal(Double windowcal) {
		this.windowcal = windowcal;
	}

	public Double getPortcal() {
		return portcal;
	}

	public void setPortcal(Double portcal) {
		this.portcal = portcal;
	}

	public Double getDistancecal() {
		return distancecal;
	}

	public void setDistancecal(Double distancecal) {
		this.distancecal = distancecal;
	}

	public Double getSteamingHrcal() {
		return steamingHrcal;
	}

	public void setSteamingHrcal(Double steamingHrcal) {
		this.steamingHrcal = steamingHrcal;
	}

	public Double getMovescal() {
		return movescal;
	}

	public void setMovescal(Double movescal) {
		this.movescal = movescal;
	}

	public Double getSpeedcal() {
		return speedcal;
	}

	public void setSpeedcal(Double speedcal) {
		this.speedcal = speedcal;
	}

	public Double getArrivedcal() {
		return arrivedcal;
	}

	public void setArrivedcal(Double arrivedcal) {
		this.arrivedcal = arrivedcal;
	}

	public String getArrivedDate() {
		return arrivedDate;
	}

	public void setArrivedDate(String arrivedDate) {
		this.arrivedDate = arrivedDate;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getArrived() {
		return arrived;
	}

	public void setArrived(String arrived) {
		this.arrived = arrived;
	}

	 

	public String getBerthed() {
		return berthed;
	}

	public void setBerthed(String berthed) {
		this.berthed = berthed;
	}

	public String getUnBerthed() {
		return unBerthed;
	}

	public void setUnBerthed(String unBerthed) {
		this.unBerthed = unBerthed;
	}

 

	public String getETA_sailed() {
		return ETA_sailed;
	}

	public void setETA_sailed(String eTA_sailed) {
		ETA_sailed = eTA_sailed;
	}

	public String getBuffer() {
		return buffer;
	}

	public void setBuffer(String buffer) {
		this.buffer = buffer;
	}

	public String getWindowHrs() {
		return windowHrs;
	}

	public void setWindowHrs(String windowHrs) {
		this.windowHrs = windowHrs;
	}

	public String getPortStay() {
		return portStay;
	}

	public void setPortStay(String portStay) {
		this.portStay = portStay;
	}

	public String getDistance() {
		return distance;
	}

	public void setDistance(String distance) {
		this.distance = distance;
	}

	public String getSpeed() {
		return speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

 
 

	public String getPilotInHrs() {
		return pilotInHrs;
	}

	public void setPilotInHrs(String pilotInHrs) {
		this.pilotInHrs = pilotInHrs;
	}

	public String getPilotOutHrs() {
		return pilotOutHrs;
	}

	public void setPilotOutHrs(String pilotOutHrs) {
		this.pilotOutHrs = pilotOutHrs;
	}

	public String getSteamingHrs() {
		return steamingHrs;
	}

	public void setSteamingHrs(String steamingHrs) {
		this.steamingHrs = steamingHrs;
	}

	public String getMoves() {
		return moves;
	}

	public void setMoves(String moves) {
		this.moves = moves;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getMalaysia_sector() {
		return malaysia_sector;
	}

	public void setMalaysia_sector(String malaysia_sector) {
		this.malaysia_sector = malaysia_sector;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getShortName() {
		return shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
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

	private String text;
	private boolean isEdit;

	@AuditLoggable(fieldName = "sector_code", displayName = "Service Code")
	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	@AuditLoggable(fieldName = "sector_name", displayName = "Service Name")
	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	@AuditLoggable(fieldName = "operation_since", displayName = "Operation Since")
	public String getOperationSince() {
		return operationSince;
	}

	public void setOperationSince(String operationSince) {
		this.operationSince = operationSince;
	}

	@AuditLoggable(fieldName = "eqpt_cntrl", displayName = "Equipment Control Enabled")
	public String getEqmtCntrlEnable() {
		return eqmtCntrlEnable;
	}

	public void setEqmtCntrlEnable(String eqmtCntrlEnable) {
		this.eqmtCntrlEnable = eqmtCntrlEnable;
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

	@AuditLoggable(fieldName = "sector_active", displayName = "Active")
	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	@AuditLoggable(fieldName = "commencement Date", displayName = "Commencement Date")
	public String getCommenceDate() {
		return commenceDate;
	}

	public void setCommenceDate(String commenceDate) {
		this.commenceDate = commenceDate;
	}

	@AuditLoggable(fieldName = "completion_date", displayName = "Completion Date")
	public String getCompletionDate() {
		return completionDate;
	}

	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}

	@AuditLoggable(fieldName = "sec_company_code", displayName = "Company Location")
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	
	public String getCompanyLocation() {
		return companyLocation;
	}

	public void setCompanyLocation(String companyLocation) {
		this.companyLocation = companyLocation;
	}

	public boolean getisEdit() {
		return isEdit;
	}

	public void setisEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public long getSectorSlnoNumber() {
		return sectorSlnoNumber;
	}

	public void setSectorSlnoNumber(long sectorSlnoNumber) {
		this.sectorSlnoNumber = sectorSlnoNumber;
	}

	public String getComLocation() {
		return comLocation;
	}

	public void setComLocation(String comLocation) {
		this.comLocation = comLocation;
	}

	public String getServiceLoc() {
		return serviceLoc;
	}

	public void setServiceLoc(String serviceLoc) {
		this.serviceLoc = serviceLoc;
	}

	public boolean isSuccess() {
		return isSuccess;
	}

	public void setSuccess(boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	
}
