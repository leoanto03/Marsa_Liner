package com.feedertech.operations.loading.loadingsummary;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/loadingSummary")
public class LoadingSummaryController {
	private final static Logger LOGGER = LoggerFactory.getLogger(LoadingSummaryController.class);

	@Autowired
	private LoadingSummaryService objLoadingSummaryService;

	@Autowired
	ServletContext context;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/dropDownList")
	public @ResponseBody LoadingSummaryResultBean getDropDownList() throws CustomException {

		List voyageList = new ArrayList();
		List slotList = new ArrayList();
		List subslotList = new ArrayList();
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			// voyageList = objLoadingSummaryService.getVoyageList();
			slotList = objLoadingSummaryService.getslotList();
			subslotList = objLoadingSummaryService.getSubslotList();
			
			objLoadingSummaryResultBean.setVoyageList(voyageList);
			objLoadingSummaryResultBean.setSlotList(slotList);
			objLoadingSummaryResultBean.setSubslotList(subslotList);
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);

		}

		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/vesselDropDownList")
	public @ResponseBody LoadingSummaryResultBean getMyVesslList(@RequestParam("formCode") String formCode) throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		List vesselList = new ArrayList();
		vesselList = objLoadingSummaryService.getMyVesslList(formCode);
		objLoadingSummaryResultBean.setVesselList(vesselList);

		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/vesselList")
	public @ResponseBody List getVesslList(@RequestParam("voyageCode") String voyageCode) throws CustomException {
		List vessellIst = new ArrayList();

		try {
			vessellIst = objLoadingSummaryService.getVesselList(voyageCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vessellIst;
	}

	@RequestMapping("/list")
	public @ResponseBody LoadingSummaryResultBean getLoadingSummaryList(@RequestParam("limitCount") int limitCount,
			@RequestParam("offset") int offset, @RequestParam("formCode") String formCode) throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List alresult = new ArrayList();
		try {
			limitCount = 0;
			offset = 0;
			String userId = userDetails.getUserId();
			alresult = objLoadingSummaryService.getLoadingSummaryDetails(limitCount, offset, formCode, userId);
			objLoadingSummaryResultBean.setListLoadingSummaryDetails(alresult);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

		}

		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/voyageList")
	public @ResponseBody List getVoyageList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = objLoadingSummaryService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}

	@RequestMapping("/voyagePort")
	public @ResponseBody LoadingSummaryResultBean getVoyagePort(@RequestParam("voyageCode") String voyageCode) throws CustomException {
		LoadingSummaryResultBean objBean = new LoadingSummaryResultBean();
		List vessellIst = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			objBean = objLoadingSummaryService.getVoyagePortList(voyageCode, userDetails.isAgent(), userDetails.getUserPortStr());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	/**
	 * @param addloadingSummaryData
	 * @return
	 * @throws CustomException
	 */

	@RequestMapping("/viewaddLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewAddLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewAddLoadingSummaryDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/loadingSummaryLoad")
	public @ResponseBody LoadingSummaryResult insertLoadingSummaryData(@RequestBody LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objInsertResult = new LoadingSummaryResult();
		try {
			// Add Loading Summary
			objInsertResult = objLoadingSummaryService.addLoadingSummary(objLoadingSummaryDTOBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objInsertResult;

	}

	@RequestMapping("/loadingSummaryModify")
	public @ResponseBody LoadingSummaryResult modifyLoadingSummaryData(@RequestBody LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objModifyResult = new LoadingSummaryResult();
		try {
			objModifyResult = objLoadingSummaryService.modifyLoadingSummary(objLoadingSummaryDTOBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objModifyResult;

	}

	@RequestMapping("/loadingSummaryDelete")
	public @ResponseBody LoadingSummaryResult deleteLoadingSummaryData(@RequestBody LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objDResult = new LoadingSummaryResult();
		try {
			objDResult = objLoadingSummaryService.deleteLoadingSummary(objLoadingSummaryDTOBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objDResult;

	}

	@RequestMapping("/loadingSummaryApprove")
	public @ResponseBody LoadingSummaryResult approveLoadingSummaryData(@RequestBody LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objSummaryResult = new LoadingSummaryResult();
		try {
			// Add Loading Summary
			objSummaryResult = objLoadingSummaryService.approveLoadingSummary(objLoadingSummaryDTOBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objSummaryResult;

	}
	
	@RequestMapping("/loadingSummaryAdminApprove")
	public @ResponseBody LoadingSummaryResult adminapproveLoadingSummaryData(@RequestBody LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objSummaryResult = new LoadingSummaryResult();
		try {
			objSummaryResult = objLoadingSummaryService.insAdminapproveLoadingSummary(objLoadingSummaryDTOBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objSummaryResult;

	}
	

	@RequestMapping("/loadingSummaryAddAdmin")
	public @ResponseBody LoadingSummaryResult insertAdminLoadingSummaryData(@RequestBody LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objBean = new LoadingSummaryResult();
		try {
			objBean = objLoadingSummaryService.addLoadingSummary(objLoadingSummaryDTOBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objBean;

	}

	@RequestMapping("/loadingSummaryUnlock")
	public @ResponseBody LoadingSummaryResult unlockLoadingSummaryData(@RequestBody LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objResult = new LoadingSummaryResult();
		try {
			objResult = objLoadingSummaryService.unlockLoadingSummary(objLoadingSummaryDTOBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objResult;

	}

	@RequestMapping("/viewModifyLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewModifyLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewModifyLoadingSummaryDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/viewDeleteLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewDeleteLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewDeleteLoadingSummaryDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/viewApproveLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewApproveLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewApproveLoadingSummaryDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}
	
	@RequestMapping("/viewAdminApproveLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewAdminApproveLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewAdminApproveLoadingSummaryDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}
	
	@RequestMapping("/viewaddAdminLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewAdminLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewAdminLoadingSummaryDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/viewUnlockLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewUnlockLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewUnlockLoadingSummaryDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/viewAdminRemoveLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewRemoveUnlockLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewRemoveUnlockLoadingSummaryDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/viewAdminModifyLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewAdminModifyLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewModifyLoadingSummaryDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/viewAdminUnlockLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewAdminUnlockLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewAdminUnlockLoadingSummaryDetails(viewloadingSummaryData);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/draftModifyLoadingSummary")
	public @ResponseBody LoadingSummaryResult draftModifyLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData) throws CustomException {
		LoadingSummaryResult objSummaryResult=new LoadingSummaryResult(); 
		try {
			objSummaryResult = objLoadingSummaryService.draftModifyLoadingSummaryDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objSummaryResult;
	}

	@RequestMapping("/viewAdminUnlockApproveLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewAdminUnlockApproveLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewAdminUnlockApproveLoadingSummaryDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/viewAdminUnlockOldDraftLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewAdminUnlockOldDraftLoadingSummary(@RequestParam("voyage") String voyage,
			@RequestParam("vessel") String vessel, @RequestParam("pol") String pol,@RequestParam("mloName") String mloName) throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();

		objLoadingSummaryResultBean = objLoadingSummaryService.getViewAdminUnlockOldDraft(voyage, vessel, pol,mloName);

		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/adminConfirmModifyLoadingSummary")
	public @ResponseBody LoadingSummaryResult adminConfirmModifyLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData) throws CustomException {
		LoadingSummaryResult objSummaryResult=new LoadingSummaryResult(); 
		try {
			objSummaryResult = objLoadingSummaryService.adminConfirmModifyLoadingSummary(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objSummaryResult;
	}

	@RequestMapping("/correctionAdviceLoad")
	public @ResponseBody LoadingSummaryResultBean getviewCorrectionAdvice(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewCorrectionAdviceandApproveDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping(value="/correctionApproveLoad",method=RequestMethod.POST)
	public @ResponseBody LoadingSummaryResultBean getviewCorrectionApprove(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {

			objLoadingSummaryResultBean = objLoadingSummaryService.getViewCorrectionAdviceandApproveDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/insertcorrectionAdvice")
	public @ResponseBody LoadingSummaryResult insertCorrectionAdvice(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResult objSummaryResult = new LoadingSummaryResult();
		try {

			objSummaryResult = objLoadingSummaryService.insertCorrectionAdviceDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objSummaryResult;
	}

	@RequestMapping("/updatecorrectionAdvice")
	@Transactional
	public @ResponseBody LoadingSummaryResult addCorrectionApprove(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData) throws CustomException {
		LoadingSummaryResult objupdaResult = new LoadingSummaryResult();
		try {
			objupdaResult = objLoadingSummaryService.addCorrectionApproveDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objupdaResult;
	}

	@RequestMapping("/rejectcorrectionAdvice")
	public @ResponseBody boolean rejectCorrectionApprove(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objLoadingSummaryService.rejectCorrectionApproveDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}

	@RequestMapping("/viewLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewLoadingSummaryDetails(viewloadingSummaryData);
			objLoadingSummaryResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "LoadingSummary.xml"));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/viewUpdateLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewUpdateLoadingSummary(@RequestParam("loadingId") String loadingId,
			@RequestParam("voyage") String voyage) throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewUpdateLoadingSummary(loadingId, voyage);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}
	@RequestMapping("/requestForCorrection")
	public @ResponseBody LoadingSummaryResultBean requestForCorrection(@RequestBody LoadingSummaryCorrectionBean obj) throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean.setGetcorrectionList(objLoadingSummaryService.requestForCorrection(obj)) ;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}
	
	@RequestMapping("/PendingList")
	public @ResponseBody LoadingSummaryResultBean getPendingList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objLoadingSummaryResultBean.setGetPendingList(objLoadingSummaryService.getPendingList(limit, offset, formCode, userId));
			objLoadingSummaryResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3682", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/updateLoadingSummary")
	public @ResponseBody LoadingSummaryResult updateLoadingSummary(@RequestBody LoadingSummaryDTOBean objUpdateloadingSummaryData)
			throws CustomException {
		LoadingSummaryResult objResult = new LoadingSummaryResult();
		try {
			objResult = objLoadingSummaryService.supdateLoadingSummary(objUpdateloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objResult;
	}

	@RequestMapping("/delete")
	public @ResponseBody LoadingSummaryResultBean deleteLoadingSummary(@RequestParam String loadingId,@RequestParam String bookdtlid) throws CustomException {
		LoadingSummaryResultBean objBean = new LoadingSummaryResultBean();
		try {
			objBean = objLoadingSummaryService.deleteRowLoadingSummary(loadingId,bookdtlid);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/excelexport")
	public @ResponseBody LoadingSummaryResult excelExportLoadingSummary(@RequestBody LoadingSummaryDTOBean obJLoadingSummaryDTOBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		LoadingSummaryResult objexcelExportRes = new LoadingSummaryResult();
		try {
			objexcelExportRes = objLoadingSummaryService.exportLaodingSummary(obJLoadingSummaryDTOBean, ConfigurationProps.exportFilesPath, "");

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objexcelExportRes;
	}

	@RequestMapping("/sendMail")
	public @ResponseBody LoadingSummaryResult mailLoadingSummary(@RequestBody LoadingSummaryDTOBean obJLoadingSummaryDTOBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = true;
		LoadingSummaryResult objFinalLoadingSummaryResult = new LoadingSummaryResult();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Email email = new Email();
		String userEmail = userDetail.getEmail();
		// The address(es) typed on the screen are the actual recipients, so they go in TO.
		// Blank entries are dropped here - an empty string becomes an invalid address and the
		// mail server rejects the whole message. The logged in user is kept as a CC copy.
		List<String> lToEmailAddr = new ArrayList<String>();
		for (String sEmailAddr : CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getEmail()).split(",")) {
			if (!sEmailAddr.trim().isEmpty()) {
				lToEmailAddr.add(sEmailAddr.trim());
			}
		}
		if (lToEmailAddr.isEmpty()) {
			objFinalLoadingSummaryResult.setSuccess(false);
			objFinalLoadingSummaryResult.setError("Please enter a valid Email Id");
			return objFinalLoadingSummaryResult;
		}
		email.setFromEmailAddress(userEmail);
		email.setToEmailAddress(lToEmailAddr.toArray(new String[lToEmailAddr.size()]));
		email.setCcEmailAddress(new String[] { userEmail });
		email.setSubject("Loading summary Report For the Vessel -" + obJLoadingSummaryDTOBean.getVesselName() + " and Voyage -"
				+ obJLoadingSummaryDTOBean.getVoyage());
		email.setBodyText("");
		try {
			String fileName = "";
			if (!CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getFileName()).equals("")) {
				fileName = obJLoadingSummaryDTOBean.getFileName() + "_LS";
			} else {
				fileName = obJLoadingSummaryDTOBean.getVoyage() + "_LoadingSummary";
			}
			objFinalLoadingSummaryResult = objLoadingSummaryService.exportLaodingSummary(obJLoadingSummaryDTOBean, ConfigurationProps.exportFilesPath,
					fileName);
			isSuccess = objFinalLoadingSummaryResult.isSuccess();
			if (isSuccess) {
				String pathName = ConfigurationProps.exportFilesPath + "/" + fileName + ".xlsx";
				MailUtility.sendMail(email, pathName);
				objFinalLoadingSummaryResult.setSuccess(isSuccess);
			} else {
				objFinalLoadingSummaryResult.setSuccess(isSuccess);
			}

		} catch (Exception e) {
			System.out.println("MAILError - >"+userDetail.getUserId()+" ***********FromMailID - "+userEmail+"--------Toemail - "+lToEmailAddr+"^^^^^^CCemail"+userEmail);
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}
		return objFinalLoadingSummaryResult;
	}
	
	@RequestMapping("/printApproveLoading/{voy}/{pol}/{pod}/{slot}/{stack}/{id}")
	public ModelAndView  printApproveLoadingSummary(@PathVariable("voy") String voy,@PathVariable("pol") String pol,
			@PathVariable("pod") String pod,@PathVariable("slot") String slot,@PathVariable("stack") String stack,@PathVariable("id") int id)
			throws CustomException {
		LoadingSummaryDTOBean obJLoadingSummaryDTOBean =new LoadingSummaryDTOBean(); 
		obJLoadingSummaryDTOBean.setVoyage(voy);
		obJLoadingSummaryDTOBean.setPol(pol);
		obJLoadingSummaryDTOBean.setPod(pod);
		obJLoadingSummaryDTOBean.setSlot(slot);
		obJLoadingSummaryDTOBean.setStack(stack);
		ModelAndView obj =null;
		obj = new ModelAndView("operations/loading/printLoadingSummary");
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		if(id == 0){
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewAdminApproveLoadingSummaryDetails(obJLoadingSummaryDTOBean);	
		}else{
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewAdminUnlockApproveLoadingSummaryDetails(obJLoadingSummaryDTOBean);
		}
		
		obj.addObject("approveDataList", objLoadingSummaryResultBean.getAddLoadingSummary());
		
		return obj;
		
	}
	

	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody LoadingSummaryResultBean exportExcel(@RequestBody LoadingSummaryCorrectionBean objCorrection, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		LoadingSummaryResultBean reportBuilderResultBean = new LoadingSummaryResultBean();
		LoadingSummaryResultBean objWholeData = new LoadingSummaryResultBean();
		objWholeData.setMessage("ExcelDetail");
		try {
			objLoadingSummaryService.excellexport(objWholeData,ConfigurationProps.exportFilesPath,objCorrection);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	@RequestMapping(value = "/correctionExcel", method = RequestMethod.POST)
	public @ResponseBody LoadingSummaryResultBean exportcorrectionEExcel(@RequestBody LoadingSummaryCorrectionBean objCorrection, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		LoadingSummaryResultBean reportBuilderResultBean = new LoadingSummaryResultBean();
		LoadingSummaryResultBean objWholeData = new LoadingSummaryResultBean();
		objWholeData.setMessage("excel");
		try {
			objLoadingSummaryService.excellexport(objWholeData,ConfigurationProps.exportFilesPath,objCorrection);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/mloPayerList")
	public @ResponseBody List<SelectivityBean> getPayerList(@RequestParam("mlo") String mlo,@RequestParam("pol") String poldtl,@RequestParam("pod") String poddtl,@RequestParam("loadingId") String loadingID) throws CustomException {
		List<SelectivityBean> alpayerList = new ArrayList<>();
		try {
			alpayerList =objLoadingSummaryService.getMloPayerList(mlo,poldtl,poddtl, loadingID);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alpayerList;
	}
	
	@RequestMapping("/updateprecorrection")
	public @ResponseBody LoadingSummaryResult updatePerCorrectionData(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData) throws CustomException {
		LoadingSummaryResult objupdaResult = new LoadingSummaryResult();
		try {
			objupdaResult = objLoadingSummaryService.addPartialCorrectionApproveDetails(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objupdaResult;
	}
	
	@RequestMapping("/getAllPol")
	public @ResponseBody LoadingSummaryResultBean getAllPol(@RequestBody String formCode) throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		List<LoadingSummaryBean> listPolList = new ArrayList<>();
		try{
			listPolList = objLoadingSummaryService.getAllPol(formCode);
			objLoadingSummaryResultBean.setListPolList(listPolList);
		} catch(Exception e){
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3644", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objLoadingSummaryResultBean;
	}
	
	@RequestMapping("/getVoyageList")
	public @ResponseBody LoadingSummaryResultBean getVoyage(@RequestParam("vesselId") String vesselId, @RequestParam("formCode") String formCode) throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		List<LoadingSummaryBean> listPolList = new ArrayList<>();
		try{
			listPolList = objLoadingSummaryService.getVoyage(vesselId,formCode);
			objLoadingSummaryResultBean.setVoyageList(listPolList);
		} catch(Exception e){
			e.printStackTrace();
		}
		return objLoadingSummaryResultBean;
	}
	
	@RequestMapping("/correctionAdviceLoad1")
	public @ResponseBody LoadingSummaryResultBean getviewCorrectionAdvice1(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getViewCorrectionAdviceandApproveDetails1(viewloadingSummaryData);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/checkIsLoadingApproved")
	public @ResponseBody boolean checkIsLoadingApproved(@RequestParam("vessel") String vessel, @RequestParam("voyage") String voyage, @RequestParam("pol") String pol, @RequestParam("pod") String pod, @RequestParam("mlo") String mlo) throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		boolean throwError = false;
		try{
			throwError = objLoadingSummaryService.checkIsLoadingApproved(vessel,voyage,pol,pod,mlo);
		}catch(Exception e){
			e.getStackTrace();
		}
		
		
		return throwError;
	}
	
	@RequestMapping(value = "/sendCorrectionApprovedMailManual")
	public @ResponseBody boolean sendCorrectionApprovedMailManual(@RequestParam("caNumber") String caNumber) throws CustomException {
		boolean condition = false;
		try {
			condition = objLoadingSummaryService.sendCorrectionApprovedMailManual(caNumber);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return condition;
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody LoadingSummaryResultBean saveuploadfile(@RequestParam("file") MultipartFile file, @RequestParam("crId") String crId, HttpServletRequest request)
			throws CustomException {
		LoadingSummaryResultBean objOneOffDirectRateResultBean = new LoadingSummaryResultBean();
		String filepath = "";
		try {
			
			//correctionId = objLoadingSummaryService.getcorrectionId(crId);

			filepath = ConfigurationProps.quotationFilesPath+"/"+crId;

//			String path = filepath + "/" + FileNameUtil.sanitize(file.getOriginalFilename()).trim().replaceAll ("'([^']*#$@&)'", "_");
			String path = filepath + "/" + FileNameUtil.sanitize(file.getOriginalFilename()).trim().replaceAll ("'([^']*#$@&)'", "_");

		    File directory = new File(filepath);
		    if (! directory.exists()){
		        directory.mkdirs();
		    }
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();

			objOneOffDirectRateResultBean.setSuccess(objLoadingSummaryService.insertFiles(crId, FileNameUtil.sanitize(file.getOriginalFilename()), filepath));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objOneOffDirectRateResultBean;
	}
	
	
	
	@RequestMapping("/viewaddNILLoadingSummary")
	public @ResponseBody LoadingSummaryResultBean getviewaddNILLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			objLoadingSummaryResultBean = objLoadingSummaryService.getviewaddNILLoadingSummary(viewloadingSummaryData);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}

	@RequestMapping("/loadingSummaryNILLoad")
	@Transactional
	public @ResponseBody LoadingSummaryResult insertNILLoadingSummaryData(@RequestBody LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objInsertResult = new LoadingSummaryResult();
		try {
			objInsertResult = objLoadingSummaryService.addNILLoadingSummary(objLoadingSummaryDTOBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objInsertResult;

	}
	 
	
}
