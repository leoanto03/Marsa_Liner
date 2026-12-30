package com.feedertech.commercial.general.commercialInvoice;

import java.util.UUID;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/CommercialInvoice")
public class CommercialInvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CommercialInvoiceController.class);

	@Autowired
	CommercialInvoiceService commercialInvoiceService;


	@Autowired
	ServletContext context;

	@RequestMapping("/list")
	public @ResponseBody CommercialInvoiceResultBean getList(@RequestParam("finYear") String finYear) throws CustomException {
		CommercialInvoiceResultBean commercialInvoiceResultBean = new CommercialInvoiceResultBean();
		commercialInvoiceResultBean.setInsClaimList(commercialInvoiceService.getList(finYear));
		commercialInvoiceResultBean.setSuccess(true);
		return commercialInvoiceResultBean;
	}

	@RequestMapping("/insert")
	public @ResponseBody CommercialInvoiceResultBean insertInsClaim(@RequestBody CommercialInvoiceBean commercialInvoiceBean) throws CustomException {
		CommercialInvoiceResultBean commercialInvoiceResultBean = new CommercialInvoiceResultBean();
		commercialInvoiceResultBean.setSuccess(commercialInvoiceService.insertCommercialInvData(commercialInvoiceBean));
		return commercialInvoiceResultBean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody CommercialInvoiceResultBean updateInsClaim(@RequestBody CommercialInvoiceBean commercialInvoiceBean) throws CustomException {
		CommercialInvoiceResultBean commercialInvoiceResultBean = new CommercialInvoiceResultBean();
		commercialInvoiceResultBean.setSuccess(commercialInvoiceService.updateCommercialInvData(commercialInvoiceBean));
		return commercialInvoiceResultBean;
	}

	@RequestMapping(value = "/delete/{commercialNo}")
	public @ResponseBody CommercialInvoiceResultBean deleteCommercialInvoiceData(@PathVariable("commercialNo") String commercialNo) throws CustomException {
		CommercialInvoiceResultBean commercialInvoiceResultBean = new CommercialInvoiceResultBean();
		commercialInvoiceResultBean.setSuccess(commercialInvoiceService.deleteCommercialInvData(commercialNo));
		return commercialInvoiceResultBean;
	}

	@RequestMapping(value = "/exportExcel")
	public @ResponseBody CommercialInvoiceResultBean exportExcel(@RequestParam("finYear") String finYear, HttpServletRequest request) throws Exception {
		CommercialInvoiceResultBean result = new CommercialInvoiceResultBean();
		try {
			String fileName = UUID.randomUUID() + "_CIREPORT";
			commercialInvoiceService.exportExcel(finYear, ConfigurationProps.exportFilesPath,fileName);
			result.setCode(fileName);
			result.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;

	}

}
