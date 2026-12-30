package com.feedertech.finance.controlscreen.vendorPortMapping;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VendorPortMappingResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List vendorList;

	public List getVendorList() {
		return vendorList;
	}

	public void setVendorList(List vendorList) {
		this.vendorList = vendorList;
	}

	private List<VendorPortMappingBean> lVendorPortMappingBean;

	public List<VendorPortMappingBean> getlVendorPortMappingBean() {
		return lVendorPortMappingBean;
	}

	public void setlVendorPortMappingBean(List<VendorPortMappingBean> lVendorPortMappingBean) {
		this.lVendorPortMappingBean = lVendorPortMappingBean;
	}

}
