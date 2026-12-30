package com.feedertech.finance.controlscreen.creditgroup;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.master.sector.VesselSectorBean;

@AuditLoggableType(tableName = "credit_group_hdr", formCode = "F0213")

public class CreditGroupBean {
	String groupName;
	int creditLmtDays;
	int creditLmtAmt;
	private String groupId;
	private List<CreditGroupDetailBean> credittables;
	private List<VesselSectorBean> customerList;

	public List<VesselSectorBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<VesselSectorBean> customerList) {
		this.customerList = customerList;
	}

	public String getGroupId() {
		return groupId;
	}

	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}

	public List<CreditGroupDetailBean> getCredittables() {
		return credittables;
	}

	public void setCredittables(List<CreditGroupDetailBean> credittables) {
		this.credittables = credittables;
	}

	@AuditLoggable(fieldName = "credit_limit_days", displayName = "Credit Limit Days")
	public int getCreditLmtDays() {
		return creditLmtDays;
	}

	@AuditLoggable(fieldName = "group_name", displayName = "Gruope Name")
	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public void setCreditLmtDays(int creditLmtDays) {
		this.creditLmtDays = creditLmtDays;
	}

	@AuditLoggable(fieldName = "credit_limit_amt", displayName = "Credit Limit Amount")
	public int getCreditLmtAmt() {
		return creditLmtAmt;
	}

	public void setCreditLmtAmt(int creditLmtAmt) {
		this.creditLmtAmt = creditLmtAmt;
	}

}
