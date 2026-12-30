
package com.feedertech.salesmktg.qtariff;

import com.feedertech.common.util.FileNameUtil;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

////import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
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
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;
import com.feedertech.salesmktg.mloWiseQuotation.MLOWiseQuotationBean;
import com.feedertech.salesmktg.mloWiseQuotation.MLOWiseQuotationService;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqService;

@Controller
@RequestMapping(value = "app/qTariff")
public class TariffController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(QuotationController.class);

	@Autowired
	TariffService objQuotationService;
	
	@Autowired
	private CustomerRateReqService objCustomerRateReqService;

	@Autowired
	MLOWiseQuotationService objMLOWiseQuotationService;

	@RequestMapping("/list")
	public @ResponseBody TariffResultBean getQuotationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		TariffResultBean quotationResultBean = new TariffResultBean();		
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getQuotationList(limit, offset));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/MRGlist")
	public @ResponseBody TariffResultBean getMRGList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		TariffResultBean quotationResultBean = new TariffResultBean();		
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getMRGList(limit, offset));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		return quotationResultBean;
	}

	@RequestMapping("/handsonData")
	public @ResponseBody TariffResultBean getDropDownValue() throws CustomException {
		TariffResultBean bQuotationResultBean = new TariffResultBean();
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
	public @ResponseBody TariffResultBean getMloMaster() throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();
		
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getMloMaster());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}

	@RequestMapping("/getMloMasterAll")
	public @ResponseBody TariffResultBean getMloMasterAll() throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();
		
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getMloMasterAll());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/getPayementCenter")
	public @ResponseBody TariffResultBean getPayementCenter() throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getPayementCenter());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;
	}

	@RequestMapping("/getPort")
	public @ResponseBody TariffResultBean getPort() throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();
		
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getPort());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}

	@RequestMapping("/getPayerFromPort")
	public @ResponseBody TariffResultBean getPayerFromPort(@RequestBody TariffBean bean) throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();
		
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getPayerFromPort(bean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}

	@RequestMapping(value = "/getQuotation", method = RequestMethod.GET)
	public @ResponseBody TariffResultBean getQuotation(@RequestParam String quotation) throws CustomException {
		
		TariffResultBean quotationResultBean = new TariffResultBean();
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getQuotation(quotation));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;

	}
	
	@RequestMapping(value = "/getMRG", method = RequestMethod.GET)
	public @ResponseBody TariffResultBean getMRG(@RequestParam String quotation) throws CustomException {
		
		TariffResultBean quotationResultBean = new TariffResultBean();
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getMRG(quotation));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;

	}

	private void writeExcel(String alert, String path) {
		String l_str_file_out = path + "/bulkuploadresult.txt";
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

	@RequestMapping("/getServicePort")
	public @ResponseBody List getServicePort(@RequestBody String service) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = objQuotationService.getServicePort(service);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/getPayerForMLO")
	public @ResponseBody List getPayerForMLO(@RequestBody String mlocode) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = objQuotationService.getPayer(mlocode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}
	
	@RequestMapping("/getPayerForQuotation")
	public @ResponseBody List getPayerForQuotation(@RequestBody TariffBean bean) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = objQuotationService.getPayer(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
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
	
	@RequestMapping("/portOrigin")
	public @ResponseBody List portListOri() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = objQuotationService.portListOri();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/getPayer")
	public @ResponseBody List getPayer() throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = objQuotationService.getPayer();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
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
	public @ResponseBody TariffResultBean searchQuoation(@RequestBody TariffBean quotationBean) throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.searchQuoation(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	
	@RequestMapping(value = "/searchMRG", method = RequestMethod.POST)
	public @ResponseBody TariffResultBean searchMRG(@RequestBody TariffBean quotationBean) throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.searchMRG(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping(value = "/selectQuoation", method = RequestMethod.POST)
	public @ResponseBody TariffResultBean selectQuoation(@RequestBody TariffBean quotationBean) {
		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.selectQuoation(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save quotation. " + e.getMessage());

		}

		return quotationResultBean;

	}

	@RequestMapping(value = "/saveQuotation", method = RequestMethod.POST)
	public @ResponseBody TariffResultBean saveQuotation(@RequestBody TariffBean quotationBean) {
		TariffResultBean quotationResultBean = new TariffResultBean();
		boolean payerLinkwithMLOCheck = false;
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.saveQuotationHeader(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save quotation. " + e.getMessage());

		}
		return quotationResultBean;
	}
	
	
	@RequestMapping(value = "/saveMrg", method = RequestMethod.POST)
	public @ResponseBody TariffResultBean saveMrg(@RequestBody TariffBean quotationBean) {
		TariffResultBean quotationResultBean = new TariffResultBean();
		boolean payerLinkwithMLOCheck = false;
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.saveMrgHeader(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save quotation. " + e.getMessage());

		}
		return quotationResultBean;
	}
	
	@RequestMapping(value = "/CheckMrg", method = RequestMethod.POST)
	public @ResponseBody TariffBean CheckMrg(@RequestBody TariffBean quotationBean) {
		try {
			return  objQuotationService.CheckMrg(quotationBean);
			//quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			TariffBean quotationResultBean = new TariffBean();

			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save MRG. " + e.getMessage());
			return quotationResultBean;

		}
	}
 

	@RequestMapping(value = "/createnewQuote", method = RequestMethod.POST)
	public @ResponseBody TariffResultBean saveQuotation(@RequestBody TariffResultBean quotationBean) throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();
		try {

			quotationResultBean.setMessage(objQuotationService.saveQuotationHeader(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			throw new CustomException();
		}
		return quotationResultBean;
	}

	@RequestMapping(value = "/extendQuote", method = RequestMethod.POST)
	public @ResponseBody TariffResultBean ectendQuotation(@RequestBody TariffResultBean quotationBean) throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();
		try {

			quotationResultBean.setMessage(objQuotationService.updateExtendQuot(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			throw new CustomException();
		}
		return quotationResultBean;
	}

	@RequestMapping(value = "/updateQuotation", method = RequestMethod.POST)
	public @ResponseBody TariffResultBean updateQuotation(@RequestBody TariffBean quotationBean)  {
		TariffResultBean quotationResultBean = new TariffResultBean();
		try {

			quotationResultBean.setlQuotationBean(objQuotationService.updateQuotationHeader(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save quotation. " + e.getMessage());

		}
		return quotationResultBean;
	}
	
	@RequestMapping(value = "/updateMRG", method = RequestMethod.POST)
	public @ResponseBody TariffResultBean updateMRG(@RequestBody TariffBean quotationBean)  {
		TariffResultBean quotationResultBean = new TariffResultBean();
		try {

			quotationResultBean.setlQuotationBean(objQuotationService.updateMRGHeader(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save quotation. " + e.getMessage());

		}
		return quotationResultBean;
	}

	@RequestMapping("/getQuotationDetails")
	public @ResponseBody TariffResultBean getQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getQuotationSummary(quotationNo));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping("/editQuotationDetails")
	public @ResponseBody TariffResultBean editQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.editQuotationSummary(quotationNo));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	
	@RequestMapping("/editMRGDetails")
	public @ResponseBody TariffResultBean editMRGDetails(@RequestBody String quotationNo) throws CustomException {

		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.editMRGSummary(quotationNo));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	
	@RequestMapping("/editCRRMRGDetails")
	public @ResponseBody TariffResultBean editCRRMRGDetails(@RequestBody TariffBean  CRRMRG) throws CustomException {
		
		String newPol = CRRMRG.getNewPol();
	    String newPod = CRRMRG.getNewPod();
	    String newValidFrom = CRRMRG.getNewValidFrom();
	    String newValidTo = CRRMRG.getNewValidTo();

		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.editCRRMRGSummary(newPol,newPod,newValidFrom,newValidTo));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	
	@RequestMapping("/saveAsQuotDetails")
	public @ResponseBody TariffResultBean saveAsQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.saveAsQuotationSummary(quotationNo));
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

	@RequestMapping("/deleteQuotation")
	public @ResponseBody boolean deleteQuotation(@RequestParam String quotationNo,@RequestParam String qppid) throws CustomException {
		boolean delete = false;
		try {
			objQuotationService.deleteQuotation(quotationNo,qppid);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
	
	
	@RequestMapping("/deleteMRG")
	public @ResponseBody boolean deleteMRG(@RequestParam String quotationNo,@RequestParam String qppid) throws CustomException {
		boolean delete = false;
		try {
			objQuotationService.deleteMRG(quotationNo,qppid);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}

	@RequestMapping("/uploadfile")
	public @ResponseBody TariffResultBean uploadFile(@RequestParam MultipartFile file, @RequestParam String actionFlag) throws CustomException {
		TariffResultBean objQuotationResultBean = new TariffResultBean();
		try {
			String msg = "Not a valid file format";
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toUpperCase().endsWith("XLS") || fileName.toUpperCase().endsWith("XLSX")) {

					msg = objQuotationService.uploadFile(file, actionFlag);
					if (msg.contains("Excel Saved Succesfully")) {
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

	@RequestMapping("/bulkuploadfile")
	public @ResponseBody TariffResultBean bulkuploadfile(MultipartFile file, HttpServletRequest request) throws CustomException {
		TariffResultBean objQuotationResultBean = new TariffResultBean();
		try {
			String msg = "Not a valid file format";
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toUpperCase().endsWith("XLS") || fileName.toUpperCase().endsWith("XLSX")) {

					msg = objQuotationService.bulkUploadFile(file);
					if (msg.contains("Excel Saved Succesfully")) {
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


	@RequestMapping("/bulkuploadfileNewCRR")
	public @ResponseBody TariffResultBean bulkuploadfileNewCRR(MultipartFile file, HttpServletRequest request) throws CustomException {
		TariffResultBean objQuotationResultBean = new TariffResultBean();
		try {
			String msg = "Not a valid file format";
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toUpperCase().endsWith("XLS") || fileName.toUpperCase().endsWith("XLSX")) {

					msg = objQuotationService.bulkUploadFileNewCRR(file);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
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
	
	@RequestMapping("/print")
	public ModelAndView print(@RequestParam("quotationNo") String quotationNo) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("salesmarketing/pricing/quotation/quotationPrint");

		List<TariffBean> objQuotationBean = new ArrayList<>();

		objQuotationBean = objQuotationService.getQuotationSummary(quotationNo);

		obj.addObject("lQuotationobj", objQuotationBean);
		obj.addObject("userName", userName);

		return obj;
	}
	

	@RequestMapping("/bulkprint")
	public ModelAndView bulkPrint(@RequestParam String quotationNo,@RequestParam String mloshtname,@RequestParam String validFrom,
			@RequestParam String pod,@RequestParam String pol,@RequestParam String mlo,
			@RequestParam String validTo,@RequestParam String payerCode,@RequestParam boolean isactive
			 ) throws Exception {
		
		MLOWiseQuotationBean bean=new MLOWiseQuotationBean();
		bean.setQuotationNo(quotationNo);	
		bean.setValidFrom(validFrom);
		bean.setPod(pod);
		bean.setPol(pol);
		bean.setMlo(mlo);
		bean.setValidTo(validTo);
		bean.setPayerCode(payerCode);
		bean.setIsactive(isactive);
		bean.setMlo(mloshtname);
		
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();

		List<MLOWiseQuotationBean> objMLOWiseQuotationBean = new ArrayList<>();

	
		obj = new ModelAndView("salesmarketing/pricing/quotation/quotationBulkPrint");
		objMLOWiseQuotationBean = objMLOWiseQuotationService.getMlowiseQuotation(bean);

		obj.addObject("lQuotationobj", objMLOWiseQuotationBean);
		obj.addObject("userName", userName);

		return obj;
	}

	@RequestMapping("/getPerviousQuotation")
	public @ResponseBody TariffResultBean getPerviousQuotation(@RequestBody TariffBean bean) throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			quotationResultBean.setLdata(objQuotationService.getPerviousQuotation(bean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;
	}

//	@RequestMapping("/sendMail")
//	public @ResponseBody TariffResultBean sendMail(@RequestBody String quotationNo, HttpServletRequest request) throws CustomException {
//		TariffResultBean quotationResultBean = new TariffResultBean();
//
//		try {
//			String filepath = request.getServletContext().getRealPath("/assets");
//			quotationResultBean.setSuccess(objQuotationService.sendMail(quotationNo, filepath));
//
//		} catch (Exception e) {
//			quotationResultBean.setSuccess(false);
//			//LOGGER.error("Error", e);
//			throw new CustomException();
//
//		}
//
//		return quotationResultBean;
//	}
	
	@RequestMapping("/sendTariffMail")
	public @ResponseBody TariffResultBean sendMail(@RequestBody TariffBean quotationBean, HttpServletRequest request) throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			objQuotationService.exportTariff(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());
			quotationResultBean.setSuccess(objQuotationService.sendTariffMail(quotationBean, ConfigurationProps.exportFilesPath+"/"+quotationBean.getFilename() ));

		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return quotationResultBean;
	}
	
	@RequestMapping(value = "/rateCheck", method = RequestMethod.POST)
	public @ResponseBody TariffResultBean rateCheck(@RequestBody TariffBean quotationBean) throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.rateCheck(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	@RequestMapping("/saveuploadfile")
	public @ResponseBody TariffResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("quotation") String quotation, HttpServletRequest request) throws CustomException {
		TariffResultBean objQuotationResultBean= new TariffResultBean();
		try {
			 
			String filepath = ConfigurationProps.quotationFilesPath+"/"+quotation;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			objQuotationService.insertFiles(quotation, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	@RequestMapping("/checkDuplicatQuot")
	public @ResponseBody TariffResultBean checkDuplicatQuot(@RequestBody TariffBean quotationBean) throws CustomException {
		TariffResultBean bQuotationResultBean = new TariffResultBean();
		try {
			bQuotationResultBean =objQuotationService.checkDuplicatQuot(quotationBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bQuotationResultBean;
	}
	
	@RequestMapping("/checkDuplicatMRG")
	public @ResponseBody TariffResultBean checkDuplicatMRG(@RequestBody TariffBean quotationBean) throws CustomException {
		TariffResultBean bQuotationResultBean = new TariffResultBean();
		try {
			bQuotationResultBean =objQuotationService.checkDuplicatMRG(quotationBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bQuotationResultBean;
	}
	
	@RequestMapping("/excelexport")
	public @ResponseBody void jvvspendinginvoice(@RequestBody TariffBean quotationBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objQuotationService.generateExcel(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	
	@RequestMapping("/excelexportTHC")
	public @ResponseBody void jvvspendinginvoice1(@RequestBody TariffBean quotationBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objQuotationService.generateExcelThc(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	@RequestMapping("/exportTariff")
	public @ResponseBody void exportTariff(@RequestBody TariffBean quotationBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
		objQuotationService.exportTariff(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	@RequestMapping("/verifyflag")
	public @ResponseBody boolean verifyflag(@RequestParam String quotationNo,@RequestParam String flag) throws CustomException {
		boolean delete = false;
		try {
			objQuotationService.verifyFlag(quotationNo, flag);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
	
	@RequestMapping("/getSlot")
	public @ResponseBody TariffResultBean getSlot() throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();
		
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getSlot());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/tradeNotice")
	public @ResponseBody TariffResultBean tradeNotice(@RequestBody TradeNotice tradeNotice, HttpServletRequest request) throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();
		
		try {
			quotationResultBean=objQuotationService.tradeNotice(tradeNotice,request);
		 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}
	
	
	@RequestMapping("/tradeNoticeDraft")
	public @ResponseBody TariffResultBean tradeNoticeDraft(@RequestBody TradeNotice tradeNotice, HttpServletRequest request) throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();
		
		try {
			quotationResultBean=objQuotationService.tradeNoticeDraft(tradeNotice,request);
		 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}
	
	
	@RequestMapping("/tradeNotice1")
	public @ResponseBody TariffResultBean tradeNotice1(@RequestBody TradeNotice tradeNotice, HttpServletRequest request) throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();
		
		try {
			quotationResultBean=objQuotationService.tradeNotice1(tradeNotice,request);
		 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/getTradeNoice")
	public @ResponseBody TariffResultBean getTradeNotice() {
		TariffResultBean quotationResultBean = new TariffResultBean();		
		try {
			quotationResultBean.setTradeNotice(objQuotationService.getTradeNotice());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/excelexportAll")
	public @ResponseBody void excelexportAll(@RequestBody TariffBean quotationBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objQuotationService.excelExportAll(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	
	
}
