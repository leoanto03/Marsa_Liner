package com.feedertech.salesmktg.swapdeclaration;

import java.util.ArrayList;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Swap declaration", formCode = "F0227")

public class SwapDeclarationBean {
	private String validFrom;
	private String validTo;
	private String swapNo;
	private String vessel;
	private String createDate;
	private String id;
	private String text;
	private String swapOption;
	private String swapdtlId;
	private String legselect;
	private String pol;
	private String pod;
	private String ssfVoyage;
	private String swapVoyage;
	private String slot;
	private String swapvol;
	private String swapWT;
	private ArrayList charges;
	private ArrayList handson;
	private ArrayList chargesDetails;
	private String slotshortname;
	private String excessRate;
	private String rf;
	private String dg;
	private String week;
	private String shipment;
	private String sector;
	private String swapSector;

	@AuditLoggable(fieldName = "from_date", displayName = "Valid From")

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	@AuditLoggable(fieldName = "to_date", displayName = "Valid To")

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	@AuditLoggable(fieldName = "swap_code", displayName = "Swap No")

	public String getSwapNo() {
		return swapNo;
	}

	public void setSwapNo(String swapNo) {
		this.swapNo = swapNo;
	}

	@AuditLoggable(fieldName = "vessel_code", displayName = "Vessel")

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getCreateDate() {
		return createDate;
	}

	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}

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

	@AuditLoggable(fieldName = "swap_option", displayName = "Swap Options")

	public String getSwapOption() {
		return swapOption;
	}

	public void setSwapOption(String swapOption) {
		this.swapOption = swapOption;
	}

	public ArrayList getCharges() {
		return charges;
	}

	public void setCharges(ArrayList charges) {
		this.charges = charges;
	}

	public String getSwapdtlId() {
		return swapdtlId;
	}

	public void setSwapdtlId(String swapdtlId) {
		this.swapdtlId = swapdtlId;
	}

	@AuditLoggable(fieldName = "leg", displayName = "Leg Selection")

	public String getLegselect() {
		return legselect;
	}

	public void setLegselect(String legselect) {
		this.legselect = legselect;
	}

	@AuditLoggable(fieldName = "pol", displayName = "POL")

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	@AuditLoggable(fieldName = "pod", displayName = "POD")

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	@AuditLoggable(fieldName = "ssf_voyage", displayName = "SSF Voyage")

	public String getSsfVoyage() {
		return ssfVoyage;
	}

	public void setSsfVoyage(String ssfVoyage) {
		this.ssfVoyage = ssfVoyage;
	}

	@AuditLoggable(fieldName = "swap_voyage", displayName = "Swap Voyage")

	public String getSwapVoyage() {
		return swapVoyage;
	}

	public void setSwapVoyage(String swapVoyage) {
		this.swapVoyage = swapVoyage;
	}

	@AuditLoggable(fieldName = "slot_code", displayName = "Slot")

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	@AuditLoggable(fieldName = "swap_vol", displayName = "Swap Vol")

	public String getSwapvol() {
		return swapvol;
	}

	public void setSwapvol(String swapvol) {
		this.swapvol = swapvol;
	}

	@AuditLoggable(fieldName = "swap_wt", displayName = "Swap WT")

	public String getSwapWT() {
		return swapWT;
	}

	public void setSwapWT(String swapWT) {
		this.swapWT = swapWT;
	}

	public ArrayList getHandson() {
		return handson;
	}

	public void setHandson(ArrayList handson) {
		this.handson = handson;
	}

	public ArrayList getChargesDetails() {
		return chargesDetails;
	}

	public void setChargesDetails(ArrayList chargesDetails) {
		this.chargesDetails = chargesDetails;
	}
	@AuditLoggable(fieldName = "slotshortname", displayName = "slotshortname")

	public String getSlotshortname() {
		return slotshortname;
	}

	public void setSlotshortname(String slotshortname) {
		this.slotshortname = slotshortname;
	}
	@AuditLoggable(fieldName = "excessRate", displayName = "excessRate")
	public String getExcessRate() {
		return excessRate;
	}

	public void setExcessRate(String excessRate) {
		this.excessRate = excessRate;
	}

	public String getRf() {
		return rf;
	}

	public void setRf(String rf) {
		this.rf = rf;
	}

	public String getDg() {
		return dg;
	}

	public void setDg(String dg) {
		this.dg = dg;
	}
	@AuditLoggable(fieldName = "Week", displayName = "Week")

	public String getWeek() {
		return week;
	}

	public void setWeek(String week) {
		this.week = week;
	}

	public String getShipment() {
		return shipment;
	}

	public void setShipment(String shipment) {
		this.shipment = shipment;
	}
	
	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getSwapSector() {
		return swapSector;
	}

	public void setSwapSector(String swapSector) {
		this.swapSector = swapSector;
	}
	
	private String gfsVol;

	public String getGfsVol() {
		return gfsVol;
	}

	public void setGfsVol(String gfsVol) {
		this.gfsVol = gfsVol;
	}
	
	private ArrayList handsonnew;

	public ArrayList getHandsonnew() {
		return handsonnew;
	}

	public void setHandsonnew(ArrayList handsonnew) {
		this.handsonnew = handsonnew;
	}
	
	private ArrayList chargesDetailsNew;

	public ArrayList getChargesDetailsNew() {
		return chargesDetailsNew;
	}

	public void setChargesDetailsNew(ArrayList chargesDetailsNew) {
		this.chargesDetailsNew = chargesDetailsNew;
	}

}
