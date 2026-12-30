package com.feedertech.salesmktg.vesselallocation;

import java.math.BigDecimal;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VESSEL_UTILIZATION", formCode = "F0142")
public class VesselAllocationBean {

	private String vesselCode;
	private String charterTermsVoyage;
	// private String vessel;
	// private String voyage;
	private String port;

	private String slotCode;
	private String slotName;
	private String teus;
	private String weight;
	private String rateteus;

	private String pol;
	private String pod;
	private String sectorName;
	private String portCode;

	private String rateweight;
	private String vesselUtilCode;

	private String select;
	private BigDecimal slNo;
	private List rowheader;

	private String id;
	private String text;

	public String getSelect() {
		return select;
	}

	public void setSelect(String select) {
		this.select = select;
	}

	public BigDecimal getSlNo() {
		return slNo;
	}

	public void setSlNo(BigDecimal slNo) {
		this.slNo = slNo;
	}

	public List getRowheader() {
		return rowheader;
	}

	public void setRowheader(List rowheader) {
		this.rowheader = rowheader;
	}

	private List<VesselAllocationBean> lvesselallocation;

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	@AuditLoggable(fieldName = "port", displayName = "POL")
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

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	@AuditLoggable(fieldName = "rate_per_tues", displayName = "Rate/Tues")
	public String getRateteus() {
		return rateteus;
	}

	public void setRateteus(String rateteus) {
		this.rateteus = rateteus;
	}

	@AuditLoggable(fieldName = "SLOT_ID", displayName = "SLOT")
	public String getSlotName() {
		return slotName;
	}

	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}

	public String getSlotCode() {
		return slotCode;
	}

	public void setSlotCode(String slotCode) {
		this.slotCode = slotCode;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getCharterTermsVoyage() {
		return charterTermsVoyage;
	}

	public void setCharterTermsVoyage(String charterTermsVoyage) {
		this.charterTermsVoyage = charterTermsVoyage;
	}

	@AuditLoggable(fieldName = "vessel_code", displayName = "Vessel")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "RATE_PER_WEIGHT", displayName = "Rate/Weight")
	public String getRateweight() {
		return rateweight;
	}

	public void setRateweight(String rateweight) {
		this.rateweight = rateweight;
	}

	public String getVesselUtilCode() {
		return vesselUtilCode;
	}

	public void setVesselUtilCode(String vesselUtilCode) {
		this.vesselUtilCode = vesselUtilCode;
	}

	public List<VesselAllocationBean> getLvesselallocation() {
		return lvesselallocation;
	}

	public void setLvesselallocation(List<VesselAllocationBean> lvesselallocation) {
		this.lvesselallocation = lvesselallocation;
	}

	@AuditLoggable(fieldName = "tues", displayName = "Tues")
	public String getTeus() {
		return teus;
	}

	public void setTeus(String teus) {
		this.teus = teus;
	}

	@AuditLoggable(fieldName = "weight", displayName = "weight")
	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

}
