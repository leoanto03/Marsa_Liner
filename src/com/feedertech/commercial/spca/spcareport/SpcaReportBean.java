package com.feedertech.commercial.spca.spcareport;

public class SpcaReportBean {
	private String id;
	private String text;
	private String vesselName;
	private String vesselCode;
	private String voyageNo;
	private String sectorId;
	private String vesselFlag;
	private String built;
	private String draft;
	private String noonDate;
	private String inActiveVesselCode;
	private String inActiveVesselName;

	public Double getGrt() {
		return grt;
	}

	public void setGrt(Double grt) {
		this.grt = grt;
	}

	private Double grt;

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

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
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

	/**
	 * @return
	 */
	public String getVesselFlag() {
		return vesselFlag;
	}

	public void setVesselFlag(String vesselFlag) {
		this.vesselFlag = vesselFlag;
	}

	public String getBuilt() {
		return built;
	}

	public void setBuilt(String built) {
		this.built = built;
	}

	public String getDraft() {
		return draft;
	}

	public void setDraft(String draft) {
		this.draft = draft;
	}

	public String getInActiveVesselCode() {
		return inActiveVesselCode;
	}

	public void setInActiveVesselCode(String inActiveVesselCode) {
		this.inActiveVesselCode = inActiveVesselCode;
	}

	public String getInActiveVesselName() {
		return inActiveVesselName;
	}

	public void setInActiveVesselName(String inActiveVesselName) {
		this.inActiveVesselName = inActiveVesselName;
	}

	public String getNoonDate() {
		return noonDate;
	}

	public void setNoonDate(String noonDate) {
		this.noonDate = noonDate;
	}

}
