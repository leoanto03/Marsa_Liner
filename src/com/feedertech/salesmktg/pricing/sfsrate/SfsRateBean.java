package com.feedertech.salesmktg.pricing.sfsrate;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

/**
 * An SFS rate sheet: the agreed minimum (floor) rates filed for one customer.
 *
 * Doubles as the search/filter bean for the list page and as the request bean
 * for the Customer Rate Request lookup, which is why the port-pair fields are
 * repeated flat alongside {@link #portPairs}.
 */
@AuditLoggableType(tableName = "sfs_header", formCode = "F3895")
public class SfsRateBean {

	private String sfsNo;
	private String mloCode;
	private String mloShortName;
	private String mloName;
	private String sfsDate;
	private String active;

	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;

	private List<SfsRatePortPairBean> portPairs = new ArrayList<>();

	/* --- flat port-pair fields: list rows, search filters and CRR lookups --- */
	private Long sppId;
	private String pol;
	private String pod;
	private String polName;
	private String podName;
	private String sector;
	private String sectorName;
	private String validFrom;
	private String validTill;
	private String validOn;
	private String effectiveDate;

	private boolean success;
	private String message;

	@AuditLoggable(fieldName = "SFS No", displayName = "SFS No")
	public String getSfsNo() {
		return sfsNo;
	}

	public void setSfsNo(String sfsNo) {
		this.sfsNo = sfsNo;
	}

	@AuditLoggable(fieldName = "Customer", displayName = "Customer")
	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getSfsDate() {
		return sfsDate;
	}

	public void setSfsDate(String sfsDate) {
		this.sfsDate = sfsDate;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	@AuditLoggable(fieldName = "created_by", displayName = "created_by")
	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	@AuditLoggable(fieldName = "created_date", displayName = "created_date")
	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	@AuditLoggable(fieldName = "modified_by", displayName = "modified_by")
	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	@AuditLoggable(fieldName = "modified_date", displayName = "modified_date")
	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public List<SfsRatePortPairBean> getPortPairs() {
		return portPairs;
	}

	public void setPortPairs(List<SfsRatePortPairBean> portPairs) {
		this.portPairs = portPairs;
	}

	public Long getSppId() {
		return sppId;
	}

	public void setSppId(Long sppId) {
		this.sppId = sppId;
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

	public String getValidOn() {
		return validOn;
	}

	public void setValidOn(String validOn) {
		this.validOn = validOn;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
}
