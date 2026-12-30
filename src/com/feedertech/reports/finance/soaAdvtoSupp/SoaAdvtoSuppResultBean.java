package com.feedertech.reports.finance.soaAdvtoSupp;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SoaAdvtoSuppResultBean extends BasicResultBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	
	private List<SoaAdvtoSuppBean> soaAdvtoSuppBeanList;


	public List<SoaAdvtoSuppBean> getSoaAdvtoSuppBeanList() {
		return soaAdvtoSuppBeanList;
	}


	public void setSoaAdvtoSuppBeanList(List<SoaAdvtoSuppBean> soaAdvtoSuppBeanList) {
		this.soaAdvtoSuppBeanList = soaAdvtoSuppBeanList;
	}
	
	private List<SoaAdvtoSuppBean> soaBreakupBeanList;

	public List<SoaAdvtoSuppBean> getSoaBreakupBeanList() { return soaBreakupBeanList; }
	public void setSoaBreakupBeanList(List<SoaAdvtoSuppBean> soaBreakupBeanList) { 
	    this.soaBreakupBeanList = soaBreakupBeanList; 
	}
}
