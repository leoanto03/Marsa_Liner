package com.feedertech.salesmktg.transhipmentbooking;

import java.math.BigDecimal;

public class TranshipmentBookingHeader {

	private String bookingRequestNo;
	private String bookingDetailId;
	private String bookReqDt;
	private String vesselId;
	private String vesselName;
	private String voyageNo;
	private String sectorId;
	private String sectorName;
	private String mloname;
	private String vesselCapacity;
	private String transhipmentType;
	private String transhipmentSelect;
	private String mode;
	private String slot;
	private String slotName;
	private String id;
	private String text;
	private String vesselCode;
	private boolean isEdit;
	private String pol;
	private String pot;

	// vessel capacity added for Slot based fields

	private BigDecimal slotallocteus;
	private BigDecimal slotallocweight;
	private BigDecimal slotallocpercentage;
	private BigDecimal slotutilteus;
	private BigDecimal slotutilweight;
	private BigDecimal slotutilpercentage;
	private String slotActName;
	// vessel capacity added for priority loading based fields

	private String customer;
	private BigDecimal priorityallocteus;
	private BigDecimal priorityallocweight;
	private BigDecimal priorityallocpercentage;
	private BigDecimal priorityutilteus;
	private BigDecimal priorityutilweight;
	private BigDecimal priorityutilpercentage;

	// vessel capacity added for Total Utilized based fields
	private String fpod;
	private BigDecimal totalallocation;
	private BigDecimal totalutilized;

	// vessel capacity added for SSF

	private BigDecimal ssfallocteus;
	private BigDecimal ssfallocweight;
	private BigDecimal ssfallocpercentage;
	private BigDecimal ssfutilteus;
	private BigDecimal ssfutilweight;
	private BigDecimal ssfutilpercentage;

	public String getPol() {
		return pol;
	}

	public String getFpod() {
		return fpod;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public boolean getisEdit() {
		return isEdit;
	}

	public void setisEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getSectorId() {
		return sectorId;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getMloname() {
		return mloname;
	}

	public void setMloname(String mloname) {
		this.mloname = mloname;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getBookingRequestNo() {
		return bookingRequestNo;
	}

	public void setBookingRequestNo(String bookingRequestNo) {
		this.bookingRequestNo = bookingRequestNo;
	}

	public String getVesselCapacity() {
		return vesselCapacity;
	}

	public void setVesselCapacity(String vesselCapacity) {
		this.vesselCapacity = vesselCapacity;
	}

	public String getBookReqDt() {
		return bookReqDt;
	}

	public void setBookReqDt(String bookReqDt) {
		this.bookReqDt = bookReqDt;
	}

	public String getBookingDetailId() {
		return bookingDetailId;
	}

	public void setBookingDetailId(String bookingDetailId) {
		this.bookingDetailId = bookingDetailId;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getSlotName() {
		return slotName;
	}

	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public BigDecimal getSlotallocteus() {
		return slotallocteus;
	}

	public void setSlotallocteus(BigDecimal slotallocteus) {
		this.slotallocteus = slotallocteus;
	}

	public BigDecimal getSlotallocweight() {
		return slotallocweight;
	}

	public void setSlotallocweight(BigDecimal slotallocweight) {
		this.slotallocweight = slotallocweight;
	}

	public BigDecimal getSlotallocpercentage() {
		return slotallocpercentage;
	}

	public void setSlotallocpercentage(BigDecimal slotallocpercentage) {
		this.slotallocpercentage = slotallocpercentage;
	}

	public BigDecimal getSlotutilteus() {
		return slotutilteus;
	}

	public void setSlotutilteus(BigDecimal slotutilteus) {
		this.slotutilteus = slotutilteus;
	}

	public BigDecimal getSlotutilweight() {
		return slotutilweight;
	}

	public void setSlotutilweight(BigDecimal slotutilweight) {
		this.slotutilweight = slotutilweight;
	}

	public BigDecimal getSlotutilpercentage() {
		return slotutilpercentage;
	}

	public void setSlotutilpercentage(BigDecimal slotutilpercentage) {
		this.slotutilpercentage = slotutilpercentage;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public BigDecimal getPriorityallocteus() {
		return priorityallocteus;
	}

	public void setPriorityallocteus(BigDecimal priorityallocteus) {
		this.priorityallocteus = priorityallocteus;
	}

	public BigDecimal getPriorityallocweight() {
		return priorityallocweight;
	}

	public void setPriorityallocweight(BigDecimal priorityallocweight) {
		this.priorityallocweight = priorityallocweight;
	}

	public BigDecimal getPriorityallocpercentage() {
		return priorityallocpercentage;
	}

	public void setPriorityallocpercentage(BigDecimal priorityallocpercentage) {
		this.priorityallocpercentage = priorityallocpercentage;
	}

	public BigDecimal getPriorityutilteus() {
		return priorityutilteus;
	}

	public void setPriorityutilteus(BigDecimal priorityutilteus) {
		this.priorityutilteus = priorityutilteus;
	}

	public BigDecimal getPriorityutilweight() {
		return priorityutilweight;
	}

	public void setPriorityutilweight(BigDecimal priorityutilweight) {
		this.priorityutilweight = priorityutilweight;
	}

	public BigDecimal getPriorityutilpercentage() {
		return priorityutilpercentage;
	}

	public void setPriorityutilpercentage(BigDecimal priorityutilpercentage) {
		this.priorityutilpercentage = priorityutilpercentage;
	}

	public BigDecimal getTotalallocation() {
		return totalallocation;
	}

	public void setTotalallocation(BigDecimal totalallocation) {
		this.totalallocation = totalallocation;
	}

	public BigDecimal getTotalutilized() {
		return totalutilized;
	}

	public void setTotalutilized(BigDecimal totalutilized) {
		this.totalutilized = totalutilized;
	}

	public String getTranshipmentSelect() {
		return transhipmentSelect;
	}

	public void setTranshipmentSelect(String transhipmentSelect) {
		this.transhipmentSelect = transhipmentSelect;
	}

	public String getTranshipmentType() {
		return transhipmentType;
	}

	public void setTranshipmentType(String transhipmentType) {
		this.transhipmentType = transhipmentType;
	}

	public BigDecimal getSsfallocteus() {
		return ssfallocteus;
	}

	public void setSsfallocteus(BigDecimal ssfallocteus) {
		this.ssfallocteus = ssfallocteus;
	}

	public BigDecimal getSsfallocweight() {
		return ssfallocweight;
	}

	public void setSsfallocweight(BigDecimal ssfallocweight) {
		this.ssfallocweight = ssfallocweight;
	}

	public BigDecimal getSsfallocpercentage() {
		return ssfallocpercentage;
	}

	public void setSsfallocpercentage(BigDecimal ssfallocpercentage) {
		this.ssfallocpercentage = ssfallocpercentage;
	}

	public BigDecimal getSsfutilteus() {
		return ssfutilteus;
	}

	public void setSsfutilteus(BigDecimal ssfutilteus) {
		this.ssfutilteus = ssfutilteus;
	}

	public BigDecimal getSsfutilweight() {
		return ssfutilweight;
	}

	public void setSsfutilweight(BigDecimal ssfutilweight) {
		this.ssfutilweight = ssfutilweight;
	}

	public BigDecimal getSsfutilpercentage() {
		return ssfutilpercentage;
	}

	public void setSsfutilpercentage(BigDecimal ssfutilpercentage) {
		this.ssfutilpercentage = ssfutilpercentage;
	}

	public String getSlotActName() {
		return slotActName;
	}

	public void setSlotActName(String slotActName) {
		this.slotActName = slotActName;
	}

	public String getPot() {
		return pot;
	}

	public void setPot(String pot) {
		this.pot = pot;
	}

}
