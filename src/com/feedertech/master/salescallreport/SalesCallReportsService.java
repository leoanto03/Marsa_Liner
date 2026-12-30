package com.feedertech.master.salescallreport;

import java.util.List;

import com.feedertech.dashboardscreen.DashBoardResultBean;



public interface SalesCallReportsService {
	
	public List<SalesCallReportsBean> searchportDtl(SalesCallReportsBean objBookingReportBean) throws Exception;
	
	boolean excellExport(SalesCallReportsResultBean objBookingReportResultBean, SalesCallReportsBean objBookingReportBean, String pdfFile) throws Exception;

	public List<SalesCallReportsBean> getList();
	
	SalesCallReportsResultBean getDrpdownlist();
	
	public List<DashBoardResultBean> getdonutList(SalesCallReportsBean objBookingReportBean);

}
