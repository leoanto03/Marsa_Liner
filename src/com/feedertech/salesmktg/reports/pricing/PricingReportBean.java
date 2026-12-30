package com.feedertech.salesmktg.reports.pricing;

import java.io.Serializable;

//@AuditLoggableType(tableName = "Quotation", formCode = "F0147")
public class PricingReportBean implements Serializable {

	private String id;
	private String text;
	private String filename;
	private String mloshtname;
	private String pol;
	private String pod;
	private String payerCode;
	private String validTo;
	private String validFrom;
	private String mlo;
	

	private String fromCust;
	private String validFrom1;
	private String validTo1;
	private String toCust;
	private String validFrom2;
	private String validTo2;
	private String shipmentterms;
	private String podiso;
	private String poliso;
	private String servicehub;
	private String voyage;
	private String dfpol;
	private String dfpod;
	private String customerid;
	private String  voyageno;
	private String  containerno;
	private String  sltsize;
	private String  custname;
	private Double  conweight;
	private String slotid;
//	private List<String> customerN;
	
	
	
	public String getSlotid() {
		return slotid;
	}

	public void setSlotid(String slotid) {
		this.slotid = slotid;
	}

	public Double getConweight() {
		return conweight;
	}

	public void setConweight(Double conweight) {
		this.conweight = conweight;
	}

	public String getCustname() {
		return custname;
	}

	public void setCustname(String custname) {
		this.custname = custname;
	}

	public String getVoyageno() {
		return voyageno;
	}

	public void setVoyageno(String voyageno) {
		this.voyageno = voyageno;
	}

	public String getContainerno() {
		return containerno;
	}

	public void setContainerno(String containerno) {
		this.containerno = containerno;
	}

	public String getSltsize() {
		return sltsize;
	}

	public void setSltsize(String sltsize) {
		this.sltsize = sltsize;
	}

	public String getCustomerid() {
		return customerid;
	}

	public void setCustomerid(String customerid) {
		this.customerid = customerid;
	}

	public String getDfpol() {
		return dfpol;
	}

	public void setDfpol(String dfpol) {
		this.dfpol = dfpol;
	}

	public String getDfpod() {
		return dfpod;
	}

	public void setDfpod(String dfpod) {
		this.dfpod = dfpod;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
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

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getMloshtname() {
		return mloshtname;
	}

	public void setMloshtname(String mloshtname) {
		this.mloshtname = mloshtname;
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

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getFromCust() {
		return fromCust;
	}

	public void setFromCust(String fromCust) {
		this.fromCust = fromCust;
	}

	public String getValidFrom1() {
		return validFrom1;
	}

	public void setValidFrom1(String validFrom1) {
		this.validFrom1 = validFrom1;
	}

	public String getValidTo1() {
		return validTo1;
	}

	public void setValidTo1(String validTo1) {
		this.validTo1 = validTo1;
	}

	public String getToCust() {
		return toCust;
	}

	public void setToCust(String toCust) {
		this.toCust = toCust;
	}

	public String getValidFrom2() {
		return validFrom2;
	}

	public void setValidFrom2(String validFrom2) {
		this.validFrom2 = validFrom2;
	}

	public String getValidTo2() {
		return validTo2;
	}

	public void setValidTo2(String validTo2) {
		this.validTo2 = validTo2;
	}

	public String getShipmentterms() {
		return shipmentterms;
	}

	public void setShipmentterms(String shipmentterms) {
		this.shipmentterms = shipmentterms;
	}

	public String getPodiso() {
		return podiso;
	}

	public void setPodiso(String podiso) {
		this.podiso = podiso;
	}

	public String getPoliso() {
		return poliso;
	}

	public void setPoliso(String poliso) {
		this.poliso = poliso;
	}

	public String getServicehub() {
		return servicehub;
	}

	public void setServicehub(String servicehub) {
		this.servicehub = servicehub;
	}

}
