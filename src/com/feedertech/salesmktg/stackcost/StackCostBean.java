package com.feedertech.salesmktg.stackcost;

import java.math.BigDecimal;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@AuditLoggableType(tableName = "stack_cost", formCode = "F0375")

public class StackCostBean {

	private String fromDate;
	private String toDate;
	private String customer;
	private BigDecimal amount;
	private String stackCostId;
	private String createdDate;
	private String createdBy;
	private String modifiedDate;
	private String modifiedBy;
	private String id;
	private String text;
	private boolean isEdit;
	private String mlo;
	private double m20;
	private double d20;
	private double r20;
	private double oog40;
	private String validfrom;
	private double m40;
	private double d40;
	private double r40;
	private double ri20;
	private String validto;
	private double m45;
	private double d45;
	private double oog20;
	private double ri40;
	private double imco5140;
	private double imco5120;
	private double imco40;
	private double imco20;
	private String payer;
	private List<QuotationFileBean> files;
	private String activitytype;
	private String invoiceDt;
	private String deactive;
	private String emailId;
	
	
	

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getDeactive() {
		return deactive;
	}

	public void setDeactive(String deactive) {
		this.deactive = deactive;
	}

	public boolean getisEdit() {
		return isEdit;
	}

	public void setisEdit(boolean isEdit) {
		this.isEdit = isEdit;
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

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getStackCostId() {
		return stackCostId;
	}

	public void setStackCostId(String stackCostId) {
		this.stackCostId = stackCostId;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	@AuditLoggable(fieldName = "customer", displayName = "Customer")

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	@AuditLoggable(fieldName = "m20", displayName = "M20")

	public double getM20() {
		return m20;
	}

	public void setM20(double m20) {
		this.m20 = m20;
	}

	@AuditLoggable(fieldName = "d20", displayName = "D20")

	public double getD20() {
		return d20;
	}

	public void setD20(double d20) {
		this.d20 = d20;
	}

	@AuditLoggable(fieldName = "r20", displayName = "R20")

	public double getR20() {
		return r20;
	}

	public void setR20(double r20) {
		this.r20 = r20;
	}

	@AuditLoggable(fieldName = "oog40", displayName = "OOG40")

	public double getOog40() {
		return oog40;
	}

	public void setOog40(double oog40) {
		this.oog40 = oog40;
	}

	@AuditLoggable(fieldName = "from_date", displayName = "Valid From")

	public String getValidfrom() {
		return validfrom;
	}

	public void setValidfrom(String validfrom) {
		this.validfrom = validfrom;
	}

	@AuditLoggable(fieldName = "m40", displayName = "M40")

	public double getM40() {
		return m40;
	}

	public void setM40(double m40) {
		this.m40 = m40;
	}

	@AuditLoggable(fieldName = "d40", displayName = "D40")

	public double getD40() {
		return d40;
	}

	public void setD40(double d40) {
		this.d40 = d40;
	}

	@AuditLoggable(fieldName = "r40", displayName = "R40")

	public double getR40() {
		return r40;
	}

	public void setR40(double r40) {
		this.r40 = r40;
	}

	@AuditLoggable(fieldName = "ri_20", displayName = "RI20")

	public double getRi20() {
		return ri20;
	}

	public void setRi20(double ri20) {
		this.ri20 = ri20;
	}

	@AuditLoggable(fieldName = "to_date", displayName = "Valid To")

	public String getValidto() {
		return validto;
	}

	public void setValidto(String validto) {
		this.validto = validto;
	}

	@AuditLoggable(fieldName = "m45", displayName = "M45")

	public double getM45() {
		return m45;
	}

	public void setM45(double m45) {
		this.m45 = m45;
	}

	@AuditLoggable(fieldName = "d45", displayName = "D45")

	public double getD45() {
		return d45;
	}

	public void setD45(double d45) {
		this.d45 = d45;
	}

	@AuditLoggable(fieldName = "oog20", displayName = "OOG20")

	public double getOog20() {
		return oog20;
	}

	public void setOog20(double oog20) {
		this.oog20 = oog20;
	}

	@AuditLoggable(fieldName = "ri40", displayName = "RI40")

	public double getRi40() {
		return ri40;
	}

	public void setRi40(double ri40) {
		this.ri40 = ri40;
	}

	@AuditLoggable(fieldName = "imco_51_40", displayName = "IMCO5.1 40")

	public double getImco5140() {
		return imco5140;
	}

	public void setImco5140(double imco5140) {
		this.imco5140 = imco5140;
	}

	@AuditLoggable(fieldName = "imco_51_20", displayName = "IMCO5.1 20")

	public double getImco5120() {
		return imco5120;
	}

	public void setImco5120(double imco5120) {
		this.imco5120 = imco5120;
	}

	@AuditLoggable(fieldName = "payer", displayName = "Payer")

	public String getPayer() {
		return payer;
	}

	public void setPayer(String payer) {
		this.payer = payer;
	}

	@AuditLoggable(fieldName = "imco_40", displayName = "IMCO40")

	public double getImco40() {
		return imco40;
	}

	public void setImco40(double imco40) {
		this.imco40 = imco40;
	}

	@AuditLoggable(fieldName = "imco_20", displayName = "IMCO20")

	public double getImco20() {
		return imco20;
	}

	public void setImco20(double imco20) {
		this.imco20 = imco20;
	}

	public List<QuotationFileBean> getFiles() {
		return files;
	}

	public void setFiles(List<QuotationFileBean> files) {
		this.files = files;
	}
	@AuditLoggable(fieldName = "ACTIVITY TYPE", displayName = "ACTIVITY TYPE")
	public String getActivitytype() {
		return activitytype;
	}

	public void setActivitytype(String activitytype) {
		this.activitytype = activitytype;
	}

	public String getInvoiceDt() {
		return invoiceDt;
	}

	public void setInvoiceDt(String invoiceDt) {
		this.invoiceDt = invoiceDt;
	}

}
