package com.feedertech.finance.invoice.petrapurchaseinvoice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PrintPurchaseInvoiceBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceService;

@RestController
@RequestMapping(value = "app/petraPurchaseInvoice")
public class PetraPurchaseInvoiceController {

	@Autowired
	private PetraPurchaseInvoiceService petraPurchaseInvoiceService;
	
	
	@RequestMapping("/getList")
	public  @ResponseBody List<Map<String,Object>> getList()  {
		
		return  petraPurchaseInvoiceService.getList();
	}
	
	@RequestMapping("/getViewData")
	public @ResponseBody PetraPurchaseInvoiceBean getViewData(@RequestParam("purInvNo") String purInvoiceNo) throws Exception {

		PetraPurchaseInvoiceBean objBean = new PetraPurchaseInvoiceBean();
		objBean = petraPurchaseInvoiceService.getPetraPurchaseInvoiceForView(purInvoiceNo);

		return objBean;
	}
}
