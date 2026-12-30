package com.feedertech.commercial.bunkerLab.vendorTariff;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VendorTariffResultBean extends BasicResultBean{

	
	private VendorTariffBean VendorTariffBean;
	private List<VendorTariffBean> dataList;
	 
	
	public VendorTariffBean getVendorTariffBean() {
		return VendorTariffBean;
	}
	public void setVendorTariffBean(VendorTariffBean vendorTariffBean) {
		VendorTariffBean = vendorTariffBean;
	}
	
	
	public List<VendorTariffBean> getDataList() {
		return dataList;
	}
	public void setDataList(List<VendorTariffBean> dataList) {
		this.dataList = dataList;
	}
}
