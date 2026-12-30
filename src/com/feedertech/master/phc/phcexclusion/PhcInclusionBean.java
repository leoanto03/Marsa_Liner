package com.feedertech.master.phc.phcexclusion;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.SelectivityBean;
@AuditLoggableType(tableName = "phc_exclusion_mlo_dtl", formCode = "F3524")
public class PhcInclusionBean {
	private Integer exclusionDtlId;
	private Integer exclusionMloId;
	private String vesselCode;
	private List<String> voyageId;
	private List<SelectivityBean> voyageList= new ArrayList<>();
	
	public Integer getExclusionDtlId() {
		return exclusionDtlId;
	}

	

	public void setExclusionDtlId(Integer exclusionDtlId) {
		this.exclusionDtlId = exclusionDtlId;
	}

	@AuditLoggable(fieldName = "id", displayName = "Exclusion MLO ID")
	public Integer getExclusionMloId() {
		return exclusionMloId;
	}

	public void setExclusionMloId(Integer exclusionMloId) {
		this.exclusionMloId = exclusionMloId;
	}

	@AuditLoggable(fieldName = "vessel_code", displayName = "Vessel Code")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "vessel_id", displayName = "Vessel ID")
	public List<String> getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(List<String> voyageId) {
		this.voyageId = voyageId;
	}



	public List<SelectivityBean> getVoyageList() {
		return voyageList;
	}



	public void setVoyageList(List<SelectivityBean> voyageList) {
		this.voyageList = voyageList;
	}

}
