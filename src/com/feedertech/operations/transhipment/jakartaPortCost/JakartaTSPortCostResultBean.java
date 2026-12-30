package com.feedertech.operations.transhipment.jakartaPortCost;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class JakartaTSPortCostResultBean extends BasicResultBean {

	private List listRateControlBean;
	private List<JakartaTSPortCostBean> lRateControlBean;
	private List<JakartaTSPortCostBean> exchangerateBean;
	private String quotationNo;
	private List ldata;
	
	
	public List getLdata() {
		return ldata;
	}
	public void setLdata(List ldata) {
		this.ldata = ldata;
	}
	public String getQuotationNo() {
		return quotationNo;
	}
	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}
	public List getListRateControlBean() {
		return listRateControlBean;
	}
	public void setListRateControlBean(List listRateControlBean) {
		this.listRateControlBean = listRateControlBean;
	}
	public List<JakartaTSPortCostBean> getlRateControlBean() {
		return lRateControlBean;
	}
	public void setlRateControlBean(List<JakartaTSPortCostBean> lRateControlBean) {
		this.lRateControlBean = lRateControlBean;
	}
	public List<JakartaTSPortCostBean> getExchangerateBean() {
		return exchangerateBean;
	}
	public void setExchangerateBean(List<JakartaTSPortCostBean> exchangerateBean) {
		this.exchangerateBean = exchangerateBean;
	}
	
	
	
	
}
