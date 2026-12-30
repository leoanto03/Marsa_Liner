package com.feedertech.salesmktg.mloWiseQuotation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/mLOWiseQuotation")
public class MLOWiseQuotationController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(MLOWiseQuotationController.class);

	@Autowired
	MLOWiseQuotationService sMLOWiseQuotationService;

	@RequestMapping("/getMloQuotation")
	public @ResponseBody MLOWiseQuotationResultBean getMlowiseQuotation(@RequestBody MLOWiseQuotationBean bean) throws CustomException {
		MLOWiseQuotationResultBean bMLOWiseQuotationResultBean = new MLOWiseQuotationResultBean();
		try {
			bMLOWiseQuotationResultBean.setlMLOWiseQuotationBean(sMLOWiseQuotationService.getMlowiseQuotation(bean));
			bMLOWiseQuotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bMLOWiseQuotationResultBean;
	}
	
	@RequestMapping("/getMloTransQuot")
	public @ResponseBody MLOWiseQuotationResultBean getMloTransQuot(@RequestBody MLOWiseQuotationBean bean) throws CustomException {
		MLOWiseQuotationResultBean bMLOWiseQuotationResultBean = new MLOWiseQuotationResultBean();
		try {
			bMLOWiseQuotationResultBean.setlMLOWiseQuotationBean(sMLOWiseQuotationService.getMlowiseTransQuotation(bean));
			bMLOWiseQuotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bMLOWiseQuotationResultBean;
	}
}
