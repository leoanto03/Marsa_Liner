package com.feedertech.finance.invoice.splitInvoice;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoiceConsolidation.InvoiceConsolidationController;

@RestController
@RequestMapping("/invoice/splitInvoice")
public class SplitInvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceConsolidationController.class);

	@Autowired
	private SplitInvoiceService splitInvoiceService;

	@RequestMapping(value = "/getSplitInvoiceHdrList", method = RequestMethod.POST)
	public SplitInvoiceResultBean getSplitInvoiceHdrList() throws Exception {
		SplitInvoiceResultBean splitInvoiceResultBean = new SplitInvoiceResultBean();
		try {
			splitInvoiceResultBean.setCustomerList(splitInvoiceService.getCustomerList());
			splitInvoiceResultBean.setPortList(splitInvoiceService.getPortList());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return splitInvoiceResultBean;
	}

	@RequestMapping(value = "/getSplitInvoiceHdrListOnCustomer", method = RequestMethod.POST)
	public SplitInvoiceResultBean getSplitInvoiceHdrListOnCustomer(@RequestBody SplitInvoiceBean splitInvoiceBean) throws Exception {
		SplitInvoiceResultBean invoiceResultBean = new SplitInvoiceResultBean();

		try {
			invoiceResultBean.setSurchargeList(splitInvoiceService.getSurchargeList(splitInvoiceBean));
			invoiceResultBean.setVoyageList(splitInvoiceService.getVoyageList(splitInvoiceBean));
			invoiceResultBean.setContainerList(splitInvoiceService.getContainerList());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return invoiceResultBean;
	}

	@RequestMapping(value = "/getInvoiceList", method = RequestMethod.POST)
	public SplitInvoiceResultBean getInvoiceList(@RequestBody SplitInvoiceBean splitInvoiceBean) throws Exception {
		SplitInvoiceResultBean splitInvoiceResultBean = new SplitInvoiceResultBean();
		List<SplitInvoiceBean> surChargeList = new ArrayList<SplitInvoiceBean>();
		try {
			surChargeList = splitInvoiceService.getSurchargeList(splitInvoiceBean);
			splitInvoiceResultBean.setInvoiceList(splitInvoiceService.getInvoiceList(splitInvoiceBean, surChargeList));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return splitInvoiceResultBean;
	}
}
