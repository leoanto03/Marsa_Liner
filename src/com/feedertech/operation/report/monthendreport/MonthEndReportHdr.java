package com.feedertech.operation.report.monthendreport;

import java.util.ArrayList;
import java.util.List;

public class MonthEndReportHdr {
	
	private Integer monthEndReportHdrId;
	private String vesselCode;
	private List<MonthEndReportDtl> monthEndReportDtlList = new ArrayList<MonthEndReportDtl>();
	
	public Integer getMonthEndReportHdrId() {
		return monthEndReportHdrId;
	}
	public void setMonthEndReportHdrId(Integer monthEndReportHdrId) {
		this.monthEndReportHdrId = monthEndReportHdrId;
	}
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	public List<MonthEndReportDtl> getMonthEndReportDtlList() {
		return monthEndReportDtlList;
	}
	public void setMonthEndReportDtlList(List<MonthEndReportDtl> monthEndReportDtlList) {
		this.monthEndReportDtlList = monthEndReportDtlList;
	}
	
}
