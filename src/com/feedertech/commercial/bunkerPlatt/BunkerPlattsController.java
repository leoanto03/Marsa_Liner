package com.feedertech.commercial.bunkerPlatt;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.SQLException;
import java.util.List;
import java.util.Random;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.Schedulers.BunkerPlattsDifferenceScheduler.BunkerPlattsDifferenceNotification;
import com.feedertech.commercial.bunkerRequest.BunkerRequestResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
@Controller
@RequestMapping(value = "app/bunkerplats")
public class BunkerPlattsController {
	@Autowired
	private BunkerPlattsService BunkerPlattsService;
	
	@Autowired
	private BunkerPlattsDifferenceNotification bunkerPlattsDifferenceNotification;

	@RequestMapping(value ="/list", method = RequestMethod.POST)
	public @ResponseBody BunkerPlattsResultBean getTenderList(@RequestBody BunkerPlatts bean) throws Exception {
		BunkerPlattsResultBean BunkerPlattsResultBean = new BunkerPlattsResultBean();
		BunkerPlattsResultBean = BunkerPlattsService.getTenderList(bean);
		BunkerPlattsResultBean.setSuccess(true);
		return BunkerPlattsResultBean;
	}

	@RequestMapping(value ="/listMiddleEast", method = RequestMethod.POST)
	public @ResponseBody BunkerPlattsResultBean getListMiddleEast(@RequestBody BunkerPlatts bean) throws Exception {
		BunkerPlattsResultBean BunkerPlattsResultBean = new BunkerPlattsResultBean();
		BunkerPlattsResultBean = BunkerPlattsService.getListME(bean);
		BunkerPlattsResultBean.setDataListME(BunkerPlattsResultBean.getDataListME());
		BunkerPlattsResultBean.setSuccess(true);
		return BunkerPlattsResultBean;
	}

	@RequestMapping(value ="/listAsiaPacific", method = RequestMethod.POST)
	public @ResponseBody BunkerPlattsResultBean getListAsiaPacific(@RequestBody BunkerPlatts bean) throws Exception {
		BunkerPlattsResultBean BunkerPlattsResultBean = new BunkerPlattsResultBean();
		BunkerPlattsResultBean = BunkerPlattsService.getListAP(bean);
		BunkerPlattsResultBean.setDataListAP(BunkerPlattsResultBean.getDataListAP());
		BunkerPlattsResultBean.setSuccess(true);
		return BunkerPlattsResultBean;
	}

	@RequestMapping(value ="/listEurope", method = RequestMethod.POST)
	public @ResponseBody BunkerPlattsResultBean getListEurope(@RequestBody BunkerPlatts bean) throws Exception {
		BunkerPlattsResultBean BunkerPlattsResultBean = new BunkerPlattsResultBean();
		BunkerPlattsResultBean = BunkerPlattsService.getListEurope(bean);
		BunkerPlattsResultBean.setDataListEurope(BunkerPlattsResultBean.getDataListEurope());
		BunkerPlattsResultBean.setSuccess(true);
		return BunkerPlattsResultBean;
	}

	@RequestMapping(value ="/listAmerica", method = RequestMethod.POST)
	public @ResponseBody BunkerPlattsResultBean getListAmerica(@RequestBody BunkerPlatts bean) throws Exception {
		BunkerPlattsResultBean BunkerPlattsResultBean = new BunkerPlattsResultBean();
		BunkerPlattsResultBean = BunkerPlattsService.getListAmerica(bean);
		BunkerPlattsResultBean.setDataListAmerica(BunkerPlattsResultBean.getDataListAmerica());
		BunkerPlattsResultBean.setSuccess(true);
		return BunkerPlattsResultBean;
	}
	
	@RequestMapping("/add")
	public @ResponseBody BunkerPlatts addTender(@RequestBody List<BunkerPlatts> BunkerPlatts) throws Exception {
		boolean isAdded = false;
		BunkerPlatts  bean = new BunkerPlatts();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = BunkerPlattsService.addTender(BunkerPlatts, userId);
		return bean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody BunkerPlattsResultBean getTenderCalendar(@RequestParam("bunkerCode") String tenderCalendarId) throws Exception {
		BunkerPlattsResultBean BunkerPlattsResultBean = new BunkerPlattsResultBean();
		BunkerPlattsResultBean = BunkerPlattsService.getTenderCalendar(tenderCalendarId);
		BunkerPlattsResultBean.setSuccess(true);
		return BunkerPlattsResultBean;
	}
	
	@RequestMapping("/addSpecialCal")
	public @ResponseBody BunkerPlatts addSpecialCal(@RequestBody List<BunkerPlatts> BunkerPlatts) throws Exception {
		boolean isAdded = false;
		BunkerPlatts  bean = new BunkerPlatts();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = BunkerPlattsService.addSpecialCal(BunkerPlatts, userId);
		return bean;
	}
	
	@RequestMapping("/editSpecialCal")
	public @ResponseBody BunkerPlattsResultBean getSpecialCalValues(@RequestParam("portCode") String portCode) throws Exception {
		BunkerPlattsResultBean BunkerPlattsResultBean = new BunkerPlattsResultBean();
		BunkerPlattsResultBean = BunkerPlattsService.getSpecialCalValues(portCode);
		BunkerPlattsResultBean.setSuccess(true);
		return BunkerPlattsResultBean;
	}
	
	@RequestMapping("/update")
	public @ResponseBody BunkerPlatts updateTenderCalendar(@RequestBody BunkerPlatts BunkerPlatts) throws Exception {
		boolean isAdded = false;
		BunkerPlatts bean = new BunkerPlatts();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = BunkerPlattsService.updateTenderCalendar(BunkerPlatts, userId);
		return bean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteTenderCalendar(@RequestBody String tenderCalendarId) throws Exception {
		boolean isDeleted = false;
		isDeleted = BunkerPlattsService.deleteTenderCalendar(tenderCalendarId);
		return isDeleted;
	}

	@RequestMapping("/generateExcelReportNew")
	public @ResponseBody BunkerRequestResultBean generateExcelReportNew(@RequestBody BunkerPlatts objRequestBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		BunkerRequestResultBean objresultBean = new BunkerRequestResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			BunkerPlattsService.generateExcelReportNew(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("BunkerPlattsReport" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objresultBean;

	}

	@RequestMapping("/generateExcelReportRegional")
	public @ResponseBody BunkerRequestResultBean generateExcelReportRegional(@RequestBody BunkerPlatts objRequestBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		BunkerRequestResultBean objresultBean = new BunkerRequestResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			BunkerPlattsService.generateExcelReportRegional(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("BunkerPlattsReport" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objresultBean;

	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody BunkerPlattsResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("bunkerCode") String bunkerCode, HttpServletRequest request) throws CustomException {
		BunkerPlattsResultBean objBunkerPlattsResultBean= new BunkerPlattsResultBean();
		try {
			 
			String filepath = ConfigurationProps.exportFilesPath+"/"+bunkerCode;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			BunkerPlattsService.insertFiles(bunkerCode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBunkerPlattsResultBean;
	}
	
	@RequestMapping("/getBunkerPlattsQtyValues" )
	public @ResponseBody BunkerPlattsResultBean getBunkerPlattsQtyValues1(@RequestParam String daysandweeks ) {
		System.out.println("daysandweeks :"+daysandweeks);
		BunkerPlattsResultBean reportResultBean = new BunkerPlattsResultBean();
		reportResultBean.setChartBean(BunkerPlattsService.getBunkerPlattsQtyValues(daysandweeks));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
	
	@RequestMapping("/getBunkerPlattsGraphValues" )
	public @ResponseBody BunkerPlattsResultBean getBunkerPlattsGraphValues(@RequestBody BunkerPlatts objRequestBean) {
		BunkerPlattsResultBean reportResultBean = new BunkerPlattsResultBean();
		reportResultBean.setChartBean(BunkerPlattsService.getBunkerPlattsGraphValues(objRequestBean));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
	
	@RequestMapping("/getBunkerPlattsGraphValuesBunkerWise" )
	public @ResponseBody BunkerPlattsResultBean getBunkerPlattsGraphValuesBunkerWise(@RequestBody BunkerPlatts objRequestBean) {
		BunkerPlattsResultBean reportResultBean = new BunkerPlattsResultBean();
		reportResultBean.setChartBean(BunkerPlattsService.getBunkerPlattsGraphValuesBunkerWise(objRequestBean));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
	
	@RequestMapping("/getBunkerPlattsGraphValuesYearly" )
	public @ResponseBody BunkerPlattsResultBean getBunkerPlattsGraphValuesYearly(@RequestBody BunkerPlatts objRequestBean) {
		BunkerPlattsResultBean reportResultBean = new BunkerPlattsResultBean();
		reportResultBean.setChartBean(BunkerPlattsService.getBunkerPlattsGraphValuesYearly(objRequestBean));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
	
	@RequestMapping("/getBunkerPlattsGraphValuesYearlyPort" )
	public @ResponseBody BunkerPlattsResultBean getBunkerPlattsGraphValuesYearlyPort(@RequestBody BunkerPlatts objRequestBean) {
		BunkerPlattsResultBean reportResultBean = new BunkerPlattsResultBean();
		reportResultBean.setChartBean(BunkerPlattsService.getBunkerPlattsGraphValuesYearlyPort(objRequestBean));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
	
	//upload	
	@RequestMapping("/uploadfile")
	public @ResponseBody BunkerPlattsResultBean uploadFile(MultipartFile file) throws CustomException {
		BunkerPlattsResultBean objBunkerPlattsResultBean= new BunkerPlattsResultBean();
		String message = "";
		try {
			System.out.println("Bunker bulk file upload method");
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				System.out.println("file name=" + fileName);
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = BunkerPlattsService.uploadFile(file);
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
			objBunkerPlattsResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
		}
		return objBunkerPlattsResultBean;
	}		
	
	//bulkUploadXL
	@RequestMapping("/bulkuploadfile")
	public @ResponseBody BunkerPlattsResultBean bulkUploadFile(MultipartFile file) throws CustomException {
		BunkerPlattsResultBean objBunkerPlattsResultBean= new BunkerPlattsResultBean();
		String message = "";
		try {
			System.out.println("Bunker file upload method");
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				System.out.println("file name=" + fileName);
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = BunkerPlattsService.uploadFileNew(file);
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
			objBunkerPlattsResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
		}
		return objBunkerPlattsResultBean;
	}
	
	//bulkUploadCSV
	@RequestMapping("/bulkuploadCSVfile")
	public @ResponseBody BunkerPlattsResultBean bulkUploadCSVFile(MultipartFile file, HttpServletRequest request) throws CustomException {
		BunkerPlattsResultBean objBunkerPlattsResultBean= new BunkerPlattsResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("csv")) {
					message = BunkerPlattsService.bulkUploadCSVFile(file);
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
	
	@RequestMapping("/viewVlsfoMgo")
	public @ResponseBody BunkerPlattsResultBean getviewVlsfoMgoList(@RequestBody BunkerPlatts objBean)  throws SQLException {
		BunkerPlattsResultBean rbean = new BunkerPlattsResultBean();
		rbean = BunkerPlattsService.getviewVlsfoMgoList(objBean);
		return rbean;
	}
	
	@RequestMapping("/generateExcelReport")
	public @ResponseBody BunkerPlattsResultBean generateExcelReport(@RequestBody BunkerPlatts objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BunkerPlattsResultBean objresultBean = new BunkerPlattsResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			objRequestBean.setNumber(number);
			String filename = BunkerPlattsService.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName(filename);
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objresultBean;
	}
	
	// insert via pdf
	@RequestMapping("/uploadpdffile")
	public @ResponseBody BunkerPlattsResultBean uploadPdfFile(MultipartFile file) throws CustomException {
		BunkerPlattsResultBean rbean = new BunkerPlattsResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("pdf")) {
					rbean = (BunkerPlattsService.uploadPdfFile(file));
				} else {
					rbean.setSuccess(false);
					System.out.println("Not a valid file format");
				}
				// TransSummaryBean.setFilename(fileName);

			} else {
				rbean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	// insert via pdf
	@RequestMapping("/reuploadpdffile")
	public @ResponseBody BunkerPlattsResultBean reuploadpdffile(MultipartFile file) throws CustomException {
		BunkerPlattsResultBean rbean = new BunkerPlattsResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("pdf")) {
					rbean = (BunkerPlattsService.reuploadpdffile(file));
				} else {
					rbean.setSuccess(false);
					System.out.println("Not a valid file format");
				}
				// TransSummaryBean.setFilename(fileName);

			} else {
				rbean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping("/triggerBunkerDiffSchedule")
	public @ResponseBody void triggerPendingSchedule() throws CustomException {
		try {
			bunkerPlattsDifferenceNotification.runScheduleJob();
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}

	}
	
}
