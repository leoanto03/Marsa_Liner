package com.feedertech.master.service;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.FileUploadUtillity;
import com.feedertech.master.user.UserDetail;



@Controller
@RequestMapping(value = "app/serviceMaster")
public class ServiceMasterController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ServiceMasterController.class);

	@Autowired
	private ServiceMasterService ServiceMasterService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Value("${file.upload.serverPath}")
	private String uploadFileSrvPath;

	@Value("${file.upload.absolutePath}")
	private String uploadFileAbsPath;

	@RequestMapping("/list")
	public @ResponseBody ServiceMasterResultBean getServiceMasterList() throws CustomException, InterruptedException {
		ServiceMasterResultBean objServiceMasterResultBean = new ServiceMasterResultBean();
//		Thread.sleep(5000);
//		if (offset < 5000) {
			try {
				objServiceMasterResultBean.setlServiceMasterBean(ServiceMasterService.getServiceMasterList());
				objServiceMasterResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				e.printStackTrace();
				throw new CustomException();
			}
		//}
		return objServiceMasterResultBean;
	}
	
	@RequestMapping("/getproformaScheduleList")
	public @ResponseBody ServiceMasterResultBean getproformaSchedule() throws CustomException, InterruptedException {
		ServiceMasterResultBean objServiceMasterResultBean = new ServiceMasterResultBean();
//		Thread.sleep(5000);
//		if (offset < 5000) {
			try {
				objServiceMasterResultBean.setlServiceMasterBean(ServiceMasterService.getproformaSchedule());
				objServiceMasterResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				e.printStackTrace();
				throw new CustomException();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3742", "", "List");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		//}
		return objServiceMasterResultBean;
	}

	@RequestMapping("/getService")
	public @ResponseBody List getService() throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = ServiceMasterService.getService();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/getCompanyLocation")
	public @ResponseBody ServiceMasterResultBean getCompanyLocation() throws CustomException {
		ServiceMasterResultBean objRsltBean = new ServiceMasterResultBean();

		try {
			objRsltBean = ServiceMasterService.getCompanyLocation();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objRsltBean;
	}

	@RequestMapping("/getPortforEdit")
	public @ResponseBody ServiceMasterResultBean getportforEdit(@RequestBody String sectorCode) throws CustomException {
		ServiceMasterResultBean objRsltBean = new ServiceMasterResultBean();

		try {
			objRsltBean = ServiceMasterService.getportforEdit(sectorCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objRsltBean;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody ServiceMasterBean addServiceMaster(@RequestBody ServiceMasterResultBean objServiceMasterResultBean) throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isSuccess = false;
		ServiceMasterBean objServiceMasterBean = new ServiceMasterBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			System.out.println("divya");

			objServiceMasterBean = ServiceMasterService.addServiceMaster(objServiceMasterResultBean,userDetails.getUserId());

			if (objServiceMasterBean.isSuccess()) {
				try {
					int offset = 0;
					int limit = 0;
					objServiceMasterResultBean.setlServiceMasterBean(ServiceMasterService.getServiceMasterList());
					objServiceMasterResultBean.setSuccess(true);
				} catch (Exception e) {
					//LOGGER.error("Error", e);
					throw new CustomException();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objServiceMasterBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody ServiceMasterResultBean editServiceMaster(@RequestBody String sectorCode) throws Exception {
		ServiceMasterResultBean objServiceMasterResultBean = new ServiceMasterResultBean();
		objServiceMasterResultBean = ServiceMasterService.editServiceMaster(sectorCode);
		objServiceMasterResultBean.setSuccess(true);
		return objServiceMasterResultBean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody ServiceMasterBean updateServiceMaster(@RequestBody ServiceMasterResultBean objServiceMasterResultBean) throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isSuccess = false;
		ServiceMasterBean objServiceMasterBean = new ServiceMasterBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
//			System.out.println("divya");

			objServiceMasterBean = ServiceMasterService.updateServiceMaster(objServiceMasterResultBean,userDetails.getUserId());

			if (objServiceMasterBean.isSuccess()) {
				try {
					int offset = 0;
					int limit = 0;
					objServiceMasterResultBean.setlServiceMasterBean(ServiceMasterService.getServiceMasterList());
					objServiceMasterResultBean.setSuccess(true);
				} catch (Exception e) {
					//LOGGER.error("Error", e);
					throw new CustomException();
				}
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objServiceMasterBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteServiceMaster(@RequestBody String SectorCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = ServiceMasterService.deleteServiceMaster(SectorCode);
		return isDeleted;
	}
	
	@RequestMapping("/deleteproformaSchedule")
	public @ResponseBody boolean deleteproformaSchedule(@RequestBody String id) throws Exception {
		boolean isDeleted = false;
		isDeleted = ServiceMasterService.deleteproformaSchedule(id);
		return isDeleted;
	}
	
	@RequestMapping("/saveproformaSchedule")
	public @ResponseBody ServiceMasterResultBean saveproformaSchedule(@RequestParam("id") String id,
			@RequestParam("validfrom") String validfrom,@RequestParam("validtill") String validtill,@RequestParam("versionNo") Integer versionNo) throws Exception {
		ServiceMasterResultBean objagencyTariffResultBean = new ServiceMasterResultBean();
		String message = ServiceMasterService.saveproformaSchedule(id,validfrom,validtill,versionNo);
		objagencyTariffResultBean.setMessage(message);
		objagencyTariffResultBean.setSuccess(true);
		return objagencyTariffResultBean;
	}
	
	
	@RequestMapping("/uploadfile")
	public @ResponseBody ServiceMasterResultBean uploadFile(@RequestParam("file") MultipartFile file,@RequestParam("sector") String sector) throws CustomException {
		ServiceMasterBean objAgencyTariffBean = new ServiceMasterBean();
		ServiceMasterResultBean objagencyTariffResultBean = new ServiceMasterResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					String message  = ServiceMasterService.uploadFile(file,sector);
					objagencyTariffResultBean.setMessage(message);
					objagencyTariffResultBean.setSuccess(true);
				} else {
					objagencyTariffResultBean.setSuccess(false);
					System.out.println("Not a valid file format");
				}

			} else {
				objagencyTariffResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objagencyTariffResultBean;
	}

	
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportExcel(@RequestParam("id") String id, HttpServletRequest request,HttpServletResponse response) {
		boolean isSuccess = false;
		try {

			isSuccess = ServiceMasterService.exportExcel(ConfigurationProps.exportFilesPath, id);
		}catch(Exception e){
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	
	@RequestMapping(value = "/uploadfileNew")
	public @ResponseBody ServiceMasterResultBean uploadfile(MultipartFile file, @RequestParam("sector")  String sector, @RequestParam("id")  String id) throws CustomException {
		ServiceMasterResultBean resultBean = new ServiceMasterResultBean();
		try {
			resultBean.setSuccess(false);
			if (!file.isEmpty()) {
				String uplFileName = FileUploadUtillity.uploadFileHandlerWithOutRandomNumber(file, uploadFileAbsPath, uploadFileSrvPath,
						"proforma_schedule/Attached_files/" + sector +"_" + id + "_" + file.getOriginalFilename());
 				ServiceMasterBean bean = new ServiceMasterBean();
 				bean.setFilePath(uplFileName);
 				if (ServiceMasterService.uploadfileNew(bean,sector,id)) {
					resultBean.setSuccess(true);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody ServiceMasterResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("id") String id, HttpServletRequest request) throws CustomException {
		ServiceMasterResultBean objQuotationResultBean= new ServiceMasterResultBean();
		String fileName = "";
		String serverfileName = "";
		FileOutputStream out = null;
		try { 
 			fileName = FileNameUtil.sanitize(file.getOriginalFilename());
 			byte[] fileData = file.getBytes();

			String dateTime = new SimpleDateFormat("dd-MM-yyyy HHmmss").format(Calendar.getInstance().getTime());

			String filePath = ConfigurationProps.uploadPath;
			String serverfilePath = ConfigurationProps.viewLibraryFiles;
			fileName = filePath + "proforma_schedule/Attached_files/" +dateTime + "_" + FileNameUtil.sanitize(file.getOriginalFilename());
			serverfileName = serverfilePath + "/proforma_schedule/Attached_files/" +dateTime + "_" + FileNameUtil.sanitize(file.getOriginalFilename());
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "proforma_schedule/Attached_files/"  + dateTime + "_" + randNo + "_" + FileNameUtil.sanitize(file.getOriginalFilename());
				serverfileName = serverfilePath + "/proforma_schedule/Attached_files/" + dateTime + "_" + randNo + "_" + FileNameUtil.sanitize(file.getOriginalFilename());
			} else {
				System.out.println("File not found!");
			}
			out = new FileOutputStream(fileName, false);
			out.write(fileData);
			
			
			 
			  
			
			ServiceMasterService.insertFiles(id, FileNameUtil.sanitize(file.getOriginalFilename()),serverfileName);
			objQuotationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
}
