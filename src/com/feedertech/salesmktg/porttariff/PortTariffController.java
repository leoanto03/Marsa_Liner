package com.feedertech.salesmktg.porttariff;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/portTariff")
public class PortTariffController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortTariffController.class);

	@Autowired
	PortTariffService objPortTariffService;

	@RequestMapping("/dropdown")
	public @ResponseBody PortTariffResultBean getDropDownValue() throws CustomException {
		PortTariffResultBean bPortTariffResultBean = new PortTariffResultBean();
		try {
			bPortTariffResultBean.setLdata(objPortTariffService.getDropDownValue());
			bPortTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffResultBean;
	}

	@RequestMapping("/chargeType")
	public @ResponseBody PortTariffResultBean getChargesType() throws CustomException {
		PortTariffResultBean bPortTariffResultBean = new PortTariffResultBean();
		try {
			bPortTariffResultBean.setlPortTariffBean(objPortTariffService.getChargesType());
			bPortTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffResultBean;
	}

	@RequestMapping("/currency")
	public @ResponseBody PortTariffResultBean getCurrency() throws CustomException {
		PortTariffResultBean bPortTariffResultBean = new PortTariffResultBean();
		try {
			bPortTariffResultBean.setlPortTariffBean(objPortTariffService.getCurrency());
			bPortTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffResultBean;
	}

	@RequestMapping("/slabOn")
	public @ResponseBody PortTariffResultBean getSlabOn() throws CustomException {
		PortTariffResultBean bPortTariffResultBean = new PortTariffResultBean();
		try {
			bPortTariffResultBean.setlPortTariffBean(objPortTariffService.getSlabOn());
			bPortTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffResultBean;
	}

	@RequestMapping("/search")
	public @ResponseBody PortTariffResultBean searchPortTariff(@RequestBody PortTariffBean bean) throws CustomException {
		PortTariffResultBean bPortTariffResultBean = new PortTariffResultBean();
		try {
			bPortTariffResultBean.setlPortTariffBean(objPortTariffService.searchPortTariff(bean));
			bPortTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffResultBean;
	}

	@RequestMapping("/view")
	public @ResponseBody PortTariffResultBean viewPortTariff(@RequestBody PortTariffBean bean) throws CustomException {
		PortTariffResultBean bPortTariffResultBean = new PortTariffResultBean();
		try {
			bPortTariffResultBean.setlPortTariffBean(objPortTariffService.viewPortTariff(bean));
			bPortTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffResultBean;
	}

	@RequestMapping("/checkChargeType")
	public @ResponseBody PortTariffResultBean getChargesType(@RequestBody String chargesType) throws CustomException {
		PortTariffResultBean bPortTariffResultBean = new PortTariffResultBean();
		try {

			bPortTariffResultBean.setSuccess(objPortTariffService.checkChargeType(chargesType));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffResultBean;
	}

	@RequestMapping("/insertChargeType")
	public @ResponseBody PortTariffResultBean insertChargeType(@RequestBody PortTariffBean bean) throws CustomException {
		PortTariffResultBean bPortTariffResultBean = new PortTariffResultBean();
		try {

			bPortTariffResultBean = objPortTariffService.insertChargeType(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffResultBean;
	}

	@RequestMapping("/copy")
	public @ResponseBody boolean copyPorttariff(@RequestBody PortTariffBean bean) throws CustomException {
		boolean delete = false;
		try {
			objPortTariffService.copyPorttariff(bean);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}

	@RequestMapping("/save")
	public @ResponseBody CommonUtilityBean savePorttariff(@RequestBody PortTariffBean bean) throws CustomException {
		CommonUtilityBean resultBean = new CommonUtilityBean();
		try {
			resultBean = objPortTariffService.insertPorttariff(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;

	}

	@RequestMapping("/saveAsNew")
	public @ResponseBody CommonUtilityBean saveAsNew(@RequestBody PortTariffBean bean) throws CustomException {
		CommonUtilityBean resultBean = new CommonUtilityBean();
		try {
			resultBean = objPortTariffService.insertPorttariff(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;

	}
	
	@RequestMapping("/updatee")
	public @ResponseBody boolean updatePorttariff(@RequestBody PortTariffBean bean) throws CustomException {
		boolean delete = false;
		try {
			objPortTariffService.updatePorttariff(bean);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();

		}
		return delete;

	}

	@RequestMapping("/edit")
	public @ResponseBody PortTariffResultBean editPortTariff(@RequestBody String id) throws CustomException {
		PortTariffResultBean bPortTariffResultBean = new PortTariffResultBean();
		try {
			bPortTariffResultBean.setLdata(objPortTariffService.editPortTariff(id));
			bPortTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffResultBean;
	}

	@RequestMapping("/deletePortTariff")
	public @ResponseBody boolean deletePortTariff(@RequestBody int id) throws CustomException {
		boolean delete = false;
		try {
			objPortTariffService.deletePortTariff(id);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
}
