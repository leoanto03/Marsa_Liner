package com.feedertech.salesmktg.averagerate;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "average_rate_master", formCode = "F0187")

public class AverageRateBean {

	private String pol;
	private String pod;
	private double m20;
	private double m40;
	private double d20;
	private double d40;
	private double r20;
	private double r40;
	private String validfromDate;
	private String validtillDate;
	private String avgratecode;
	private boolean isEdit;
	
	private String sector;
	private String polisocode;
	private String podisocode;
	private String validFrom;
	private String validTo;
	private Integer teus;
	
	private Double ofrev;
	private Double totalrev;
	private Double cn;
	private Double dn;
	private Double perteuof;
	private Double perteurev;
	private String filename;
	private String bound;

	
	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	@AuditLoggable(fieldName = "valid_from", displayName = "validFrom")

	public String getValidfromDate() {
		return validfromDate;
	}

	public void setValidfromDate(String validfromDate) {
		this.validfromDate = validfromDate;
	}

	@AuditLoggable(fieldName = "valid_till", displayName = "validTill")

	public String getValidtillDate() {
		return validtillDate;
	}

	public void setValidtillDate(String validtillDate) {
		this.validtillDate = validtillDate;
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

	@AuditLoggable(fieldName = "m20", displayName = "M20")

	public double getM20() {
		return m20;
	}

	public void setM20(double m20) {
		this.m20 = m20;
	}

	@AuditLoggable(fieldName = "m40", displayName = "M40")

	public double getM40() {
		return m40;
	}

	public void setM40(double m40) {
		this.m40 = m40;
	}

	@AuditLoggable(fieldName = "d20", displayName = "D20")

	public double getD20() {
		return d20;
	}

	public void setD20(double d20) {
		this.d20 = d20;
	}

	@AuditLoggable(fieldName = "d40", displayName = "D40")

	public double getD40() {
		return d40;
	}

	public void setD40(double d40) {
		this.d40 = d40;
	}

	@AuditLoggable(fieldName = "r20", displayName = "R20")

	public double getR20() {
		return r20;
	}

	public void setR20(double r20) {
		this.r20 = r20;
	}

	@AuditLoggable(fieldName = "r40", displayName = "R40")

	public double getR40() {
		return r40;
	}

	public void setR40(double r40) {
		this.r40 = r40;
	}

	@AuditLoggable(fieldName = "avg_code", displayName = "Average Code")

	public String getAvgratecode() {
		return avgratecode;
	}

	public void setAvgratecode(String avgratecode) {
		this.avgratecode = avgratecode;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getPolisocode() {
		return polisocode;
	}

	public void setPolisocode(String polisocode) {
		this.polisocode = polisocode;
	}

	public String getPodisocode() {
		return podisocode;
	}

	public void setPodisocode(String podisocode) {
		this.podisocode = podisocode;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	public Integer getTeus() {
		return teus;
	}

	public void setTeus(Integer teus) {
		this.teus = teus;
	}

	public Double getOfrev() {
		return ofrev;
	}

	public void setOfrev(Double ofrev) {
		this.ofrev = ofrev;
	}

	public Double getTotalrev() {
		return totalrev;
	}

	public void setTotalrev(Double totalrev) {
		this.totalrev = totalrev;
	}

	public Double getCn() {
		return cn;
	}

	public void setCn(Double cn) {
		this.cn = cn;
	}

	public Double getDn() {
		return dn;
	}

	public void setDn(Double dn) {
		this.dn = dn;
	}

	public Double getPerteuof() {
		return perteuof;
	}

	public void setPerteuof(Double perteuof) {
		this.perteuof = perteuof;
	}

	public Double getPerteurev() {
		return perteurev;
	}

	public void setPerteurev(Double perteurev) {
		this.perteurev = perteurev;
	}

	public String getBound() {
		return bound;
	}

	public void setBound(String bound) {
		this.bound = bound;
	}

	
	
}
