package com.feedertech.commercial.bunkerReport;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class BunkerReportDTOBean {
	
	private List<ReportHeaderBean> reportHeaderList =new ArrayList<ReportHeaderBean>();
	private String finYear;
	public List<ReportHeaderBean> getReportHeaderList() {
		return reportHeaderList;
	}
	public void setReportHeaderList(List<ReportHeaderBean> reportHeaderList) {
		this.reportHeaderList = reportHeaderList;
	}
	public String getFinYear() {
		return finYear;
	}
	public void setFinYear(String finYear) {
		this.finYear = finYear;
	}

	
	

}
