package com.feedertech.common.model;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "SLOT_MSG_DTL", formCode = "F0084")
public class SlotMessageDTO {

	private String slotMessageDetailId;

	private String mloCode;
	private String mloName;
	private String containerNumber;
	private String pol;
	private String pod;
	private String fpod;
	private Float weight;
	private String slotSize;
	private String containerType;
	private float stowage;
	private String mloIsoCode;
	private String vesselCode;
	private String vesselName;
	private String voyageCode;
	private String portIsoCode;
	private String polSeqNumber;
	private String slot;
	private String subSlot;
	private String stack;
	private String clas;
	private String setting;
	private String slotLoss;
	private String remarks;
	private Boolean isSelect;
	private String modifiedBy;
	private String modifiedDt;
	private String sailingSlotDt;
	private String blNo;	
	private int serialNo;
	private String vgm;
	private String signingParty;
	private String weightMethod;
	private String refNumber;
	private String shipmentTerm;
	private String unNo;
	
	
	//temp
	private String bookDtlId;
	private String invoiceId;
	

	public String getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(String invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getBookDtlId() {
		return bookDtlId;
	}

	public void setBookDtlId(String bookDtlId) {
		this.bookDtlId = bookDtlId;
	}

	
	
	private String podAgent;
	
	

	public int getSerialNo() {
		return serialNo;
	}

	public void setSerialNo(int serialNo) {
		this.serialNo = serialNo;
	}

	@AuditLoggable(fieldName = "slotMessageDetailId", displayName = "Slot Msg Dtl Id")
	public String getSlotMessageDetailId() {
		return slotMessageDetailId;
	}

	public void setSlotMessageDetailId(String slotMessageDetailId) {
		this.slotMessageDetailId = slotMessageDetailId;
	}

	@AuditLoggable(fieldName = "mloCode", displayName = "Customer")
	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	@AuditLoggable(fieldName = "containerNumber", displayName = "Container No")
	public String getContainerNumber() {
		return containerNumber;
	}

	public void setContainerNumber(String containerNumber) {
		this.containerNumber = containerNumber;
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

	@AuditLoggable(fieldName = "weight", displayName = "Weight")
	public Float getWeight() {
		return weight;
	}

	public void setWeight(Float weight) {
		this.weight = weight;
	}

	@AuditLoggable(fieldName = "slotSize", displayName = "Container Size")
	public String getSlotSize() {
		return slotSize;
	}

	public void setSlotSize(String slotSize) {
		this.slotSize = slotSize;
	}

	@AuditLoggable(fieldName = "containerType", displayName = "Container Type")
	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	@AuditLoggable(fieldName = "stowage", displayName = "Stowage")
	public float getStowage() {
		return stowage;
	}

	public void setStowage(float stowage) {
		this.stowage = stowage;
	}

	@AuditLoggable(fieldName = "mloIsoCode", displayName = "Customer ISO Code")
	public String getMloIsoCode() {
		return mloIsoCode;
	}

	public void setMloIsoCode(String mloIsoCode) {
		this.mloIsoCode = mloIsoCode;
	}

	@AuditLoggable(fieldName = "vesselCode", displayName = "Vessel Code")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "vesselName", displayName = "Vessel")
	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	@AuditLoggable(fieldName = "voyageCode", displayName = "Voyage")
	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	@AuditLoggable(fieldName = "portIsoCode", displayName = "Port ISO Code")
	public String getPortIsoCode() {
		return portIsoCode;
	}

	public void setPortIsoCode(String portIsoCode) {
		this.portIsoCode = portIsoCode;
	}

	@AuditLoggable(fieldName = "polSeqNumber", displayName = "POL Seq")
	public String getPolSeqNumber() {
		return polSeqNumber;
	}

	public void setPolSeqNumber(String polSeqNumber) {
		this.polSeqNumber = polSeqNumber;
	}

	public Boolean isSelect() {
		return isSelect;
	}

	public void setSelect(Boolean isSelect) {
		this.isSelect = isSelect;
	}

	@AuditLoggable(fieldName = "mloName", displayName = "Customer Name")
	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	@AuditLoggable(fieldName = "slot", displayName = "Slot")
	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	@AuditLoggable(fieldName = "subSlot", displayName = "Sub Slot")
	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

	@AuditLoggable(fieldName = "stack", displayName = "Stack")
	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	@AuditLoggable(fieldName = "FPOD", displayName = "FPOD")
	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	@AuditLoggable(fieldName = "clas", displayName = "CLASS")
	public String getClas() {
		return clas;
	}

	public void setClas(String clas) {
		this.clas = clas;
	}

	@AuditLoggable(fieldName = "setting", displayName = "Setting")
	public String getSetting() {
		return setting;
	}

	public void setSetting(String setting) {
		this.setting = setting;
	}

	@AuditLoggable(fieldName = "slotLoss", displayName = "Slot Loss")
	public String getSlotLoss() {
		return slotLoss;
	}

	public void setSlotLoss(String slotLoss) {
		this.slotLoss = slotLoss;
	}

	@AuditLoggable(fieldName = "remarks", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Boolean getIsSelect() {
		return isSelect;
	}

	public void setIsSelect(Boolean isSelect) {
		this.isSelect = isSelect;
	}

	@AuditLoggable(fieldName = "ModifiedBy", displayName = "ModifiedBy")
	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	@AuditLoggable(fieldName = "ModifiedDT", displayName = "ModifiedDT")
	public String getModifiedDt() {
		return modifiedDt;
	}

	public void setModifiedDt(String modifiedDt) {
		this.modifiedDt = modifiedDt;
	}

	@AuditLoggable(fieldName = "BLNO", displayName = "BLNO")
	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}
	@AuditLoggable(fieldName = "vgm", displayName = "VGM")
	public String getVgm() {
		return vgm;
	}

	public void setVgm(String vgm) {
		this.vgm = vgm;
	}
	@AuditLoggable(fieldName = "signingParty", displayName = "Signing Party")
	public String getSigningParty() {
		return signingParty;
	}

	public void setSigningParty(String signingParty) {
		this.signingParty = signingParty;
	}
	@AuditLoggable(fieldName = "weightMethod", displayName = "Weight Method")
	public String getWeightMethod() {
		return weightMethod;
	}

	public void setWeightMethod(String weightMethod) {
		this.weightMethod = weightMethod;
	}
	@AuditLoggable(fieldName = "refNumber", displayName = "Ref Number")
	public String getRefNumber() {
		return refNumber;
	}

	public void setRefNumber(String refNumber) {
		this.refNumber = refNumber;
	}
	@AuditLoggable(fieldName = "unNo", displayName = "UN Number")
	public String getUnNo() {
		return unNo;
	}

	public void setUnNo(String unNo) {
		this.unNo = unNo;
	}
	@AuditLoggable(fieldName = "shipment_term", displayName = "Shipment Term")
	public String getShipmentTerm() {
		return shipmentTerm;
	}

	public void setShipmentTerm(String shipmentTerm) {
		this.shipmentTerm = shipmentTerm;
	}

	public String getSailingSlotDt() {
		return sailingSlotDt;
	}

	public void setSailingSlotDt(String sailingSlotDt) {
		this.sailingSlotDt = sailingSlotDt;
	}

	public String getPodAgent() {
		return podAgent;
	}

	public void setPodAgent(String podAgent) {
		this.podAgent = podAgent;
	}

}
