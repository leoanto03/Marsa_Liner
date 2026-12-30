/**
 *
 */
package com.feedertech.commercial.insurance.lohapproval;

import java.io.Serializable;

/**
 * @author paragon
 *
 */
public class LohApprovalDtl implements Serializable {
	
	/**
	 * 
	 */  
	private static final long serialVersionUID = 1L;
	private Integer lohApprovalDtlId;
	private Integer lohApprovalId;
	private Integer insuranceTypeId;
	private String lohDate;
	private String invoiceNo;
	private Double amount;
	private int status;
	private String approvedBy;
	private String vesselName;
	private Double pamount;
	private boolean select;
	private String remarks;
	private String pramount;
	private String prpamount;
	private String purchaseInvNO;
    private String quarter;
    private String instalment;
    private int id ;
    private boolean success;
    private String totalDtlAmt;
	
	public Integer getLohApprovalDtlId() {
		return lohApprovalDtlId;
	}
	public void setLohApprovalDtlId(Integer lohApprovalDtlId) {
		this.lohApprovalDtlId = lohApprovalDtlId;
	}
	public Integer getLohApprovalId() {
		return lohApprovalId;
	}
	public void setLohApprovalId(Integer lohApprovalId) {
		this.lohApprovalId = lohApprovalId;
	}
	public Integer getInsuranceTypeId() {
		return insuranceTypeId;
	}
	public void setInsuranceTypeId(Integer insuranceTypeId) {
		this.insuranceTypeId = insuranceTypeId;
	}
	public String getLohDate() {
		return lohDate;
	}
	public void setLohDate(String lohDate) {
		this.lohDate = lohDate;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public Double getPamount() {
		return pamount;
	}
	public void setPamount(Double pamount) {
		this.pamount = pamount;
	}
	public boolean isSelect() {
		return select;
	}
	public void setSelect(boolean select) {
		this.select = select;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getPramount() {
		return pramount;
	}
	public void setPramount(String pramount) {
		this.pramount = pramount;
	}
	public String getPrpamount() {
		return prpamount;
	}
	public void setPrpamount(String prpamount) {
		this.prpamount = prpamount;
	}
	public String getPurchaseInvNO() {
		return purchaseInvNO;
	}
	public void setPurchaseInvNO(String purchaseInvNO) {
		this.purchaseInvNO = purchaseInvNO;
	}
	public String getQuarter() {
		return quarter;
	}
	public void setQuarter(String quarter) {
		this.quarter = quarter;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getInstalment() {
		return instalment;
	}
	public void setInstalment(String instalment) {
		this.instalment = instalment;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getTotalDtlAmt() {
		return totalDtlAmt;
	}
	public void setTotalDtlAmt(String totalDtlAmt) {
		this.totalDtlAmt = totalDtlAmt;
	}
	
	
}
