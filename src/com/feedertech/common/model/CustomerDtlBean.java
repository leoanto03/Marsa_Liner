package com.feedertech.common.model;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

/*@AuditLoggableType(tableName = "Customer Detail", formCode = "F0052")*/
@AuditLoggableType(tableName = "Customer Detail", formCode = "F0200")
public class CustomerDtlBean {
	private String polCode;
	private String podCode;
	private String email;
	private String payerCode;
	
	private boolean checked;

	
	
	
	
	

	@AuditLoggable(fieldName = "PORT_CODE", displayName = "Pol Code")
	public String getPolCode() {
		return polCode;
	}

	public void setPolCode(String polCode) {
		this.polCode = polCode;
	}

	@AuditLoggable(fieldName = "POD", displayName = "Pod Code")
	public String getPodCode() {
		return podCode;
	}

	public void setPodCode(String podCode) {
		this.podCode = podCode;
	}

	@AuditLoggable(fieldName = "EMAIL", displayName = "Email")
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@AuditLoggable(fieldName = "PAYER_ID", displayName = "Payer Code")
	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}
	
	private String payername;
	
	public String getPayername() {
		return payername;
	}

	public void setPayername(String payername) {
		this.payername = payername;
	}

	public boolean isChecked() {
		return checked;
	}

	/*public List getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(List payerCode) {
		this.payerCode = payerCode;
	}*/

	public void setChecked(boolean checked) {
		this.checked = checked;
	}

}
