package com.feedertech.finance.invoice.deadfreight;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "deadfreight")
public class DeadFreightController {

	public static final Logger logger = LoggerFactory.getLogger(DeadFreightController.class);

	@Autowired
	DeadFreightService objDeadFreightService;

	DeadFreightBean objDeadFreightBean;

	@RequestMapping(value = "/getCustomerList")
	public @ResponseBody DeadFreightBean getCustomerList() throws CustomException {

		objDeadFreightBean = new DeadFreightBean();
		try {
			objDeadFreightBean.setCustomerList(objDeadFreightService.getCustomerList());
		} catch (Exception e) {
			//LOGGER.error("error occured at customerList" + e);
			throw new CustomException();
		}

		return objDeadFreightBean;

	}

	@RequestMapping(value = "/getVesselList")
	public @ResponseBody DeadFreightBean getVesselList() throws CustomException {
		objDeadFreightBean = new DeadFreightBean();
		try {

			objDeadFreightBean.setVesselList(objDeadFreightService.getVesselList());
		} catch (Exception e) {
			//LOGGER.error("error occured at vesselList" + e);

			throw new CustomException();

		}

		return objDeadFreightBean;

	}

	@RequestMapping(value = "/getVoyageList")
	public @ResponseBody DeadFreightBean getVoyageList(@RequestParam String vesselName) throws CustomException {
		objDeadFreightBean = new DeadFreightBean();
		try {
			objDeadFreightBean.setVoyageList(objDeadFreightService.getVoyageList(vesselName));
		} catch (Exception e) {
			//LOGGER.error("error occuerd at voyageList" + e);
		}
		return objDeadFreightBean;

	}

	@RequestMapping(value = "/getSlotList")
	public @ResponseBody DeadFreightBean getSlotList() throws CustomException {
		objDeadFreightBean = new DeadFreightBean();
		try {
			objDeadFreightBean.setSlotList(objDeadFreightService.getSlotList());
		} catch (Exception e) {
			//LOGGER.error("error occured at slotList" + e);
		}
		return objDeadFreightBean;

	}

}
