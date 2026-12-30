package com.feedertech.mis.stackrebill;

import com.feedertech.common.util.BasicResultBean;

public class StackRebillResultBean  extends BasicResultBean {
	private String stack_usage_id;
	private String remarks;
	public String getStack_usage_id() {
		return stack_usage_id;
	}
	public void setStack_usage_id(String stack_usage_id) {
		this.stack_usage_id = stack_usage_id;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
