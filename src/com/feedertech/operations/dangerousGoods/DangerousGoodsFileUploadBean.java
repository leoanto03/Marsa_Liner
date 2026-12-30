package com.feedertech.operations.dangerousGoods;

import java.util.List;

public class DangerousGoodsFileUploadBean {

	private String vessel;
	private String voyage;
	private String lineOperator;
	private Integer dgApprovalId;
    private boolean select;
	private String boxOperator;
	private String containerNo;
	private String type;
	private String status;
	private String pol;
	private String pod;
	private String bookingNo;
	private String approvalRefNo;
	private String containerType;
	private double count;
	private double imo;
	private double unno;
	private double pg;
	private double ltq;
	private double mp;
	private double dgClass;
	
	private Integer dgId;
	private String dgReqNo;
 	private String tatno;
 	private String destination;
 	private String outerPacking;
	private boolean isEdit;
	private String innerPacking;
	private String testMarked;
	private String unNo;
	private String shippingName ;
 	private String packingGroup;
	private String netWeight;
	private String flashPoint;
	private String subsidaryLevel;
	private String emsMfagNo;
	private String marinePollutant;
	private String solidLiquid;
	private String drumCapacity;
	private String emergencyContact;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;
 	private String reqDate;
	private String reqBy;
	private String id;
	private String text;
	private String approvedBy;
	private String approvedDt;
	
	private String remarks;
	private String limitedQty;
	private String exceptedQty;
	private String grossWeight;
	private String containerSeq;
	private String technicalName;
	private List<DangerousGoodsBean> files;
	private String filename;
	private String filepath;
	
	public double getDgClass() {
		return dgClass;
	}

	public void setDgClass(double dgClass) {
		this.dgClass = dgClass;
	}

	public Integer getDgApprovalId() {
		return dgApprovalId;
	}

	public void setDgApprovalId(Integer dgApprovalId) {
		this.dgApprovalId = dgApprovalId;
	}

	public String getVessel() {
		return vessel;
	}

	public String getLineOperator() {
		return lineOperator;
	}

	public void setLineOperator(String lineOperator) {
		this.lineOperator = lineOperator;
	}

	public String getBoxOperator() {
		return boxOperator;
	}

	public void setBoxOperator(String boxOperator) {
		this.boxOperator = boxOperator;
	}

	public String getContainerNo() {
		return containerNo;
	}

	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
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

	public String getBookingNo() {
		return bookingNo;
	}

	public void setBookingNo(String bookingNo) {
		this.bookingNo = bookingNo;
	}

	public String getApprovalRefNo() {
		return approvalRefNo;
	}

	public void setApprovalRefNo(String approvalRefNo) {
		this.approvalRefNo = approvalRefNo;
	}

	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	public double getCount() {
		return count;
	}

	public void setCount(double count) {
		this.count = count;
	}

	public double getImo() {
		return imo;
	}

	public void setImo(double imo) {
		this.imo = imo;
	}

	public double getUnno() {
		return unno;
	}

	public void setUnno(double unno) {
		this.unno = unno;
	}

	public double getPg() {
		return pg;
	}

	public void setPg(double pg) {
		this.pg = pg;
	}

	public double getLtq() {
		return ltq;
	}

	public void setLtq(double ltq) {
		this.ltq = ltq;
	}

	public double getMp() {
		return mp;
	}

	public void setMp(double mp) {
		this.mp = mp;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public Integer getDgId() {
		return dgId;
	}

	public void setDgId(Integer dgId) {
		this.dgId = dgId;
	}

	public String getDgReqNo() {
		return dgReqNo;
	}

	public void setDgReqNo(String dgReqNo) {
		this.dgReqNo = dgReqNo;
	}

	public String getTatno() {
		return tatno;
	}

	public void setTatno(String tatno) {
		this.tatno = tatno;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public String getOuterPacking() {
		return outerPacking;
	}

	public void setOuterPacking(String outerPacking) {
		this.outerPacking = outerPacking;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getInnerPacking() {
		return innerPacking;
	}

	public void setInnerPacking(String innerPacking) {
		this.innerPacking = innerPacking;
	}

	public String getTestMarked() {
		return testMarked;
	}

	public void setTestMarked(String testMarked) {
		this.testMarked = testMarked;
	}

	public String getUnNo() {
		return unNo;
	}

	public void setUnNo(String unNo) {
		this.unNo = unNo;
	}

	public String getShippingName() {
		return shippingName;
	}

	public void setShippingName(String shippingName) {
		this.shippingName = shippingName;
	}

	public String getPackingGroup() {
		return packingGroup;
	}

	public void setPackingGroup(String packingGroup) {
		this.packingGroup = packingGroup;
	}

	public String getNetWeight() {
		return netWeight;
	}

	public void setNetWeight(String netWeight) {
		this.netWeight = netWeight;
	}

	public String getFlashPoint() {
		return flashPoint;
	}

	public void setFlashPoint(String flashPoint) {
		this.flashPoint = flashPoint;
	}

	public String getSubsidaryLevel() {
		return subsidaryLevel;
	}

	public void setSubsidaryLevel(String subsidaryLevel) {
		this.subsidaryLevel = subsidaryLevel;
	}

	public String getEmsMfagNo() {
		return emsMfagNo;
	}

	public void setEmsMfagNo(String emsMfagNo) {
		this.emsMfagNo = emsMfagNo;
	}

	public String getMarinePollutant() {
		return marinePollutant;
	}

	public void setMarinePollutant(String marinePollutant) {
		this.marinePollutant = marinePollutant;
	}

	public String getSolidLiquid() {
		return solidLiquid;
	}

	public void setSolidLiquid(String solidLiquid) {
		this.solidLiquid = solidLiquid;
	}

	public String getDrumCapacity() {
		return drumCapacity;
	}

	public void setDrumCapacity(String drumCapacity) {
		this.drumCapacity = drumCapacity;
	}

	public String getEmergencyContact() {
		return emergencyContact;
	}

	public void setEmergencyContact(String emergencyContact) {
		this.emergencyContact = emergencyContact;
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

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getReqDate() {
		return reqDate;
	}

	public void setReqDate(String reqDate) {
		this.reqDate = reqDate;
	}

	public String getReqBy() {
		return reqBy;
	}

	public void setReqBy(String reqBy) {
		this.reqBy = reqBy;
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

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getLimitedQty() {
		return limitedQty;
	}

	public void setLimitedQty(String limitedQty) {
		this.limitedQty = limitedQty;
	}

	public String getExceptedQty() {
		return exceptedQty;
	}

	public void setExceptedQty(String exceptedQty) {
		this.exceptedQty = exceptedQty;
	}

	public String getGrossWeight() {
		return grossWeight;
	}

	public void setGrossWeight(String grossWeight) {
		this.grossWeight = grossWeight;
	}

	public String getContainerSeq() {
		return containerSeq;
	}

	public void setContainerSeq(String containerSeq) {
		this.containerSeq = containerSeq;
	}

	public String getTechnicalName() {
		return technicalName;
	}

	public void setTechnicalName(String technicalName) {
		this.technicalName = technicalName;
	}

	public List<DangerousGoodsBean> getFiles() {
		return files;
	}

	public void setFiles(List<DangerousGoodsBean> files) {
		this.files = files;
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

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getApprovedDt() {
		return approvedDt;
	}

	public void setApprovedDt(String approvedDt) {
		this.approvedDt = approvedDt;
	}





}

