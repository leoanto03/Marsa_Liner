package com.feedertech.finance.invoice.splitInvoice;

import java.util.List;

public interface SplitInvoiceService {

	public List<SplitInvoiceBean> getCustomerList() throws Exception;

	public List<SplitInvoiceBean> getPortList() throws Exception;

	public List<SplitInvoiceBean> getSurchargeList(SplitInvoiceBean splitInvoiceBean) throws Exception;

	public List<SplitInvoiceBean> getVoyageList(SplitInvoiceBean splitInvoiceBean) throws Exception;

	public List<SplitInvoiceBean> getContainerList() throws Exception;

	public List<SplitInvoiceBean> getInvoiceList(SplitInvoiceBean splitInvoiceBean, List<SplitInvoiceBean> surChargeList) throws Exception;

}
