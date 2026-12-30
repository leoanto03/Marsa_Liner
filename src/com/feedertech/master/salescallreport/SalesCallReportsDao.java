package com.feedertech.master.salescallreport;

import java.util.List;

import com.feedertech.dashboardscreen.DashBoardResultBean;



public interface SalesCallReportsDao {
	
	public List<SalesCallReportsBean> getList();
	
	public List<SalesCallReportsBean> searchportDtl(SalesCallReportsBean objBookingReportBean) throws Exception;

	SalesCallReportsResultBean getDrpdownlist();
	
	public List<DashBoardResultBean> getdonutList(SalesCallReportsBean objBookingReportBean);
	

}
