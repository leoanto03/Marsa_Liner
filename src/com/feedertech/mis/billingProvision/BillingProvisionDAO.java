package com.feedertech.mis.billingProvision;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface BillingProvisionDAO {
	
	List<SelectivityBean> getCompanyList();
	
	public BillingProvisionResultBean getViewDetails(BillingProvisionBean bean);
	
	public String exportBillingProvisionExcel(String tillDate, String companyCode, String exportFilesPath, boolean excelFlag);
	
	public BillingProvisionResultBean approveProvision(BillingProvisionBean objBillingProvisionBean) throws Exception;
	
	public BillingProvisionResultBean viewReportApprove(BillingProvisionBean bean);

}
