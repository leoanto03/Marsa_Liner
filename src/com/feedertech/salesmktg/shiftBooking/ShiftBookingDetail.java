package com.feedertech.salesmktg.shiftBooking;

import java.math.BigDecimal;
import java.util.List;

public class ShiftBookingDetail {

	private BigDecimal weight;
	private BigDecimal teus;
	private String remarks;
	private boolean select;

	private String bookingRequestNo;
	private String bookingDetailId;
	private String bookReqDt;
	private String vesselId;
	private String vesselName;
	private String voyageNo;
	private String sectorId;
	private String sectorName;
	private String mloname;
	private String stackName;
	private String flag;
	private String transhipmentType;
	private List bookingExcel;
	private String mode;
	private String vesselCapacity;
	private String pol;
	private String pod;
	private String fpod;
	private String id;
	private String exvoyage;

	// vessel capacity added for Slot based fields

	private BigDecimal slotallocteus;
	private BigDecimal slotallocweight;
	private BigDecimal slotallocpercentage;
	private BigDecimal slotutilteus;
	private BigDecimal slotutilweight;
	private BigDecimal slotutilpercentage;

	// vessel capacity added for priority loading based fields

	private String customer;
	private BigDecimal priorityallocteus;
	private BigDecimal priorityallocweight;
	private BigDecimal priorityallocpercentage;
	private BigDecimal priorityutilteus;
	private BigDecimal priorityutilweight;
	private BigDecimal priorityutilpercentage;

	// vessel capacity added for Total Utilized based fields

	private BigDecimal totalallocation;
	private BigDecimal totalutilized;

	// vessel capacity added for SSF

	private BigDecimal ssfallocteus;
	private BigDecimal ssfallocweight;
	private BigDecimal ssfallocpercentage;
	private BigDecimal ssfutilteus;
	private BigDecimal ssfutilweight;
	private BigDecimal ssfutilpercentage;

	// added for vessel capacity
	private String slotName;
	private String slotCode;
	
	
	public String getStackName() {
		return stackName;
	}

	public void setStackName(String stackName) {
		this.stackName = stackName;
	}

	public String getId() {
		return id;
	}

	public String getText() {
		return text;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setText(String text) {
		this.text = text;
	}

	private String text;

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

	private boolean isEdit;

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

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getSlotName() {
		return slotName;
	}

	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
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

	public String getSlotCode() {
		return slotCode;
	}

	public void setSlotCode(String slotCode) {
		this.slotCode = slotCode;
	}

	public List getBookingExcel() {
		return bookingExcel;
	}

	public void setBookingExcel(List bookingExcel) {
		this.bookingExcel = bookingExcel;
	}

	public BigDecimal getWeight() {
		return weight;
	}

	public void setWeight(BigDecimal weight) {
		this.weight = weight;
	}

	public BigDecimal getTeus() {
		return teus;
	}

	public void setTeus(BigDecimal teus) {
		this.teus = teus;
	}
	
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	
	

}
