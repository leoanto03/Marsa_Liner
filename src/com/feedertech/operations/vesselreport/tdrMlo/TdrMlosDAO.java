package com.feedertech.operations.vesselreport.tdrMlo;

import java.util.List;

import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;

public interface TdrMlosDAO {

	public TdrMlosResultBean viewArrivalNotice(TdrMlosBean bean);

	public int getCount(TdrMlosBean bean);

	public List<TdrMlosReportBeanDtl> getviewDetLoading(TdrMlosBean bean);

	public List<TdrMlosReportBeanDtl> getview(TdrMlosBean bean);

	public List<SlotMessageDtlBean> getslotmsghdr(String voyage, String mloName, TdrMlosReportBeanDtl userArrivalNotice);

	public List<LoadingSummaryContainerBean> getViewLoadingSummaryDetails(String voyage, String subSlot);

}
