package com.feedertech.finance.controlscreen.tariff.pdatariff;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/pdaTariffMaster")
public class PdaTariffMasterController {

	private static final Logger LOG = LoggerFactory.getLogger(PdaTariffMasterController.class);

	@Autowired
	private PdaTariffMasterService pdaTariffMasterService;

	@RequestMapping("/list")
	public @ResponseBody PdaTariffMasterResultBean getList(@RequestParam("limit") int limit,
			@RequestParam("offset") int offset) {
		PdaTariffMasterResultBean result = new PdaTariffMasterResultBean();
		result.setlPdaTariffBean(pdaTariffMasterService.getList(limit, offset));
		result.setSuccess(true);
		return result;
	}

	@RequestMapping(value = "/edit", method = RequestMethod.POST)
	public @ResponseBody PdaTariffMasterBean edit(@RequestBody Integer pdaTariffId) {
		return pdaTariffMasterService.getById(pdaTariffId);
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public @ResponseBody boolean delete(@RequestBody Integer pdaTariffId) {
		return pdaTariffMasterService.delete(pdaTariffId);
	}

	@RequestMapping("/vessel")
	public @ResponseBody PdaTariffMasterResultBean getVessel() {
		PdaTariffMasterResultBean result = new PdaTariffMasterResultBean();
		result.setVesselList(pdaTariffMasterService.getVessel());
		result.setSuccess(true);
		return result;
	}

	@RequestMapping("/port")
	public @ResponseBody PdaTariffMasterResultBean getPort(@RequestParam("vesselCode") String vesselCode) {
		PdaTariffMasterResultBean result = new PdaTariffMasterResultBean();
		result.setPortList(pdaTariffMasterService.getPort(vesselCode));
		result.setSuccess(true);
		return result;
	}

	@RequestMapping("/currency")
	public @ResponseBody PdaTariffMasterResultBean getCurrency() {
		PdaTariffMasterResultBean result = new PdaTariffMasterResultBean();
		result.setCurrencyList(pdaTariffMasterService.getCurrency());
		result.setSuccess(true);
		return result;
	}

	@RequestMapping("/costType")
	public @ResponseBody PdaTariffMasterResultBean getCostType() {
		PdaTariffMasterResultBean result = new PdaTariffMasterResultBean();
		result.setCostTypeList(pdaTariffMasterService.getCostType());
		result.setSuccess(true);
		return result;
	}

	@RequestMapping(value = "/saveCostType", method = RequestMethod.POST)
	public @ResponseBody PdaTariffMasterResultBean saveCostType(@RequestBody PdaTariffCostDetailBean costType) {
		PdaTariffMasterResultBean result = new PdaTariffMasterResultBean();
		try {
			pdaTariffMasterService.saveCostType(costType);
			result.setSuccess(true);
		} catch (CustomException e) {
			result.setMessage(e.getCustomMessage());
		} catch (DuplicateKeyException e) {
			result.setMessage(costType.getCostTypeName() + " already exists");
		} catch (Exception e) {
			LOG.error(" Cost type save failed", e);
			result.setMessage("Not Saved!");
		}
		return result;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public @ResponseBody PdaTariffMasterResultBean save(@RequestBody PdaTariffMasterBean bean) {
		PdaTariffMasterResultBean result = new PdaTariffMasterResultBean();
		try {
			result.setPdaTariffId(pdaTariffMasterService.save(bean));
			result.setSuccess(true);
		} catch (CustomException e) {
			result.setMessage(e.getCustomMessage());
		} catch (Exception e) {
			LOG.error(" tariff Master save failed", e);
			result.setMessage("Not Saved!");
		}
		return result;
	}

	@RequestMapping(value = "/saveuploadfile", method = RequestMethod.POST)
	public @ResponseBody PdaTariffMasterResultBean saveuploadfile(@RequestParam("file") MultipartFile file,
			@RequestParam("pdaTariffId") int pdaTariffId, @RequestParam("fileType") String fileType) {
		PdaTariffMasterResultBean result = new PdaTariffMasterResultBean();
		try {
			pdaTariffMasterService.saveFile(pdaTariffId, fileType, file);
			result.setSuccess(true);
		} catch (CustomException e) {
			result.setMessage(e.getCustomMessage());
		} catch (Exception e) {
			LOG.error(" tariff Master file upload failed", e);
			result.setMessage("File upload failed");
		}
		return result;
	}
}
