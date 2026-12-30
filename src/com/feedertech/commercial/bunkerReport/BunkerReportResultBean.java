package com.feedertech.commercial.bunkerReport;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class BunkerReportResultBean extends BasicResultBean {
	public BunkerReportResultBean(){
		super();
	}

	private static final long serialVersionUID = 1L;

	private List<ReportHeaderBean> reportHeaderList =new ArrayList<ReportHeaderBean>();
	private List<BunkerReportBean> bunkerList;
	private List<BunkerReportBean> bunkerRateList;
	private List<BunkerReportBean> vesselList;

	
	private String finYear;
	private String port;
	private ChartBean chartBean;
	
	
	public List<BunkerReportBean> getVesselList() {
		return vesselList;
	}
	public void setVesselList(List<BunkerReportBean> vesselList) {
		this.vesselList = vesselList;
	}
	public List<ReportHeaderBean> getReportHeaderList() {
		return reportHeaderList;
	}
	public void setReportHeaderList(List<ReportHeaderBean> reportHeaderList) {
		this.reportHeaderList = reportHeaderList;
	}
	public List<BunkerReportBean> getBunkerList() {
		return bunkerList;
	}
	public void setBunkerList(List<BunkerReportBean> bunkerList) {
		this.bunkerList = bunkerList;
	}
	public List<BunkerReportBean> getBunkerRateList() {
		return bunkerRateList;
	}
	public void setBunkerRateList(List<BunkerReportBean> bunkerRateList) {
		this.bunkerRateList = bunkerRateList;
	}
	public String getFinYear() {
		return finYear;
	}
	public void setFinYear(String finYear) {
		this.finYear = finYear;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public ChartBean getChartBean() {
		return chartBean;
	}
	public void setChartBean(ChartBean chartBean) {
		this.chartBean = chartBean;
	}
	
	
	  
	
}
