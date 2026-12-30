package com.feedertech.operations.loading.loadingsummary;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.SelectivityBean;

@AuditLoggableType(tableName = "LOADING SUMMARY CORRECTION", formCode = "F0079")
public class LoadingSummaryCorrectionBean {

	private String reference;
	private String loadingId;
	private String sailingDate;
	private boolean defaultcheckBoxId;
	private String bookdtlId;
	private String crDeptId;
	private String caDeptId;
	private String vessel;
	private String voyage;
	private String slotId;
	private String slotName;
	private String subSlotId;
	private String subSlot;
	private String createdBy;
	private String createdDate;
	private String mlo;
	private String mloName;
	private String pol;
	private String pod;
	private String portSequence;
	private String podSequence;
	private String fpod;
	private String flag;
	private String m20;
	private String m40;
	private String m45;
	private String d20;
	private String d40;
	private String d45;
	private String r20;
	private String r40;
	private String OOG20;
	private String OOG40;
	private String rI20;
	private String rI40;
	private String mH40;
	private String DH40;
	private String rH40;
	private String dI20;
	private String dI40;
	private String dI45;
	private String mI20;
	private String mI40;
	private String odo20;
	private String odo40;
	private String oogi20;
	private String oogi40;
	private String im20;
	private String im40;
	private String flexi20;
	private String flexi40;
	private double weight;
	private String oogslotLoss;
	private String woNumber;
	private String stack;
	private String invoiceTo;
	private String invoiceToName;
	private String shipper;
	private String special;
	private String shipment;
	private String mailId;
	private String approvedBy;
	private String billingTerms;
	private String remarks;
	private String refLoadingId;

	private String correctionId;
	private String correctionremarks;
	private String correctionReqId;
	private String correctionReqDtlId;
	private double correctionCost;
	private String costType = "FOC";
	private String correctionInv;
	private String correctionReason;
	private String  operatedBy;
	private String operatedDt;
	private String blNo;
	private int index;
	private String fromDate;
	private String toDate;
	private String requestCorr;
	private String vesselId;
	private String voyageNo;
	private String status;
	private String adviceRemarks;
	private String approvRemarks;
	private String totalTeus;
	private String companyCode;
	private String department;
	private String reqdepartment;
	private String phcInvoiceNo;

	private List<SelectivityBean> polList;
	private List<SelectivityBean> podList;
	private List<SelectivityBean> mloList;
	private List<SelectivityBean> fpodList;
	private List<SelectivityBean> slotList;
	private List<SelectivityBean> subSlotList;
	private List<SelectivityBean> stackList;
	private List<SelectivityBean> payerList;
	private List<String> specialList;
	private List<String> shipmentList;
	private List<String> billingTermsList;
 	private boolean isSubList;
 	private boolean isDisable=false;
 	
 	private String approvedByName;
 	private String approvedByMail;
 	private String createdByMail;
 	private String filename;
	private String filepath;
	private List<LoadingSummaryCorrectionBean> filelist;

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}
	

	public List<LoadingSummaryCorrectionBean> getFilelist() {
		return filelist;
	}

	public void setFilelist(List<LoadingSummaryCorrectionBean> filelist) {
		this.filelist = filelist;
	}

	public String getApprovedByName() {
		return approvedByName;
	}

	public void setApprovedByName(String approvedByName) {
		this.approvedByName = approvedByName;
	}

	public String getApprovedByMail() {
		return approvedByMail;
	}

	public void setApprovedByMail(String approvedByMail) {
		this.approvedByMail = approvedByMail;
	}

	public String getCreatedByMail() {
		return createdByMail;
	}

	public void setCreatedByMail(String createdByMail) {
		this.createdByMail = createdByMail;
	}

	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	private List<LoadingSummaryCorrectionBean> subCorrectionReqList;

	public String getLoadingId() {
		return loadingId;
	}

	public void setLoadingId(String loadingId) {
		this.loadingId = loadingId;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public boolean isDefaultcheckBoxId() {
		return defaultcheckBoxId;
	}

	public void setDefaultcheckBoxId(boolean defaultcheckBoxId) {
		this.defaultcheckBoxId = defaultcheckBoxId;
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

	public String getSlotId() {
		return slotId;
	}

	public void setSlotId(String slotId) {
		this.slotId = slotId;
	}

	public String getSlotName() {
		return slotName;
	}

	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}

	public String getSubSlotId() {
		return subSlotId;
	}

	public void setSubSlotId(String subSlotId) {
		this.subSlotId = subSlotId;
	}

	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

	@AuditLoggable(fieldName = "MLO", displayName = "MLO")
	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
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

	@AuditLoggable(fieldName = "POL SEQ", displayName = "POL SEQ")
	public String getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

	@AuditLoggable(fieldName = "POD SEQ", displayName = "POD SEQ")
	public String getPodSequence() {
		return podSequence;
	}

	public void setPodSequence(String podSequence) {
		this.podSequence = podSequence;
	}

	@AuditLoggable(fieldName = "FPOD", displayName = "FPOD")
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

	@AuditLoggable(fieldName = "M20", displayName = "M20")
	public String getM20() {
		return m20;
	}

	public void setM20(String m20) {
		this.m20 = m20;
	}

	@AuditLoggable(fieldName = "M40", displayName = "M40")
	public String getM40() {
		return m40;
	}

	public void setM40(String m40) {
		this.m40 = m40;
	}

	@AuditLoggable(fieldName = "M45", displayName = "M45")
	public String getM45() {
		return m45;
	}

	public void setM45(String m45) {
		this.m45 = m45;
	}

	@AuditLoggable(fieldName = "D20", displayName = "D20")
	public String getD20() {
		return d20;
	}

	public void setD20(String d20) {
		this.d20 = d20;
	}

	@AuditLoggable(fieldName = "D40", displayName = "D40")
	public String getD40() {
		return d40;
	}

	public void setD40(String d40) {
		this.d40 = d40;
	}

	@AuditLoggable(fieldName = "D45", displayName = "D45")
	public String getD45() {
		return d45;
	}

	public void setD45(String d45) {
		this.d45 = d45;
	}

	@AuditLoggable(fieldName = "R20", displayName = "R20")
	public String getR20() {
		return r20;
	}

	public void setR20(String r20) {
		this.r20 = r20;
	}

	@AuditLoggable(fieldName = "R40", displayName = "R40")
	public String getR40() {
		return r40;
	}

	public void setR40(String r40) {
		this.r40 = r40;
	}

	@AuditLoggable(fieldName = "OOG20", displayName = "OOG20")
	public String getOOG20() {
		return OOG20;
	}

	public void setOOG20(String oOG20) {
		OOG20 = oOG20;
	}

	@AuditLoggable(fieldName = "OOG40", displayName = "OOG420")
	public String getOOG40() {
		return OOG40;
	}

	public void setOOG40(String oOG40) {
		OOG40 = oOG40;
	}

	@AuditLoggable(fieldName = "RI20", displayName = "RI20")
	public String getrI20() {
		return rI20;
	}

	public void setrI20(String rI20) {
		this.rI20 = rI20;
	}

	@AuditLoggable(fieldName = "RI40", displayName = "RI40")
	public String getrI40() {
		return rI40;
	}

	public void setrI40(String rI40) {
		this.rI40 = rI40;
	}

	@AuditLoggable(fieldName = "MH40", displayName = "MH40")
	public String getmH40() {
		return mH40;
	}

	public void setmH40(String mH40) {
		this.mH40 = mH40;
	}

	@AuditLoggable(fieldName = "DH40", displayName = "DH40")
	public String getDH40() {
		return DH40;
	}

	public void setDH40(String dH40) {
		DH40 = dH40;
	}

	@AuditLoggable(fieldName = "RH40", displayName = "RH40")
	public String getrH40() {
		return rH40;
	}

	public void setrH40(String rH40) {
		this.rH40 = rH40;
	}

	@AuditLoggable(fieldName = "DI20", displayName = "DI20")
	public String getdI20() {
		return dI20;
	}

	public void setdI20(String dI20) {
		this.dI20 = dI20;
	}

	@AuditLoggable(fieldName = "DI40", displayName = "DI40")
	public String getdI40() {
		return dI40;
	}

	public void setdI40(String dI40) {
		this.dI40 = dI40;
	}

	@AuditLoggable(fieldName = "MI20", displayName = "MI20")
	public String getmI20() {
		return mI20;
	}

	public void setmI20(String mI20) {
		this.mI20 = mI20;
	}

	@AuditLoggable(fieldName = "MI40", displayName = "MI40")
	public String getmI40() {
		return mI40;
	}

	public void setmI40(String mI40) {
		this.mI40 = mI40;
	}

	@AuditLoggable(fieldName = "IMCO20", displayName = "IMC020")
	public String getIm20() {
		return im20;
	}

	public void setIm20(String im20) {
		this.im20 = im20;
	}

	@AuditLoggable(fieldName = "IMCO40", displayName = "IMC040")
	public String getIm40() {
		return im40;
	}

	public void setIm40(String im40) {
		this.im40 = im40;
	}

	@AuditLoggable(fieldName = "FLEXI20", displayName = "FLEXI20")
	public String getFlexi20() {
		return flexi20;
	}

	public void setFlexi20(String flexi20) {
		this.flexi20 = flexi20;
	}

	@AuditLoggable(fieldName = "FLEXI40", displayName = "FLEXI40")
	public String getFlexi40() {
		return flexi40;
	}

	public void setFlexi40(String flexi40) {
		this.flexi40 = flexi40;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	@AuditLoggable(fieldName = "OOGSL", displayName = "OOGSL")
	public String getOogslotLoss() {
		return oogslotLoss;
	}

	public void setOogslotLoss(String oogslotLoss) {
		this.oogslotLoss = oogslotLoss;
	}

	public String getWoNumber() {
		return woNumber;
	}

	public void setWoNumber(String woNumber) {
		this.woNumber = woNumber;
	}

	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getInvoiceTo() {
		return invoiceTo;
	}

	public void setInvoiceTo(String invoiceTo) {
		this.invoiceTo = invoiceTo;
	}

	public String getShipper() {
		return shipper;
	}

	public void setShipper(String shipper) {
		this.shipper = shipper;
	}

	public String getSpecial() {
		return special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}

	public List<SelectivityBean> getPolList() {
		return polList;
	}

	public void setPolList(List<SelectivityBean> polList) {
		this.polList = polList;
	}

	public List<SelectivityBean> getPodList() {
		return podList;
	}

	public void setPodList(List<SelectivityBean> podList) {
		this.podList = podList;
	}

	public List<SelectivityBean> getMloList() {
		return mloList;
	}

	public void setMloList(List<SelectivityBean> mloList) {
		this.mloList = mloList;
	}

	public List<SelectivityBean> getFpodList() {
		return fpodList;
	}

	public void setFpodList(List<SelectivityBean> fpodList) {
		this.fpodList = fpodList;
	}

	public String getCorrectionId() {
		return correctionId;
	}

	public void setCorrectionId(String correctionId) {
		this.correctionId = correctionId;
	}

	public String getCorrectionremarks() {
		return correctionremarks;
	}

	public void setCorrectionremarks(String correctionremarks) {
		this.correctionremarks = correctionremarks;
	}

	public String getCostType() {
		return costType;
	}

	public void setCostType(String costType) {
		this.costType = costType;
	}

	public double getCorrectionCost() {
		return correctionCost;
	}

	public void setCorrectionCost(double correctionCost) {
		this.correctionCost = correctionCost;
	}

	public String getShipment() {
		return shipment;
	}

	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	public String getCorrectionReqId() {
		return correctionReqId;
	}

	public void setCorrectionReqId(String correctionReqId) {
		this.correctionReqId = correctionReqId;
	}

	public String getdI45() {
		return dI45;
	}

	public void setdI45(String dI45) {
		this.dI45 = dI45;
	}

	public String getOdo20() {
		return odo20;
	}

	public void setOdo20(String odo20) {
		this.odo20 = odo20;
	}

	public String getOdo40() {
		return odo40;
	}

	public void setOdo40(String odo40) {
		this.odo40 = odo40;
	}

	public String getOogi20() {
		return oogi20;
	}

	public void setOogi20(String oogi20) {
		this.oogi20 = oogi20;
	}

	public String getOogi40() {
		return oogi40;
	}

	public void setOogi40(String oogi40) {
		this.oogi40 = oogi40;
	}

	public String getCorrectionInv() {
		return correctionInv;
	}

	public void setCorrectionInv(String correctionInv) {
		this.correctionInv = correctionInv;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public int getIndex() {
		return index;
	}

	public void setIndex(int index) {
		this.index = index;
	}

	public String getMailId() {
		return mailId;
	}

	public void setMailId(String mailId) {
		this.mailId = mailId;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getBillingTerms() {
		return billingTerms;
	}

	public void setBillingTerms(String billingTerms) {
		this.billingTerms = billingTerms;
	}

	public String getBookdtlId() {
		return bookdtlId;
	}

	public void setBookdtlId(String bookdtlId) {
		this.bookdtlId = bookdtlId;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getRequestCorr() {
		return requestCorr;
	}

	public void setRequestCorr(String requestCorr) {
		this.requestCorr = requestCorr;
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

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAdviceRemarks() {
		return adviceRemarks;
	}

	public void setAdviceRemarks(String adviceRemarks) {
		this.adviceRemarks = adviceRemarks;
	}

	public String getApprovRemarks() {
		return approvRemarks;
	}

	public void setApprovRemarks(String approvRemarks) {
		this.approvRemarks = approvRemarks;
	}

	public String getTotalTeus() {
		return totalTeus;
	}

	public void setTotalTeus(String totalTeus) {
		this.totalTeus = totalTeus;
	}

	public List<SelectivityBean> getSlotList() {
		return slotList;
	}

	public void setSlotList(List<SelectivityBean> slotList) {
		this.slotList = slotList;
	}

	public List<SelectivityBean> getStackList() {
		return stackList;
	}

	public void setStackList(List<SelectivityBean> stackList) {
		this.stackList = stackList;
	}

	public List<String> getShipmentList() {
		return shipmentList;
	}

	public void setShipmentList(List<String> shipmentList) {
		this.shipmentList = shipmentList;
	}

	public List<String> getBillingTermsList() {
		return billingTermsList;
	}

	public void setBillingTermsList(List<String> billingTermsList) {
		this.billingTermsList = billingTermsList;
	}

	public List<SelectivityBean> getSubSlotList() {
		return subSlotList;
	}

	public void setSubSlotList(List<SelectivityBean> subSlotList) {
		this.subSlotList = subSlotList;
	}

	public List<String> getSpecialList() {
		return specialList;
	}

	public void setSpecialList(List<String> specialList) {
		this.specialList = specialList;
	}

	public List<LoadingSummaryCorrectionBean> getSubCorrectionReqList() {
		return subCorrectionReqList;
	}

	public void setSubCorrectionReqList(List<LoadingSummaryCorrectionBean> subCorrectionReqList) {
		this.subCorrectionReqList = subCorrectionReqList;
	}

	public String getCorrectionReqDtlId() {
		return correctionReqDtlId;
	}

	public void setCorrectionReqDtlId(String correctionReqDtlId) {
		this.correctionReqDtlId = correctionReqDtlId;
	}

	public String getCorrectionReason() {
		return correctionReason;
	}

	public void setCorrectionReason(String correctionReason) {
		this.correctionReason = correctionReason;
	}

	public String getRefLoadingId() {
		return refLoadingId;
	}

	public void setRefLoadingId(String refLoadingId) {
		this.refLoadingId = refLoadingId;
	}

	public String getOperatedBy() {
		return operatedBy;
	}

	public void setOperatedBy(String operatedBy) {
		this.operatedBy = operatedBy;
	}

	public String getOperatedDt() {
		return operatedDt;
	}

	public void setOperatedDt(String operatedDt) {
		this.operatedDt = operatedDt;
	}

	public boolean isSubList() {
		return isSubList;
	}

	public void setSubList(boolean isSubList) {
		this.isSubList = isSubList;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public List<SelectivityBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<SelectivityBean> payerList) {
		this.payerList = payerList;
	}

	public String getInvoiceToName() {
		return invoiceToName;
	}

	public void setInvoiceToName(String invoiceToName) {
		this.invoiceToName = invoiceToName;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public boolean isDisable() {
		return isDisable;
	}

	public void setDisable(boolean isDisable) {
		this.isDisable = isDisable;
	}

	public String getPhcInvoiceNo() {
		return phcInvoiceNo;
	}

	public void setPhcInvoiceNo(String phcInvoiceNo) {
		this.phcInvoiceNo = phcInvoiceNo;
	}

	public String getCrDeptId() {
		return crDeptId;
	}

	public void setCrDeptId(String crDeptId) {
		this.crDeptId = crDeptId;
	}

	public String getCaDeptId() {
		return caDeptId;
	}

	public void setCaDeptId(String caDeptId) {
		this.caDeptId = caDeptId;
	}

	public String getReqdepartment() {
		return reqdepartment;
	}

	public void setReqdepartment(String reqdepartment) {
		this.reqdepartment = reqdepartment;
	}
	

}