package com.feedertech.salesmktg.btlreports;

import java.util.ArrayList;
import java.util.List;

/**
 * Everything the noon report period export needs, read in four queries
 * (header + the three grids) instead of one round trip per report.
 */
public class NoonExportDataBean {

	private List<NoonReportEntryBean> headers = new ArrayList<NoonReportEntryBean>();
	private List<NoonExportCellBean> runningHrs = new ArrayList<NoonExportCellBean>();
	private List<NoonExportCellBean> purifier = new ArrayList<NoonExportCellBean>();
	private List<NoonExportCellBean> consumption = new ArrayList<NoonExportCellBean>();

	public List<NoonReportEntryBean> getHeaders() {
		return headers;
	}

	public void setHeaders(List<NoonReportEntryBean> headers) {
		this.headers = headers;
	}

	public List<NoonExportCellBean> getRunningHrs() {
		return runningHrs;
	}

	public void setRunningHrs(List<NoonExportCellBean> runningHrs) {
		this.runningHrs = runningHrs;
	}

	public List<NoonExportCellBean> getPurifier() {
		return purifier;
	}

	public void setPurifier(List<NoonExportCellBean> purifier) {
		this.purifier = purifier;
	}

	public List<NoonExportCellBean> getConsumption() {
		return consumption;
	}

	public void setConsumption(List<NoonExportCellBean> consumption) {
		this.consumption = consumption;
	}
}
