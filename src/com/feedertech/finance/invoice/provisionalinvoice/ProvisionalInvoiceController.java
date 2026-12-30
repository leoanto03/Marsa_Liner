package com.feedertech.finance.invoice.provisionalinvoice;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/provisionalinvoice")
public class ProvisionalInvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ProvisionalInvoiceController.class);

	@Autowired
	ProvisionalInvoiceService objProvisionalInvoiceService;

	@RequestMapping("/list")
	public @ResponseBody ProvisionalInvoiceResulBean getGeneralInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws Exception {
		ProvisionalInvoiceResulBean objProvisionalInvoiceResulBean = new ProvisionalInvoiceResulBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objProvisionalInvoiceResulBean.setlProvisionalInvoiceList(objProvisionalInvoiceService.getProvisionalInvoiceList(limit, offset, formCode, userId));
		objProvisionalInvoiceResulBean.setSuccess(true);
		return objProvisionalInvoiceResulBean;
	}

	@RequestMapping("/getMloList")
	public @ResponseBody List<ProvisionalInvoiceBean> getMloMaster(@RequestParam("CustomerCode") String sCustomerCode,@RequestParam("pol") String sPol) throws CustomException {
		List<ProvisionalInvoiceBean> lMLOList = new ArrayList<ProvisionalInvoiceBean>();

		try {
			lMLOList = objProvisionalInvoiceService.getMloMaster(sCustomerCode,sPol);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lMLOList;
	}

	@RequestMapping("/getCompanyList")
	public @ResponseBody List<ProvisionalInvoiceBean> getCompanyList() throws CustomException {
		List<ProvisionalInvoiceBean> lCompanyList = new ArrayList<ProvisionalInvoiceBean>();

		try {
			lCompanyList = objProvisionalInvoiceService.getCompanyList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}

	@RequestMapping("/getCompanyCurrency")
	public @ResponseBody ProvisionalInvoiceBean getCompanyCurrency(@RequestParam("CompanyCode") String sCompanyCode) throws CustomException {
		String sCompanyCurrency = "";
		ProvisionalInvoiceBean objGeneralInvoiceBean = new ProvisionalInvoiceBean();
		try {
			sCompanyCurrency = objProvisionalInvoiceService.getCompanyCurrency(sCompanyCode);
			objGeneralInvoiceBean.setCurrencyCode(sCompanyCurrency);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objGeneralInvoiceBean;
	}

	@RequestMapping("/getCustomerList")
	public @ResponseBody List<ProvisionalInvoiceBean> getCustomerList() throws CustomException {
		List<ProvisionalInvoiceBean> lCustomerList = new ArrayList<ProvisionalInvoiceBean>();

		try {
			lCustomerList = objProvisionalInvoiceService.getCustomerList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCustomerList;
	}

	@RequestMapping("/getVesselList")
	public @ResponseBody List<ProvisionalInvoiceBean> getVesselList() throws CustomException {
		List<ProvisionalInvoiceBean> lVoyageVesselList = new ArrayList<ProvisionalInvoiceBean>();

		try {
			lVoyageVesselList = objProvisionalInvoiceService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lVoyageVesselList;
	}

	@RequestMapping("/getVoyageList")
	public @ResponseBody List<ProvisionalInvoiceBean> getVoyageList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		List<ProvisionalInvoiceBean> lVoyageVesselList = new ArrayList<ProvisionalInvoiceBean>();

		try {
			lVoyageVesselList = objProvisionalInvoiceService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lVoyageVesselList;
	}

	@RequestMapping("/getBlList")
	public @ResponseBody List<ProvisionalInvoiceBean> getBlList(@RequestParam("voyageCode") String sVoyageCode,@RequestParam("pol") String sPol,@RequestParam("customer") String sCustomer) throws CustomException {
		List<ProvisionalInvoiceBean> lBlList = new ArrayList<ProvisionalInvoiceBean>();

		try {
			lBlList = objProvisionalInvoiceService.getBlList(sVoyageCode,sPol,sCustomer);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBlList;
	}

	@RequestMapping("/getportList")
	public @ResponseBody List<ProvisionalInvoiceBean> getportList(@RequestParam("voyageCode") String sVoyageCode) throws CustomException {
		List<ProvisionalInvoiceBean> lPortList = new ArrayList<ProvisionalInvoiceBean>();

		try {
			lPortList = objProvisionalInvoiceService.getportList(sVoyageCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPortList;
	}

	@RequestMapping("/getAccountHeadList")
	public @ResponseBody List<ProvisionalInvoiceBean> getAccountHeadList() throws CustomException {
		List<ProvisionalInvoiceBean> lAccountHeadList = new ArrayList<ProvisionalInvoiceBean>();

		try {
			lAccountHeadList = objProvisionalInvoiceService.getAccountHeadList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAccountHeadList;
	}

	@RequestMapping("/save")
	public @ResponseBody boolean saveProvisionalInvoice(@RequestBody ProvisionalInvoiceBean objProvisionalInvoiceBean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objProvisionalInvoiceService.saveProvisionalInvoice(objProvisionalInvoiceBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/edit")
	public @ResponseBody ProvisionalInvoiceBean edit(@RequestParam("generalInvoiceNo") String provisionalInvoiceNo) throws CustomException {

		ProvisionalInvoiceBean objGeneralInvoiceBean = new ProvisionalInvoiceBean();

		objGeneralInvoiceBean = objProvisionalInvoiceService.edit(provisionalInvoiceNo);
		return objGeneralInvoiceBean;

	}

	@RequestMapping("/fetchDetailList")
	public @ResponseBody ProvisionalInvoiceBean fetchDetailList(@RequestParam("bl") String sBlno) throws CustomException {

		ProvisionalInvoiceBean objGeneralInvoiceBean = new ProvisionalInvoiceBean();

		objGeneralInvoiceBean = objProvisionalInvoiceService.fetchDetailList(sBlno);
		return objGeneralInvoiceBean;

	}
	
	@RequestMapping("/update")
	public @ResponseBody boolean updateProvisionalInvoice(@RequestBody ProvisionalInvoiceBean objGeneralInvoiceBean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objProvisionalInvoiceService.updateProvisionalInvoice(objGeneralInvoiceBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteGiData(@RequestParam("invoiceNo") String generalInvoiceNo) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objProvisionalInvoiceService.deletePRIData(generalInvoiceNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getProvisionalInvoiceView")
	public @ResponseBody PrintProvisionalInvoiceBean getProvisionalInvoiceView(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {

		PrintProvisionalInvoiceBean objProvInvBean = new PrintProvisionalInvoiceBean();

		objProvInvBean = objProvisionalInvoiceService.getProvisionalInvoiceForView(invoiceNo);
		return objProvInvBean;

	}

	@RequestMapping("/print")
	public ModelAndView printGeneralInvoice(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/transaction/print/printProvisionalInvoiceBoth");

		PrintProvisionalInvoiceBean objProvInvBean = new PrintProvisionalInvoiceBean();
		objProvInvBean = objProvisionalInvoiceService.getProvisionalInvoiceForView(invoiceNo);

		obj.addObject("provisionalInvoiceList", objProvInvBean);

		return obj;
	}


}
