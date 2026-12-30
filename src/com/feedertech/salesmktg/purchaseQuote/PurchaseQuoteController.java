package com.feedertech.salesmktg.purchaseQuote;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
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

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@Controller
@RequestMapping(value = "app/PurchaseQuote")
public class PurchaseQuoteController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PurchaseQuoteController.class);

	@Autowired
	PurchaseQuoteService objQuotationService;

	@RequestMapping(value = "/getQuotation", method = RequestMethod.GET)
	public @ResponseBody PurchaseQuoteResultBean getQuotation(@RequestParam String quotation) throws CustomException {
		System.out.println(quotation);
		PurchaseQuoteResultBean quotationResultBean = new PurchaseQuoteResultBean();
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getQuotation(quotation));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;

	}

	@RequestMapping("/excelexport")
	public @ResponseBody void getMlowiseQuotationSubmit(@RequestBody PurchaseQuoteBean lPurchaseQuoteBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objQuotationService.quotationReportSubmitExpotExcel(lPurchaseQuoteBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}

	@RequestMapping("/list")
	public @ResponseBody PurchaseQuoteResultBean getQuotationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		PurchaseQuoteResultBean quotationResultBean = new PurchaseQuoteResultBean();
		System.out.println(new Date());
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getQuotationList(limit, offset));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return quotationResultBean;
	}

	@RequestMapping("/handsonData")
	public @ResponseBody PurchaseQuoteResultBean getDropDownValue() throws CustomException {
		PurchaseQuoteResultBean bQuotationResultBean = new PurchaseQuoteResultBean();
		try {
			bQuotationResultBean.setLdata(objQuotationService.getDropDownValue());
			bQuotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bQuotationResultBean;
	}

	@RequestMapping("/getMloMaster")
	public @ResponseBody PurchaseQuoteResultBean getMloMaster() throws CustomException {
		PurchaseQuoteResultBean quotationResultBean = new PurchaseQuoteResultBean();
		System.out.println(new Date());
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getMloMaster());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return quotationResultBean;
	}

	@RequestMapping("/getSurcharge")
	public @ResponseBody List getSurcharge() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = objQuotationService.getSurcharge();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/getContainer")
	public @ResponseBody List getContainer() throws CustomException {
		List scontainer = new ArrayList();

		try {
			scontainer = objQuotationService.getContainer();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return scontainer;
	}

	@RequestMapping(value = "/searchQuoation", method = RequestMethod.POST)
	public @ResponseBody PurchaseQuoteResultBean searchQuoation(@RequestBody PurchaseQuoteBean quotationBean) throws CustomException {
		PurchaseQuoteResultBean quotationResultBean = new PurchaseQuoteResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.searchQuoation(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping(value = "/saveQuotation", method = RequestMethod.POST)
	public @ResponseBody PurchaseQuoteResultBean saveQuotation(@RequestBody PurchaseQuoteBean quotationBean) {
		PurchaseQuoteResultBean quotationResultBean = new PurchaseQuoteResultBean();
		try {

			quotationResultBean.setlQuotationBean(objQuotationService.saveQuotationHeader(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage(" Unable to save data "+ e.getMessage());
		}
		return quotationResultBean;
	}

	@RequestMapping(value = "/updateQuotation", method = RequestMethod.POST)
	public @ResponseBody PurchaseQuoteResultBean updateQuotation(@RequestBody PurchaseQuoteBean quotationBean) {
		PurchaseQuoteResultBean quotationResultBean = new PurchaseQuoteResultBean();
		try {

			quotationResultBean.setlQuotationBean(objQuotationService.updateQuotationHeader(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage(" Unable to save data "+ e.getMessage());
		
		}
		return quotationResultBean;
	}

	@RequestMapping("/editQuotationDetails")
	public @ResponseBody PurchaseQuoteResultBean editQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		PurchaseQuoteResultBean quotationResultBean = new PurchaseQuoteResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.editQuotationSummary(quotationNo, "edit"));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping("/viewQuotationDetails")
	public @ResponseBody PurchaseQuoteResultBean viewQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		PurchaseQuoteResultBean quotationResultBean = new PurchaseQuoteResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.editQuotationSummary(quotationNo, "view"));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	

	@RequestMapping("/copyQuotationDetails")
	public @ResponseBody PurchaseQuoteResultBean copyQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		PurchaseQuoteResultBean quotationResultBean = new PurchaseQuoteResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.editQuotationSummary(quotationNo, "copy"));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping("/getSurchargeDefault")
	public @ResponseBody List getSurchargeDefault() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = objQuotationService.getSurchargeDefault();
			System.out.println(lSurcharge.toString());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/getSurchargeNOTDefault")
	public @ResponseBody List getSurchargeNOTDefault() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = objQuotationService.getSurchargeNOTDefault();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/print")
	public ModelAndView print(@RequestParam("quotationNo") String quotationNo) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("salesmarketing/pricing/purchaseQuote/purchaseQuotePrint");

		List<PurchaseQuoteBean> objQuotationBean = new ArrayList<PurchaseQuoteBean>();

		objQuotationBean = objQuotationService.editQuotationSummary(quotationNo, "view");

		obj.addObject("lQuotationobj", objQuotationBean);
		obj.addObject("userName", userName);

		return obj;
	}

	@RequestMapping("/deleteQuotation")
	public @ResponseBody boolean deleteQuotation(@RequestBody String quotationNo) throws CustomException {
		boolean delete = false;
		try {
			objQuotationService.deleteQuotation(quotationNo);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}

	@RequestMapping("/sendMail")
	public @ResponseBody PurchaseQuoteResultBean sendMail(@RequestBody String quotationNo, HttpServletRequest request) throws CustomException {
		PurchaseQuoteResultBean quotationResultBean = new PurchaseQuoteResultBean();

		try {
			String filepath = request.getServletContext().getRealPath("/assets");
			quotationResultBean.setSuccess(objQuotationService.sendMail(quotationNo));

		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return quotationResultBean;
	}
	
	@RequestMapping("/bulkuploadfile")
	public @ResponseBody QuotationResultBean bulkuploadfile(MultipartFile file, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean = new QuotationResultBean();
		try {
			String msg = "Not a valid file format";
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toUpperCase().endsWith("XLS") || fileName.toUpperCase().endsWith("XLSX")) {

					msg = objQuotationService.bulkUploadFile(file);
					if (msg.contains("Excel file uploaded successfully")) {
						objQuotationResultBean.setSuccess(true);
						objQuotationResultBean.setMessage(msg);
					} else {
						objQuotationResultBean.setSuccess(false);
						objQuotationResultBean.setMessage(msg);
					}

				} else {
					objQuotationResultBean.setSuccess(false);
					objQuotationResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objQuotationResultBean.setSuccess(false);
			}
			writeExcel(msg, ConfigurationProps.exportFilesPath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	private void writeExcel(String alert, String path) {
		String l_str_file_out = path + "/purchaseuploadresult.txt";
		FileOutputStream fileOut = null;
		
		try {
			File file = new File(l_str_file_out);

			// if file doesnt exists, then create it
			if (!file.exists()) {
				file.createNewFile();
			}

			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(alert);
			bw.close();

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	@RequestMapping("/quotfrompurSummary")
	public @ResponseBody PurchaseQuoteResultBean quotfrompurSummary(@RequestBody String quotationNo) throws CustomException {

		PurchaseQuoteResultBean quotationResultBean = new PurchaseQuoteResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.quotfrompurSummary(quotationNo));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	
	@RequestMapping(value = "/getExchangeRate", method = RequestMethod.POST)
	public @ResponseBody PurchaseQuoteResultBean getExchangeRate(@RequestBody String currency) throws CustomException {
		 
		PurchaseQuoteResultBean quotationResultBean = new PurchaseQuoteResultBean();
		try {
			quotationResultBean.setCode(String.valueOf((objQuotationService.getExchangerate(currency.toUpperCase()))));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;

	}
	

	@RequestMapping("/ckeckEstimateDone")
	public @ResponseBody PurchaseQuoteResultBean ckeckEstimateDone(@RequestBody String quotationNo) throws CustomException {
		PurchaseQuoteResultBean purchaseQuoteResultBean = new PurchaseQuoteResultBean();
		
		try {
			purchaseQuoteResultBean = objQuotationService.ckeckEstimateDone(quotationNo);
			purchaseQuoteResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return purchaseQuoteResultBean;
	}
	
	
	@RequestMapping("/sendMailForRequest")
	public @ResponseBody PurchaseQuoteResultBean sendMailForRequest(@RequestBody String qutNumber,HttpServletRequest request) throws CustomException {
		PurchaseQuoteResultBean purchaseQuoteResultBean = new PurchaseQuoteResultBean();
		
		try {
			purchaseQuoteResultBean = objQuotationService.sendMailForRequest(qutNumber,request);
			purchaseQuoteResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return purchaseQuoteResultBean;
	}
	
	
//	@RequestMapping(value = "/editRequestapprove")
//	public ModelAndView  editRequestapprove(@RequestParam ("id") String quotationNo,HttpServletRequest request) {
//		
//		PurchaseQuoteResultBean purchaseQuoteResultBean = new PurchaseQuoteResultBean();
//		boolean isSuccess = false;
//		ModelAndView obj = null;
//
//		try {
//
//			purchaseQuoteResultBean = objQuotationService.editRequestapprove(quotationNo,request);
//			purchaseQuoteResultBean.setSuccess(true);
//			
//			if(purchaseQuoteResultBean.getErrorMessage() == null){
//				
//				obj = new ModelAndView("finance/approvals/purchaseQuotationEditApprove");
//				obj.addObject("purchaseQuoteResultBean", purchaseQuoteResultBean);
//			}
//			else{
//				
//				obj = new ModelAndView("finance/approvals/purchaseQuotationEditAlreadyApprove");
//				obj.addObject("purchaseQuoteResultBean", purchaseQuoteResultBean);
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return obj;
//	
//	}
//	
//
//	@RequestMapping(value = "/editRequestreject")
//	public ModelAndView  editRequestreject(@RequestParam ("id") String quotationNo,HttpServletRequest request) {
//		
//		PurchaseQuoteResultBean purchaseQuoteResultBean = new PurchaseQuoteResultBean();
//		boolean isSuccess = false;
//		ModelAndView obj = null;
//
//		try {
//
//			purchaseQuoteResultBean = objQuotationService.editRequestreject(quotationNo,request);
//			purchaseQuoteResultBean.setSuccess(true);
//				
//				obj = new ModelAndView("finance/approvals/purchaseQuotationEditReject");
//				obj.addObject("purchaseQuoteResultBean", purchaseQuoteResultBean);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return obj;
//	
//	}
	
	
	
	@RequestMapping(value = "/editRequestapprove")
	public @ResponseBody PurchaseQuoteResultBean  editRequestapprove(@RequestParam ("quotation") String quotationNo,HttpServletRequest request) {
		
		PurchaseQuoteResultBean purchaseQuoteResultBean = new PurchaseQuoteResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;

		try {

			purchaseQuoteResultBean = objQuotationService.editRequestapprove(quotationNo,request);
			purchaseQuoteResultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return purchaseQuoteResultBean;
	
	}
	

	@RequestMapping(value = "/editRequestreject")
	public @ResponseBody PurchaseQuoteResultBean  editRequestreject(@RequestParam ("quotation") String quotationNo,HttpServletRequest request) {
		
		PurchaseQuoteResultBean purchaseQuoteResultBean = new PurchaseQuoteResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;

		try {

			purchaseQuoteResultBean = objQuotationService.editRequestreject(quotationNo,request);
			purchaseQuoteResultBean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return purchaseQuoteResultBean;
	
	}
	
	@RequestMapping("/checkRateForPortPair")
	public @ResponseBody boolean checkRateForPortPair(@RequestParam("qtNo") String qtNo, @RequestParam("pol") String pol,
			@RequestParam("pod") String pod,@RequestParam("chrg") String chrg) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objQuotationService.checkRateForPortPair(qtNo, pol, pod,chrg);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}
	
}
