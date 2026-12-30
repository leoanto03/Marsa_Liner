package com.feedertech.commercial.bunkerRateSurvayor.surveyorNotification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.FileUploadUtillity;
import com.feedertech.master.user.UserDetail;

@RestController
@RequestMapping(value = "bunkerSurveyor/notification")
public class SurveyorNotificationController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SurveyorNotificationController.class);

	@Autowired
	SurveyorNotificationService surveyorNotificationService;

	@Value("${file.upload.filebunkerUpload.serverPath}")
	private String uploadFileSrvPath;

	@Value("${file.upload.filebunkerUpload.absolutePath}")
	private String uploadFileAbsPath;

	@RequestMapping(value = "/list")
	public SurveyorNotificationResultBean getSurveyorNotificationList(@RequestBody String formCode) {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			notificationResultBean = surveyorNotificationService.getSurveyorNotificationList(formCode, userDetails.getUserId());
			notificationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return notificationResultBean;
	}
	
	@RequestMapping(value = "/listArgd")
	public SurveyorNotificationResultBean getSurveyorNotificationArgdList(@RequestBody String formCode) {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			notificationResultBean = surveyorNotificationService.getSurveyorNotificationArgdList(formCode, userDetails.getUserId());
			notificationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return notificationResultBean;
	}
	
	@RequestMapping(value = "/surveyorReportlist")
	public SurveyorNotificationResultBean getSurveyorReportList(@RequestBody SurveyorReportBean objBean ) {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			notificationResultBean = surveyorNotificationService.getSurveyorReportList(objBean.getFromDate(),objBean.getToDate(),objBean.getSurveyor());
			notificationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return notificationResultBean;
	}
	

	@RequestMapping(value = "/arrangeSurveyor")
	public SurveyorNotificationResultBean arrangeSurveyor(@RequestBody SurveyorNotificationBean notificationBean) {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		try {
			notificationResultBean = surveyorNotificationService.arrangeSurveyor(notificationBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return notificationResultBean;
	}
	
	@RequestMapping(value = "/arrangeWithoutSurveyor")
	public SurveyorNotificationResultBean arrangeWithoutSurveyor(@RequestBody SurveyorNotificationBean notificationBean) {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		try {
			notificationResultBean = surveyorNotificationService.arrangeWithoutSurveyor(notificationBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return notificationResultBean;
	}	

	@RequestMapping("/resendMailArrangedSurveyor")
	public SurveyorNotificationResultBean resendMailArrangedSurveyor(@RequestBody SurveyorNotificationBean notificationBean) {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		try {
			notificationResultBean = surveyorNotificationService.resendMailArrangedSurveyor(notificationBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return notificationResultBean;
	}

	@RequestMapping(value = "/uploadfile", method = RequestMethod.POST)
	public @ResponseBody SurveyorNotificationResultBean uploadfile(MultipartFile file, String bcNo) throws CustomException {
		SurveyorNotificationResultBean resultBean = new SurveyorNotificationResultBean();
		try {
			if (!file.isEmpty()) {
				String uplFileName = FileUploadUtillity.uploadFileHandlerWithOutRandomNumber(file, uploadFileAbsPath, uploadFileSrvPath,
						bcNo + "_" + file.getOriginalFilename());
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				SurveyorNotificationBean objSurveyorNotificationBean = new SurveyorNotificationBean();
				objSurveyorNotificationBean.setFilePath(uplFileName);
				objSurveyorNotificationBean.setEmpId(userDetails.getUserId());
				objSurveyorNotificationBean.setBunkerConf(bcNo);

				if (surveyorNotificationService.uploadfile(objSurveyorNotificationBean)) {
					resultBean.setSuccess(true);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@RequestMapping(value = "/downloadfile", method = RequestMethod.POST)
	public @ResponseBody SurveyorNotificationResultBean downloadfile(String bcNo) throws CustomException {
		SurveyorNotificationResultBean resultBean = new SurveyorNotificationResultBean();
		try {
			String filePath = surveyorNotificationService.downloadfile(bcNo);
			System.out.println("filePath :" + filePath);
			resultBean.setFilePath(filePath);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/sendMailToMaster")
	public SurveyorNotificationResultBean sendMailToMaster(@RequestBody SurveyorNotificationBean objBean ) {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		try {

			 notificationResultBean = surveyorNotificationService.sendMailToMaster(objBean);
			notificationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return notificationResultBean;
	}

}
