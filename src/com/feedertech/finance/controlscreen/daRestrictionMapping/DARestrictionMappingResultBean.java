package com.feedertech.finance.controlscreen.daRestrictionMapping;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DARestrictionMappingResultBean extends BasicResultBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private List vendorList;

	public List getVendorList() {
		return vendorList;
	}

	public void setVendorList(List vendorList) {
		this.vendorList = vendorList;
	}
	
	private List<DARestrictionMappingBean> lDARestrictionMappingBean;
	
	public List<DARestrictionMappingBean> getlDARestrictionMappingBean() {
		return lDARestrictionMappingBean;
	}

	public void setlDARestrictionMappingBean(List<DARestrictionMappingBean> lDARestrictionMappingBean) {
		this.lDARestrictionMappingBean = lDARestrictionMappingBean;
	}

}
