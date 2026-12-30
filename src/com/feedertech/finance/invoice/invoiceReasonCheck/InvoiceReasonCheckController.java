package com.feedertech.finance.invoice.invoiceReasonCheck;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

/**
 * Read-only "Invoice Reason Check" screen (Finance &gt; Invoice).
 *
 * Lets a user pick a Bill of Lading and a Quotation and reports why the BL is
 * (or is not) invoiceable against that quotation. The matching logic mirrors
 * the Pending-BL report's getShowList / getMessage reason logic, applied to a
 * single user-supplied (BL, quotation) pair.
 */
@Controller
@RequestMapping(value = "invoiceReasonCheck")
public class InvoiceReasonCheckController {

	private static Logger LOGGER = LoggerFactory.getLogger(InvoiceReasonCheckController.class);

	@Autowired
	InvoiceReasonCheckService invoiceReasonCheckService;

	/** BL dropdown. */
	@RequestMapping(value = "/listBl")
	public @ResponseBody InvoiceReasonCheckResultBean listBl() throws CustomException {
		InvoiceReasonCheckResultBean resultBean = new InvoiceReasonCheckResultBean();
		try {
			resultBean.setlBlList(invoiceReasonCheckService.getBlList());
			resultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error loading BL list", e);
			throw new CustomException();
		}
		return resultBean;
	}

	/** Quotation dropdown for the chosen BL. */
	@RequestMapping(value = "/listQuotation")
	public @ResponseBody InvoiceReasonCheckResultBean listQuotation(@RequestParam("blNo") String blNo) throws CustomException {
		InvoiceReasonCheckResultBean resultBean = new InvoiceReasonCheckResultBean();
		try {
			resultBean.setlQuotationList(invoiceReasonCheckService.getQuotationList(blNo));
			resultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error loading quotation list", e);
			throw new CustomException();
		}
		return resultBean;
	}

	/** Diagnose: why is this BL not invoiced for this quotation? */
	@RequestMapping(value = "/findReason")
	public @ResponseBody InvoiceReasonCheckResultBean findReason(@RequestBody InvoiceReasonCheckBean bean) throws CustomException {
		InvoiceReasonCheckResultBean resultBean = new InvoiceReasonCheckResultBean();
		try {
			resultBean = invoiceReasonCheckService.findReason(bean);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error finding invoice reason", e);
			throw new CustomException();
		}
		return resultBean;
	}
}
