/**
 *
 */
package com.feedertech.commercial.insurance.classiapproval;

import java.io.Serializable;

/**
 * @author paragon
 *
 */
public class ClassiApproval implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Integer classApprovalId;
	private String vesselName;
	private String premium;
	private String ctype;
	private Integer days;
	private String class1;
	private String class2;
	private String class3;
	private String classApprovalDtlId;
	private String invoiceNo;
	private String classDate;
	private int status;
	private String class1Amount;
	private String class2Amount;
	private String class3Amount;
	private String insuranceTypeId;
	private String iflag;
	private String flag;
	private boolean select = false;
	private String period;
	private String instalment;
	private String year;
	private boolean success;
	private String purchaseInvNO;
	private String insuranceType;
	private String purchaseInvNo;
	
	private String otTotalDtlAmt;
	private String tTotalDtlAmt;
	
	public Integer getClassApprovalId() {
		return classApprovalId;
	}
	public void setClassApprovalId(Integer classApprovalId) {
		this.classApprovalId = classApprovalId;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getClassDate() {
		return classDate;
	}
	public void setClassDate(String classDate) {
		this.classDate = classDate;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getClass1Amount() {
		return class1Amount;
	}
	public void setClass1Amount(String class1Amount) {
		this.class1Amount = class1Amount;
	}
	public String getClass2Amount() {
		return class2Amount;
	}
	public void setClass2Amount(String class2Amount) {
		this.class2Amount = class2Amount;
	}
	public String getClass3Amount() {
		return class3Amount;
	}
	public void setClass3Amount(String class3Amount) {
		this.class3Amount = class3Amount;
	}
	
	public Integer getClass1ApprovalId() {
		return classApprovalId;
	}
	public void setClass1ApprovalId(Integer classApprovalId) {
		this.classApprovalId = classApprovalId;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getPremium() {
		return premium;
	}
	public void setPremium(String premium) {
		this.premium = premium;
	}
	public String getCtype() {
		return ctype;
	}
	public void setCtype(String ctype) {
		this.ctype = ctype;
	}
	public Integer getDays() {
		return days;
	}
	public void setDays(Integer days) {
		this.days = days;
	}
	public String getClass1() {
		return class1;
	}
	public void setClass1(String class1) {
		this.class1 = class1;
	}
	public String getClass2() {
		return class2;
	}
	public void setClass2(String class2) {
		this.class2 = class2;
	}
	public String getClass3() {
		return class3;
	}
	public void setClass3(String class3) {
		this.class3 = class3;
	}
	public String getClassApprovalDtlId() {
		return classApprovalDtlId;
	}
	public void setClassApprovalDtlId(String classApprovalDtlId) {
		this.classApprovalDtlId = classApprovalDtlId;
	}
	public String getInsuranceTypeId() {
		return insuranceTypeId;
	}
	public void setInsuranceTypeId(String insuranceTypeId) {
		this.insuranceTypeId = insuranceTypeId;
	}
	public String getIflag() {
		return iflag;
	}
	public void setIflag(String iflag) {
		this.iflag = iflag;
	}
	public String getFlag() {
		return flag;
	}
	public void setFlag(String flag) {
		this.flag = flag;
	}
	public boolean isSelect() {
		return select;
	}
	public void setSelect(boolean select) {
		this.select = select;
	}
	public String getPeriod() {
		return period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}
	public String getInstalment() {
		return instalment;
	}
	public void setInstalment(String instalment) {
		this.instalment = instalment;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getPurchaseInvNO() {
		return purchaseInvNO;
	}
	public void setPurchaseInvNO(String purchaseInvNO) {
		this.purchaseInvNO = purchaseInvNO;
	}
	public String getInsuranceType() {
		return insuranceType;
	}
	public void setInsuranceType(String insuranceType) {
		this.insuranceType = insuranceType;
	}
	public String getPurchaseInvNo() {
		return purchaseInvNo;
	}
	public void setPurchaseInvNo(String purchaseInvNo) {
		this.purchaseInvNo = purchaseInvNo;
	}
	public String getOtTotalDtlAmt() {
		return otTotalDtlAmt;
	}
	public void setOtTotalDtlAmt(String otTotalDtlAmt) {
		this.otTotalDtlAmt = otTotalDtlAmt;
	}
	public String gettTotalDtlAmt() {
		return tTotalDtlAmt;
	}
	public void settTotalDtlAmt(String tTotalDtlAmt) {
		this.tTotalDtlAmt = tTotalDtlAmt;
	}
	
	
	
}
