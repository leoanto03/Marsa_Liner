package com.feedertech.finance.openingBalance;

import java.io.Serializable;
import java.util.List;

import com.feedertech.finance.invoice.invoicegenerate.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
//import com.mbk.master.mabl.MablBean;
//import com.mbk.master.mabl.MablContainerBean;


public class OpeningBalanceResultBean  extends BasicResultBean implements Serializable{

	private static final long serialVersionUID = 1L;

	private List<OpeningBalanceBean> openingBalanceList;
	private List<SelectivityBean> companyList;
	private List<SelectivityBean> currecncyList;
	private List<SelectivityBean> customerList;
	private List<OpeningBalanceBean> balanceBean;
	private OpeningBalanceBean bean;
	private List<SelectivityBean> vendorList;
	private List<SelectivityBean> accountList;
	public List<OpeningBalanceBean> getOpeningBalanceList() {
		return openingBalanceList;
	}
	public void setOpeningBalanceList(List<OpeningBalanceBean> openingBalanceList) {
		this.openingBalanceList = openingBalanceList;
	}
	public List<SelectivityBean> getCompanyList() {
		return companyList;
	}
	public void setCompanyList(List<SelectivityBean> companyList) {
		this.companyList = companyList;
	}
	public List<SelectivityBean> getCurrecncyList() {
		return currecncyList;
	}
	public void setCurrecncyList(List<SelectivityBean> currecncyList) {
		this.currecncyList = currecncyList;
	}
	public List<SelectivityBean> getCustomerList() {
		return customerList;
	}
	public void setCustomerList(List<SelectivityBean> customerList) {
		this.customerList = customerList;
	}
	public List<OpeningBalanceBean> getBalanceBean() {
		return balanceBean;
	}
	public void setBalanceBean(List<OpeningBalanceBean> balanceBean) {
		this.balanceBean = balanceBean;
	}
	public OpeningBalanceBean getBean() {
		return bean;
	}
	public void setBean(OpeningBalanceBean bean) {
		this.bean = bean;
	}
	public List<SelectivityBean> getVendorList() {
		return vendorList;
	}
	public void setVendorList(List<SelectivityBean> vendorList) {
		this.vendorList = vendorList;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public List<SelectivityBean> getAccountList() {
		return accountList;
	}
	public void setAccountList(List<SelectivityBean> accountList) {
		this.accountList = accountList;
	}
	
	 
}
