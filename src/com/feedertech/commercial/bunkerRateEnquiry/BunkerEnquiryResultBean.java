package com.feedertech.commercial.bunkerRateEnquiry;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BunkerEnquiryResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private List<BunkerEnquiry> lBunkerEnquiry;

	private BunkerEnquiry objBunkerBean;

	private List<BunkerEnquiry> supplierName;

	private List<BunkerEnquiry> bunkerRequest;

	private String id;

	private String text;

	public BunkerEnquiry getObjBunkerBean() {
		return objBunkerBean;
	}

	public void setObjBunkerBean(BunkerEnquiry objBunkerBean) {
		this.objBunkerBean = objBunkerBean;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<BunkerEnquiry> getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(List<BunkerEnquiry> supplierName) {
		this.supplierName = supplierName;
	}

	public List<BunkerEnquiry> getBunkerRequest() {
		return bunkerRequest;
	}

	public void setBunkerRequest(List<BunkerEnquiry> bunkerRequest) {
		this.bunkerRequest = bunkerRequest;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public List<BunkerEnquiry> getlBunkerEnquiry() {
		return lBunkerEnquiry;
	}

	public void setlBunkerEnquiry(List<BunkerEnquiry> lBunkerEnquiry) {
		this.lBunkerEnquiry = lBunkerEnquiry;
	}

}
