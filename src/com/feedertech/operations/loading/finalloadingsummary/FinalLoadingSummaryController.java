package com.feedertech.operations.loading.finalloadingsummary;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDTOBean;

@Controller
@RequestMapping(value = "app/finalloadingsummary")
public class FinalLoadingSummaryController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(FinalLoadingSummaryController.class);

	@Autowired
	private FinalLoadingSummaryService finalLoadingSummaryService;

	@Autowired
	ServletContext context;

	@RequestMapping(value = "/viewSubmitReport", method = RequestMethod.POST)
	public @ResponseBody FinalLoadingSummaryResultBean generateLoadingSummaryDetails(@RequestBody FinalLoadingSummaryDTO objFinalLoadingSummaryDTO)
			throws CustomException {
		FinalLoadingSummaryResultBean objFinalLoadingSummaryResultBean = new FinalLoadingSummaryResultBean();
		try {
			
			objFinalLoadingSummaryResultBean = finalLoadingSummaryService.getViewLoadingSummary(objFinalLoadingSummaryDTO);
			if(objFinalLoadingSummaryDTO.getSid().equals("0")){
				objFinalLoadingSummaryResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "FinalLoadingSummary.xml"));	
			}else{
				objFinalLoadingSummaryResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "FinalLoadingSummary1.xml"));
			}
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objFinalLoadingSummaryResultBean;

	}

	/**
	 * Booking / loading milestones for a single FLS row, opened by the info icon
	 * on the grid.
	 */
	@RequestMapping(value = "/rowAuditTrail", method = RequestMethod.POST)
	public @ResponseBody FinalLoadingSummaryResultBean rowAuditTrail(@RequestParam("loadingId") String loadingId)
			throws CustomException {
		FinalLoadingSummaryResultBean objFinalLoadingSummaryResultBean = new FinalLoadingSummaryResultBean();
		try {
			FinalLoadingSummaryAuditBean objAuditBean = finalLoadingSummaryService.getRowAuditTrail(loadingId);
			objFinalLoadingSummaryResultBean.setRowAuditTrail(objAuditBean);
			objFinalLoadingSummaryResultBean.setSuccess(objAuditBean != null);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objFinalLoadingSummaryResultBean;
	}

	@RequestMapping(value = "/viewFlsHistory", method = RequestMethod.POST)
	public @ResponseBody FinalLoadingSummaryResultBean generateHistoryLoadingsummarydetails(
			@RequestBody FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) throws CustomException {
		FinalLoadingSummaryResultBean objFinalLoadingSummaryResultBean = new FinalLoadingSummaryResultBean();
		try {
			objFinalLoadingSummaryResultBean = finalLoadingSummaryService.getViewLoadingSummary(objFinalLoadingSummaryDTO);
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
			objResultBean.setObjflsBean(finalLoadingSummaryService.getFecthingActivityService(voyageCode));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/containerMapValues", method = RequestMethod.POST)
	public @ResponseBody FinalLoadingSummaryResultBean containerMapValues(@RequestBody FinalLoadingSummaryBean objBean) throws CustomException {
		FinalLoadingSummaryResultBean objFinalLoadingSummaryBean = new FinalLoadingSummaryResultBean();
		try {
			objFinalLoadingSummaryBean = finalLoadingSummaryService.getcontainerMapValues(objBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objFinalLoadingSummaryBean;

	}

	@RequestMapping(value = "/updatecontainerMapValues", method = RequestMethod.POST)
	public @ResponseBody FinalLoadingSummaryResultBean updatecontainerMapValues(@RequestBody FinalLoadingSummaryDTO objBean) throws CustomException {
		FinalLoadingSummaryResultBean bean = new FinalLoadingSummaryResultBean();
		boolean isUpdate = false;
		try {
			bean = finalLoadingSummaryService.sUpdateContainerMapDetails(objBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;

	}

	@RequestMapping("/excelexport")
	public @ResponseBody FinalLoadingSummaryResultBean excelExportLoadingSummary(@RequestBody LoadingSummaryDTOBean obJLoadingSummaryDTOBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		FinalLoadingSummaryResultBean objFinalLoadingSummaryResultBean = new FinalLoadingSummaryResultBean();
		try {
			String fileName = UUID.randomUUID() + "_FinalLoadingSummary";
			objFinalLoadingSummaryResultBean = finalLoadingSummaryService.exportLaodingSummary(obJLoadingSummaryDTOBean,
					ConfigurationProps.exportFilesPath, fileName);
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
		String[] ccEmailAddr = CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getEmail()).split(",");
		email.setFromEmailAddress(userEmail);
		email.setToEmailAddress(new String[] { userEmail });
		email.setCcEmailAddress(ccEmailAddr);
		email.setSubject("Final Loading summary Report For the Vessel -" + obJLoadingSummaryDTOBean.getVesselName() + " and Voyage -"
				+ obJLoadingSummaryDTOBean.getVoyage());
		email.setBodyText("");

		System.out.println(userEmail);
		try {
			String fileName = "";
			if (!CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getFileName()).equals("")) {
				fileName = obJLoadingSummaryDTOBean.getFileName() + "_FLS";
			} else {
				fileName = "FinalLoadingSummary";
			}
			objFinalLoadingSummaryResultBean = finalLoadingSummaryService.exportLaodingSummary(obJLoadingSummaryDTOBean,
					ConfigurationProps.exportFilesPath, fileName);
			isSuccess = objFinalLoadingSummaryResultBean.isSuccess();
			if (isSuccess) {
				String pathName = ConfigurationProps.exportFilesPath + "/" + fileName + ".xlsx";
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

	@RequestMapping("/excelexportHistory")
	public @ResponseBody FinalLoadingSummaryResultBean excelExportLoadingSummaryHistory(@RequestBody LoadingSummaryDTOBean obJLoadingSummaryDTOBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		FinalLoadingSummaryResultBean objFinalLoadingSummaryResultBean = new FinalLoadingSummaryResultBean();
		try {
			isSuccess = finalLoadingSummaryService.exportLaodingSummaryHistory(obJLoadingSummaryDTOBean, ConfigurationProps.exportFilesPath);
			objFinalLoadingSummaryResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objFinalLoadingSummaryResultBean;
	}

	@RequestMapping("/getUtilizedTeus")
	public @ResponseBody FinalLoadingSummaryResultBean getUtilizedTeus(@RequestBody FinalLoadingSummaryDTO objFinalLoadingSummaryDTO)
			throws CustomException {
		List<LoadingSummaryContainerBean> utilizedList = new ArrayList<LoadingSummaryContainerBean>();
		FinalLoadingSummaryResultBean objBean = new FinalLoadingSummaryResultBean();
		utilizedList = finalLoadingSummaryService.getUtilizedTeus(objFinalLoadingSummaryDTO);
		objBean.setUtilizedList(utilizedList);

		return objBean;
	}
}
