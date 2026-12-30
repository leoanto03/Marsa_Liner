package com.feedertech.finance.controlscreen.estimatesAfterCorrection;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceDtlBean;
import com.feedertech.finance.controlscreen.estimates.Estimates;

@Service
public class EstimatesAfterCorrectionServiceImpl implements EstimatesAfterCorrectionService {
	
	@Autowired
	private EstimatesAfterCorrectionDao estimatesDao;

	@Override
	public List<EstimatesAfterCorrectionBean> getList(String voyage, String port, String accountHead, int limit, int offset) {
		return estimatesDao.getList(voyage, port, accountHead, limit, offset);
	}

	@Override
	public void deleteEntry(int id) {
		estimatesDao.deleteEntry(id);
	}

	@Override
	public CommonUtilityBean approve(Estimates obj) {
		return estimatesDao.approve(obj);
	}
	
	@Override
	public List<DisbursementInvoiceDtlBean> getChargeDifference(String voyage, String port, String accountHead) {
		
		List<DisbursementInvoiceDtlBean> correctedList = new ArrayList<>();
		DisbursementInvoiceDtlBean bean = new DisbursementInvoiceDtlBean();
		bean.setVoyageCode(voyage);
		bean.setPortCode(port);
		bean.setAccountHeadCode(accountHead);
		bean.setRefreshBy("MANUAL");
		correctedList.add(bean);
		return estimatesDao.getChargeDifference(correctedList, null);
	}

}
