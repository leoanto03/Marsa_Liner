package com.feedertech.mis.billingProvision;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;

@Service
public class BillingProvisionServiceImpl implements BillingProvisionService {
	
	@Autowired
	BillingProvisionDAO objBillingProvision;
	
	@Override
	public List<SelectivityBean> getCompanyList() {
		return objBillingProvision.getCompanyList();
	}
	
	@Override
	public BillingProvisionResultBean getViewDetails(BillingProvisionBean bean) {
		BillingProvisionResultBean objBillingProvisionResultBean = new BillingProvisionResultBean();
		try {
			objBillingProvisionResultBean = objBillingProvision.getViewDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBillingProvisionResultBean;
	}

	@Override
	public String exportBillingProvisionExcel(String tillDate, String companyCode, String exportFilesPath) {
		String fileName = objBillingProvision.exportBillingProvisionExcel(tillDate, companyCode, exportFilesPath, false);
		return fileName;
	}
	
	@Override
	public BillingProvisionResultBean approveProvision(BillingProvisionBean objBillingProvisionBean) throws Exception {
		return objBillingProvision.approveProvision(objBillingProvisionBean);
	}
	
	@Override
	public BillingProvisionResultBean viewReportApprove(BillingProvisionBean bean) {
		BillingProvisionResultBean objBillingProvisionResultBean = new BillingProvisionResultBean();
		try {
			objBillingProvisionResultBean = objBillingProvision.viewReportApprove(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBillingProvisionResultBean;
	}
	
}
