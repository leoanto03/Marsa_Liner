package com.feedertech.salesmktg.Quoteinv;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;


public class QuoteinvResultBean  extends BasicResultBean implements Serializable {
	
	
	private List<QuoteinvBean> lQuotationBean;
	private List<QuoteinvBean> lQuotationBean1;
	
	


	public List<QuoteinvBean> getlQuotationBean1() {
		return lQuotationBean1;
	}

	public void setlQuotationBean1(List<QuoteinvBean> lQuotationBean1) {
		this.lQuotationBean1 = lQuotationBean1;
	}

	public List<QuoteinvBean> getlQuotationBean() {
		return lQuotationBean;
	}

	public void setlQuotationBean(List<QuoteinvBean> lQuotationBean) {
		this.lQuotationBean = lQuotationBean;
	}
	
	

	

}
