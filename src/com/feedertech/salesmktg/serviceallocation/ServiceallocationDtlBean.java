package com.feedertech.salesmktg.serviceallocation;

import java.util.List;

public class ServiceallocationDtlBean {

	private String slot;
	private int tons;
	private int tues;
	private List<ServiceallocationBean> slotdetails;

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public int getTons() {
		return tons;
	}

	public void setTons(int tons) {
		this.tons = tons;
	}

	public int getTues() {
		return tues;
	}

	public void setTues(int tues) {
		this.tues = tues;
	}

	public List<ServiceallocationBean> getSlotdetails() {
		return slotdetails;
	}

	public void setSlotdetails(List<ServiceallocationBean> slotdetails) {
		this.slotdetails = slotdetails;
	}

}
