
package com.feedertech.salesmktg.allquotation;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.mloWiseQuotation.MLOWiseQuotationService;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqService;

@Controller
@RequestMapping(value = "app/AllQuotation")
public class AllQuotationController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(AllQuotationController.class);

	@Autowired
	AllQuotationService objQuotationService;
	
	@Autowired
	private CustomerRateReqService objCustomerRateReqService;

	@Autowired
	MLOWiseQuotationService objMLOWiseQuotationService;

	
	@RequestMapping(value = "/searchQuoation", method = RequestMethod.POST)
	public @ResponseBody AllQuotationResultBean searchQuoation(@RequestBody AllQuotationBean quotationBean) throws CustomException {
		AllQuotationResultBean quotationResultBean = new AllQuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.searchQuoation(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	} 
	 

	@RequestMapping(value = "/getQuotation", method = RequestMethod.GET)
	public @ResponseBody AllQuotationResultBean getQuotation(@RequestParam String quotation) throws CustomException {
		
		AllQuotationResultBean quotationResultBean = new AllQuotationResultBean();
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getQuotation(quotation));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;

	}
 
	
	@RequestMapping("/excelexport")
	public @ResponseBody  AllQuotationResultBean getexcel(@RequestBody AllQuotationBean quotationBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		AllQuotationResultBean quotationResultBean = new AllQuotationResultBean();
		List<AllQuotationBean> lQuotationBean = new ArrayList<>();

		try {
			
			quotationBean.setlQuotationBean(objQuotationService.searchQuoation(quotationBean));


			objQuotationService.generateExcel(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);

		}
		return quotationResultBean;

	}
	
	

@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
public @ResponseBody AllQuotationResultBean getExcelReportExportList(
		@RequestBody AllQuotationBean objAllQuotationBean, HttpServletRequest request,
		HttpServletResponse response) throws CustomException {
	AllQuotationResultBean quotationResultBean = new AllQuotationResultBean();

	try {
	
		System.out.println("List Of  fee excel");
	//	objVesselReportResultBean.setSearchList(objQuotationService.searchportDtl(objVesselReportBean));
		quotationResultBean.setlQuotationBean(objQuotationService.searchQuoation(objAllQuotationBean));


		objQuotationService.excellExport(quotationResultBean, objAllQuotationBean,
				ConfigurationProps.exportFilesPath);

		quotationResultBean.setSuccess(true);
	} catch (Exception e) {
		System.out.println(e);

	}
	return quotationResultBean;
}

 
}
