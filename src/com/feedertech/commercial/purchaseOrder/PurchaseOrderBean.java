package com.feedertech.commercial.purchaseOrder;

import java.util.List;

import com.feedertech.commercial.bunkerRate.BunkerRateBean;
import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "po_bunker_supplied_dtl", formCode = "F0130")
public class PurchaseOrderBean {

	private String number;
	private String bndNo;
	private String surveyorFee;
	private String marketRate;
	private String bunkerConf;
	private String supplierName;
	private String vessel;
	private String voyage;
	private String supplierDate;
	private String port;
	private double foQty;
	private double goQty;
	private double foPrice;
	private double goPrice;
	private double foValue;
	private double goValue;
	private String bargingFees;
	private double totalBunkerValue;
	private String remarks;
	private String verifyRemarks;
	private String verifyFlag;
	private String purchaseOrderNo;
	private double totalBunkerQty;
	private String contactPerson;
	private String telephoneNo;
	private String faxNo;
	private String address;
	private List<PurchaseOrderBean> purchaseTable;
	private String typeOfFuel;
	private double qtyReq;
	private String grade;
	private double amountUnit;
	private double qtyNominated;
	private double qtySupplied;
	private double marketRateDtl;
	private double amount;
	private String requestNo;
	private String bwPlattsPort;
	private String vesselId;
	private String id;
	private String text;
	private String supplierCode;
	private String dueDate;
	private String modifyBy;
	private String bunkerQuotId;
	private String currencyCode;
	private double exgRate;
	private String supplyDate;
	private String supplyDateto;
	private String bunkerId;
	private String bunkerName;
	private double totalBargingFee;
	private double totalMiscelAmount;
	private double totalCreditAmount;
	private String msg;
	private boolean cancelStatus;
	private String crtBy;
	private String crtDate;
	private String modifiedBy;
	private String modifiedDate;
	private String companyCode;
	private double price;
	private String journalVoucherNo;
	private String gradeType;
	private double supplyQty;
	private String bunkerTypeId;
	private String physicalSupplier;
	private String mailId;
	private String eStatus;
	private String dueDays;
	private String invoiceNo;
	private String nominationDate;
	private String bunkerNo;
	private String quantity;
	private String verifyview;
	private double surveyorFees;
	private String type;
	private double foquantity;
	private double goquantity;
	private double vlsfoquantity;
	private double lsmgoquantity;
	private double quantityNew;
	private double quantityNomin;
	private String creditNo;
	private String portSubField;

	private double lsgoQty;
	private double hsfoQty;
	private double lsgoValue;
	private double hsfoValue;
	private double vlsfoValue;
	private double vlsfoQty;
	private double lsfoQty;
	private double lsfoValue;
	private String message;
	private boolean success;
	private String bunkerSurveyNo;
	private String filename;
	private String filepath;
	private List<PurchaseOrderBean> files;
	private String puchaseInvoiceNo;
	private String purchaseDraftNo;
	private String verifiedBy;
	private double initial;
	
	private String phySupplier;
	private String bunkerLabInvConfNo;
	
	private String vesselEmailID;

	private List<PurchaseOrderBunkerDtlBean> purchaseOrderBunkDtlBean;	 
	private List<PurchaseOrderBean> uploadfiles;
	private List<PurchaseOrderBean> fileList;




	public List<PurchaseOrderBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<PurchaseOrderBean> fileList) {
		this.fileList = fileList;
	}

	public List<PurchaseOrderBean> getUploadfiles() {
		return uploadfiles;
	}

	public void setUploadfiles(List<PurchaseOrderBean> uploadfiles) {
		this.uploadfiles = uploadfiles;
	}

	private String pointOne;
	private String pointTwo;
	private String pointThree;
	private String pointFour;
	private String pointFive;
	private String pointSix;
	private String pointSeven;
	private String pointEight;
	private String pointNine;
	private String pointTen;
	private String createdBy;
	private Integer feedbackMailCount;
	private Integer feedbackSubmitCount;
	private String approvedBy;
	private String feedbackMailDate;
	private String feedbackMailSentBy;
	private String barge;
	private String captName;
	private String captRank;
	private Integer totalRating;
	private Integer averageRating;
	
	
	
	public double getVlsfoquantity() {
		return vlsfoquantity;
	}

	public void setVlsfoquantity(double vlsfoquantity) {
		this.vlsfoquantity = vlsfoquantity;
	}

	public double getLsmgoquantity() {
		return lsmgoquantity;
	}

	public void setLsmgoquantity(double lsmgoquantity) {
		this.lsmgoquantity = lsmgoquantity;
	}

	public Integer getTotalRating() {
		return totalRating;
	}

	public void setTotalRating(Integer totalRating) {
		this.totalRating = totalRating;
	}

	public Integer getAverageRating() {
		return averageRating;
	}

	public void setAverageRating(Integer averageRating) {
		this.averageRating = averageRating;
	}

	public String getBarge() {
		return barge;
	}

	public void setBarge(String barge) {
		this.barge = barge;
	}

	public String getCaptName() {
		return captName;
	}

	public void setCaptName(String captName) {
		this.captName = captName;
	}

	public String getCaptRank() {
		return captRank;
	}

	public void setCaptRank(String captRank) {
		this.captRank = captRank;
	}

	public String getFeedbackMailDate() {
		return feedbackMailDate;
	}

	public void setFeedbackMailDate(String feedbackMailDate) {
		this.feedbackMailDate = feedbackMailDate;
	}

	public String getFeedbackMailSentBy() {
		return feedbackMailSentBy;
	}

	public void setFeedbackMailSentBy(String feedbackMailSentBy) {
		this.feedbackMailSentBy = feedbackMailSentBy;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public Integer getFeedbackSubmitCount() {
		return feedbackSubmitCount;
	}

	public void setFeedbackSubmitCount(Integer feedbackSubmitCount) {
		this.feedbackSubmitCount = feedbackSubmitCount;
	}

	public Integer getFeedbackMailCount() {
		return feedbackMailCount;
	}

	public void setFeedbackMailCount(Integer feedbackMailCount) {
		this.feedbackMailCount = feedbackMailCount;
	}

	public String getPointOne() {
		return pointOne;
	}

	public void setPointOne(String pointOne) {
		this.pointOne = pointOne;
	}

	public String getPointTwo() {
		return pointTwo;
	}

	public void setPointTwo(String pointTwo) {
		this.pointTwo = pointTwo;
	}

	public String getPointThree() {
		return pointThree;
	}

	public void setPointThree(String pointThree) {
		this.pointThree = pointThree;
	}

	public String getPointFour() {
		return pointFour;
	}

	public void setPointFour(String pointFour) {
		this.pointFour = pointFour;
	}

	public String getPointFive() {
		return pointFive;
	}

	public void setPointFive(String pointFive) {
		this.pointFive = pointFive;
	}

	public String getPointSix() {
		return pointSix;
	}

	public void setPointSix(String pointSix) {
		this.pointSix = pointSix;
	}

	public String getPointSeven() {
		return pointSeven;
	}

	public void setPointSeven(String pointSeven) {
		this.pointSeven = pointSeven;
	}

	public String getPointEight() {
		return pointEight;
	}

	public String getPointNine() {
		return pointNine;
	}

	public void setPointNine(String pointNine) {
		this.pointNine = pointNine;
	}

	public String getPointTen() {
		return pointTen;
	}

	public void setPointTen(String pointTen) {
		this.pointTen = pointTen;
	}

	public void setPointEight(String pointEight) {
		this.pointEight = pointEight;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getVesselEmailID() {
		return vesselEmailID;
	}

	public void setVesselEmailID(String vesselEmailID) {
		this.vesselEmailID = vesselEmailID;
	}

	public double getMarketRateDtl() {
		return marketRateDtl;
	}

	public void setMarketRateDtl(double marketRateDtl) {
		this.marketRateDtl = marketRateDtl;
	}

	public String getBwPlattsPort() {
		return bwPlattsPort;
	}

	public void setBwPlattsPort(String bwPlattsPort) {
		this.bwPlattsPort = bwPlattsPort;
	}

	public double getTotalMiscelAmount() {
		return totalMiscelAmount;
	}

	public void setTotalMiscelAmount(double totalMiscelAmount) {
		this.totalMiscelAmount = totalMiscelAmount;
	}

	public double getTotalCreditAmount() {
		return totalCreditAmount;
	}

	public void setTotalCreditAmount(double totalCreditAmount) {
		this.totalCreditAmount = totalCreditAmount;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getPortSubField() {
		return portSubField;
	}

	public void setPortSubField(String portSubField) {
		this.portSubField = portSubField;
	}

	public String getCreditNo() {
		return creditNo;
	}

	public void setCreditNo(String creditNo) {
		this.creditNo = creditNo;
	}
	
	public List<PurchaseOrderBunkerDtlBean> getPurchaseOrderBunkDtlBean() {
		return purchaseOrderBunkDtlBean;
	}

	public void setPurchaseOrderBunkDtlBean(List<PurchaseOrderBunkerDtlBean> purchaseOrderBunkDtlBean) {
		this.purchaseOrderBunkDtlBean = purchaseOrderBunkDtlBean;
	}

	public String getBunkerLabInvConfNo() {
		return bunkerLabInvConfNo;
	}

	public void setBunkerLabInvConfNo(String bunkerLabInvConfNo) {
		this.bunkerLabInvConfNo = bunkerLabInvConfNo;
	}

	public String getPhySupplier() {
		return phySupplier;
	}

	public void setPhySupplier(String phySupplier) {
		this.phySupplier = phySupplier;
	}

	public double getInitial() {
		return initial;
	}

	public void setInitial(double initial) {
		this.initial = initial;
	}

	public double getQuantityNomin() {
		return quantityNomin;
	}

	public void setQuantityNomin(double quantityNomin) {
		this.quantityNomin = quantityNomin;
	}

	public double getQuantityNew() {
		return quantityNew;
	}

	public void setQuantityNew(double quantityNew) {
		this.quantityNew = quantityNew;
	}

	public String getVerifiedBy() {
		return verifiedBy;
	}

	public void setVerifiedBy(String verifiedBy) {
		this.verifiedBy = verifiedBy;
	}

	public String getBunkerName() {
		return bunkerName;
	}

	public void setBunkerName(String bunkerName) {
		this.bunkerName = bunkerName;
	}

	public String getBndNo() {
		return bndNo;
	}

	public void setBndNo(String bndNo) {
		this.bndNo = bndNo;
	}

	public String getPuchaseInvoiceNo() {
		return puchaseInvoiceNo;
	}

	public void setPuchaseInvoiceNo(String puchaseInvoiceNo) {
		this.puchaseInvoiceNo = puchaseInvoiceNo;
	}

	public String getPurchaseDraftNo() {
		return purchaseDraftNo;
	}

	public void setPurchaseDraftNo(String purchaseDraftNo) {
		this.purchaseDraftNo = purchaseDraftNo;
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

	public List<PurchaseOrderBean> getFiles() {
		return files;
	}

	public void setFiles(List<PurchaseOrderBean> files) {
		this.files = files;
	}

	public String getBunkerSurveyNo() {
		return bunkerSurveyNo;
	}

	public void setBunkerSurveyNo(String bunkerSurveyNo) {
		this.bunkerSurveyNo = bunkerSurveyNo;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public double getLsfoQty() {
		return lsfoQty;
	}

	public void setLsfoQty(double lsfoQty) {
		this.lsfoQty = lsfoQty;
	}

	public double getLsfoValue() {
		return lsfoValue;
	}

	public void setLsfoValue(double lsfoValue) {
		this.lsfoValue = lsfoValue;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public double getSurveyorFees() {
		return surveyorFees;
	}

	public void setSurveyorFees(double surveyorFees) {
		this.surveyorFees = surveyorFees;
	}

	public String getVerifyview() {
		return verifyview;
	}

	public void setVerifyview(String verifyview) {
		this.verifyview = verifyview;
	}

	public String getType() {
		return type;
	}

	public String getBunkerNo() {
		return bunkerNo;
	}

	public void setBunkerNo(String bunkerNo) {
		this.bunkerNo = bunkerNo;
	}

	public String getSurveyorFee() {
		return surveyorFee;
	}

	public void setSurveyorFee(String surveyorFee) {
		this.surveyorFee = surveyorFee;
	}

	public void setType(String type) {
		this.type = type;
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

	public String getBunkerConf() {
		return bunkerConf;
	}

	public void setBunkerConf(String bunkerConf) {
		this.bunkerConf = bunkerConf;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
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

	public String getSupplierDate() {
		return supplierDate;
	}

	public void setSupplierDate(String supplierDate) {
		this.supplierDate = supplierDate;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public double getFoQty() {
		return foQty;
	}

	public void setFoQty(double foQty) {
		this.foQty = foQty;
	}

	public double getGoQty() {
		return goQty;
	}

	public void setGoQty(double goQty) {
		this.goQty = goQty;
	}

	public double getFoPrice() {
		return foPrice;
	}

	public void setFoPrice(double foPrice) {
		this.foPrice = foPrice;
	}

	public double getGoPrice() {
		return goPrice;
	}

	public void setGoPrice(double goPrice) {
		this.goPrice = goPrice;
	}

	public double getFoValue() {
		return foValue;
	}

	public void setFoValue(double foValue) {
		this.foValue = foValue;
	}

	public double getGoValue() {
		return goValue;
	}

	public void setGoValue(double goValue) {
		this.goValue = goValue;
	}

	public String getBargingFees() {
		return bargingFees;
	}

	public void setBargingFees(String bargingFees) {
		this.bargingFees = bargingFees;
	}

	public double getTotalBunkerValue() {
		return totalBunkerValue;
	}

	public void setTotalBunkerValue(double totalBunkerValue) {
		this.totalBunkerValue = totalBunkerValue;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getVerifyRemarks() {
		return verifyRemarks;
	}

	public void setVerifyRemarks(String verifyRemarks) {
		this.verifyRemarks = verifyRemarks;
	}

	public String getVerifyFlag() {
		return verifyFlag;
	}

	public void setVerifyFlag(String verifyFlag) {
		this.verifyFlag = verifyFlag;
	}

	public String getPurchaseOrderNo() {
		return purchaseOrderNo;
	}

	public void setPurchaseOrderNo(String purchaseOrderNo) {
		this.purchaseOrderNo = purchaseOrderNo;
	}

	public double getTotalBunkerQty() {
		return totalBunkerQty;
	}

	public void setTotalBunkerQty(double totalBunkerQty) {
		this.totalBunkerQty = totalBunkerQty;
	}

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getTelephoneNo() {
		return telephoneNo;
	}

	public void setTelephoneNo(String telephoneNo) {
		this.telephoneNo = telephoneNo;
	}

	public String getFaxNo() {
		return faxNo;
	}

	public void setFaxNo(String faxNo) {
		this.faxNo = faxNo;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<PurchaseOrderBean> getPurchaseTable() {
		return purchaseTable;
	}

	public void setPurchaseTable(List<PurchaseOrderBean> purchaseTable) {
		this.purchaseTable = purchaseTable;
	}

	public String getTypeOfFuel() {
		return typeOfFuel;
	}

	public void setTypeOfFuel(String typeOfFuel) {
		this.typeOfFuel = typeOfFuel;
	}

	public double getQtyReq() {
		return qtyReq;
	}

	public void setQtyReq(double qtyReq) {
		this.qtyReq = qtyReq;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public double getAmountUnit() {
		return amountUnit;
	}

	public void setAmountUnit(double amountUnit) {
		this.amountUnit = amountUnit;
	}


	@AuditLoggable(fieldName = "qtyNominated", displayName = "Quantity")
	public double getQtyNominated() {
		return qtyNominated;
	}

	public void setQtyNominated(double qtyNominated) {
		this.qtyNominated = qtyNominated;
	}

	@AuditLoggable(fieldName = "qtySupplied", displayName = "Quantity")

	public double getQtySupplied() {
		return qtySupplied;
	}

	public void setQtySupplied(double qtySupplied) {
		this.qtySupplied = qtySupplied;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getRequestNo() {
		return requestNo;
	}

	public void setRequestNo(String requestNo) {
		this.requestNo = requestNo;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public String getModifyBy() {
		return modifyBy;
	}

	public void setModifyBy(String modifyBy) {
		this.modifyBy = modifyBy;
	}

	public String getBunkerQuotId() {
		return bunkerQuotId;
	}

	public void setBunkerQuotId(String bunkerQuotId) {
		this.bunkerQuotId = bunkerQuotId;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public double getExgRate() {
		return exgRate;
	}

	public void setExgRate(double exgRate) {
		this.exgRate = exgRate;
	}

	public String getSupplyDate() {
		return supplyDate;
	}

	public void setSupplyDate(String supplyDate) {
		this.supplyDate = supplyDate;
	}

	public String getBunkerId() {
		return bunkerId;
	}

	public void setBunkerId(String bunkerId) {
		this.bunkerId = bunkerId;
	}

	public double getTotalBargingFee() {
		return totalBargingFee;
	}

	public void setTotalBargingFee(double totalBargingFee) {
		this.totalBargingFee = totalBargingFee;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public boolean isCancelStatus() {
		return cancelStatus;
	}

	public void setCancelStatus(boolean cancelStatus) {
		this.cancelStatus = cancelStatus;
	}

	public String getCrtBy() {
		return crtBy;
	}

	public void setCrtBy(String crtBy) {
		this.crtBy = crtBy;
	}

	public String getCrtDate() {
		return crtDate;
	}

	public void setCrtDate(String crtDate) {
		this.crtDate = crtDate;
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

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getJournalVoucherNo() {
		return journalVoucherNo;
	}

	public void setJournalVoucherNo(String journalVoucherNo) {
		this.journalVoucherNo = journalVoucherNo;
	}

	public String getGradeType() {
		return gradeType;
	}

	public double getSupplyQty() {
		return supplyQty;
	}

	public void setGradeType(String gradeType) {
		this.gradeType = gradeType;
	}

	public void setSupplyQty(double supplyQty) {
		this.supplyQty = supplyQty;
	}

	public String getPhysicalSupplier() {
		return physicalSupplier;
	}

	public void setPhysicalSupplier(String physicalSupplier) {
		this.physicalSupplier = physicalSupplier;
	}

	public String getBunkerTypeId() {
		return bunkerTypeId;
	}

	public void setBunkerTypeId(String bunkerTypeId) {
		this.bunkerTypeId = bunkerTypeId;
	}

	public String getNominationDate() {
		return nominationDate;
	}

	public void setNominationDate(String nominationDate) {
		this.nominationDate = nominationDate;
	}

	public String getMarketRate() {
		return marketRate;
	}

	public void setMarketRate(String marketRate) {
		this.marketRate = marketRate;
	}

	public String getSupplyDateto() {
		return supplyDateto;
	}

	public void setSupplyDateto(String supplyDateto) {
		this.supplyDateto = supplyDateto;
	}

	public String getMailId() {
		return mailId;
	}

	public void setMailId(String mailId) {
		this.mailId = mailId;
	}

	public String geteStatus() {
		return eStatus;
	}

	public void seteStatus(String eStatus) {
		this.eStatus = eStatus;
	}

	public String getDueDays() {
		return dueDays;
	}

	public void setDueDays(String dueDays) {
		this.dueDays = dueDays;
	}

	public double getFoquantity() {
		return foquantity;
	}

	public void setFoquantity(double foquantity) {
		this.foquantity = foquantity;
	}

	public double getGoquantity() {
		return goquantity;
	}

	public void setGoquantity(double goquantity) {
		this.goquantity = goquantity;
	}

	public double getLsgoQty() {
		return lsgoQty;
	}

	public void setLsgoQty(double lsgoQty) {
		this.lsgoQty = lsgoQty;
	}

	public double getHsfoQty() {
		return hsfoQty;
	}

	public void setHsfoQty(double hsfoQty) {
		this.hsfoQty = hsfoQty;
	}

	public double getVlsfoQty() {
		return vlsfoQty;
	}

	public void setVlsfoQty(double vlsfoQty) {
		this.vlsfoQty = vlsfoQty;
	}

	public double getLsgoValue() {
		return lsgoValue;
	}

	public void setLsgoValue(double lsgoValue) {
		this.lsgoValue = lsgoValue;
	}

	public double getHsfoValue() {
		return hsfoValue;
	}

	public void setHsfoValue(double hsfoValue) {
		this.hsfoValue = hsfoValue;
	}

	public double getVlsfoValue() {
		return vlsfoValue;
	}

	public void setVlsfoValue(double vlsfoValue) {
		this.vlsfoValue = vlsfoValue;
	}

	private double miscellaneous;

	public double getMiscellaneous() {
		return miscellaneous;
	}

	public void setMiscellaneous(double miscellaneous) {
		this.miscellaneous = miscellaneous;
	}
	
	
	
}
