package com.feedertech.master.prePlanCalen;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;



public class PrePlanResultBean extends BasicResultBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	private String message;
	private boolean success;
	private List<PrePlanDetailBean> list;
	private List<PrePlanDetailBean> salescalenDtl;
	private PrePlanBean prePlanBean;
	
	
	public PrePlanBean getPrePlanBean() {
		return prePlanBean;
	}
	public void setPrePlanBean(PrePlanBean prePlanBean) {
		this.prePlanBean = prePlanBean;
	}
	public List<PrePlanDetailBean> getSalescalenDtl() {
		return salescalenDtl;
	}
	public void setSalescalenDtl(List<PrePlanDetailBean> salescalenDtl) {
		this.salescalenDtl = salescalenDtl;
	}
	public List<PrePlanDetailBean> getList() {
		return list;
	}
	public void setList(List<PrePlanDetailBean> list) {
		this.list = list;
	}
	public String getMessage() {
		return message;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	
}
