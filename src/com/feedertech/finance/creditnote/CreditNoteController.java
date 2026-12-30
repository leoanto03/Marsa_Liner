package com.feedertech.finance.creditnote;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionBean;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteResultBean;
import com.feedertech.master.user.UserDetail;

/**
 * This class Dispatches the user's action according to the Controller he/she
 * wants to perform for example the action may be get,add,update,delete and so
 * on.
 * 
 * @author raghavan
 * @version 1.0
 * @revision 12-June-2015; Created
 */

@Controller
@RequestMapping(value = "app/creditNote")
public class CreditNoteController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CreditNoteController.class);

	@Autowired
	private CreditNoteService objCreditNoteService;

	@SuppressWarnings("unchecked")
	@RequestMapping("/getAcctHeadCombo")
	public @ResponseBody List<CreditNoteBean> getAcctHeadComboList(@RequestParam("compcode") String Compcode) {
		List<CreditNoteBean> lAcctHeadList = null;
		lAcctHeadList = objCreditNoteService.getAcctHeadComboList(Compcode);

		return lAcctHeadList;
	}
	
	
	
	@RequestMapping("/getInvoiceNo")
	public @ResponseBody List<CreditNoteBean> getInvoiceNo(@RequestParam("acctHeadCode") String sAcctHeadCode) {
		List<CreditNoteBean> lInvoiceNoList = null;
		lInvoiceNoList = objCreditNoteService.getInvoiceNoList(sAcctHeadCode);

		return lInvoiceNoList;
	}

	
	@RequestMapping("/searchCNInvoiceDtl")
	public @ResponseBody CreditNoteResultBean searchInvoiceDtl(@RequestParam("vessel") String vesselCode, @RequestParam("voyage") String voyage, @RequestParam("code") String code,@RequestParam("formCode") String formCode) throws Exception {
		CreditNoteResultBean objCreditNoteResultBean = new CreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCreditNoteResultBean.setlCreditNoteBean(objCreditNoteService.getCreditNoteListNew(vesselCode, voyage, code,formCode, userId));
			objCreditNoteResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return objCreditNoteResultBean;
		}
	
	@RequestMapping("/searchCNInvoiceDtlCN")
	public @ResponseBody CreditNoteResultBean searchInvoiceDtlCN(@RequestParam("code") String code,@RequestParam("formCode") String formCode) throws Exception {
		CreditNoteResultBean objCreditNoteResultBean = new CreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCreditNoteResultBean.setlCreditNoteBean(objCreditNoteService.getCreditNoteListNewCN(code,formCode, userId));
			objCreditNoteResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return objCreditNoteResultBean;
		}
	
	@RequestMapping("/ViewallCN")
	public @ResponseBody CreditNoteResultBean ViewallCN() throws Exception {
		CreditNoteResultBean objCreditNoteResultBean = new CreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCreditNoteResultBean.setlCreditNoteBean(objCreditNoteService.getViewallCN());
			objCreditNoteResultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println(new Date());
		return objCreditNoteResultBean;
		}
	
	
	

	@RequestMapping("/cnlist")
	public @ResponseBody CreditNoteResultBean getCreditNoteHeaderList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		CreditNoteResultBean objCreditNoteResultBean = new CreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCreditNoteResultBean.setlCreditNoteBean(objCreditNoteService.getCreditNoteList(limit, offset, formCode, userId));
			objCreditNoteResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return objCreditNoteResultBean;
	}
	
	
	@RequestMapping("/cnlistEinvoice")
	public @ResponseBody CreditNoteResultBean getCnlistEinvoice(@RequestParam("limit") int limit,
			@RequestParam("offset") int offset, @RequestParam("formCode") String formCode) throws CustomException {
		CreditNoteResultBean objCreditNoteResultBean = new CreditNoteResultBean();
		try {
			objCreditNoteResultBean.setlCreditNoteBean(objCreditNoteService.getCnlistEinvoice());
			objCreditNoteResultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCreditNoteResultBean;
	}

	@RequestMapping("/cnPendingList")
	public @ResponseBody CreditNoteResultBean getCreditNoteHeaderPendingList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode, @RequestParam("companyCode") String companyCode) throws CustomException {
		CreditNoteResultBean objCreditNoteResultBean = new CreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCreditNoteResultBean.setlCreditNoteBean(objCreditNoteService.getCreditNoteHeaderPendingList(limit, offset, formCode, userId,companyCode));
			objCreditNoteResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return objCreditNoteResultBean;
	}
	
	@RequestMapping("/save")
	public @ResponseBody CreditNoteResultBean saveCRData(@RequestBody CreditNoteBean objCreditNoteBean) throws CustomException {
		CreditNoteResultBean objCreditNoteResultBean = new CreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objCreditNoteResultBean.setlCreditNoteBean(objCreditNoteService.saveCRData(objCreditNoteBean, userId));
			objCreditNoteResultBean.setSuccess(true);
			objCreditNoteResultBean.setCreditNoteCode(objCreditNoteBean.getCreditNoteCode());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCreditNoteResultBean;
	}

	/**
	 * VAT account / type / percentage defaults for a Credit Note line, mirroring
	 * app/generalinvoice/vatAccount on the General Invoice screen.
	 */
	@RequestMapping("/vatAccount")
	public @ResponseBody CreditNoteResultBean getVatAccountCreditNote(@RequestBody CreditNoteBean objCreditNoteBean) throws CustomException {
		CreditNoteResultBean objCreditNoteResultBean = new CreditNoteResultBean();
		try {
			objCreditNoteResultBean = objCreditNoteService.getVatAccountCreditNote(objCreditNoteBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCreditNoteResultBean;
	}

	@RequestMapping(value = "/getCNCode", method = RequestMethod.GET)
	public @ResponseBody CreditNoteResultBean getQuotation(@RequestParam String jvcode) throws CustomException {
		
		CreditNoteResultBean jvResultBean = new CreditNoteResultBean();
		try {
			jvResultBean.setlJournalVoucherBean(objCreditNoteService.getjournalNo(jvcode));
			jvResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return jvResultBean;
	}

	@RequestMapping("/logindetail")
	public @ResponseBody UserDetail getLoginDetails() throws CustomException {
		UserDetail objDetail = new UserDetail();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objDetail.setUserId(userDetails.getUserId());
			objDetail.setUsername(userDetails.getUsername());

			System.out.println("login details" + objDetail.getUserId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objDetail;
	}

	@RequestMapping("/approveCreditNote")
	public @ResponseBody boolean approveCreditNoteData(@RequestBody String creditnoteCode) throws CustomException {
		CreditNoteResultBean objCreditNoteResultBean = new CreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isSuccess = false;
		String response = "";
		try {
			isSuccess = objCreditNoteService.approveCreditNoteData(creditnoteCode, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}


	
	@RequestMapping("/approveCreditNoteSign")
	public @ResponseBody boolean approveCreditNoteSign(@RequestBody CreditNoteBean creditNode) throws CustomException {
		CreditNoteResultBean objCreditNoteResultBean = new CreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isSuccess = false;
		String response = "";
		try {
			// System.out.println(sClob);
			isSuccess = objCreditNoteService.approveCreditNoteSign(creditNode, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}

	@RequestMapping("/getCreditNoteForEdit")
	public @ResponseBody CreditNoteBean getCreditNoteForEdit(@RequestParam("creditCode") String creditCode) throws CustomException {
		CreditNoteBean debitNoteBean = new CreditNoteBean();
		try {
			debitNoteBean = objCreditNoteService.getCreditNoteForEdit(creditCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return debitNoteBean;
	}

	@RequestMapping("/getCreditNoteForView")
	public @ResponseBody CreditNoteBean getCreditNoteForView(@RequestParam("creditCode") String creditCode) throws CustomException {
		CreditNoteBean debitNoteBean = new CreditNoteBean();
		try {
			debitNoteBean = objCreditNoteService.getCreditNoteForView(creditCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return debitNoteBean;
	}

	@RequestMapping("/getCreditNoteDigitalSign")
	public @ResponseBody CreditNoteBean getCreditNoteDigitalSign(@RequestParam("creditCode") String creditCode) throws CustomException {
		CreditNoteBean debitNoteBean = new CreditNoteBean();
		try {
			debitNoteBean = objCreditNoteService.getCreditNoteDigitalSign(creditCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return debitNoteBean;
	}

	@RequestMapping("/update")
	public @ResponseBody boolean updateCRData(@RequestBody CreditNoteBean objCreditNoteBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isSuccess = false;
		try {
			isSuccess = objCreditNoteService.updateCRData(objCreditNoteBean, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}


	@RequestMapping("/print")
	public ModelAndView printCreditNote(@RequestParam("creditCode") String creditCode) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/transaction/printCreditNote");

		CreditNoteBean creditNoteBean = new CreditNoteBean();
		CreditNoteBean signatureBean = new CreditNoteBean();
		CreditNoteBean voyageVesselBean = new CreditNoteBean();
		Invoice invoiceResultBean = new Invoice();

		signatureBean = objCreditNoteService.getCreditNoteDigitalSign(creditCode);

		System.out.println("DigitalSignature" + signatureBean.getApprovedSign());
		if (signatureBean.getStatus() == "false") {
			signatureBean.setDisplaySignName("REMARKS");
			signatureBean.setApprovedSign(signatureBean.getRejectedRemarks());
		}
		if (signatureBean.getStatus() == "true") {
			signatureBean.setDisplaySignName("SIGNATURE");
		}

		creditNoteBean = objCreditNoteService.getCreditNoteForView1(creditCode);
		invoiceResultBean = objCreditNoteService.printInvoice(creditNoteBean.getInvoiceNo(), creditNoteBean.getCompanyCode());
		voyageVesselBean = objCreditNoteService.getVesselVoyageDetail(creditNoteBean.getInvoiceNo());
		System.out.println("location" + invoiceResultBean.getLocationName());
		System.out.println("DigitalSignatureStatus" + signatureBean.getStatus());
		obj.addObject("digitalSignList", signatureBean);
		obj.addObject("creditNodeList", creditNoteBean);
		obj.addObject("companyList", invoiceResultBean);
		obj.addObject("invoiceDeail", voyageVesselBean);

		return obj;
	}
	

	@RequestMapping("/bulkPrint")
	public ModelAndView bulkPrint(@RequestParam("creditNoteCodes") String creditNoteCode) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/transaction/BulkprintCreditNote");
		String[] screditCode = creditNoteCode.split(",");
		List result = new ArrayList();
		CreditNoteBean creditNoteBean = new CreditNoteBean();
		CreditNoteBean signatureBean = new CreditNoteBean();
		Invoice invoiceResultBean = new Invoice();
		CreditNoteBean voyageVesselBean = new CreditNoteBean();
		for(String creditCode : screditCode){
		List alInvResultBean = new ArrayList();
		signatureBean = objCreditNoteService.getCreditNoteDigitalSign(creditCode);
		if (signatureBean.getStatus() == "false") {
			signatureBean.setDisplaySignName("REMARKS");
			signatureBean.setApprovedSign(signatureBean.getRejectedRemarks());
		}
		if (signatureBean.getStatus() == "true") {
			signatureBean.setDisplaySignName("SIGNATURE");
		}

		creditNoteBean = objCreditNoteService.getCreditNoteForView1(creditCode);
		invoiceResultBean = objCreditNoteService.printInvoice(creditNoteBean.getInvoiceNo(), creditNoteBean.getCompanyCode());
		voyageVesselBean = objCreditNoteService.getVesselVoyageDetail(creditNoteBean.getInvoiceNo());
		alInvResultBean.add(signatureBean);
		alInvResultBean.add(creditNoteBean);
		alInvResultBean.add(invoiceResultBean);
		alInvResultBean.add(voyageVesselBean);

		result.add(alInvResultBean);
		}
		
		obj.addObject("result", result);
		//obj.addObject("creditNodeList", creditNoteBean);
		//obj.addObject("companyList", invoiceResultBean);
		//obj.addObject("invoiceDeail", voyageVesselBean);
	
		return obj;
	}
	// Getting vessel and voyagename

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteCreditNote(@RequestBody String creditCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = objCreditNoteService.deleteCreditNote(creditCode);
		return isDeleted;
	}

	@RequestMapping("/bulkMail")
	public @ResponseBody CreditNoteResultBean bulkMail(@RequestBody String creditnoteCode,HttpServletRequest request, HttpServletResponse response) throws CustomException {
		CreditNoteResultBean objCreditNoteResultBean = new CreditNoteResultBean();
		try {
			String [] creditArray = creditnoteCode.split(",");
			
			for(int i=0;i <creditArray.length ;i++){
			 sendMail(creditArray[i], request, response);
				
			}
			objCreditNoteResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCreditNoteResultBean;
	}
	
	@RequestMapping("/sendMail")
	public @ResponseBody boolean sendMail(@RequestBody String creditCode, HttpServletRequest request, HttpServletResponse response) throws Exception {
		boolean isSuccess = false;
		try {
			//String userMailId = "support@paragondynamics.in";
			String[] emailIds = null;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			BunkerRateEmployeeBean objEmployeeBean = objCreditNoteService.getUserMail(userDetails.getUserId());
			String userMailId = objEmployeeBean.getEmployeeEmailId();
			
			Email email = new Email();
			String payerMailId = objCreditNoteService.getPayerMail(creditCode);
			String malaysiaPortCheck = objCreditNoteService.checkMalaysiaPort(creditCode);
			if (malaysiaPortCheck.equalsIgnoreCase("Y")) {
				payerMailId = payerMailId + ", appsupport@marsaocean.com";
			}
			
			
			
			if (!payerMailId.isEmpty()) {
				payerMailId = payerMailId + "," + userMailId;
				String id = new String(userMailId);
				int index = id.indexOf('@');
				String ext = id.substring(index + 1);
				System.out.println(ext);
				if (!ext.equalsIgnoreCase("simatech.com")) {
					userMailId = "appsupport@marsaocean.com";
				}

				emailIds = payerMailId.split(",");
				userMailId="appsupport@marsaocean.com";

				email.setFromEmailAddress(userMailId);
				email.setToEmailAddress(emailIds);
			}
			
			String path = ConfigurationProps.exportFilesPath;
		
			email.setSubject("Credit Note: " + creditCode);

			StringBuffer sb = new StringBuffer();

			sb.append("Dear " + "Customer" + "\n\n");
			sb.append("Please find the attachment for Credit note details:\n\n");

			sb.append("Best Regards" + "\n\n");

			sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "\n\n"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "\n\n");
			sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "\n\n");
			sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "\n\n");
			sb.append("T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "\n\nF: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "\n\nEmail: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));

			email.setBodyText(sb.toString());
			System.out.println("path:::::::::::::::::"+path);
			//path = objCreditNoteService.createPDFFormat(creditCode, request,response, path);
			path = objCreditNoteService.createPDFFormat2(creditCode, request,response, path);
			if (path != "") {
				if (payerMailId != null && payerMailId != "" && payerMailId != "null") {
					objCreditNoteService.sendmail(email, path);
					isSuccess = true;
				} else {
					isSuccess = false;
				}
			} else {
				isSuccess = false;
			}

		} catch (Exception e) {
			isSuccess = false;
			e.printStackTrace();
		}

		return isSuccess;
	}
	
	@RequestMapping("/getExistCreditNoteDtls")
	public @ResponseBody List<CreditNoteBean> getExistCreditNoteDtls(@RequestParam("invoiceNo") String invoiceNo) {
		List<CreditNoteBean> lExistCNList = null;
		lExistCNList = objCreditNoteService.getExistCreditNoteDtlsWithInvoice(invoiceNo);

		return lExistCNList;
	}
	
	@RequestMapping("/getCreditDtlFromInv")
	public @ResponseBody List<CreditNoteDetailBean> getCreditDtlFromInv(@RequestParam("invoiceNo") String invoiceNo) {
		List<CreditNoteDetailBean> lCreditNoteDtlList = null;
		lCreditNoteDtlList = objCreditNoteService.getCreditDtlFromInv(invoiceNo);

		return lCreditNoteDtlList;
	}

	/**
	 * Invoice lines for the Credit Note screen, with the invoice's VAT lines folded onto the line
	 * they belong to so VAT shows on the line's VAT row instead of as a line item of its own.
	 * Kept separate from /getCreditDtlFromInv, which DN Request and the reports also use.
	 */
	@RequestMapping("/getCreditDtlFromInvCN")
	public @ResponseBody List<CreditNoteDetailBean> getCreditDtlFromInvCN(@RequestParam("invoiceNo") String invoiceNo) {
		return objCreditNoteService.getCreditDtlFromInvForCreditNote(invoiceNo);
	}

	@RequestMapping("/bulkPrint1")
	public  @ResponseBody CreditNoteResultBean bulkPrint(@RequestParam("frmNo") String frmNo,@RequestParam("toNo") String toNo) throws Exception {
		
		CreditNoteResultBean objCreditNoteResultBean = new CreditNoteResultBean();
	
		objCreditNoteResultBean.setlBulkInvBeanCN(objCreditNoteService.BulkPrint(frmNo,toNo));
		
		objCreditNoteResultBean.setSuccess(true);


		return objCreditNoteResultBean;
	}
	
	@RequestMapping("/replyMail")
	public @ResponseBody DisputeCorrectionBean editAccountHeadValues(@RequestBody String disputeId) throws CustomException {
		DisputeCorrectionBean objAccountHeadMasterBean = new DisputeCorrectionBean();
		try {
			objAccountHeadMasterBean = objCreditNoteService.getAccountHeadValues(disputeId);
			objAccountHeadMasterBean.setEdit(true);
		} catch (Exception e) {
			objAccountHeadMasterBean.setEdit(false);
			//throw new CustomException();
			e.printStackTrace();
		}
		return objAccountHeadMasterBean;
	}
	

	
	@RequestMapping(value="/exportExcel")
	public @ResponseBody boolean exportExcel(@RequestBody CreditNoteBean objCreditNoteBean,HttpServletRequest request,
			HttpServletResponse response){
		boolean isSuccess = false;
		 String formCode = "F0166";
		try{
			isSuccess = objCreditNoteService.exportExcel(ConfigurationProps.exportFilesPath,objCreditNoteBean,formCode);
			
		}catch(Exception e){

			e.printStackTrace();
			//LOGGER.error("Error",e);
			
		}
		return isSuccess;
	}
	
	@RequestMapping("/submitCNPreProd")
	public @ResponseBody CreditNoteResultBean submitCNPreProd(@RequestParam("creditNoteCode") String creditNoteCode) throws CustomException {
		CreditNoteResultBean bean = new CreditNoteResultBean();
		try {
			bean = objCreditNoteService.submitCNPreProd(creditNoteCode);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	
	
	@RequestMapping("/cancelCNPreProd")
	public @ResponseBody CreditNoteResultBean cancelInvoice(@RequestParam("uuid") String uuid) throws CustomException {
		CreditNoteResultBean bean = new CreditNoteResultBean();
		try {
			bean = objCreditNoteService.cancelCNPreProd(uuid);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	
	
	@RequestMapping("/submitCNProd")
	public @ResponseBody CreditNoteResultBean submitCNProd(@RequestParam("creditNoteCode") String creditNoteCode) throws CustomException {
		CreditNoteResultBean bean = new CreditNoteResultBean();
		try {
			bean = objCreditNoteService.submitCNProd(creditNoteCode);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	
	
	@RequestMapping("/cancelCNProd")
	public @ResponseBody CreditNoteResultBean cancelCNProd(@RequestParam("uuid") String uuid) throws CustomException {
		CreditNoteResultBean bean = new CreditNoteResultBean();
		try {
			bean = objCreditNoteService.cancelCNProd(uuid);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
}
