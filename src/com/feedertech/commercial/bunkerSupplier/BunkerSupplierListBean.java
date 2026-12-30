package com.feedertech.commercial.bunkerSupplier;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BunkerSupplierListBean extends BasicResultBean {

	private String vendorCode;
	private String acctHeadCode;
	private String vendorName;
	private String vendorShortName;
	private String active;
	private String inactive;
	private List<BunkerSupplierListBean> supplierList;
	
	

	public List<BunkerSupplierListBean> getSupplierList() {
		return supplierList;
	}

	public void setSupplierList(List<BunkerSupplierListBean> supplierList) {
		this.supplierList = supplierList;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getAcctHeadCode() {
		return acctHeadCode;
	}

	public void setAcctHeadCode(String acctHeadCode) {
		this.acctHeadCode = acctHeadCode;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public String getVendorShortName() {
		return vendorShortName;
	}

	public void setVendorShortName(String vendorShortName) {
		this.vendorShortName = vendorShortName;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public String getInactive() {
		return inactive;
	}

	public void setInactive(String inactive) {
		this.inactive = inactive;
	}

}
