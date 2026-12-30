package com.feedertech.master.territory;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;



@AuditLoggableType(tableName = "territory", formCode = "F6249")
public class TerritoryBean {

	private String territoryCode;
	private String sheetName;
	private String sheetNameOutlook;
	private String  serialno;
	private String month;
	private String year;
	private String regionFlag = "";
	private String countryFlag = "";
	private String terriFlag = "";
	private String terriCusWeek= "";
	

	private String locFlag = "";
	private Boolean listFlag  ;
	private String location;
	
	private String  locationCode ;
	
	private String region;
	private String territoryHead;
	private String tableName;
	private String formCode;
	private String description;
	private String territoryPerson;
	private String created_by;
	private String created_date;
	private String modified_by;
	private String modified_date;
	private String salespersonFrom;

	private String category;
	private String contactMode;
	private String date;
	private String meetingdate;
	private String lastDate;
	private String volumeDryTarget;
	private String volumeRefTarget;
	private String volumeDryActual;
	private String volumeRefActual;
	private String revenueDryTarget;
	private String revenueRefTarget;
	private String revenueDryActual;
	private String revenueRefActual;
	private String country;
	private String id;
	private String text;
	private String head;
	private String person;
	private List<TerritoryBean> customerList;
	private List<TerritoryBean> excelDetails;
	private Boolean isSuccess;
	private String type = "";
	
	private String locationCategory;
	private int bookcust;
	private int activecust;
	private int deactivecust;
	
	private String userId;
	private String sheetNameInactiveCust;
	public String getSheetNameInactiveCust() {
		return sheetNameInactiveCust;
	}

	public void setSheetNameInactiveCust(String sheetNameInactiveCust) {
		this.sheetNameInactiveCust = sheetNameInactiveCust;
	}

	private List<TerritoryBean> excelDetailsInactiveCust;
	
	public List<TerritoryBean> getExcelDetailsInactiveCust() {
		return excelDetailsInactiveCust;
	}

	public void setExcelDetailsInactiveCust(List<TerritoryBean> excelDetailsInactiveCust) {
		this.excelDetailsInactiveCust = excelDetailsInactiveCust;
	}

	public String getTerriCusWeek() {
		return terriCusWeek;
	}

	public void setTerriCusWeek(String terriCusWeek) {
		this.terriCusWeek = terriCusWeek;
	}
	public String getLocationCategory() {
		return locationCategory;
	}

	public void setLocationCategory(String locationCategory) {
		this.locationCategory = locationCategory;
	}

	public int getBookcust() {
		return bookcust;
	}

	public void setBookcust(int bookcust) {
		this.bookcust = bookcust;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getSheetNameOutlook() {
		return sheetNameOutlook;
	}

	public void setSheetNameOutlook(String sheetNameOutlook) {
		this.sheetNameOutlook = sheetNameOutlook;
	}

	public String getLocFlag() {
		return locFlag;
	}

	public void setLocFlag(String locFlag) {
		this.locFlag = locFlag;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getHead() {
		return head;
	}

	public void setHead(String head) {
		this.head = head;
	}

	public String getPerson() {
		return person;
	}

	public void setPerson(String person) {
		this.person = person;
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

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getRevenueDryTarget() {
		return revenueDryTarget;
	}

	public void setRevenueDryTarget(String revenueDryTarget) {
		this.revenueDryTarget = revenueDryTarget;
	}

	public String getRevenueRefTarget() {
		return revenueRefTarget;
	}

	public void setRevenueRefTarget(String revenueRefTarget) {
		this.revenueRefTarget = revenueRefTarget;
	}

	public String getRevenueDryActual() {
		return revenueDryActual;
	}

	public void setRevenueDryActual(String revenueDryActual) {
		this.revenueDryActual = revenueDryActual;
	}

	public String getRevenueRefActual() {
		return revenueRefActual;
	}

	public void setRevenueRefActual(String revenueRefActual) {
		this.revenueRefActual = revenueRefActual;
	}

	public String getVolumeDryTarget() {
		return volumeDryTarget;
	}

	public void setVolumeDryTarget(String volumeDryTarget) {
		this.volumeDryTarget = volumeDryTarget;
	}

	public String getVolumeRefTarget() {
		return volumeRefTarget;
	}

	public void setVolumeRefTarget(String volumeRefTarget) {
		this.volumeRefTarget = volumeRefTarget;
	}

	public String getVolumeDryActual() {
		return volumeDryActual;
	}

	public void setVolumeDryActual(String volumeDryActual) {
		this.volumeDryActual = volumeDryActual;
	}

	public String getVolumeRefActual() {
		return volumeRefActual;
	}

	public void setVolumeRefActual(String volumeRefActual) {
		this.volumeRefActual = volumeRefActual;
	}

	public String getMeetingdate() {
		return meetingdate;
	}

	public void setMeetingdate(String meetingdate) {
		this.meetingdate = meetingdate;
	}

	public String getLastDate() {
		return lastDate;
	}

	public void setLastDate(String lastDate) {
		this.lastDate = lastDate;
	}

	public String getVolumeTarget() {
		return volumeTarget;
	}

	public void setVolumeTarget(String volumeTarget) {
		this.volumeTarget = volumeTarget;
	}

	public String getVolumeActual() {
		return volumeActual;
	}

	public void setVolumeActual(String volumeActual) {
		this.volumeActual = volumeActual;
	}

	public String getRevenueTarget() {
		return revenueTarget;
	}

	public void setRevenueTarget(String revenueTarget) {
		this.revenueTarget = revenueTarget;
	}

	public String getRevenueActual() {
		return revenueActual;
	}

	public void setRevenueActual(String revenueActual) {
		this.revenueActual = revenueActual;
	}

	private String volumeTarget;
	private String volumeActual;;
	private String revenueTarget;
	private String revenueActual;

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getContactMode() {
		return contactMode;
	}

	public void setContactMode(String contactMode) {
		this.contactMode = contactMode;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getSalespersonFrom() {
		return salespersonFrom;
	}

	public void setSalespersonFrom(String salespersonFrom) {
		this.salespersonFrom = salespersonFrom;
	}

	public String getSalespersonTo() {
		return salespersonTo;
	}

	public void setSalespersonTo(String salespersonTo) {
		this.salespersonTo = salespersonTo;
	}

	private String salespersonTo;

	@AuditLoggable(fieldName = "territory_person", displayName = "Territory Person")
	public String getTerritoryPerson() {
		return territoryPerson;
	}

	public void setTerritoryPerson(String territoryPerson) {
		this.territoryPerson = territoryPerson;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public String getFormCode() {
		return formCode;
	}

	public void setFormCode(String formCode) {
		this.formCode = formCode;
	}

	@AuditLoggable(fieldName = "territory_code", displayName = "Territory Code")
	public String getTerritoryCode() {
		return territoryCode;
	}

	public void setTerritoryCode(String territoryCode) {
		this.territoryCode = territoryCode;
	}

	@AuditLoggable(fieldName = "region", displayName = "Region")
	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	@AuditLoggable(fieldName = "territory_head", displayName = "Territory Sales Head")
	public String getTerritoryHead() {
		return territoryHead;
	}

	public void setTerritoryHead(String territoryHead) {
		this.territoryHead = territoryHead;
	}

	@AuditLoggable(fieldName = "description", displayName = "Description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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

	private String headCode;
	private String headName;
	private String salesCode;
	private String salesName;
	private String customerCode;
	private String customerName;
	
	private Integer dry;
	private Integer reefer;
	private Integer teus;
	private Integer blcount;
	private Integer dry20;
 	private Integer dry40;
 	
 	//outlook
 	private Integer dry20out;
 	private Integer dry40out;
 	private Integer reeferout;
 	private Integer teusout;
 	private Integer varteus;
 	private Integer vard20;
 	private Integer vard40;
 	private Integer varr40;
 	

 	
	public Integer getVard20() {
		return vard20;
	}

	public void setVard20(Integer vard20) {
		this.vard20 = vard20;
	}

	public Integer getVard40() {
		return vard40;
	}

	public void setVard40(Integer vard40) {
		this.vard40 = vard40;
	}

	public Integer getVarr40() {
		return varr40;
	}

	public void setVarr40(Integer varr40) {
		this.varr40 = varr40;
	}

	public Integer getVarteus() {
		return varteus;
	}

	public void setVarteus(Integer varteus) {
		this.varteus = varteus;
	}

	public Integer getDry20out() {
		return dry20out;
	}

	public void setDry20out(Integer dry20out) {
		this.dry20out = dry20out;
	}

	public Integer getDry40out() {
		return dry40out;
	}

	public void setDry40out(Integer dry40out) {
		this.dry40out = dry40out;
	}

	public Integer getReeferout() {
		return reeferout;
	}

	public void setReeferout(Integer reeferout) {
		this.reeferout = reeferout;
	}

	public Integer getTeusout() {
		return teusout;
	}

	public void setTeusout(Integer teusout) {
		this.teusout = teusout;
	}

	public String getHeadCode() {
		return headCode;
	}

	public void setHeadCode(String headCode) {
		this.headCode = headCode;
	}

	public String getHeadName() {
		return headName;
	}

	public void setHeadName(String headName) {
		this.headName = headName;
	}

	public String getSalesCode() {
		return salesCode;
	}

	public void setSalesCode(String salesCode) {
		this.salesCode = salesCode;
	}

	public String getSalesName() {
		return salesName;
	}

	public void setSalesName(String salesName) {
		this.salesName = salesName;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public Integer getDry() {
		return dry;
	}

	public void setDry(Integer dry) {
		this.dry = dry;
	}

	public Integer getReefer() {
		return reefer;
	}

	public void setReefer(Integer reefer) {
		this.reefer = reefer;
	}

	public Integer getTeus() {
		return teus;
	}

	public void setTeus(Integer teus) {
		this.teus = teus;
	}

	public Integer getBlcount() {
		return blcount;
	}

	public void setBlcount(Integer blcount) {
		this.blcount = blcount;
	}

	public List<TerritoryBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<TerritoryBean> customerList) {
		this.customerList = customerList;
	}

	public List<TerritoryBean> getExcelDetails() {
		return excelDetails;
	}

	public void setExcelDetails(List<TerritoryBean> excelDetails) {
		this.excelDetails = excelDetails;
	}

	public String getRegionFlag() {
		return regionFlag;
	}

	public void setRegionFlag(String regionFlag) {
		this.regionFlag = regionFlag;
	}

	public String getCountryFlag() {
		return countryFlag;
	}

	public void setCountryFlag(String countryFlag) {
		this.countryFlag = countryFlag;
	}

	public String getTerriFlag() {
		return terriFlag;
	}

	public void setTerriFlag(String terriFlag) {
		this.terriFlag = terriFlag;
	}

	public Boolean getIsSuccess() {
		return isSuccess;
	}

	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public String getSheetName() {
		return sheetName;
	}

	public void setSheetName(String sheetName) {
		this.sheetName = sheetName;
	}

	public Boolean getListFlag() {
		return listFlag;
	}

	public void setListFlag(Boolean listFlag) {
		this.listFlag = listFlag;
	}

	public Integer getDry20() {
		return dry20;
	}

	public void setDry20(Integer dry20) {
		this.dry20 = dry20;
	}

	public Integer getDry40() {
		return dry40;
	}

	public void setDry40(Integer dry40) {
		this.dry40 = dry40;
	}

	public String getSerialno() {
		return serialno;
	}

	public void setSerialno(String serialno) {
		this.serialno = serialno;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}
	
	private int sno;



	public int getSno() {
		return sno;
	}

	public void setSno(int sno) {
		this.sno = sno;
	}

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}
	
	private String filePath;
	private String file;
	private int custcount;



	public int getCustcount() {
		return custcount;
	}

	public void setCustcount(int custcount) {
		this.custcount = custcount;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getFile() {
		return file;
	}

	public void setFile(String file) {
		this.file = file;
	}
	private String agentCode;



	public String getAgentCode() {
		return agentCode;
	}

	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
	}
	
	private String propCode;



	public String getPropCode() {
		return propCode;
	}

	public void setPropCode(String propCode) {
		this.propCode = propCode;
	}
	
	private Boolean isActive;

	private String sizeType;

	public String getSizeType() {
		return sizeType;
	}

	public void setSizeType(String sizeType) {
		this.sizeType = sizeType;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public int getActivecust() {
		return activecust;
	}

	public void setActivecust(int activecust) {
		this.activecust = activecust;
	}

	public int getDeactivecust() {
		return deactivecust;
	}

	public void setDeactivecust(int deactivecust) {
		this.deactivecust = deactivecust;
	}
	
	
	private List<TerritoryBean> inactiveCustList;

	public List<TerritoryBean> getInactiveCustList() {
		return inactiveCustList;
	}

	public void setInactiveCustList(List<TerritoryBean> inactiveCustList) {
		this.inactiveCustList = inactiveCustList;
	}
	
	
	private Boolean activeFlag;
	
	public Boolean getActiveFlag() {
		return activeFlag;
	}

	public void setActiveFlag(Boolean activeFlag) {
		this.activeFlag = activeFlag;
	}

}
