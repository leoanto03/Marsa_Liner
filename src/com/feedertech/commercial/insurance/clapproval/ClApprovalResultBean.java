package com.feedertech.commercial.insurance.clapproval;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ClApprovalResultBean extends BasicResultBean {
	
	private List<ClApprovalDtl> clDetailList = new ArrayList<>();

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	private List<ClApproval> insuraneLohList = new ArrayList<>();
	
	private List<ClApproval> insuraneLohListNew = new ArrayList<>();

	private List<ClApprovalDtl> lohPeriodList = new ArrayList<>();
	
	private List<ClApprovalDtl> lohDetailList = new ArrayList<>();
	
	private List<ClApprovalDtl> lohAprdDetailList = new ArrayList<>();
	
	private List<ClApprovalDtl> lohAprdDetailListNew = new ArrayList<>();
	
	private List<ClApprovalDtl> approvedList = new ArrayList<>();
	
	private List<ClApprovalDtl> approvedListVsl = new ArrayList<>();
	
	private List<ClApprovalDtl> pendingDtlPIList = new ArrayList<>();
	
	private List<ClApprovalDtl> pendingDtlFDDList = new ArrayList<>();
	
	private List<ClApprovalDtl> pendingDtlDTHList = new ArrayList<>();
	
	private List<ClApprovalDtl> pendingDtlBunkerList = new ArrayList<>();
	
	private List<ClApprovalDtl> pendingDtlCNList = new ArrayList<>();
	
	private List<ClApprovalDtl> pendingDtlOtherList = new ArrayList<>();
	
	private String year;
	
	private boolean success;
	private String message;
	private double totalPremium;
	private double totalCNPremium;
	private Integer insDtlID;
	
	

	public Integer getInsDtlID() {
		return insDtlID;
	}

	public void setInsDtlID(Integer insDtlID) {
		this.insDtlID = insDtlID;
	}

	public double getTotalPremium() {
		return totalPremium;
	}

	public void setTotalPremium(double totalPremium) {
		this.totalPremium = totalPremium;
	}

	public double getTotalCNPremium() {
		return totalCNPremium;
	}

	public void setTotalCNPremium(double totalCNPremium) {
		this.totalCNPremium = totalCNPremium;
	}

	public List<ClApprovalDtl> getPendingDtlPIList() {
		return pendingDtlPIList;
	}

	public void setPendingDtlPIList(List<ClApprovalDtl> pendingDtlPIList) {
		this.pendingDtlPIList = pendingDtlPIList;
	}

	public List<ClApprovalDtl> getPendingDtlFDDList() {
		return pendingDtlFDDList;
	}

	public void setPendingDtlFDDList(List<ClApprovalDtl> pendingDtlFDDList) {
		this.pendingDtlFDDList = pendingDtlFDDList;
	}

	public List<ClApprovalDtl> getPendingDtlDTHList() {
		return pendingDtlDTHList;
	}

	public void setPendingDtlDTHList(List<ClApprovalDtl> pendingDtlDTHList) {
		this.pendingDtlDTHList = pendingDtlDTHList;
	}

	public List<ClApprovalDtl> getPendingDtlBunkerList() {
		return pendingDtlBunkerList;
	}

	public void setPendingDtlBunkerList(List<ClApprovalDtl> pendingDtlBunkerList) {
		this.pendingDtlBunkerList = pendingDtlBunkerList;
	}

	public List<ClApprovalDtl> getPendingDtlOtherList() {
		return pendingDtlOtherList;
	}

	public void setPendingDtlOtherList(List<ClApprovalDtl> pendingDtlOtherList) {
		this.pendingDtlOtherList = pendingDtlOtherList;
	}

	public List<ClApprovalDtl> getPendingDtlCNList() {
		return pendingDtlCNList;
	}

	public void setPendingDtlCNList(List<ClApprovalDtl> pendingDtlCNList) {
		this.pendingDtlCNList = pendingDtlCNList;
	}

	public List<ClApproval> getInsuraneLohList() {
		return insuraneLohList;
	}

	public void setInsuraneLohList(List<ClApproval> insuraneLohList) {
		this.insuraneLohList = insuraneLohList;
	}

	public List<ClApprovalDtl> getLohPeriodList() {
		return lohPeriodList;
	}

	public void setLohPeriodList(List<ClApprovalDtl> lohPeriodList) {
		this.lohPeriodList = lohPeriodList;
	}

	public List<ClApprovalDtl> getLohDetailList() {
		return lohDetailList;
	}

	public void setLohDetailList(List<ClApprovalDtl> lohDetailList) {
		this.lohDetailList = lohDetailList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public List<ClApprovalDtl> getLohAprdDetailList() {
		return lohAprdDetailList;
	}

	public void setLohAprdDetailList(List<ClApprovalDtl> lohAprdDetailList) {
		this.lohAprdDetailList = lohAprdDetailList;
	}

	public List<ClApprovalDtl> getClDetailList() {
		return clDetailList;
	}

	public void setClDetailList(List<ClApprovalDtl> clDetailList) {
		this.clDetailList = clDetailList;
	}

	@Override
	public boolean isSuccess() {
		return success;
	}

	@Override
	public void setSuccess(boolean success) {
		this.success = success;
	}

	@Override
	public String getMessage() {
		return message;
	}

	@Override
	public void setMessage(String message) {
		this.message = message;
	}

	public List<ClApprovalDtl> getApprovedList() {
		return approvedList;
	}

	public void setApprovedList(List<ClApprovalDtl> approvedList) {
		this.approvedList = approvedList;
	}

	public List<ClApproval> getInsuraneLohListNew() {
		return insuraneLohListNew;
	}

	public void setInsuraneLohListNew(List<ClApproval> insuraneLohListNew) {
		this.insuraneLohListNew = insuraneLohListNew;
	}

	public List<ClApprovalDtl> getLohAprdDetailListNew() {
		return lohAprdDetailListNew;
	}

	public void setLohAprdDetailListNew(List<ClApprovalDtl> lohAprdDetailListNew) {
		this.lohAprdDetailListNew = lohAprdDetailListNew;
	}

	public List<ClApprovalDtl> getApprovedListVsl() {
		return approvedListVsl;
	}

	public void setApprovedListVsl(List<ClApprovalDtl> approvedListVsl) {
		this.approvedListVsl = approvedListVsl;
	}
	
	
	
	
	
}
