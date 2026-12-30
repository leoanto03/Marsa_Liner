package com.feedertech.operation.report.auditInventory;

import java.io.File;
import java.util.Date;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadResultBean;

@Controller
@RequestMapping(value = "app/auditinventupload")
public class AuditInventoryUploadController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(AuditInventoryUploadController.class);

	@Autowired
	AuditInventoryUploadService objAuditInventoryUploadService;

	@Autowired
	ServletContext context;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/reportDesign")
	public @ResponseBody TransDischargeLoadResultBean reportDesign() throws CustomException {
		TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();

		try {
			transDischargeLoadResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "auditorinvertory.xml"));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transDischargeLoadResultBean;
	}
	@RequestMapping("/reportContDesign")
	public @ResponseBody TransDischargeLoadResultBean reportContDesign() throws CustomException {
		TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();

		try {
			transDischargeLoadResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "auditorinvertorycont.xml"));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transDischargeLoadResultBean;
	}
	 
	@RequestMapping("/uploadfile")
	public @ResponseBody AuditInventoryUploadResultBean uploadFile(MultipartFile file, String filename,HttpServletRequest request) throws CustomException {
		AuditInventoryUploadResultBean objAuditInventoryUploadResultBean = new AuditInventoryUploadResultBean();
		try {
			System.out.println(filename);
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					System.out.println(fileName);
					String msg = objAuditInventoryUploadService.uploadFile(file, ConfigurationProps.exportFilesPath+filename);
					if(msg!=null &&  !msg.isEmpty()){
						objAuditInventoryUploadResultBean.setSuccess(false);
						objAuditInventoryUploadResultBean.setMessage(msg);
					}else{
						objAuditInventoryUploadResultBean.setSuccess(true);
					}
					

				} else {
					objAuditInventoryUploadResultBean.setSuccess(false);
					objAuditInventoryUploadResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objAuditInventoryUploadResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			objAuditInventoryUploadResultBean.setSuccess(false);
			objAuditInventoryUploadResultBean.setMessage("Unable to upload data" +e.getMessage());
		}
		return objAuditInventoryUploadResultBean;
	}
	@RequestMapping("/uploadFileCont")
	public @ResponseBody AuditInventoryUploadResultBean uploadFileCont(MultipartFile file, String filename,HttpServletRequest request) throws CustomException {
		AuditInventoryUploadResultBean objAuditInventoryUploadResultBean = new AuditInventoryUploadResultBean();
		try {
			System.out.println(filename);
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					System.out.println(fileName);
					String msg = objAuditInventoryUploadService.uploadFileCont(file, ConfigurationProps.exportFilesPath+File.separator+filename);
					if(msg!=null &&  !msg.isEmpty() &&  !msg.equals("Data uploaded successfully")){
						objAuditInventoryUploadResultBean.setSuccess(false);
						objAuditInventoryUploadResultBean.setMessage(msg);
					}else{
						objAuditInventoryUploadResultBean.setSuccess(true);
						objAuditInventoryUploadResultBean.setMessage(msg);
					}
					

				} else {
					objAuditInventoryUploadResultBean.setSuccess(false);
					objAuditInventoryUploadResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objAuditInventoryUploadResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			objAuditInventoryUploadResultBean.setSuccess(false);
			objAuditInventoryUploadResultBean.setMessage("Unable to upload data" +e.getMessage());
		}
		return objAuditInventoryUploadResultBean;
	}
	
	@RequestMapping(value = "/excelexport", method = RequestMethod.POST)
	public @ResponseBody AuditInventoryUploadResultBean excellexport(@RequestBody AuditInventoryUploadBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		AuditInventoryUploadResultBean reportBuilderResultBean = new AuditInventoryUploadResultBean();
		try {
			objAuditInventoryUploadService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, objWholeData.getFilename());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/contexcelexport", method = RequestMethod.POST)
	public @ResponseBody AuditInventoryUploadResultBean contexcelexport(@RequestBody AuditInventoryContBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		AuditInventoryUploadResultBean reportBuilderResultBean = new AuditInventoryUploadResultBean();
		try {
			objAuditInventoryUploadService.contexcelexport(objWholeData, ConfigurationProps.exportFilesPath, objWholeData.getFilename());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/search", method = RequestMethod.POST)
	public @ResponseBody AuditInventoryUploadResultBean search(@RequestBody AuditInventoryUploadBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		AuditInventoryUploadResultBean reportBuilderResultBean = new AuditInventoryUploadResultBean();
		try {
			reportBuilderResultBean.setlAuditInventoryUploadBean(objAuditInventoryUploadService.search(objWholeData));
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	@RequestMapping(value = "/searchcont", method = RequestMethod.POST)
	public @ResponseBody AuditInventoryUploadResultBean searchcont(@RequestBody AuditInventoryContBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		AuditInventoryUploadResultBean reportBuilderResultBean = new AuditInventoryUploadResultBean();
		try {
			reportBuilderResultBean.setlAuditInventoryContBean(objAuditInventoryUploadService.searchcont(objWholeData));
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3433", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping("/bulkDelete")
	public @ResponseBody AuditInventoryUploadResultBean bulkDelete(@RequestBody AuditInventoryUploadResultBean bean) {
		AuditInventoryUploadResultBean auditInventoryUploadResultBean = new AuditInventoryUploadResultBean();
		System.out.println(new Date());
		try {
			String msg = objAuditInventoryUploadService.bulkDelete(bean.getlAuditInventoryUploadBean());
			auditInventoryUploadResultBean.setMessage(msg);

			if (msg.equals("Data Deleted Successfully")) {
				auditInventoryUploadResultBean.setSuccess(true);
			} else {
				auditInventoryUploadResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			auditInventoryUploadResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return auditInventoryUploadResultBean;
	}
}
