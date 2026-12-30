package com.feedertech.salesmktg.serviceallocation;

import java.util.List;

public class ServiceallocationRowBean {

	private String service;
	private String allocId;

	private List<ServiceallocationBean> serviceallocation;
	private List<ServiceallocationBean> slotttable;

	public List<ServiceallocationBean> getSlotttable() {
		return slotttable;
	}

	public void setSlotttable(List<ServiceallocationBean> slotttable) {
		this.slotttable = slotttable;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public List<ServiceallocationBean> getServiceallocation() {
		return serviceallocation;
	}

	public void setServiceallocation(List<ServiceallocationBean> serviceallocation) {
		this.serviceallocation = serviceallocation;
	}

	public void setSuccess(boolean b) {
		// TODO Auto-generated method stub

	}

	public String getAllocId() {
		return allocId;
	}

	public void setAllocId(String allocId) {
		this.allocId = allocId;
	}

}
