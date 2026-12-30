package com.feedertech.commercial.bunkerLab.vendorTariff;

import java.util.List;

import com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor.BunkerSurveyorBean;

public class VendorTariffBean {
	
	private String code;
	private String type;
	private String voyage;
	private String currency;
	private String vessel;
	private String surveyorDate;
	private String bunkerCode;
	public String qdate;
	public String fromDate;
	public String toDate;
	public String requestNo;
	public String quotationId;
	private String combineNo;
	public String bunkerRequestNo;
	private String supplyDate;
	private String supplyToDate;
	private List<BunkerSurveyorBean> dataList;
	private String remarks ;
	private String port ;
	private String bunkerconfNumber ;
	private String vendor ;
	private String message ;
	private boolean success;
	private  double vendorFee ;
	private List<VendorTariffBean> lVendorTariffBean;
	public Object getVendorTariffBean;
	
	

	public List<VendorTariffBean> getlVendorTariffBean() {
		return lVendorTariffBean;
	}
	public void setlVendorTariffBean(List<VendorTariffBean> lVendorTariffBean) {
		this.lVendorTariffBean = lVendorTariffBean;
	}
	public Object getGetVendorTariffBean() {
		return getVendorTariffBean;
	}
	public void setGetVendorTariffBean(Object getVendorTariffBean) {
		this.getVendorTariffBean = getVendorTariffBean;
	}
	
	
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	/*public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}*/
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
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getSurveyorDate() {
		return surveyorDate;
	}
	public void setSurveyorDate(String surveyorDate) {
		this.surveyorDate = surveyorDate;
	}
	public String getBunkerCode() {
		return bunkerCode;
	}
	public void setBunkerCode(String bunkerCode) {
		this.bunkerCode = bunkerCode;
	}
	public String getQdate() {
		return qdate;
	}
	public void setQdate(String qdate) {
		this.qdate = qdate;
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
	public String getRequestNo() {
		return requestNo;
	}
	public void setRequestNo(String requestNo) {
		this.requestNo = requestNo;
	}
	public String getQuotationId() {
		return quotationId;
	}
	public void setQuotationId(String quotationId) {
		this.quotationId = quotationId;
	}
	public String getCombineNo() {
		return combineNo;
	}
	public void setCombineNo(String combineNo) {
		this.combineNo = combineNo;
	}
	public String getBunkerRequestNo() {
		return bunkerRequestNo;
	}
	public void setBunkerRequestNo(String bunkerRequestNo) {
		this.bunkerRequestNo = bunkerRequestNo;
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
	public List<BunkerSurveyorBean> getDataList() {
		return dataList;
	}
	public void setDataList(List<BunkerSurveyorBean> dataList) {
		this.dataList = dataList;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	
	public String getVendor() {
		return vendor;
	}
	public void setVendor(String vendor) {
		this.vendor = vendor;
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
	public double getVendorFee() {
		return vendorFee;
	}
	public void setVendorFee(double vendorFee) {
		this.vendorFee = vendorFee;
	}
	
	

}
