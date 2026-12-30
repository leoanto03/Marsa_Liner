package com.feedertech.salesmktg.generalRateIncrease;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/generalRateIncreament")
public class GRIController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(GRIController.class);
	@Autowired
	GRIService sGRIService;

	@RequestMapping("/surcharge")
	public @ResponseBody GRIResultBean getSurcharges() throws CustomException {
		GRIResultBean bGRIResultBean = new GRIResultBean();
		try {
			bGRIResultBean.setlGRIBean(sGRIService.getSurcharges());
			bGRIResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bGRIResultBean;
	}

	@RequestMapping("/modifyGRI")
	public @ResponseBody GRIResultBean getquotationsRecords(@RequestBody GRIBean bean) throws CustomException {
		GRIResultBean bGRIResultBean = new GRIResultBean();
		try {
			bGRIResultBean.setlGRIBean(sGRIService.getquotationsRecords(bean));
			bGRIResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bGRIResultBean;
	}

	@RequestMapping("/grincreament")
	public @ResponseBody void increaseQuotSurcharges(@RequestBody GRIBean lbean) throws CustomException {

		try {
			sGRIService.increaseQuotSurcharges(lbean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}

}
