package com.feedertech.master.mrg;

import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "exchange_rate", formCode = "F0038")

public class MrgDtlBean {
	
	private Boolean selectBox;
	private Integer mrgDtlId;
	private String cntrType;
	private Double mrgRate;
	private Integer mrgId;
	private String mrgHdrNo;
	private String pol;
	private String pod;
	private String d20sum;
	private String d40sum;
	private String r40sum;
	private String valid_till;
	
	
	public String getValid_till() {
		return valid_till;
	}

	public void setValid_till(String valid_till) {
		this.valid_till = valid_till;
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

	public String getD20sum() {
		return d20sum;
	}

	public void setD20sum(String d20sum) {
		this.d20sum = d20sum;
	}

	public String getD40sum() {
		return d40sum;
	}

	public void setD40sum(String d40sum) {
		this.d40sum = d40sum;
	}

	public String getR40sum() {
		return r40sum;
	}

	public void setR40sum(String r40sum) {
		this.r40sum = r40sum;
	}

	public String getMrgHdrNo() {
		return mrgHdrNo;
	}

	public void setMrgHdrNo(String mrgHdrNo) {
		this.mrgHdrNo = mrgHdrNo;
	}

	public Integer getMrgId() {
		return mrgId;
	}

	public void setMrgId(Integer mrgId) {
		this.mrgId = mrgId;
	}

	public Boolean getSelectBox() {
		return selectBox;
	}
	
	public void setSelectBox(Boolean selectBox) {
		this.selectBox = selectBox;
	}
	public Integer getMrgDtlId() {
		return mrgDtlId;
	}
	public void setMrgDtlId(Integer mrgDtlId) {
		this.mrgDtlId = mrgDtlId;
	}
	public String getCntrType() {
		return cntrType;
	}
	public void setCntrType(String cntrType) {
		this.cntrType = cntrType;
	}
	public Double getMrgRate() {
		return mrgRate;
	}
	public void setMrgRate(Double mrgRate) {
		this.mrgRate = mrgRate;
	}

	
	
}

