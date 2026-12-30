package com.feedertech.finance.transaction.remittanceRcpt;

import java.util.ArrayList;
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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.controlscreen.payersuppliermapping.PayerSupplierMappingBean;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/remittanceRcpt")
public class RemittanceRcptController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(RemittanceRcptController.class);

	@Autowired
	private RemittanceRcptService cashBankReceiptService;

	@RequestMapping("/getCompanyListWithUser")
	public @ResponseBody RemittanceRcptResultBean getCompanyListWithUser() throws CustomException {
		RemittanceRcptResultBean lCompanyWithUserList = new RemittanceRcptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		try {
			lCompanyWithUserList = cashBankReceiptService.getCompanyListWithUser(userId, companyCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lCompanyWithUserList;
	}
	
	
	@RequestMapping(value = "/getVoucherno" , method = RequestMethod.GET)
	public @ResponseBody RemittanceRcptResultBean  getVoucherno(@RequestParam("receipt") String vouchercode)  throws CustomException {
		
		RemittanceRcptResultBean  bean = new RemittanceRcptResultBean() ;
		try {
			bean.setlBean( cashBankReceiptService.getVoucherno(vouchercode));
			
		} catch (Exception e) {
			
			throw new CustomException();
		}
		return bean;

	}
	
	
	@RequestMapping(value = "/getVoucno" , method = RequestMethod.GET)
	public @ResponseBody RemittanceRcptResultBean  getVoucno(@RequestParam("receiptno") String vouchercode)  throws CustomException {
		
		RemittanceRcptResultBean  bean = new RemittanceRcptResultBean() ;
		try {
			bean.setlBean( cashBankReceiptService.getVoucno(vouchercode));
			
		} catch (Exception e) {
			
			throw new CustomException();
		}
		return bean;

	}
	@RequestMapping("/getloggedcompany")
	public @ResponseBody boolean getloggedcompany(@RequestParam("closingDate") String closingDate) throws CustomException {
		boolean checkDate;
		
		try {
			checkDate = cashBankReceiptService.getloggedcompany(closingDate);
			} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return checkDate;
	}
	
	@RequestMapping("/getBankDrpDwn")
	public @ResponseBody RemittanceRcptResultBean getBankDrpDwn() throws CustomException {
		RemittanceRcptResultBean lgetBankList = new RemittanceRcptResultBean();
		try {
			lgetBankList = cashBankReceiptService.getBankDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lgetBankList;
	}
	
	@RequestMapping(value = "/getCashDrpDwnwithcomp")
	public @ResponseBody RemittanceRcptResultBean getCashDrpDwnwithcomp(@RequestParam("companyCode") String scompanyCode) throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		List<SelectivityBean> cashlist = new ArrayList<>();
		try {
			cashlist = cashBankReceiptService.getCashDrpDwnwithcomp(scompanyCode);
             objCashBankReceiptResultBean.setCashlist(cashlist);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptResultBean;
	}

	@RequestMapping(value = "/getBankDrpDwnwithcomp")
	public @ResponseBody RemittanceRcptResultBean getBankDrpDwnwithcomp(@RequestParam("companyCode") String scompanyCode) throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		List<SelectivityBean> banklist = new ArrayList<>();
		try {
			banklist = cashBankReceiptService.getBankDrpDwnwithcomp(scompanyCode);
             objCashBankReceiptResultBean.setBanklist(banklist);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptResultBean;
	}
	@RequestMapping("/getCashDrpDwn")
	public @ResponseBody RemittanceRcptResultBean getCashDrpDwn() throws CustomException {
		RemittanceRcptResultBean lgetCashList = new RemittanceRcptResultBean();
		try {
			lgetCashList = cashBankReceiptService.getCashDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lgetCashList;
	}

	@RequestMapping("/getCurrencyAndExchangeRate")
	public @ResponseBody RemittanceRcptResultBean getCurrencyAndExchangeRate(@RequestBody String accountNo) throws CustomException {
		RemittanceRcptResultBean lgetCurrList = new RemittanceRcptResultBean();
		try {
			lgetCurrList = cashBankReceiptService.getCurrencyAndExchangeRate(accountNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lgetCurrList;
	}

	@RequestMapping("/cbrList")
	public @ResponseBody RemittanceRcptResultBean getCashBankReceiptHdrList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListBean(cashBankReceiptService.getCashBankReceiptHdrList(limit, offset, formCode, userId));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping("/cbrAllList")
	public @ResponseBody RemittanceRcptResultBean getCashBankReceiptAllList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListAllBean(cashBankReceiptService.getCashBankReceiptAllList(limit, offset, formCode, userId));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}
	
	
	@RequestMapping("/search")
	public @ResponseBody RemittanceRcptResultBean getCashBankReceiptSerachList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,@RequestParam("vouchercode") String voucherNo) throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListBean(cashBankReceiptService.getCashBankReceiptSerachList(limit, offset, formCode, userId,voucherNo));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}
	           
	@RequestMapping("/cbrListdraft")
	public @ResponseBody RemittanceRcptResultBean getCashBankReceiptHdrListdraft(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListBean(cashBankReceiptService.getCashBankReceiptHdrListdraft(limit, offset, formCode, userId));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}
	@RequestMapping("/cbrAgencyList")
	public @ResponseBody RemittanceRcptResultBean getCashBankReceiptAgencyList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListBean(cashBankReceiptService.getCashBankReceiptAgencyList(limit, offset, formCode, userId));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody RemittanceRcptResultBean saveCBRHeader(@RequestBody RemittanceRcptListBean objCashBankReceiptListBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		RemittanceRcptResultBean objResultBean = new RemittanceRcptResultBean();
		boolean isAdded = false;
		try {
			objResultBean = cashBankReceiptService.addCashBankReceiptHdr(objCashBankReceiptListBean, userId, companyCode);
			System.out.println("VoucherNo:::::::::::::::" + objResultBean.getsReceiptCode());

	} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objResultBean;
	}
	
	@RequestMapping("/saveDraft")
	public @ResponseBody RemittanceRcptResultBean saveCBRHeaderDraft(@RequestBody RemittanceRcptListBean objCashBankReceiptListBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		RemittanceRcptResultBean objResultBean = new RemittanceRcptResultBean();
		boolean isAdded = false;
		try {
			objResultBean = cashBankReceiptService.addCashBankReceiptHdrDraft(objCashBankReceiptListBean, userId, companyCode);
			System.out.println("VoucherNo:::::::::::::::" + objResultBean.getsReceiptCode());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objResultBean;
	}


	@RequestMapping("/saveAgencyReceiptData")
	public @ResponseBody RemittanceRcptResultBean saveAgencyReceiptData(@RequestBody RemittanceRcptListBean objCashBankReceiptListBean)
			throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		RemittanceRcptResultBean objResultBean = new RemittanceRcptResultBean();
		boolean isAdded = false;
		try {
			objResultBean = cashBankReceiptService.addAgencyReceiptHdr(objCashBankReceiptListBean, userId, companyCode);
			System.out.println("VoucherNo:::::::::::::::" + objResultBean.getsReceiptCode());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objResultBean;
	}

	@RequestMapping("/updateCashBankReceiptData")
	public @ResponseBody boolean updateCashBankReceiptData(@RequestBody RemittanceRcptListBean objCashBankReceiptListBean) throws Exception {
		boolean isUpdated = false;
		try {
			isUpdated = cashBankReceiptService.updateCashBankReceiptData(objCashBankReceiptListBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isUpdated;
	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteCBRcptData(@RequestParam("cbRcptVoucherNo") String voucherNo) throws CustomException {

		boolean isSuccess = false;
		try {
			isSuccess = cashBankReceiptService.deleteCBReceiptData(voucherNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping(value = "/getReceiptVoucherDetailforEdit")
	public @ResponseBody RemittanceRcptListBean getReceiptVoucherDetailforEdit(@RequestParam("voucherNo") String voucherNo) throws CustomException {
		RemittanceRcptListBean objCashBankReceiptListBean = new RemittanceRcptListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getReceiptVoucherDetailforEdit(voucherNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptListBean;
	}
	
	@RequestMapping(value = "/getReceiptHdrforEdit")
	public @ResponseBody RemittanceRcptListBean getReceiptHdrforEdit(@RequestParam("voucherNo") String voucherNo) throws CustomException {
		RemittanceRcptListBean objCashBankReceiptListBean = new RemittanceRcptListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getReceiptHdrforEdit(voucherNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptListBean;
	}

	@RequestMapping(value = "/getIACustomerList")
	public @ResponseBody List<SelectivityBean> getIACustomerList() throws CustomException {
		List<SelectivityBean> lCustomerList = new ArrayList<>();
		try {
			lCustomerList = cashBankReceiptService.getIACustomerList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCustomerList;
	}

	@RequestMapping(value = "/getAgentHdrList")
	public @ResponseBody List<SelectivityBean> getAgentHdrList() throws CustomException {
		List<SelectivityBean> lAgentHdrList = new ArrayList<>();
		try {
			lAgentHdrList = cashBankReceiptService.getAgentHdrList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAgentHdrList;
	}
	
	@RequestMapping(value = "/getIAReceiptList")
	public @ResponseBody RemittanceRcptResultBean getIAReceiptList(@RequestParam("customerCode") String sCustomerCode) throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<RRInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
		try {
			lAdvanceReceiptList = cashBankReceiptService.getIAReceiptList(sCustomerCode);
			lPendingInvoice = cashBankReceiptService.getPendingInvoices(sCustomerCode);

			objCashBankReceiptResultBean.setlReceiptList(lAdvanceReceiptList);
			objCashBankReceiptResultBean.setlPendingInvoice(lPendingInvoice);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptResultBean;
	}

	@RequestMapping(value = "/getIAReceiptListWithCompany")
	public @ResponseBody RemittanceRcptResultBean getIAReceiptListWithCompany(@RequestParam("customerCode") String sCustomerCode,@RequestParam("companyCode") String scompanyCode) throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<RRInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
		try {
			lAdvanceReceiptList = cashBankReceiptService.getIAReceiptListWithCompany(sCustomerCode,scompanyCode);
			lPendingInvoice = cashBankReceiptService.getPendingInvoicesWithCompany(sCustomerCode,scompanyCode);

			objCashBankReceiptResultBean.setlReceiptList(lAdvanceReceiptList);
			objCashBankReceiptResultBean.setlPendingInvoice(lPendingInvoice);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping(value = "/getIAReceiptListWithMultiCompany")
	public @ResponseBody RemittanceRcptResultBean getIAReceiptListWithMultiCompany(@RequestParam("customerCode") String sCustomerCode,@RequestParam("companyCode") String scompanyCode,@RequestParam("invcompanyCode") String sInvCompanyCode) throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<RRInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
		try {
			lAdvanceReceiptList = cashBankReceiptService.getIAReceiptListWithCompany(sCustomerCode,scompanyCode);
			lPendingInvoice = cashBankReceiptService.getPendingInvoicesWithCompany(sCustomerCode,sInvCompanyCode);

			objCashBankReceiptResultBean.setlReceiptList(lAdvanceReceiptList);
			objCashBankReceiptResultBean.setlPendingInvoice(lPendingInvoice);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping(value = "/getPIAReceiptListWithMultiCompany")
	public @ResponseBody RemittanceRcptResultBean getPIAReceiptListWithMultiCompany(@RequestParam("customerCode") String sCustomerCode,@RequestParam("companyCode") String scompanyCode,@RequestParam("invcompanyCode") String sInvCompanyCode) throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<RRInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
		try {
			lAdvanceReceiptList = cashBankReceiptService.getPIAReceiptListWithCompany(sCustomerCode,scompanyCode);
			lPendingInvoice = cashBankReceiptService.getPendingProformaInvoicesWithCompany(sCustomerCode,sInvCompanyCode);

			objCashBankReceiptResultBean.setlReceiptList(lAdvanceReceiptList);
			objCashBankReceiptResultBean.setlPendingInvoice(lPendingInvoice);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptResultBean;
	}	
	
	@RequestMapping(value = "/getAdvanceAmount")
	public @ResponseBody RRInvoiceAllocationBean getAdvanceAmount(@RequestParam("receiptCode") String sReceiptCode,@RequestParam("customerCode") String scustomerCode,@RequestParam("companyCode") String sCompanyCode) throws CustomException {
		RRInvoiceAllocationBean objCbInvoiceAllocationBean = new RRInvoiceAllocationBean();
		try {
			objCbInvoiceAllocationBean = cashBankReceiptService.getAdvanceAmount(sReceiptCode,scustomerCode,sCompanyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCbInvoiceAllocationBean;
	}
	
	@RequestMapping(value = "/getAdvanceAmountProforma")
	public @ResponseBody RRInvoiceAllocationBean getAdvanceAmountProforma(@RequestParam("receiptCode") String sReceiptCode,@RequestParam("customerCode") String scustomerCode,@RequestParam("companyCode") String sCompanyCode) throws CustomException {
		RRInvoiceAllocationBean objCbInvoiceAllocationBean = new RRInvoiceAllocationBean();
		try {
			objCbInvoiceAllocationBean = cashBankReceiptService.getAdvanceAmountProforma(sReceiptCode,scustomerCode,sCompanyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCbInvoiceAllocationBean;
	}
	
	@RequestMapping("/allocateInvoice")
	public @ResponseBody boolean allocateInvoice(@RequestBody RemittanceRcptResultBean objCashBankReceiptResultBean) throws Exception {
		boolean isAdded = false;
		try {
			
			System.out.println(objCashBankReceiptResultBean);
			isAdded = cashBankReceiptService.allocateInvoice(objCashBankReceiptResultBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isAdded;
	}
	
	
	@RequestMapping("/allocateProformaInvoice")
	public @ResponseBody boolean allocateProformaInvoice(@RequestBody RemittanceRcptResultBean objCashBankReceiptResultBean) throws Exception {
		boolean isAdded = false;
		try {
			
			System.out.println(objCashBankReceiptResultBean);
			isAdded = cashBankReceiptService.allocateProformaInvoice(objCashBankReceiptResultBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isAdded;
	}
	

	@RequestMapping("/setOff")
	public @ResponseBody boolean setOff(@RequestBody RemittanceRcptResultBean objCashBankReceiptResultBean) throws Exception {
		boolean isAdded = false;
		try {
			isAdded = cashBankReceiptService.setOff(objCashBankReceiptResultBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isAdded;
	}

	@RequestMapping("/setOffSupplierPayerInvoices")
	public @ResponseBody boolean setOffSupplierPayerInvoices(@RequestBody SetOffBean objSetOffBean) throws Exception {
		boolean isAdded = false;
		try {
			isAdded = cashBankReceiptService.setOffSupplierPayerInvoices(objSetOffBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isAdded;
	}
	
	@RequestMapping("/reverseReceipt")
	public @ResponseBody RemittanceRcptResultBean reverseReceipt(@RequestBody RemittanceRcptListBean voucherBean) throws Exception {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		boolean isSuccess = false;
		String sErrorMessage = "";
		try {
			sErrorMessage = cashBankReceiptService.reverseReceipt(voucherBean);
			isSuccess = true;
			objCashBankReceiptResultBean.setsErrorMessage(sErrorMessage);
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

	@RequestMapping(value = "/getReceiptVoucherDetailforView")
	public @ResponseBody RemittanceRcptListBean getReceiptVoucherDetailforView(@RequestParam("voucherNo") String voucherNo) throws CustomException {
		RemittanceRcptListBean objCashBankReceiptListBean = new RemittanceRcptListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getReceiptVoucherforView(voucherNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptListBean;
	}

	@RequestMapping(value = "/getAgencyReceiptVoucherDetailforView")
	public @ResponseBody RemittanceRcptListBean getAgencyReceiptVoucherDetailforView(@RequestParam("voucherNo") String voucherNo)
			throws CustomException {
		RemittanceRcptListBean objCashBankReceiptListBean = new RemittanceRcptListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getAgencyReceiptVoucherDetailforView(voucherNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptListBean;
	}

	@RequestMapping("/print")
	public ModelAndView printPaymentVoucher(@RequestParam("voucherNo") String voucherNo,@RequestParam("voucherNo") String voucherNo1,@RequestParam("voucherNo") String voucherNo2,@RequestParam("voucherNo") String voucherNo3) throws Exception {
		System.out.println("*******************************");
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
//		obj = new ModelAndView("finance/transaction/print/printCBReceiptVoucher");
		obj = new ModelAndView("finance/transaction/print/remittanceRcptPrint");

		RemittanceRcptListBean objCashBankReceiptBean = new RemittanceRcptListBean();

		objCashBankReceiptBean = cashBankReceiptService.getReceiptVoucherforPrint(voucherNo,voucherNo1,voucherNo2,voucherNo3);

		obj.addObject("receiptVoucherList", objCashBankReceiptBean);

		obj.addObject("userName", objCashBankReceiptBean.getCreatedBy());

		return obj;
	}

	@RequestMapping("/printAgentReceipt")
	public ModelAndView printAgentReceipt(@RequestParam("voucherNo") String voucherNo,@RequestParam("voucherNo") String voucherNo1,@RequestParam("voucherNo") String voucherNo2,@RequestParam("voucherNo") String voucherNo3) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("finance/transaction/print/printCBReceiptAgentVoucher");

		RemittanceRcptListBean objCashBankReceiptBean = new RemittanceRcptListBean();

		objCashBankReceiptBean = cashBankReceiptService.getAgencyReceiptVoucherforPrint(voucherNo,voucherNo1,voucherNo2,voucherNo3);

		obj.addObject("receiptVoucherList", objCashBankReceiptBean);

		obj.addObject("userName", objCashBankReceiptBean.getCreatedBy());

		return obj;
	}

	@RequestMapping("/getContraEntryList")
	public @ResponseBody RemittanceRcptResultBean getContraEntryList() throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean.setlContraList(cashBankReceiptService.getContraEntryList());
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}

	@RequestMapping("/getsetOffList")
	public @ResponseBody RemittanceRcptResultBean getsetOffList() throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean.setlSetOffList(cashBankReceiptService.getsetOffList());
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping("/pendingInvoiceUpload")
	public @ResponseBody RemittanceRcptResultBean pendingInvoiceUpload(@RequestParam MultipartFile file, @RequestParam("customerCode") String customerCode) throws CustomException {
		RemittanceRcptResultBean objResultBean = new RemittanceRcptResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					objResultBean = cashBankReceiptService.pendingInvoiceUpload(file,customerCode);
					String sMessage =  objResultBean.getMessage();
					if(sMessage=="" || sMessage.isEmpty()){
						objResultBean.setSuccess(true);
						objResultBean.setMessage("Uploaded Sucessfully");
					}else{
						objResultBean.setMessage(sMessage);
					}
					
				} else {
					objResultBean.setSuccess(false);
					System.out.println("Not a valid file format");
				}

			} else {
				objResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@RequestMapping(value = "/getMappedPayerList")
	public @ResponseBody List<PayerSupplierMappingBean> getMappedPayerList() throws CustomException {
		List<PayerSupplierMappingBean> lPayerList = new ArrayList<>();
		try {
			lPayerList = cashBankReceiptService.getMappedPayerList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPayerList;
	}
	
	@RequestMapping(value = "/getMappedSupplierList")
	public @ResponseBody List<PayerSupplierMappingBean> getMappedSupplierList(@RequestParam("customerCode") String sPayerCode) throws CustomException {
		List<PayerSupplierMappingBean> lSupplierList = new ArrayList<>();
		try {
			lSupplierList = cashBankReceiptService.getMappedSupplierList(sPayerCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSupplierList;
	}
	
	@RequestMapping(value = "/getContraView")
	public @ResponseBody List<ContraEntryBean> getContraView(@RequestParam("contraNo") String contraNo) throws CustomException {
		List<ContraEntryBean> lContraDetail = new ArrayList<>();
		try {
			lContraDetail = cashBankReceiptService.getContraView(contraNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lContraDetail;
	}
	
	@RequestMapping(value = "/getSetOffView")
	public @ResponseBody RemittanceRcptResultBean getSetOffView(@RequestParam("setOff") String setOff) throws CustomException {
		RemittanceRcptResultBean objCashBankReceiptResultBean = new RemittanceRcptResultBean();
		try {
			objCashBankReceiptResultBean = cashBankReceiptService.getSetOffView(setOff);
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			objCashBankReceiptResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}
	
	
	@RequestMapping("/checkOwnerUser")
	public @ResponseBody boolean checkOwnerUser() throws CustomException {
		boolean checkOwner = false;
		try {
			checkOwner = cashBankReceiptService.checkOwnerUser();
			} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return checkOwner;
	}
	@RequestMapping(value = "/getVoucherCode", method = RequestMethod.GET)
	public @ResponseBody RemittanceRcptResultBean getVoucherCode(@RequestParam String jvcode) throws CustomException {
		
		RemittanceRcptResultBean ResultBean = new RemittanceRcptResultBean();
		try {
			ResultBean.setLcbrBean(cashBankReceiptService.getVoucherCode(jvcode));
			ResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return ResultBean;

	}
	
	// excel
		@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
		public @ResponseBody RemittanceRcptResultBean exportExcel(@RequestBody RemittanceRcptResultBean objWholeData, HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
			RemittanceRcptResultBean reportBuilderResultBean = new RemittanceRcptResultBean();
			try {
				cashBankReceiptService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
				reportBuilderResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return reportBuilderResultBean;
		}
		
		

		// excel
			@RequestMapping(value = "/generateExcelContra", method = RequestMethod.POST)
			public @ResponseBody RemittanceRcptResultBean generateExcelContra(@RequestBody RemittanceRcptResultBean objWholeData, HttpServletRequest request,
					HttpServletResponse response) throws CustomException {
				RemittanceRcptResultBean reportBuilderResultBean = new RemittanceRcptResultBean();
				try {
					cashBankReceiptService.generateExcelContra(objWholeData, ConfigurationProps.exportFilesPath, null);
					reportBuilderResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
				return reportBuilderResultBean;
			}
	
		
		
		@RequestMapping(value = "/exportToExcel", method = RequestMethod.POST)
		public @ResponseBody RemittanceRcptResultBean exportTBExcel(@RequestBody String voucherNo, HttpServletRequest request,
				HttpServletResponse response) {
			RemittanceRcptResultBean reportBuilderResultBean = new RemittanceRcptResultBean();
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
		
		@RequestMapping("/setOffSupplierPayerInvoicesNew")
		public @ResponseBody RemittanceRcptResultBean setOffSupplierPayerInvoicesNew(@RequestBody SetOffBean objSetOffBean) throws Exception {
			boolean isAdded = false;
			RemittanceRcptResultBean objResultBean = new RemittanceRcptResultBean();

			try {
				
				objResultBean = cashBankReceiptService.setOffSupplierPayerInvoicesNew(objSetOffBean);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();

			}
			return objResultBean;
		}
	

		@RequestMapping("/getAgentSupplierList")
		public @ResponseBody List<SelectivityBean> getonlySupplier() throws CustomException {
			List<SelectivityBean> lSubAccountList = new ArrayList<>();
			try {
				lSubAccountList = cashBankReceiptService.getonlySupplier();
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

			return lSubAccountList;
		}	
}