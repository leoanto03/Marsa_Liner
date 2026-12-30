/**
 *
 */
package com.feedertech.commercial.general.commercialInvoice;

import java.io.Serializable;

/**
 * @author paragon
 *
 */
public class CommercialInvoiceBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private String  ciNo; 
	private String  finYear;
	private String company;
	private String details;
	private String invoiceNo;
	private String amount;
	private String dateReceived;
	private String dateReceived1;
	private String section;
	private String vessel;
	private String remarks;
	
	
	public String getCiNo() {
		return ciNo;
	}
	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}
	public String getDateReceived() {
		return dateReceived;
	}
	public void setDateReceived(String dateReceived) {
		this.dateReceived = dateReceived;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getSection() {
		return section;
	}
	public void setSection(String section) {
		this.section = section;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getDetails() {
		return details;
	}
	public void setDetails(String details) {
		this.details = details;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getFinYear() {
		return finYear;
	}
	public void setFinYear(String finYear) {
		this.finYear = finYear;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getDateReceived1() {
		return dateReceived1;
	}
	public void setDateReceived1(String dateReceived1) {
		this.dateReceived1 = dateReceived1;
	}


}
