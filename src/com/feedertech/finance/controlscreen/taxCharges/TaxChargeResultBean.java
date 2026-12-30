package com.feedertech.finance.controlscreen.taxCharges;

import java.io.Serializable;
import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class TaxChargeResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private TaxChargeBean taxchargeBean = new TaxChargeBean();

	private List<TaxChargeBean> subTaxList;

	public List<TaxChargeBean> getSubTaxList() {
		return subTaxList;
	}

	public void setSubTaxList(List<TaxChargeBean> subTaxList) {
		this.subTaxList = subTaxList;
	}

	private List<TaxChargeBean> taxList;
	


	public List<TaxChargeBean> getTaxList() {
		return taxList;
	}

	public void setTaxList(List<TaxChargeBean> taxList) {
		this.taxList = taxList;
	}

	private List<TaxChargeBean> valueList;

	public List<TaxChargeBean> getValueList() {
		return valueList;
	}

	public void setValueList(List<TaxChargeBean> valueList) {
		this.valueList = valueList;
	}

	private List<TaxChargeBean> typeList;
	


	public List<TaxChargeBean> getTypeList() {
		return typeList;
	}

	public void setTypeList(List<TaxChargeBean> typeList) {
		this.typeList = typeList;
	}

	private List<SelectivityBean> acctList;

	public TaxChargeBean getManageTax() {
		return taxchargeBean;
	}

	public void setManageTax(TaxChargeBean taxchargeBean) {
		this.taxchargeBean = taxchargeBean;
	}

	public List<SelectivityBean> getAcctList() {
		return acctList;
	}

	public void setAcctList(List<SelectivityBean> acctList) {
		this.acctList = acctList;
	}

	private String accountCode;

	public String getAccountCode() {
		return accountCode;
	}

	public void setAccountCode(String accountCode) {
		this.accountCode = accountCode;
	}
}
