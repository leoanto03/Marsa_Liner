package com.feedertech.salesmktg.quotation;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import com.feedertech.common.util.BasicResultBean;

public class QuotationResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<QuotationBean> lQuotationBean;
	private List ldata;
	private String emailids;
	private String comments;
	private String daCode;
	private String emails;
    private String quotationNo;
    
    private List<Map<String, Object>> historyList;
    
    
	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	public String getEmails() {
		return emails;
	}

	public void setEmails(String emails) {
		this.emails = emails;
	}

	private List<TradeNotice> tradeNotice;
	public List<QuotationBean> getlQuotationBean() {
		return lQuotationBean;
	}

	public void setlQuotationBean(List<QuotationBean> lQuotationBean) {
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

	public List<Map<String, Object>> getHistoryList() {
		return historyList;
	}

	public void setHistoryList(List<Map<String, Object>> historyList) {
		this.historyList = historyList;
	}
	
	

	
}
