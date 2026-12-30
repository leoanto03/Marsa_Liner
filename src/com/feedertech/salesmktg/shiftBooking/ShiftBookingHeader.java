package com.feedertech.salesmktg.shiftBooking;

import java.util.List;

public class ShiftBookingHeader {
	private String sectorCode;
	private String sectorName;
	private String vesselCode;
	private String vesselName;
	private String voyageId;
	private String pol;
	private String pod;
	private String fpod;
	private String exvoyage;
	private String slot;
	private String customer;

	private String sectorCodeTo;
	private String sectorNameTo;
	private String vesselCodeTo;
	private String vesselNameTo;
	private String voyageIdTo;
	private String polTo;
	private String podTo;
	private String fpodTo;
	private String slotTo;
	private String customerTo;
	private String bookingDetailID;
	private String proformaInvoiceNo;
	private String cbReceiptNo;
	
	List<ShiftBookingDetail> shiftBookingDetails;

	
	public String getProformaInvoiceNo() {
		return proformaInvoiceNo;
	}

	public void setProformaInvoiceNo(String proformaInvoiceNo) {
		this.proformaInvoiceNo = proformaInvoiceNo;
	}

	public String getCbReceiptNo() {
		return cbReceiptNo;
	}

	public void setCbReceiptNo(String cbReceiptNo) {
		this.cbReceiptNo = cbReceiptNo;
	}

	public String getBookingDetailID() {
		return bookingDetailID;
	}

	public void setBookingDetailID(String bookingDetailID) {
		this.bookingDetailID = bookingDetailID;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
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

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getSectorCodeTo() {
		return sectorCodeTo;
	}

	public void setSectorCodeTo(String sectorCodeTo) {
		this.sectorCodeTo = sectorCodeTo;
	}

	public String getSectorNameTo() {
		return sectorNameTo;
	}

	public void setSectorNameTo(String sectorNameTo) {
		this.sectorNameTo = sectorNameTo;
	}

	public String getVesselCodeTo() {
		return vesselCodeTo;
	}

	public void setVesselCodeTo(String vesselCodeTo) {
		this.vesselCodeTo = vesselCodeTo;
	}

	public String getVesselNameTo() {
		return vesselNameTo;
	}

	public void setVesselNameTo(String vesselNameTo) {
		this.vesselNameTo = vesselNameTo;
	}

	public String getVoyageIdTo() {
		return voyageIdTo;
	}

	public void setVoyageIdTo(String voyageIdTo) {
		this.voyageIdTo = voyageIdTo;
	}

	public String getPolTo() {
		return polTo;
	}

	public void setPolTo(String polTo) {
		this.polTo = polTo;
	}

	public String getPodTo() {
		return podTo;
	}

	public void setPodTo(String podTo) {
		this.podTo = podTo;
	}

	public String getFpodTo() {
		return fpodTo;
	}

	public void setFpodTo(String fpodTo) {
		this.fpodTo = fpodTo;
	}

	public String getSlotTo() {
		return slotTo;
	}

	public void setSlotTo(String slotTo) {
		this.slotTo = slotTo;
	}

	public String getCustomerTo() {
		return customerTo;
	}

	public void setCustomerTo(String customerTo) {
		this.customerTo = customerTo;
	}

	public List<ShiftBookingDetail> getShiftBookingDetails() {
		return shiftBookingDetails;
	}

	public void setShiftBookingDetails(List<ShiftBookingDetail> shiftBookingDetails) {
		this.shiftBookingDetails = shiftBookingDetails;
	}

	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	

}
