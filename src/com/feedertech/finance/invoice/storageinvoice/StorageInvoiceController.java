package com.feedertech.finance.invoice.storageinvoice;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
@Controller
@RequestMapping(value = "app/storageInvoice")
public class StorageInvoiceController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(StorageInvoiceController.class);

	@Autowired
	StorageInvoiceService StorageInvoiceService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody StorageInvoiceResultBean getCountryList() throws CustomException, InterruptedException {
		StorageInvoiceResultBean objCountryResultBean = new StorageInvoiceResultBean();

		//if (offset < 5000) {
			try {
				objCountryResultBean.setlCountryBean(StorageInvoiceService.getCountryList());
				objCountryResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
				throw new CustomException();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3656", "", "LIST");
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
		isDeleted = StorageInvoiceService.delete(subGrpAcctCode);
		return isDeleted;
	}

	@RequestMapping("/uploadlistfile")
	public @ResponseBody StorageInvoiceResultBean uploadlistfile(@RequestParam("file") MultipartFile file,
			HttpServletRequest request, @RequestParam("pic") String pic,
			@RequestParam("mloshtname") String mloshtname, 
			@RequestParam("activityType") String activityType) throws CustomException {

		StorageInvoiceResultBean objQuotationResultBean = new StorageInvoiceResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {

			objQuotationResultBean = StorageInvoiceService.uploadlistfile(file,pic,mloshtname,activityType);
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
	public @ResponseBody List<StorageInvoiceBean> getReferenceNoList() {
		List<StorageInvoiceBean> lStorageInvoiceBean = null;
		lStorageInvoiceBean = StorageInvoiceService.getReferenceNoList();

		return lStorageInvoiceBean;
	}
	
	@RequestMapping("/getActivityTypeList")
	public @ResponseBody List<StorageInvoiceBean> getActivityTypeList() {
		List<StorageInvoiceBean> lStorageInvoiceBean = null;
		lStorageInvoiceBean = StorageInvoiceService.getActivityTypeList();

		return lStorageInvoiceBean;
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody StorageInvoiceBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("referenceNo") 
	String referenceNo, HttpServletRequest request) throws CustomException {
		StorageInvoiceBean StorageInvoiceBean= new StorageInvoiceBean();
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
			
			StorageInvoiceService.insertFiles(referenceNo, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return StorageInvoiceBean;
	}
	
	@RequestMapping("/checkFile")
	public @ResponseBody StorageInvoiceBean checkFile(@RequestParam("refernceNo") String refernceNo, @RequestParam("fileName") String fileName) {
		StorageInvoiceBean StorageInvoiceBean = new StorageInvoiceBean();		
		try {

			StorageInvoiceBean = StorageInvoiceService.checkFile(refernceNo, fileName);
		} catch (Exception e) {
			e.printStackTrace();		
			}
		return StorageInvoiceBean;
	}
	
	// excel
			@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
			public @ResponseBody StorageInvoiceBean exportExcel(@RequestBody StorageInvoiceBean storageInvoiceBean, HttpServletRequest request,
					HttpServletResponse response) throws CustomException {
				StorageInvoiceBean objStorageInvoiceBean = new StorageInvoiceBean();
				try {
					StorageInvoiceService.excelExport(storageInvoiceBean, ConfigurationProps.exportFilesPath, null);
					objStorageInvoiceBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
				return objStorageInvoiceBean;
			}
	
	// excel
		@RequestMapping(value = "/generateExcelExport", method = RequestMethod.POST)
		public @ResponseBody StorageInvoiceBean exportExcelOutboundCarrier(@RequestBody StorageInvoiceBean storageInvoiceBean, HttpServletRequest request,
					HttpServletResponse response) throws CustomException {
				StorageInvoiceBean objStorageInvoiceBean = new StorageInvoiceBean();
			try {
				StorageInvoiceService.exportExcelOutboundCarrier(storageInvoiceBean, ConfigurationProps.exportFilesPath, null);
				objStorageInvoiceBean.setSuccess(true);
			} catch (Exception e) {
			  e.printStackTrace();
			}
			return objStorageInvoiceBean;
		}
		
		

		// insert via pdf
		@RequestMapping("/uploadpdffile")
		public @ResponseBody StorageInvoiceBean uploadPdfFile(MultipartFile file, String invoice, String rotation, String linecode) throws CustomException {
			StorageInvoiceBean StorageInvoiceBean = new StorageInvoiceBean();
			try {
				if (!file.isEmpty()) {
					String fileName = file.getOriginalFilename();
					if (fileName.endsWith("pdf")) {
						StorageInvoiceBean = (StorageInvoiceService.uploadPdfFile(file, invoice, rotation, linecode));
						String fName = fileName.substring(0,8);
						StorageInvoiceBean.setFilename(fName);

					} else {
						StorageInvoiceBean.setSuccess(false);
						System.out.println("Not a valid file format");
					}
					//TransSummaryBean.setFilename(fileName);

				} else {
					StorageInvoiceBean.setSuccess(false);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return StorageInvoiceBean;
		}
			
			
		
		//STORAGEINVOICE start//
		
				@RequestMapping("/storagediscr")
				public @ResponseBody StorageInvoiceBean storagediscr() {
					StorageInvoiceBean stackCostResultBean = new StorageInvoiceBean();
					try {
						stackCostResultBean = StorageInvoiceService.storagediscr();
		 			} catch (Exception e) {
						//LOGGER.error("Error", e);
					}
					return stackCostResultBean;
				}
				
				
				
				@RequestMapping("/rotation")
				public @ResponseBody CommonUtilityResultBean rotation() throws CustomException {
					CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

					try {
						commonUtilityResultBean.setCommonUtilityBean(StorageInvoiceService.getrotation());

					} catch (Exception e) {
						//LOGGER.error("Error", e);
						throw new CustomException();
					}

					return commonUtilityResultBean;
				}
				
				//STORAGEINVOICE end//

				//Separate Storage Inv discreapancy Report start//
				@RequestMapping(value ="/sepDiscReport", method = RequestMethod.POST)
				public @ResponseBody StorageInvoiceBean sepDiscReport(@RequestBody StorageInvoiceBean storageInvoiceBean, HttpServletRequest request,
						HttpServletResponse response) throws CustomException {
					StorageInvoiceBean stackCostResultBean = new StorageInvoiceBean();
					try {
						StorageInvoiceService.sepDiscReport(storageInvoiceBean);
		 			} catch (Exception e) {
						//LOGGER.error("Error", e);
					} finally {
						try {
							Object beanLog = new Object();
							auditLogDao.auditLogForInsertList(new Object(), "F3656", "", "EXPORT");
						} catch (Exception e) {
							// TODO: handle exception
							e.printStackTrace();
						}
					}
					return stackCostResultBean;
				}
				//Separate Storage Inv discreapancy Report end//
}
