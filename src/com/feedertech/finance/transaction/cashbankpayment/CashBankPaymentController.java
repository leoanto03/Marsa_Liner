package com.feedertech.finance.transaction.cashbankpayment;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.transaction.cashbankreceipt.CBInvoiceAllocationBean;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptResultBean;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptService;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationResultBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationService;
import com.feedertech.master.user.UserDetail;


/**
 * 
 * @author raghavan
 *
 * 
 * @version 1.0
 * @revision 8-July-2015; Created
 */

@Controller
@RequestMapping(value = "app/cashbankPayment")
public class CashBankPaymentController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CashBankPaymentController.class);

	@Autowired
	private CashBankPaymentService objCashBankPaymentService;
	
	@Autowired
	public PaymentInformationService paymentInformationService;

	@Autowired
	private com.feedertech.finance.transaction.cashbankpayment.petrasync.PetraAutoSync petraAutoSync;

	@RequestMapping("/getBankAcctList")
	public @ResponseBody List<CashBankPaymentBean> getBankAcctList(@RequestParam("paymentType") String sPaymentType) {
		List<CashBankPaymentBean> lBankAcctList = null;

		lBankAcctList = objCashBankPaymentService.getBankAcctList(sPaymentType);

		return lBankAcctList;
	}
	
	/** Lets the payment form warn and disable Save before the user submits. The save paths re-check. */
	@RequestMapping("/getAvailableBalance")
	public @ResponseBody java.util.Map<String, Object> getAvailableBalance(@RequestParam("accountCode") String accountCode) {
		java.util.Map<String, Object> result = objCashBankPaymentService.getPaymentAccountBalance(accountCode);
		return result != null ? result : new java.util.HashMap<String, Object>();
	}

	@RequestMapping(value = "/getBankAcctListwithcomp")
	public @ResponseBody CashBankPaymentResultBean getBankDrpDwnwithcomp(@RequestParam("companyCode") String scompanyCode,@RequestParam("paymentType") String sPaymentType) throws CustomException {
		CashBankPaymentResultBean objbankpay = new CashBankPaymentResultBean();
		List<CashBankPaymentBean> lBankAcctList = new ArrayList<>();
		try {
			lBankAcctList = objCashBankPaymentService.getBankAcctListwithcomp(scompanyCode,sPaymentType);
			objbankpay.setBankcashlist(lBankAcctList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objbankpay;
	}

	@RequestMapping("/getExchangeRateWithCurrency")
	public @ResponseBody List<CashBankPaymentBean> getExchangeRateWithCurrency(@RequestParam("currencyCode") String sCurrencyCode) {
		List<CashBankPaymentBean> currExgRateList = null;
		currExgRateList = objCashBankPaymentService.getExchangeRateWithCurrency(sCurrencyCode);

		return currExgRateList;
	}

	@RequestMapping("/getPmtOrderNoList")
	public @ResponseBody List<CashBankPaymentBean> getPaymentOrderNoList(@RequestParam("supplierCode") String sSupplierCode) {
		List<CashBankPaymentBean> lPmtOrdList = null;
		lPmtOrdList = objCashBankPaymentService.getPaymentOrderNoList(sSupplierCode);
		return lPmtOrdList;
	}

	@RequestMapping("/getLPOList")
	public @ResponseBody List<CashBankPaymentBean> getLPOList(@RequestParam("supplierCode") String sSupplierCode) {
		List<CashBankPaymentBean> lLPOList = null;
		lLPOList = objCashBankPaymentService.getLPOList(sSupplierCode);
		return lLPOList;
	}

	@RequestMapping("/getVoyageList")
	public @ResponseBody List<CashBankPaymentBean> getVoyageList() {
		List<CashBankPaymentBean> voyageList = null;
		voyageList = objCashBankPaymentService.getVoyageList();

		return voyageList;
	}

	@RequestMapping("/getAttributeListWithAccountCode")
	public @ResponseBody List<CashBankPaymentBean> getAttributeListWithAccountCode(@RequestParam("accountCode") String accountCode) {
		List<CashBankPaymentBean> attributeList = null;
		attributeList = objCashBankPaymentService.getAttributeListWithAccountCode(accountCode);

		return attributeList;
	}

	@RequestMapping("/cbplist")
	public @ResponseBody CashBankPaymentResultBean getCashBankPaymentHdrList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType) throws CustomException {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankPaymentResultBean
					.setlCashbankpaymentBean(objCashBankPaymentService.getCashBankPaymentHdrList(limit, offset, formCode, userId, paymentType));
			objCashBankPaymentResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankPaymentResultBean;
	}

	@RequestMapping("/cbplistall")
	public @ResponseBody CashBankPaymentResultBean getCashBankPaymentHdrListAll(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType) throws CustomException {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankPaymentResultBean
					.setlCashbankpaymentBean(objCashBankPaymentService.getCashBankPaymentHdrListAll(limit, offset, formCode, userId, paymentType));
			objCashBankPaymentResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankPaymentResultBean;
	}
	
	
	@RequestMapping(value = "/getcashbankvoucher" , method = RequestMethod.GET)
	public @ResponseBody CashBankPaymentResultBean  getCashbankvoucher(@RequestParam String paymentCode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType)  throws CustomException {

		CashBankPaymentResultBean  bean = new CashBankPaymentResultBean() ;
		try {
			bean.setlBean( objCashBankPaymentService.getCashbankvoucher(paymentCode, paymentType));

		} catch (Exception e) {

			throw new CustomException();
		}
		return bean;

	}

	@RequestMapping(value = "/getcashbankvoucherno" , method = RequestMethod.GET)
	public @ResponseBody CashBankPaymentResultBean  getCashbankvoucherno(@RequestParam("paymentCodeno") String paymentCode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType)  throws CustomException {

		CashBankPaymentResultBean  bean = new CashBankPaymentResultBean() ;
		try {
			bean.setlBean( objCashBankPaymentService.getCashbankvoucherno(paymentCode, paymentType));

		} catch (Exception e) {

			throw new CustomException();
		}
		return bean;

	}
	
	
	@RequestMapping("/cbpsearch")
	public @ResponseBody CashBankPaymentResultBean getCashBankPaymentlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,@RequestParam("paymentCode") String paymentCode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType ) throws CustomException {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankPaymentResultBean
					.setlCashbankpaymentBean(objCashBankPaymentService.getCashBankPaymentlist(limit, offset, formCode, userId,paymentCode, paymentType));
			objCashBankPaymentResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankPaymentResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody CashBankPaymentResultBean saveCashBankPayment(@RequestBody CashBankPaymentBean objCashBankPaymentBean) {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		try {
			objCashBankPaymentResultBean.setlCashbankpaymentBean(objCashBankPaymentService.saveCashBankPmtData(objCashBankPaymentBean, userId,
					companyCode));
			

			if(objCashBankPaymentBean.getsErrorMessage().equalsIgnoreCase("")){
				objCashBankPaymentResultBean.setSuccess(true);
				}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objCashBankPaymentResultBean;
	}

	@RequestMapping("/getPaymentVoucherDetailforEdit")
	public @ResponseBody CashBankPaymentBean getPaymentVoucherDetailforEdit(@RequestParam("voucherNo") String sVoucherNo) {
		CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
		try {
			objCashBankPaymentBean = objCashBankPaymentService.getPaymentVoucherDetailforEdit(sVoucherNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objCashBankPaymentBean;
	}
	
	@RequestMapping("/getPaymentVoucherHeaderExchangeRate")
	public @ResponseBody Double getPaymentVoucherHeaderExchangeRate(@RequestParam("voucherNo") String sVoucherNo) {
		Double exchangeRate = 0.0;
		try {
			exchangeRate = objCashBankPaymentService.getPaymentVoucherHeaderExchangeRate(sVoucherNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return exchangeRate;
	}

	@RequestMapping("/getPaymentVoucherDraftforEdit")
	public @ResponseBody CashBankPaymentBean getPaymentVoucherDraftforEdit(@RequestParam("voucherNo") String sVoucherNo) {
		CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
		try {
			objCashBankPaymentBean = objCashBankPaymentService.getPaymentVoucherDraftforEdit(sVoucherNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objCashBankPaymentBean;
	}

	@RequestMapping("/update")
	public @ResponseBody CashBankPaymentResultBean updateCashBankPayment(@RequestBody CashBankPaymentBean objCashBankPaymentBean) {
		boolean isSucess = false;
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		try {
			isSucess = objCashBankPaymentService.updateCashBankPayment(objCashBankPaymentBean);
			objCashBankPaymentResultBean.setSuccess(isSucess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objCashBankPaymentResultBean;
	}

	@RequestMapping("/deleteCB")
	public @ResponseBody CashBankPaymentResultBean deleteCashBankPayment(@RequestParam("VoucherNo") String sVoucherNo) {
		boolean isSucess = false;
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		try {
			isSucess = objCashBankPaymentService.deleteCashBankPayment(sVoucherNo);
			objCashBankPaymentResultBean.setSuccess(isSucess);

		} catch (Exception e) {
			objCashBankPaymentResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
		}
		return objCashBankPaymentResultBean;
	}

	@RequestMapping("/reversePayment")
	public @ResponseBody CashBankPaymentResultBean reversePayment(@RequestBody CashBankPaymentBean voucherBean) {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		try {
			objCashBankPaymentResultBean.setMessage(objCashBankPaymentService.reversePayment(voucherBean));
			objCashBankPaymentResultBean.setSuccess(true);

		} catch (Exception e) {
			objCashBankPaymentResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
		}
		return objCashBankPaymentResultBean;
	}

	
	@RequestMapping("/checkReverseExistOrNot")
	public @ResponseBody CashBankPaymentResultBean checkReverseExistOrNot(@RequestParam("cbVoucherNo") String voucherNo) {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		try {
			objCashBankPaymentResultBean=objCashBankPaymentService.checkReverseExistOrNot(voucherNo);

		} catch (Exception e) {
			objCashBankPaymentResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
		}
		return objCashBankPaymentResultBean;
	}
	
	@RequestMapping("/print")
	public ModelAndView printPaymentVoucher(@RequestParam("cbVoucherNo") String voucherNo) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("finance/transaction/print/printCBPaymentVoucher");

		CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();

		objCashBankPaymentBean = objCashBankPaymentService.getPaymentVoucherforView(voucherNo);

		obj.addObject("paymentVoucherList", objCashBankPaymentBean);
		obj.addObject("userName", objCashBankPaymentBean.getCreatedBy());

		return obj;
	}

	@RequestMapping("/viewCashBank")
	public @ResponseBody CashBankPaymentBean viewCashBankPayment(@RequestParam("cbVoucherNo") String voucherNo) throws Exception{
		return objCashBankPaymentService.getPaymentVoucherforView(voucherNo);
	}
	
	@RequestMapping("/saveDraft")
	public @ResponseBody CashBankPaymentResultBean saveDraft(@RequestBody CashBankPaymentBean objCashBankPaymentBean) {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		try {
			objCashBankPaymentResultBean.setlCashbankpaymentBean(objCashBankPaymentService.savePaymentDraft(objCashBankPaymentBean, userId,
					companyCode));
			objCashBankPaymentResultBean.setMessage(objCashBankPaymentBean.getMessage());
			if(objCashBankPaymentResultBean.getMessage().equalsIgnoreCase("")){
				objCashBankPaymentResultBean.setSuccess(true);
				}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objCashBankPaymentResultBean;
	}
	
	
	@RequestMapping("/draftList")
	public @ResponseBody CashBankPaymentResultBean getCashBankPaymentHdrListdraft(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType) throws CustomException {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			List<CashBankPaymentBean> lDrafts = objCashBankPaymentService.getCashBankPaymentHdrListdraft(limit, offset, formCode, userId,
					paymentType);

			// Each row carries its own approval stage and this user's rights over it, so the
			// list template never has to know who the approvers are.
			List<Integer> approverLevels = objCashBankPaymentService.getApproverLevels(userId, paymentType);
			applyApprovalFlags(lDrafts, approverLevels, userId,
					objCashBankPaymentService.getLevel1OversightApprovers(paymentType));

			objCashBankPaymentResultBean.setlCashbankpaymentBean(lDrafts);
			objCashBankPaymentResultBean.setApproverLevels(approverLevels);
			objCashBankPaymentResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankPaymentResultBean;
	}
	@RequestMapping(value = "/supplierPaymentListWithCompany")
	public @ResponseBody CashBankPaymentResultBean getSupplierPaymentListWithCompany(@RequestParam("supplierCode") String supplierCode,@RequestParam("companyCode") String scompanyCode,@RequestParam("voucherdt") String voucherdt,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType) throws CustomException {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		List<SelectivityBean> lAdvancePaymentList = new ArrayList<>();
		List<PaymentInformationBean> lPendingInvoice = new ArrayList<>();
		try {
			lAdvancePaymentList = objCashBankPaymentService.getSupplierPaymentListWithCompany(supplierCode,scompanyCode,paymentType);
			lPendingInvoice = objCashBankPaymentService.getPendingPaymentInvoices(supplierCode,scompanyCode,  voucherdt);

			objCashBankPaymentResultBean.setlPaymentList(lAdvancePaymentList);
			objCashBankPaymentResultBean.setLpendingPaymentInvoiceList(lPendingInvoice);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankPaymentResultBean;
	}
	
	@RequestMapping(value = "/getAdvanceAmount")
	public @ResponseBody CBInvoiceAllocationBean getAdvanceAmount(@RequestParam("receiptCode") String sReceiptCode,@RequestParam("customerCode") String scustomerCode,@RequestParam("companyCode") String sCompanyCode) throws CustomException {
		CBInvoiceAllocationBean objCbInvoiceAllocationBean = new CBInvoiceAllocationBean();
		try {
			objCbInvoiceAllocationBean = objCashBankPaymentService.getAdvanceAmount(sReceiptCode,scustomerCode,sCompanyCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCbInvoiceAllocationBean;
	}
	
	@RequestMapping("/cbpallocateInvoice")
	public @ResponseBody CashBankPaymentResultBean allocateInvoice(@RequestBody CashBankPaymentManualInvoiceBean objBankPaymentManualInvoiceBean) throws Exception {
		CashBankPaymentResultBean objCashBankPaymentResultBean =new CashBankPaymentResultBean();
		try {
//			if(objBankPaymentManualInvoiceBean.getAllocationAmt() == objBankPaymentManualInvoiceBean.getBalanceAmt()){
				objCashBankPaymentResultBean = objCashBankPaymentService.allocateManualInvoice(objBankPaymentManualInvoiceBean);
//			}else{
//				objCashBankPaymentResultBean.setSuccess(false);
//			}
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objCashBankPaymentResultBean;
	}
	@RequestMapping("/getUnAllocatedList")
	public @ResponseBody CashBankPaymentResultBean getUnAllocatedList(@RequestParam(value="companyCode") String companyCode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType){
		CashBankPaymentResultBean resultBean=new CashBankPaymentResultBean();
		resultBean.setUnAllocatedList(objCashBankPaymentService.getUnAllocatedList(companyCode, paymentType));
		return resultBean;
	}
	
	@RequestMapping(value = "/validatePOR")
	public @ResponseBody CashBankPaymentResultBean validatePOR(@RequestParam("porno") String porno ) throws CustomException {
		CashBankPaymentResultBean objbankpay = new CashBankPaymentResultBean();
		try {
			objbankpay=objCashBankPaymentService.validatePOR(porno);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objbankpay;
	}
	
	@RequestMapping("/showPendingPaymentInformationList")
	public @ResponseBody PaymentInformationResultBean showPendingPaymentInformationList(@RequestBody PaymentInformationBean objPaymentInformationBean)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		try {
			objPaymentInformationResultBean.setlPaymentInformationList(paymentInformationService
					.showPendingPaymentInformationList(objPaymentInformationBean));
			objPaymentInformationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}
	
	@RequestMapping("/showPendingPORs")
	public @ResponseBody PaymentInformationResultBean showPendingPORs(@RequestBody PaymentInformationBean objPaymentInformationBean)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		try {
			objPaymentInformationResultBean.setlPaymentInformationList(paymentInformationService
					.showPendingPORs(objPaymentInformationBean));
			objPaymentInformationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}
	
	@RequestMapping("/checkPartyInv")
	public @ResponseBody CashBankPaymentResultBean checkPartyInv(@RequestBody String partyInvNo) throws CustomException {
		CashBankPaymentResultBean objPurchaseInvoiceResultBean = new CashBankPaymentResultBean();
		String sInvoiceNo = "";
		try {
			sInvoiceNo = objCashBankPaymentService.checkPartyInv(partyInvNo);
			if(sInvoiceNo!=""){
				objPurchaseInvoiceResultBean.setBankpayment(sInvoiceNo);
				objPurchaseInvoiceResultBean.setSuccess(true);
			}else{
				objPurchaseInvoiceResultBean.setSuccess(false);
			}
			
		} catch (Exception e) {
			objPurchaseInvoiceResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objPurchaseInvoiceResultBean;
	}
	
	@Autowired
	private CashBankReceiptService cashBankReceiptService;
	
	@RequestMapping(value = "/exportToExcel", method = RequestMethod.POST)
	public @ResponseBody CashBankReceiptResultBean exportTBExcel(@RequestBody String voucherNo, HttpServletRequest request,
			HttpServletResponse response) {
		CashBankReceiptResultBean reportBuilderResultBean = new CashBankReceiptResultBean();
		boolean isSuccess = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			reportBuilderResultBean.setFileName(cashBankReceiptService.exportToExcel(ConfigurationProps.exportFilesPath, voucherNo));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping("/getVatPayment")
	public @ResponseBody CashBankPaymentBean getVatPayment(@RequestParam("voucherNo") String sVoucherNo) {
		CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
		try {
			objCashBankPaymentBean = objCashBankPaymentService.getVatPayment(sVoucherNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objCashBankPaymentBean;
	}

	@RequestMapping(value = "/exportPaymentListExcel", method = RequestMethod.POST)
	public @ResponseBody CashBankPaymentResultBean exportPaymentListExcel(@RequestBody CashBankPaymentBean exportFilterBean,
			HttpServletRequest request, HttpServletResponse response) {
		CashBankPaymentResultBean resultBean = new CashBankPaymentResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileName = objCashBankPaymentService.exportPaymentListExcel(
					ConfigurationProps.exportFilesPath,
					exportFilterBean.getPaymentType(),
					exportFilterBean.getPmtType(),
					exportFilterBean.getFormCode(),
					userId);
			resultBean.setFileName("filePath/"+fileName);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			//LOGGER.error("Error", e);
		}
		return resultBean;
	}

	/* =====================================================================================
	 * Two-level draft approval (Cash Payment / Bank Payment)
	 *
	 * Cash and Bank Payment vouchers are saved as drafts only. A draft becomes a live
	 * voucher when level 2 approves it - that is the single remaining path into
	 * cashbank_pay_hdr / cashbank_pay_dtl for these two modules.
	 *
	 * Every endpoint here takes the acting user from the security context and re-checks it
	 * against cbp_approval_config in the DAO; the client never states who it is.
	 * ===================================================================================== */

	/**
	 * Levels the logged-in user may sign off for this module. The draft list uses this to
	 * decide which approve buttons to render - it is a display hint, not the access check.
	 */
	@RequestMapping("/approverLevels")
	public @ResponseBody CashBankPaymentResultBean getApproverLevels(
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType) {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objCashBankPaymentResultBean.setApproverLevels(
					objCashBankPaymentService.getApproverLevels(userDetails.getUserId(), paymentType));
			objCashBankPaymentResultBean.setSuccess(true);
		} catch (Exception e) {
			objCashBankPaymentResultBean.setApproverLevels(new ArrayList<Integer>());
			objCashBankPaymentResultBean.setSuccess(false);
		}
		return objCashBankPaymentResultBean;
	}

	/**
	 * Level 1 or level 2 sign-off on a draft. On level 2 the draft is promoted to a live
	 * payment voucher and the returned message carries the new voucher number.
	 */
	@RequestMapping(value = "/approveDraft", method = RequestMethod.POST)
	public @ResponseBody CashBankPaymentResultBean approveDraft(@RequestBody CashBankPaymentApprovalBean objApprovalBean) {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objCashBankPaymentResultBean = objCashBankPaymentService.approveDraft(objApprovalBean, userDetails.getUserId());

				// The approval transaction has committed, so on final approval the voucher now exists.
				// Hand it to the Petra sync in the background. This only queues the work and can never
				// slow down or fail the approval.
				try {
					if (objCashBankPaymentResultBean != null && objCashBankPaymentResultBean.isSuccess()
							&& StringUtils.isNotBlank(objCashBankPaymentResultBean.getApprovedVoucherNo())) {
						petraAutoSync.afterVoucherPosted(objCashBankPaymentResultBean.getApprovedVoucherNo(),
								userDetails.getUserId());
					}
				} catch (RuntimeException ignore) {
					// the approval itself succeeded; the Petra Sync screen still shows the voucher for a manual sync
				}
		} catch (CustomException e) {
			// Rejections of the request itself (wrong user, wrong stage, duplicate voucher)
			// are shown to the approver verbatim - they are all actionable.
			objCashBankPaymentResultBean.setSuccess(false);
			objCashBankPaymentResultBean.setMessage(e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			objCashBankPaymentResultBean.setSuccess(false);
			objCashBankPaymentResultBean.setMessage("Unable to approve. Please try again.");
		}
		return objCashBankPaymentResultBean;
	}

	/** Sends a draft back to the maker with the approver's remark. Remark is mandatory. */
	@RequestMapping(value = "/rejectDraft", method = RequestMethod.POST)
	public @ResponseBody CashBankPaymentResultBean rejectDraft(@RequestBody CashBankPaymentApprovalBean objApprovalBean) {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objCashBankPaymentResultBean = objCashBankPaymentService.rejectDraft(objApprovalBean, userDetails.getUserId());
		} catch (CustomException e) {
			objCashBankPaymentResultBean.setSuccess(false);
			objCashBankPaymentResultBean.setMessage(e.getMessage());
		} catch (Exception e) {
			objCashBankPaymentResultBean.setSuccess(false);
			objCashBankPaymentResultBean.setMessage("Unable to reject. Please try again.");
		}
		return objCashBankPaymentResultBean;
	}

	/**
	 * Stamps each draft row with the stage label and with whether this particular user may
	 * act on it, so the list template stays free of approver logic.
	 */
	private void applyApprovalFlags(List<CashBankPaymentBean> lDrafts, List<Integer> approverLevels, String userId,
			List<String> lOversightApprovers) {
		if (lDrafts == null) {
			return;
		}
		// Level 1 is routed per draft, so being configured at level 1 is not enough - the
		// user must be the approver this draft was sent to, or an oversight approver.
		// Case-insensitive, like every other user comparison in this flow - a case
		// mismatch must not be what decides whether Admin can see a pending approval.
		boolean isLevel1Oversight = false;
		if (lOversightApprovers != null && userId != null) {
			for (String approver : lOversightApprovers) {
				if (userId.equalsIgnoreCase(approver)) {
					isLevel1Oversight = true;
					break;
				}
			}
		}
		boolean isLevel2Approver = approverLevels != null && approverLevels.contains(2);

		for (CashBankPaymentBean objDraft : lDrafts) {
			boolean isRejected = "REJECTED".equalsIgnoreCase(objDraft.getApprovalStatus());
			int level = objDraft.getApprovalLevel();

			if (isRejected) {
				objDraft.setApprovalStage("Rejected");
			} else if (level == 0) {
				objDraft.setApprovalStage("Awaiting Approval 1");
			} else {
				objDraft.setApprovalStage("Awaiting Approval 2");
			}

			boolean isRoutedToMe = userId != null && userId.equalsIgnoreCase(objDraft.getLevel1Approver());
			boolean isMaker      = userId != null && userId.equalsIgnoreCase(objDraft.getCreatedBy());

			objDraft.setCanApproveLevel1((isRoutedToMe || isLevel1Oversight) && !isRejected && level == 0);
			objDraft.setCanApproveLevel2(isLevel2Approver && !isRejected && level == 1);

			// Editing and deleting belong to the maker alone. An approver sees the draft to
			// review it, not to alter it - and once level 1 has signed even the maker is
			// locked out, so a voucher cannot change after someone has approved it.
			objDraft.setCanEdit(isMaker && level == 0);
		}
	}

	/** Backs the approval popup, which renders the standard View screen for a draft. */
	@RequestMapping("/viewDraftVoucher")
	public @ResponseBody CashBankPaymentBean viewDraftVoucher(@RequestParam("draftNo") String draftNo) {
		CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
		try {
			objCashBankPaymentBean = objCashBankPaymentService.getDraftVoucherForView(draftNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objCashBankPaymentBean;
	}

	/* =====================================================================================
	 * Approval notifications
	 *
	 * Backs the header bell and the Notifications screen. Everything is scoped to the
	 * logged-in user from the security context - a user can only ever read or mark their
	 * own notifications.
	 * ===================================================================================== */

	/** Unread count for the header bell badge. Polled, so kept to a single count query. */
	@RequestMapping("/notificationCount")
	public @ResponseBody CashBankPaymentResultBean getNotificationCount() {
		CashBankPaymentResultBean objResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objResultBean.setUnreadCount(objCashBankPaymentService.getNotificationCount(userDetails.getUserId(), true));
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			// The bell is decoration; never let it break the page it sits on.
			objResultBean.setUnreadCount(0);
			objResultBean.setSuccess(false);
		}
		return objResultBean;
	}

	@RequestMapping("/notificationList")
	public @ResponseBody CashBankPaymentResultBean getNotificationList(
			@RequestParam(value = "limit", required = false, defaultValue = "50") int limit,
			@RequestParam(value = "offset", required = false, defaultValue = "0") int offset) {
		CashBankPaymentResultBean objResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objResultBean.setNotificationList(objCashBankPaymentService.getNotifications(userId, limit, offset));
			objResultBean.setTotalCount(objCashBankPaymentService.getNotificationCount(userId, false));
			objResultBean.setUnreadCount(objCashBankPaymentService.getNotificationCount(userId, true));
			// Drives the Stage dropdown: the screen offers only the stages this user can
			// actually hold, so a level 2 approver is not given "Awaiting Approval 1" as a
			// choice that can only ever come back empty.
			objResultBean.setApproverLevels(objCashBankPaymentService.getApproverLevelsAnyType(userId));
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			objResultBean.setNotificationList(new ArrayList<CashBankPaymentNotificationBean>());
			objResultBean.setSuccess(false);
		}
		return objResultBean;
	}

	/**
	 * Marks one row on the notifications screen read.
	 *
	 * A row there covers every event raised for one draft, so when the caller names a
	 * draft the whole group is marked - marking the single id the row carries would leave
	 * it bold on the next reload. notificationId remains the fallback for the rows that
	 * have no draft behind them.
	 */
	@RequestMapping("/markNotificationRead")
	public @ResponseBody CashBankPaymentResultBean markNotificationRead(@RequestParam("notificationId") int notificationId,
			@RequestParam(value = "draftNo", required = false) String draftNo) {
		CashBankPaymentResultBean objResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (StringUtils.isNotBlank(draftNo)) {
				objCashBankPaymentService.markNotificationsReadForDraft(draftNo, userDetails.getUserId());
			} else {
				objCashBankPaymentService.markNotificationRead(notificationId, userDetails.getUserId());
			}
			objResultBean.setUnreadCount(objCashBankPaymentService.getNotificationCount(userDetails.getUserId(), true));
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			objResultBean.setSuccess(false);
		}
		return objResultBean;
	}

	@RequestMapping("/markAllNotificationsRead")
	public @ResponseBody CashBankPaymentResultBean markAllNotificationsRead() {
		CashBankPaymentResultBean objResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objResultBean.setSuccess(objCashBankPaymentService.markAllNotificationsRead(userDetails.getUserId()));
			objResultBean.setUnreadCount(0);
		} catch (Exception e) {
			objResultBean.setSuccess(false);
		}
		return objResultBean;
	}

	/**
	 * Deletes an un-approved draft along with its details, allocations and files.
	 * Refused once level 1 has signed - the approver must reject it instead.
	 */
	@RequestMapping("/deleteDraft")
	public @ResponseBody CashBankPaymentResultBean deleteDraft(@RequestParam("draftNo") String draftNo) {
		CashBankPaymentResultBean objResultBean = new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objResultBean = objCashBankPaymentService.deleteDraft(draftNo, userDetails.getUserId());
		} catch (CustomException e) {
			objResultBean.setSuccess(false);
			objResultBean.setMessage(e.getMessage());
		} catch (Exception e) {
			objResultBean.setSuccess(false);
			objResultBean.setMessage("Unable to delete the draft. Please try again.");
		}
		return objResultBean;
	}

	/**
	 * Options for the Approval Type dropdown on the Cash / Bank Payment header - who the
	 * draft's level 1 approval is routed to. Driven by view_cbp_level1_approver, so the
	 * list changes with the view and needs no code change.
	 */
	@RequestMapping("/getLevel1ApproverList")
	public @ResponseBody CashBankPaymentResultBean getLevel1ApproverList() {
		CashBankPaymentResultBean objResultBean = new CashBankPaymentResultBean();
		try {
			objResultBean.setlPaymentList(objCashBankPaymentService.getLevel1ApproverOptions());
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			objResultBean.setlPaymentList(new ArrayList<SelectivityBean>());
			objResultBean.setSuccess(false);
		}
		return objResultBean;
	}
}
