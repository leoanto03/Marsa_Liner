package com.feedertech.salesmktg.shiftBooking;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "SHIFT BOOKING", formCode = "F0332")
public class ShiftBookingNewBean {

	private String sectorCode;
	private String sectorName;
	private String vesselCode;
	private String vesselName;
	private String voyageId;
	private String pol;
	private String pod;
	private String fpod;
	private String slot;
	private String customer;
	List<String> shiftBookingDetails;
	
	public String getSectorCode() {
		return sectorCode;
	}
	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}
	public String getSectorName() {
		return sectorName;
	}
	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}
	
	@AuditLoggable(fieldName = "VESSELCODE", displayName = "VESSEL CODE")
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	
	@AuditLoggable(fieldName = "VESSELNAME", displayName = "VESSEL NAME")
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	
	@AuditLoggable(fieldName = "VOYAGEID", displayName = "VOYAGE ID")
	public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}
	
	@AuditLoggable(fieldName = "POL", displayName = "POL")
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	
	@AuditLoggable(fieldName = "POD", displayName = "POD")
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	
	@AuditLoggable(fieldName = "POD", displayName = "POD")
	public String getFpod() {
		return fpod;
	}
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}
	public String getSlot() {
		return slot;
	}
	public void setSlot(String slot) {
		this.slot = slot;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public List<String> getShiftBookingDetails() {
		return shiftBookingDetails;
	}
	public void setShiftBookingDetails(List<String> shiftBookingDetails) {
		this.shiftBookingDetails = shiftBookingDetails;
	}
	
	
}
