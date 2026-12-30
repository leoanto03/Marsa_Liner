package com.feedertech.salesmktg.dfProformaInvoice;

import java.util.List;

public class DFProformaInvoiceDetailBean {
	
	private String voyageCode;
	private String sectorCode;
	private String vesselCode;
	private String portCode;
	private String portSequence;
	private String vesselName;
	
	private String accountHead;
	private String subAccountCode;
	private String narration;
	private String TcAmount;
	private String BcAmount;
	private String TotalTCamount;
	private String TotalBCamount;
	private String sector; 
	
	private String pol;
	private String pod;
	private String vattype;
	private String vattcamount;
	private String vatbcamount;
	
	
	private String accountHeadName;
	
	private String currencyName;	
	private String location;
	
	List<DFProformaInvoiceDetailBean> lGIDetList;
	
	public List<DFProformaInvoiceDetailBean> getlGIDetList() {
		return lGIDetList;
	}
	public void setlGIDetList(List<DFProformaInvoiceDetailBean> lGIDetList) {
		this.lGIDetList = lGIDetList;
	}
	public String getVoyageCode() {
		return voyageCode;
	}
	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}
	public String getSectorCode() {
		return sectorCode;
	}
	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	public String getPortCode() {
		return portCode;
	}
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	public String getPortSequence() {
		return portSequence;
	}
	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}
	public String getAccountHead() {
		return accountHead;
	}
	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
	}
	public String getSubAccountCode() {
		return subAccountCode;
	}
	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public String getTcAmount() {
		return TcAmount;
	}
	public void setTcAmount(String tcAmount) {
		TcAmount = tcAmount;
	}
	public String getBcAmount() {
		return BcAmount;
	}
	public void setBcAmount(String bcAmount) {
		BcAmount = bcAmount;
	}
	public String getTotalTCamount() {
		return TotalTCamount;
	}
	public void setTotalTCamount(String totalTCamount) {
		TotalTCamount = totalTCamount;
	}
	public String getTotalBCamount() {
		return TotalBCamount;
	}
	public void setTotalBCamount(String totalBCamount) {
		TotalBCamount = totalBCamount;
	}
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	public String getCurrencyName() {
		return currencyName;
	}
	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getAccountHeadName() {
		return accountHeadName;
	}
	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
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
	public String getVattype() {
		return vattype;
	}
	public void setVattype(String vattype) {
		this.vattype = vattype;
	}
	public String getVattcamount() {
		return vattcamount;
	}
	public void setVattcamount(String vattcamount) {
		this.vattcamount = vattcamount;
	}
	public String getVatbcamount() {
		return vatbcamount;
	}
	public void setVatbcamount(String vatbcamount) {
		this.vatbcamount = vatbcamount;
	}


}
