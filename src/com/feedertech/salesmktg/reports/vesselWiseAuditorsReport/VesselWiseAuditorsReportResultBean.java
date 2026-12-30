package com.feedertech.salesmktg.reports.vesselWiseAuditorsReport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VesselWiseAuditorsReportResultBean extends BasicResultBean {

	private List<VesselWiseAuditorsReportBean> lvesselWiseAuditorsReportBean;
	private List<VesselWiseAuditorsReportBean> lgeneralinvoicedtls;


	public List<VesselWiseAuditorsReportBean> getLgeneralinvoicedtls() {
		return lgeneralinvoicedtls;
	}

	public void setLgeneralinvoicedtls(List<VesselWiseAuditorsReportBean> lgeneralinvoicedtls) {
		this.lgeneralinvoicedtls = lgeneralinvoicedtls;
	}

	public List<VesselWiseAuditorsReportBean> getLvesselWiseAuditorsReportBean() {
		return lvesselWiseAuditorsReportBean;
	}

	public void setLvesselWiseAuditorsReportBean(List<VesselWiseAuditorsReportBean> lvesselWiseAuditorsReportBean) {
		this.lvesselWiseAuditorsReportBean = lvesselWiseAuditorsReportBean;
	}

}
