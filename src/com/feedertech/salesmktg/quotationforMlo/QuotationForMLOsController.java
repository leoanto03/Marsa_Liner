package com.feedertech.salesmktg.quotationforMlo;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/quotationForMlo")
public class QuotationForMLOsController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(QuotationForMLOsController.class);

	@Autowired
	QuotationForMLOsService sQuotationForMLOsService;

	@RequestMapping("/getMloQuotation")
	public @ResponseBody void getMlowiseQuotation(@RequestBody QuotationForMLOsBean bean, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {

		try {
			sQuotationForMLOsService.quotationReportExpotExcel(bean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}

	@RequestMapping("/getMloQuotationsubmit")
	public @ResponseBody void getMlowiseQuotationSubmit(@RequestBody QuotationForMLOsBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			sQuotationForMLOsService.quotationReportSubmitExpotExcel(bean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}

	@RequestMapping("/getMloQuotationToday")
	public @ResponseBody void getMloQuotationToday(@RequestBody QuotationForMLOsBean bean, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {

		try {
			sQuotationForMLOsService.quotationReportTodayExpotExcel(bean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
}
