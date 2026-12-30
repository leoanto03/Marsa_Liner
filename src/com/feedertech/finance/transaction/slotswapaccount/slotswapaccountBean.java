package com.feedertech.finance.transaction.slotswapaccount;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "slot_swap_accounting", formCode = "F3552")
public class slotswapaccountBean {
	
	private int rowId;
	private String swapaName;
	private String swapaoperatorName;
	private String swapbName;
	private String swapboperatorName;
	private String avessel;
	private String avoyage;
	private String aswapwe;
	private String astexus;
	private String anationalapp;
	private String bvessel;
	private String bvoyage;
	private String bswapbwe;
	private String bstexusb;
	private String bnationalapp;
	private String inbvessel;
	private String inbvoyage;
	private String inbswapwe;
	private String inbstexus;
	private String inbnationalapp;
	private String weekselect;
	private String serviceATotal;
	private String serviceBTotal;
	private String vesseloptr;
	
	private List<slotswapaccountdetail> slotswapaccountList;
	
	
	
	
	public String getServiceATotal() {
		return serviceATotal;
	}
	public void setServiceATotal(String serviceATotal) {
		this.serviceATotal = serviceATotal;
	}
	public String getServiceBTotal() {
		return serviceBTotal;
	}
	public void setServiceBTotal(String serviceBTotal) {
		this.serviceBTotal = serviceBTotal;
	}
	public String getWeekselect() {
		return weekselect;
	}
	public void setWeekselect(String weekselect) {
		this.weekselect = weekselect;
	}
	private String serialCode;
	private int mainServiceId;
	private String mainserviceName;	
	private String mainvoyagePairing;
	private int swapServiceId;
	private String swapServiceName;
	private String swapVoyageName;
	private String swapAmount;
	private String dateTranscation;
	private String vesselName;
	private int statusId;
	private String statusName;
	private String id;
	private String text;
	private String slotswapaccountNo;
	private double creditAmount;
	private double debitAmount;
	
	
		
	
	
	public List<slotswapaccountdetail> getSlotswapaccountList() {
		return slotswapaccountList;
	}
	public void setSlotswapaccountList(List<slotswapaccountdetail> slotswapaccountList) {
		this.slotswapaccountList = slotswapaccountList;
	}
	
	@AuditLoggable(fieldName = "swap_a_sevice", displayName = "swapaName")
	public String getSwapaName() {
		return swapaName;
	}
	public void setSwapaName(String swapaName) {
		this.swapaName = swapaName;
	}
	
	@AuditLoggable(fieldName = "swap_a_operato", displayName = "swapaoperatorName")
	public String getSwapaoperatorName() {
		return swapaoperatorName;
	}
	public void setSwapaoperatorName(String swapaoperatorName) {
		this.swapaoperatorName = swapaoperatorName;
	}
	
	@AuditLoggable(fieldName = "swap_b_sevice", displayName = "swapbName")
	public String getSwapbName() {
		return swapbName;
	}
	public void setSwapbName(String swapbName) {
		this.swapbName = swapbName;
	}
	
	@AuditLoggable(fieldName = "swap_b_operator", displayName = "swapboperatorName")
	public String getSwapboperatorName() {
		return swapboperatorName;
	}
	public void setSwapboperatorName(String swapboperatorName) {
		this.swapboperatorName = swapboperatorName;
	}
	
	@AuditLoggable(fieldName = "sevice_a_vessel", displayName = "avessel")
	public String getAvessel() {
		return avessel;
	}
	public void setAvessel(String avessel) {
		this.avessel = avessel;
	}
	
	@AuditLoggable(fieldName = "sevice_a_voyage", displayName = "avoyage")
	public String getAvoyage() {
		return avoyage;
	}
	public void setAvoyage(String avoyage) {
		this.avoyage = avoyage;
	}
	
	@AuditLoggable(fieldName = "sevice_a_wore", displayName = "aswapwe")
	public String getAswapwe() {
		return aswapwe;
	}
	public void setAswapwe(String aswapwe) {
		this.aswapwe = aswapwe;
	}
	
	@AuditLoggable(fieldName = "sevice_a_reus", displayName = "astexus")
	public String getAstexus() {
		return astexus;
	}
	public void setAstexus(String astexus) {
		this.astexus = astexus;
	}
	
	@AuditLoggable(fieldName = "sevice_a_nationapp", displayName = "anationalapp")
	public String getAnationalapp() {
		return anationalapp;
	}
	public void setAnationalapp(String anationalapp) {
		this.anationalapp = anationalapp;
	}
	public String getBvessel() {
		return bvessel;
	}
	public void setBvessel(String bvessel) {
		this.bvessel = bvessel;
	}
	public String getBvoyage() {
		return bvoyage;
	}
	public void setBvoyage(String bvoyage) {
		this.bvoyage = bvoyage;
	}
	public String getBswapbwe() {
		return bswapbwe;
	}
	public void setBswapbwe(String bswapbwe) {
		this.bswapbwe = bswapbwe;
	}
	public String getBstexusb() {
		return bstexusb;
	}
	public void setBstexusb(String bstexusb) {
		this.bstexusb = bstexusb;
	}
	public String getBnationalapp() {
		return bnationalapp;
	}
	public void setBnationalapp(String bnationalapp) {
		this.bnationalapp = bnationalapp;
	}
	public String getInbvessel() {
		return inbvessel;
	}
	public void setInbvessel(String inbvessel) {
		this.inbvessel = inbvessel;
	}
	public String getInbvoyage() {
		return inbvoyage;
	}
	public void setInbvoyage(String inbvoyage) {
		this.inbvoyage = inbvoyage;
	}
	public String getInbswapwe() {
		return inbswapwe;
	}
	public void setInbswapwe(String inbswapwe) {
		this.inbswapwe = inbswapwe;
	}
	public String getInbstexus() {
		return inbstexus;
	}
	public void setInbstexus(String inbstexus) {
		this.inbstexus = inbstexus;
	}
	public String getInbnationalapp() {
		return inbnationalapp;
	}
	public void setInbnationalapp(String inbnationalapp) {
		this.inbnationalapp = inbnationalapp;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	
	public double getCreditAmount() {
		return creditAmount;
	}
	public void setCreditAmount(double creditAmount) {
		this.creditAmount = creditAmount;
	}
	public double getDebitAmount() {
		return debitAmount;
	}
	public void setDebitAmount(double debitAmount) {
		this.debitAmount = debitAmount;
	}
	public String getSlotswapaccountNo() {
		return slotswapaccountNo;
	}
	public void setSlotswapaccountNo(String slotswapaccountNo) {
		this.slotswapaccountNo = slotswapaccountNo;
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
	public int getRowId() {
		return rowId;
	}
	public void setRowId(int rowId) {
		this.rowId = rowId;
	}
	public String getSerialCode() {
		return serialCode;
	}
	public void setSerialCode(String serialCode) {
		this.serialCode = serialCode;
	}
	public int getMainServiceId() {
		return mainServiceId;
	}
	public void setMainServiceId(int mainServiceId) {
		this.mainServiceId = mainServiceId;
	}
	
	
	public String getMainserviceName() {
		return mainserviceName;
	}
	public void setMainserviceName(String mainserviceName) {
		this.mainserviceName = mainserviceName;
	}
	public String getMainvoyagePairing() {
		return mainvoyagePairing;
	}
	
	public void setMainvoyagePairing(String mainvoyagePairing) {
		this.mainvoyagePairing = mainvoyagePairing;
	}
	public int getSwapServiceId() {
		return swapServiceId;
	}
	public void setSwapServiceId(int swapServiceId) {
		this.swapServiceId = swapServiceId;
	}
	public String getSwapServiceName() {
		return swapServiceName;
	}
	
	
	public void setSwapServiceName(String swapServiceName) {
		this.swapServiceName = swapServiceName;
	}
	public String getSwapVoyageName() {
		return swapVoyageName;
	}
	
	
	public void setSwapVoyageName(String swapVoyageName) {
		this.swapVoyageName = swapVoyageName;
	}
	public String getSwapAmount() {
		return swapAmount;
	}
	
	
	public void setSwapAmount(String swapAmount) {
		this.swapAmount = swapAmount;
	}
	public String getDateTranscation() {
		return dateTranscation;
	}
	
	
	public void setDateTranscation(String dateTranscation) {
		this.dateTranscation = dateTranscation;
	}
	public int getStatusId() {
		return statusId;
	}
	public void setStatusId(int statusId) {
		this.statusId = statusId;
	}
	
	
	public String getStatusName() {
		return statusName;
	}
	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}
	public String getVesseloptr() {
		return vesseloptr;
	}
	public void setVesseloptr(String vesseloptr) {
		this.vesseloptr = vesseloptr;
	}
	
	
}
