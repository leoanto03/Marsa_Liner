package com.feedertech.salesmktg.swapmaster;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class SwapMasterResultBean extends BasicResultBean{
	
	private List<SwapMasterBean> swapList;
	private SwapMasterBean masterBean;
	private List<SelectivityBean> partnerList;
	private List<CommonUtilityBean> portList;
	private List<SelectivityBean> payerList;
	private List<SelectivityBean> vendorList;

	
	public List<SelectivityBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<SelectivityBean> payerList) {
		this.payerList = payerList;
	}

	public List<CommonUtilityBean> getPortList() {
		return portList;
	}

	public void setPortList(List<CommonUtilityBean> portList) {
		this.portList = portList;
	}

	public List<SelectivityBean> getPartnerList() {
		return partnerList;
	}

	public void setPartnerList(List<SelectivityBean> partnerList) {
		this.partnerList = partnerList;
	}

	public SwapMasterBean getMasterBean() {
		return masterBean;
	}

	public void setMasterBean(SwapMasterBean masterBean) {
		this.masterBean = masterBean;
	}

	public List<SwapMasterBean> getSwapList() {
		return swapList;
	}

	public void setSwapList(List<SwapMasterBean> swapList) {
		this.swapList = swapList;
	}

	public List<SelectivityBean> getVendorList() {
		return vendorList;
	}

	public void setVendorList(List<SelectivityBean> vendorList) {
		this.vendorList = vendorList;
	}
	
	

}
