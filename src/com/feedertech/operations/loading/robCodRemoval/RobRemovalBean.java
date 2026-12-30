package com.feedertech.operations.loading.robCodRemoval;

import java.util.List;




public class RobRemovalBean {

	private Integer robNo;
	private String robCode;
	private Integer units;
	private String vessel;
	private String twenty;
	private String mlo;
	private String mloName;
	private String remarks;
	private String pol;
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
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
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	private String pod;
	private String voyage;
	private String slotId;
	private String slotName;
	public int unit20;
	public int unit40;
	private String container;
	private String charge;
	private String robReason;
	private double robCost;
	private String trade;
	private String comments;
	private String customer;
	private boolean edit;
	private String createdBy;
	private String createdDate;
	private String approvedBy;
	private String approvedDate;
	private String robpath;

	private List files;
	private String filename;
	private String filepath;
	private String fromPort;
	private String toPort;
	private String emptyLaden;
	private String vesselId;
	private String vesselName;
	private String voyageNo;
	private double codFee;
	private String sailingDate;
	private String payer;
	private String slot;
	private String robgiInvoiceNo;
	
	public String getRobgiInvoiceNo() {
		return robgiInvoiceNo;
	}
	public void setRobgiInvoiceNo(String robgiInvoiceNo) {
		this.robgiInvoiceNo = robgiInvoiceNo;
	}
	public Integer getRobNo() {
		return robNo;
	}
	public void setRobNo(Integer robNo) {
		this.robNo = robNo;
	}
	public Integer getUnits() {
		return units;
	}
	public void setUnits(Integer units) {
		this.units = units;
	}
	/*public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}*/
	public String getTwenty() {
		return twenty;
	}
	public void setTwenty(String twenty) {
		this.twenty = twenty;
	}
	public String getContainer() {
		return container;
	}
	public void setContainer(String container) {
		this.container = container;
	}
	public String getCharge() {
		return charge;
	}
	public void setCharge(String charge) {
		this.charge = charge;
	}
	public String getRobReason() {
		return robReason;
	}
	public void setRobReason(String robReason) {
		this.robReason = robReason;
	}
	public double getRobCost() {
		return robCost;
	}
	public void setRobCost(double robCost) {
		this.robCost = robCost;
	}
	public String getTrade() {
		return trade;
	}
	public void setTrade(String trade) {
		this.trade = trade;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public boolean getEdit() {
		return edit;
	}
	public void setEdit(boolean edit) {
		this.edit = edit;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public int getUnit20() {
		return unit20;
	}
	public void setUnit20(int unit20) {
		this.unit20 = unit20;
	}
	public int getUnit40() {
		return unit40;
	}
	public void setUnit40(int unit40) {
		this.unit40 = unit40;
	}
	
	public List getFiles() {
		return files;
	}
	public void setFiles(List files) {
		this.files = files;
	}
	public String getRobCode() {
		return robCode;
	}
	public void setRobCode(String robCode) {
		this.robCode = robCode;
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
	public String getRobpath() {
		return robpath;
	}
	public void setRobpath(String robpath) {
		this.robpath = robpath;
	}
	public String getFromPort() {
		return fromPort;
	}
	public void setFromPort(String fromPort) {
		this.fromPort = fromPort;
	}
	public String getToPort() {
		return toPort;
	}
	public void setToPort(String toPort) {
		this.toPort = toPort;
	}
	public String getEmptyLaden() {
		return emptyLaden;
	}
	public void setEmptyLaden(String emptyLaden) {
		this.emptyLaden = emptyLaden;
	}
	public String getVesselId() {
		return vesselId;
	}
	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getVoyageNo() {
		return voyageNo;
	}
	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getSailingDate() {
		return sailingDate;
	}
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}
	public double getCodFee() {
		return codFee;
	}
	public void setCodFee(double codFee) {
		this.codFee = codFee;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	public String getSlot() {
		return slot;
	}
	public void setSlot(String slot) {
		this.slot = slot;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public String getApprovedDate() {
		return approvedDate;
	}
	public void setApprovedDate(String approvedDate) {
		this.approvedDate = approvedDate;
	}
	
	
	

	

}
