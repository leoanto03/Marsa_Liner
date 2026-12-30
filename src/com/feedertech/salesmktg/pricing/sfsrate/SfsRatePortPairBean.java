package com.feedertech.salesmktg.pricing.sfsrate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

/**
 * A POL/POD leg of an SFS rate sheet with its own validity window.
 *
 * {@link #handson} carries the grid rows exactly as Handsontable wants them --
 * keys Type / M20 / M40 / M45 / D20 / D40 / D45 / nilvalues -- so the same
 * payload serves the SFS Rate screen and the read-only grid embedded in
 * Customer Rate Request.
 */
@AuditLoggableType(tableName = "sfs_port_pair", formCode = "F3895")
public class SfsRatePortPairBean {

	private long sppId;
	private String sfsNo;
	private String pol;
	private String pod;
	private String polName;
	private String podName;
	/** sector_master.sector_code. Blank means the floor applies on any sector. */
	private String sector;
	private String sectorName;
	private String validFrom;
	private String validTill;
	private String active;
	private String remarks;

	private List<Map<String, Object>> handson = new ArrayList<>();
	private List<SfsRateChargesBean> charges = new ArrayList<>();

	@AuditLoggable(fieldName = "SppId", displayName = "SppId")
	public long getSppId() {
		return sppId;
	}

	public void setSppId(long sppId) {
		this.sppId = sppId;
	}

	public String getSfsNo() {
		return sfsNo;
	}

	public void setSfsNo(String sfsNo) {
		this.sfsNo = sfsNo;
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

	public String getPolName() {
		return polName;
	}

	public void setPolName(String polName) {
		this.polName = polName;
	}

	public String getPodName() {
		return podName;
	}

	public void setPodName(String podName) {
		this.podName = podName;
	}

	@AuditLoggable(fieldName = "Sector", displayName = "Sector")
	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	@AuditLoggable(fieldName = "Valid From", displayName = "Valid From")
	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	@AuditLoggable(fieldName = "Valid Till", displayName = "Valid Till")
	public String getValidTill() {
		return validTill;
	}

	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	@AuditLoggable(fieldName = "Remarks", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public List<Map<String, Object>> getHandson() {
		return handson;
	}

	public void setHandson(List<Map<String, Object>> handson) {
		this.handson = handson;
	}

	public List<SfsRateChargesBean> getCharges() {
		return charges;
	}

	public void setCharges(List<SfsRateChargesBean> charges) {
		this.charges = charges;
	}
}
