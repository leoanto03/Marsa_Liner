package com.feedertech.finance.transaction.cashflowledger;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public class CashflowResultBean {
	
	private List<CashflowBean> list;
	
	private List<SelectivityBean> selectivitybean;	
	
	private List<SelectivityBean> selectivitybean1;	
	
	private List<SelectivityBean> paymentList;	

	private List<CashflowBean> supplierListdp;
	
	private List<CashflowBean> supplierListdp1;

	public List<SelectivityBean> getPaymentList() {
		return paymentList;
	}
public List<CashflowBean> getSupplierListdp1() {
		return supplierListdp1;
	}

	public void setSupplierListdp1(List<CashflowBean> supplierListdp1) {
		this.supplierListdp1 = supplierListdp1;
	}
public String id;
public String vouchervalue;
	public String getId() {
	return id;
}

public String getVouchervalue() {
		return vouchervalue;
	}

	public void setVouchervalue(String vouchervalue) {
		this.vouchervalue = vouchervalue;
	}

public void setId(String id) {
	this.id = id;
}

	public List<CashflowBean> getSupplierListdp() {
		return supplierListdp;
	}

	public void setSupplierListdp(List<CashflowBean> supplierListdp) {
		this.supplierListdp = supplierListdp;
	}

	public void setPaymentList(List<SelectivityBean> paymentList) {
		this.paymentList = paymentList;
	}

	private List<String> listString;	
	
	
	
	

	public List<String> getListString() {
		return listString;
	}

	public void setListString(List<String> listString) {
		this.listString = listString;
	}

	public List<SelectivityBean> getSelectivitybean1() {
		return selectivitybean1;
	}

	public void setSelectivitybean1(List<SelectivityBean> selectivitybean1) {
		this.selectivitybean1 = selectivitybean1;
	}

	public List<SelectivityBean> getSelectivitybean() {
		return selectivitybean;
	}

	public void setSelectivitybean(List<SelectivityBean> selectivitybean) {
		this.selectivitybean = selectivitybean;
	}

	public List<CashflowBean> getList() {
		return list;
	}

	public void setList(List<CashflowBean> list) {
		this.list = list;
	}
	
	

}
