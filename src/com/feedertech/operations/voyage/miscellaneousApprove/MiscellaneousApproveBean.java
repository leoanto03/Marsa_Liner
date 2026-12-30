package com.feedertech.operations.voyage.miscellaneousApprove;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "miscellaneous_approve", formCode = "F3786")
public class MiscellaneousApproveBean {

	private String id;
	private String text;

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

	private String vesselCode;
	private String voyageCode;

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	private String portRotation;
	private String review;
	private String command;

	public String getPortRotation() {
		return portRotation;
	}

	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}

	public String getReview() {
		return review;
	}

	public void setReview(String review) {
		this.review = review;
	}

	public String getCommand() {
		return command;
	}

	public void setCommand(String command) {
		this.command = command;
	}

	private String firstLevelStatus;
	private String secondLevelStatus;

	public String getFirstLevelStatus() {
		return firstLevelStatus;
	}

	public void setFirstLevelStatus(String firstLevelStatus) {
		this.firstLevelStatus = firstLevelStatus;
	}

	public String getSecondLevelStatus() {
		return secondLevelStatus;
	}

	public void setSecondLevelStatus(String secondLevelStatus) {
		this.secondLevelStatus = secondLevelStatus;
	}

	private String firstLevelApprovedDt;
	private String secondLevelApprovedDt;

	public String getFirstLevelApprovedDt() {
		return firstLevelApprovedDt;
	}

	public void setFirstLevelApprovedDt(String firstLevelApprovedDt) {
		this.firstLevelApprovedDt = firstLevelApprovedDt;
	}

	public String getSecondLevelApprovedDt() {
		return secondLevelApprovedDt;
	}

	public void setSecondLevelApprovedDt(String secondLevelApprovedDt) {
		this.secondLevelApprovedDt = secondLevelApprovedDt;
	}
	
	private String portCode;
	private String portSeq;

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}
	
	private String expenseCode;

	public String getExpenseCode() {
		return expenseCode;
	}

	public void setExpenseCode(String expenseCode) {
		this.expenseCode = expenseCode;
	}
	
	private String firstLevelApprover;
	private String secondLevelApprover;

	public String getFirstLevelApprover() {
		return firstLevelApprover;
	}

	public void setFirstLevelApprover(String firstLevelApprover) {
		this.firstLevelApprover = firstLevelApprover;
	}

	public String getSecondLevelApprover() {
		return secondLevelApprover;
	}

	public void setSecondLevelApprover(String secondLevelApprover) {
		this.secondLevelApprover = secondLevelApprover;
	}
	
	private String miscNo;

	public String getMiscNo() {
		return miscNo;
	}

	public void setMiscNo(String miscNo) {
		this.miscNo = miscNo;
	}
	
	private List<MiscellaneousApproveBean> fileList;
	private Integer filecount;

	public List<MiscellaneousApproveBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<MiscellaneousApproveBean> fileList) {
		this.fileList = fileList;
	}

	public Integer getFilecount() {
		return filecount;
	}

	public void setFilecount(Integer filecount) {
		this.filecount = filecount;
	}
	
	private String filename;
	private String filePath;

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	
	private String currencyCode;
	private Double exchangeRate;
	private Double tcAmount;
	private Double bcAmount;

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public Double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(Double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public Double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(Double tcAmount) {
		this.tcAmount = tcAmount;
	}

	public Double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(Double bcAmount) {
		this.bcAmount = bcAmount;
	}
	
	private String firstLevelReview;
	private String firstLevelCommand;

	public String getFirstLevelReview() {
		return firstLevelReview;
	}

	public void setFirstLevelReview(String firstLevelReview) {
		this.firstLevelReview = firstLevelReview;
	}

	public String getFirstLevelCommand() {
		return firstLevelCommand;
	}

	public void setFirstLevelCommand(String firstLevelCommand) {
		this.firstLevelCommand = firstLevelCommand;
	}
	
	private String secondLevelReview;
	private String secondLevelCommand;

	public String getSecondLevelReview() {
		return secondLevelReview;
	}

	public void setSecondLevelReview(String secondLevelReview) {
		this.secondLevelReview = secondLevelReview;
	}

	public String getSecondLevelCommand() {
		return secondLevelCommand;
	}

	public void setSecondLevelCommand(String secondLevelCommand) {
		this.secondLevelCommand = secondLevelCommand;
	}
	
	private String message;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	private boolean isDelete;

	public boolean isDelete() {
		return isDelete;
	}

	public void setDelete(boolean isDelete) {
		this.isDelete = isDelete;
	}
	
	private String createdBy;

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	
	private String firstLevelRejectStatus;
	private String secondLevelRejectStatus;

	public String getFirstLevelRejectStatus() {
		return firstLevelRejectStatus;
	}

	public void setFirstLevelRejectStatus(String firstLevelRejectStatus) {
		this.firstLevelRejectStatus = firstLevelRejectStatus;
	}

	public String getSecondLevelRejectStatus() {
		return secondLevelRejectStatus;
	}

	public void setSecondLevelRejectStatus(String secondLevelRejectStatus) {
		this.secondLevelRejectStatus = secondLevelRejectStatus;
	}
	
	private String createdDate;
	private String firstLevelDate;
	private String secondLevelDate;
	private String sailingDate;

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getFirstLevelDate() {
		return firstLevelDate;
	}

	public void setFirstLevelDate(String firstLevelDate) {
		this.firstLevelDate = firstLevelDate;
	}

	public String getSecondLevelDate() {
		return secondLevelDate;
	}

	public void setSecondLevelDate(String secondLevelDate) {
		this.secondLevelDate = secondLevelDate;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}
	
	private String lastStatus;
	private String lastUpdatedDate;

	public String getLastStatus() {
		return lastStatus;
	}

	public void setLastStatus(String lastStatus) {
		this.lastStatus = lastStatus;
	}

	public String getLastUpdatedDate() {
		return lastUpdatedDate;
	}

	public void setLastUpdatedDate(String lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}

}
