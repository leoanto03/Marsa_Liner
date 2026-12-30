package com.feedertech.operations.voyage.preVoyageEstimation;

/**
 * Actual berthing / sailing of one port call, read from the arrival and
 * departure reports. Used to fill the Actual arrival & departure of the
 * port details grid instead of making the user key them.
 */
public class VoyEstPortTimeBean {

	private String portSequence;
	private String portCode;
	private String portIso;
	private String arrival;
	private String departure;
	/* 1 = the closing call, read from the first arrival of the vessel's next voyage */
	private int endCall;
	/* the call's remark from the OPS Remarks screen (ops_remarks), null when none */
	private String opsRemarks;

	public String getOpsRemarks() {
		return opsRemarks;
	}

	public void setOpsRemarks(String opsRemarks) {
		this.opsRemarks = opsRemarks;
	}

	public int getEndCall() {
		return endCall;
	}

	public void setEndCall(int endCall) {
		this.endCall = endCall;
	}

	public String getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getPortIso() {
		return portIso;
	}

	public void setPortIso(String portIso) {
		this.portIso = portIso;
	}

	public String getArrival() {
		return arrival;
	}

	public void setArrival(String arrival) {
		this.arrival = arrival;
	}

	public String getDeparture() {
		return departure;
	}

	public void setDeparture(String departure) {
		this.departure = departure;
	}

}
