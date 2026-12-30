package com.feedertech.salesmktg.bkgrequest;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "BOOKING_REQUEST_DETAIL", formCode = "F0140")
public class BookingRequest {

	private boolean defaultcheckBoxId;
	private int returnVal;
	private boolean quotation;
	private boolean bookingAvail;
	private int selected;
	private String size;
	private String mlo;
	private String slot;
	private String slotName;
	private String slotShortName;
	private String subslotShortName;
	private String subslotShortCode;
	private String mloshort;
	private String portCode;
	private int polSequence;
	private int podSequence;
	private String special;
	private String billingTerms;
	private int flexi20;
	private int flexi40;
	private int im51_20;
	private int im51_40;
	private int m20;
	private int m40;
	private int m45;
	private int d20;
	private int d40;
	private int d45;
	private int r20;
	private int r40;
	private int oog20;
	private int oog40;
	private int ri20;
	private int ri40;
	private int mh40;
	private int dh40;
	private int rh40;
	private int di20;
	private int di40;
	
	private int di45;
	
	private int mi20;
	private int mi40;
	
	private int odo20;
	private int odo40;
	private int oogi20;
	private int oogi40;
	
	private int totTues;
	private int moves;
	private double weight;
	private Integer oogsl;
	private String remarks;
	private String pol;
	private String pod;
	private String fpod;
	private String wo;
	private String stack;
	private String imCharge;
	private String invoiceToShort;
	private String invoiceTo;
	private String shipment;
	private int booking;
	private int capacity;
	private int available;
	private int discharged;
	private String transNo;
	private String bookingDetailId;
	private String transFlag;
	private String stackCode;
	private String stackDescription;
	private String approvedBy;
	private String flag;
	private String exVoyage;
	private String vesselName;
	private String voyage;
	private boolean isDelete;
	private int transhipmentFlag;
	private String draftVal;
	private String modeOfBooking;
	private String subSlot;
	private String id;
	private String text;
	private String bookSector;
	private String bokStatus;
	private String bokCreatedDate;
	private String bokVoyageStatus;
	private String bokTdrStatus;
	private String bokSchEndDate;
	private String proformaReciptNo;
	private String quotationNo;


	
	public String getProformaReciptNo() {
		return proformaReciptNo;
	}

	public void setProformaReciptNo(String proformaReciptNo) {
		this.proformaReciptNo = proformaReciptNo;
	}

	public String getBokStatus() {
		return bokStatus;
	}

	public void setBokStatus(String bokStatus) {
		this.bokStatus = bokStatus;
	}

	public String getBokCreatedDate() {
		return bokCreatedDate;
	}

	public void setBokCreatedDate(String bokCreatedDate) {
		this.bokCreatedDate = bokCreatedDate;
	}

	public String getBokVoyageStatus() {
		return bokVoyageStatus;
	}

	public void setBokVoyageStatus(String bokVoyageStatus) {
		this.bokVoyageStatus = bokVoyageStatus;
	}

	public String getBokTdrStatus() {
		return bokTdrStatus;
	}

	public void setBokTdrStatus(String bokTdrStatus) {
		this.bokTdrStatus = bokTdrStatus;
	}


	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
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

	public String getSubslotShortName() {
		return subslotShortName;
	}

	public void setSubslotShortName(String subslotShortName) {
		this.subslotShortName = subslotShortName;
	}

	@AuditLoggable(fieldName = "SUBSLOT", displayName = "SUB SLOT")
	public String getSubslotShortCode() {
		return subslotShortCode;
	}

	public void setSubslotShortCode(String subslotShortCode) {
		this.subslotShortCode = subslotShortCode;
	}

	public int getBooking() {
		return booking;
	}

	public void setBooking(int booking) {
		this.booking = booking;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public int getAvailable() {
		return available;
	}

	public void setAvailable(int available) {
		this.available = available;
	}

	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	@AuditLoggable(fieldName = "IMCHARGE", displayName = "IMCHARGE")
	public String getImCharge() {
		return imCharge;
	}

	public void setImCharge(String imCharge) {
		this.imCharge = imCharge;
	}

	@AuditLoggable(fieldName = "INVOICE_TO", displayName = "INVOICE TO")
	public String getInvoiceTo() {
		return invoiceTo;
	}

	public void setInvoiceTo(String invoiceTo) {
		this.invoiceTo = invoiceTo;
	}

	@AuditLoggable(fieldName = "SHIPPER", displayName = "SHIPPER")
	public String getShipment() {
		return shipment;
	}

	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	@AuditLoggable(fieldName = "OOG20", displayName = "OOG20")
	public int getOog20() {
		return oog20;
	}

	public void setOog20(int oog20) {
		this.oog20 = oog20;
	}

	@AuditLoggable(fieldName = "OOG40", displayName = "OOG40")
	public int getOog40() {
		return oog40;
	}

	public void setOog40(int oog40) {
		this.oog40 = oog40;
	}

	@AuditLoggable(fieldName = "RI20", displayName = "RI20")
	public int getRi20() {
		return ri20;
	}

	public void setRi20(int ri20) {
		this.ri20 = ri20;
	}

	@AuditLoggable(fieldName = "RI40", displayName = "RI40")
	public int getRi40() {
		return ri40;
	}

	public void setRi40(int ri40) {
		this.ri40 = ri40;
	}

	public int getSelected() {
		return selected;
	}

	public void setSelected(int selected) {
		this.selected = selected;
	}

	@AuditLoggable(fieldName = "MLO", displayName = "MLO")
	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	@AuditLoggable(fieldName = "M20", displayName = "M20")
	public int getM20() {
		return m20;
	}

	public void setM20(int m20) {
		this.m20 = m20;
	}

	@AuditLoggable(fieldName = "M40", displayName = "M40")
	public int getM40() {
		return m40;
	}

	public void setM40(int m40) {
		this.m40 = m40;
	}

	@AuditLoggable(fieldName = "M45", displayName = "M45")
	public int getM45() {
		return m45;
	}

	public void setM45(int m45) {
		this.m45 = m45;
	}

	@AuditLoggable(fieldName = "D20", displayName = "D20")
	public int getD20() {
		return d20;
	}

	public void setD20(int d20) {
		this.d20 = d20;
	}

	@AuditLoggable(fieldName = "D40", displayName = "D40")
	public int getD40() {
		return d40;
	}

	public void setD40(int d40) {
		this.d40 = d40;
	}

	@AuditLoggable(fieldName = "D45", displayName = "D45")
	public int getD45() {
		return d45;
	}

	public void setD45(int d45) {
		this.d45 = d45;
	}

	@AuditLoggable(fieldName = "R20", displayName = "R20")
	public int getR20() {
		return r20;
	}

	public void setR20(int r20) {
		this.r20 = r20;
	}

	@AuditLoggable(fieldName = "R40", displayName = "R40")
	public int getR40() {
		return r40;
	}

	public void setR40(int r40) {
		this.r40 = r40;
	}

	@AuditLoggable(fieldName = "MH40", displayName = "MH40")
	public int getMh40() {
		return mh40;
	}

	public void setMh40(int mh40) {
		this.mh40 = mh40;
	}

	@AuditLoggable(fieldName = "DH40", displayName = "DH40")
	public int getDh40() {
		return dh40;
	}

	public void setDh40(int dh40) {
		this.dh40 = dh40;
	}

	@AuditLoggable(fieldName = "RH40", displayName = "RH40")
	public int getRh40() {
		return rh40;
	}

	public void setRh40(int rh40) {
		this.rh40 = rh40;
	}

	@AuditLoggable(fieldName = "DI20", displayName = "DI20")
	public int getDi20() {
		return di20;
	}

	public void setDi20(int di20) {
		this.di20 = di20;
	}

	@AuditLoggable(fieldName = "DI40", displayName = "DI40")
	public int getDi40() {
		return di40;
	}

	public void setDi40(int di40) {
		this.di40 = di40;
	}

	@AuditLoggable(fieldName = "MI20", displayName = "MI20")
	public int getMi20() {
		return mi20;
	}

	public void setMi20(int mi20) {
		this.mi20 = mi20;
	}

	@AuditLoggable(fieldName = "MI40", displayName = "MI40")
	public int getMi40() {
		return mi40;
	}

	public void setMi40(int mi40) {
		this.mi40 = mi40;
	}

	@AuditLoggable(fieldName = "WEIGHT", displayName = "WEIGHT")
	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	@AuditLoggable(fieldName = "REMARKS", displayName = "REMARKS")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	public int getReturnVal() {
		return returnVal;
	}

	public void setReturnVal(int returnVal) {
		this.returnVal = returnVal;
	}

	@AuditLoggable(fieldName = "TOTAL_TUES", displayName = "TOTAL TUES")
	public int getTotTues() {
		return totTues;
	}

	public void setTotTues(int totTues) {
		this.totTues = totTues;
	}

	public String getMloshort() {
		return mloshort;
	}

	public void setMloshort(String mloshort) {
		this.mloshort = mloshort;
	}

	@AuditLoggable(fieldName = "POL", displayName = "POL")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	@AuditLoggable(fieldName = "POD", displayName = "POD")
	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	@AuditLoggable(fieldName = "POLSEQ", displayName = "POL SEQ")
	public int getPolSequence() {
		return polSequence;
	}

	public void setPolSequence(int polSequence) {
		this.polSequence = polSequence;
	}

	@AuditLoggable(fieldName = "PODSEQ", displayName = "POD SEQ")
	public int getPodSequence() {
		return podSequence;
	}

	public void setPodSequence(int podSequence) {
		this.podSequence = podSequence;
	}

	@AuditLoggable(fieldName = "SLOT", displayName = "SLOT")
	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getSlotName() {
		return slotName;
	}

	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}

	public int getDischarged() {
		return discharged;
	}

	public void setDischarged(int discharged) {
		this.discharged = discharged;
	}

	public String getTransFlag() {
		return transFlag;
	}

	public void setTransFlag(String transFlag) {
		this.transFlag = transFlag;
	}

	public String getTransNo() {
		return transNo;
	}

	public void setTransNo(String transNo) {
		this.transNo = transNo;
	}

	@AuditLoggable(fieldName = "BOOK_DTL_ID", displayName = "Booking Detail Id")
	public String getBookingDetailId() {
		return bookingDetailId;
	}

	public void setBookingDetailId(String bookingDetailId) {
		this.bookingDetailId = bookingDetailId;
	}

	public String getStackDescription() {
		return stackDescription;
	}

	public void setStackDescription(String stackDescription) {
		this.stackDescription = stackDescription;
	}

	@AuditLoggable(fieldName = "STACK", displayName = "STACK")
	public String getStackCode() {
		return stackCode;
	}

	public void setStackCode(String stackCode) {
		this.stackCode = stackCode;
	}

	public boolean isQuotation() {
		return quotation;
	}

	public void setQuotation(boolean quotation) {
		this.quotation = quotation;
	}

	public String getSlotShortName() {
		return slotShortName;
	}

	public void setSlotShortName(String slotShortName) {
		this.slotShortName = slotShortName;
	}

	public String getInvoiceToShort() {
		return invoiceToShort;
	}

	public void setInvoiceToShort(String invoiceToShort) {
		this.invoiceToShort = invoiceToShort;
	}

	@AuditLoggable(fieldName = "OOG_SLOT_LOSS", displayName = "OOG SLOT LOSS")
	public Integer getOogsl() {
		return oogsl;
	}

	public void setOogsl(Integer oogsl) {
		this.oogsl = oogsl;
	}

	public boolean isBookingAvail() {
		return bookingAvail;
	}

	public void setBookingAvail(boolean bookingAvail) {
		this.bookingAvail = bookingAvail;
	}

	@AuditLoggable(fieldName = "FPOD", displayName = "FPOD")
	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public int getMoves() {
		return moves;
	}

	public void setMoves(int moves) {
		this.moves = moves;
	}

	@AuditLoggable(fieldName = "FLEXI_20", displayName = "FLEXI 20")
	public int getFlexi20() {
		return flexi20;
	}

	public void setFlexi20(int flexi20) {
		this.flexi20 = flexi20;
	}

	@AuditLoggable(fieldName = "FLEXI_40", displayName = "FLEXI 40")
	public int getFlexi40() {
		return flexi40;
	}

	public void setFlexi40(int flexi40) {
		this.flexi40 = flexi40;
	}

	@AuditLoggable(fieldName = "IM51_20", displayName = "IM51 20")
	public int getIm51_20() {
		return im51_20;
	}

	public void setIm51_20(int im51_20) {
		this.im51_20 = im51_20;
	}

	@AuditLoggable(fieldName = "IM51_40", displayName = "IM51 40")
	public int getIm51_40() {
		return im51_40;
	}

	public void setIm51_40(int im51_40) {
		this.im51_40 = im51_40;
	}

	@AuditLoggable(fieldName = "SPECIAL", displayName = "SPECIAL")
	public String getSpecial() {
		return special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}

	@AuditLoggable(fieldName = "APPROVED_BY", displayName = "APPROVED BY")
	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	@Override
	public String toString() {
		return bookingDetailId;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((bookingDetailId == null) ? 0 : bookingDetailId.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		BookingRequest other = (BookingRequest) obj;
		if (bookingDetailId == null) {
			if (other.bookingDetailId != null)
				return false;
		} else if (!bookingDetailId.equals(other.bookingDetailId))
			return false;
		return true;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public boolean isDefaultcheckBoxId() {
		return defaultcheckBoxId;
	}

	public void setDefaultcheckBoxId(boolean defaultcheckBoxId) {
		this.defaultcheckBoxId = defaultcheckBoxId;
	}

	public String getExVoyage() {
		return exVoyage;
	}

	public void setExVoyage(String exVoyage) {
		this.exVoyage = exVoyage;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public boolean isDelete() {
		return isDelete;
	}

	public void setDelete(boolean isDelete) {
		this.isDelete = isDelete;
	}

	public int getTranshipmentFlag() {
		return transhipmentFlag;
	}

	public void setTranshipmentFlag(int transhipmentFlag) {
		this.transhipmentFlag = transhipmentFlag;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getDraftVal() {
		return draftVal;
	}

	public void setDraftVal(String draftVal) {
		this.draftVal = draftVal;
	}

	public int getDi45() {
		return di45;
	}

	public void setDi45(int di45) {
		this.di45 = di45;
	}

	public int getOdo20() {
		return odo20;
	}

	public void setOdo20(int odo20) {
		this.odo20 = odo20;
	}

	public int getOdo40() {
		return odo40;
	}

	public void setOdo40(int odo40) {
		this.odo40 = odo40;
	}

	public int getOogi20() {
		return oogi20;
	}

	public void setOogi20(int oogi20) {
		this.oogi20 = oogi20;
	}

	public int getOogi40() {
		return oogi40;
	}

	public void setOogi40(int oogi40) {
		this.oogi40 = oogi40;
	}

	@AuditLoggable(fieldName = "billing_terms", displayName = "BILLING TERMS")
	public String getBillingTerms() {
		return billingTerms;
	}

	public void setBillingTerms(String billingTerms) {
		this.billingTerms = billingTerms;
	}


	@AuditLoggable(fieldName = "WO_NO", displayName = "WO NO")

	public String getWo() {
		return wo;
	}

	public void setWo(String wo) {
		this.wo = wo;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public String getModeOfBooking() {
		return modeOfBooking;
	}

	public void setModeOfBooking(String modeOfBooking) {
		this.modeOfBooking = modeOfBooking;
	}

	public String getBookSector() {
		return bookSector;
	}

	public void setBookSector(String bookSector) {
		this.bookSector = bookSector;
	}

	public String getBokSchEndDate() {
		return bokSchEndDate;
	}

	public void setBokSchEndDate(String bokSchEndDate) {
		this.bokSchEndDate = bokSchEndDate;
	}

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}
	
	

}