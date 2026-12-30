package com.feedertech.commercial.spca.vesselinformation;

import java.util.ArrayList;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "vessel_info_dtl", formCode = "F0216")
public class VesselInformationBean {
	
	private String vesselCode;
	private String vesselName;
	private ArrayList<VesselInformationDtlBean> credittables;
	private ArrayList<VesselInformationDtlBean> credittables1;

	
	@AuditLoggable(fieldName = "vessel_id", displayName = "Vessel Code")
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

	public ArrayList<VesselInformationDtlBean> getCredittables() {
		return credittables;
	}

	public ArrayList<VesselInformationDtlBean> getCredittables1() {
		return credittables1;
	}

	public void setCredittables1(ArrayList<VesselInformationDtlBean> credittables1) {
		this.credittables1 = credittables1;
	}

	public void setCredittables(ArrayList<VesselInformationDtlBean> credittables) {
		this.credittables = credittables;
	}

}
