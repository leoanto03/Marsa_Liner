package com.feedertech.finance.invoice.DirectBillingmiscinvoicerequest;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;


@Controller
@RequestMapping(value = "app/directmiscInvoice")
public class DirectMiscInvoiceController {

	
	@Autowired
	DirectMiscInvoiceService DirectMiscInvoiceService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/uploadlistfile")
	public @ResponseBody DirectMiscInvoiceResultBean uploadlistfile(@RequestParam("file") MultipartFile file,
			HttpServletRequest request,
			@RequestParam("mloshtname") String mloshtname, 
			@RequestParam("activityType") String activityType) throws CustomException {

		DirectMiscInvoiceResultBean objQuotationResultBean = new DirectMiscInvoiceResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {

			objQuotationResultBean = DirectMiscInvoiceService.uploadlistfile(file,mloshtname,activityType);
					/*if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objQuotationResultBean.setSuccess(true);
						objQuotationResultBean.setMessage(msg);
					} else {
						
						if(msg != null){
							objQuotationResultBean.setSuccess(false);
							objQuotationResultBean.setMessage(msg);
						}else{
							objQuotationResultBean.setSuccess(false);
							objQuotationResultBean.setMessage("Please try again");
						}
						
					}*/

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
	

	@RequestMapping("/list")
	public @ResponseBody DirectMiscInvoiceResultBean getCountryList() throws CustomException, InterruptedException {
		DirectMiscInvoiceResultBean objCountryResultBean = new DirectMiscInvoiceResultBean();

		//if (offset < 5000) {
			try {
				objCountryResultBean.setlCountryBean(DirectMiscInvoiceService.getCountryList());
				objCountryResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
				throw new CustomException();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3636", "", "LIST");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		//}
		return objCountryResultBean;
	}
	
	
	
	@RequestMapping("/getActivityTypeList")
	public @ResponseBody List<DirectMiscInvoiceBean> getActivityTypeList() {
		List<DirectMiscInvoiceBean> lMiscInvoiceRequestBean = null;
		lMiscInvoiceRequestBean = DirectMiscInvoiceService.getActivityTypeList();

		return lMiscInvoiceRequestBean;
	}
	
	

	@RequestMapping("/getReferenceNo")
	public @ResponseBody List<DirectMiscInvoiceBean> getReferenceNoList() {
		List<DirectMiscInvoiceBean> lMiscInvoiceRequestBean = null;
		lMiscInvoiceRequestBean = DirectMiscInvoiceService.getReferenceNoList();

		return lMiscInvoiceRequestBean;
	}
	

	@RequestMapping("/saveuploadfile")
	public @ResponseBody DirectMiscInvoiceBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("referenceNo") 
	String referenceNo, HttpServletRequest request) throws CustomException {
		DirectMiscInvoiceBean MiscInvoiceRequestBean= new DirectMiscInvoiceBean();
		try {
			 
			String filepath = ConfigurationProps.exportFilesPath+"/"+referenceNo;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
			
			/*String filepath = "/home/paragaon/Desktop/"+referenceNo;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());*/

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			DirectMiscInvoiceService.insertFiles(referenceNo, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3636", "", "UPLOAD");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return MiscInvoiceRequestBean;
	}
	
	@RequestMapping("/checkFile")
	public @ResponseBody DirectMiscInvoiceBean checkFile(@RequestParam("refernceNo") String refernceNo, @RequestParam("fileName") String fileName) {
		DirectMiscInvoiceBean MiscInvoiceRequestBean = new DirectMiscInvoiceBean();		
		try {
			String filename1 =fileName ;
			fileName = filename1.replace("@","#");
			MiscInvoiceRequestBean = DirectMiscInvoiceService.checkFile(refernceNo, fileName);
		} catch (Exception e) {
			e.printStackTrace();		
			}
		return MiscInvoiceRequestBean;
	}
	
	
}
