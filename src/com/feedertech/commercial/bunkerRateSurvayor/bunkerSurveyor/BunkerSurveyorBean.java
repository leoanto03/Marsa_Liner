package com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor;

import java.util.List;

public class BunkerSurveyorBean {
	private String inv;
	private Double id;
	private Double text;
	private String type;
	private String voyage;
	private String vessel;
	private String vesselName;
	private String surveyorDate;
	private String bunkerCode;
	private String Qty;
	private double quantity;
	private String    surveyor ;
	private String   verify;
	private String     bunkerconfNumber ;
	private boolean success;
	private  double    surveyFee ;
	public String qdate;
	public String requestNo;
	public String quotationId;
	private String combineNo;
	public String bunkerRequestNo;
	private String supplyDate;
	private String supplyToDate;
	private String supplierName;
	private String vendorContPerson;
	private String vendorEmail;
	private String     remarks ;
	private String     port ;
	private String   surveyNo;
	private String   porefNo;
	private List<BunkerSurveyorBean> dataList;
	private double foquantity;
	private double goquantity;
	private double vlsfoquantity;
	private double lsmgoquantity;
	private String   currencyCode;
	private double   rate;
	private double   exchangeRate;
	private String filename;
	private String filepath;
	private List<BunkerSurveyorBean> files;
	private List<BunkerSurveyorBean> files1;
	private String message;
	private String surveyorName;
	private String puchaseInvoiceNo;
	private boolean surveyorPOExist;
	
	
	public String getQty() {
		return Qty;
	}
	public void setQty(String qty) {
		Qty = qty;
	}
	public boolean isSurveyorPOExist() {
		return surveyorPOExist;
	}
	public void setSurveyorPOExist(boolean surveyorPOExist) {
		this.surveyorPOExist = surveyorPOExist;
	}
	
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	public String getVendorContPerson() {
		return vendorContPerson;
	}
	public void setVendorContPerson(String vendorContPerson) {
		this.vendorContPerson = vendorContPerson;
	}
	public String getVendorEmail() {
		return vendorEmail;
	}
	public void setVendorEmail(String vendorEmail) {
		this.vendorEmail = vendorEmail;
	}
	public String getSurveyorName() {
		return surveyorName;
	}
	public void setSurveyorName(String surveyorName) {
		this.surveyorName = surveyorName;
	}
	public List<BunkerSurveyorBean> getFiles1() {
		return files1;
	}
	public void setFiles1(List<BunkerSurveyorBean> files1) {
		this.files1 = files1;
	}
	public String getInv() {
		return inv;
	}
	public void setInv(String inv) {
		this.inv = inv;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public List<BunkerSurveyorBean> getFiles() {
		return files;
	}
	public void setFiles(List<BunkerSurveyorBean> files) {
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
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public String getCurrencyCode() {
		return currencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}
	public double getRate() {
		return rate;
	}
	public void setRate(double rate) {
		this.rate = rate;
	}
	public double getQuantity() {
		return quantity;
	}
	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}
	public Double getId() {
		return id;
	}
	public void setId(Double id) {
		this.id = id;
	}
	public Double getText() {
		return text;
	}
	public void setText(Double text) {
		this.text = text;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	public String getRequestNo() {
		return requestNo;
	}
	public void setRequestNo(String requestNo) {
		this.requestNo = requestNo;
	}
	
	public String getQdate() {
		return qdate;
	}
	public void setQdate(String qdate) {
		this.qdate = qdate;
	}
	public String getSupplyDate() {
		return supplyDate;
	}
	public void setSupplyDate(String supplyDate) {
		this.supplyDate = supplyDate;
	}
	public String getSupplyToDate() {
		return supplyToDate;
	}
	public void setSupplyToDate(String supplyToDate) {
		this.supplyToDate = supplyToDate;
	}
	
	public String getBunkerRequestNo() {
		return bunkerRequestNo;
	}
	public void setBunkerRequestNo(String bunkerRequestNo) {
		this.bunkerRequestNo = bunkerRequestNo;
	}
	public String getCombineNo() {
		return combineNo;
	}
	public void setCombineNo(String combineNo) {
		this.combineNo = combineNo;
	}
	public String getQuotationId() {
		return quotationId;
	}
	public void setQuotationId(String quotationId) {
		this.quotationId = quotationId;
	}
	public String getBunkerCode() {
		return bunkerCode;
	}
	public void setBunkerCode(String bunkerCode) {
		this.bunkerCode = bunkerCode;
	}
	public String getSurveyorDate() {
		return surveyorDate;
	}
	public void setSurveyorDate(String surveyorDate) {
		this.surveyorDate = surveyorDate;
	}
	
	public List<BunkerSurveyorBean> getDataList() {
		return dataList;
	}
	public void setDataList(List<BunkerSurveyorBean> dataList) {
		this.dataList = dataList;
	}
	
	public String getSurveyNo() {
		return surveyNo;
	}
	public void setSurveyNo(String surveyNo) {
		this.surveyNo = surveyNo;
	}
	
	public String getVerify() {
		return verify;
	}
	public void setVerify(String verify) {
		this.verify = verify;
	}
	
	public String getPorefNo() {
		return porefNo;
	}
	public void setPorefNo(String porefNo) {
		this.porefNo = porefNo;
	}
	
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getBunkerconfNumber() {
		return bunkerconfNumber;
	}
	public void setBunkerconfNumber(String bunkerconfNumber) {
		this.bunkerconfNumber = bunkerconfNumber;
	}
	public String getSurveyor() {
		return surveyor;
	}
	public void setSurveyor(String surveyor) {
		this.surveyor = surveyor;
	}
	
	public double getSurveyFee() {
		return surveyFee;
	}
	public void setSurveyFee(double surveyFee) {
		this.surveyFee = surveyFee;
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
	public String getPuchaseInvoiceNo() {
		return puchaseInvoiceNo;
	}
	public void setPuchaseInvoiceNo(String puchaseInvoiceNo) {
		this.puchaseInvoiceNo = puchaseInvoiceNo;
	}
}
