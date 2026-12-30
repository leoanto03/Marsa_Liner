package com.feedertech.finance.invoice.purchaseinvoice;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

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

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.feedertech.commercial.bunkerRequest.BunkerRequestBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentResultBean;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/purchaseinvoice")
public class PurchaseInvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PurchaseInvoiceController.class);

	@Autowired
	private PurchaseInvoiceService purchaseInvoiceService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getSupplierList")
	public @ResponseBody List<PurchaseInvoiceListBean> getSupplierList() throws CustomException {
		List<PurchaseInvoiceListBean> listVendormaster = new ArrayList<>();
		try {
			listVendormaster = purchaseInvoiceService.getSupplierList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return listVendormaster;
	}

	@RequestMapping("/getPurchaseNo")
	public @ResponseBody List<PurchaseInvoiceListBean> getPurchaseNo() throws CustomException {
		List<PurchaseInvoiceListBean> purchaseNoList = new ArrayList<>();
		try {
			purchaseNoList = purchaseInvoiceService.getPurchaseNo();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return purchaseNoList;
	}

	@RequestMapping("/bulkUpload")
	public @ResponseBody BasicResultBean bulkUpload(MultipartFile file) throws CustomException {
		BasicResultBean objBasicResultBean = new BasicResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					String sMessage = purchaseInvoiceService.uploadFile(file);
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

	@RequestMapping("/getCompanyList")
	public @ResponseBody List<PurchaseInvoiceListBean> getCompanyList() throws CustomException {
		List<PurchaseInvoiceListBean> purchaseNoList = new ArrayList<>();
		try {
			purchaseNoList = purchaseInvoiceService.getCompanyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return purchaseNoList;
	}
	@RequestMapping("/PendingList")
	public @ResponseBody PurchaseInvoiceResultBean getCreditNoteHeaderPendingList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode, @RequestParam("companyCode") String companyCode) throws CustomException {
		PurchaseInvoiceResultBean objPurInvLstHdrResultBean = new PurchaseInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setlPurchaseInovicependingBean(purchaseInvoiceService.getPurchaseInvoiceHeaderPendingList(limit, offset, formCode, userId,companyCode));
			objPurInvLstHdrResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return objPurInvLstHdrResultBean;
	}
	
	@RequestMapping("/getSupplierCur")
	public @ResponseBody List<PurchaseInvoiceListBean> getSupplierCur(@RequestBody String supplierCode) throws CustomException {
		List<PurchaseInvoiceListBean> supplierCur = new ArrayList<>();
		try {
			supplierCur = purchaseInvoiceService.getSupplierCur(supplierCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return supplierCur;
	}

	@RequestMapping("/getPurchaseCur")
	public @ResponseBody List<PurchaseInvoiceListBean> getPurchaseCur(@RequestBody String purchaseNo) throws CustomException {
		List<PurchaseInvoiceListBean> purchaseCur = new ArrayList<>();
		try {
			purchaseCur = purchaseInvoiceService.getPurchaseCur(purchaseNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return purchaseCur;
	}

	@RequestMapping("/checkPartyInv")
	public @ResponseBody PurchaseInvoiceResultBean checkPartyInv(@RequestBody String partyInvNo) throws CustomException {
		PurchaseInvoiceResultBean objPurchaseInvoiceResultBean = new PurchaseInvoiceResultBean();
		String sInvoiceNo = "";
		try {
			sInvoiceNo = purchaseInvoiceService.checkPartyInv(partyInvNo);
			if(sInvoiceNo!=""){
				objPurchaseInvoiceResultBean.setPurchaseInvoiceNo(sInvoiceNo);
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
	

	@RequestMapping("/checkPINExist")
	public @ResponseBody PurchaseInvoiceResultBean checkPINExist(@RequestBody PurchaseInvoiceListBean bean) throws CustomException {
		PurchaseInvoiceResultBean objPurchaseInvoiceResultBean = new PurchaseInvoiceResultBean();
		String sInvoiceNo = "";
		try {
			sInvoiceNo = purchaseInvoiceService.checkPINExist(bean);
			if(sInvoiceNo!=""){
				objPurchaseInvoiceResultBean.setPurchaseInvoiceNo(sInvoiceNo);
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
	
	@RequestMapping("/getSubGroupList")
	public @ResponseBody List<PurchaseInvoiceListBean> getSubGroupListDrpDwn() throws CustomException {
		List<PurchaseInvoiceListBean> lSubGrpLst = new ArrayList<>();
		try {
			lSubGrpLst = purchaseInvoiceService.getSubGroupListDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubGrpLst;
	}

	@RequestMapping("/getAccountList")
	public @ResponseBody List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountListDrpDwn() throws CustomException {
		List<PurchaseInvoiceListBean> acctLst = new ArrayList<>();
		try {
			acctLst = purchaseInvoiceService.getPurchaseInvoiceAccountListDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return acctLst;
	}

	@RequestMapping("/getAccountListNew")
	public @ResponseBody List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountListDrpDwnNew(@RequestParam("CompanyCode") String sCompanyCode) throws CustomException {
		List<PurchaseInvoiceListBean> acctLst = new ArrayList<>();
		try {
			acctLst = purchaseInvoiceService.getPurchaseInvoiceAccountListDrpDwnNew(sCompanyCode);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		return acctLst;
	}
	
	@RequestMapping("/getVoyagecheck")
	public @ResponseBody PurchaseInvoiceListBean getVoyagecheck(@RequestParam("voyageCode") String voyageCode,@RequestParam ("accountcode") String accountcode) throws CustomException {
		PurchaseInvoiceListBean voyagecheck=new PurchaseInvoiceListBean();
		try {
			voyagecheck = purchaseInvoiceService.getVoyagecheck(voyageCode,accountcode);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		return voyagecheck;
	}
	
	@RequestMapping("/getAccountListBP")
	public @ResponseBody List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountList() throws CustomException {
		List<PurchaseInvoiceListBean> acctLst = new ArrayList<>();
		try {
			acctLst = purchaseInvoiceService.getPurchaseInvoiceAccountList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return acctLst;
	}

	@RequestMapping("/getSubAccountList")
	public @ResponseBody List<PurchaseInvoiceListBean> getSubAccountList() throws CustomException {
		List<PurchaseInvoiceListBean> lsubacctLst = new ArrayList<>();
		try {
			lsubacctLst = purchaseInvoiceService.getSubAccountList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lsubacctLst;
	}

	@RequestMapping("/getCurrencyList")
	public @ResponseBody List<PurchaseInvoiceDetailBean> getCurrencyList() throws CustomException {
		List<PurchaseInvoiceDetailBean> currencyList = new ArrayList<>();
		try {
			currencyList = purchaseInvoiceService.getCurrencyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return currencyList;
	}

	@RequestMapping("/getSubGrpAccountList")
	public @ResponseBody List<PurchaseInvoiceListBean> getSubGrpAccountList(@RequestBody String subGrp) throws CustomException {
		List<PurchaseInvoiceListBean> acctLst = new ArrayList<>();
		try {
			acctLst = purchaseInvoiceService.getSubGrpAccountList(subGrp);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return acctLst;
	}

	@RequestMapping("/savePurInv")
	public @ResponseBody PurchaseInvoiceResultBean savePurchaseInvoice(@RequestBody PurchaseInvoiceListBean objPurchaseInvoiceBean) throws Exception {
		boolean isAdded = false;
		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		String sInvoiceNo="";
		
		try {
			sInvoiceNo = purchaseInvoiceService.checkPINExist(objPurchaseInvoiceBean);

			if(sInvoiceNo!=""){
				objResultBean.setPurchaseInvoiceNo(sInvoiceNo);
				objResultBean.setSuccess(false);
				objResultBean.setMessage("Purchase Invoice Already Exists " +sInvoiceNo);
			}else{
				objResultBean = purchaseInvoiceService.addPurchaseInvoice(objPurchaseInvoiceBean);
				if(objResultBean.getMessage().equalsIgnoreCase("")){
					objResultBean.setSuccess(true);
					}else{
						objResultBean.setSuccess(false);
					}
			}
		} catch (Exception e) {
			e.printStackTrace();
			objResultBean.setSuccess(false);
			//LOGGER.error("Error", e);			
			throw new CustomException();

		}
		return objResultBean;
	}
	@RequestMapping("/approveInvoiceMain")
	public @ResponseBody PurchaseInvoiceResultBean savePurchaseInvoicePend(@RequestParam("purchaseInvoiceNo") String purchaseInvoiceNo,@RequestParam("approveDate") String approveDate) throws Exception {
	boolean isAdded = false;
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
     String userId = userDetails.getUserId();
	boolean isSuccess = false;
	PurchaseInvoiceResultBean newobjectres = new PurchaseInvoiceResultBean();
     try {
		
    	 newobjectres = purchaseInvoiceService.addPurchaseInvoiceMain( purchaseInvoiceNo,userId, approveDate);
		 //newobjectres.setSuccess(true);
		
	} catch (Exception e) {
		//LOGGER.error("Error", e);	
		e.printStackTrace();
		throw new CustomException();

	}
	return newobjectres;
}

	@RequestMapping("/savePurInvDraft")
	public @ResponseBody PurchaseInvoiceResultBean savePurchaseInvoiceDraft(@RequestBody PurchaseInvoiceListBean objPurchaseInvoiceBean) throws Exception {
		boolean isAdded = false;
		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		try {
			objResultBean = purchaseInvoiceService.addPurchaseInvoiceDraft(objPurchaseInvoiceBean);
			if(objResultBean.getMessage().equalsIgnoreCase("")){
				objResultBean.setSuccess(true);
				}
		} catch (Exception e) {
			//LOGGER.error("Error", e);			
			throw new CustomException();

		}
		return objResultBean;
	}

	@RequestMapping("/DraftlistInsurancePIN")
	public @ResponseBody PurchaseInvoiceResultBean DraftlistInsurancePIN(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		PurchaseInvoiceResultBean objPurInvLstHdrResultBean = new PurchaseInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setObjPuInvHdrLstBean(purchaseInvoiceService.getPurchaseInvHdrDraftListInsurancePIN(formCode, userId));
			objPurInvLstHdrResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3591", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPurInvLstHdrResultBean;
	}
	@RequestMapping("/updatePurchaseInvoice")
	public @ResponseBody boolean updatePurchaseInvoice(@RequestBody PurchaseInvoiceListBean objPurchaseInvoiceBean) throws Exception {
		boolean isupdated = false;
		try {
			isupdated = purchaseInvoiceService.updatePurchaseInvoice(objPurchaseInvoiceBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isupdated;
	}

	@RequestMapping("/list")
	public @ResponseBody PurchaseInvoiceResultBean getPurchaseInvHdrListBean(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		PurchaseInvoiceResultBean objPurInvLstHdrResultBean = new PurchaseInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setObjPuInvHdrLstBean(purchaseInvoiceService.getPurchaseInvHdrList(formCode, userId));
			objPurInvLstHdrResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		try {
			PurchaseInvoiceListBean beanLog = new PurchaseInvoiceListBean();
			auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objPurInvLstHdrResultBean;
	}
	@RequestMapping("/getPINListAll")
	public @ResponseBody PurchaseInvoiceResultBean getPurchaseInvHdrListBeanAll(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		PurchaseInvoiceResultBean objPurInvLstHdrResultBean = new PurchaseInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setObjPuInvHdrLstBeanAll(purchaseInvoiceService.getPurchaseInvHdrListAll(formCode, userId));
			objPurInvLstHdrResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPurInvLstHdrResultBean;
	}
	@RequestMapping("/Draftlist")
	public @ResponseBody PurchaseInvoiceResultBean getPurchaseInvHdrListBeanDraft(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		PurchaseInvoiceResultBean objPurInvLstHdrResultBean = new PurchaseInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setObjPuInvHdrLstBean(purchaseInvoiceService.getPurchaseInvHdrDraftList(formCode, userId));
			objPurInvLstHdrResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPurInvLstHdrResultBean;
	}
	

	

	@RequestMapping("/delete")
	public @ResponseBody boolean deletePurchaseInvoice(@RequestBody String invoiceNO) throws Exception {
		boolean isDeleted = false;
		isDeleted = purchaseInvoiceService.deletePurchaseInvoice(invoiceNO);
		return isDeleted;
	}
//edir
	@RequestMapping("/getPurchaseInvoiceDetail")
	public @ResponseBody PurchaseInvoiceListBean getPurchaseInvoiceDetail(@RequestParam("purchaseInvoiceNo") String sPurchaseInvoiceNo)
			throws CustomException {
		PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
		try {
			objPurchaseInvoiceListBean = purchaseInvoiceService.getPurchaseInvoiceDetail(sPurchaseInvoiceNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPurchaseInvoiceListBean;
	}
	
	
	@RequestMapping("/getPurchaseInvoiceDetailDraft")
	public @ResponseBody PurchaseInvoiceListBean getPurchaseInvoiceDetailDraft(@RequestParam("purchaseInvoiceNo") String sPurchaseInvoiceNo)
			throws CustomException {
		PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
		try {
			objPurchaseInvoiceListBean = purchaseInvoiceService.getPurchaseInvoiceDetailDraft(sPurchaseInvoiceNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPurchaseInvoiceListBean;
	}
	
	@RequestMapping("/print")
	public ModelAndView printPurchaseInvoice(@RequestParam("purInvNo") String purInvoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/transaction/print/printPurchaseInvoice");

		PrintPurchaseInvoiceBean objBean = new PrintPurchaseInvoiceBean();
		objBean = purchaseInvoiceService.getPurchaseInvoiceForView(purInvoiceNo);

		obj.addObject("purchaseInvoiceList", objBean);

		return obj;
	}

	@RequestMapping("/getViewData")
	public @ResponseBody PrintPurchaseInvoiceBean getViewData(@RequestParam("purInvNo") String purInvoiceNo) throws Exception {

		PrintPurchaseInvoiceBean objBean = new PrintPurchaseInvoiceBean();
		objBean = purchaseInvoiceService.getPurchaseInvoiceForView(purInvoiceNo);

		return objBean;
	}
	
	@RequestMapping("/getPendingViewData")
	public @ResponseBody PrintPurchaseInvoiceBean getPendingViewData(@RequestParam("purchaseInvoiceNo") String purchaseInvoiceNo) throws Exception {

		PrintPurchaseInvoiceBean objBean = new PrintPurchaseInvoiceBean();
		objBean = purchaseInvoiceService.getPurchaseInvoiceForPendingView(purchaseInvoiceNo);

		return objBean;
	}
	@RequestMapping("/bulkPrint")
	public ModelAndView printPurchaseInvoice(@RequestParam("fromPurInvoiceNo") String fromPurInvoiceNo, @RequestParam("toPurInvoiceNo") String toPurInvoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/transaction/print/printPurchaseInvoiceBulk");

		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		objResultBean = purchaseInvoiceService.getBulkPurchaseInvoiceForView(fromPurInvoiceNo,toPurInvoiceNo);

		obj.addObject("purchaseInvoiceList", objResultBean);

		return obj;
	}
	
	@RequestMapping("/reversePIN")
	public @ResponseBody CashBankPaymentResultBean reversePIN(@RequestBody PurchaseInvoiceListBean invoiceBean) {
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		try {
			objCashBankPaymentResultBean.setMessage(purchaseInvoiceService.reversePIN(invoiceBean));
			
			if(objCashBankPaymentResultBean.getMessage().contains("System will not allow to post future year of entry") || objCashBankPaymentResultBean.getMessage().contains("Invoice is already reversed") || objCashBankPaymentResultBean.getMessage().contains("Account Closed for Year")) {
				objCashBankPaymentResultBean.setSuccess(false);				
			}else {
			objCashBankPaymentResultBean.setSuccess(true);
			}

		} catch (Exception e) {
			objCashBankPaymentResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
		}
		return objCashBankPaymentResultBean;
	}
	
	@RequestMapping("/getListByDate")
	public @ResponseBody PurchaseInvoiceResultBean getListByDate(@RequestBody PurchaseInvoiceListBean invoiceBean) throws CustomException {
		PurchaseInvoiceResultBean objPurInvLstHdrResultBean = new PurchaseInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setObjPuInvHdrLstBean(purchaseInvoiceService.getListByDate(invoiceBean));
			objPurInvLstHdrResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPurInvLstHdrResultBean;
	}
	
	@RequestMapping("/toVerify")
	public @ResponseBody boolean toVerify(@RequestBody PurchaseInvoiceListBean objPurchaseInvoiceBean) throws Exception {
		boolean toVerify = false;
		try {
			toVerify = purchaseInvoiceService.toVerify(objPurchaseInvoiceBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return toVerify;
	}
	@RequestMapping(value = "/getVoucherCode", method = RequestMethod.GET)
	public @ResponseBody PurchaseInvoiceResultBean getVoucherCode(@RequestParam String jvcode) throws CustomException {
		
		PurchaseInvoiceResultBean ResultBean = new PurchaseInvoiceResultBean();
		try {
			ResultBean.setLcbrBean(purchaseInvoiceService.getVoucherCode(jvcode));
			ResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return ResultBean;

	}
	
	@RequestMapping(value = "/getVatTax", method = RequestMethod.GET)
	public @ResponseBody PurchaseInvoiceResultBean getVatTax(@RequestParam("accountCode") String accountCode, @RequestParam("supplierCode") String supplierCode, @RequestParam("company") String company) throws CustomException {
		PurchaseInvoiceResultBean purchaseInvoiceResultBean = new PurchaseInvoiceResultBean();
		try {
			purchaseInvoiceResultBean=purchaseInvoiceService.getVatTax(accountCode,supplierCode,company);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return purchaseInvoiceResultBean;

	}
	
	
	@RequestMapping(value = "/getaccounttype", method = RequestMethod.GET)
	public @ResponseBody PurchaseInvoiceResultBean getaccounttype(@RequestParam("accountType") String accountType) throws CustomException {
		PurchaseInvoiceResultBean purchaseInvoiceResultBean = new PurchaseInvoiceResultBean();
		try {
			purchaseInvoiceResultBean=purchaseInvoiceService.getaccounttype(accountType);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return purchaseInvoiceResultBean;

	}
	
	
	@RequestMapping("/DashBoardListCh")
	public  PurchaseInvoiceResultBean DashBoardListCh() throws CustomException {
		PurchaseInvoiceResultBean objPurInvLstHdrResultBean = new PurchaseInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setObjPuInvHdrLstBean(purchaseInvoiceService.DashBoardListCh());
			objPurInvLstHdrResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPurInvLstHdrResultBean;
	}
	
	@RequestMapping("/getAccountListBR")
	public @ResponseBody List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountListDrpDwnBR() throws CustomException {
		List<PurchaseInvoiceListBean> acctLst = new ArrayList<>();
		try {
			acctLst = purchaseInvoiceService.getPurchaseInvoiceAccountListDrpDwnBR();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return acctLst;
	}
	
	@RequestMapping("/deletePIN")
	public @ResponseBody PurchaseInvoiceListBean deleteLastPurchaseInvoice(@RequestBody String invoiceNO) throws Exception {
	//	boolean isDeleted = false;
		PurchaseInvoiceListBean newbean = new PurchaseInvoiceListBean();
		newbean = purchaseInvoiceService.deleteLastPurchaseInvoice(invoiceNO);
		return newbean;
	}
	
	// ADDED BY SUNDAR FOR FILEUPLOAD CHECK IN PENDING DRAFT PAGE
	
	@RequestMapping(value="/fileUploadCheck")
	public @ResponseBody PurchaseInvoiceResultBean fileUploadCheck(@RequestParam String purchaseDraftNo) throws Exception {
		
		PurchaseInvoiceResultBean objPurchaseInvoiceResultBean = new PurchaseInvoiceResultBean();
		
		try {
			objPurchaseInvoiceResultBean=purchaseInvoiceService.fileUploadCheck(purchaseDraftNo);
		}
		catch (Exception e) {
			//LOGGER.error("Error in Maxdate");
		}
		return objPurchaseInvoiceResultBean;
		
		
	}
	
	@RequestMapping(value = "/deleteFile")
	public @ResponseBody boolean deleteline(@RequestBody PurchaseInvoiceListBean objPurchaseInvoiceBean) {
		boolean isdeleted = false;
		try {
			isdeleted = purchaseInvoiceService.deleteFile(objPurchaseInvoiceBean);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}
	
	@RequestMapping("/getAccountListMda")
	public @ResponseBody List<PurchaseInvoiceListBean> getAccountListMda() throws CustomException {
		List<PurchaseInvoiceListBean> acctLst = new ArrayList<>();
		try {
			acctLst = purchaseInvoiceService.getAccountListMda();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return acctLst;
	}
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.GET)
	public void exportExcel(@RequestParam String fromDate, @RequestParam String toDate, HttpServletResponse response) {
		try {
			List<Map<String, Object>> data = purchaseInvoiceService.getPurchaseInvoiceExportData(fromDate, toDate);

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("Purchase Invoices");

			// Title row
			Row titleRow = sheet.createRow(0);
			CellStyle titleStyle = workbook.createCellStyle();
			Font titleFont = workbook.createFont();
			titleFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			titleFont.setFontHeightInPoints((short) 14);
			titleStyle.setFont(titleFont);
			titleStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
			titleStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
			titleStyle.setAlignment(CellStyle.ALIGN_CENTER);
			Cell titleCell = titleRow.createCell(0);
			titleCell.setCellValue("Purchase Invoices");
			titleCell.setCellStyle(titleStyle);
			sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 0, 0, 9));

			// Filter row
			Row filterRow = sheet.createRow(1);
			CellStyle filterStyle = workbook.createCellStyle();
			Font filterFont = workbook.createFont();
			filterFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			filterFont.setFontHeightInPoints((short) 11);
			filterStyle.setFont(filterFont);
			filterStyle.setAlignment(CellStyle.ALIGN_CENTER);
			Cell filterCell = filterRow.createCell(0);
			filterCell.setCellValue("From Date: " + fromDate + "   To Date: " + toDate);
			filterCell.setCellStyle(filterStyle);
			sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(1, 1, 0, 8));

			// Header row
			String[] headers = { "Purchase Inv No", "Invoice Date", "Supplier", "Account Code", "Short Details", "Currency", "Exchange Rate", "Local Amount", "TC Amount", "BC Amount" };
			String[] keys = { "purchase_inv_no", "invoicedt", "supplier", "account_code", "sht_details", "currency", "exchange_rate", "local_amt", "tc_amount", "bc_amount" };
			boolean[] isNumeric = { false, false, false, false, false, false, true, true, true, true };

			CellStyle headerStyle = workbook.createCellStyle();
			Font headerFont = workbook.createFont();
			headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			headerStyle.setFont(headerFont);
			headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			headerStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);

			Row headerRow = sheet.createRow(2);
			for (int i = 0; i < headers.length; i++) {
				Cell cell = headerRow.createCell(i);
				cell.setCellValue(headers[i]);
				cell.setCellStyle(headerStyle);
				sheet.setColumnWidth(i, 6000);
			}

			// Data rows
			int rowNum = 3;
			for (Map<String, Object> row : data) {
				Row dataRow = sheet.createRow(rowNum++);
				for (int i = 0; i < keys.length; i++) {
					Object val = row.get(keys[i]);
					Cell cell = dataRow.createCell(i);
					if (val == null) continue;
					if (isNumeric[i]) {
						try {
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(Double.parseDouble(val.toString().replace(",", "")));
						} catch (NumberFormatException nfe) {
							cell.setCellValue(val.toString());
						}
					} else {
						cell.setCellValue(val.toString());
					}
				}
			}

			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=Purchase_Invoices_From_" + fromDate.replace("/", "-") + "_To_" + toDate.replace("/", "-") + ".xlsx");
			workbook.write(response.getOutputStream());
			response.getOutputStream().flush();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@RequestMapping(value = "/addRecurringPIN")
	public @ResponseBody PurchaseInvoiceResultBean addRecurringPIN(@RequestBody PurchaseInvoiceListBean objPurchaseInvoiceBean)
			throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isAdded = false;
		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objResultBean = purchaseInvoiceService.addRecurringPIN(objPurchaseInvoiceBean, userId);
		} catch (Exception e) {
//			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objResultBean;
	}

	

}
