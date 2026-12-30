package com.feedertech.danaos.danaospurchaseinvoice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/danaosPurchaseInvoice")
public class DanaosPurchaseInvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(DanaosPurchaseInvoiceController.class);

	@Autowired
	private DanaosPurchaseInvoiceService danaosPurchaseIInvoiceService;

	@RequestMapping("/list")
	public @ResponseBody DanaosPurchaseInvoiceResultBean getDanaosPurchaseInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		DanaosPurchaseInvoiceResultBean objDanaosPurchaseInvoiceResultBean = new DanaosPurchaseInvoiceResultBean();

		if (offset < 5000) {
			try {
				objDanaosPurchaseInvoiceResultBean.setlDanaosPurchaseInvoiceBean(danaosPurchaseIInvoiceService.getDanaosPurchaseInvoiceList(limit, offset));
				objDanaosPurchaseInvoiceResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objDanaosPurchaseInvoiceResultBean;
	}

	@RequestMapping("/listview")
	public @ResponseBody DanaosPurchaseInvoiceBean getDanaosPurchaseInvoiceList(@RequestBody String invoiceNO) {

		DanaosPurchaseInvoiceBean danaosPurchaseInvoiceBean = new DanaosPurchaseInvoiceBean();
		danaosPurchaseInvoiceBean = danaosPurchaseIInvoiceService.getDanaosPurchaseInvoiceList(invoiceNO);
		return danaosPurchaseInvoiceBean;

	}
}
