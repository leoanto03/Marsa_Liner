package com.feedertech.finance.invoice.deadfreight;

import java.util.List;

public class DeadFreightBean {

	public List vesselList;
	public List voyageList;
	public List slotList;
	public List customerList;

	public String id;
	public String text;

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public List getSlotList() {
		return slotList;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public void setSlotList(List slotList) {
		this.slotList = slotList;
	}

	public List getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List customerList) {
		this.customerList = customerList;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

}
