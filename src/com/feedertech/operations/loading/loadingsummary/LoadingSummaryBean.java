package com.feedertech.operations.loading.loadingsummary;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.UserRightsProperties;

@AuditLoggableType(tableName = "LOADING_SUMMARY", formCode = "F0079")
public class LoadingSummaryBean extends UserRightsProperties {

	private String id;
	private String text;
	private String portSeqid;
	private String buttonOperation;
	/**
	 * Booking request HDr
	 **/
	private String loadingId;
	private String loadingDate;
	private String sailingDate;
	private int countDays;
	private boolean defaultcheckBoxId;
	private String bookingReqId;
	private String bookDetailId;
	private String bookingDate;
	private String sectorId;
	private String rotationNo;
	private String transhipmentFlag;
	private String transhipmentdtlId;
	private String customer;
	private String mloshtname;
	

public String getMloshtname() {
		return mloshtname;
	}

	public void setMloshtname(String mloshtname) {
		this.mloshtname = mloshtname;
	}

public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}



	/*
 * requestforCorrection
 */
	private String  fromDate  ;
	private String  toDate  ;
	private String  requestCorr  ;
	private String 	adviceRemarks;
	private String 	approvRemarks;
	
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


     
	private String vessel;
	private String voyage;
	private String slotId;
	private String slotName;
	private String subSlotId;
	private String subSlot;
	/**
	 * Booking Reqst DTL
	 */

	private String mlo;
	private String mloName;
	private String pol;
	private String pod;
	private String portSequence;
	private String podSequence;
	private String pot;
	private String fpod;
	private String flag;
	private int m20;
	private int m40;
	private int m45;
	private int d20;
	private int d40;
	private int d45;
	private int r20;
	private int r40;
	private int OOG20;
	private int OOG40;
	private int rI20;
	private int rI40;
	private int mH40;
	private int DH40;
	private int rH40;
	private int dI20;
	private int dI40;
	
	private int dI45;
	
	private int mI20;
	private int mI40;
	
	private int odo20;
	private int odo40;
	private int oogi20;
	private int oogi40;
	
	private int im20;
	private int im40;
	private int flexi20;
	private int flexi40;
	private int total20;
	private int total40;
	private String column20;
	private String column40;
	private String columnWeight;
	private String columntotal;
	private String columnSlotLoss;
	private String approvedBy;
	private String approvedDt;
	private String modifiedBy;
	private String modifiedDt;
	private String unlockBy;
	private String unlockDt;
	private String blNo;
	private String noofContainers = "0";
	private String total = "0";
	private String special;

	private int totalTues;
	private double weight;
	private int oogslotLoss;
	private String REMARKS;
	private String woNumber;
	private String stack;
	private String invoiceTo;
	private String invoiceToName;
	private String imCharge;
	private String shipper;
	private String shipment;
	private String placeOfreceipt;
	private String freightToPaidAT;
	private boolean slotStatusFlag;
	private String bookingStatus;
	private String billingTerms;
	/**
	 * Correction
	 */
	private String correctionId;
	private String correctionremarks;
	private String correctionName;
	private double correctionCost;
	private String correctionInv;

	/**
	 * Total Moves
	 */
	private String exvoyage;
	private double totalMoves;
	private double totalLadenMoves;
	private double totalEmptyMoves;
	private double totalRefer;
	private double totaloogSlot;
	private double totalEmpty;

	/**
	 * @return the total
	 */
	public String getTotal() {
		return total;
	}

	/**
	 * @param total
	 *            the total to set
	 */
	public void setTotal(String total) {
		this.total = total;
	}

	/**
	 * @return the noofContainers
	 */
	public String getNoofContainers() {
		return noofContainers;
	}

	/**
	 * @param noofContainers
	 *            the noofContainers to set
	 */
	public void setNoofContainers(String noofContainers) {
		this.noofContainers = noofContainers;
	}

	/**
	 * @return the total20
	 */
	public int getTotal20() {
		return total20;
	}

	/**
	 * @param total20
	 *            the total20 to set
	 */
	public void setTotal20(int total20) {
		this.total20 = total20;
	}

	/**
	 * @return the total40
	 */
	public int getTotal40() {
		return total40;
	}

	/**
	 * @param total40
	 *            the total40 to set
	 */
	public void setTotal40(int total40) {
		this.total40 = total40;
	}

	/**
	 * @return the correctionId
	 */
	public String getCorrectionId() {
		return correctionId;
	}

	/**
	 * @param correctionId
	 *            the correctionId to set
	 */
	public void setCorrectionId(String correctionId) {
		this.correctionId = correctionId;
	}

	/**
	 * @return the correctionremarks
	 */
	public String getCorrectionremarks() {
		return correctionremarks;
	}

	/**
	 * @param correctionremarks
	 *            the correctionremarks to set
	 */
	public void setCorrectionremarks(String correctionremarks) {
		this.correctionremarks = correctionremarks;
	}

	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * @return the text
	 */
	public String getText() {
		return text;
	}

	/**
	 * @param text
	 *            the text to set
	 */
	public void setText(String text) {
		this.text = text;
	}

	/**
	 * @return the portSeqid
	 */
	public String getPortSeqid() {
		return portSeqid;
	}

	/**
	 * @param portSeqid
	 *            the portSeqid to set
	 */
	public void setPortSeqid(String portSeqid) {
		this.portSeqid = portSeqid;
	}

	/**
	 * @return the bookDetailId
	 */
	public String getBookDetailId() {
		return bookDetailId;
	}

	/**
	 * @param bookDetailId
	 *            the bookDetailId to set
	 */
	public void setBookDetailId(String bookDetailId) {
		this.bookDetailId = bookDetailId;
	}

	/**
	 * @return the bookingDate
	 */
	public String getBookingDate() {
		return bookingDate;
	}

	/**
	 * @param bookingDate
	 *            the bookingDate to set
	 */
	public void setBookingDate(String bookingDate) {
		this.bookingDate = bookingDate;
	}

	/**
	 * @return the sectorId
	 */
	public String getSectorId() {
		return sectorId;
	}

	/**
	 * @param sectorId
	 *            the sectorId to set
	 */
	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	/**
	 * @return the rotationNo
	 */
	public String getRotationNo() {
		return rotationNo;
	}

	/**
	 * @param rotationNo
	 *            the rotationNo to set
	 */
	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}

	/**
	 * @return the bookingReqId
	 */
	public String getBookingReqId() {
		return bookingReqId;
	}

	/**
	 * @param bookingReqId
	 *            the bookingReqId to set
	 */
	public void setBookingReqId(String bookingReqId) {
		this.bookingReqId = bookingReqId;
	}

	/**
	 * @return the transhipmentFlag
	 */
	public String getTranshipmentFlag() {
		return transhipmentFlag;
	}

	/**
	 * @param transhipmentFlag
	 *            the transhipmentFlag to set
	 */
	public void setTranshipmentFlag(String transhipmentFlag) {
		this.transhipmentFlag = transhipmentFlag;
	}

	/**
	 * @return the mlo
	 */
	@AuditLoggable(fieldName = "MLO", displayName = "MLO")
	public String getMlo() {
		return mlo;
	}

	/**
	 * @param mlo
	 *            the mlo to set
	 */
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	/**
	 * @return the pol
	 */
	@AuditLoggable(fieldName = "POL", displayName = "POL")
	public String getPol() {
		return pol;
	}

	/**
	 * @param pol
	 *            the pol to set
	 */
	public void setPol(String pol) {
		this.pol = pol;
	}

	/**
	 * @return the pod
	 */
	@AuditLoggable(fieldName = "POD", displayName = "POD")
	public String getPod() {
		return pod;
	}

	/**
	 * @param pod
	 *            the pod to set
	 */
	public void setPod(String pod) {
		this.pod = pod;
	}

	/**
	 * @return the m20
	 */
	@AuditLoggable(fieldName = "M20", displayName = "M20")
	public int getM20() {
		return m20;
	}

	/**
	 * @param m20
	 *            the m20 to set
	 */
	public void setM20(int m20) {
		this.m20 = m20;
	}

	/**
	 * @return the m40
	 */
	@AuditLoggable(fieldName = "M40", displayName = "M40")
	public int getM40() {
		return m40;
	}

	/**
	 * @param m40
	 *            the m40 to set
	 */
	public void setM40(int m40) {
		this.m40 = m40;
	}

	/**
	 * @return the m45
	 */
	@AuditLoggable(fieldName = "M45", displayName = "M45")
	public int getM45() {
		return m45;
	}

	/**
	 * @param m45
	 *            the m45 to set
	 */
	public void setM45(int m45) {
		this.m45 = m45;
	}

	/**
	 * @return the d20
	 */
	@AuditLoggable(fieldName = "D20", displayName = "D20")
	public int getD20() {
		return d20;
	}

	/**
	 * @param d20
	 *            the d20 to set
	 */
	public void setD20(int d20) {
		this.d20 = d20;
	}

	/**
	 * @return the d40
	 */
	@AuditLoggable(fieldName = "D40", displayName = "D40")
	public int getD40() {
		return d40;
	}

	/**
	 * @param d40
	 *            the d40 to set
	 */
	public void setD40(int d40) {
		this.d40 = d40;
	}

	/**
	 * @return the d45
	 */
	@AuditLoggable(fieldName = "D45", displayName = "D45")
	public int getD45() {
		return d45;
	}

	/**
	 * @param d45
	 *            the d45 to set
	 */
	public void setD45(int d45) {
		this.d45 = d45;
	}

	/**
	 * @return the r20
	 */
	@AuditLoggable(fieldName = "R20", displayName = "R20")
	public int getR20() {
		return r20;
	}

	/**
	 * @param r20
	 *            the r20 to set
	 */
	public void setR20(int r20) {
		this.r20 = r20;
	}

	/**
	 * @return the r40
	 */
	@AuditLoggable(fieldName = "R40", displayName = "R40")
	public int getR40() {
		return r40;
	}

	/**
	 * @param r40
	 *            the r40 to set
	 */
	public void setR40(int r40) {
		this.r40 = r40;
	}

	/**
	 * @return the oOG20
	 */
	@AuditLoggable(fieldName = "OOG20", displayName = "OOG20")
	public int getOOG20() {
		return OOG20;
	}

	/**
	 * @param oOG20
	 *            the oOG20 to set
	 */
	public void setOOG20(int oOG20) {
		OOG20 = oOG20;
	}

	/**
	 * @return the oOG40
	 */

	@AuditLoggable(fieldName = "OOG40", displayName = "OOG40")
	public int getOOG40() {
		return OOG40;
	}

	/**
	 * @param oOG40
	 *            the oOG40 to set
	 */

	public void setOOG40(int oOG40) {
		OOG40 = oOG40;
	}

	/**
	 * @return the rI20
	 */
	@AuditLoggable(fieldName = "RI20", displayName = "RI20")
	public int getrI20() {
		return rI20;
	}

	/**
	 * @param rI20
	 *            the rI20 to set
	 */
	public void setrI20(int rI20) {
		this.rI20 = rI20;
	}

	/**
	 * @return the rI40
	 */
	@AuditLoggable(fieldName = "RI40", displayName = "RI40")
	public int getrI40() {
		return rI40;
	}

	/**
	 * @param rI40
	 *            the rI40 to set
	 */
	public void setrI40(int rI40) {
		this.rI40 = rI40;
	}

	/**
	 * @return the mH40
	 */
	@AuditLoggable(fieldName = "MH40", displayName = "MH40")
	public int getmH40() {
		return mH40;
	}

	/**
	 * @param mH40
	 *            the mH40 to set
	 */
	public void setmH40(int mH40) {
		this.mH40 = mH40;
	}

	/**
	 * @return the dH40
	 */
	@AuditLoggable(fieldName = "DH40", displayName = "DH40")
	public int getDH40() {
		return DH40;
	}

	/**
	 * @param dH40
	 *            the dH40 to set
	 */
	public void setDH40(int dH40) {
		DH40 = dH40;
	}

	/**
	 * @return the rH40
	 */
	@AuditLoggable(fieldName = "RH40", displayName = "RH40")
	public int getrH40() {
		return rH40;
	}

	/**
	 * @param rH40
	 *            the rH40 to set
	 */
	public void setrH40(int rH40) {
		this.rH40 = rH40;
	}

	/**
	 * @return the dI20
	 */
	@AuditLoggable(fieldName = "DI20", displayName = "DI20")
	public int getdI20() {
		return dI20;
	}

	/**
	 * @param dI20
	 *            the dI20 to set
	 */
	public void setdI20(int dI20) {
		this.dI20 = dI20;
	}

	/**
	 * @return the dI40
	 */
	@AuditLoggable(fieldName = "DI40", displayName = "DI40")
	public int getdI40() {
		return dI40;
	}

	/**
	 * @param dI40
	 *            the dI40 to set
	 */
	public void setdI40(int dI40) {
		this.dI40 = dI40;
	}

	/**
	 * @return the mI20
	 */
	@AuditLoggable(fieldName = "MI20", displayName = "MI20")
	public int getmI20() {
		return mI20;
	}

	/**
	 * @param mI20
	 *            the mI20 to set
	 */
	public void setmI20(int mI20) {
		this.mI20 = mI20;
	}

	/**
	 * @return the mI40
	 */
	@AuditLoggable(fieldName = "MI40", displayName = "MI40")
	public int getmI40() {
		return mI40;
	}

	/**
	 * @param mI40
	 *            the mI40 to set
	 */
	public void setmI40(int mI40) {
		this.mI40 = mI40;
	}

	/**
	 * @return the im20
	 */
	@AuditLoggable(fieldName = "IMCO20", displayName = "IMCO20")
	public int getIm20() {
		return im20;
	}

	/**
	 * @param im20
	 *            the im20 to set
	 */
	public void setIm20(int im20) {
		this.im20 = im20;
	}

	/**
	 * @return the im40
	 */
	@AuditLoggable(fieldName = "IMCO40", displayName = "IMCO40")
	public int getIm40() {
		return im40;
	}

	/**
	 * @param im40
	 *            the im40 to set
	 */
	public void setIm40(int im40) {
		this.im40 = im40;
	}

	/**
	 * @return the flexi20
	 */
	@AuditLoggable(fieldName = "FLEXI20", displayName = "FLEXI20")
	public int getFlexi20() {
		return flexi20;
	}

	/**
	 * @param flexi20
	 *            the flexi20 to set
	 */
	public void setFlexi20(int flexi20) {
		this.flexi20 = flexi20;
	}

	/**
	 * @return the flexi40
	 */
	@AuditLoggable(fieldName = "FLEXI40", displayName = "FLEXI40")
	public int getFlexi40() {
		return flexi40;
	}

	/**
	 * @param flexi40
	 *            the flexi40 to set
	 */
	public void setFlexi40(int flexi40) {
		this.flexi40 = flexi40;
	}

	/**
	 * @return the woNumber
	 */
	@AuditLoggable(fieldName = "W0", displayName = "W0")
	public String getWoNumber() {
		return woNumber;
	}

	/**
	 * @param woNumber
	 *            the woNumber to set
	 */

	public void setWoNumber(String woNumber) {
		this.woNumber = woNumber;
	}

	/**
	 * @return the totalTues
	 */
	@AuditLoggable(fieldName = "TOT", displayName = "TOT")
	public int getTotalTues() {
		return totalTues;
	}

	/**
	 * @param totalTues
	 *            the totalTues to set
	 */
	public void setTotalTues(int totalTues) {
		this.totalTues = totalTues;
	}

	/**
	 * @return the weight
	 */
	@AuditLoggable(fieldName = "WEIGHT", displayName = "WEIGHT")
	public double getWeight() {
		return weight;
	}

	/**
	 * @param weight
	 *            the weight to set
	 */
	public void setWeight(double weight) {
		this.weight = weight;
	}

	/**
	 * @return the rEMARKS
	 */
	@AuditLoggable(fieldName = "REMARKS", displayName = "REMARKS")
	public String getREMARKS() {
		return REMARKS;
	}

	/**
	 * @return the oogslotLoss
	 */

	@AuditLoggable(fieldName = "SLOT LOSS", displayName = "SLOT LOSS")
	public int getOogslotLoss() {
		return oogslotLoss;
	}

	/**
	 * @param oogslotLoss
	 *            the oogslotLoss to set
	 */
	public void setOogslotLoss(int oogslotLoss) {
		this.oogslotLoss = oogslotLoss;
	}

	/**
	 * @param rEMARKS
	 *            the rEMARKS to set
	 */
	public void setREMARKS(String rEMARKS) {
		REMARKS = rEMARKS;
	}

	/**
	 * @return the stack
	 */
	@AuditLoggable(fieldName = "STACK", displayName = "STACK")
	public String getStack() {
		return stack;
	}

	/**
	 * @param stack
	 *            the stack to set
	 */

	public void setStack(String stack) {
		this.stack = stack;
	}

	/**
	 * @return the invoiceTo
	 */
	public String getInvoiceTo() {
		return invoiceTo;
	}

	/**
	 * @param invoiceTo
	 *            the invoiceTo to set
	 */
	public void setInvoiceTo(String invoiceTo) {
		this.invoiceTo = invoiceTo;
	}

	/**
	 * @return the imCharge
	 */
	public String getImCharge() {
		return imCharge;
	}

	/**
	 * @param imCharge
	 *            the imCharge to set
	 */
	public void setImCharge(String imCharge) {
		this.imCharge = imCharge;
	}

	/**
	 * @return the shipment
	 */
	@AuditLoggable(fieldName = "SHIPMENT", displayName = "SHIPMENT")
	public String getShipment() {
		return shipment;
	}

	/**
	 * @param shipment
	 *            the shipment to set
	 */
	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	/**
	 * @return the apprvdBy
	 */

	/**
	 * @return the mloName
	 */
	public String getMloName() {
		return mloName;
	}

	/**
	 * @param mloName
	 *            the mloName to set
	 */
	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	/**
	 * @return the defaultcheckBoxId
	 */
	public boolean getDefaultcheckBoxId() {
		return defaultcheckBoxId;
	}

	/**
	 * @param defaultcheckBoxId
	 *            the defaultcheckBoxId to set
	 */
	public void setDefaultcheckBoxId(boolean defaultcheckBoxId) {
		this.defaultcheckBoxId = defaultcheckBoxId;
	}

	/**
	 * @return the sailingDate
	 */
	@AuditLoggable(fieldName = "SAILING DT", displayName = "SAILING DT")
	public String getSailingDate() {
		return sailingDate;
	}

	/**
	 * @param sailingDate
	 *            the sailingDate to set
	 */
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	/**
	 * @return the countDays
	 */
	public int getCountDays() {
		return countDays;
	}

	/**
	 * @param countDays
	 *            the countDays to set
	 */
	public void setCountDays(int countDays) {
		this.countDays = countDays;
	}

	/**
	 * @return the pot
	 */
	public String getPot() {
		return pot;
	}

	/**
	 * @param pot
	 *            the pot to set
	 */
	public void setPot(String pot) {
		this.pot = pot;
	}

	/**
	 * @return the flag
	 */
	public String getFlag() {
		return flag;
	}

	/**
	 * @param flag
	 *            the flag to set
	 */
	public void setFlag(String flag) {
		this.flag = flag;
	}

	/**
	 * @return the loadingId
	 */
	public String getLoadingId() {
		return loadingId;
	}

	/**
	 * @param loadingId
	 *            the loadingId to set
	 */
	public void setLoadingId(String loadingId) {
		this.loadingId = loadingId;
	}

	/**
	 * @return the loadingDate
	 */
	public String getLoadingDate() {
		return loadingDate;
	}

	/**
	 * @param loadingDate
	 *            the loadingDate to set
	 */
	public void setLoadingDate(String loadingDate) {
		this.loadingDate = loadingDate;
	}

	/**
	 * @return the vessel
	 */
	public String getVessel() {
		return vessel;
	}

	/**
	 * @param vessel
	 *            the vessel to set
	 */
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	/**
	 * @return the voyage
	 */
	@AuditLoggable(fieldName = "VOYAGE", displayName = "VOYAGE")
	public String getVoyage() {
		return voyage;
	}

	/**
	 * @param voyage
	 *            the voyage to set
	 */
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	/**
	 * @return the fpod
	 */
	@AuditLoggable(fieldName = "FPOD", displayName = "FPOD")
	public String getFpod() {
		return fpod;
	}

	/**
	 * @param fpod
	 *            the fpod to set
	 */
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	/**
	 * @return the shipper
	 */
	public String getShipper() {
		return shipper;
	}

	/**
	 * @param shipper
	 *            the shipper to set
	 */
	public void setShipper(String shipper) {
		this.shipper = shipper;
	}

	/**
	 * @return the placeOfreceipt
	 */
	public String getPlaceOfreceipt() {
		return placeOfreceipt;
	}

	/**
	 * @param placeOfreceipt
	 *            the placeOfreceipt to set
	 */
	public void setPlaceOfreceipt(String placeOfreceipt) {
		this.placeOfreceipt = placeOfreceipt;
	}

	/**
	 * @return the freightToPaidAT
	 */
	public String getFreightToPaidAT() {
		return freightToPaidAT;
	}

	/**
	 * @param freightToPaidAT
	 *            the freightToPaidAT to set
	 */
	public void setFreightToPaidAT(String freightToPaidAT) {
		this.freightToPaidAT = freightToPaidAT;
	}

	/**
	 * @return the buttonOperation
	 */
	public String getButtonOperation() {
		return buttonOperation;
	}

	/**
	 * @param buttonOperation
	 *            the buttonOperation to set
	 */
	public void setButtonOperation(String buttonOperation) {
		this.buttonOperation = buttonOperation;
	}

	/**
	 * @return the correctionName
	 */
	public String getCorrectionName() {
		return correctionName;
	}

	/**
	 * @param correctionName
	 *            the correctionName to set
	 */
	public void setCorrectionName(String correctionName) {
		this.correctionName = correctionName;
	}

	/**
	 * @return the slotId
	 */
	public String getSlotId() {
		return slotId;
	}

	/**
	 * @param slotId
	 *            the slotId to set
	 */
	public void setSlotId(String slotId) {
		this.slotId = slotId;
	}

	/**
	 * @return the slotName
	 */
	public String getSlotName() {
		return slotName;
	}

	/**
	 * @param slotName
	 *            the slotName to set
	 */
	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}

	/**
	 * @return the podSequence
	 */
	public String getPodSequence() {
		return podSequence;
	}

	/**
	 * @param podSequence
	 *            the podSequence to set
	 */
	public void setPodSequence(String podSequence) {
		this.podSequence = podSequence;
	}

	/**
	 * @return the column20
	 */
	public String getColumn20() {
		return column20;
	}

	/**
	 * @param column20
	 *            the column20 to set
	 */
	public void setColumn20(String column20) {
		this.column20 = column20;
	}

	/**
	 * @return the column40
	 */
	public String getColumn40() {
		return column40;
	}

	/**
	 * @param column40
	 *            the column40 to set
	 */
	public void setColumn40(String column40) {
		this.column40 = column40;
	}

	/**
	 * @return the columnWeight
	 */
	public String getColumnWeight() {
		return columnWeight;
	}

	/**
	 * @param columnWeight
	 *            the columnWeight to set
	 */
	public void setColumnWeight(String columnWeight) {
		this.columnWeight = columnWeight;
	}

	/**
	 * @return the columntotal
	 */
	public String getColumntotal() {
		return columntotal;
	}

	/**
	 * @param columntotal
	 *            the columntotal to set
	 */
	public void setColumntotal(String columntotal) {
		this.columntotal = columntotal;
	}

	/**
	 * @return the approvedBy
	 */
	@AuditLoggable(fieldName = "Approved By", displayName = "Approved By")
	public String getApprovedBy() {
		return approvedBy;
	}

	/**
	 * @param approvedBy
	 *            the approvedBy to set
	 */
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	/**
	 * @return the modifiedBy
	 */
	@AuditLoggable(fieldName = "Modified By", displayName = "Modified By")
	public String getModifiedBy() {
		return modifiedBy;
	}

	/**
	 * @param modifiedBy
	 *            the modifiedBy to set
	 */
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	/**
	 * @return the unlockBy
	 */
	@AuditLoggable(fieldName = "Unlock By", displayName = "Unlock By")
	public String getUnlockBy() {
		return unlockBy;
	}

	/**
	 * @param unlockBy
	 *            the unlockBy to set
	 */
	public void setUnlockBy(String unlockBy) {
		this.unlockBy = unlockBy;
	}

	/**
	 * @return the columnSlotLoss
	 */
	public String getColumnSlotLoss() {
		return columnSlotLoss;
	}

	/**
	 * @param columnSlotLoss
	 *            the columnSlotLoss to set
	 */
	public void setColumnSlotLoss(String columnSlotLoss) {
		this.columnSlotLoss = columnSlotLoss;
	}

	/**
	 * @return the blNo
	 */
	public String getBlNo() {
		return blNo;
	}

	/**
	 * @param blNo
	 *            the blNo to set
	 */
	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	/**
	 * @return the approvedDt
	 */
	@AuditLoggable(fieldName = "Approved DT", displayName = "Approved DT")
	public String getApprovedDt() {
		return approvedDt;
	}

	/**
	 * @param approvedDt
	 *            the approvedDt to set
	 */
	public void setApprovedDt(String approvedDt) {
		this.approvedDt = approvedDt;
	}

	/**
	 * @return the portSequence
	 */
	public String getPortSequence() {
		return portSequence;
	}

	/**
	 * @param portSequence
	 *            the portSequence to set
	 */
	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

	/**
	 * @return the subSlot
	 */
	public String getSubSlot() {
		return subSlot;
	}

	/**
	 * @param subSlot
	 *            the subSlot to set
	 */
	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

	/**
	 * @return the subSlotId
	 */
	public String getSubSlotId() {
		return subSlotId;
	}

	/**
	 * @param subSlotId
	 *            the subSlotId to set
	 */
	public void setSubSlotId(String subSlotId) {
		this.subSlotId = subSlotId;
	}

	/**
	 * @return the totalMoves
	 */
	public double getTotalMoves() {
		return totalMoves;
	}

	/**
	 * @param totalMoves
	 *            the totalMoves to set
	 */
	public void setTotalMoves(double totalMoves) {
		this.totalMoves = totalMoves;
	}

	/**
	 * @return the totalLadenMoves
	 */
	public double getTotalLadenMoves() {
		return totalLadenMoves;
	}

	/**
	 * @param totalLadenMoves
	 *            the totalLadenMoves to set
	 */
	public void setTotalLadenMoves(double totalLadenMoves) {
		this.totalLadenMoves = totalLadenMoves;
	}

	/**
	 * @return the totalEmptyMoves
	 */
	public double getTotalEmptyMoves() {
		return totalEmptyMoves;
	}

	/**
	 * @param totalEmptyMoves
	 *            the totalEmptyMoves to set
	 */
	public void setTotalEmptyMoves(double totalEmptyMoves) {
		this.totalEmptyMoves = totalEmptyMoves;
	}

	/**
	 * @return the totalRefer
	 */
	public double getTotalRefer() {
		return totalRefer;
	}

	/**
	 * @param totalRefer
	 *            the totalRefer to set
	 */
	public void setTotalRefer(double totalRefer) {
		this.totalRefer = totalRefer;
	}

	/**
	 * @return the totaloogSlot
	 */
	public double getTotaloogSlot() {
		return totaloogSlot;
	}

	/**
	 * @param totaloogSlot
	 *            the totaloogSlot to set
	 */
	public void setTotaloogSlot(double totaloogSlot) {
		this.totaloogSlot = totaloogSlot;
	}

	/**
	 * @return the totalEmpty
	 */
	public double getTotalEmpty() {
		return totalEmpty;
	}

	/**
	 * @param totalEmpty
	 *            the totalEmpty to set
	 */
	public void setTotalEmpty(double totalEmpty) {
		this.totalEmpty = totalEmpty;
	}

	/**
	 * @return the slotStatusFlag
	 */
	public boolean getSlotStatusFlag() {
		return slotStatusFlag;
	}

	/**
	 * @param slotStatusFlag
	 *            the slotStatusFlag to set
	 */
	public void setSlotStatusFlag(boolean slotStatusFlag) {
		this.slotStatusFlag = slotStatusFlag;
	}

	/**
	 * @return the special
	 */
	@AuditLoggable(fieldName = "SPECIAL", displayName = "SPECIAL")
	public String getSpecial() {
		return special;
	}

	/**
	 * @param special
	 *            the special to set
	 */
	public void setSpecial(String special) {
		this.special = special;
	}

	/**
	 * @return the transhipmentdtlId
	 */
	public String getTranshipmentdtlId() {
		return transhipmentdtlId;
	}

	/**
	 * @param transhipmentdtlId
	 *            the transhipmentdtlId to set
	 */
	public void setTranshipmentdtlId(String transhipmentdtlId) {
		this.transhipmentdtlId = transhipmentdtlId;
	}

	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	public String getBookingStatus() {
		return bookingStatus;
	}

	public void setBookingStatus(String bookingStatus) {
		this.bookingStatus = bookingStatus;
	}

	@AuditLoggable(fieldName = "Modified DT", displayName = "Modified DT")
	public String getModifiedDt() {
		return modifiedDt;
	}

	public void setModifiedDt(String modifiedDt) {
		this.modifiedDt = modifiedDt;
	}

	@AuditLoggable(fieldName = "Unlock DT", displayName = "Unlock DT")
	public String getUnlockDt() {
		return unlockDt;
	}

	public void setUnlockDt(String unlockDt) {
		this.unlockDt = unlockDt;
	}

	public double getCorrectionCost() {
		return correctionCost;
	}

	public void setCorrectionCost(double correctionCost) {
		this.correctionCost = correctionCost;
	}

	public String getCorrectionInv() {
		return correctionInv;
	}

	public void setCorrectionInv(String correctionInv) {
		this.correctionInv = correctionInv;
	}

	public String getInvoiceToName() {
		return invoiceToName;
	}

	public void setInvoiceToName(String invoiceToName) {
		this.invoiceToName = invoiceToName;
	}

	public int getdI45() {
		return dI45;
	}

	public void setdI45(int dI45) {
		this.dI45 = dI45;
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

	public String getBillingTerms() {
		return billingTerms;
	}

	public void setBillingTerms(String billingTerms) {
		this.billingTerms = billingTerms;
	}
	
	

}