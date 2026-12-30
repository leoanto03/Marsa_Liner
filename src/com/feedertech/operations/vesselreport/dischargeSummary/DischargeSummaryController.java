package com.feedertech.operations.vesselreport.dischargeSummary;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SlotMessageResultBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryController;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDTOBean;

@Controller
@RequestMapping(value = "app/dischargeSummary")
public class DischargeSummaryController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(FinalLoadingSummaryController.class);

	@Autowired
	private DischargeSummaryService dischargeSummaryService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/viewSubmitReport", method = RequestMethod.POST)
	public @ResponseBody DischargeSummaryResultBean generateLoadingSummaryDetails(@RequestBody DischargeSummaryDTO objDischargeSummaryDTO)
			throws CustomException {
		DischargeSummaryResultBean objDischargeSummaryResultBean = new DischargeSummaryResultBean();
		DischargeSummaryResultBean objResultBean = new DischargeSummaryResultBean();
		try {
			objDischargeSummaryResultBean = dischargeSummaryService.getViewLoadingSummary(objDischargeSummaryDTO);
			objResultBean = dischargeSummaryService.checkDetailexist(objDischargeSummaryDTO);
			if (objResultBean.isSuccess()) {
				objDischargeSummaryResultBean.setConfirmed(objResultBean.isSuccess());
			} else {
				objDischargeSummaryResultBean.setConfirmed(objResultBean.isSuccess());
				objDischargeSummaryResultBean.setCode(objResultBean.getCode());
			}

			objDischargeSummaryResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "DischargeSummary.xml"));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objDischargeSummaryResultBean;

	}

	@RequestMapping(value = "/fetchingActivityService", method = RequestMethod.POST)
	public @ResponseBody DischargeSummaryResultBean fetChingActivityService(@RequestParam("voyageCode") String voyageCode) throws CustomException {
		DischargeSummaryResultBean objDischargeSummaryBean = new DischargeSummaryResultBean();
		try {

			objDischargeSummaryBean.setObjflsBean(dischargeSummaryService.getFecthingActivityService(voyageCode));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objDischargeSummaryBean;

	}

	@RequestMapping("/excelexport")
	public @ResponseBody DischargeSummaryResultBean excelExportLoadingSummary(@RequestBody LoadingSummaryDTOBean obJLoadingSummaryDTOBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		DischargeSummaryResultBean objDischargeSummaryResultBean = new DischargeSummaryResultBean();
		try {
			isSuccess = dischargeSummaryService.exportLaodingSummary(obJLoadingSummaryDTOBean, ConfigurationProps.exportFilesPath, "");
			objDischargeSummaryResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0119", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objDischargeSummaryResultBean;
	}

	@RequestMapping("/cofirmationTotteusandCont")
	public @ResponseBody DischargeSummaryResultBean insertConfirmationDetails(@RequestBody DischargeSummaryBean objBean) throws CustomException {
		boolean isSuccess = false;
		DischargeSummaryResultBean objResultBean = new DischargeSummaryResultBean();
		try {

			objResultBean = dischargeSummaryService.insertConfrimTotDetails(objBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objResultBean;
	}

	@RequestMapping("/sendMail")
	public @ResponseBody DischargeSummaryResultBean mailLoadingSummary(@RequestBody LoadingSummaryDTOBean obJLoadingSummaryDTOBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = true;
		DischargeSummaryResultBean objBean = new DischargeSummaryResultBean();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Email email = new Email();
		String userEmail = userDetail.getEmail();
		String[] ccEmailAddr = CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getEmail()).split(",");
		email.setFromEmailAddress(userEmail);
		email.setToEmailAddress(new String[] { userEmail });
		email.setCcEmailAddress(ccEmailAddr);
		email.setSubject("Discharge Summary ");
		email.setBodyText("This is Discharge Summary  ");
		System.out.println(userEmail);
		try {
			String fileName = "";
			if (!CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getFileName()).equals("")) {
				fileName = obJLoadingSummaryDTOBean.getFileName() + "_DS";
			} else {
				fileName = "DischargeSummary";
			}
			isSuccess = dischargeSummaryService.exportLaodingSummary(obJLoadingSummaryDTOBean, ConfigurationProps.exportFilesPath, fileName);
			if (isSuccess) {
				String pathName = ConfigurationProps.exportFilesPath + "/" + fileName + ".xlsx";
				MailUtility.sendMail(email, pathName);
				objBean.setSuccess(isSuccess);
			} else {
				objBean.setSuccess(isSuccess);
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/uploadfile")
	public @ResponseBody SlotMessageResultBean uploadFile(MultipartFile file, @RequestParam("vessel") String vessel,
			@RequestParam("voyage") String voyage, @RequestParam("pod") String pod) throws CustomException {
		SlotMessageResultBean slotMessageResultBean = new SlotMessageResultBean();
		String message = "";
		try {
			System.out.println("slot msg file upload method");
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				System.out.println("file name=" + fileName);
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = dischargeSummaryService.uploadFile(file, vessel, voyage, pod);

					if (message.contains("uploaded successfully!")) {
						slotMessageResultBean.setSuccess(true);
					} else {
						slotMessageResultBean.setSuccess(false);
					}

					slotMessageResultBean.setMessage(message);
				} else {
					slotMessageResultBean.setSuccess(false);
					message = "Not a valid file format";
					System.out.println("Not a valid file format");
					slotMessageResultBean.setMessage(message);
				}

			} else {
				slotMessageResultBean.setMessage("Not a valid file Content");
				slotMessageResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			slotMessageResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
		}
		return slotMessageResultBean;
	}

}
