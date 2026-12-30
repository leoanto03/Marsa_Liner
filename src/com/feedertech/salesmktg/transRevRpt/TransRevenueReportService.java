package com.feedertech.salesmktg.transRevRpt;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public interface TransRevenueReportService {
	public List<TransRevenueReportBean> search(TransRevenueReportBean bean);

	public void exportExcel(TransRevenueReportResultBean transRevenueReportResultBean, String filepath);

	public List<TransAccountPostingBean> accountPosting(TransRevenueReportBean bean);
	public TransRevenueReportResultBean unallocatewithoutVoyage(TransRevenueReportBean bean);
	

	public void postingexportExcel(TransRevenueReportResultBean bean, String path);

	public void thcpostingexportExcel(TransRevenueReportResultBean bean, String path);
	
	public List<TransAccountPostingBean> accountTHCPosting(TransRevenueReportBean bean);

	public List<TransAccountPostingBean> accountSplitJv(TransAccountPostingBean transAccountPostingBean);
	
	public void exportTranscostExcel(TransRevenueReportResultBean bean, String path) ;
	
	public List<InvoiceApprovalBean> invoiceApproval(TransRevenueReportBean bean);
	
	public List<InvoiceApprovalBean> piaSchedulerInvoiceApproval(TransRevenueReportBean bean);

	public TransRevenueReportResultBean insertinvoiceApproval(List<InvoiceApprovalBean> getlInvoiceApprovalBean);
	
	public List<InvoiceApprovalBean> getContainerDetails(InvoiceApprovalBean bean);
	
	public List<CommonUtilityBean> getRotationNumber(String voyageNo) ;
	
	public void exportTranscostAllDataExcel(TransRevenueReportResultBean bean, String path);
	
	public void invoiceApprovalList(TransRevenueReportBean bean, String filepath, String fileNme);

	public TransRevenueReportResultBean unallocatevoyagespecific(TransRevenueReportBean transRevenueReportBean);

	void excellexport(TransRevenueReportResultBean objWholeData, String filepath, String fileNme);
	public List<CommonUtilityBean> getLineCode();
	
	public TransRevenueReportResultBean portInvoice(TransRevenueReportBean bean);
	
	public int getLoading(String formCode);

	
}
