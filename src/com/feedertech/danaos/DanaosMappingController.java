package com.feedertech.danaos;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/danaos")
public class DanaosMappingController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DanaosMappingController.class);

	@Autowired
	DanaosMappingService danaosMappingService;

	@RequestMapping("/IWSAcHead")
	public @ResponseBody DanaosMappingResultBean getIwsAcHead() throws CustomException {
		DanaosMappingResultBean iwsAcHeadList = null;
		try {
			iwsAcHeadList = danaosMappingService.getIwsAcHead();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return iwsAcHeadList;

	}

	@RequestMapping("/DanoasAcHead")
	public @ResponseBody DanaosMappingResultBean getDanoasAcHead() throws CustomException {
		DanaosMappingResultBean danoasAcHeadList = null;
		try {
			danoasAcHeadList = danaosMappingService.getDanoasAcHead();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return danoasAcHeadList;

	}

	@RequestMapping("/IWSSupplier")
	public @ResponseBody DanaosMappingResultBean getIWSSupplier() throws CustomException {
		DanaosMappingResultBean iwsSupplierList = null;
		try {
			iwsSupplierList = danaosMappingService.getIWSSupplier();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return iwsSupplierList;

	}

	@RequestMapping("/listSupplierMapping")
	public @ResponseBody DanaosMappingResultBean getSupplierMappingList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		DanaosMappingResultBean objDanaosMappingResultBean = new DanaosMappingResultBean();

		if (offset < 5000) {
			try {
				objDanaosMappingResultBean.setlIwsAcHeadList(danaosMappingService.getSupplierMappingList(limit, offset));
				objDanaosMappingResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objDanaosMappingResultBean;
	}

	@RequestMapping("/listAccMapping")
	public @ResponseBody DanaosMappingResultBean getAccMappingList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		DanaosMappingResultBean objDanaosMappingResultBean = new DanaosMappingResultBean();

		if (offset < 5000) {
			try {
				objDanaosMappingResultBean.setlIwsAcHeadList(danaosMappingService.getAccMappingList(limit, offset));
				objDanaosMappingResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objDanaosMappingResultBean;
	}

	@RequestMapping("/DanaosSupplier")
	public @ResponseBody DanaosMappingResultBean getDanaosSupplier() throws CustomException {
		DanaosMappingResultBean danaosSupplierList = null;
		try {
			danaosSupplierList = danaosMappingService.getDanaosSupplier();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return danaosSupplierList;

	}

	@RequestMapping(value = "/addAccMapping", method = RequestMethod.POST)
	public @ResponseBody boolean addSimaAccMapping(@RequestBody DanaosMappingBean objDanaosMappingBean) throws CustomException {
		boolean isSuccess = false;
		DanaosMappingResultBean objDanaosMappingResultBean = new DanaosMappingResultBean();
		try {

			isSuccess = danaosMappingService.addSimaAccMapping(objDanaosMappingBean);
			objDanaosMappingResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping(value = "/addSupplierMapping", method = RequestMethod.POST)
	public @ResponseBody boolean addSimaSupplierMapping(@RequestBody DanaosMappingBean objDanaosMappingBean) throws CustomException {
		boolean isSuccess = false;
		DanaosMappingResultBean objDanaosMappingResultBean = new DanaosMappingResultBean();
		try {

			isSuccess = danaosMappingService.addSimaSupplierMapping(objDanaosMappingBean);
			objDanaosMappingResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

}
