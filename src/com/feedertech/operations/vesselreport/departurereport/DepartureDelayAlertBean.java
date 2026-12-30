package com.feedertech.operations.vesselreport.departurereport;

/**
 * Row of the "departure entered late" alert mail - one departure record whose creation time is more than the
 * configured number of hours after the sailing date (BOSP, or COSP when BOSP is blank) that was keyed in.
 */
public class DepartureDelayAlertBean {

	private String departureId;
	private String vesselName;
	private String voyageId;
	private String sectorName;
	private String portName;
	private String createdBy;
	private String createdDate;
	private String sailingDate;
	private String sailingDateType;
	private String delayHours;

	public String getDepartureId() {
		return departureId;
	}

	public void setDepartureId(String departureId) {
		this.departureId = departureId;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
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

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getSailingDateType() {
		return sailingDateType;
	}

	public void setSailingDateType(String sailingDateType) {
		this.sailingDateType = sailingDateType;
	}

	public String getDelayHours() {
		return delayHours;
	}

	public void setDelayHours(String delayHours) {
		this.delayHours = delayHours;
	}

}
