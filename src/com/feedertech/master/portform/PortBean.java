package com.feedertech.master.portform;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;



@AuditLoggableType(tableName = "port_master", formCode = "F0102")

public class PortBean {
	
	public String portcode;
	public String storageCategory;
	public String storageCategoryView;
	public String portname;
	public String email;
	public String country;
	public String porttype;
	public String portisocode;
	public String id;
	public String text;
	public String is_active;
	public Boolean isactive;
	public boolean isSuccess;
	public Boolean rrrBlock;
	public String message;
	public Integer portUniqueId;
	public String agentname;
	private String depotagentname;
	public String address;
	public String phno;
	public String faxno;
	public String region;
	public String thub;
	private String created_by;
	private String created_date;
	private String modified_by;
	private String modified_date;
	public String agentFullname;
	public String depotagentFullName;
	public String regionName;
	private String querycheck;
	public String countryName;
	private String ctrlBranch;
	private String demDet;
	private String haulageType;
	private String gatewayPort;
	private String isactiveView;
	private String category;
	private String nearbyhub;

	


	private Double dischargeDwell;
	private Double blfreeDays;
	private Double loadDewll;
    private Double dry;
	private Double reefer;
	
	
	private String cslPortCode;
	private String branchName;
	private String igmTerminal;
	private int totalImportCount;
	private int totalUpdateCount;
	public String isBoth;
	public Boolean isImportOnly;
	public Boolean isExportOnly;
	private String isBothView;
	private String isImportView;
	private String isExportView;
	
	//new fields
	
	public String customTransmode;
	public String carrierName1;
	public String carrierCode;
	public int bondNo;
	public String portTransmode;
	public String fpodPortCode;
	public int customTpNo;
	public String customTpDate;
	
	public String autoPTI;
	public String appstorageTariff;
	private String customTransportmode;
	private String portTransportmode;
	
	 
public String getAppstorageTariff() {
		return appstorageTariff;
	}
	public void setAppstorageTariff(String appstorageTariff) {
		this.appstorageTariff = appstorageTariff;
	}
public String getAutoPTI() {
		return autoPTI;
	}
	public void setAutoPTI(String autoPTI) {
		this.autoPTI = autoPTI;
	}
public String getCustomTransmode() {
		return customTransmode;
	}
	public void setCustomTransmode(String customTransmode) {
		this.customTransmode = customTransmode;
	}
	public String getCarrierName1() {
		return carrierName1;
	}
	public void setCarrierName1(String carrierName1) {
		this.carrierName1 = carrierName1;
	}
	public String getCarrierCode() {
		return carrierCode;
	}
	public void setCarrierCode(String carrierCode) {
		this.carrierCode = carrierCode;
	}
	public int getBondNo() {
		return bondNo;
	}
	public void setBondNo(int bondNo) {
		this.bondNo = bondNo;
	}
	public String getPortTransmode() {
		return portTransmode;
	}
	public void setPortTransmode(String portTransmode) {
		this.portTransmode = portTransmode;
	}
	public String getFpodPortCode() {
		return fpodPortCode;
	}
	public void setFpodPortCode(String fpodPortCode) {
		this.fpodPortCode = fpodPortCode;
	}
	public int getCustomTpNo() {
		return customTpNo;
	}
	public void setCustomTpNo(int customTpNo) {
		this.customTpNo = customTpNo;
	}
	public String getCustomTpDate() {
		return customTpDate;
	}
	public void setCustomTpDate(String customTpDate) {
		this.customTpDate = customTpDate;
	}
public int getTotalUpdateCount() {
		return totalUpdateCount;
	}
	public void setTotalUpdateCount(int totalUpdateCount) {
		this.totalUpdateCount = totalUpdateCount;
	}
public int getTotalImportCount() {
		return totalImportCount;
	}
	public void setTotalImportCount(int totalImportCount) {
		this.totalImportCount = totalImportCount;
	}
public String getIgmTerminal() {
		return igmTerminal;
	}
	public void setIgmTerminal(String igmTerminal) {
		this.igmTerminal = igmTerminal;
	}
public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
public String getCslPortCode() {
	return cslPortCode;
}
public void setCslPortCode(String cslPortCode) {
	this.cslPortCode = cslPortCode;
}
	
	
	 
	public Double getDry() {
		return dry;
	}
	public void setDry(Double dry) {
		this.dry = dry;
	}
	public Double getReefer() {
		return reefer;
	}
	public void setReefer(Double reefer) {
		this.reefer = reefer;
	}
	public Double getDischargeDwell() {
		return dischargeDwell;
	}
	public void setDischargeDwell(Double dischargeDwell) {
		this.dischargeDwell = dischargeDwell;
	}
	public Double getBlfreeDays() {
		return blfreeDays;
	}
	public void setBlfreeDays(Double blfreeDays) {
		this.blfreeDays = blfreeDays;
	}
	public Double getLoadDewll() {
		return loadDewll;
	}
	public void setLoadDewll(Double loadDewll) {
		this.loadDewll = loadDewll;
	}
	public String getDemDet() {
		return demDet;
	}
	public void setDemDet(String demDet) {
		this.demDet = demDet;
	}
	public String getCtrlBranch() {
		return ctrlBranch;
	}
	public void setCtrlBranch(String ctrlBranch) {
		this.ctrlBranch = ctrlBranch;
	}
	@AuditLoggable(fieldName = "fax_number", displayName = "faxno")
	public String getFaxno() {
		return faxno;
	}
	public void setFaxno(String faxno) {
		this.faxno = faxno;
	}
	@AuditLoggable(fieldName = "phone_number", displayName = "phno")
	public String getPhno() {
		return phno;
	}
	public void setPhno(String phno) {
		this.phno = phno;
	}
	@AuditLoggable(fieldName = "address", displayName = "address")
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@AuditLoggable(fieldName = "agent_name", displayName = "agentname")
	public String getAgentname() {
		return agentname;
	}
	public void setAgentname(String agentname) {
		this.agentname = agentname;
	}
	public List<PortFreeDaysBean> freeDaysData;
	
	@AuditLoggable(fieldName = "port_unique_id", displayName = "portUniqueId")
	public Integer getPortUniqueId() {
		return portUniqueId;
	}
	public void setPortUniqueId(Integer portUniqueId) {
		this.portUniqueId = portUniqueId;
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
	public Boolean getIsSuccess() {
		return isSuccess;
	}
	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	 
	@AuditLoggable(fieldName = "isactive", displayName = "isactive")
	public Boolean getIsactive() {
		return isactive;
	}
	public void setIsactive(Boolean isactive) {
		this.isactive = isactive;
	}
	public void setSuccess(boolean isSuccess) {
		this.isSuccess = isSuccess;
	}
	@AuditLoggable(fieldName = "portcode", displayName = "portcode")
	public String getPortcode() {
		return portcode;
	}
	public void setPortcode(String portcode) {
		this.portcode = portcode;
	}
	@AuditLoggable(fieldName = "portname", displayName = "portname")
	public String getPortname() {
		return portname;
	}
	public void setPortname(String portname) {
		this.portname = portname;
	}
	@AuditLoggable(fieldName = "email", displayName = "email")
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@AuditLoggable(fieldName = "country_code", displayName = "country")
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	@AuditLoggable(fieldName = "porttype", displayName = "porttype")
	public String getPorttype() {
		return porttype;
	}
	public void setPorttype(String porttype) {
		this.porttype = porttype;
	}
	
	@AuditLoggable(fieldName = "thub", displayName = "thub")
	public String getThub() {
		return thub;
	}
	public void setThub(String thub) {
		this.thub = thub;
	}
	
	@AuditLoggable(fieldName = "created_by", displayName = "created_by")
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	
	@AuditLoggable(fieldName = "created_date", displayName = "created_date")
	public String getCreated_date() {
		return created_date;
	}
	public void setCreated_date(String created_date) {
		this.created_date = created_date;
	}
	
	@AuditLoggable(fieldName = "modified_by", displayName = "modified_by")
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	
	@AuditLoggable(fieldName = "modified_date", displayName = "modified_date")
	public String getModified_date() {
		return modified_date;
	}
	public void setModified_date(String modified_date) {
		this.modified_date = modified_date;
	}
	
	@AuditLoggable(fieldName = "portisocode", displayName = "portisocode")
	public String getPortisocode() {
		return portisocode;
	}
	public void setPortisocode(String portisocode) {
		this.portisocode = portisocode;
	}
	public List<PortFreeDaysBean> getFreeDaysData() {
		return freeDaysData;
	}
	public void setFreeDaysData(List<PortFreeDaysBean> freeDaysData) {
		this.freeDaysData = freeDaysData;
	}
	public String getDepotagentname() {
		return depotagentname;
	}
	public void setDepotagentname(String depotagentname) {
		this.depotagentname = depotagentname;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getAgentFullname() {
		return agentFullname;
	}
	public void setAgentFullname(String agentFullname) {
		this.agentFullname = agentFullname;
	}
	public String getDepotagentFullName() {
		return depotagentFullName;
	}
	public void setDepotagentFullName(String depotagentFullName) {
		this.depotagentFullName = depotagentFullName;
	}
	public String getRegionName() {
		return regionName;
	}
	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}
	public String getCountryName() {
		return countryName;
	}
	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public String getQuerycheck() {
		return querycheck;
	}
	public void setQuerycheck(String querycheck) {
		this.querycheck = querycheck;
	}
	public String getHaulageType() {
		return haulageType;
	}
	public void setHaulageType(String haulageType) {
		this.haulageType = haulageType;
	}
	public Boolean getRrrBlock() {
		return rrrBlock;
	}
	public void setRrrBlock(Boolean rrrBlock) {
		this.rrrBlock = rrrBlock;
	}
	public String getIs_active() {
		return is_active;
	}
	public void setIs_active(String is_active) {
		this.is_active = is_active;
	}
	public String getGatewayPort() {
		return gatewayPort;
	}
	public void setGatewayPort(String gatewayPort) {
		this.gatewayPort = gatewayPort;
	}
	public String getIsactiveView() {
		return isactiveView;
	}
	public void setIsactiveView(String isactiveView) {
		this.isactiveView = isactiveView;
	}
	
	public Boolean getIsImportOnly() {
		return isImportOnly;
	}
	public void setIsImportOnly(Boolean isImportOnly) {
		this.isImportOnly = isImportOnly;
	}
	public Boolean getIsExportOnly() {
		return isExportOnly;
	}
	public void setIsExportOnly(Boolean isExportOnly) {
		this.isExportOnly = isExportOnly;
	}
	public String getIsBothView() {
		return isBothView;
	}
	public void setIsBothView(String isBothView) {
		this.isBothView = isBothView;
	}
	public String getIsImportView() {
		return isImportView;
	}
	public void setIsImportView(String isImportView) {
		this.isImportView = isImportView;
	}
	public String getIsExportView() {
		return isExportView;
	}
	public void setIsExportView(String isExportView) {
		this.isExportView = isExportView;
	}
	public String getIsBoth() {
		return isBoth;
	}
	public void setIsBoth(String isBoth) {
		this.isBoth = isBoth;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getNearbyhub() {
		return nearbyhub;
	}
	public void setNearbyhub(String nearbyhub) {
		this.nearbyhub = nearbyhub;
	}
	public String getStorageCategory() {
		return storageCategory;
	}
	public void setStorageCategory(String storageCategory) {
		this.storageCategory = storageCategory;
	}
	public String getStorageCategoryView() {
		return storageCategoryView;
	}
	public void setStorageCategoryView(String storageCategoryView) {
		this.storageCategoryView = storageCategoryView;
	}
	public String getCustomTransportmode() {
		return customTransportmode;
	}
	public void setCustomTransportmode(String customTransportmode) {
		this.customTransportmode = customTransportmode;
	}
	public String getPortTransportmode() {
		return portTransportmode;
	}
	public void setPortTransportmode(String portTransportmode) {
		this.portTransportmode = portTransportmode;
	}
	
	
}
