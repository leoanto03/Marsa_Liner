package com.feedertech.danaos.purchase;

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
@RequestMapping(value = "app/purchase")
public class PurchaseController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PurchaseController.class);
	@Autowired
	private PurchaseService purchaseService;

	// Getting List

	@RequestMapping("/list")
	public @ResponseBody
	PurchaseResultBean getpurchaseList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		PurchaseResultBean objPurchaceInvoiceResultBean = new PurchaseResultBean();

		if (offset < 5000) {
			try {
				objPurchaceInvoiceResultBean.setlPurchaceInvoiceResultBean(purchaseService.getpurchaseList(limit, offset));
				objPurchaceInvoiceResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objPurchaceInvoiceResultBean;
	}

	@RequestMapping("/view")
	public @ResponseBody
	PurchaseBean viewData(@RequestBody String inCode) throws Exception {
		PurchaseBean resultBean = new PurchaseBean();
		resultBean = purchaseService.viewData(inCode);
		return resultBean;

	}

}
