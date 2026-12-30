package com.feedertech.operations.vesselreport.terminaldepaturereport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TerminalDepartureBean extends BasicResultBean {

	private String id;
	private String text;
	private String slotName;
	private String vesselId;
	private String vesselName;
	private String voyageNo;
	private String sectorId;
	private String sectorName;
	private String slot;
	private String mlo;
	private String portCode;
	private int polSequence;
	private String vesselArrivalTime;
	private String date;
	private String vesselBerthedTime;
	private String commencedOpr;
	private String completedOpr;
	private String sldPort;
	private String nextPort;
	private String sailingDraftFwd;
	private String etaNextPort;
	private String sailingDraftAft;
	private String departureRemarks;
	private String remarks;
	private String arrivalRemarks;

	private String bunkerName;
	private double arrivalQty;
	private double departureQty;
	private double receivedQty;
	private List bunkerQtyList;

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

	public String getSlotName() {
		return slotName;
	}

	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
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

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public int getPolSequence() {
		return polSequence;
	}

	public void setPolSequence(int polSequence) {
		this.polSequence = polSequence;
	}

	public String getVesselArrivalTime() {
		return vesselArrivalTime;
	}

	public void setVesselArrivalTime(String vesselArrivalTime) {
		this.vesselArrivalTime = vesselArrivalTime;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getVesselBerthedTime() {
		return vesselBerthedTime;
	}

	public void setVesselBerthedTime(String vesselBerthedTime) {
		this.vesselBerthedTime = vesselBerthedTime;
	}

	public String getCommencedOpr() {
		return commencedOpr;
	}

	public void setCommencedOpr(String commencedOpr) {
		this.commencedOpr = commencedOpr;
	}

	public String getCompletedOpr() {
		return completedOpr;
	}

	public void setCompletedOpr(String completedOpr) {
		this.completedOpr = completedOpr;
	}

	public String getSldPort() {
		return sldPort;
	}

	public void setSldPort(String sldPort) {
		this.sldPort = sldPort;
	}

	public String getNextPort() {
		return nextPort;
	}

	public void setNextPort(String nextPort) {
		this.nextPort = nextPort;
	}

	public String getSailingDraftFwd() {
		return sailingDraftFwd;
	}

	public void setSailingDraftFwd(String sailingDraftFwd) {
		this.sailingDraftFwd = sailingDraftFwd;
	}

	public String getEtaNextPort() {
		return etaNextPort;
	}

	public void setEtaNextPort(String etaNextPort) {
		this.etaNextPort = etaNextPort;
	}

	public String getSailingDraftAft() {
		return sailingDraftAft;
	}

	public void setSailingDraftAft(String sailingDraftAft) {
		this.sailingDraftAft = sailingDraftAft;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getBunkerName() {
		return bunkerName;
	}

	public void setBunkerName(String bunkerName) {
		this.bunkerName = bunkerName;
	}

	public String getArrivalRemarks() {
		return arrivalRemarks;
	}

	public void setArrivalRemarks(String arrivalRemarks) {
		this.arrivalRemarks = arrivalRemarks;
	}

	public List getBunkerQtyList() {
		return bunkerQtyList;
	}

	public void setBunkerQtyList(List bunkerQtyList) {
		this.bunkerQtyList = bunkerQtyList;
	}

	public String getDepartureRemarks() {
		return departureRemarks;
	}

	public void setDepartureRemarks(String departureRemarks) {
		this.departureRemarks = departureRemarks;
	}

	public double getArrivalQty() {
		return arrivalQty;
	}

	public void setArrivalQty(double arrivalQty) {
		this.arrivalQty = arrivalQty;
	}

	public double getDepartureQty() {
		return departureQty;
	}

	public void setDepartureQty(double departureQty) {
		this.departureQty = departureQty;
	}

	public double getReceivedQty() {
		return receivedQty;
	}

	public void setReceivedQty(double receivedQty) {
		this.receivedQty = receivedQty;
	}

}
