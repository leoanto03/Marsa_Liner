package com.feedertech.salesmktg.pricing.sfsrate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * One CRR port-pair line submitted for the SFS floor check. {@link #handson}
 * holds the rates the user entered, in the same shape the CRR grid uses.
 */
public class SfsRateCheckLineBean {

	private int rowNo;
	private String pol;
	private String pod;
	/** sector_master.sector_code of the CRR line; blank matches catch-all sheets. */
	private String sector;
	private String validFrom;
	private String validTill;
	private List<Map<String, Object>> handson = new ArrayList<>();

	public int getRowNo() {
		return rowNo;
	}

	public void setRowNo(int rowNo) {
		this.rowNo = rowNo;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getValidTill() {
		return validTill;
	}

	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}

	public List<Map<String, Object>> getHandson() {
		return handson;
	}

	public void setHandson(List<Map<String, Object>> handson) {
		this.handson = handson;
	}
}
