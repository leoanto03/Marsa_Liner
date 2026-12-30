package com.feedertech.salesmktg.transRevRpt;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.CommonUtilityBean;

public interface TransRevenueReportDAO {
	public List<TransRevenueReportBean> search(TransRevenueReportBean bean);

	public List<Map<String, Object>> generateExcel(TransRevenueReportBean bean);

	public List<TransAccountPostingBean> accountPosting(TransRevenueReportBean bean);
	public TransRevenueReportResultBean unallocatewithoutVoyage(TransRevenueReportBean bean);
	public TransRevenueReportResultBean unallocatevoyagespecific(TransRevenueReportBean bean);
	
	public List<Map<String, Object>> accountPostingExcel(TransRevenueReportBean bean);
	
	public List<Map<String, Object>> accountThcPostingExcel(TransRevenueReportBean bean);
	
	public List<Map<String, Object>> getVoyages(TransRevenueReportBean bean) ;
	
	public List<Map<String, Object>> accountThcVoyagePostingExcel(String voyage);
	
	public List<TransAccountPostingBean> accountTHCPosting(TransRevenueReportBean bean);

	public List<TransAccountPostingBean> accountSplitJv(TransAccountPostingBean transAccountPostingBean);
	
	public List<Map<String, Object>> generateTransPostingExcel(TransRevenueReportBean bean);
	
	public List<InvoiceApprovalBean> invoiceApproval(TransRevenueReportBean bean);
	
	public List<InvoiceApprovalBean> piaSchedulerInvoiceApproval(TransRevenueReportBean bean);


	public TransRevenueReportResultBean insertinvoiceApproval(List<InvoiceApprovalBean> lInvoiceApprovalBean);
	
	public List<InvoiceApprovalBean> getContainerDetails(InvoiceApprovalBean bean);
	
	public List<CommonUtilityBean> getRotationNumber(String voyageNo) ;

	public List<Map<String, Object>> generateTransPostingAllDataExcel(TransRevenueReportBean bean) ;
	
	public List<InvoiceApprovalBean> invoiceApprovalList(TransRevenueReportBean bean);
	
	public List<CommonUtilityBean> getLineCode();
	
	public TransRevenueReportResultBean portInvoice(TransRevenueReportBean bean);
	
	public int getLoading(String formCode);

}
