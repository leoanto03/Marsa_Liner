package com.feedertech.operations.loading.loadingWorkOrder;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.UserRightsProperties;

@AuditLoggableType(tableName = "LOADING_SUMMARY", formCode = "F3640")
public class LoadingWorkorderBean extends UserRightsProperties {

	private String vessel;
	private String vesselID;
	private String voyage;
	private String pol;
	private String pod;
	private String totalTeus;
	private String workOrder;
	private String mlo;
	private String  mloname;
	private String doType;
	private boolean success;
	private String  bookingID;
	private String  loadingID;
	private String  blNo;
	private String  sailingDate;
	private String  message;

		
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getBlNo() {
		return blNo;
	}
	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}
	public String getVesselID() {
		return vesselID;
	}
	public void setVesselID(String vesselID) {
		this.vesselID = vesselID;
	}
	public String getMlo() {
		return mlo;
	}
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	public String getSailingDate() {
		return sailingDate;
	}
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}
	public String getBookingID() {
		return bookingID;
	}
	public void setBookingID(String bookingID) {
		this.bookingID = bookingID;
	}
	@AuditLoggable(fieldName = "Loading ID", displayName = "Loading ID")
	public String getLoadingID() {
		return loadingID;
	}
	public void setLoadingID(String loadingID) {
		this.loadingID = loadingID;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getDoType() {
		return doType;
	}
	public void setDoType(String doType) {
		this.doType = doType;
	}
	public String getMloname() {
		return mloname;
	}
	public void setMloname(String mloname) {
		this.mloname = mloname;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	public String getTotalTeus() {
		return totalTeus;
	}
	public void setTotalTeus(String totalTeus) {
		this.totalTeus = totalTeus;
	}
	@AuditLoggable(fieldName = "WO Number", displayName = "WO Number")
	public String getWorkOrder() {
		return workOrder;
	}
	public void setWorkOrder(String workOrder) {
		this.workOrder = workOrder;
	}


}
