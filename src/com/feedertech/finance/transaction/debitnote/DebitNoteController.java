package com.feedertech.finance.transaction.debitnote;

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
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceService;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/debitnote")
public class DebitNoteController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(DebitNoteController.class);
	@Autowired
	private DebitNoteService debitNoteService;

	@Autowired
	GeneralInvoiceService objGeneralInvoiceService;
	
	@SuppressWarnings("unchecked")
	@RequestMapping("/list")
	public @ResponseBody DebitNoteResultBean getDebitNoteList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException, InterruptedException {
		DebitNoteResultBean objDebitNoteResultBean = new DebitNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (offset < 5000) {
			try {
				String companyCode = userDetails.getCompanyCode();
				String userId = userDetails.getUserId();
				objDebitNoteResultBean.setlDebitNoteBean(debitNoteService.getDebitNoteList(limit, offset, formCode, userId));
				objDebitNoteResultBean.setPayerList(objGeneralInvoiceService.getpayerList());
				objDebitNoteResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objDebitNoteResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteDebitNote(@RequestBody String debitNoteNo) throws Exception {
		boolean isDeleted = false;
		isDeleted = debitNoteService.deleteDebitNote(debitNoteNo);
		return isDeleted;
	}

	@RequestMapping("/getAccountHead")
	public @ResponseBody List<DebitNoteBean> getAccountHead() {
		List<DebitNoteBean> objDebitNoteBean = null;
		objDebitNoteBean = debitNoteService.getAccountHead();

		return objDebitNoteBean;
	}

	@RequestMapping("/getInvoiceNo")
	public @ResponseBody List<DebitNoteBean> getInvoiceNo(@RequestParam("acctHeadCode") String sVoyageCode) {
		List<DebitNoteBean> lInvoiceNoList = null;
		lInvoiceNoList = debitNoteService.getInvoiceNoList(sVoyageCode);

		return lInvoiceNoList;
	}

	@RequestMapping("/getCompany")
	public @ResponseBody List getCompanyList() throws CustomException {
		List sInvoice = new ArrayList();
		try {
			sInvoice = debitNoteService.getCompanyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sInvoice;
	}

	@RequestMapping("/save")
	public @ResponseBody DebitNoteResultBean saveDebitNoteData(@RequestBody DebitNoteBean objDebitNoteBean) throws CustomException {
		DebitNoteResultBean objDebitNoteResultBean = new DebitNoteResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objDebitNoteResultBean=debitNoteService.saveDebitNoteData(objDebitNoteBean, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return objDebitNoteResultBean;
	}

	@RequestMapping("/getDebitNoteForEdit")
	public @ResponseBody DebitNoteBean getDebitNoteForEdit(@RequestParam("debitNoteNo") String debitNoteNo) throws CustomException {
		DebitNoteBean debitNoteBean = new DebitNoteBean();
		try {
			debitNoteBean = debitNoteService.getDebitNoteForEdit(debitNoteNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return debitNoteBean;
	}

	@RequestMapping("/getDebitNoteForview")
	public @ResponseBody DebitNoteBean getDebitNoteForview(@RequestParam("debitNoteNo") String debitNoteNo) throws CustomException {
		DebitNoteBean debitNoteBean = new DebitNoteBean();
		try {
			debitNoteBean = debitNoteService.getDebitNoteForView(debitNoteNo);

		} catch (Exception e) {
			System.out.println("Error");
			e.printStackTrace();
			throw new CustomException();
		}

		return debitNoteBean;
	}

	@RequestMapping("/update")
	public @ResponseBody boolean updateDebitAcct(@RequestBody DebitNoteBean objDebitNoteBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isSuccess = false;
		try {
			isSuccess = debitNoteService.updateDebitAcct(objDebitNoteBean, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/print")
	public ModelAndView printDebitNote(@RequestParam("debitNoteNo") String debitNoteNo) throws Exception {
		ModelAndView obj = null;
		boolean hapGroupInvoice = false;
		String invoiceNo="";
		try {
			hapGroupInvoice = objGeneralInvoiceService.checkHAPGroupInvoice(debitNoteNo);
			if (hapGroupInvoice) {
				invoiceNo  = objGeneralInvoiceService.getMaerskGroupInvoiceNo(debitNoteNo);
				obj = new ModelAndView("finance/transaction/print/printDebitNoteBothMaersk");
				DebitNoteBean debitNoteBean = new DebitNoteBean();
				DebitNoteBean voyageVesselBean = new DebitNoteBean();
				debitNoteBean = debitNoteService.getDebitNoteForView(debitNoteNo);
				voyageVesselBean = debitNoteService.getVesselVoyageWithInvoiceNew(invoiceNo);
				List<SlotMessageDtlBean> slotmessageList = debitNoteService.slotmessageListNew(debitNoteNo);
				debitNoteBean.setOfRefNo(voyageVesselBean.getOfRefNo());
				obj.addObject("debitNodeList", debitNoteBean);
				obj.addObject("vatExist", debitNoteBean.getVatExist());
				obj.addObject("vesselVoyageWithInvoiceNo", voyageVesselBean);
				obj.addObject("containerList", slotmessageList);
			} else {
				obj = new ModelAndView("finance/transaction/print/printDebitNoteBoth");
				DebitNoteBean debitNoteBean = new DebitNoteBean();
				DebitNoteBean voyageVesselBean = new DebitNoteBean();
				debitNoteBean = debitNoteService.getDebitNoteForView(debitNoteNo);
				voyageVesselBean = debitNoteService.getVesselVoyageWithInvoice(debitNoteBean.getInvoiceNo());
				List<SlotMessageDtlBean> slotmessageList = debitNoteService.slotmessageList(debitNoteNo);
				debitNoteBean.setOfRefNo(voyageVesselBean.getOfRefNo());
				obj.addObject("debitNodeList", debitNoteBean);
				obj.addObject("vatExist", debitNoteBean.getVatExist());
				obj.addObject("vesselVoyageWithInvoiceNo", voyageVesselBean);
				obj.addObject("containerList", slotmessageList);
			}
		} catch (Exception e) {
			throw new CustomException();
		}

		return obj;
	}
	
	@RequestMapping("/bulkPrint")
	public ModelAndView bulkPrint(@RequestParam("creditNoteCodes") String creditNoteCode) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/transaction/BulkprintDebitNoteBoth");
		String[] screditCode = creditNoteCode.split(",");
		List result = new ArrayList();
		DebitNoteBean debitNoteBean = new DebitNoteBean();
		DebitNoteBean voyageVesselBean = new DebitNoteBean();
		for(String creditCode : screditCode){
		List alInvResultBean = new ArrayList();
		debitNoteBean = debitNoteService.getDebitNoteForView(creditCode);
		System.out.println("print list+" + debitNoteBean.getDebittables());
		voyageVesselBean = debitNoteService.getVesselVoyageWithInvoice(debitNoteBean.getInvoiceNo());
		List<SlotMessageDtlBean> slotmessageList = debitNoteService.slotmessageList(creditCode);
		debitNoteBean.setOfRefNo(voyageVesselBean.getOfRefNo());
		alInvResultBean.add(debitNoteBean);
		alInvResultBean.add(voyageVesselBean);
		alInvResultBean.add(slotmessageList);
		result.add(alInvResultBean);
		}
		
		obj.addObject("result", result);
	/*	obj.addObject("debitNodeList", debitNoteBean);
		obj.addObject("vesselVoyageWithInvoiceNo", voyageVesselBean);
		obj.addObject("containerList", slotmessageList);*/
	 System.out.println("obj final" +obj );
		return obj;
	}
	@RequestMapping("/sendMail")
	public @ResponseBody DebitNoteResultBean sendMail(@RequestParam("debitNoteNo") String debitNoteNo,@RequestParam("invoiceNo") String sInvoiceNo,
			 HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DebitNoteResultBean resultBean = new DebitNoteResultBean();
		boolean hapGroupInvoice = false;
		String invoiceNo="";
		
		hapGroupInvoice = objGeneralInvoiceService.checkHAPGroupInvoice(debitNoteNo);
		if (hapGroupInvoice) {
			invoiceNo  = objGeneralInvoiceService.getMaerskGroupInvoiceNo(debitNoteNo);
			resultBean = debitNoteService.sendMailForDebitNoteGroupInvoice(debitNoteNo, invoiceNo, userDetails, request, response);
		} else {
			resultBean = debitNoteService.sendMailForDebitNote(debitNoteNo, sInvoiceNo, userDetails, request, response);
		}
		return resultBean;
	}
	
//	@RequestMapping("/sendMail")
//	public @ResponseBody DebitNoteResultBean sendMail(@RequestParam("debitNoteNo") String debitNoteNo,@RequestParam("invoiceNo") String sInvoiceNo,
//			 HttpServletRequest request, HttpServletResponse response) throws Exception {
//		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		DebitNoteResultBean resultBean = new DebitNoteResultBean();
//
//		resultBean = debitNoteService.sendMailForDebitNote(debitNoteNo,sInvoiceNo, userDetails, request, response);
//
//		return resultBean;
//	}
	
	@RequestMapping(value = "/searchDebitNoteDtl", method = RequestMethod.POST)
	public @ResponseBody DebitNoteResultBean searchDebitNoteDtl(@RequestBody DebitNoteBean invoiceBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		DebitNoteResultBean invoiceResultBean = new DebitNoteResultBean();
		invoiceResultBean.setlDebitNoteBean(debitNoteService.searchDebitNoteDtl(invoiceBean,userId));
		invoiceResultBean.setSuccess(true);
		return invoiceResultBean;
	}
}
