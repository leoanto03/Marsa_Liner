package com.feedertech.finance.controlscreen.estimatesAfterCorrection;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceDtlBean;
import com.feedertech.finance.controlscreen.estimates.Estimates;

public interface EstimatesAfterCorrectionDao {
	
	public List<EstimatesAfterCorrectionBean> getList(String voyage, String port, String accountHead, int limit, int offset);

	public void deleteEntry(int id);

	public CommonUtilityBean approve(Estimates obj);
	
	public List<DisbursementInvoiceDtlBean> getChargeDifference(List<DisbursementInvoiceDtlBean> correctionChangesList, Integer costingSchedulerId);

}
