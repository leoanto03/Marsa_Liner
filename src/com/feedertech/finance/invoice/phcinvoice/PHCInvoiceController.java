package com.feedertech.finance.invoice.phcinvoice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "phcinvoice")
public class PHCInvoiceController {

	public static final Logger logger = LoggerFactory.getLogger(PHCInvoiceController.class);

	@Autowired
	PHCInvoiceService objPHCInvoiceService;

	PHCInvoiceBean objPHCInvoiceBean;

	@RequestMapping("/list")
	public @ResponseBody PHCInvoiceBean getPHCList() throws CustomException {
		try {
			objPHCInvoiceBean = new PHCInvoiceBean();
			objPHCInvoiceBean.setPhcList(objPHCInvoiceService.getPHCList());

		} catch (Exception e) {
			//LOGGER.error("error occured on phc invoice" + e);
			throw new CustomException();
		}

		return objPHCInvoiceBean;

	}

	@RequestMapping("/getPolList")
	public @ResponseBody PHCInvoiceBean getPolList(@RequestParam("voyageName") String voyageName) throws CustomException {

		try {
			objPHCInvoiceBean = new PHCInvoiceBean();
			objPHCInvoiceBean.setPolList(objPHCInvoiceService.getPolList(voyageName));

		} catch (Exception e) {
			//LOGGER.error("error occured on phc invoice" + e);
			throw new CustomException();
		}
		return objPHCInvoiceBean;
	}

	@RequestMapping(value = "/getMloList", method = RequestMethod.POST)
	public @ResponseBody PHCInvoiceBean getMloList(@RequestBody PHCInvoiceBean objPHCInvoiceBean) throws CustomException {
		try {

			objPHCInvoiceBean.setMloList(objPHCInvoiceService.getMloList(objPHCInvoiceBean));

		} catch (Exception e) {
			//LOGGER.error("error occured on phc invoice" + e);
			throw new CustomException();
		}
		return objPHCInvoiceBean;
	}

	@RequestMapping("/getCustomer")
	public @ResponseBody PHCInvoiceBean getCustomer(@RequestParam("mloCode") String mloCpde) throws CustomException {

		try {
			objPHCInvoiceBean = new PHCInvoiceBean();
			objPHCInvoiceBean.setCustomerList(objPHCInvoiceService.getCustomer(mloCpde));

		} catch (Exception e) {
			//LOGGER.error("error occured on phc invoice" + e);
			throw new CustomException();
		}
		return objPHCInvoiceBean;

	}

}
