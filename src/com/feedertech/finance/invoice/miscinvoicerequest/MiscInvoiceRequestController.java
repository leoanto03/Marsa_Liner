package com.feedertech.finance.invoice.miscinvoicerequest;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
@Controller
@RequestMapping(value = "app/miscInvoice")
public class MiscInvoiceRequestController {
	
	@Autowired
	MiscInvoiceRequestService MiscInvoiceRequestService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody MiscInvoiceRequestResultBean getCountryList() throws CustomException, InterruptedException {
		MiscInvoiceRequestResultBean objCountryResultBean = new MiscInvoiceRequestResultBean();

		//if (offset < 5000) {
			try {
				objCountryResultBean.setlCountryBean(MiscInvoiceRequestService.getCountryList());
				objCountryResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
				throw new CustomException();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3619", "", "LIST");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		//}
		return objCountryResultBean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteSubGroupAcct(@RequestBody String subGrpAcctCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = MiscInvoiceRequestService.delete(subGrpAcctCode);
		return isDeleted;
	}

	@RequestMapping("/uploadlistfile")
	public @ResponseBody MiscInvoiceRequestResultBean uploadlistfile(@RequestParam("file") MultipartFile file,
			HttpServletRequest request, @RequestParam("pic") String pic,
			@RequestParam("mloshtname") String mloshtname, 
			@RequestParam("activityType") String activityType) throws CustomException {

		MiscInvoiceRequestResultBean objQuotationResultBean = new MiscInvoiceRequestResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {

			objQuotationResultBean = MiscInvoiceRequestService.uploadlistfile(file,pic,mloshtname,activityType);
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
	
	@RequestMapping("/getReferenceNo")
	public @ResponseBody List<MiscInvoiceRequestBean> getReferenceNoList() {
		List<MiscInvoiceRequestBean> lMiscInvoiceRequestBean = null;
		lMiscInvoiceRequestBean = MiscInvoiceRequestService.getReferenceNoList();

		return lMiscInvoiceRequestBean;
	}
	
	@RequestMapping("/getActivityTypeList")
	public @ResponseBody List<MiscInvoiceRequestBean> getActivityTypeList() {
		List<MiscInvoiceRequestBean> lMiscInvoiceRequestBean = null;
		lMiscInvoiceRequestBean = MiscInvoiceRequestService.getActivityTypeList();

		return lMiscInvoiceRequestBean;
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody MiscInvoiceRequestBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("referenceNo") 
	String referenceNo, HttpServletRequest request) throws CustomException {
		MiscInvoiceRequestBean MiscInvoiceRequestBean= new MiscInvoiceRequestBean();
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
			
			MiscInvoiceRequestService.insertFiles(referenceNo, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3619", "", "UPLOAD");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return MiscInvoiceRequestBean;
	}
	
	@RequestMapping("/checkFile")
	public @ResponseBody MiscInvoiceRequestBean checkFile(@RequestParam("refernceNo") String refernceNo, @RequestParam("fileName") String fileName) {
		MiscInvoiceRequestBean MiscInvoiceRequestBean = new MiscInvoiceRequestBean();		
		try {
			String filename1 =fileName ;
			fileName = filename1.replace("@","#");
			MiscInvoiceRequestBean = MiscInvoiceRequestService.checkFile(refernceNo, fileName);
		} catch (Exception e) {
			e.printStackTrace();		
			}
		return MiscInvoiceRequestBean;
	}
	
	// excel
			@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
			public @ResponseBody MiscInvoiceRequestBean exportExcel(@RequestBody MiscInvoiceRequestBean miscInvoiceRequestBean, HttpServletRequest request,
					HttpServletResponse response) throws CustomException {
				MiscInvoiceRequestBean objMiscInvoiceRequestBean = new MiscInvoiceRequestBean();
				try {
					MiscInvoiceRequestService.excelExport(miscInvoiceRequestBean, ConfigurationProps.exportFilesPath, null);
					objMiscInvoiceRequestBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
				return objMiscInvoiceRequestBean;
			}
	
	// excel
		@RequestMapping(value = "/generateExcelExport", method = RequestMethod.POST)
		public @ResponseBody MiscInvoiceRequestBean exportExcelOutboundCarrier(@RequestBody MiscInvoiceRequestBean miscInvoiceRequestBean, HttpServletRequest request,
					HttpServletResponse response) throws CustomException {
				MiscInvoiceRequestBean objMiscInvoiceRequestBean = new MiscInvoiceRequestBean();
			try {
				MiscInvoiceRequestService.exportExcelOutboundCarrier(miscInvoiceRequestBean, ConfigurationProps.exportFilesPath, null);
				objMiscInvoiceRequestBean.setSuccess(true);
			} catch (Exception e) {
			  e.printStackTrace();
			}
			return objMiscInvoiceRequestBean;
		}
			
			
			
}
