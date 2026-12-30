package com.feedertech.finance.transaction.cashbankreceipt;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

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
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.controlscreen.payersuppliermapping.PayerSupplierMappingBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.reports.finance.generalLedger.GeneralLedgerBean;

@Controller
@RequestMapping(value = "app/cashbankreceipt")
public class CashBankReceiptController {
	private final static Logger LOGGER = LoggerFactory.getLogger(CashBankReceiptController.class);

	@Autowired
	private CashBankReceiptService cashBankReceiptService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getCompanyListWithUser")
	public @ResponseBody CashBankReceiptResultBean getCompanyListWithUser() throws CustomException {
		CashBankReceiptResultBean lCompanyWithUserList = new CashBankReceiptResultBean();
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
	
	@RequestMapping("/getloggedcompany2")
	public @ResponseBody boolean getloggedcompany2(@RequestParam("closingDate") String closingDate,@RequestParam("voyage") String voyage) throws CustomException {
		boolean checkDate;
		
		try {
			checkDate = cashBankReceiptService.getloggedcompany2(closingDate,voyage);
			} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return checkDate;
	}
	
	@RequestMapping("/getloggedcompany1")
	public @ResponseBody boolean getloggedcompany1(@RequestParam("closingDate") String closingDate,@RequestParam("company") String company) throws CustomException {
		boolean checkDate;
		
		try {
			checkDate = cashBankReceiptService.getloggedcompany1(closingDate,company);
			} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return checkDate;
	}
	
	@RequestMapping("/getBankDrpDwn")
	public @ResponseBody CashBankReceiptResultBean getBankDrpDwn() throws CustomException {
		CashBankReceiptResultBean lgetBankList = new CashBankReceiptResultBean();
		try {
			lgetBankList = cashBankReceiptService.getBankDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lgetBankList;
	}
	
	@RequestMapping(value = "/getCashDrpDwnwithcomp")
	public @ResponseBody CashBankReceiptResultBean getCashDrpDwnwithcomp(@RequestParam("companyCode") String scompanyCode) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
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
	public @ResponseBody CashBankReceiptResultBean getBankDrpDwnwithcomp(@RequestParam("companyCode") String scompanyCode) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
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
	public @ResponseBody CashBankReceiptResultBean getCashDrpDwn() throws CustomException {
		CashBankReceiptResultBean lgetCashList = new CashBankReceiptResultBean();
		try {
			lgetCashList = cashBankReceiptService.getCashDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lgetCashList;
	}

	@RequestMapping("/getCurrencyAndExchangeRate")
	public @ResponseBody CashBankReceiptResultBean getCurrencyAndExchangeRate(@RequestBody String accountNo) throws CustomException {
		CashBankReceiptResultBean lgetCurrList = new CashBankReceiptResultBean();
		try {
			lgetCurrList = cashBankReceiptService.getCurrencyAndExchangeRate(accountNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lgetCurrList;
	}

	@RequestMapping("/cbrList")
	public @ResponseBody CashBankReceiptResultBean getCashBankReceiptHdrList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListBean(cashBankReceiptService.getCashBankReceiptHdrList(limit, offset, formCode, userId, paymentType));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping("/cbrAllList")
	public @ResponseBody CashBankReceiptResultBean getCashBankReceiptAllList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListAllBean(cashBankReceiptService.getCashBankReceiptAllList(limit, offset, formCode, userId, paymentType));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}
	
	
	@RequestMapping("/cbrsearchList")
	public @ResponseBody CashBankReceiptResultBean getCashBankReceiptSearchList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,@RequestParam("receiptCode") String receiptCode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListAllBean(cashBankReceiptService.getCashBankReceiptSearchList(limit, offset, formCode, userId,receiptCode, paymentType));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}
	     
	

	@RequestMapping("/cbrListdraft")
	public @ResponseBody CashBankReceiptResultBean getCashBankReceiptHdrListdraft(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListBean(cashBankReceiptService.getCashBankReceiptHdrListdraft(limit, offset, formCode, userId, paymentType));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}
	@RequestMapping("/cbrAgencyList")
	public @ResponseBody CashBankReceiptResultBean getCashBankReceiptAgencyList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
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
	
	
	@RequestMapping("/overdueList")
	public @ResponseBody CashBankReceiptResultBean getoverdueListList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListBean(cashBankReceiptService.getoverdueListList(limit, offset, formCode, userId));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3684", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping("/searchAgencyList")
	public @ResponseBody CashBankReceiptResultBean getCashBankReceiptSearchAgencyList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,@RequestParam("receiptCode") String invoiceNo) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListBean(cashBankReceiptService.getCashBankReceiptSearchAgencyList(limit, offset, formCode, userId,invoiceNo));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}
	
	
	
	@RequestMapping("/searchODFList")
	public @ResponseBody CashBankReceiptResultBean getSearchODFList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,@RequestParam("receiptCode") String invoiceNo) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean
					.setlCashbankReceiptListBean(cashBankReceiptService.getSearchODFList(limit, offset, formCode, userId,invoiceNo));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3684", "", "SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping("/ViewallAgencyList")
	public @ResponseBody CashBankReceiptResultBean getCashBankReceiptViewallAgencyList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId(); 
			objCashBankReceiptResultBean
					.setlCashbankReceiptListBean(cashBankReceiptService.getCashBankReceiptViewallAgencyList(limit, offset, formCode, userId));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCashBankReceiptResultBean;
	}

	@RequestMapping("/saveCashBankReceiptData")
	public @ResponseBody CashBankReceiptResultBean saveCBRHeader(@RequestBody CashBankReceiptListBean objCashBankReceiptListBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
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
	
//	@RequestMapping("/sendMail")
//	public boolean sendMail(@RequestParam("voucherNo") String voucherNo) throws Exception {
//		boolean isAdded = false;
//		try {
//			isAdded = cashBankReceiptService.sendMail(voucherNo);
//	} catch (Exception e) {
//			//LOGGER.error("Error", e);
//			throw new CustomException();
//
//		}
//		return isAdded;
//	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody CashBankReceiptResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("quotation") String quotation, HttpServletRequest request) throws CustomException {
		CashBankReceiptResultBean objQuotationResultBean= new CashBankReceiptResultBean();
		
		String filepath = "";
		try {
			
			filepath = ConfigurationProps.quotationFilesPath+"/"+quotation;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			objQuotationResultBean= cashBankReceiptService.insertFiles(quotation, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	@RequestMapping("/saveCashBankReceiptDataDraft")
	public @ResponseBody CashBankReceiptResultBean saveCBRHeaderDraft(@RequestBody CashBankReceiptListBean objCashBankReceiptListBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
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
	public @ResponseBody CashBankReceiptResultBean saveAgencyReceiptData(@RequestBody CashBankReceiptListBean objCashBankReceiptListBean)
			throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		boolean isAdded = false;
		try {
			objResultBean = cashBankReceiptService.addAgencyReceiptHdr(objCashBankReceiptListBean, userId, companyCode);
			System.out.println("VoucherNo:::::::::::::::" + objResultBean.getsReceiptCode());

		} catch (Exception e) {
			e.printStackTrace();

		}
		return objResultBean;
	}
	
	@RequestMapping("/saveoverdueData")
	public @ResponseBody CashBankReceiptResultBean saveoverdueData(@RequestBody CashBankReceiptListBean objCashBankReceiptListBean)
			throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		boolean isAdded = false;
		try {
			objResultBean = cashBankReceiptService.addoverdueHdr(objCashBankReceiptListBean, userId, companyCode);
			System.out.println("VoucherNo:::::::::::::::" + objResultBean.getsReceiptCode());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objResultBean;
	}

	@RequestMapping("/updateCashBankReceiptData")
	public @ResponseBody boolean updateCashBankReceiptData(@RequestBody CashBankReceiptListBean objCashBankReceiptListBean) throws Exception {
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
	public @ResponseBody CashBankReceiptListBean getReceiptVoucherDetailforEdit(@RequestParam("voucherNo") String voucherNo) throws CustomException {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getReceiptVoucherDetailforEdit(voucherNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptListBean;
	}
	
	@RequestMapping(value = "/getODFDetailforEdit")
	public @ResponseBody CashBankReceiptListBean getODFDetailforEdit(@RequestParam("voucherNo") String voucherNo) throws CustomException {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getODFDetailforEdit(voucherNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptListBean;
	}
	
	@RequestMapping(value = "/getReceiptHdrforEdit")
	public @ResponseBody CashBankReceiptListBean getReceiptHdrforEdit(@RequestParam("voucherNo") String voucherNo) throws CustomException {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getReceiptHdrforEdit(voucherNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptListBean;
	}
	
	@RequestMapping(value = "/getVatReceipt")
	public @ResponseBody CashBankReceiptListBean getVatReceipt(@RequestParam("voucherNo") String voucherNo) throws CustomException {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getVatReceipt(voucherNo);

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
	public @ResponseBody CashBankReceiptResultBean getIAReceiptList(@RequestParam("customerCode") String sCustomerCode,@RequestParam("companyCode") String scompanyCode) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<CBInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
		try {
			lAdvanceReceiptList = cashBankReceiptService.getIAReceiptList(sCustomerCode,scompanyCode);
			lPendingInvoice = cashBankReceiptService.getPendingInvoices(sCustomerCode,scompanyCode);

			objCashBankReceiptResultBean.setlReceiptList(lAdvanceReceiptList);
			objCashBankReceiptResultBean.setlPendingInvoice(lPendingInvoice);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptResultBean;
	}

	@RequestMapping(value = "/getIAReceiptListWithCompany")
	public @ResponseBody CashBankReceiptResultBean getIAReceiptListWithCompany(@RequestParam("customerCode") String sCustomerCode,@RequestParam("companyCode") String scompanyCode,@RequestParam("voucherdt") String voucherdt) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<CBInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
		try {
			lAdvanceReceiptList = cashBankReceiptService.getIAReceiptListWithCompany(sCustomerCode,scompanyCode);
			lPendingInvoice = cashBankReceiptService.getPendingInvoicesWithCompany(sCustomerCode,scompanyCode,voucherdt);

			objCashBankReceiptResultBean.setlReceiptList(lAdvanceReceiptList);
			objCashBankReceiptResultBean.setlPendingInvoice(lPendingInvoice);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping(value = "/getIAReceiptListWithCompanyDis")
	public @ResponseBody CashBankReceiptResultBean getIAReceiptListWithCompanyDis(@RequestParam("customerCode") String sCustomerCode,@RequestParam("companyCode") String scompanyCode,@RequestParam("voucherdt") String voucherdt) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<CBInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
		try {
			//lAdvanceReceiptList = cashBankReceiptService.getIAReceiptListWithCompany(sCustomerCode,scompanyCode);
			lPendingInvoice = cashBankReceiptService.getPendingInvoicesWithCompanyDis(sCustomerCode,scompanyCode,voucherdt);

		//	objCashBankReceiptResultBean.setlReceiptList(lAdvanceReceiptList);
			objCashBankReceiptResultBean.setlPendingInvoice(lPendingInvoice);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping(value = "/getIAReceiptListWithCompanyFre")
	public @ResponseBody CashBankReceiptResultBean getIAReceiptListWithCompanyFre(@RequestParam("customerCode") String sCustomerCode,@RequestParam("companyCode") String scompanyCode,@RequestParam("voucherdt") String voucherdt) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<CBInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
		try {
			//lAdvanceReceiptList = cashBankReceiptService.getIAReceiptListWithCompany(sCustomerCode,scompanyCode);
			lPendingInvoice = cashBankReceiptService.getPendingInvoicesWithCompanyFre(sCustomerCode,scompanyCode,voucherdt);

		//	objCashBankReceiptResultBean.setlReceiptList(lAdvanceReceiptList);
			objCashBankReceiptResultBean.setlPendingInvoice(lPendingInvoice);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping(value = "/getIAReceiptListWithMultiCompany")
	public @ResponseBody CashBankReceiptResultBean getIAReceiptListWithMultiCompany(@RequestParam("customerCode") String sCustomerCode,@RequestParam("companyCode") String scompanyCode,@RequestParam("voucherdt") String voucherdt) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<CBInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
		List<CBInvoiceAllocationBean> lPendingInvoiceSetoff = new ArrayList<>();
		try {
			voucherdt="";
			lAdvanceReceiptList = cashBankReceiptService.getIAReceiptListWithCompany(sCustomerCode,scompanyCode);
			lPendingInvoice = cashBankReceiptService.getPendingInvoicesWithCompany(sCustomerCode,scompanyCode,voucherdt);
			lPendingInvoiceSetoff = cashBankReceiptService.getPendingInvoicesWithCompany_Setoff(sCustomerCode,scompanyCode,voucherdt);

			objCashBankReceiptResultBean.setlReceiptList(lAdvanceReceiptList);
			objCashBankReceiptResultBean.setlPendingInvoice(lPendingInvoice);
			objCashBankReceiptResultBean.setlPendingInvoiceSetoff(lPendingInvoiceSetoff);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping(value = "/getPIAReceiptListWithMultiCompany")
	public @ResponseBody CashBankReceiptResultBean getPIAReceiptListWithMultiCompany(@RequestParam("customerCode") String sCustomerCode,@RequestParam("companyCode") String scompanyCode,@RequestParam("invcompanyCode") String sInvCompanyCode) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		List<SelectivityBean> lAdvanceReceiptList = new ArrayList<>();
		List<CBInvoiceAllocationBean> lPendingInvoice = new ArrayList<>();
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
	public @ResponseBody CBInvoiceAllocationBean getAdvanceAmount(@RequestParam("receiptCode") String sReceiptCode,@RequestParam("customerCode") String scustomerCode,@RequestParam("companyCode") String sCompanyCode) throws CustomException {
		CBInvoiceAllocationBean objCbInvoiceAllocationBean = new CBInvoiceAllocationBean();
		try {
			objCbInvoiceAllocationBean = cashBankReceiptService.getAdvanceAmount(sReceiptCode,scustomerCode,sCompanyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCbInvoiceAllocationBean;
	}
	
	@RequestMapping(value = "/getAdvanceAmountProforma")
	public @ResponseBody CBInvoiceAllocationBean getAdvanceAmountProforma(@RequestParam("receiptCode") String sReceiptCode,@RequestParam("customerCode") String scustomerCode,@RequestParam("companyCode") String sCompanyCode) throws CustomException {
		CBInvoiceAllocationBean objCbInvoiceAllocationBean = new CBInvoiceAllocationBean();
		try {
			objCbInvoiceAllocationBean = cashBankReceiptService.getAdvanceAmountProforma(sReceiptCode,scustomerCode,sCompanyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCbInvoiceAllocationBean;
	}
	
	@RequestMapping("/allocateInvoice")
	public @ResponseBody CashBankReceiptResultBean allocateInvoice(@RequestBody CashBankReceiptResultBean objCashBankReceiptResultBean) throws Exception {
		//boolean isAdded = false;
		CashBankReceiptResultBean bean=new CashBankReceiptResultBean();
		try {
			
			System.out.println(objCashBankReceiptResultBean);
			bean = cashBankReceiptService.allocateInvoice(objCashBankReceiptResultBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			//throw new CustomException();

		}
		return bean;
	}
	
	
	@RequestMapping("/allocateProformaInvoice")
	public @ResponseBody boolean allocateProformaInvoice(@RequestBody CashBankReceiptResultBean objCashBankReceiptResultBean) throws Exception {
		boolean isAdded= false,isPriorLoadingAllocationAllowed = false;
		try {
			
			isPriorLoadingAllocationAllowed = cashBankReceiptService.checkPriorLoadSailingDate(objCashBankReceiptResultBean);
			if(isPriorLoadingAllocationAllowed) {
				isAdded = cashBankReceiptService.allocateProformaInvoice(objCashBankReceiptResultBean);	
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isAdded;
	}
	

	@RequestMapping("/setOff")
	public @ResponseBody boolean setOff(@RequestBody CashBankReceiptResultBean objCashBankReceiptResultBean) throws Exception {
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
	public @ResponseBody CashBankReceiptResultBean reverseReceipt(@RequestBody CashBankReceiptListBean voucherBean) throws Exception {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		boolean isSuccess = false;
		String sErrorMessage = "";
		String reversevoucher = "";
		try {
			sErrorMessage = cashBankReceiptService.reverseReceipt(voucherBean);
			reversevoucher =cashBankReceiptService.reversevoucher(voucherBean);

			objCashBankReceiptResultBean.setsErrorMessage(sErrorMessage);
			objCashBankReceiptResultBean.setsReceiptCode(reversevoucher);
			
			if(objCashBankReceiptResultBean.getsErrorMessage().contains("System will not allow to post future year of entry") || objCashBankReceiptResultBean.getsErrorMessage().contains("Receipt is already reversed") || objCashBankReceiptResultBean.getsErrorMessage().contains("Account Closed for Year")) {
				objCashBankReceiptResultBean.setSuccess(false);				
			}else {
				objCashBankReceiptResultBean.setSuccess(true);
			}
			//isSuccess = true;
			//objCashBankReceiptResultBean.setSuccess(isSuccess);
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

	
	@RequestMapping("/reverseODF")
	public @ResponseBody CashBankReceiptResultBean reverseODF(@RequestBody CashBankReceiptListBean voucherBean) throws Exception {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		boolean isSuccess = false;
		String sErrorMessage = "";
		try {
			sErrorMessage = cashBankReceiptService.reverseODF(voucherBean);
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
	public @ResponseBody CashBankReceiptListBean getReceiptVoucherDetailforView(@RequestParam("voucherNo") String voucherNo) throws CustomException {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getReceiptVoucherforView(voucherNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptListBean;
	}

	@RequestMapping(value = "/getAgencyReceiptVoucherDetailforView")
	public @ResponseBody CashBankReceiptListBean getAgencyReceiptVoucherDetailforView(@RequestParam("voucherNo") String voucherNo)
			throws CustomException {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getAgencyReceiptVoucherDetailforView(voucherNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashBankReceiptListBean;
	}
	
	
	@RequestMapping(value = "/getOverdueDetailforView")
	public @ResponseBody CashBankReceiptListBean getOverdueDetailforView(@RequestParam("voucherNo") String voucherNo)
			throws CustomException {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		try {
			objCashBankReceiptListBean = cashBankReceiptService.getOverdueDetailforView(voucherNo);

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
		obj = new ModelAndView("finance/transaction/print/printCBReceiptVoucher");

		CashBankReceiptListBean objCashBankReceiptBean = new CashBankReceiptListBean();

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

		CashBankReceiptListBean objCashBankReceiptBean = new CashBankReceiptListBean();

		objCashBankReceiptBean = cashBankReceiptService.getAgencyReceiptVoucherforPrint(voucherNo,voucherNo1,voucherNo2,voucherNo3);

		obj.addObject("receiptVoucherList", objCashBankReceiptBean);

		obj.addObject("userName", objCashBankReceiptBean.getCreatedBy());

		return obj;
	}
	
	@RequestMapping("/printOverdue")
	public ModelAndView printOverdue(@RequestParam("voucherNo") String voucherNo,@RequestParam("voucherNo") String voucherNo1,@RequestParam("voucherNo") String voucherNo2,@RequestParam("voucherNo") String voucherNo3) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("finance/transaction/print/OverdueFreightPrint");

		CashBankReceiptListBean objCashBankReceiptBean = new CashBankReceiptListBean();

		objCashBankReceiptBean = cashBankReceiptService.getOverdueforPrint(voucherNo,voucherNo1,voucherNo2,voucherNo3);

		obj.addObject("receiptVoucherList", objCashBankReceiptBean);

		obj.addObject("userName", objCashBankReceiptBean.getCreatedBy());

		return obj;
	}

	@RequestMapping("/getContraEntryList")
	public @ResponseBody CashBankReceiptResultBean getContraEntryList() throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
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
	
	
	@RequestMapping("/getContraEntrySearchList")
	public @ResponseBody CashBankReceiptResultBean getContraEntrySearchList(@RequestParam("contraNo") String contraNo) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean.setlContraList(cashBankReceiptService.getContraEntrySearchList(contraNo));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				auditLogDao.auditLogForInsertList(new Object(), "F0379", "", "Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping("/getContraEntryViewList")
	public @ResponseBody CashBankReceiptResultBean getContraEntryViewList() throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean.setlContraList(cashBankReceiptService.getContraEntryViewList());
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				auditLogDao.auditLogForInsertList(new Object(), "F0379", "", "View All Records");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objCashBankReceiptResultBean;
	}
	

	@RequestMapping(value = "/getCnCode" , method = RequestMethod.GET)
	public @ResponseBody CashBankReceiptResultBean  getCnCode(@RequestParam String cncode)  throws CustomException {
		
		CashBankReceiptResultBean  bean = new CashBankReceiptResultBean() ;
		try {
			bean.setlBean( cashBankReceiptService.getCnCode(cncode));
			
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;

	}
	
	
	@RequestMapping(value = "/getSetCode" , method = RequestMethod.GET)
	public @ResponseBody CashBankReceiptResultBean  getSetCode(@RequestParam String setcode)  throws CustomException {
		
		CashBankReceiptResultBean  bean = new CashBankReceiptResultBean() ;
		try {
			bean.setlBean( cashBankReceiptService.getSetCode(setcode));
			
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;

	}

	@RequestMapping("/getsetOffList")
	public @ResponseBody CashBankReceiptResultBean getsetOffList() throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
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
	
	
	@RequestMapping("/getsetOffSearchList")
	public @ResponseBody CashBankReceiptResultBean getsetOffSearchList(@RequestParam ("setcode") String setcode) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean.setlSetOffList(cashBankReceiptService.getsetOffSearchList(setcode));
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0398", "", "SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping("/getsetOffAllList")
	public @ResponseBody CashBankReceiptResultBean getsetOffAllList() throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objCashBankReceiptResultBean.setlSetOffList(cashBankReceiptService.getsetOffAllList());
			objCashBankReceiptResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0398", "", "VIEW ALLRECORDS");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objCashBankReceiptResultBean;
	}
	
	@RequestMapping("/pendingInvoiceUpload")
	public @ResponseBody CashBankReceiptResultBean pendingInvoiceUpload(@RequestParam MultipartFile file, @RequestParam("customerCode") String customerCode) throws CustomException {
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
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
	
	@RequestMapping(value = "/getMappedPayerListFilter")
	public @ResponseBody List<PayerSupplierMappingBean> getMappedPayerList(@RequestParam ("payerCode") String payerCode) throws CustomException {
		List<PayerSupplierMappingBean> lPayerList = new ArrayList<>();
		try {
			lPayerList = cashBankReceiptService.getMappedPayerListFilter(payerCode);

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
	public @ResponseBody CashBankReceiptResultBean getSetOffView(@RequestParam("setOff") String setOff) throws CustomException {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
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
	public @ResponseBody CashBankReceiptResultBean getVoucherCode(@RequestParam String jvcode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType) throws CustomException {

		CashBankReceiptResultBean ResultBean = new CashBankReceiptResultBean();
		try {
			ResultBean.setLcbrBean(cashBankReceiptService.getVoucherCode(jvcode, paymentType));
			ResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return ResultBean;

	}
	
	@RequestMapping(value = "/getVoucher", method = RequestMethod.GET)
	public @ResponseBody CashBankReceiptResultBean getVoucher(@RequestParam("receiptCodeno") String jvcode,
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType) throws CustomException {

		CashBankReceiptResultBean ResultBean = new CashBankReceiptResultBean();
		try {
			ResultBean.setLcbrBean(cashBankReceiptService.getVoucherCodeno(jvcode, paymentType));
			ResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return ResultBean;

	}
	
	
	@RequestMapping(value = "/getAgencyno" , method = RequestMethod.GET)
	public @ResponseBody CashBankReceiptResultBean  getAgencyno(@RequestParam("receiptCode") String pocode)  throws CustomException {
		
		CashBankReceiptResultBean  bean = new CashBankReceiptResultBean() ;
		try {
			bean.setlBea( cashBankReceiptService.getAgencyno(pocode));
			
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;

	}
	
	
	@RequestMapping(value = "/getODFNo" , method = RequestMethod.GET)
	public @ResponseBody CashBankReceiptResultBean  getODFNo(@RequestParam("receiptCode") String pocode)  throws CustomException {
		
		CashBankReceiptResultBean  bean = new CashBankReceiptResultBean() ;
		try {
			bean.setlBea( cashBankReceiptService.getODFNo(pocode));
			
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;

	}
	
	@RequestMapping(value = "/getAgency" , method = RequestMethod.GET)
	public @ResponseBody CashBankReceiptResultBean  getAgency(@RequestParam("receiptCodeno") String pocode)  throws CustomException {
		
		CashBankReceiptResultBean  bean = new CashBankReceiptResultBean() ;
		try {
			bean.setlBea( cashBankReceiptService.getAgency(pocode));
			
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;

	}
	
	
	@RequestMapping(value = "/getODF" , method = RequestMethod.GET)
	public @ResponseBody CashBankReceiptResultBean  getODF(@RequestParam("receiptCodeno") String pocode)  throws CustomException {
		
		CashBankReceiptResultBean  bean = new CashBankReceiptResultBean() ;
		try {
			bean.setlBea( cashBankReceiptService.getODF(pocode));
			
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;

	}
	
	
	// excel
		@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
		public @ResponseBody CashBankReceiptResultBean exportExcel(@RequestBody CashBankReceiptResultBean objWholeData, HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
			CashBankReceiptResultBean reportBuilderResultBean = new CashBankReceiptResultBean();
			try {
				cashBankReceiptService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
				reportBuilderResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F0398", "", "EXPORT");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
			return reportBuilderResultBean;
		}
		
		

		// excel
			@RequestMapping(value = "/generateExcelContra", method = RequestMethod.POST)
			public @ResponseBody CashBankReceiptResultBean generateExcelContra(@RequestBody CashBankReceiptResultBean objWholeData, HttpServletRequest request,
					HttpServletResponse response) throws CustomException {
				CashBankReceiptResultBean reportBuilderResultBean = new CashBankReceiptResultBean();
				try {
					cashBankReceiptService.generateExcelContra(objWholeData, ConfigurationProps.exportFilesPath, null);
					reportBuilderResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}finally {
					try {
						auditLogDao.auditLogForInsertList(new Object(), "F0379", "", "Export Excel");
					} catch (Exception e) {
						// TODO: handle exception
						e.printStackTrace();
					}
				}
				return reportBuilderResultBean;
			}
	
		
		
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
		
		@RequestMapping("/setOffSupplierPayerInvoicesNew")
		public @ResponseBody CashBankReceiptResultBean setOffSupplierPayerInvoicesNew(@RequestBody SetOffBean objSetOffBean) throws Exception {
			boolean isAdded = false;
			CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();

			try {
				
				objResultBean = cashBankReceiptService.setOffSupplierPayerInvoicesNew(objSetOffBean);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();

			}
			return objResultBean;
		}
		
		
		@RequestMapping(value = "/getVoucherDate")
		public @ResponseBody CBInvoiceAllocationBean getVoucherDate(@RequestParam("receiptCode") String sReceiptCode) throws CustomException {
			CBInvoiceAllocationBean objCbInvoiceAllocationBean = new CBInvoiceAllocationBean();
			try {
				objCbInvoiceAllocationBean = cashBankReceiptService.getVoucherDate(sReceiptCode);

			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

			return objCbInvoiceAllocationBean;
		}
		
		// ADDED BY SUNDAR FOR CLAIM FILE DOWNLOADS
		
		@RequestMapping(value = "/exportToExcelForClaim", method = RequestMethod.POST)
		public @ResponseBody CashBankReceiptResultBean exportExcelForClaim(@RequestBody String agentCorrectionId, HttpServletRequest request,
				HttpServletResponse response) {
			CashBankReceiptResultBean reportBuilderResultBean = new CashBankReceiptResultBean();
			boolean isSuccess = false;
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				reportBuilderResultBean.setFileName(cashBankReceiptService.exportExcelForClaim(ConfigurationProps.exportFilesPath, agentCorrectionId));

			} catch (Exception e) {
				//LOGGER.error("Error", e);
			}
			return reportBuilderResultBean;
		}
		
	@RequestMapping("/printSetOff")
	public ModelAndView printSetOff(@RequestParam("setOffNo") String setOffNo) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("finance/transaction/print/printSetOff");

		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();

		objCashBankReceiptListBean = cashBankReceiptService.getSetOffforPrint(setOffNo);

		obj.addObject("setOffList", objCashBankReceiptListBean);
		obj.addObject("userName", objCashBankReceiptListBean.getCreatedBy());
		obj.addObject("approvename", objCashBankReceiptListBean.getApprovedby());
		return obj;
	}

	@RequestMapping(value = "/exportExcelCBRAgeWise", method = RequestMethod.POST)
	public @ResponseBody boolean generateCBRExcelReportAgeWise(@RequestBody CashBankReceiptListBean objCashBankReceiptListBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {

			isSuccess = cashBankReceiptService.generateCBRExcelReportAgeWise(ConfigurationProps.exportFilesPath, objCashBankReceiptListBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
		
}