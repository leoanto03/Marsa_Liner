package com.feedertech.operation.report.coprarReport;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.bunkerPlatt.BunkerPlattsResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "coprarReport")
public class CoprarReportController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CoprarReportController.class);

	@Autowired
	private CoprarReportService CoprarReportService;

	@RequestMapping("/list")
	public @ResponseBody CoprarReportResultBean getList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		CoprarReportResultBean coprarResultBean = new CoprarReportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			coprarResultBean.setSubSlotList(CoprarReportService.getList(limit, offset, formCode, userId));
			coprarResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return coprarResultBean;
	}

	@RequestMapping("/csvlist")
	public @ResponseBody CoprarReportResultBean getCSVList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		CoprarReportResultBean coprarResultBean = new CoprarReportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			coprarResultBean.setSubSlotList(CoprarReportService.getCSVList(limit, offset, formCode, userId));
			coprarResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return coprarResultBean;
	}

	// UPLOAD FILE
	@RequestMapping("/uploadfile")
	public @ResponseBody CoprarReportResultBean uploadFile(@RequestParam MultipartFile file, @RequestParam String actionFlag)
			throws CustomException {
		CoprarReportResultBean bookingRequest = new CoprarReportResultBean();
		String errorMessage = "";
		System.out.println(actionFlag);
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")|| fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {
					errorMessage = CoprarReportService.uploadFile(file, actionFlag);
					if (errorMessage.isEmpty()) {
						bookingRequest.setSuccess(true);
					} else {
						bookingRequest.setMessage(errorMessage);
						bookingRequest.setSuccess(false);	
					}
				} else {
					bookingRequest.setSuccess(false);
					bookingRequest.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				bookingRequest.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bookingRequest;
	}

	// UPLOAD CSV FILE
	@RequestMapping("/uploadExcelFile")
	public @ResponseBody CoprarReportResultBean uploadExcelFile(@RequestParam MultipartFile file, @RequestParam String actionFlag, @RequestParam String vessel, @RequestParam String voyage)
			throws CustomException {
		CoprarReportResultBean bookingRequest = new CoprarReportResultBean();
		String errorMessage = "";
		System.out.println(actionFlag);
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")|| fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {
					errorMessage = CoprarReportService.uploadExcelFile(file, actionFlag, vessel, voyage);
					if (errorMessage.isEmpty()) {
						bookingRequest.setSuccess(true);
					} else {
						bookingRequest.setMessage(errorMessage);
						bookingRequest.setSuccess(false);	
					}
				} else {
					bookingRequest.setSuccess(false);
					bookingRequest.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				bookingRequest.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bookingRequest;
	}

	// UPLOAD CSV FILE
	@RequestMapping("/uploadCSVfile")
	public @ResponseBody BunkerPlattsResultBean uploadCSVFile(MultipartFile file, HttpServletRequest request, @RequestParam String actionFlag, @RequestParam String vessel, @RequestParam String voyage) throws CustomException {
		BunkerPlattsResultBean objBunkerPlattsResultBean= new BunkerPlattsResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("csv")) {
					message = CoprarReportService.uploadCSVFile(file, actionFlag, vessel, voyage);
					if (message.contains("uploaded successfully!")) {
						objBunkerPlattsResultBean.setSuccess(true);
					} else {
						objBunkerPlattsResultBean.setSuccess(false);
					}
					objBunkerPlattsResultBean.setMessage(message);
				} else {
					objBunkerPlattsResultBean.setSuccess(false);
					message = "Not a valid file format";
					System.out.println("Not a valid file format");
					objBunkerPlattsResultBean.setMessage(message);
				}

				} else {
					objBunkerPlattsResultBean.setMessage("Not a valid file Content");
					objBunkerPlattsResultBean.setSuccess(false);
				}

		} catch (Exception e) {
			e.printStackTrace();
			objBunkerPlattsResultBean.setMessage(e.getMessage() + ": CSV file cannot be uploaded");
		}
		return objBunkerPlattsResultBean;
	}
	
	@RequestMapping("/excelexport")
	public @ResponseBody void jvvspendinginvoice(@RequestBody CoprarReport bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		try {
			CoprarReportService.generateExcel(bean,ConfigurationProps.exportFilesPath,bean.getFilename());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}
	
	@RequestMapping("/excelexportCSV")
	public @ResponseBody void excelexportCSV(@RequestBody CoprarReport bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		try {
			CoprarReportService.generateExcelCSV(bean,ConfigurationProps.exportFilesPath,bean.getFilename());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

}