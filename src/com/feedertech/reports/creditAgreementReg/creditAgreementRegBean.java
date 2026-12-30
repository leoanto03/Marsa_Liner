package com.feedertech.reports.creditAgreementReg;

import java.util.List;

public class creditAgreementRegBean {

    private String creditId;
    private String payerCode;
    private String payerName;
    private String agreementDate;
    private String currencyCode;
    private String creditLimit;
    private String creditDays;
    private String status;
    private String remarks;
    private boolean success;

    private List<creditAgreementRegBean> attachments;
    private String fileName;
    private String filePath;

    public boolean getSuccess() {
        return success;
    }
    public void setSuccess(boolean success) {
        this.success = success;
    }
    public List<creditAgreementRegBean> getAttachments() {
        return attachments;
    }
    public void setAttachments(List<creditAgreementRegBean> attachments) {
        this.attachments = attachments;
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
    public String getCreditId() {
        return creditId;
    }
    public void setCreditId(String creditId) {
        this.creditId = creditId;
    }
    public String getPayerCode() {
        return payerCode;
    }
    public void setPayerCode(String payerCode) {
        this.payerCode = payerCode;
    }
    public String getPayerName() {
        return payerName;
    }
    public void setPayerName(String payerName) {
        this.payerName = payerName;
    }
    public String getAgreementDate() {
        return agreementDate;
    }
    public void setAgreementDate(String agreementDate) {
        this.agreementDate = agreementDate;
    }
    public String getCurrencyCode() {
        return currencyCode;
    }
    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }
    public String getCreditLimit() {
        return creditLimit;
    }
    public void setCreditLimit(String creditLimit) {
        this.creditLimit = creditLimit;
    }
    public String getCreditDays() {
        return creditDays;
    }
    public void setCreditDays(String creditDays) {
        this.creditDays = creditDays;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getRemarks() {
        return remarks;
    }
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
