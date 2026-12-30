package com.feedertech.finance.controlscreen.tariff.agencytariffdetail;

public class AgencyTariffDetailBean {
	private String vessel;
	private String voyage;
	private String port;
	private String id;
	private String text;
	private String voyageCode;
	private String vesselCode;
	private String agencyTariffCode;
	private String portCode;
	private String portseq;
	private String amount;
	private Double serviceTax;
	private String jvCreatedDate;
	
	private String voyageclose;
	private boolean pendingWPRClosed;
	
	
	
	public String getJvCreatedDate() {
		return jvCreatedDate;
	}

	public void setJvCreatedDate(String jvCreatedDate) {
		this.jvCreatedDate = jvCreatedDate;
	}

	public String getAgencyTariffCode() {
		return agencyTariffCode;
	}

	public void setAgencyTariffCode(String agencyTariffCode) {
		this.agencyTariffCode = agencyTariffCode;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getPortseq() {
		return portseq;
	}

	public void setPortseq(String portseq) {
		this.portseq = portseq;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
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

	public Double getServiceTax() {
		return serviceTax;
	}

	public void setServiceTax(Double serviceTax) {
		this.serviceTax = serviceTax;
	}

	public String getVoyageclose() {
		return voyageclose;
	}

	public void setVoyageclose(String voyageclose) {
		this.voyageclose = voyageclose;
	}

	public boolean getPendingWPRClosed() {
		return pendingWPRClosed;
	}

	public void setPendingWPRClosed(boolean pendingWPRClosed) {
		this.pendingWPRClosed = pendingWPRClosed;
	}

 

 
}
