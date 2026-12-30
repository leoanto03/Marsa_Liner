package com.feedertech.finance.invoice.rfooginvoice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.finance.invoice.InvoiceService;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceService;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/rfooginvoice")
public class RfoogInvoiceController {
	
	@Autowired
	GeneralInvoiceService objGeneralInvoiceService;
	
	@Autowired
	private InvoiceService invoiceService;

	@Autowired
	RfoogInvoiceService rfoogInvoiceService;
	
	@Autowired
	AuditLogDAO auditLogDao;
 
	@RequestMapping("/getContainerDetails")
	public @ResponseBody RfoogInvoiceBean getStatusList(@RequestBody RfoogInvoiceBean containerId) {

		RfoogInvoiceBean bean = new RfoogInvoiceBean();
		try {
			bean = rfoogInvoiceService.getStackData(containerId);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	@RequestMapping("/generateInvoice")
	public @ResponseBody RfoogInvoiceResultBean add(@RequestBody RfoogInvoiceResultBean obj) throws Exception {
		RfoogInvoiceResultBean  bean = new RfoogInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		for(RfoogInvoiceBean bean1:obj.getLrfoogInvoiceBean()){
			bean = rfoogInvoiceService.add(bean1, userId);
		}
		
		return bean;
	}
	
	@RequestMapping("/list")
	public @ResponseBody RfoogInvoiceResultBean getGeneralInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws Exception {
		RfoogInvoiceResultBean objGeneralInvoiceResultBean = new RfoogInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objGeneralInvoiceResultBean.setLrfoogInvoiceBean(rfoogInvoiceService.getGeneralInvoiceList(limit, offset, formCode, userId));
		objGeneralInvoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3615", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objGeneralInvoiceResultBean;
	}
	
	@RequestMapping("/search")
	public @ResponseBody RfoogInvoiceResultBean getSearch(@RequestBody RfoogInvoiceBean bean) throws Exception {
		RfoogInvoiceResultBean objGeneralInvoiceResultBean = new RfoogInvoiceResultBean();
		objGeneralInvoiceResultBean.setLrfoogInvoiceBean(rfoogInvoiceService.getPendingInvoiceList(bean));
		objGeneralInvoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3615", "", "SEARCH");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objGeneralInvoiceResultBean;
	}
	
	@RequestMapping("/print")
	public ModelAndView printGeneralInvoice(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/invoice/rfoog/rfoogInvoicePrint");
		PrintRfOOGInvoiceBean invoice = rfoogInvoiceService.getRFOOGInvoiceDtl(invoiceNo);
		obj.addObject("invoice", invoice);
		obj.addObject("payerIndia", invoice.getPayementcenter());
		return obj;
	}
	
	/*@RequestMapping("/print")
	public ModelAndView printGeneralInvoice(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("/finance/invoice/rfoog/rfoogInvoicePrint");
	
		PrintRfOOGInvoiceBean objGeneralInvoiceBean = new PrintRfOOGInvoiceBean();
		objGeneralInvoiceBean = RfoogInvoiceService.getGeneralInvoiceForView(invoiceNo);
		
		obj.addObject("generalInvoiceList", objGeneralInvoiceBean);
		

		return obj;
	}*/
}
