package com.feedertech.salesmktg.fLSQuotesReport;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/flsQuotesReport")
public class FLSQuotesReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FLSQuotesReportController.class);

	@Autowired
	FLSQuotesReportService sFLSQuotesReportService;

	@RequestMapping("/getReportData")
	public @ResponseBody FLSQuotesReportResultBean getReportData(@RequestBody FLSQuotesReportBean bean) throws CustomException {
		FLSQuotesReportResultBean bMLOWiseQuotationResultBean = new FLSQuotesReportResultBean();
		try {
			bMLOWiseQuotationResultBean.setObjMLOWiseQuotationBean(sFLSQuotesReportService.getReportData(bean));
			bMLOWiseQuotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bMLOWiseQuotationResultBean;
	}
}
