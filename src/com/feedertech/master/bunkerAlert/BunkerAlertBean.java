package com.feedertech.master.bunkerAlert;

public class BunkerAlertBean {

	private String voyageId;
	private String sectorId;
	private String port;
	private boolean isBunkerAcknowledged;
	private Integer portSequence;

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getSectorId() {
		return sectorId;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public boolean getIsBunkerAcknowledged() {
		return isBunkerAcknowledged;
	}

	public void setIsBunkerAcknowledged(boolean isBunkerAcknowledged) {
		this.isBunkerAcknowledged = isBunkerAcknowledged;
	}

	public Integer getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(Integer portSequence) {
		this.portSequence = portSequence;
	}

}
