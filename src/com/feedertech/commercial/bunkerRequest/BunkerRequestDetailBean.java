package com.feedertech.commercial.bunkerRequest;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "bunker_request_dtl", formCode = "F0128")

public class BunkerRequestDetailBean {

	private String type;
	private String grade;
	private Double qty;
	private Double rob;

	@AuditLoggable(fieldName = "bunker_type_id", displayName = "Type")
	public String getType() {
		return type;
	}
	@AuditLoggable(fieldName = "company_wise", displayName = "Grade")
	public String getGrade() {
		return grade;
	}
	@AuditLoggable(fieldName = "grade_req", displayName = "Quantity")
	public Double getQty() {
		return qty;
	}
	@AuditLoggable(fieldName = "QTY_AT_REQ", displayName = "Rob")
	public Double getRob() {
		return rob;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public void setQty(Double qty) {
		this.qty = qty;
	}

	public void setRob(Double rob) {
		this.rob = rob;
	}

}
