package com.feedertech.commercial.spca.vesselinformation;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;


@AuditLoggableType(tableName = "vessel_info_dtl", formCode = "F0216")
public class VesselInformationDtlBean {

	private String select;
	private int vesselInfoId;
	private String vesselCode;
	private String vesselName;
	private String consumptionType;
	private Double noOfReefer;
	private Double noOfReeferPercentage;
	private Double tcpSpeed;
	private Double meCons;
	private Double aux1Cons;
	private Double aux2Cons;
	private Double aux3Cons;
	private Double boiler;
	private Double fo;
	private Double mgo;
	

	@AuditLoggable(fieldName = "no_of_reefer", displayName = "No Of Refer")
	public Double getNoOfReefer() {
		return noOfReefer;
	}

	public void setNoOfReefer(Double noOfReefer) {
		this.noOfReefer = noOfReefer;
	}

	@AuditLoggable(fieldName = "reffer_above_fifty_percent", displayName = "No Of Refer Percentage")
	public Double getNoOfReeferPercentage() {
		return noOfReeferPercentage;
	}

	public void setNoOfReeferPercentage(Double noOfReeferPercentage) {
		this.noOfReeferPercentage = noOfReeferPercentage;
	}

	@AuditLoggable(fieldName = "tcp_speed", displayName = "Tcp Speed")
	public Double getTcpSpeed() {
		return tcpSpeed;
	}

	public void setTcpSpeed(Double tcpSpeed) {
		this.tcpSpeed = tcpSpeed;
	}

	@AuditLoggable(fieldName = "me_consumption", displayName = "meCons")
	public Double getMeCons() {
		return meCons;
	}

	public void setMeCons(Double meCons) {
		this.meCons = meCons;
	}

	@AuditLoggable(fieldName = "aux1_consumption", displayName = "auxICons")
	public Double getAux1Cons() {
		return aux1Cons;
	}

	public void setAux1Cons(Double aux1Cons) {
		this.aux1Cons = aux1Cons;
	}

	@AuditLoggable(fieldName = "aux2_consumption", displayName = "Aux2Cons")
	public Double getAux2Cons() {
		return aux2Cons;
	}

	public void setAux2Cons(Double aux2Cons) {
		this.aux2Cons = aux2Cons;
	}

	@AuditLoggable(fieldName = "aux3_consumption", displayName = "Aux3Cons")
	public Double getAux3Cons() {
		return aux3Cons;
	}

	public void setAux3Cons(Double aux3Cons) {
		this.aux3Cons = aux3Cons;
	}

	@AuditLoggable(fieldName = "boiler", displayName = "Boiler")
	public Double getBoiler() {
		return boiler;
	}

	public void setBoiler(Double boiler) {
		this.boiler = boiler;
	}

	@AuditLoggable(fieldName = "fo_per_day", displayName = "Fo")
	public Double getFo() {
		return fo;
	}

	public void setFo(Double fo) {
		this.fo = fo;
	}

	@AuditLoggable(fieldName = "mgo", displayName = "Mgo")
	public Double getMgo() {
		return mgo;
	}

	public void setMgo(Double mgo) {
		this.mgo = mgo;
	}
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

	@AuditLoggable(fieldName = "consumption_type", displayName = "ConsumptionType")
	public String getConsumptionType() {
		return consumptionType;
	}

	public void setConsumptionType(String consumptionType) {
		this.consumptionType = consumptionType;
	}

	public String getSelect() {
		return select;
	}

	public void setSelect(String select) {
		this.select = select;
	}

	@AuditLoggable(fieldName = "vessel_info_id", displayName = "Vessel Info Id")
	public int getVesselInfoId() {
		return vesselInfoId;
	}

	public void setVesselInfoId(int vesselInfoId) {
		this.vesselInfoId = vesselInfoId;
	}

	

}
