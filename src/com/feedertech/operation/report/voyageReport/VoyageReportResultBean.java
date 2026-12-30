package com.feedertech.operation.report.voyageReport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VoyageReportResultBean extends BasicResultBean {

	public List<VoyageReport> lVoyageReport;

	public List<VoyageReport> getlVoyageReport() {
		return lVoyageReport;
	}

	public void setlVoyageReport(List<VoyageReport> lVoyageReport) {
		this.lVoyageReport = lVoyageReport;
	}

}
