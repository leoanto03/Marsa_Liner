package com.feedertech.master.insuranceMaster;

import java.util.List;

public class InsMasterBean {
	 private String insDocId;

	    private String company;           
	    private String policyNumber;
	    private String insuranceType;     
	    private String insuranceCompany;

	    private String policyStartDate;
	    private String policyExpiryDate;

	    private Integer coverageAmount;
	    private Integer premiumAmount;

	    private String paymentInterval;   
	    private String policyStatus;       
	    private String createdBy;
	    private String createdDate;

	    private String updatedBy;
	    private String updatedDate;
		public String getInsDocId() {
			return insDocId;
		}
		public void setInsDocId(String insDocId) {
			this.insDocId = insDocId;
		}
		public String getCompany() {
			return company;
		}
		public void setCompany(String company) {
			this.company = company;
		}
		public String getPolicyNumber() {
			return policyNumber;
		}
		public void setPolicyNumber(String policyNumber) {
			this.policyNumber = policyNumber;
		}
		public String getInsuranceType() {
			return insuranceType;
		}
		public void setInsuranceType(String insuranceType) {
			this.insuranceType = insuranceType;
		}
		public String getInsuranceCompany() {
			return insuranceCompany;
		}
		public void setInsuranceCompany(String insuranceCompany) {
			this.insuranceCompany = insuranceCompany;
		}
		public String getPolicyStartDate() {
			return policyStartDate;
		}
		public void setPolicyStartDate(String policyStartDate) {
			this.policyStartDate = policyStartDate;
		}
		public String getPolicyExpiryDate() {
			return policyExpiryDate;
		}
		public void setPolicyExpiryDate(String policyExpiryDate) {
			this.policyExpiryDate = policyExpiryDate;
		}
		public Integer getCoverageAmount() {
			return coverageAmount;
		}
		public void setCoverageAmount(Integer coverageAmount) {
			this.coverageAmount = coverageAmount;
		}
		public Integer getPremiumAmount() {
			return premiumAmount;
		}
		public void setPremiumAmount(Integer premiumAmount) {
			this.premiumAmount = premiumAmount;
		}
		public String getPaymentInterval() {
			return paymentInterval;
		}
		public void setPaymentInterval(String paymentInterval) {
			this.paymentInterval = paymentInterval;
		}
		public String getPolicyStatus() {
			return policyStatus;
		}
		public void setPolicyStatus(String policyStatus) {
			this.policyStatus = policyStatus;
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
		public String getUpdatedBy() {
			return updatedBy;
		}
		public void setUpdatedBy(String updatedBy) {
			this.updatedBy = updatedBy;
		}
		public String getUpdatedDate() {
			return updatedDate;
		}
		public void setUpdatedDate(String updatedDate) {
			this.updatedDate = updatedDate;
		}

	    private boolean success;
		public boolean isSuccess() {
			return success;
		}
		public void setSuccess(boolean success) {
			this.success = success;
		}
	    private List<InsMasterBean> attachments;
	    private List<InsMasterDetailBean> detailList;
	    private List<String> deletedList;

	    private String fileName;
	    private String filePath;

		public List<InsMasterBean> getAttachments() {
			return attachments;
		}
		public void setAttachments(List<InsMasterBean> attachments) {
			this.attachments = attachments;
		}
		public List<InsMasterDetailBean> getDetailList() {
			return detailList;
		}
		public void setDetailList(List<InsMasterDetailBean> detailList) {
			this.detailList = detailList;
		}
		public List<String> getDeletedList() {
			return deletedList;
		}
		public void setDeletedList(List<String> deletedList) {
			this.deletedList = deletedList;
		}
		public String getFileName() {
			return fileName;
		}
		public void setFileName(String fileName) {
			this.fileName = fileName;
		}
		public String getFilePath() {
			return filePath;
		}
		public void setFilePath(String filePath) {
			this.filePath = filePath;
		}


}
