
package com.feedertech.salesmktg.quotation;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.FileNameUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.mloWiseQuotation.MLOWiseQuotationBean;
import com.feedertech.salesmktg.mloWiseQuotation.MLOWiseQuotationService;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqService;

@Controller
@RequestMapping(value = "app/Quotation")
public class QuotationController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(QuotationController.class);

	@Autowired
	QuotationService objQuotationService;
	
	@Autowired
	private CustomerRateReqService objCustomerRateReqService;

	@Autowired
	MLOWiseQuotationService objMLOWiseQuotationService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody QuotationResultBean getQuotationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		QuotationResultBean quotationResultBean = new QuotationResultBean();		
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getQuotationList(limit, offset));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		return quotationResultBean;
	}

	@RequestMapping("/handsonData")
	public @ResponseBody QuotationResultBean getDropDownValue() throws CustomException {
		QuotationResultBean bQuotationResultBean = new QuotationResultBean();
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
	public @ResponseBody QuotationResultBean getMloMaster() throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getMloMaster());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/getCustomerMaster")
	public @ResponseBody QuotationResultBean getCustomerMaster() throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getCustomerMaster());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}

	@RequestMapping("/getMloMasterAll")
	public @ResponseBody QuotationResultBean getMloMasterAll() throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		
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
	public @ResponseBody QuotationResultBean getPayementCenter() throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();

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
	public @ResponseBody QuotationResultBean getPort() throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		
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
	public @ResponseBody QuotationResultBean getPayerFromPort(@RequestBody QuotationBean bean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		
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
	public @ResponseBody QuotationResultBean getQuotation(@RequestParam String quotation) throws CustomException {
		
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getQuotation(quotation));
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
	public @ResponseBody List getPayerForQuotation(@RequestBody QuotationBean bean) throws CustomException {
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
	public @ResponseBody QuotationResultBean searchQuoation(@RequestBody QuotationBean quotationBean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.searchQuoation(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	
	
	@RequestMapping(value = "/validSearchQuoation", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean validSearchQuoation(@RequestBody QuotationBean quotationBean) throws CustomException {
	QuotationResultBean quotationResultBean = new QuotationResultBean();

	try {
		quotationResultBean.setlQuotationBean(objQuotationService.validSearchQuoation(quotationBean));
		quotationResultBean.setSuccess(true);
	} catch (Exception e) {
		//LOGGER.error("Error", e);
		throw new CustomException();
	}

	return quotationResultBean;

}

	@RequestMapping(value = "/selectQuoation", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean selectQuoation(@RequestBody QuotationBean quotationBean) {
		QuotationResultBean quotationResultBean = new QuotationResultBean();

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
	public @ResponseBody QuotationResultBean saveQuotation(@RequestBody QuotationBean quotationBean) {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		boolean payerLinkwithMLOCheck = false;
		int count = 0;
		int custCount = 0;
		String alert = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			ArrayList tableData = quotationBean.getCharges();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
				for (int j = 0; j < chargesDetails.size(); j++) {
					String pol = "";
					String pod = "";
					String fpod = "";
					String payer = "";
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					pol = (String) objchargesDetails.get("pol");
					pod = (String) objchargesDetails.get("pod");
					fpod = (String) objchargesDetails.get("fpod");
					payer = (String) objchargesDetails.get("payer");
					payerLinkwithMLOCheck = objQuotationService.checkPayerLinkStatus(quotationBean.getMloCode(), payer, pol, pod);
					if (!payerLinkwithMLOCheck) {
						break;
					}
				}
			}

			count = objCustomerRateReqService.getcentralizedmlo(quotationBean.getMloCode());

			if (count != 0) {
				custCount = objCustomerRateReqService.getcentralizedUser(userDetails.getUserId());

				if (custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}

			if (payerLinkwithMLOCheck && alert.isEmpty()) {
				// System.out.println(quotationBean.getFilearr().length);
				quotationResultBean.setlQuotationBean(objQuotationService.saveQuotationHeader(quotationBean));
				quotationResultBean.setSuccess(true);
				// UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String html = quotationResultBean.getlQuotationBean().get(0).getCompareRQ();
				System.out.println(html);
				if (html != null && !html.isEmpty()) {

					objCustomerRateReqService.rateRequestMail(html);

				}
			} else {
				quotationResultBean.setSuccess(false);
				if(!payerLinkwithMLOCheck) {
					quotationResultBean.setMessage("Payer is not Linked in Customer master for the port pair. ");
				}else {
					quotationResultBean.setMessage(alert);
				}
			}
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save quotation. " + e.getMessage());

		}
		return quotationResultBean;
	}
 

	@RequestMapping(value = "/createnewQuote", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean saveQuotation(@RequestBody QuotationResultBean quotationBean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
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
	public @ResponseBody QuotationResultBean ectendQuotation(@RequestBody QuotationResultBean quotationBean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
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
	public @ResponseBody QuotationResultBean updateQuotation(@RequestBody QuotationBean quotationBean)  {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		int count = 0;
		int custCount = 0;
		String alert = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			
			count = objCustomerRateReqService.getcentralizedmlo(quotationBean.getMloCode());

			if (count != 0) {
				custCount = objCustomerRateReqService.getcentralizedUser(userId);

				if (custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}
			
			if(alert.isEmpty()) {

			quotationResultBean.setlQuotationBean(objQuotationService.updateQuotationHeader(quotationBean));
			quotationResultBean.setSuccess(true);
			String html= quotationResultBean.getlQuotationBean().get(0).getCompareRQ();
			System.out.println(html);
			if(html!=null && !html.isEmpty()){
				objCustomerRateReqService.rateRequestMail(html);
			}
			}else {
				quotationResultBean.setSuccess(false);
				quotationResultBean.setMessage(alert);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save quotation. " + e.getMessage());

		}
		return quotationResultBean;
	}

	@RequestMapping("/getQuotationDetails")
	public @ResponseBody QuotationResultBean getQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		QuotationResultBean quotationResultBean = new QuotationResultBean();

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
	public @ResponseBody QuotationResultBean editQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.editQuotationSummary(quotationNo));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	@RequestMapping("/saveAsQuotDetails")
	public @ResponseBody QuotationResultBean saveAsQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		QuotationResultBean quotationResultBean = new QuotationResultBean();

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

	@RequestMapping("/uploadfile")
	public @ResponseBody QuotationResultBean uploadFile(MultipartFile file) throws CustomException {
		QuotationResultBean objQuotationResultBean = new QuotationResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {

					String msg = objQuotationService.uploadFile(file);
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
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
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


	@RequestMapping("/bulkuploadfileNewCRR")
	public @ResponseBody QuotationResultBean bulkuploadfileNewCRR(MultipartFile file, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean = new QuotationResultBean();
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

		List<QuotationBean> objQuotationBean = new ArrayList<>();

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
	public @ResponseBody QuotationResultBean getPerviousQuotation(@RequestBody QuotationBean bean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setLdata(objQuotationService.getPerviousQuotation(bean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;
	}

	@RequestMapping("/sendMail")
	public @ResponseBody QuotationResultBean sendMail(@RequestBody QuotationResultBean mailRequest, HttpServletRequest request) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		
		String quotationNo=mailRequest.getQuotationNo();

		try {
			String filepath = request.getServletContext().getRealPath("/assets");
			quotationResultBean.setSuccess(objQuotationService.sendMail(quotationNo,mailRequest.getEmails(), filepath));

		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return quotationResultBean;
	}
	@RequestMapping(value = "/rateCheck", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean rateCheck(@RequestBody QuotationBean quotationBean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.rateCheck(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3519", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return quotationResultBean;

	}
	@RequestMapping("/saveuploadfile")
	public @ResponseBody QuotationResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("quotation") String quotation, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean= new QuotationResultBean();
		String claim_id = "";
		String filepath = "";
		try {
			
			// ADDED BY SUNDAR FOR UNBEDGET CLAIM SIDE FILE INSERTIONS FROM MSA SCREEN
			
			claim_id = objQuotationService.claimIdCheck(quotation);
			
			if (claim_id != null && !claim_id.isEmpty()) {
				
				filepath = ConfigurationProps.exportFilesPath + "/" + claim_id;
				
			}else {
				
				filepath = ConfigurationProps.quotationFilesPath+"/"+quotation;
				
			}
			
			// END
			
			// The client-supplied name is never used as-is: it is stripped of any directory part and
			// of characters that break a download link, then used for BOTH the file on disk and the
			// name stored in the DB, so the two always match.
			String safeFileName = FileNameUtil.sanitize(file.getOriginalFilename());

			String path = filepath+"/"+ safeFileName;

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();

			objQuotationService.insertFiles(quotation, safeFileName,filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	@RequestMapping("/checkDuplicatQuot")
	public @ResponseBody QuotationResultBean checkDuplicatQuot(@RequestBody QuotationBean quotationBean) throws CustomException {
		QuotationResultBean bQuotationResultBean = new QuotationResultBean();
		try {
			bQuotationResultBean =objQuotationService.checkDuplicatQuot(quotationBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bQuotationResultBean;
	}
	
	@RequestMapping("/excelexport")
	public @ResponseBody void jvvspendinginvoice(@RequestBody QuotationBean quotationBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objQuotationService.generateExcel(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	
	@RequestMapping("/excelexportTHC")
	public @ResponseBody void jvvspendinginvoice1(@RequestBody QuotationBean quotationBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objQuotationService.generateExcelThc(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	@RequestMapping("/excelexportCRR")
	public @ResponseBody void excelexportCRR(@RequestBody QuotationBean quotationBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
		objQuotationService.generateExcelCRR(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());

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
	public @ResponseBody QuotationResultBean getSlot() throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		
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
	public @ResponseBody QuotationResultBean tradeNotice(@RequestBody TradeNotice tradeNotice, HttpServletRequest request) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		
		try {
			quotationResultBean=objQuotationService.tradeNotice(tradeNotice,request);
		 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}
	
	
	@RequestMapping("/tradeNoticeDraft")
	public @ResponseBody QuotationResultBean tradeNoticeDraft(@RequestBody TradeNotice tradeNotice, HttpServletRequest request) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		
		try {
			quotationResultBean=objQuotationService.tradeNoticeDraft(tradeNotice,request);
		 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}
	
	
	@RequestMapping("/tradeNotice1")
	public @ResponseBody QuotationResultBean tradeNotice1(@RequestBody TradeNotice tradeNotice, HttpServletRequest request) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		
		try {
			quotationResultBean=objQuotationService.tradeNotice1(tradeNotice,request);
		 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}

	@RequestMapping("/getTradeNoiceDraft")
	public @ResponseBody QuotationResultBean getTradeNoticeDraft() {
		QuotationResultBean quotationResultBean = new QuotationResultBean();		
		try {
			quotationResultBean.setTradeNotice(objQuotationService.getTradeNoticeDraft());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/getTradeNoice")
	public @ResponseBody QuotationResultBean getTradeNotice() {
		QuotationResultBean quotationResultBean = new QuotationResultBean();		
		try {
			quotationResultBean.setTradeNotice(objQuotationService.getTradeNotice());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/excelexportAll")
	public @ResponseBody void excelexportAll(@RequestBody QuotationBean quotationBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objQuotationService.excelExportAll(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	@RequestMapping("/saveExcel")
	public @ResponseBody void saveExcel(@RequestBody QuotationBean quotationBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objQuotationService.saveExcel(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	@RequestMapping("/popupcontrolctrl")
	public @ResponseBody QuotationResultBean popupcontrolctrl(@RequestBody QuotationBean quotationBean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();		
		try {
			quotationResultBean =objQuotationService.popupcontrolctrl(quotationBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/getRateRequests")
	public @ResponseBody List<Map<String, Object>> getRateRequests() throws CustomException {
	    List<Map<String, Object>> selectivityDropdownList = new ArrayList<>();
	    try {
	        selectivityDropdownList = objQuotationService.getRateRequestsDropdownList();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return selectivityDropdownList;
	}
	
	@RequestMapping(value = "/getQuotationHistory", method = RequestMethod.POST)
    public @ResponseBody QuotationResultBean getQuotationHistory(@RequestBody String quotationNo) {
        QuotationResultBean resultBean = new QuotationResultBean();
        try {
            List<Map<String, Object>> historyList = objQuotationService.getQuotationHistory(quotationNo);
            resultBean.setHistoryList(historyList); // Ensure QuotationResultBean has this property/setter
            resultBean.setSuccess(true);
        } catch (Exception e) {
            resultBean.setSuccess(false);
            resultBean.setMessage("Error fetching quotation history.");
        }
        return resultBean;
    }
}
