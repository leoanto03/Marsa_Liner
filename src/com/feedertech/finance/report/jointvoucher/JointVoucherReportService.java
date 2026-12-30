package com.feedertech.finance.report.jointvoucher;



public interface JointVoucherReportService {

	public String exportExcel(JointVoucherReportResultBean transRevenueReportResultBean, String filepath);
	
	public void excellexportCashflow(JointVoucherReportResultBean objWholeData, String exportFilesPath);

	public JointVoucherReportResultBean jvallocation(String voyage,double total,String jvDate);
}
