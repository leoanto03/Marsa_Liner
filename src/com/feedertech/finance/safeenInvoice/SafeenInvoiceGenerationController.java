package com.feedertech.finance.safeenInvoice;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.creditnote.CreditNoteSyncBean;
import com.feedertech.master.user.UserDetail;

@RestController
@RequestMapping(value = "app/safeenInvoice")
public class SafeenInvoiceGenerationController {

	@Autowired
	private SafeenInvoiceGenerationService safeeninvoicegenerationservice;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	CommonUtilityService commonUtilityService;

	@RequestMapping("/syncList")
	@Transactional
	public @ResponseBody SafeenInvoiceGenerationResultBean syncList() throws Exception {
		SafeenInvoiceGenerationBean bean = new SafeenInvoiceGenerationBean();
		SafeenInvoiceGenerationResultBean bean1 = new SafeenInvoiceGenerationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {

			bean = safeeninvoicegenerationservice.getserviceList(userId);
			bean1.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return bean1;

	}
	
	@RequestMapping("/syncSINList")
	@Transactional
	public @ResponseBody SafeenInvoiceGenerationResultBean syncSINList() throws Exception {
		SafeenInvoiceGenerationBean bean = new SafeenInvoiceGenerationBean();
		SafeenInvoiceGenerationResultBean bean1 = new SafeenInvoiceGenerationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {

			bean = safeeninvoicegenerationservice.getsyncSINList(userId);
			bean1.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return bean1;

	}
	
	@RequestMapping("/getCustomerList")
	public @ResponseBody List<CommonUtilityBean> getCustomerList() throws CustomException {
		List<CommonUtilityBean> lCustomerList = new ArrayList<>();
		try {
			lCustomerList = safeeninvoicegenerationservice.getCustomerList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCustomerList;
	}
	
	@RequestMapping("/getPayerList")
	public @ResponseBody List<CommonUtilityBean> getPayerList() throws CustomException {
		List<CommonUtilityBean> payerList = new ArrayList<>();
		try {
			payerList = safeeninvoicegenerationservice.getPayerList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return payerList;
	}

	@RequestMapping("/draftlist")
	public @ResponseBody SafeenInvoiceGenerationResultBean getInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {

			bean.setDraftListBean(safeeninvoicegenerationservice.getInvoiceList(limit, offset));
		} catch (Exception e) {
			e.printStackTrace();

		}
		return bean;
	}
	
	@RequestMapping("/draftSINlist")
	public @ResponseBody SafeenInvoiceGenerationResultBean getdraftSINlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {

			bean.setDraftListBean(safeeninvoicegenerationservice.getdraftSINlist(limit, offset));
		} catch (Exception e) {
			e.printStackTrace();

		}
		return bean;
	}
	
	@RequestMapping("/generalInvoicedraftSINlist")
	public @ResponseBody SafeenInvoiceGenerationResultBean generalInvoicedraftSINlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {

			bean.setGeneralInvoiceDraftList(safeeninvoicegenerationservice.generalInvoicedraftSINlist(limit, offset));
		} catch (Exception e) {
			e.printStackTrace();

		}
		return bean;
	}
	
	@RequestMapping("/sfCreditNoteList")
	public @ResponseBody SafeenInvoiceGenerationResultBean getCNInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {

			bean.setCreditNotesyncbean(safeeninvoicegenerationservice.getCNInvoiceList(limit, offset));
		} catch (Exception e) {
			e.printStackTrace();

		}
		return bean;
	}
	
	

	@RequestMapping("/invoicelist")
	public @ResponseBody SafeenInvoiceGenerationResultBean getSafeenInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {

			bean.setDetailsBean(safeeninvoicegenerationservice.getSafeenInvoiceList(limit, offset));
		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3781", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return bean;
	}
	
	@RequestMapping("/invoiceSINlist")
	public @ResponseBody SafeenInvoiceGenerationResultBean getinvoiceSINlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {

			bean.setDetailsBean(safeeninvoicegenerationservice.getinvoiceSINlist(limit, offset));
		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3785", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return bean;
	}
	
	@RequestMapping("/creditNoteSINList")
	public @ResponseBody SafeenInvoiceGenerationResultBean getcreditNoteSINList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {

			bean.setCreditNotesyncbean(safeeninvoicegenerationservice.getcreditNoteSINList(limit, offset));
		} catch (Exception e) {
			e.printStackTrace();

		}
		return bean;
	}
	
	@RequestMapping("/invoiceGeneralInvoiceSINlist")
	public @ResponseBody SafeenInvoiceGenerationResultBean invoiceGeneralInvoiceSINlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {

			bean.setGeneralInvoiceListBena(safeeninvoicegenerationservice.invoiceGeneralInvoiceSINlist(limit, offset));
		} catch (Exception e) {
			e.printStackTrace();

		}
		return bean;
	}

	@RequestMapping("/editDraftInvoiceDetails")
	public @ResponseBody SafeenInvoiceGenerationResultBean editDraftInvoiceDetails(@RequestBody String invoiceNO) throws CustomException {

		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		SafeenInvoiceGenerationInvoiceBean invbean = new SafeenInvoiceGenerationInvoiceBean();
		try {

			invbean = safeeninvoicegenerationservice.invoiceEditList(invoiceNO);
			bean.setInvoiceViewdetails(invbean);
			bean.setDraftDetailsBean(safeeninvoicegenerationservice.editDraftInvoiceDetails(invoiceNO));
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();

		}

		return bean;

	} 
	
	@RequestMapping("/editDraftSINInvoiceDetails")
	public @ResponseBody SafeenInvoiceGenerationResultBean editDraftSINInvoiceDetails(@RequestBody String invoiceNO) throws CustomException {

		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		SafeenInvoiceGenerationInvoiceBean invbean = new SafeenInvoiceGenerationInvoiceBean();
		try {

			invbean = safeeninvoicegenerationservice.invoiceSINEditList(invoiceNO);
			bean.setInvoiceViewdetails(invbean);
			bean.setDraftDetailsBean(safeeninvoicegenerationservice.editDraftSINInvoiceDetails(invoiceNO));
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();

		}

		return bean;

	}
	
	@RequestMapping("/editDraftGeneralInvoiceDetails")
	public @ResponseBody SafeenInvoiceGenerationResultBean editDraftGeneralInvoiceDetails(@RequestBody String invoiceNO) throws CustomException {

		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		SafeenInvoiceGenerationInvoiceBean invbean = new SafeenInvoiceGenerationInvoiceBean();
		try {

			//invbean = safeeninvoicegenerationservice.invoiceSINEditList(invoiceNO);
			//bean.setInvoiceViewdetails(invbean);
			bean.setGeneralInvoiceDraftBean(safeeninvoicegenerationservice.editDraftGeneralInvoiceDetails(invoiceNO));
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();

		}

		return bean;

	}

	@RequestMapping("/invoiceApprove")
	public @ResponseBody SafeenInvoiceGenerationResultBean safeenInvoiceGenerate(@RequestBody SafeenInvoiceGenerationInvoiceBean invoiceBean) {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {
			bean = safeeninvoicegenerationservice.safeenInvoiceGenerate(invoiceBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("/invoiceSINApprove")
	public @ResponseBody SafeenInvoiceGenerationResultBean safeenSINInvoiceGenerate(@RequestBody SafeenInvoiceGenerationInvoiceBean invoiceBean) {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {
			bean = safeeninvoicegenerationservice.safeenSINInvoiceGenerate(invoiceBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("/generalInvoiceSINApprove")
	public @ResponseBody SafeenInvoiceGenerationResultBean generalInvoiceSINApprove(@RequestBody GeneralInvoiceBean invoiceBean) {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {
			bean = safeeninvoicegenerationservice.generalInvoiceSINApprove(invoiceBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("/generateCN")
	public @ResponseBody SafeenInvoiceGenerationResultBean generateCN(@RequestBody CreditNoteSyncBean cnBean) {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {
			bean = safeeninvoicegenerationservice.generateCN(cnBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@RequestMapping("/safeenInvoiceView")
	public @ResponseBody SafeenInvoiceGenerationResultBean viewInvoice(@RequestParam("invoiceNo") String invoiceno) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {
			bean.setInvoiceViewdetails(safeeninvoicegenerationservice.invoiceView(invoiceno));
			bean.setSearchList(safeeninvoicegenerationservice.printInvoiceListNew(invoiceno));
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("/safeenSINInvoiceView")
	public @ResponseBody SafeenInvoiceGenerationResultBean viewSINInvoice(@RequestParam("invoiceNo") String invoiceno) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {
			bean.setInvoiceViewdetails(safeeninvoicegenerationservice.invoiceSINView(invoiceno));
			bean.setSearchList(safeeninvoicegenerationservice.printSINInvoiceListNew(invoiceno));
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("/safeenGeneralInvoiceSINView")
	public @ResponseBody SafeenInvoiceGenerationResultBean safeenGeneralInvoiceSINView(@RequestParam("invoiceNo") String invoiceno) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {
			bean.setGeneralInvoiceViewBean(safeeninvoicegenerationservice.safeenGeneralInvoiceSINView(invoiceno));
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("/safeenCNInvoiceView")
	public @ResponseBody SafeenInvoiceGenerationResultBean safeenCNInvoiceView(@RequestParam("creditnoteno") String cnNo) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {
			
			bean.setCreditNoteHDRInvoiceViewdetails(safeeninvoicegenerationservice.safeenCNHDRInvoiceView(cnNo));
			bean.setCreditNoteInvoiceViewdetails(safeeninvoicegenerationservice.safeenCNInvoiceView(cnNo));
			
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	
	@RequestMapping("/safeenCNSINInvoiceView")
	public @ResponseBody SafeenInvoiceGenerationResultBean safeenCNSINInvoiceView(@RequestParam("creditnoteno") String cnNo) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {
			
			bean.setCreditNoteHDRInvoiceViewdetails(safeeninvoicegenerationservice.safeenSINCNHDRInvoiceView(cnNo));
			bean.setCreditNoteInvoiceViewdetails(safeeninvoicegenerationservice.safeenSINCNInvoiceView(cnNo));
			
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("/safeenCNSINInvoiceEdit")
	public @ResponseBody SafeenInvoiceGenerationResultBean safeenCNSINInvoiceEdit(@RequestParam("creditnoteno") String cnNo) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {
			
			bean.setCreditNoteHDRInvoiceViewdetails(safeeninvoicegenerationservice.safeenSINCNHDRInvoiceEdit(cnNo));
			bean.setCreditNoteInvoiceViewdetails(safeeninvoicegenerationservice.safeenSINCNInvoiceEdit(cnNo));
			
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("/safeenSINCNnvoiceView")
	public @ResponseBody SafeenInvoiceGenerationResultBean safeenSINCNnvoiceView(@RequestParam("invoiceNo") String cnNo) throws Exception {
		SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
		try {
			
			bean.setCreditNoteHDRInvoiceViewdetails(safeeninvoicegenerationservice.safeenCNView(cnNo));
			bean.setCreditNoteInvoiceViewdetails(safeeninvoicegenerationservice.safeenCNdetailView(cnNo));
			
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@RequestMapping("/print")
	public ModelAndView printInvoice(@RequestParam("invoiceno") String invoice, @RequestParam("selectedDropDown") String selectedDropDown) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ModelAndView obj = null;
		try {

			if (selectedDropDown.equals("both")) {
				obj = new ModelAndView("finance/invoice/safeenInvoiceBoth");
			} else if (selectedDropDown.equals("usd")) {
				obj = new ModelAndView("finance/invoice/safeenInvoiceBoth");
			} else if (selectedDropDown.equals("local")) {
				obj = new ModelAndView("finance/invoice/safeenInvoiceBoth");
			}
			SafeenInvoiceGenerationInvoiceBean safeenInvoiceBean = new SafeenInvoiceGenerationInvoiceBean();
			System.out.println("phcInvoiceNo::::::::;" + invoice);
			safeenInvoiceBean = safeeninvoicegenerationservice.getSafeenInvoiceForView(invoice);
			String payerForIndiaBankDetails = safeeninvoicegenerationservice.checkPayerForIndiaBankDetails(invoice);
			obj.addObject("phcInvoiceList", safeenInvoiceBean);
			obj.addObject("payerIndia", payerForIndiaBankDetails);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return obj;

	}
	
	@RequestMapping("/printSIN")
	public ModelAndView printSINInvoice(@RequestParam("invoiceno") String invoice, @RequestParam("selectedDropDown") String selectedDropDown) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ModelAndView obj = null;
		try {

			if (selectedDropDown.equals("both")) {
				obj = new ModelAndView("finance/invoice/safeenSINInvoiceBoth");
			} else if (selectedDropDown.equals("usd")) {
				obj = new ModelAndView("finance/invoice/safeenSINInvoiceBoth");
			} else if (selectedDropDown.equals("local")) {
				obj = new ModelAndView("finance/invoice/safeenSINInvoiceBoth");
			}
			SafeenInvoiceGenerationInvoiceBean safeenInvoiceBean = new SafeenInvoiceGenerationInvoiceBean();
			System.out.println("phcInvoiceNo::::::::;" + invoice);
			safeenInvoiceBean = safeeninvoicegenerationservice.getSafeenSINInvoiceForView(invoice);
			String payerForIndiaBankDetails = safeeninvoicegenerationservice.checkPayerSINForIndiaBankDetails(invoice);
			obj.addObject("phcInvoiceList", safeenInvoiceBean);
			obj.addObject("payerIndia", payerForIndiaBankDetails);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return obj;

	}
	
	
	@RequestMapping("/printGIN")
	public ModelAndView printGIN(@RequestParam("invoiceno") String invoice, @RequestParam("selectedDropDown") String selectedDropDown) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ModelAndView obj = null;
		try {

			if (selectedDropDown.equals("both")) {
				obj = new ModelAndView("finance/invoice/safeenGeneralInvoiceSINBoth");
			} else if (selectedDropDown.equals("usd")) {
				obj = new ModelAndView("finance/invoice/safeenGeneralInvoiceSINBoth");
			} else if (selectedDropDown.equals("local")) {
				obj = new ModelAndView("finance/invoice/safeenGeneralInvoiceSINBoth");
			}
			SafeenInvoiceGenerationInvoiceBean safeenInvoiceBean = new SafeenInvoiceGenerationInvoiceBean();
			System.out.println("phcInvoiceNo::::::::;" + invoice);
			safeenInvoiceBean = safeeninvoicegenerationservice.getSafeenGeneralInvoicePrintView(invoice);
			String payerForIndiaBankDetails = safeeninvoicegenerationservice.checkPayerSINForIndiaBankDetails(invoice);
			obj.addObject("phcInvoiceList", safeenInvoiceBean);
			obj.addObject("payerIndia", payerForIndiaBankDetails);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return obj;

	}
	
	@RequestMapping("/printCN")
	public ModelAndView printCN(@RequestParam("invoiceno") String invoice, @RequestParam("selectedDropDown") String selectedDropDown) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ModelAndView obj = null;
		try {

			if (selectedDropDown.equals("both")) {
				obj = new ModelAndView("finance/invoice/safeenSinCNBoth");
			} else if (selectedDropDown.equals("usd")) {
				obj = new ModelAndView("finance/invoice/safeenSinCNBoth");
			} else if (selectedDropDown.equals("local")) {
				obj = new ModelAndView("finance/invoice/safeenSinCNBoth");
			}
			SafeenInvoiceGenerationInvoiceBean cnbean = new SafeenInvoiceGenerationInvoiceBean();
			System.out.println("phcInvoiceNo::::::::;" + invoice);
			cnbean = safeeninvoicegenerationservice.printCNPrintView(invoice);
			String payerForIndiaBankDetails = safeeninvoicegenerationservice.checkPayerSINForIndiaBankDetails(invoice);
			obj.addObject("phcInvoiceList", cnbean);
			obj.addObject("payerIndia", payerForIndiaBankDetails);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return obj;

	}

	@RequestMapping("/deleteInvoice")
	public @ResponseBody SafeenInvoiceGenerationResultBean deleteInvoice(@RequestParam("phcInvoiceNo") String phcInvoiceNo, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		SafeenInvoiceGenerationResultBean resultBean = new SafeenInvoiceGenerationResultBean();
		try {
			boolean flag = safeeninvoicegenerationservice.deleteInvoice(phcInvoiceNo);
			resultBean.setSuccess(flag);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;

	}
	

	@RequestMapping("/deleteSINInvoice")
	public @ResponseBody SafeenInvoiceGenerationResultBean deleteSINInvoice(@RequestParam("phcInvoiceNo") String phcInvoiceNo, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		SafeenInvoiceGenerationResultBean resultBean = new SafeenInvoiceGenerationResultBean();
		try {
			boolean flag = safeeninvoicegenerationservice.deleteSINInvoice(phcInvoiceNo);
			resultBean.setSuccess(flag);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;

	}
	
	@RequestMapping("/getExchangeRateWithDate")
	public @ResponseBody SafeenInvoiceGenerationInvoiceBean getExchangeRate(@RequestParam("date") String date) throws Exception {
		SafeenInvoiceGenerationInvoiceBean resultBean = new SafeenInvoiceGenerationInvoiceBean();
		try {
			resultBean = safeeninvoicegenerationservice.getExchangeRate(date);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;

	}
	
	@RequestMapping("/getVatTypeList")
	public @ResponseBody List<CommonUtilityBean> getVatTypeList() throws CustomException {
		List<CommonUtilityBean> getVatTypeList = new ArrayList<>();
		try {
			getVatTypeList = safeeninvoicegenerationservice.getVatTypeList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return getVatTypeList;
	}
	
	@RequestMapping("/getVatAccountListInv")
	public @ResponseBody List<CommonUtilityBean> getVatAccountListInv() throws CustomException {
		List<CommonUtilityBean> getVatTypeList = new ArrayList<>();
		try {
			getVatTypeList = safeeninvoicegenerationservice.getVatAccountListInv();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return getVatTypeList;
	}
	
	@RequestMapping("/getVatPercList")
	public @ResponseBody List<CommonUtilityBean> getVatPercList() throws CustomException {
		List<CommonUtilityBean> getVatPercList = new ArrayList<>();
		try {
			getVatPercList = safeeninvoicegenerationservice.getVatPercList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return getVatPercList;
	}
	
	@RequestMapping("/getVesselList")
	public @ResponseBody List<CommonUtilityBean> getSafeenVessel() throws CustomException {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = safeeninvoicegenerationservice.getSafeenVessel();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	@RequestMapping("/voyageList")
	public @ResponseBody List getVoyageList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = safeeninvoicegenerationservice.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}
	
	@RequestMapping("/portList")
	public @ResponseBody List getPortList(@RequestParam("voyage") String voyage) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = safeeninvoicegenerationservice.getPortList(voyage);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}
	
	@RequestMapping("/searchPHCInvoiceDtl")
//	public @ResponseBody SafeenInvoiceGenerationResultBean searchportDtl(@RequestParam("params") String params) throws Exception {
	public @ResponseBody SafeenInvoiceGenerationResultBean searchportDtl(@RequestBody SafeenInvoiceGenerationInvoiceBean invoiceBean) {
		SafeenInvoiceGenerationResultBean objPHCInvoiceNewResultBean = new SafeenInvoiceGenerationResultBean();
		try {
			SafeenInvoiceGenerationBean invoiceBean1 = new SafeenInvoiceGenerationBean();
//			String[] parts = params.split(",");
//			String vessel = parts[0];
//			String voyage = parts[1];
//			String pol = parts[2];
//			String pod = parts[3];
			invoiceBean1.setVessel(invoiceBean.getVesselid());
			invoiceBean1.setVoyage(invoiceBean.getVoyage());
			invoiceBean1.setPol(invoiceBean.getPol());
			invoiceBean1.setPod(invoiceBean.getPod());

			objPHCInvoiceNewResultBean.setViewList(safeeninvoicegenerationservice.searchportDtl(invoiceBean1));
			objPHCInvoiceNewResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3785", "", "SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objPHCInvoiceNewResultBean;
	}
	
	
	@RequestMapping("/ExportExcel")
	//public @ResponseBody SafeenInvoiceGenerationResultBean getExcelReportExportList(@RequestParam("params") String params, HttpServletRequest request,HttpServletResponse response) throws CustomException {
	public @ResponseBody SafeenInvoiceGenerationResultBean getExcelReportExportList(@RequestBody SafeenInvoiceGenerationInvoiceBean invoiceBean) {
	SafeenInvoiceGenerationResultBean bean = new SafeenInvoiceGenerationResultBean();
        try {
			SafeenInvoiceGenerationBean invoiceBean1 = new SafeenInvoiceGenerationBean();
			System.out.println("List Of  fee excel");
//			String[] parts = params.split(",");
//			String vessel = parts[0];
//			String voyage = parts[1];
//			String pol = parts[2];
//			String pod = parts[3];
			invoiceBean1.setVessel(invoiceBean.getVesselid());
			invoiceBean1.setVoyage(invoiceBean.getVoyage());
			invoiceBean1.setPol(invoiceBean.getPol());
			invoiceBean1.setPod(invoiceBean.getPod());

			bean.setViewList(safeeninvoicegenerationservice.searchportDtl(invoiceBean1));

			safeeninvoicegenerationservice.excellExport(bean, invoiceBean1,ConfigurationProps.exportFilesPath);

			bean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3785", "", "EXPORTEXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return bean;
	}
	
	
	
}


