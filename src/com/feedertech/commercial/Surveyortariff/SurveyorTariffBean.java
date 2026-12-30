package com.feedertech.commercial.Surveyortariff;

import java.util.List;

import com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor.BunkerSurveyorBean;

public class SurveyorTariffBean {
	private String code;

	private String type;
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	private String voyage;
	private String currency;
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	private String vessel;
	private String surveyorDate;
	private String bunkerCode;
	public String qdate;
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
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String fromDate;
	public String toDate;
	public String getRequestNo() {
		return requestNo;
	}
	public void setRequestNo(String requestNo) {
		this.requestNo = requestNo;
	}
	public String requestNo;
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
	public String quotationId;
	private String combineNo;
	public String bunkerRequestNo;
	private String supplyDate;

	private String supplyToDate;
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
	private List<BunkerSurveyorBean> dataList;
	public List<BunkerSurveyorBean> getDataList() {
		return dataList;
	}
	public void setDataList(List<BunkerSurveyorBean> dataList) {
		this.dataList = dataList;
	}
	private String     remarks ;
	private String     port ;
	private String     bunkerconfNumber ;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	private String    surveyor ;
	private String    message ;
	private boolean success;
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
	

	private  double    surveyFee ;
	public double getSurveyFee() {
		return surveyFee;
	}
	public void setSurveyFee(double surveyFee) {
		this.surveyFee = surveyFee;
	}
}
