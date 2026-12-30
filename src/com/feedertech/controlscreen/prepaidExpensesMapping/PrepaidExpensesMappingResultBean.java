package com.feedertech.controlscreen.prepaidExpensesMapping;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class PrepaidExpensesMappingResultBean extends BasicResultBean {
	private PrepaidExpensesMappingBean preExpensesMapBean;
	private List<SelectivityBean> preExpCodeList;
	private List<SelectivityBean> expCodeList;
	private List<PrepaidExpensesMappingBean> listValue;
	
	public PrepaidExpensesMappingBean getPreExpensesMapBean() {
		return preExpensesMapBean;
	}
	public void setPreExpensesMapBean(PrepaidExpensesMappingBean preExpensesMapBean) {
		this.preExpensesMapBean = preExpensesMapBean;
	}
	public List<SelectivityBean> getPreExpCodeList() {
		return preExpCodeList;
	}
	public void setPreExpCodeList(List<SelectivityBean> preExpCodeList) {
		this.preExpCodeList = preExpCodeList;
	}
	public List<SelectivityBean> getExpCodeList() {
		return expCodeList;
	}
	public void setExpCodeList(List<SelectivityBean> expCodeList) {
		this.expCodeList = expCodeList;
	}
	public List<PrepaidExpensesMappingBean> getListValue() {
		return listValue;
	}
	public void setListValue(List<PrepaidExpensesMappingBean> listValue) {
		this.listValue = listValue;
	}
	
	
}
