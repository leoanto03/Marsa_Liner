package com.feedertech.commercial.eosp;

public class EospCaptMsgBean {
	
	private String vesselCode;;
	private String vesselName;;
	private String vessel;
	private String id;
	private String text;
	private String voyage;
	private String port;
	private String eospDate;
	private String distanceCovered;
	private String hfo_Rob;
	private String mgo_Rob;
	private String fw_Rob;
	private String windforce;
	private String seaCondition;

	private String day;
	private String month;
	private String year;
	private String time;

	@Override
	public String toString() {
		StringBuffer buff = new StringBuffer();
		buff.append("id : " + id + "\n");
		return buff.toString();
	}

	

	private Long requestId;
	private Double nominalTues;
	private Double nominalTuesApproved;
	private Double effectiveTuesApproved;
	private Double effectiveTues;
	private String sectorCode;
	private String remarks;
	private String status;
	private String portRotation;
	private String period;
	private String periodApproved;
	private String layCan;
	private String layCanApproved;
	private String hireRateExpectation;
	private String hireRateApproved;
	private String deliveryPort;
	private String deliveryPortApproved;
	private String reDeliveryPort;
	private String reDeliveryPortApproved;
	private String remarksApproved;
	

	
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

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getEospDate() {
		return eospDate;
	}

	public void setEospDate(String eospDate) {
		this.eospDate = eospDate;
	}

	public String getDistanceCovered() {
		return distanceCovered;
	}

	public void setDistanceCovered(String distanceCovered) {
		this.distanceCovered = distanceCovered;
	}

	public String getHfo_Rob() {
		return hfo_Rob;
	}

	public void setHfo_Rob(String hfo_Rob) {
		this.hfo_Rob = hfo_Rob;
	}

	public String getMgo_Rob() {
		return mgo_Rob;
	}

	public void setMgo_Rob(String mgo_Rob) {
		this.mgo_Rob = mgo_Rob;
	}

	public String getFw_Rob() {
		return fw_Rob;
	}

	public void setFw_Rob(String fw_Rob) {
		this.fw_Rob = fw_Rob;
	}

	public String getWindforce() {
		return windforce;
	}

	public void setWindforce(String windforce) {
		this.windforce = windforce;
	}

	public String getSeaCondition() {
		return seaCondition;
	}

	public void setSeaCondition(String seaCondition) {
		this.seaCondition = seaCondition;
	}

	public String getDay() {
		return day;
	}

	public void setDay(String day) {
		this.day = day;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getPeriodApproved() {
		return periodApproved;
	}

	public void setPeriodApproved(String periodApproved) {
		this.periodApproved = periodApproved;
	}

	public Double getNominalTuesApproved() {
		return nominalTuesApproved;
	}

	public void setNominalTuesApproved(Double nominalTuesApproved) {
		this.nominalTuesApproved = nominalTuesApproved;
	}

	public Double getEffectiveTuesApproved() {
		return effectiveTuesApproved;
	}

	public void setEffectiveTuesApproved(Double effectiveTuesApproved) {
		this.effectiveTuesApproved = effectiveTuesApproved;
	}

	public String getHireRateApproved() {
		return hireRateApproved;
	}

	public void setHireRateApproved(String hireRateApproved) {
		this.hireRateApproved = hireRateApproved;
	}

	public String getDeliveryPortApproved() {
		return deliveryPortApproved;
	}

	public void setDeliveryPortApproved(String deliveryPortApproved) {
		this.deliveryPortApproved = deliveryPortApproved;
	}

	public String getReDeliveryPortApproved() {
		return reDeliveryPortApproved;
	}

	public void setReDeliveryPortApproved(String reDeliveryPortApproved) {
		this.reDeliveryPortApproved = reDeliveryPortApproved;
	}

	public String getRemarksApproved() {
		return remarksApproved;
	}

	public void setRemarksApproved(String remarksApproved) {
		this.remarksApproved = remarksApproved;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public Double getNominalTues() {
		return nominalTues;
	}

	public void setNominalTues(Double nominalTues) {
		this.nominalTues = nominalTues;
	}

	public String getLayCan() {
		return layCan;
	}

	public void setLayCan(String layCan) {
		this.layCan = layCan;
	}

	public String getHireRateExpectation() {
		return hireRateExpectation;
	}

	public void setHireRateExpectation(String hireRateExpectation) {
		this.hireRateExpectation = hireRateExpectation;
	}

	public String getPortRotation() {
		return portRotation;
	}

	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}

	public String getDeliveryPort() {
		return deliveryPort;
	}

	public void setDeliveryPort(String deliveryPort) {
		this.deliveryPort = deliveryPort;
	}

	public String getReDeliveryPort() {
		return reDeliveryPort;
	}

	public void setReDeliveryPort(String reDeliveryPort) {
		this.reDeliveryPort = reDeliveryPort;
	}

	public Double getEffectiveTues() {
		return effectiveTues;
	}

	public void setEffectiveTues(Double effectiveTues) {
		this.effectiveTues = effectiveTues;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}

	public String getLayCanApproved() {
		return layCanApproved;
	}

	public void setLayCanApproved(String layCanApproved) {
		this.layCanApproved = layCanApproved;
	}

}

