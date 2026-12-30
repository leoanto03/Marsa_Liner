package com.feedertech.finance.invoice.invoiceConsolidation;

import java.util.List;

public interface InvoiceConsolidationService {

	public List<InvioceConsolidationBean> getInvoiceDtlList() throws Exception;

	public List<InvioceConsolidationBean> getVoyageList() throws Exception;

	public List<InvioceConsolidationBean> getInvoiceNumbers() throws Exception;

	public List<InvioceConsolidationBean> getCustomerList(InvioceConsolidationBean consolidationBean) throws Exception;

	public List<InvioceConsolidationBean> getPortList(InvioceConsolidationBean consolidationBean) throws Exception;

	public List<Object> getInvoiceConsList(InvioceConsolidationBean consolidationBean) throws Exception;

	public List<InvoiceContainerBean> getInvoiceContainerDtl(InvioceConsolidationBean consolidationBean) throws Exception;

}
