package com.feedertech.salesmktg.chargetype;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/chargeTypeMaster")
public class ChargeTypesController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ChargeTypesController.class);

	@Autowired
	ChargeTypesService objChargeTypesService;

	@RequestMapping("/chargeType")
	public @ResponseBody ChargeTypesResultBean getChargesType() throws CustomException {
		ChargeTypesResultBean bChargeTypesResultBean = new ChargeTypesResultBean();
		try {
			bChargeTypesResultBean.setLChargeTypesBean(objChargeTypesService.getChargesType());
			bChargeTypesResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bChargeTypesResultBean;
	}

	@RequestMapping("/checkChargeType")
	public @ResponseBody ChargeTypesResultBean getChargesType(@RequestBody String chargesType) throws CustomException {
		ChargeTypesResultBean bChargeTypesResultBean = new ChargeTypesResultBean();
		try {

			bChargeTypesResultBean.setSuccess(objChargeTypesService.checkChargeType(chargesType));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bChargeTypesResultBean;
	}

	@RequestMapping("/editcheckChargeType")
	public @ResponseBody ChargeTypesResultBean editcheckChargeType(@RequestBody ChargeTypesBean bean) throws CustomException {
		ChargeTypesResultBean bChargeTypesResultBean = new ChargeTypesResultBean();
		try {

			bChargeTypesResultBean.setSuccess(objChargeTypesService.editcheckChargeType(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bChargeTypesResultBean;
	}

	@RequestMapping("/insertChargeType")
	public @ResponseBody ChargeTypesResultBean insertChargeType(@RequestBody ChargeTypesBean bean) throws CustomException {
		ChargeTypesResultBean bChargeTypesResultBean = new ChargeTypesResultBean();
		try {

			bChargeTypesResultBean = objChargeTypesService.insertChargeType(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bChargeTypesResultBean;
	}

	@RequestMapping("/updateChargeType")
	public @ResponseBody ChargeTypesResultBean updateChargeType(@RequestBody ChargeTypesBean bean) throws CustomException {
		ChargeTypesResultBean bChargeTypesResultBean = new ChargeTypesResultBean();
		try {

			bChargeTypesResultBean = objChargeTypesService.updateChargeType(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bChargeTypesResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody ChargeTypesResultBean insertChargeType(@RequestBody String code) throws CustomException {
		ChargeTypesResultBean bChargeTypesResultBean = new ChargeTypesResultBean();
		try {

			bChargeTypesResultBean.setSuccess(objChargeTypesService.deleteChargeType(code));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bChargeTypesResultBean;
	}

	@RequestMapping("/editChargeType")
	public @ResponseBody ChargeTypesResultBean editChargeType(@RequestBody String chargeCode) throws CustomException {
		ChargeTypesResultBean bChargeTypesResultBean = new ChargeTypesResultBean();
		try {

			bChargeTypesResultBean.setLChargeTypesBean(objChargeTypesService.editChargeType(chargeCode));
			bChargeTypesResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bChargeTypesResultBean;
	}
}
