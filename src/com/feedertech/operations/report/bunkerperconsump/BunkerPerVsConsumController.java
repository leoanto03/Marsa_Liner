package com.feedertech.operations.report.bunkerperconsump;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/bunkerPerConsum")
public class BunkerPerVsConsumController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BunkerPerVsConsumController.class);

	@Autowired
	private BunkerPerVsConsumService objBunkerPerVsConsumBeanService;

	@RequestMapping("/vessel")
	public @ResponseBody BunkerPerVsConsumResultBean getVessel() throws CustomException {
		BunkerPerVsConsumResultBean objBean = new BunkerPerVsConsumResultBean();

		try {
			objBean = objBunkerPerVsConsumBeanService.getvessel();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getBunkerCOnsumption")
	public @ResponseBody BunkerPerVsConsumResultBean getBunkerCOnsumption(@RequestBody BunkerPerVsConsumBean bean) throws CustomException {
		BunkerPerVsConsumResultBean objBean = new BunkerPerVsConsumResultBean();
		try {
			objBean.setlBunkerPerVsConsumBean(objBunkerPerVsConsumBeanService.getBunkerConsumption(bean.getMonth(), bean.getYear(), bean.getVessel(),bean.getVoyage(),"FO"));
			objBean.setlBunkerPerVsConsumBeanVLSFO(objBunkerPerVsConsumBeanService.getBunkerConsumption(bean.getMonth(), bean.getYear(), bean.getVessel(),bean.getVoyage(),"VLSFO"));
			objBean.setlBunkerPerVsConsumBeanGO(objBunkerPerVsConsumBeanService.getBunkerConsumption(bean.getMonth(), bean.getYear(), bean.getVessel(),bean.getVoyage(),"GO"));
			objBean.setlBunkerPerVsConsumBeanLSMGO(objBunkerPerVsConsumBeanService.getBunkerConsumption(bean.getMonth(), bean.getYear(), bean.getVessel(),bean.getVoyage(),"LSMGO"));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

}
