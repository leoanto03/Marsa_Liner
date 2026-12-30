package com.feedertech.commercial.bunkerRateSurvayor.surveyorReportEntry;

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
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/surveyreportentry")
public class SurveyorReportEntryController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SurveyorReportEntryController.class);

	@Autowired
	private SurveyorReportEntryService objSurveyorEntryService;

	@RequestMapping("/list")
	public @ResponseBody SurveyorReportEntryResultBean getSurveyorReportEntryHdrList(@RequestParam("limit") int limit,
			@RequestParam("offset") int offset) throws CustomException {
		SurveyorReportEntryResultBean objResultBean = new SurveyorReportEntryResultBean();
		try {

			objResultBean.setlSurveyorReportEntryBean(objSurveyorEntryService.getSurveyorReportEntryHdrList(limit, offset));
			objResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody SurveyorReportEntryResultBean saveJVAgreeData(@RequestBody SurveyorReportEntryBean objSurveyorEntryBean)
			throws CustomException {
		SurveyorReportEntryResultBean objSurveyorReportEntryBean = new SurveyorReportEntryResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objSurveyorReportEntryBean.setlSurveyorReportEntryBean(objSurveyorEntryService.saveSurveyEntryData(objSurveyorEntryBean, userId));
			objSurveyorReportEntryBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objSurveyorReportEntryBean;
	}

	@RequestMapping("/getSurveyReportEntryDetailforEdit")
	public @ResponseBody SurveyorReportEntryBean getSurveyReportEntryDetailforEdit(@RequestParam("surveyorEntryNo") String surveyorEntryNo) {
		SurveyorReportEntryBean objSurveyorReportEntryBean = new SurveyorReportEntryBean();
		try {
			objSurveyorReportEntryBean = objSurveyorEntryService.getSurveyReportEntryDetailforEdit(surveyorEntryNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objSurveyorReportEntryBean;
	}

	@RequestMapping("/update")
	public @ResponseBody SurveyorReportEntryResultBean updateSREntryData(@RequestBody SurveyorReportEntryBean objSurveyorEntryBean)
			throws CustomException {
		SurveyorReportEntryResultBean objSurveyorReportEntryBean = new SurveyorReportEntryResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objSurveyorReportEntryBean.setlSurveyorReportEntryBean(objSurveyorEntryService.updateSurveyEntryData(objSurveyorEntryBean, userId));
			objSurveyorReportEntryBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objSurveyorReportEntryBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody SurveyorReportEntryResultBean deleteSRDatas(@RequestParam("surveyorEntryNo") String surveyorEntryNo) {
		boolean isSucess = false;
		SurveyorReportEntryResultBean objResultBean = new SurveyorReportEntryResultBean();
		try {
			isSucess = objSurveyorEntryService.deleteSRDatas(surveyorEntryNo);
			objResultBean.setSuccess(isSucess);

		} catch (Exception e) {
			objResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
		}
		return objResultBean;
	}

	@RequestMapping("/getArrangedBunkerConfirmList")
	public @ResponseBody SurveyorReportEntryResultBean getArrangedBunkerConfirmList() throws CustomException {
		SurveyorReportEntryResultBean objResultBean = new SurveyorReportEntryResultBean();

		try {
			objResultBean.setlSelectivityBean(objSurveyorEntryService.getArrangedBunkerConfirmList());
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objResultBean;
	}

	@RequestMapping("/getBunkerConfirmDetails")
	public @ResponseBody SurveyorReportEntryBean getBunkerConfirmDetails(@RequestParam("bunkerConfNo") String bunkerConfNo) {
		SurveyorReportEntryBean objSurveyorReportEntryBean = new SurveyorReportEntryBean();
		try {
			objSurveyorReportEntryBean = objSurveyorEntryService.getBunkerConfirmDetails(bunkerConfNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return objSurveyorReportEntryBean;
	}
}
