package com.feedertech.danaos;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DanaosMappingResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	List<DanaosMappingBean> lIwsAcHeadList;
	private List iwsAcHeadList;
	private List danoasAcHeadList;
	private List iwsSupplierList;
	private List danaosSupplierList;

	private List expensesTypeList;

	public List getExpensesTypeList() {
		return expensesTypeList;
	}

	public void setExpensesTypeList(List expensesTypeList) {
		this.expensesTypeList = expensesTypeList;
	}

	public List getIwsSupplierList() {
		return iwsSupplierList;
	}

	public void setIwsSupplierList(List iwsSupplierList) {
		this.iwsSupplierList = iwsSupplierList;
	}

	public List getDanaosSupplierList() {
		return danaosSupplierList;
	}

	public void setDanaosSupplierList(List danaosSupplierList) {
		this.danaosSupplierList = danaosSupplierList;
	}

	public List getDanoasAcHeadList() {
		return danoasAcHeadList;
	}

	public void setDanoasAcHeadList(List danoasAcHeadList) {
		this.danoasAcHeadList = danoasAcHeadList;
	}

	public List<DanaosMappingBean> getlIwsAcHeadList() {
		return lIwsAcHeadList;
	}

	public void setlIwsAcHeadList(List<DanaosMappingBean> lIwsAcHeadList) {
		this.lIwsAcHeadList = lIwsAcHeadList;
	}

	public List getIwsAcHeadList() {
		return iwsAcHeadList;
	}

	public void setIwsAcHeadList(List iwsAcHeadList) {
		this.iwsAcHeadList = iwsAcHeadList;
	}

}
