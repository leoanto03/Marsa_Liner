package com.feedertech.commercial.bunkerRateEnquiry;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.SelectivityBean;

@AuditLoggableType(tableName = "bunker_enquiry", formCode = "F0310")
public class BunkerEnquiry {

	public String quotationId;
	public String supplierName;
	public String bunkerQuotationNo;
	public String bunkerRequestNo;
	public String qdate;

	public String fueloil;

	public String gasoil;

	public String miscellaneous;

	public String remarks;



	public String vendorCode;

	public String vendorCurrCode;

	public String vendorExgRate;

	public String attachment;

	private String id;

	private String text;

	private String bunkerTypeName;
	private String bunkerTypeRate;

	private List<SelectivityBean> QuotationList = new ArrayList<SelectivityBean>();

	public String getAttachment() {
		return attachment;
	}

	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}

	
	public String getQuotationId() {
		return quotationId;
	}

	public void setQuotationId(String quotationId) {
		this.quotationId = quotationId;
	}

	
	@AuditLoggable(fieldName = "supplier_id", displayName = "Supplier Name")
	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	
	public String getBunkerQuotationNo() {
		return bunkerQuotationNo;
	}

	public void setBunkerQuotationNo(String bunkerQuotationNo) {
		this.bunkerQuotationNo = bunkerQuotationNo;
	}

	
	@AuditLoggable(fieldName = "request_no", displayName = "Bunker Request No")
	public String getBunkerRequestNo() {
		return bunkerRequestNo;
	}

	public void setBunkerRequestNo(String bunkerRequestNo) {
		this.bunkerRequestNo = bunkerRequestNo;
	}

	
	public String getFueloil() {
		return fueloil;
	}

	public void setFueloil(String fueloil) {
		this.fueloil = fueloil;
	}

	public String getGasoil() {
		return gasoil;
	}

	public void setGasoil(String gasoil) {
		this.gasoil = gasoil;
	}

	public String getMiscellaneous() {
		return miscellaneous;
	}

	public void setMiscellaneous(String miscellaneous) {
		this.miscellaneous = miscellaneous;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@AuditLoggable(fieldName = "BUNKER_ENQUIRY_ID", displayName = "Date")
	public String getQdate() {
		return qdate;
	}

	public void setQdate(String qdate) {
		this.qdate = qdate;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getVendorCurrCode() {
		return vendorCurrCode;
	}

	public void setVendorCurrCode(String vendorCurrCode) {
		this.vendorCurrCode = vendorCurrCode;
	}

	public String getVendorExgRate() {
		return vendorExgRate;
	}

	public void setVendorExgRate(String vendorExgRate) {
		this.vendorExgRate = vendorExgRate;
	}

	public String getId() {
		return id;
	}

	public String getText() {
		return text;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setText(String text) {
		this.text = text;
	}

	public List<SelectivityBean> getQuotationList() {
		return QuotationList;
	}

	public void setQuotationList(List<SelectivityBean> quotationList) {
		QuotationList = quotationList;
	}

	public String getBunkerTypeName() {
		return bunkerTypeName;
	}

	public String getBunkerTypeRate() {
		return bunkerTypeRate;
	}

	public void setBunkerTypeName(String bunkerTypeName) {
		this.bunkerTypeName = bunkerTypeName;
	}

	public void setBunkerTypeRate(String bunkerTypeRate) {
		this.bunkerTypeRate = bunkerTypeRate;
	}

}
