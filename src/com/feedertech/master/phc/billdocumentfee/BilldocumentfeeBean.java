package com.feedertech.master.phc.billdocumentfee;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "vessel_master", formCode = "F0049")

public class BilldocumentfeeBean {

	private String feeId;
	private String mloName;

	private boolean isEdit; // Button Change While Adding and Updating

	public boolean getisEdit() {
		return isEdit;
	}

	public void setisEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	private String location;
	private String locationname;
	private String mloId;
	private String id;
	private String text;

	private String billfees;
	private String documentfees;

	private double documentamount;
	private double billamount;

	private List billList;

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

	public String getMloId() {
		return mloId;
	}

	public void setMloId(String mloId) {
		this.mloId = mloId;
	}

	public String getLocationname() {
		return locationname;
	}

	public void setLocationname(String locationname) {
		this.locationname = locationname;
	}

	public String getFeeId() {
		return feeId;
	}

	public void setFeeId(String feeId) {
		this.feeId = feeId;
	}

	@AuditLoggable(fieldName = "payer_code", displayName = "payer")
	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	@AuditLoggable(fieldName = "location_id", displayName = "Location")
	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	@AuditLoggable(fieldName = "bill_fee", displayName = "Bill Fee")
	public String getBillfees() {
		return billfees;
	}

	public void setBillfees(String billfees) {
		this.billfees = billfees;
	}

	@AuditLoggable(fieldName = "dc_fee", displayName = "Document Fee")
	public String getDocumentfees() {
		return documentfees;
	}

	public void setDocumentfees(String documentfees) {
		this.documentfees = documentfees;
	}

	public void setBillList(List billList) {
		this.billList = billList;
	}

	public List getBillList() {
		return billList;
	}

	public boolean isEdit() {
		return isEdit;
	}

	@AuditLoggable(fieldName = "dc_amount", displayName = "Document Amount")
	public double getDocumentamount() {
		return documentamount;
	}

	@AuditLoggable(fieldName = "bill_amount", displayName = "Bill Amount")
	public double getBillamount() {
		return billamount;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public void setDocumentamount(double documentamount) {
		this.documentamount = documentamount;
	}

	public void setBillamount(double billamount) {
		this.billamount = billamount;
	}

}
