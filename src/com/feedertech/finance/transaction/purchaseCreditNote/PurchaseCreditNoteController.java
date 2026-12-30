package com.feedertech.finance.transaction.purchaseCreditNote;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;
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
@RequestMapping(value = "app/purchaseCreditNote")
public class PurchaseCreditNoteController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PurchaseCreditNoteController.class);

	@Autowired
	private PurchaseCreditNoteService objCreditNoteService;

	@SuppressWarnings("unchecked")
	@RequestMapping("/getAcctHeadCombo")
	public @ResponseBody List<PurchaseCreditNoteBean> getAcctHeadComboList() {
		List<PurchaseCreditNoteBean> lAcctHeadList = null;
		lAcctHeadList = objCreditNoteService.getAcctHeadComboList();

		return lAcctHeadList;
	}

	@RequestMapping("/getInvoiceNo")
	public @ResponseBody List<PurchaseCreditNoteBean> getInvoiceNo(@RequestParam("acctHeadCode") String sAcctHeadCode) {
		List<PurchaseCreditNoteBean> lInvoiceNoList = null;
		lInvoiceNoList = objCreditNoteService.getInvoiceNoList(sAcctHeadCode);

		return lInvoiceNoList;
	}

	@RequestMapping("/getSupplierCurExg")
	public @ResponseBody List<PurchaseCreditNoteBean> getSupplierCurExg(@RequestParam("acctHeadCode") String sAcctHeadCode) {
		List<PurchaseCreditNoteBean> lInvoiceNoList = null;
		lInvoiceNoList = objCreditNoteService.getSupplierCurExg(sAcctHeadCode);

		return lInvoiceNoList;
	}

	@RequestMapping("/cnlist")
	public @ResponseBody PurchaseCreditNoteResultBean getCreditNoteHeaderList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		PurchaseCreditNoteResultBean objCreditNoteResultBean = new PurchaseCreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			String companyCode = userDetails.getCompanyCode();
			System.out.println("companyCode" + companyCode);
			
			objCreditNoteResultBean.setlCreditNoteBean(objCreditNoteService.getCreditNoteList(limit, offset, formCode, userId));
			objCreditNoteResultBean.setReverseList(objCreditNoteService.reverseList());
			objCreditNoteResultBean.setSuccess(true);
			objCreditNoteResultBean.setCompanyCode(companyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return objCreditNoteResultBean;
	}
	
	@RequestMapping("/cnlistall")
	public @ResponseBody PurchaseCreditNoteResultBean getCreditNoteHeaderALLList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		PurchaseCreditNoteResultBean objCreditNoteResultBean = new PurchaseCreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			String companyCode = userDetails.getCompanyCode();
			System.out.println("companyCode" + companyCode);
			
			objCreditNoteResultBean.setlCreditNoteBean(objCreditNoteService.getCreditNoteHeaderALLList(limit, offset, formCode, userId));
			//objCreditNoteResultBean.setReverseList(objCreditNoteService.reverseList());
			objCreditNoteResultBean.setSuccess(true);
			objCreditNoteResultBean.setCompanyCode(companyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return objCreditNoteResultBean;
	}
	
	@RequestMapping("/cnsearchlist")
	public @ResponseBody PurchaseCreditNoteResultBean getCreditNoteSearchList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,@RequestParam("creditNoteNo") String creditNoteNo) throws CustomException {
		PurchaseCreditNoteResultBean objCreditNoteResultBean = new PurchaseCreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			String companyCode = userDetails.getCompanyCode();
			System.out.println("companyCode" + companyCode);
			
			objCreditNoteResultBean.setlCreditNoteBean(objCreditNoteService.getCreditNoteSearchList(limit, offset, formCode, userId,creditNoteNo));
			objCreditNoteResultBean.setReverseList(objCreditNoteService.reverseList());
			objCreditNoteResultBean.setSuccess(true);
			objCreditNoteResultBean.setCompanyCode(companyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return objCreditNoteResultBean;
	}

	
	@RequestMapping(value = "/getPurchaseno" , method = RequestMethod.GET)
	public @ResponseBody PurchaseCreditNoteResultBean  getPurchaseno(@RequestParam("creditNoteNo") String pocode)  throws CustomException {
		
		PurchaseCreditNoteResultBean  bean = new PurchaseCreditNoteResultBean() ;
		try {
			bean.setlBean( objCreditNoteService.getPurchaseno(pocode));
			
		} catch (Exception e) {
			throw new CustomException();
		}
		return bean;

	}
	@RequestMapping("/save")
	public @ResponseBody PurchaseCreditNoteResultBean saveCRData(@RequestBody PurchaseCreditNoteBean objCreditNoteBean) throws CustomException {
		PurchaseCreditNoteResultBean objCreditNoteResultBean = new PurchaseCreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objCreditNoteResultBean.setlCreditNoteBean(objCreditNoteService.saveCRData(objCreditNoteBean, userId, false));
			objCreditNoteResultBean.setMessage(objCreditNoteBean.getMessage());
			if(objCreditNoteResultBean.getMessage().equalsIgnoreCase("")){
				objCreditNoteResultBean.setSuccess(true);
				}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCreditNoteResultBean;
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
		PurchaseCreditNoteResultBean objCreditNoteResultBean = new PurchaseCreditNoteResultBean();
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
	public @ResponseBody boolean approveCreditNoteSign(@RequestBody PurchaseCreditNoteBean creditNode) throws CustomException {
		PurchaseCreditNoteResultBean objCreditNoteResultBean = new PurchaseCreditNoteResultBean();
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
	public @ResponseBody PurchaseCreditNoteBean getCreditNoteForEdit(@RequestParam("creditCode") String creditCode) throws CustomException {
		PurchaseCreditNoteBean debitNoteBean = new PurchaseCreditNoteBean();
		try {
			debitNoteBean = objCreditNoteService.getCreditNoteForEdit(creditCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return debitNoteBean;
	}

	@RequestMapping("/getCreditNoteForView")
	public @ResponseBody PurchaseCreditNoteBean getCreditNoteForView(@RequestParam("creditCode") String creditCode) throws CustomException {
		PurchaseCreditNoteBean debitNoteBean = new PurchaseCreditNoteBean();
		try {
			debitNoteBean = objCreditNoteService.getCreditNoteForView(creditCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return debitNoteBean;
	}

	@RequestMapping("/update")
	public @ResponseBody boolean updateCRData(@RequestBody PurchaseCreditNoteBean objCreditNoteBean) throws CustomException {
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
		obj = new ModelAndView("finance/transaction/printPurchaseCreditNote");

		PurchaseCreditNoteBean purchaseCreditNoteBean = new PurchaseCreditNoteBean();
		PurchaseCreditNoteBean voyageVesselBean = new PurchaseCreditNoteBean();

		purchaseCreditNoteBean = objCreditNoteService.getCreditNoteForView(creditCode);
		Invoice invoiceResultBean = new Invoice();
		boolean daAuto =false;
		invoiceResultBean = objCreditNoteService.printInvoice(purchaseCreditNoteBean.getCreditNoteCode(), purchaseCreditNoteBean.getCompanyCode());
	/*	if(purchaseCreditNoteBean.getNarration() != null && !"".equalsIgnoreCase(purchaseCreditNoteBean.getNarration())){
			
			String[] narration = purchaseCreditNoteBean.getNarration().split("-");
			
			if(narration[1].trim().equalsIgnoreCase("Auto transfer entry")){
				 daAuto =true;
			}
		}*/
		
		if(creditCode.contains("SIPDN") || creditCode.contains("MAPDN")){
			 daAuto =true;
			 purchaseCreditNoteBean.setDaAutoEntry(true);
		}
		
		if(!daAuto)
			voyageVesselBean = objCreditNoteService.getVesselVoyageDetail(purchaseCreditNoteBean.getInvoiceNo());
		
		obj.addObject("creditNodeList", purchaseCreditNoteBean);
		obj.addObject("companyList", invoiceResultBean);
		obj.addObject("invoiceDeail", voyageVesselBean);

		return obj;
	}

	// Getting vessel and voyagename

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteCreditNote(@RequestBody String creditCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = objCreditNoteService.deleteCreditNote(creditCode);
		return isDeleted;
	}
	
	@RequestMapping("/reversePCN")
	public @ResponseBody PurchaseCreditNoteResultBean reversePCN(@RequestBody PurchaseCreditNoteBean purchaseCreditNoteBean) throws Exception {
		PurchaseCreditNoteResultBean objCashBankReceiptResultBean = new PurchaseCreditNoteResultBean();
		boolean isSuccess = false;
		String sErrorMessage = "";
		try {
			sErrorMessage = objCreditNoteService.reversePCN(purchaseCreditNoteBean);
			if(sErrorMessage.equals("S")){
				isSuccess = true;
				objCashBankReceiptResultBean.setsErrorMessage("Reversed successfully");
			} 
			else if(sErrorMessage.contains("System will not allow to post future year of entry")){
				isSuccess = false;
				objCashBankReceiptResultBean.setsErrorMessage(sErrorMessage);
			} 
			else if(sErrorMessage.contains("Account Closed")){
				isSuccess = false;
				objCashBankReceiptResultBean.setsErrorMessage(sErrorMessage);
			}
				else{
				isSuccess = false;
				objCashBankReceiptResultBean.setsErrorMessage("PCN already reversed");
			}
			objCashBankReceiptResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			sErrorMessage = "Error.Please try again later!..";
			isSuccess = false;
			objCashBankReceiptResultBean.setsErrorMessage(sErrorMessage);
			objCashBankReceiptResultBean.setSuccess(isSuccess);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objCashBankReceiptResultBean;
	}
	
  @RequestMapping("/saveDraft")
	public @ResponseBody PurchaseCreditNoteResultBean savePurchaseInvoiceDraft(@RequestBody PurchaseCreditNoteBean objPurchaseCreditNoteBean) throws Exception {
		boolean isAdded = false;
		PurchaseCreditNoteResultBean objResultBean = new PurchaseCreditNoteResultBean();
		try {
			objResultBean = objCreditNoteService.saveDraft(objPurchaseCreditNoteBean);
			if(objResultBean.getMessage().equalsIgnoreCase("")){
				objResultBean.setSuccess(true);
				}
		} catch (Exception e) {
			//LOGGER.error("Error", e);			
			throw new CustomException();

		}
		return objResultBean;
	}
	
	@RequestMapping("/DraftlistForPending")
	public @ResponseBody PurchaseCreditNoteResultBean getPurchaseCreditNotePendingDraft(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		PurchaseCreditNoteResultBean objPurchaseCreditNoteResultBean = new PurchaseCreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurchaseCreditNoteResultBean.setObjPuCreHdrPenDraftBean(objCreditNoteService.getPurchaseCreditNotePendingDraft(formCode, userId));
			objPurchaseCreditNoteResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPurchaseCreditNoteResultBean;
	}
	
	@RequestMapping("/getCreditNoteForViewForPendingDraft")
	public @ResponseBody PurchaseCreditNoteBean getCreditNoteForViewForPendingDraft(@RequestParam("creditCode") String creditCode) throws CustomException {
		PurchaseCreditNoteBean debitNoteBean = new PurchaseCreditNoteBean();
		try {
			debitNoteBean = objCreditNoteService.getCreditNoteForViewForPendingDraft(creditCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return debitNoteBean;
	}
	
	@RequestMapping("/approveCreditNoteMain")
	public @ResponseBody PurchaseCreditNoteResultBean savePurchaseCreditNotePend(@RequestParam("creditNoteNo") String creditNoteNo, @RequestParam("approveDate") String approveDate)
			throws Exception {
		boolean isAdded = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isSuccess = false;
		PurchaseCreditNoteResultBean newobjectres = new PurchaseCreditNoteResultBean();
		try {

			newobjectres = objCreditNoteService.addPurchaseCreditNoteMain(creditNoteNo, userId, approveDate);
			newobjectres.setSuccess(true);

		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();

		}
		return newobjectres;
	}
	
	@RequestMapping("/Draftlist")
	public @ResponseBody PurchaseCreditNoteResultBean getPurchasecreditnoteBeanDraft(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		PurchaseCreditNoteResultBean objPurInvLstHdrResultBean = new PurchaseCreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setObjPurcreditLstBean(objCreditNoteService.getPurchasecreditnoteBeanDraft(formCode, userId));
			objPurInvLstHdrResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return objPurInvLstHdrResultBean;
	}
	
	@RequestMapping("/getDraftData")
	public @ResponseBody PurchaseCreditNoteBean getViewData(@RequestParam("creditNoteCode") String creditNoteCode) throws Exception {

		PurchaseCreditNoteBean objBean = new PurchaseCreditNoteBean();
		objBean = objCreditNoteService.getPurchaseCreditnoteView(creditNoteCode);

		return objBean;
	}
	
	@RequestMapping("/getCreditNoteForEditDraft")
	public @ResponseBody PurchaseCreditNoteBean getCreditNoteForEditDraft(@RequestParam("creditCode") String creditCode) throws CustomException {
		PurchaseCreditNoteBean debitNoteBean = new PurchaseCreditNoteBean();
		try {
			debitNoteBean = objCreditNoteService.getCreditNoteForEditDraft(creditCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return debitNoteBean;
	}
	
	@RequestMapping(value="/fileUploadCheck")
	public @ResponseBody PurchaseCreditNoteResultBean fileUploadCheck(@RequestParam String creditNoteNo) throws Exception {
		
		PurchaseCreditNoteResultBean objPurchaseCreditNoteResultBean = new PurchaseCreditNoteResultBean();
		
		try {
			objPurchaseCreditNoteResultBean=objCreditNoteService.fileUploadCheck(creditNoteNo);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return objPurchaseCreditNoteResultBean;
		
		
	}
	
	@RequestMapping("/deleteTemp")
	public @ResponseBody boolean deletePurchaseCreditNoteTemp(@RequestBody String creditNoteNo) throws Exception {
		boolean isDeleted = false;
		isDeleted = objCreditNoteService.deletePurchaseCreditNoteTemp(creditNoteNo);
		return isDeleted;
	}
	
	@RequestMapping("/ePurchaseCreditNoteList")
	public @ResponseBody PurchaseCreditNoteResultBean ePurchaseCreditNoteList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		PurchaseCreditNoteResultBean objCreditNoteResultBean = new PurchaseCreditNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			String companyCode = userDetails.getCompanyCode();
			System.out.println("companyCode" + companyCode);
			
			objCreditNoteResultBean.setlCreditNoteBean(objCreditNoteService.getCreditNoteList1(limit, offset, formCode, userId));
			objCreditNoteResultBean.setSuccess(true);
			objCreditNoteResultBean.setCompanyCode(companyCode);

		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println(new Date());
		return objCreditNoteResultBean;
	}
	
	
	
	@RequestMapping("/submitinvoicePreProd")
	public @ResponseBody PurchaseCreditNoteResultBean submitinvoiceProd(@RequestParam("creditNoteCode") String creditNoteCode) throws CustomException {
		PurchaseCreditNoteResultBean bean = new PurchaseCreditNoteResultBean();
		try {
			bean = objCreditNoteService.submitinvoicePreProd(creditNoteCode);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping("/cancelDNPreProd")
	public @ResponseBody PurchaseCreditNoteResultBean cancelDNPreProd(@RequestParam("uuid") String uuid) throws CustomException {
		PurchaseCreditNoteResultBean bean = new PurchaseCreditNoteResultBean();
		try {
			bean = objCreditNoteService.cancelDNPreProd(uuid);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	
	
	@RequestMapping("/submitDNProd")
	public @ResponseBody PurchaseCreditNoteResultBean submitDNProd(@RequestParam("creditNoteCode") String creditNoteCode) throws CustomException {
		PurchaseCreditNoteResultBean bean = new PurchaseCreditNoteResultBean();
		try {
			bean = objCreditNoteService.submitDNProd(creditNoteCode);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping("/cancelDNProd")
	public @ResponseBody PurchaseCreditNoteResultBean cancelDNProd(@RequestParam("uuid") String uuid) throws CustomException {
		PurchaseCreditNoteResultBean bean = new PurchaseCreditNoteResultBean();
		try {
			bean = objCreditNoteService.cancelDNProd(uuid);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
}
