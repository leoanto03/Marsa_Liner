package com.feedertech.finance.transaction.remittancePaid;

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
@RequestMapping(value = "app/remittancePaid")
public class RemittancePaidController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(RemittancePaidController.class);

	@Autowired
	private RemittancePaidService cashBankReceiptService;

	@RequestMapping("/getCompanyListWithUser")
	public @ResponseBody RemittancePaidResultBean getCompanyListWithUser() throws CustomException {
		RemittancePaidResultBean lCompanyWithUserList = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean  getPonumber(@RequestParam("paymentCode") String pocode)  throws CustomException {
		
		RemittancePaidResultBean  bean = new RemittancePaidResultBean() ;
		try {
			bean.setlBean( cashBankReceiptService.getVoucherno(pocode));
			
		} catch (Exception e) {
		
			throw new CustomException();
		}
		return bean;

	}
	
	
	@RequestMapping(value = "/getVoucher" , method = RequestMethod.GET)
	public @ResponseBody RemittancePaidResultBean  getVoucher(@RequestParam("paymentCodeno") String pocode)  throws CustomException {
		
		RemittancePaidResultBean  bean = new RemittancePaidResultBean() ;
		try {
			bean.setlBean( cashBankReceiptService.getVouchernono(pocode));
			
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
	public @ResponseBody RemittancePaidResultBean getBankDrpDwn() throws CustomException {
		RemittancePaidResultBean lgetBankList = new RemittancePaidResultBean();
		try {
			lgetBankList = cashBankReceiptService.getBankDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lgetBankList;
	}
	
	@RequestMapping(value = "/getCashDrpDwnwithcomp")
	public @ResponseBody RemittancePaidResultBean getCashDrpDwnwithcomp(@RequestParam("companyCode") String scompanyCode) throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean getBankDrpDwnwithcomp(@RequestParam("companyCode") String scompanyCode) throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean getCashDrpDwn() throws CustomException {
		RemittancePaidResultBean lgetCashList = new RemittancePaidResultBean();
		try {
			lgetCashList = cashBankReceiptService.getCashDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lgetCashList;
	}

	@RequestMapping("/getCurrencyAndExchangeRate")
	public @ResponseBody RemittancePaidResultBean getCurrencyAndExchangeRate(@RequestBody String accountNo) throws CustomException {
		RemittancePaidResultBean lgetCurrList = new RemittancePaidResultBean();
		try {
			lgetCurrList = cashBankReceiptService.getCurrencyAndExchangeRate(accountNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lgetCurrList;
	}

	@RequestMapping("/cbrList")
	public @ResponseBody RemittancePaidResultBean getCashBankReceiptHdrList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean getCashBankReceiptAllList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean getCashBankReceiptSearchList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,@RequestParam("voucherNo") String voucherNo) throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListAllBean(cashBankReceiptService.getCashBankReceiptSearchList(limit, offset, formCode, userId,voucherNo));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}

	           
	@RequestMapping("/cbrListdraft")
	public @ResponseBody RemittancePaidResultBean getCashBankReceiptHdrListdraft(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean getCashBankReceiptAgencyList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean saveCBRHeader(@RequestBody RemittancePaidListBean objCashBankReceiptListBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		RemittancePaidResultBean objResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean saveCBRHeaderDraft(@RequestBody RemittancePaidListBean objCashBankReceiptListBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		RemittancePaidResultBean objResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean saveAgencyReceiptData(@RequestBody RemittancePaidListBean objCashBankReceiptListBean)
			throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		RemittancePaidResultBean objResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody boolean updateCashBankReceiptData(@RequestBody RemittancePaidListBean objCashBankReceiptListBean) throws Exception {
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
	public @ResponseBody RemittancePaidListBean getReceiptVoucherDetailforEdit(@RequestParam("voucherNo") String voucherNo) throws CustomException {
		RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getReceiptVoucherDetailforEdit(voucherNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptListBean;
	}
	
	@RequestMapping(value = "/getReceiptHdrforEdit")
	public @ResponseBody RemittancePaidListBean getReceiptHdrforEdit(@RequestParam("voucherNo") String voucherNo) throws CustomException {
		RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();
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
	public @ResponseBody RemittancePaidResultBean getIAReceiptList(@RequestParam("customerCode") String sCustomerCode) throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<RPInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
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
	public @ResponseBody RemittancePaidResultBean getIAReceiptListWithCompany(@RequestParam("customerCode") String sCustomerCode,@RequestParam("companyCode") String scompanyCode) throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<RPInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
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
	public @ResponseBody RemittancePaidResultBean getIAReceiptListWithMultiCompany(@RequestParam("customerCode") String sCustomerCode,@RequestParam("companyCode") String scompanyCode,@RequestParam("invcompanyCode") String sInvCompanyCode) throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<RPInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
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
	public @ResponseBody RemittancePaidResultBean getPIAReceiptListWithMultiCompany(@RequestParam("customerCode") String sCustomerCode,@RequestParam("companyCode") String scompanyCode,@RequestParam("invcompanyCode") String sInvCompanyCode) throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<RPInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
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
	public @ResponseBody RPInvoiceAllocationBean getAdvanceAmount(@RequestParam("receiptCode") String sReceiptCode,@RequestParam("customerCode") String scustomerCode,@RequestParam("companyCode") String sCompanyCode) throws CustomException {
		RPInvoiceAllocationBean objCbInvoiceAllocationBean = new RPInvoiceAllocationBean();
		try {
			objCbInvoiceAllocationBean = cashBankReceiptService.getAdvanceAmount(sReceiptCode,scustomerCode,sCompanyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCbInvoiceAllocationBean;
	}
	
	@RequestMapping(value = "/getAdvanceAmountProforma")
	public @ResponseBody RPInvoiceAllocationBean getAdvanceAmountProforma(@RequestParam("receiptCode") String sReceiptCode,@RequestParam("customerCode") String scustomerCode,@RequestParam("companyCode") String sCompanyCode) throws CustomException {
		RPInvoiceAllocationBean objCbInvoiceAllocationBean = new RPInvoiceAllocationBean();
		try {
			objCbInvoiceAllocationBean = cashBankReceiptService.getAdvanceAmountProforma(sReceiptCode,scustomerCode,sCompanyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCbInvoiceAllocationBean;
	}
	
	@RequestMapping("/allocateInvoice")
	public @ResponseBody boolean allocateInvoice(@RequestBody RemittancePaidResultBean objCashBankReceiptResultBean) throws Exception {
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
	public @ResponseBody boolean allocateProformaInvoice(@RequestBody RemittancePaidResultBean objCashBankReceiptResultBean) throws Exception {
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
	public @ResponseBody boolean setOff(@RequestBody RemittancePaidResultBean objCashBankReceiptResultBean) throws Exception {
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
	public @ResponseBody RemittancePaidResultBean reverseReceipt(@RequestBody RemittancePaidListBean voucherBean) throws Exception {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidListBean getReceiptVoucherDetailforView(@RequestParam("voucherNo") String voucherNo) throws CustomException {
		RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getReceiptVoucherforView(voucherNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptListBean;
	}

	@RequestMapping(value = "/getAgencyReceiptVoucherDetailforView")
	public @ResponseBody RemittancePaidListBean getAgencyReceiptVoucherDetailforView(@RequestParam("voucherNo") String voucherNo)
			throws CustomException {
		RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();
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
		obj = new ModelAndView("finance/transaction/print/remittancePaidPrint");

		RemittancePaidListBean objCashBankReceiptBean = new RemittancePaidListBean();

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

		RemittancePaidListBean objCashBankReceiptBean = new RemittancePaidListBean();

		objCashBankReceiptBean = cashBankReceiptService.getAgencyReceiptVoucherforPrint(voucherNo,voucherNo1,voucherNo2,voucherNo3);

		obj.addObject("receiptVoucherList", objCashBankReceiptBean);

		obj.addObject("userName", objCashBankReceiptBean.getCreatedBy());

		return obj;
	}

	@RequestMapping("/getContraEntryList")
	public @ResponseBody RemittancePaidResultBean getContraEntryList() throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean getsetOffList() throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean pendingInvoiceUpload(@RequestParam MultipartFile file, @RequestParam("customerCode") String customerCode) throws CustomException {
		RemittancePaidResultBean objResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean getSetOffView(@RequestParam("setOff") String setOff) throws CustomException {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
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
	public @ResponseBody RemittancePaidResultBean getVoucherCode(@RequestParam String jvcode) throws CustomException {
		
		RemittancePaidResultBean ResultBean = new RemittancePaidResultBean();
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
		public @ResponseBody RemittancePaidResultBean exportExcel(@RequestBody RemittancePaidResultBean objWholeData, HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
			RemittancePaidResultBean reportBuilderResultBean = new RemittancePaidResultBean();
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
			public @ResponseBody RemittancePaidResultBean generateExcelContra(@RequestBody RemittancePaidResultBean objWholeData, HttpServletRequest request,
					HttpServletResponse response) throws CustomException {
				RemittancePaidResultBean reportBuilderResultBean = new RemittancePaidResultBean();
				try {
					cashBankReceiptService.generateExcelContra(objWholeData, ConfigurationProps.exportFilesPath, null);
					reportBuilderResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
				return reportBuilderResultBean;
			}
	
		
		
		@RequestMapping(value = "/exportToExcel", method = RequestMethod.POST)
		public @ResponseBody RemittancePaidResultBean exportTBExcel(@RequestBody String voucherNo, HttpServletRequest request,
				HttpServletResponse response) {
			RemittancePaidResultBean reportBuilderResultBean = new RemittancePaidResultBean();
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
		public @ResponseBody RemittancePaidResultBean setOffSupplierPayerInvoicesNew(@RequestBody SetOffBean objSetOffBean) throws Exception {
			boolean isAdded = false;
			RemittancePaidResultBean objResultBean = new RemittancePaidResultBean();

			try {
				
				objResultBean = cashBankReceiptService.setOffSupplierPayerInvoicesNew(objSetOffBean);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();

			}
			return objResultBean;
		}
	
		@RequestMapping("/checkReverseExistOrNot")
		public @ResponseBody RemittancePaidResultBean checkReverseExistOrNot(@RequestParam("cbVoucherNo") String voucherNo) {
			RemittancePaidResultBean objCashBankPaymentResultBean = new RemittancePaidResultBean();
			try {
				objCashBankPaymentResultBean=cashBankReceiptService.checkReverseExistOrNot(voucherNo);

			} catch (Exception e) {
				objCashBankPaymentResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
			}
			return objCashBankPaymentResultBean;
		}
		
		
		@RequestMapping("/reversePayment")
		public @ResponseBody RemittancePaidResultBean reversePayment(@RequestBody RemittancePaidListBean voucherBean) {
			RemittancePaidResultBean objCashBankPaymentResultBean = new RemittancePaidResultBean();
			try {
				objCashBankPaymentResultBean.setMessage(cashBankReceiptService.reversePayment(voucherBean));
				objCashBankPaymentResultBean.setSuccess(true);

			} catch (Exception e) {
				objCashBankPaymentResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
			}
			return objCashBankPaymentResultBean;
		}
		
}