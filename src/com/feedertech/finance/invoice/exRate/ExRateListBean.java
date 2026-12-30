package com.feedertech.finance.invoice.exRate;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;

public class ExRateListBean {

	private String quotation;
	private double description;
	private String voyage;
	private String payercode;
	private String currency;
	private String customercode;
	private double examount;
	private double totalTCAmount;
	private double totalBCAmount;
	private String id;
	private String text;

	private String acchead;
	private String shortDetail;
	private double tcAmount;
	private double bcAmount;

	private ArrayList<ExRateListDtlBean> excDetail;
	private boolean success;
	private ArrayList<ExRateListBean> excData;
	private List<ExRateListBean> lExRateListBean;

	private String dfID;
	
	private String userid;
	private String Approve;
	private String Reject;
	private String status;
	private String remarks;

	
	private String customername;
	private String payername;
	public String getCustomername() {
		return customername;
	}

	public void setCustomername(String customername) {
		this.customername = customername;
	}

	public String getPayername() {
		return payername;
	}

	public void setPayername(String payername) {
		this.payername = payername;
	}

	public double getTotalTCAmount() {
		return totalTCAmount;
	}

	public void setTotalTCAmount(double totalTCAmount) {
		this.totalTCAmount = totalTCAmount;
	}

	public double getTotalBCAmount() {
		return totalBCAmount;
	}

	public void setTotalBCAmount(double totalBCAmount) {
		this.totalBCAmount = totalBCAmount;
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

	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	public ArrayList<ExRateListDtlBean> getExcDetail() {
		return excDetail;
	}

	public void setExcDetail(ArrayList<ExRateListDtlBean> excDetail) {
		this.excDetail = excDetail;
	}

	public ArrayList<ExRateListBean> getExcData() {
		return excData;
	}

	public void setExcData(ArrayList<ExRateListBean> excData) {
		this.excData = excData;
	}

	public double getDescription() {
		return description;
	}

	public void setDescription(double description) {
		this.description = description;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getpayercode() {
		return payercode;
	}

	public void setpayercode(String payercode) {
		this.payercode = payercode;
	}

	@AuditLoggable(fieldName = "currency", displayName = "currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getcustomercode() {
		return customercode;
	}

	public void setcustomercode(String customercode) {
		this.customercode = customercode;
	}

	public String getShortDetail() {
		return shortDetail;
	}

	public void setShortDetail(String shortDetail) {
		this.shortDetail = shortDetail;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	private String userId;

	@AuditLoggable(fieldName = " user_id ", displayName = "userId")

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public double getExamount() {
		return examount;
	}

	public void setExamount(double examount) {
		this.examount = examount;
	}

	public String getAcchead() {
		return acchead;
	}

	public void setAcchead(String acchead) {
		this.acchead = acchead;
	}

	public List<ExRateListBean> getlExRateListBean() {
		return lExRateListBean;
	}

	public void setlExRateListBean(List<ExRateListBean> lExRateListBean) {
		this.lExRateListBean = lExRateListBean;
	}

	public String getDfID() {
		return dfID;
	}

	public void setDfID(String dfID) {
		this.dfID = dfID;
	}

	public String getQuotation() {
		return quotation;
	}

	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getUserid() {
		return userid;
	}

	public void setUserid(String userid) {
		this.userid = userid;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getApprove() {
		return Approve;
	}

	public void setApprove(String approve) {
		Approve = approve;
	}

	public String getReject() {
		return Reject;
	}

	public void setReject(String reject) {
		Reject = reject;
	}
	
	private List<ExRateListBean> fileList;
	private List<ExRateListBean> files;
	private String filename;
	public List<ExRateListBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<ExRateListBean> fileList) {
		this.fileList = fileList;
	}

	public List<ExRateListBean> getFiles() {
		return files;
	}

	public void setFiles(List<ExRateListBean> files) {
		this.files = files;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}
	
	
	

}
