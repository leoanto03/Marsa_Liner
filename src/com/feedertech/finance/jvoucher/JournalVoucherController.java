package com.feedertech.finance.jvoucher;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@Controller
@RequestMapping(value = "app/journalVoucher")
public class JournalVoucherController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(JournalVoucherController.class);

	@Autowired
	private JournalVoucherService objJournalService;

	@RequestMapping("/getlist")
	public @ResponseBody JournalVoucherResultBean getJournalVoucherList(@RequestParam("formCode") String formCode) throws CustomException {
		JournalVoucherResultBean objJournalVoucherResultBean = new JournalVoucherResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objJournalVoucherResultBean.setlJournalVoucherBeanDTO(objJournalService.getJournalVoucherList(formCode, userId));
			objJournalVoucherResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return objJournalVoucherResultBean;
	}
	
	@RequestMapping("/getjvlist")
	public @ResponseBody JournalVoucherResultBean getJournalVoucherList1(@RequestParam("formCode") String formCode,@RequestParam("code") String code) throws CustomException {
		JournalVoucherResultBean objJournalVoucherResultBean = new JournalVoucherResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objJournalVoucherResultBean.setlJournalVoucherBeanDTO(objJournalService.getJournalVoucherList1(formCode, userId,code));
			objJournalVoucherResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return objJournalVoucherResultBean;
	}
	
	@RequestMapping("/getlistAll")
	public @ResponseBody JournalVoucherResultBean getJournalVoucherListAll(@RequestParam("formCode") String formCode) throws CustomException {
		JournalVoucherResultBean objJournalVoucherResultBean = new JournalVoucherResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objJournalVoucherResultBean.setlJournalVoucherBeanDTOAll(objJournalService.getJournalVoucherListAll(formCode, userId));
			objJournalVoucherResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return objJournalVoucherResultBean;
	}
	
	@RequestMapping(value = "/getJvCode", method = RequestMethod.GET)
	public @ResponseBody JournalVoucherResultBean getQuotation(@RequestParam String jvCode) throws CustomException {
		
		JournalVoucherResultBean jvResultBean = new JournalVoucherResultBean();
		try {
			jvResultBean.setlJournalVoucherBean(objJournalService.getjournalNo(jvCode));
			jvResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return jvResultBean;

	}
	
	
	@RequestMapping(value = "/getjvcode", method = RequestMethod.GET)
	public @ResponseBody JournalVoucherResultBean getQuotationno(@RequestParam("jvcode") String jvCode) throws CustomException {
		
		JournalVoucherResultBean jvResultBean = new JournalVoucherResultBean();
		try {
			jvResultBean.setlJournalVoucherBean(objJournalService.getjournalNumber(jvCode));
			jvResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return jvResultBean;

	}
	
	/*	getDraftlist*/
	@RequestMapping("/getDraftlist")
	public @ResponseBody JournalVoucherResultBean getDraftlist(@RequestParam("formCode") String formCode) throws CustomException {
		JournalVoucherResultBean objJournalVoucherResultBean = new JournalVoucherResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objJournalVoucherResultBean.setlJournalVoucherBeanDTO(objJournalService.getJournalVoucherDraftList(formCode, userId));
			objJournalVoucherResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return objJournalVoucherResultBean;
	}

	// journal start
	@RequestMapping("/getPendingApprovalList")
	public @ResponseBody JournalVoucherResultBean getPendingApprovalList(@RequestParam("formCode") String formCode) throws CustomException {
		JournalVoucherResultBean objJournalVoucherResultBean = new JournalVoucherResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objJournalVoucherResultBean.setlJournalVoucherBeanDTO(objJournalService.getJournalVoucherDraftList(formCode, userId));
			objJournalVoucherResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return objJournalVoucherResultBean;
	}
	
	// journal start
		@RequestMapping("/getPendingApprovalListNew")
		public @ResponseBody JournalVoucherResultBean getPendingApprovalListNew(@RequestParam("formCode") String formCode,@RequestParam("companyCode") String companyCode) throws CustomException {
			JournalVoucherResultBean objJournalVoucherResultBean = new JournalVoucherResultBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			try {
				String userId = userDetails.getUserId();
				objJournalVoucherResultBean.setlJournalVoucherBeanDTO(objJournalService.getJournalVoucherDraftListNew(formCode, userId,companyCode));
				objJournalVoucherResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				//throw new CustomException();
				e.printStackTrace();
			}
			return objJournalVoucherResultBean;
		}
	
	// journal end

	@RequestMapping("/getAccountHeadList")
	public @ResponseBody List<JournalVoucherDTO> getAccountHeadList() throws CustomException {
		List<JournalVoucherDTO> alAccountCodeList = new ArrayList<>();
		try {
			alAccountCodeList = objJournalService.getAccountHeadList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return alAccountCodeList;
	}

	@RequestMapping("/getCompanyList")
	public @ResponseBody List<JournalVoucherDTO> getCompanyList() throws CustomException {
		List<JournalVoucherDTO> alCompanyList = new ArrayList<>();
		try {
			alCompanyList = objJournalService.getCompanyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return alCompanyList;
	}

	@RequestMapping("/getCurrencyList")
	public @ResponseBody List<JournalVoucherDTO> getCurrencyList() throws CustomException {
		List<JournalVoucherDTO> alCurrencyList = new ArrayList<>();
		try {
			alCurrencyList = objJournalService.getCurrencyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return alCurrencyList;
	}
	
	@Transactional
	@RequestMapping(value = "/add")
	public @ResponseBody JournalVoucherResultBean addJournalVoucherInfo(@RequestBody JournalVoucherDTO objJournalVoucherData)
			throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isAdded = false;
		JournalVoucherResultBean objResultBean = new JournalVoucherResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objResultBean = objJournalService.saveJournalVoucherData(objJournalVoucherData, userId);
		} catch (Exception e) {
			if (e.getCause() != null) {
				String exce = e.getCause().toString();
				objResultBean.setMessage(exce.replace("org.postgresql.util.PSQLException: ERROR:", " "));
				objResultBean.setSuccess(false);
			}
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@Transactional
	@RequestMapping(value = "/addDraft")
	public @ResponseBody JournalVoucherResultBean addDraft(@RequestBody JournalVoucherDTO objJournalVoucherData)
			throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isAdded = false;
		JournalVoucherResultBean objResultBean = new JournalVoucherResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objResultBean = objJournalService.saveJournalVoucherDataDraft(objJournalVoucherData, userId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return objResultBean;
	}

	@Transactional
	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateJournalVoucherInfo(@RequestBody JournalVoucherDTO objJournalVoucherData)
			throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isUpdated = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		try {
			isUpdated = objJournalService.updateJournalVoucherData(objJournalVoucherData, userId, companyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return isUpdated;
	}

	@Transactional
	@RequestMapping("/deleteJournalVoucher")
	public @ResponseBody boolean deleteJournalVoucherInfo(@RequestBody String objJournalVoucherId) throws Exception {
		boolean isDeleted = false;
		isDeleted = objJournalService.deleteJournalVoucherInfo(objJournalVoucherId);
		return isDeleted;
	}
	
	@Transactional
	@RequestMapping("/delete")
	public @ResponseBody boolean delete(@RequestBody String objJournalVoucherId) throws Exception {
		boolean isDeleted = false;
		isDeleted = objJournalService.delete(objJournalVoucherId);
		return isDeleted;
	}

	@Transactional
	@RequestMapping("/reverseJV")
	public @ResponseBody JournalVoucherResultBean reverseJV(@RequestBody JournalVoucherDTO journalBean) throws Exception {
		JournalVoucherResultBean objJournalVoucherResultBean = new JournalVoucherResultBean();
		boolean isSuccess = false;
		String sErrorMessage = "";
		String journalvoucher = "";
		List<JournalVoucherDTO> lJournalVoucherList = new ArrayList<>();
		try {
			sErrorMessage = objJournalService.reverseJVDraft(journalBean);
			journalvoucher =objJournalService.reversevoucher(journalBean);
			journalBean =objJournalService.revsersefiles(journalBean);
			isSuccess = true;
			objJournalVoucherResultBean.setsErrorMessage(sErrorMessage);
			objJournalVoucherResultBean.setSuccess(isSuccess);
			objJournalVoucherResultBean.setJournalNo(journalvoucher);
			objJournalVoucherResultBean.setFileList(journalBean.getFileList());
		} catch (Exception e) {
			sErrorMessage = "Error.Please try again later!..";
			isSuccess = false;
			objJournalVoucherResultBean.setsErrorMessage(sErrorMessage);
			objJournalVoucherResultBean.setSuccess(isSuccess);
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();

		}
		return objJournalVoucherResultBean;
	}

	@Transactional
	@RequestMapping("/getJournalVoucherEditData")
	public @ResponseBody JournalVoucherDTO getJournalVoucherInfo(@RequestParam("jvNumber") String objJournalVoucherId) throws Exception {
		JournalVoucherDTO objJournalVoucherDTO = new JournalVoucherDTO();
		objJournalVoucherDTO = objJournalService.getJournalVoucherInfo(objJournalVoucherId);
		objJournalVoucherDTO.setSuccess(true);
		return objJournalVoucherDTO;
	}
	
	@Transactional
	@RequestMapping("/getJournalVoucherEditDataDraft")
	public @ResponseBody JournalVoucherDTO getJournalVoucherEditDataDraft(@RequestParam("jvNumber") String objJournalVoucherId) throws Exception {
		JournalVoucherDTO objJournalVoucherDTO = new JournalVoucherDTO();
		objJournalVoucherDTO = objJournalService.getJournalVoucherEditDataDraft(objJournalVoucherId);
		objJournalVoucherDTO.setSuccess(true);
		return objJournalVoucherDTO;
	}

	@RequestMapping("/getJournalVoucherViewData")
	public @ResponseBody JournalVoucherDTO getJournalVoucherViewData(@RequestParam("journalNo") String journalNo) throws Exception {
		JournalVoucherDTO objJournalVoucherDTO = new JournalVoucherDTO();
		objJournalVoucherDTO = objJournalService.getJournalVoucherforPrint(journalNo);
		objJournalVoucherDTO.setSuccess(true);
		return objJournalVoucherDTO;
	}

	@RequestMapping("/print")
	public ModelAndView printJournalVoucher(@RequestParam("journalNo") String journalNo) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("finance/transaction/print/printJournalVoucher");

		JournalVoucherDTO objJournalVoucherBean = new JournalVoucherDTO();

		objJournalVoucherBean = objJournalService.getJournalVoucherforPrint(journalNo);

		obj.addObject("journalVoucherList", objJournalVoucherBean);
		obj.addObject("userName", objJournalVoucherBean.getCreatedBy());
		obj.addObject("approvename", objJournalVoucherBean.getApprovedby());
		return obj;
	}
	
	@RequestMapping("/bulkPrint")
	public ModelAndView bulkPrintJournalVoucher(@RequestParam("fromJournalNo") String fromJournalNo,@RequestParam("toJournalNo") String toJournalNo) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("finance/transaction/print/bulkPrintJournalVoucher");

		JournalVoucherResultBean journalVoucherResultBean = new JournalVoucherResultBean();

		journalVoucherResultBean = objJournalService.journalVoucherBulkPrint(fromJournalNo, toJournalNo);

		obj.addObject("journalVoucherList", journalVoucherResultBean);
		obj.addObject("userName", "");

		return obj;
	}
	

	@RequestMapping("/bulkUpload")
	public @ResponseBody BasicResultBean bulkUpload(MultipartFile file) throws CustomException {
		BasicResultBean objBasicResultBean = new BasicResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS")  || fileName.endsWith("XLSX") ) {
					String sMessage = objJournalService.uploadFile(file);
					if(sMessage=="" || sMessage.isEmpty()){
						objBasicResultBean.setSuccess(true);
						objBasicResultBean.setMessage("Uploaded Sucessfully");
					}else{
						objBasicResultBean.setMessage(sMessage);
					}
					
				} else {
					objBasicResultBean.setSuccess(false);
					System.out.println("Not a valid file format");
				}

			} else {
				objBasicResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBasicResultBean;
	}
	
	@RequestMapping("/approveJV")
	public @ResponseBody JournalVoucherResultBean approveJV(@RequestParam("jvNumber") String jvNumber ,@RequestParam("approveDate") String approveDate) throws CustomException {
		JournalVoucherResultBean objJournalVoucherResultBean = new JournalVoucherResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objJournalVoucherResultBean = objJournalService.approveJV(jvNumber, userId,approveDate);
//			objJournalVoucherResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return objJournalVoucherResultBean;
	}
	
	@RequestMapping(value="/fileUploadCheck")
	public @ResponseBody JournalVoucherResultBean fileUploadCheck(@RequestParam String jvNumber) throws Exception {
		
		JournalVoucherResultBean objJournalVoucherResultBean = new JournalVoucherResultBean();
		
		try {
			objJournalVoucherResultBean=objJournalService.fileUploadCheck(jvNumber);
		}
		catch (Exception e) {
			//LOGGER.error("Error in Maxdate");
			e.printStackTrace();
		}
		return objJournalVoucherResultBean;
	}
	
	// journal Closure start
	@RequestMapping("/getPendingClosureList")
	public @ResponseBody JournalVoucherResultBean getPendingClosureList(@RequestParam("formCode") String formCode)
			throws CustomException {
		JournalVoucherResultBean objJournalVoucherResultBean = new JournalVoucherResultBean();
		try {
			objJournalVoucherResultBean.setlJournalVoucherBeanDTO(objJournalService.getPendingClosureList(formCode));
			objJournalVoucherResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objJournalVoucherResultBean;
	}

	@RequestMapping("/getPendingClosureListwithCompany")
	public @ResponseBody JournalVoucherResultBean getPendingClosureListwithCompany(
			@RequestParam("formCode") String formCode, @RequestParam("companyCode") String companyCode)
			throws CustomException {
		JournalVoucherResultBean objJournalVoucherResultBean = new JournalVoucherResultBean();
		try {
			objJournalVoucherResultBean.setlJournalVoucherBeanDTO(objJournalService.getPendingClosureListwithCompany(formCode, companyCode));
			objJournalVoucherResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objJournalVoucherResultBean;
	}
	
	@Transactional
	@RequestMapping("/getClosureJVEditDataDraft")
	public @ResponseBody JournalVoucherDTO getClosureJVEditDataDraft(@RequestParam("jvNumber") String objJournalVoucherId) throws Exception {
		JournalVoucherDTO objJournalVoucherDTO = new JournalVoucherDTO();
		objJournalVoucherDTO = objJournalService.getClosureJVEditDataDraft(objJournalVoucherId);
		objJournalVoucherDTO.setSuccess(true);
		return objJournalVoucherDTO;
	}
	
	@RequestMapping("/updateConsolidatedClosureDraft")
	public @ResponseBody JournalVoucherResultBean updateConsolidatedClosureDraft(@RequestParam("consolidatedDrafts") String consolidatedDrafts,
			@RequestParam("draftJV") String draftJV) throws Exception {
		JournalVoucherResultBean rBean= new JournalVoucherResultBean();
		try {
			rBean = objJournalService.updateConsolidatedClosureDraft(consolidatedDrafts, draftJV);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	// journal Closure END
	
	@RequestMapping(value = "/addRecurringJV")
	public @ResponseBody JournalVoucherResultBean addRecurringJV(@RequestBody JournalVoucherDTO objJournalVoucherData)
			throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isAdded = false;
		JournalVoucherResultBean objResultBean = new JournalVoucherResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objResultBean = objJournalService.addRecurringJV(objJournalVoucherData, userId);
		} catch (Exception e) {
//			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objResultBean;
	}
	
}
