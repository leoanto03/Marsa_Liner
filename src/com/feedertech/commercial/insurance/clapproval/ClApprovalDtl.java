/**
 *
 */
package com.feedertech.commercial.insurance.clapproval;

import java.io.Serializable;
import java.util.List;

/**
 * @author paragon
 *
 */
public class ClApprovalDtl implements Serializable {
	
	/**
	 * 
	 */  
	private static final long serialVersionUID = 1L;
	private Integer clApprovalDtlId;
	private Integer clApprovalId;
	private Integer insuranceTypeId;
	private String clDate;
	private String invoiceNo;
	private Double amount;
	private int status;
	private String approvedBy;
	private String vesselCode;
	private String vesselName;
	private Double pamount;
	private boolean select;
	private String remarks;
	private String pramount;
	private String prpamount;
	private String purchaseInvNO;
	private String creditNoteNO;
    private String quarter;
    private String instalment;
    private int id ;
    private boolean success;
    private String totalDtlAmt;
    private String year ;
    private Integer lohApprovalDtlId;
	private Integer lohApprovalId;
	private Double toBePaid;
	private List<ClApprovalDtl> subList;
	private boolean subListStatus;

	private String filename;
	private String filepath;
	private Integer insDtlId;
	private List<ClApprovalDtl> files;
	private List<ClApprovalDtl> files1;
	
	
	
	public List<ClApprovalDtl> getFiles() {
		return files;
	}
	public void setFiles(List<ClApprovalDtl> files) {
		this.files = files;
	}
	public List<ClApprovalDtl> getFiles1() {
		return files1;
	}
	public void setFiles1(List<ClApprovalDtl> files1) {
		this.files1 = files1;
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
	public Integer getInsDtlId() {
		return insDtlId;
	}
	public void setInsDtlId(Integer insDtlId) {
		this.insDtlId = insDtlId;
	}
	public List<ClApprovalDtl> getSubList() {
		return subList;
	}
	public void setSubList(List<ClApprovalDtl> subList) {
		this.subList = subList;
	}
	public boolean isSubListStatus() {
		return subListStatus;
	}
	public void setSubListStatus(boolean subListStatus) {
		this.subListStatus = subListStatus;
	}
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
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
	
	public Integer getClApprovalDtlId() {
		return clApprovalDtlId;
	}
	public void setClApprovalDtlId(Integer clApprovalDtlId) {
		this.clApprovalDtlId = clApprovalDtlId;
	}
	public Integer getClApprovalId() {
		return clApprovalId;
	}
	public void setClApprovalId(Integer clApprovalId) {
		this.clApprovalId = clApprovalId;
	}
	public Integer getInsuranceTypeId() {
		return insuranceTypeId;
	}
	public void setInsuranceTypeId(Integer insuranceTypeId) {
		this.insuranceTypeId = insuranceTypeId;
	}
	public String getLohDate() {
		return clDate;
	}
	public void setLohDate(String clDate) {
		this.clDate = clDate;
	}
	
	public String getClDate() {
		return clDate;
	}
	public void setClDate(String clDate) {
		this.clDate = clDate;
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
	
	public String getCreditNoteNO() {
		return creditNoteNO;
	}
	public void setCreditNoteNO(String creditNoteNO) {
		this.creditNoteNO = creditNoteNO;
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
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public Double getToBePaid() {
		return toBePaid;
	}
	public void setToBePaid(Double toBePaid) {
		this.toBePaid = toBePaid;
	}
	
	
}
