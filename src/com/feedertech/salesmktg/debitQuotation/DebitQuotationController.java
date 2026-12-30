
package com.feedertech.salesmktg.debitQuotation;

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
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.mloWiseQuotation.MLOWiseQuotationBean;
import com.feedertech.salesmktg.mloWiseQuotation.MLOWiseQuotationService;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqService;

@Controller
@RequestMapping(value = "app/DebitQuotation")
public class DebitQuotationController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DebitQuotationController.class);

	@Autowired
	DebitQuotationService objQuotationService;
	
	@Autowired
	private CustomerRateReqService objCustomerRateReqService;

	@Autowired
	MLOWiseQuotationService objMLOWiseQuotationService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody DebitQuotationResultBean getQuotationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();		
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getQuotationList(limit, offset));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		return quotationResultBean;
	}

	@RequestMapping("/handsonData")
	public @ResponseBody DebitQuotationResultBean getDropDownValue() throws CustomException {
		DebitQuotationResultBean bQuotationResultBean = new DebitQuotationResultBean();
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
	public @ResponseBody DebitQuotationResultBean getMloMaster() throws CustomException {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();
		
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
	public @ResponseBody DebitQuotationResultBean getMloMasterAll() throws CustomException {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();
		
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
	public @ResponseBody DebitQuotationResultBean getPayementCenter() throws CustomException {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();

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
	public @ResponseBody DebitQuotationResultBean getPort() throws CustomException {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();
		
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
	public @ResponseBody DebitQuotationResultBean getPayerFromPort(@RequestBody DebitQuotationBean bean) throws CustomException {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();
		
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
	public @ResponseBody DebitQuotationResultBean getQuotation(@RequestParam String quotation) throws CustomException {
		
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();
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
	public @ResponseBody List getPayerForQuotation(@RequestBody DebitQuotationBean bean) throws CustomException {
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
	public @ResponseBody DebitQuotationResultBean searchQuoation(@RequestBody DebitQuotationBean quotationBean) throws CustomException {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.searchQuoation(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping(value = "/selectQuoation", method = RequestMethod.POST)
	public @ResponseBody DebitQuotationResultBean selectQuoation(@RequestBody DebitQuotationBean quotationBean) {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();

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
	public @ResponseBody DebitQuotationResultBean saveQuotation(@RequestBody DebitQuotationBean quotationBean) {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();
		try {
//System.out.println(quotationBean.getFilearr().length);
			quotationResultBean.setlQuotationBean(objQuotationService.saveQuotationHeader(quotationBean));
			quotationResultBean.setSuccess(true);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String html= quotationResultBean.getlQuotationBean().get(0).getCompareRQ();
			System.out.println(html);
			if(html!=null && !html.isEmpty()){
				
					objCustomerRateReqService.rateRequestMail(html);
				
				
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save quotation. " + e.getMessage());

		}
		return quotationResultBean;
	}
 

	@RequestMapping(value = "/createnewQuote", method = RequestMethod.POST)
	public @ResponseBody DebitQuotationResultBean saveQuotation(@RequestBody DebitQuotationResultBean quotationBean) throws CustomException {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();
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
	public @ResponseBody DebitQuotationResultBean ectendQuotation(@RequestBody DebitQuotationResultBean quotationBean) throws CustomException {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();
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
	public @ResponseBody DebitQuotationResultBean updateQuotation(@RequestBody DebitQuotationBean quotationBean)  {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();
		try {

			quotationResultBean.setlQuotationBean(objQuotationService.updateQuotationHeader(quotationBean));
			quotationResultBean.setSuccess(true);
			String html= quotationResultBean.getlQuotationBean().get(0).getCompareRQ();
			System.out.println(html);
			if(html!=null && !html.isEmpty()){
				objCustomerRateReqService.rateRequestMail(html);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save quotation. " + e.getMessage());

		}
		return quotationResultBean;
	}

	@RequestMapping("/getQuotationDetails")
	public @ResponseBody DebitQuotationResultBean getQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();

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
	public @ResponseBody DebitQuotationResultBean editQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();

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
	public @ResponseBody DebitQuotationResultBean saveAsQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();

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
	public @ResponseBody DebitQuotationResultBean uploadFile(MultipartFile file) throws CustomException {
		DebitQuotationResultBean objQuotationResultBean = new DebitQuotationResultBean();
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
	public @ResponseBody DebitQuotationResultBean bulkuploadfile(MultipartFile file, HttpServletRequest request) throws CustomException {
		DebitQuotationResultBean objQuotationResultBean = new DebitQuotationResultBean();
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

	@RequestMapping("/print")
	public ModelAndView print(@RequestParam("quotationNo") String quotationNo) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("salesmarketing/pricing/quotation/quotationPrint");

		List<DebitQuotationBean> objQuotationBean = new ArrayList<>();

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
	public @ResponseBody DebitQuotationResultBean getPerviousQuotation(@RequestBody DebitQuotationBean bean) throws CustomException {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();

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
	public @ResponseBody DebitQuotationResultBean sendMail(@RequestBody String quotationNo, HttpServletRequest request) throws CustomException {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();

		try {
			String filepath = request.getServletContext().getRealPath("/assets");
			quotationResultBean.setSuccess(objQuotationService.sendMail(quotationNo, filepath));

		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return quotationResultBean;
	}
	@RequestMapping(value = "/rateCheck", method = RequestMethod.POST)
	public @ResponseBody DebitQuotationResultBean rateCheck(@RequestBody DebitQuotationBean quotationBean) throws CustomException {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();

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
	public @ResponseBody DebitQuotationResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("quotation") String quotation, HttpServletRequest request) throws CustomException {
		DebitQuotationResultBean objQuotationResultBean= new DebitQuotationResultBean();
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
	public @ResponseBody DebitQuotationResultBean checkDuplicatQuot(@RequestBody DebitQuotationBean quotationBean) throws CustomException {
		DebitQuotationResultBean bQuotationResultBean = new DebitQuotationResultBean();
		try {
			bQuotationResultBean =objQuotationService.checkDuplicatQuot(quotationBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bQuotationResultBean;
	}
	
	@RequestMapping("/excelexport")
	public @ResponseBody void jvvspendinginvoice(@RequestBody DebitQuotationBean quotationBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objQuotationService.generateExcel(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	
	@RequestMapping("/excelexportTHC")
	public @ResponseBody void jvvspendinginvoice1(@RequestBody DebitQuotationBean quotationBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objQuotationService.generateExcelThc(quotationBean,ConfigurationProps.exportFilesPath,quotationBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	@RequestMapping("/excelexportCRR")
	public @ResponseBody void excelexportCRR(@RequestBody DebitQuotationBean quotationBean, HttpServletRequest request,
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
	public @ResponseBody DebitQuotationResultBean getSlot() throws CustomException {
		DebitQuotationResultBean quotationResultBean = new DebitQuotationResultBean();
		
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getSlot());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/getInvoiceList")
	public @ResponseBody InvoiceResultBean getInvoiceList(@RequestBody DebitQuotationBean obj) throws CustomException {
		InvoiceResultBean quotationResultBean = new InvoiceResultBean();
		
		try {
			quotationResultBean=(objQuotationService.getInvoiceList(obj));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3644", "", "GETINVOICE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/getDebitNoteInvoiceList")
	public @ResponseBody DebitQuotationResultBean getDebitNoteInvoiceList(@RequestBody DebitQuotationBean obj) throws CustomException {
		DebitQuotationResultBean resultBean = new DebitQuotationResultBean();
		try {
			resultBean=(objQuotationService.getDebitNoteInvoiceList(obj));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return resultBean;
	}
	
	@RequestMapping("/saveDebit")
	public @ResponseBody DebitQuotationResultBean saveDebit(@RequestBody DebitQuotationResultBean obj) throws CustomException {
		DebitQuotationResultBean resultBean = new DebitQuotationResultBean();
		try {
			resultBean=(objQuotationService.saveDebit(obj));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return resultBean;
	}
	
	@RequestMapping("/getdqlist")
	public @ResponseBody CommonUtilityResultBean getdqlist() throws CustomException {
		// System.out.println(new Date());
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		String value = "getMlo";
		try {
			commonUtilityResultBean.setCommonUtilityBean(objQuotationService.getdqlist());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		// System.out.println(new Date());
		return commonUtilityResultBean;
	}
	
}
