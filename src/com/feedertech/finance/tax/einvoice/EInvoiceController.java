package com.feedertech.finance.tax.einvoice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;

/**
 * E-Invoice Export (Finance &gt; Tax) : lists the sales (AR) or supplier (AP)
 * invoices of a period and exports them in the UAE e-invoice upload template.
 * Read-only; nothing is sent anywhere.
 * The beans of this package are named explicitly: finance.invoice.eInvoice has
 * classes of the same names, and equal default bean names stop the startup.
 */
@Controller("eInvoiceExportController")
@RequestMapping(value = "app/eInvoiceExport")
public class EInvoiceController {

	@Autowired
	private EInvoiceService objEInvoiceService;

	@RequestMapping(value = "/getDocuments", method = RequestMethod.POST)
	public @ResponseBody EInvoiceResultBean getDocuments(@RequestBody EInvoiceBean objEInvoiceBean) {
		EInvoiceResultBean objResultBean = new EInvoiceResultBean();
		try {
			objResultBean = objEInvoiceService.getDocuments(objEInvoiceBean);
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objResultBean.setMessage(e.getMessage());
		}
		return objResultBean;
	}

	/** The file is then downloaded through /filePath/. */
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody EInvoiceResultBean exportExcel(@RequestBody EInvoiceBean objEInvoiceBean) {
		EInvoiceResultBean objResultBean = new EInvoiceResultBean();
		try {
			objResultBean.setFileName(objEInvoiceService.exportExcel(ConfigurationProps.exportFilesPath, objEInvoiceBean));
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objResultBean.setMessage(e.getMessage());
		}
		return objResultBean;
	}
}
