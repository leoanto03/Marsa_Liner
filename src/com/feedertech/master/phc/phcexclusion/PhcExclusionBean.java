package com.feedertech.master.phc.phcexclusion;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;



@AuditLoggableType(tableName = "phc_exclusion_mlo", formCode = "F3524")
public class PhcExclusionBean {
	private boolean edit;
	private String id;
	private int sId;
	private String text;
	private String slotName;
	private String slotshortName;
	private String mloShortName;
	private String vesselId;
	private String vesselName;
	private String voyageNo;
	private String sectorId;
	private String sectorName;
	private String vesselCode;
	private String mloName;
	private String validFrom;
	private String sector;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;
	private String mloshtname;
	private String mlo;
	private String validTo;
	private String mloCode;
	private String voyageId;
	private String fromDate;
	private String toDate;
	private String formCode;
	private String userId;
	private String companyCode;
	private String voyages;
	private List<PhcInclusionBean> inclusionList;
	private List<String> inclusionPortList= new ArrayList<>();
	
	public String getSlotName() {
		return slotName;
	}
	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}
	public String getSlotshortName() {
		return slotshortName;
	}
	public void setSlotshortName(String slotshortName) {
		this.slotshortName = slotshortName;
	}
	public String getMloShortName() {
		return mloShortName;
	}
	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}
	public String getVesselId() {
		return vesselId;
	}
	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}
	public String getVoyageNo() {
		return voyageNo;
	}
	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getSectorId() {
		return sectorId;
	}
	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}
	public String getSectorName() {
		return sectorName;
	}
	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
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
	public String getFormCode() {
		return formCode;
	}
	public void setFormCode(String formCode) {
		this.formCode = formCode;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getMloCode() {
		return mloCode;
	}
	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}
	public String getValidTo() {
		return validTo;
	}
	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}
	public String getMloshtname() {
		return mloshtname;
	}
	public void setMloshtname(String mloshtname) {
		this.mloshtname = mloshtname;
	}
	public String getMloName() {
		return mloName;
	}
	public void setMloName(String mloName) {
		this.mloName = mloName;
	}
	public String getValidFrom() {
		return validFrom;
	}
	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}
	
	@AuditLoggable(fieldName = "mlo", displayName = "Customer")
	public String getMlo() {
		return mlo;
	}
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	
	@AuditLoggable(fieldName = "sector", displayName = "Service")
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getModifiedDate() {
		return modifiedDate;
	}
	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public boolean isEdit() {
		return edit;
	}
	public void setEdit(boolean edit) {
		this.edit = edit;
	}
	
	@AuditLoggable(fieldName = "id", displayName = "Exclusion MLO ID")
	public int getsId() {
		return sId;
	}
	public void setsId(int sId) {
		this.sId = sId;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public List<PhcInclusionBean> getInclusionList() {
		return inclusionList;
	}
	public void setInclusionList(List<PhcInclusionBean> inclusionList) {
		this.inclusionList = inclusionList;
	}
	public String getVoyages() {
		return voyages;
	}
	public void setVoyages(String voyages) {
		this.voyages = voyages;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	public List<String> getInclusionPortList() {
		return inclusionPortList;
	}
	public void setInclusionPortList(List<String> inclusionPortList) {
		this.inclusionPortList = inclusionPortList;
	}

}
