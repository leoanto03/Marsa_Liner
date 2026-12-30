package com.feedertech.finance.tax.einvoice;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

/** One document: the grid row, plus the template rows it exports to. */
public class EInvoiceDocBean {

	private String docSource;

	private String erpNo;

	private String docNo;

	private String docDate;

	private String typeCode;

	private String customerName;

	private String partyName;

	private String currency;

	private BigDecimal netAmount;

	private BigDecimal vatAmount;

	private BigDecimal totalAmount;

	private Set<String> missing = new LinkedHashSet<>();

	private Set<String> checks = new LinkedHashSet<>();

	private List<Map<String, Object>> templateRows = new ArrayList<>();

	public String getDocSource() {
		return docSource;
	}

	public void setDocSource(String docSource) {
		this.docSource = docSource;
	}

	public String getErpNo() {
		return erpNo;
	}

	public void setErpNo(String erpNo) {
		this.erpNo = erpNo;
	}

	public String getDocNo() {
		return docNo;
	}

	public void setDocNo(String docNo) {
		this.docNo = docNo;
	}

	public String getDocDate() {
		return docDate;
	}

	public void setDocDate(String docDate) {
		this.docDate = docDate;
	}

	public String getTypeCode() {
		return typeCode;
	}

	public void setTypeCode(String typeCode) {
		this.typeCode = typeCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getPartyName() {
		return partyName;
	}

	public void setPartyName(String partyName) {
		this.partyName = partyName;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public BigDecimal getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(BigDecimal netAmount) {
		this.netAmount = netAmount;
	}

	public BigDecimal getVatAmount() {
		return vatAmount;
	}

	public void setVatAmount(BigDecimal vatAmount) {
		this.vatAmount = vatAmount;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Set<String> getMissing() {
		return missing;
	}

	public void setMissing(Set<String> missing) {
		this.missing = missing;
	}

	public Set<String> getChecks() {
		return checks;
	}

	public void setChecks(Set<String> checks) {
		this.checks = checks;
	}

	@JsonIgnore
	public List<Map<String, Object>> getTemplateRows() {
		return templateRows;
	}

	public void setTemplateRows(List<Map<String, Object>> templateRows) {
		this.templateRows = templateRows;
	}
}
