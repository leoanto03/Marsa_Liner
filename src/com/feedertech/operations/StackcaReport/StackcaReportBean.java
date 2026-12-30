package com.feedertech.operations.StackcaReport;

import java.util.List;

public class StackcaReportBean {

	

	private String id;
	private String text;
	private String portSeqid;
	private String buttonOperation;
	private String voycode;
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
	private boolean isSubList;

	public boolean isSubList() {
		return isSubList;
	}
	public void setSubList(boolean isSubList) {
		this.isSubList = isSubList;
	}
	private String  fromDate  ;
	private String  toDate  ;
	private String  requestCorr  ;
	private String 	adviceRemarks;
	private String 	approvRemarks;
	private String correctionId;
	private String pol;
	private String pod;
	private String status;
	private String requestdate;
	private String stackinvoice;
	private String stackusage;
	
	private String requestby;
	private String rejectby;
	private String approvedby;
	private String rejecteddate;
	private String customerCode;
	private String serviceCode;
	


	public String getCustomerCode() {
		return customerCode;
	}
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}
	public String getServiceCode() {
		return serviceCode;
	}
	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}
	public String getVoycode() {
		return voycode;
	}
	public void setVoycode(String voycode) {
		this.voycode = voycode;
	}
	public String getRequestby() {
		return requestby;
	}
	public void setRequestby(String requestby) {
		this.requestby = requestby;
	}
	public String getRejectby() {
		return rejectby;
	}
	public void setRejectby(String rejectby) {
		this.rejectby = rejectby;
	}
	public String getApprovedby() {
		return approvedby;
	}
	public void setApprovedby(String approvedby) {
		this.approvedby = approvedby;
	}
	public String getRejecteddate() {
		return rejecteddate;
	}
	public void setRejecteddate(String rejecteddate) {
		this.rejecteddate = rejecteddate;
		
		
	}
	private String cnno;
	private String loadport;
	private String distinationport;
	private String rotationno;
	private List<StackcaReportBean> subCorrectionReqList;

	
	public List<StackcaReportBean> getSubCorrectionReqList() {
		return subCorrectionReqList;
	}
	public void setSubCorrectionReqList(List<StackcaReportBean> subCorrectionReqList) {
		this.subCorrectionReqList = subCorrectionReqList;
	}
	public String getCnno() {
		return cnno;
	}
	public void setCnno(String cnno) {
		this.cnno = cnno;
	}
	public String getLoadport() {
		return loadport;
	}
	public void setLoadport(String loadport) {
		this.loadport = loadport;
	}
	public String getDistinationport() {
		return distinationport;
	}
	public void setDistinationport(String distinationport) {
		this.distinationport = distinationport;
	}
	public String getRotationno() {
		return rotationno;
	}
	public void setRotationno(String rotationno) {
		this.rotationno = rotationno;
	}
	public String getStackusage() {
		return stackusage;
	}
	public void setStackusage(String stackusage) {
		this.stackusage = stackusage;
	}
	public String getCorrectionId() {
		return correctionId;
	}
	public void setCorrectionId(String correctionId) {
		this.correctionId = correctionId;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getRequestdate() {
		return requestdate;
	}
	public void setRequestdate(String requestdate) {
		this.requestdate = requestdate;
	}
	public String getStackinvoice() {
		return stackinvoice;
	}
	public void setStackinvoice(String stackinvoice) {
		this.stackinvoice = stackinvoice;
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
	public String getPortSeqid() {
		return portSeqid;
	}
	public void setPortSeqid(String portSeqid) {
		this.portSeqid = portSeqid;
	}
	public String getButtonOperation() {
		return buttonOperation;
	}
	public void setButtonOperation(String buttonOperation) {
		this.buttonOperation = buttonOperation;
	}
	public String getLoadingId() {
		return loadingId;
	}
	public void setLoadingId(String loadingId) {
		this.loadingId = loadingId;
	}
	public String getLoadingDate() {
		return loadingDate;
	}
	public void setLoadingDate(String loadingDate) {
		this.loadingDate = loadingDate;
	}
	public String getSailingDate() {
		return sailingDate;
	}
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}
	public int getCountDays() {
		return countDays;
	}
	public void setCountDays(int countDays) {
		this.countDays = countDays;
	}
	public boolean isDefaultcheckBoxId() {
		return defaultcheckBoxId;
	}
	public void setDefaultcheckBoxId(boolean defaultcheckBoxId) {
		this.defaultcheckBoxId = defaultcheckBoxId;
	}
	public String getBookingReqId() {
		return bookingReqId;
	}
	public void setBookingReqId(String bookingReqId) {
		this.bookingReqId = bookingReqId;
	}
	public String getBookDetailId() {
		return bookDetailId;
	}
	public void setBookDetailId(String bookDetailId) {
		this.bookDetailId = bookDetailId;
	}
	public String getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(String bookingDate) {
		this.bookingDate = bookingDate;
	}
	public String getSectorId() {
		return sectorId;
	}
	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}
	public String getRotationNo() {
		return rotationNo;
	}
	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}
	public String getTranshipmentFlag() {
		return transhipmentFlag;
	}
	public void setTranshipmentFlag(String transhipmentFlag) {
		this.transhipmentFlag = transhipmentFlag;
	}
	public String getTranshipmentdtlId() {
		return transhipmentdtlId;
	}
	public void setTranshipmentdtlId(String transhipmentdtlId) {
		this.transhipmentdtlId = transhipmentdtlId;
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
	
	
	
	
}
