package com.feedertech.finance.transaction.freightmanifestInd;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class FreightReportIndResultBean extends BasicResultBean{
	
	private List<FreightReportIndBean> lfreightReportInd;

	public List<FreightReportIndBean> getLfreightReportInd() {
		return lfreightReportInd;
	}

	public void setLfreightReportInd(List<FreightReportIndBean> lfreightReportInd) {
		this.lfreightReportInd = lfreightReportInd;
	}
	
	

}
