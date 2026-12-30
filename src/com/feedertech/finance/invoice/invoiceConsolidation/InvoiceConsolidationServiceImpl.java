package com.feedertech.finance.invoice.invoiceConsolidation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InvoiceConsolidationServiceImpl implements InvoiceConsolidationService {

	@Autowired
	private InvoiceConsolidationDAO invoiceConsolidationDAO;

	@Override
	public List<InvioceConsolidationBean> getInvoiceDtlList() throws Exception {
		return invoiceConsolidationDAO.getInvoiceDtlList();
	}

	@Override
	public List<InvioceConsolidationBean> getVoyageList() throws Exception {
		return invoiceConsolidationDAO.getVoyageList();
	}

	@Override
	public List<InvioceConsolidationBean> getInvoiceNumbers() throws Exception {
		return invoiceConsolidationDAO.getInvoiceNumbers();
	}

	@Override
	public List<InvioceConsolidationBean> getCustomerList(InvioceConsolidationBean consolidationBean) throws Exception {
		return invoiceConsolidationDAO.getCustomerList(consolidationBean);
	}

	@Override
	public List<InvioceConsolidationBean> getPortList(InvioceConsolidationBean consolidationBean) throws Exception {
		return invoiceConsolidationDAO.getPortList(consolidationBean);
	}

	@Override
	public List<Object> getInvoiceConsList(InvioceConsolidationBean consolidationBean) throws Exception {
		return invoiceConsolidationDAO.getInvoiceConsList(consolidationBean);
	}

	@Override
	public List<InvoiceContainerBean> getInvoiceContainerDtl(InvioceConsolidationBean consolidationBean) throws Exception {
		return invoiceConsolidationDAO.getInvoiceContainerDtl(consolidationBean);
	}
}
