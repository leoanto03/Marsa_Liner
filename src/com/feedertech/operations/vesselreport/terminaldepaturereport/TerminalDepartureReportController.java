package com.feedertech.operations.vesselreport.terminaldepaturereport;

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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryController;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryDTO;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryResultBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDTOBean;

@Controller
@RequestMapping(value = "app/terminaldeparture")
public class TerminalDepartureReportController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(FinalLoadingSummaryController.class);

	@Autowired
	private TerminalDepartureReportService terminalDepartureReportService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/viewSubmitReport", method = RequestMethod.POST)
	public @ResponseBody FinalLoadingSummaryResultBean generateLoadingSummaryDetails(@RequestBody FinalLoadingSummaryDTO objFinalLoadingSummaryDTO)
			throws CustomException {
		FinalLoadingSummaryResultBean objFinalLoadingSummaryResultBean = new FinalLoadingSummaryResultBean();
		try {
			System.out.println("Hai=" + objFinalLoadingSummaryDTO.getPol());
			String pol = "";
			int polSeq = 0;
			if (objFinalLoadingSummaryDTO.getPol() != null && !objFinalLoadingSummaryDTO.getPol().isEmpty()) {
				String polArr[] = objFinalLoadingSummaryDTO.getPol().trim().split("-");
				polSeq = Integer.parseInt(polArr[0]);
				pol = polArr[1];
				System.out.println("pol=" + pol);
			}
			objFinalLoadingSummaryResultBean = terminalDepartureReportService.getViewLoadingSummary(objFinalLoadingSummaryDTO);
			objFinalLoadingSummaryResultBean.setTdrHeader(terminalDepartureReportService.vesselDetails(objFinalLoadingSummaryDTO.getVessel(),
					objFinalLoadingSummaryDTO.getVoyage(), pol, polSeq, objFinalLoadingSummaryDTO.getPod()));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objFinalLoadingSummaryResultBean;

	}

	@RequestMapping(value = "/fetchingActivityService", method = RequestMethod.POST)
	public @ResponseBody FinalLoadingSummaryResultBean fetChingActivityService(@RequestParam("voyageCode") String voyageCode) throws CustomException {
		FinalLoadingSummaryResultBean objResultBean = new FinalLoadingSummaryResultBean();
		try {
			objResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "TerminalDepartureReport.xml"));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0121", "", "View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objResultBean;

	}

	@RequestMapping("/excelexport")
	public @ResponseBody FinalLoadingSummaryResultBean excelExportLoadingSummary(@RequestBody LoadingSummaryDTOBean obJLoadingSummaryDTOBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		FinalLoadingSummaryResultBean objFinalLoadingSummaryResultBean = new FinalLoadingSummaryResultBean();
		try {
			isSuccess = terminalDepartureReportService.exportLaodingSummary(obJLoadingSummaryDTOBean, ConfigurationProps.exportFilesPath, "");
			objFinalLoadingSummaryResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objFinalLoadingSummaryResultBean;
	}

	@RequestMapping("/sendMail")
	public @ResponseBody FinalLoadingSummaryResultBean mailLoadingSummary(@RequestBody LoadingSummaryDTOBean obJLoadingSummaryDTOBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = true;
		FinalLoadingSummaryResultBean objFinalLoadingSummaryResultBean = new FinalLoadingSummaryResultBean();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Email email = new Email();
		String userEmail = userDetail.getEmail();
		System.out.println(userDetail.getEmail() + "=TDR cc mail id=" + obJLoadingSummaryDTOBean.getEmail());
		String[] ccEmailAddr = CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getEmail()).split(",");
		email.setFromEmailAddress(userEmail);
		email.setToEmailAddress(new String[] { userEmail });
		email.setCcEmailAddress(ccEmailAddr);
		email.setSubject("TDR To Agents is Created");
		email.setBodyText("Terminal Departure Report To Agents is created for Voyage: " + obJLoadingSummaryDTOBean.getVoyage());
		System.out.println(userEmail);
		try {
			String fileName = "";
			if (!CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getFileName()).equals("")) {
				fileName = obJLoadingSummaryDTOBean.getFileName() + "_TDR";
			} else {
				fileName = "TerminalDepartureReport";
			}
			isSuccess = terminalDepartureReportService.exportLaodingSummary(obJLoadingSummaryDTOBean, ConfigurationProps.exportFilesPath, fileName);
			if (isSuccess) {
				String pathName = ConfigurationProps.exportFilesPath + "/" + fileName + ".xlsx";
				// TempMailUtility.sendMail(email, pathName);
				MailUtility.sendMail(email, pathName);

				objFinalLoadingSummaryResultBean.setSuccess(isSuccess);
			} else {
				objFinalLoadingSummaryResultBean.setSuccess(isSuccess);
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objFinalLoadingSummaryResultBean;
	}

}
