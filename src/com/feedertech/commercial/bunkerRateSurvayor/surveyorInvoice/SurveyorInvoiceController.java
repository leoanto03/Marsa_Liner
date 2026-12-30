package com.feedertech.commercial.bunkerRateSurvayor.surveyorInvoice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/surveyorInvoice")
public class SurveyorInvoiceController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SurveyorInvoiceController.class);

	@Autowired
	SurveyorInvoiceService surveyorInvoiceService;

	@RequestMapping("/getArrangedBunkerConfirmList")
	public @ResponseBody SurveyorInvoiceResultBean getArrangedBunkerConfirmList() throws CustomException {
		SurveyorInvoiceResultBean objResultBean = new SurveyorInvoiceResultBean();

		try {
			objResultBean.setlSelectivityBean(surveyorInvoiceService.getArrangedBunkerConfirmList());
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody SurveyorInvoiceResultBean saveSurInvoiceData(@RequestBody SurveyorInvoiceBean objSurveyorInvoiceBean) throws CustomException {
		SurveyorInvoiceResultBean objResultBean = new SurveyorInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objResultBean.setlSurveyorInvoiceBean(surveyorInvoiceService.saveSurInvoiceData(objSurveyorInvoiceBean, userId));
			objResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objResultBean;
	}

	@RequestMapping("/list")
	public @ResponseBody SurveyorInvoiceResultBean getSurveyorInvoiceHdrList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException {
		SurveyorInvoiceResultBean objResultBean = new SurveyorInvoiceResultBean();
		try {

			objResultBean.setlSurveyorInvoiceBean(surveyorInvoiceService.getSurveyorInvoiceHdrList(limit, offset));
			objResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objResultBean;
	}

	@RequestMapping("getSurveyInvoiceDetailforEdit")
	public @ResponseBody SurveyorInvoiceBean getSurveyInvoiceDetailforEdit(@RequestParam("surveyorInvoiceNo") String surveyorInvoiceNo)
			throws CustomException {
		SurveyorInvoiceBean objBean = new SurveyorInvoiceBean();
		try {

			objBean = surveyorInvoiceService.getSurveyInvoiceDetailforEdit(surveyorInvoiceNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/update")
	public @ResponseBody boolean updateSurInvoiceData(@RequestBody SurveyorInvoiceBean objSurveyorInvoiceBean) throws CustomException {
		SurveyorInvoiceResultBean objResultBean = new SurveyorInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isSuccess = false;
		try {
			isSuccess = surveyorInvoiceService.updateSurInvoiceData(objSurveyorInvoiceBean, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}

	@RequestMapping("/approve")
	public @ResponseBody PurchaseInvoiceResultBean approveSurInvoiceData(@RequestBody SurveyorInvoiceBean objSurveyorInvoiceBean)
			throws CustomException {
		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isSuccess = false;
		try {
			objResultBean = surveyorInvoiceService.approveSurInvoiceData(objSurveyorInvoiceBean, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody SurveyorInvoiceResultBean deleteSRDatas(@RequestParam("surveyorInvoiceNo") String surveyorInvoiceNo) {
		boolean isSucess = false;
		SurveyorInvoiceResultBean objResultBean = new SurveyorInvoiceResultBean();
		try {
			isSucess = surveyorInvoiceService.deleteSurInvDatas(surveyorInvoiceNo);
			objResultBean.setSuccess(isSucess);

		} catch (Exception e) {
			objResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
		}
		return objResultBean;
	}

}
