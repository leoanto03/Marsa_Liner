package com.feedertech.operations.vesselapproval;

import java.io.Serializable;


public class VACharterHireDTlBeanDto implements Serializable {

	public String blRelated;
	public String invoiceDate;
	public String subject ;
	public String CurrencyCode;
	public String ExchangeRate;
	public String PartyInvNo;
	public String VesselName;
	public String VesselCode;
	public Double TotalBCamount;
	public Double TotalTCamount;
	public String CompanyCode;
	public String charter_from_period  ; 
	public String charter_to_period;
	public Double charter_amount  ;
	
	public Double  communication; 
	public Double  entertainment  ;
	public Double   lashing ; 
	public Double  victualing ;
	public Double   other;
	public Double   offhire_bunker ;
	public Double   add_comm  ;
	public String  InvoiceNo ;
	public String  CustomerName ;
	public String  AccountHeadHdr ;
	public String  SubGrouphdr ;
	public String  AccountHeadDtl ;
	public String  SubGroupdtl;
	public String  ServiceName;
	public String   Unit20;
	public String   Voyage;
	public String   Unit40;
	public String   MloName;
	public String   Pod; 
	public String  Bl ; 
	public String  Pol;
	public Double  on_hire_fo_price; 
	public Double  on_hire_go_price  ;
	private Integer slNo;
	private Integer charterHireStmtCode;
	private String charterHireCode;
	
	
	public String getBlRelated() {
		return blRelated;
	}
	public void setBlRelated(String blRelated) {
		this.blRelated = blRelated;
	}
	public String getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getCurrencyCode() {
		return CurrencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		CurrencyCode = currencyCode;
	}
	public String getExchangeRate() {
		return ExchangeRate;
	}
	public void setExchangeRate(String exchangeRate) {
		ExchangeRate = exchangeRate;
	}
	public String getPartyInvNo() {
		return PartyInvNo;
	}
	public void setPartyInvNo(String partyInvNo) {
		PartyInvNo = partyInvNo;
	}
	public String getVesselName() {
		return VesselName;
	}
	public void setVesselName(String vesselName) {
		VesselName = vesselName;
	}
	public String getVesselCode() {
		return VesselCode;
	}
	public void setVesselCode(String vesselCode) {
		VesselCode = vesselCode;
	}
	public Double getTotalBCamount() {
		return TotalBCamount;
	}
	public void setTotalBCamount(Double totalBCamount) {
		TotalBCamount = totalBCamount;
	}
	public Double getTotalTCamount() {
		return TotalTCamount;
	}
	public void setTotalTCamount(Double totalTCamount) {
		TotalTCamount = totalTCamount;
	}
	public String getCompanyCode() {
		return CompanyCode;
	}
	public void setCompanyCode(String companyCode) {
		CompanyCode = companyCode;
	}
	public String getCharter_from_period() {
		return charter_from_period;
	}
	public void setCharter_from_period(String charter_from_period) {
		this.charter_from_period = charter_from_period;
	}
	public String getCharter_to_period() {
		return charter_to_period;
	}
	public void setCharter_to_period(String charter_to_period) {
		this.charter_to_period = charter_to_period;
	}
	public Double getCharter_amount() {
		return charter_amount;
	}
	public void setCharter_amount(Double charter_amount) {
		this.charter_amount = charter_amount;
	}
	public Double getCommunication() {
		return communication;
	}
	public void setCommunication(Double communication) {
		this.communication = communication;
	}
	public Double getEntertainment() {
		return entertainment;
	}
	public void setEntertainment(Double entertainment) {
		this.entertainment = entertainment;
	}
	public Double getLashing() {
		return lashing;
	}
	public void setLashing(Double lashing) {
		this.lashing = lashing;
	}
	public Double getVictualing() {
		return victualing;
	}
	public void setVictualing(Double victualing) {
		this.victualing = victualing;
	}
	public Double getOther() {
		return other;
	}
	public void setOther(Double other) {
		this.other = other;
	}
	public Double getOffhire_bunker() {
		return offhire_bunker;
	}
	public void setOffhire_bunker(Double offhire_bunker) {
		this.offhire_bunker = offhire_bunker;
	}
	public Double getAdd_comm() {
		return add_comm;
	}
	public void setAdd_comm(Double add_comm) {
		this.add_comm = add_comm;
	}
	public String getInvoiceNo() {
		return InvoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		InvoiceNo = invoiceNo;
	}
	public String getCustomerName() {
		return CustomerName;
	}
	public void setCustomerName(String customerName) {
		CustomerName = customerName;
	}
	public String getAccountHeadHdr() {
		return AccountHeadHdr;
	}
	public void setAccountHeadHdr(String accountHeadHdr) {
		AccountHeadHdr = accountHeadHdr;
	}
	public String getSubGrouphdr() {
		return SubGrouphdr;
	}
	public void setSubGrouphdr(String subGrouphdr) {
		SubGrouphdr = subGrouphdr;
	}
	public String getAccountHeadDtl() {
		return AccountHeadDtl;
	}
	public void setAccountHeadDtl(String accountHeadDtl) {
		AccountHeadDtl = accountHeadDtl;
	}
	public String getSubGroupdtl() {
		return SubGroupdtl;
	}
	public void setSubGroupdtl(String subGroupdtl) {
		SubGroupdtl = subGroupdtl;
	}
	public String getServiceName() {
		return ServiceName;
	}
	public void setServiceName(String serviceName) {
		ServiceName = serviceName;
	}
	public String getUnit20() {
		return Unit20;
	}
	public void setUnit20(String unit20) {
		Unit20 = unit20;
	}
	public String getVoyage() {
		return Voyage;
	}
	public void setVoyage(String voyage) {
		Voyage = voyage;
	}
	public String getUnit40() {
		return Unit40;
	}
	public void setUnit40(String unit40) {
		Unit40 = unit40;
	}
	public String getMloName() {
		return MloName;
	}
	public void setMloName(String mloName) {
		MloName = mloName;
	}
	public String getPod() {
		return Pod;
	}
	public void setPod(String pod) {
		Pod = pod;
	}
	public String getBl() {
		return Bl;
	}
	public void setBl(String bl) {
		Bl = bl;
	}
	public String getPol() {
		return Pol;
	}
	public void setPol(String pol) {
		Pol = pol;
	}
	public Double getOn_hire_fo_price() {
		return on_hire_fo_price;
	}
	public void setOn_hire_fo_price(Double on_hire_fo_price) {
		this.on_hire_fo_price = on_hire_fo_price;
	}
	public Double getOn_hire_go_price() {
		return on_hire_go_price;
	}
	public void setOn_hire_go_price(Double on_hire_go_price) {
		this.on_hire_go_price = on_hire_go_price;
	}
	public Integer getSlNo() {
		return slNo;
	}
	public void setSlNo(Integer slNo) {
		this.slNo = slNo;
	}
	public Integer getCharterHireStmtCode() {
		return charterHireStmtCode;
	}
	public void setCharterHireStmtCode(Integer charterHireStmtCode) {
		this.charterHireStmtCode = charterHireStmtCode;
	}
	public String getCharterHireCode() {
		return charterHireCode;
	}
	public void setCharterHireCode(String charterHireCode) {
		this.charterHireCode = charterHireCode;
	}

	
	
	
}
