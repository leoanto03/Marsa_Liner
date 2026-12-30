package com.feedertech.salesmktg.qtariff;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TariffResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<TariffBean> lQuotationBean;
	private List ldata;
	private String emailids;
	private String comments;
	private String daCode;
	private List<TradeNotice> tradeNotice;
	public List<TariffBean> getlQuotationBean() {
		return lQuotationBean;
	}

	public void setlQuotationBean(List<TariffBean> lQuotationBean) {
		this.lQuotationBean = lQuotationBean;
	}

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public String getEmailids() {
		return emailids;
	}

	public void setEmailids(String emailids) {
		this.emailids = emailids;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public List<TradeNotice> getTradeNotice() {
		return tradeNotice;
	}

	public void setTradeNotice(List<TradeNotice> tradeNotice) {
		this.tradeNotice = tradeNotice;
	}

	public String getDaCode() {
		return daCode;
	}

	public void setDaCode(String daCode) {
		this.daCode = daCode;
	}
	
	

	
}
