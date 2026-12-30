package com.feedertech.finance.invoice.invoiceConsolidation;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "/invoice/consolidation")
public class InvoiceConsolidationController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceConsolidationController.class);

	@Autowired
	private InvoiceConsolidationService invoiceConsolidationService;

	@RequestMapping(value = "/getInvoiceDtlList")
	public InvoiceConsolidationResultBean getInvoiceDtlList() throws Exception {
		InvoiceConsolidationResultBean consolidationResultBean = new InvoiceConsolidationResultBean();
		try {
			consolidationResultBean.setInvoiceDtlList(invoiceConsolidationService.getInvoiceDtlList());
			consolidationResultBean.setVoyageList(invoiceConsolidationService.getVoyageList());
			consolidationResultBean.setInvoiceNumbers(invoiceConsolidationService.getInvoiceNumbers());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return consolidationResultBean;
	}

	@RequestMapping(value = "/getCustomerAndPortList")
	public InvoiceConsolidationResultBean getCustomerAndPortList(@RequestBody InvioceConsolidationBean consolidationBean) throws Exception {
		InvoiceConsolidationResultBean consolidationResultBean = new InvoiceConsolidationResultBean();
		try {
			consolidationResultBean.setCustomerList(invoiceConsolidationService.getCustomerList(consolidationBean));
			consolidationResultBean.setPortList(invoiceConsolidationService.getPortList(consolidationBean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return consolidationResultBean;
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/getInvoiceConsList")
	public InvoiceConsolidationResultBean getInvoiceConsList(@RequestBody InvioceConsolidationBean consolidationBean) throws Exception {
		InvoiceConsolidationResultBean consolidationResultBean = new InvoiceConsolidationResultBean();
		List<Object> list = new ArrayList<Object>();
		try {
			list = invoiceConsolidationService.getInvoiceConsList(consolidationBean);
			consolidationResultBean.setInvoiceConsList((List<InvioceConsolidationBean>) list.get(0));
			consolidationResultBean.setTotalInvoiceConsBean((InvioceConsolidationBean) list.get(1));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return consolidationResultBean;
	}

	@RequestMapping(value = "/getInvoiceContainerDtl")
	public InvoiceConsolidationResultBean getInvoiceContainerDtl(@RequestBody InvioceConsolidationBean consolidationBean) throws Exception {
		InvoiceConsolidationResultBean consolidationResultBean = new InvoiceConsolidationResultBean();
		try {
			consolidationResultBean.setInvoiceContainerDtl(invoiceConsolidationService.getInvoiceContainerDtl(consolidationBean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return consolidationResultBean;
	}
}
