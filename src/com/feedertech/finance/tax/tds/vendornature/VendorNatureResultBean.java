package com.feedertech.finance.tax.tds.vendornature;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VendorNatureResultBean extends BasicResultBean implements Serializable {

	List<VendorNatureBean> vendorNatureBean;
	List<VendorNatureBean> vendorNatureBean1;

	public List<VendorNatureBean> getVendorNatureBean() {
		return vendorNatureBean;
	}

	public void setVendorNatureBean(List<VendorNatureBean> vendorNatureBean) {
		this.vendorNatureBean = vendorNatureBean;
	}

	public List<VendorNatureBean> getVendorNatureBean1() {
		return vendorNatureBean1;
	}

	public void setVendorNatureBean1(List<VendorNatureBean> vendorNatureBean1) {
		this.vendorNatureBean1 = vendorNatureBean1;
	}

}
