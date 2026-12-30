package com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

import jxl.write.WritableWorkbook;
@Controller
@RequestMapping(value = "app/bunkerSurveyor")
public class BunkerSurveyorController {
	@Autowired
	private BunkerSurveyorService BunkerSurveyorService;

	@RequestMapping("/list")
	public @ResponseBody BunkerSurveyorResultBean getTenderList() throws Exception {
		BunkerSurveyorResultBean BunkerSurveyorResultBean = new BunkerSurveyorResultBean();
		BunkerSurveyorResultBean.setDataList(BunkerSurveyorService.getTenderList());
		BunkerSurveyorResultBean.setSuccess(true);
		return BunkerSurveyorResultBean;
	}

	@RequestMapping("/listfromBunkerRate")
	public @ResponseBody BunkerSurveyorResultBean getlistfromBunkerRate() throws Exception {
		BunkerSurveyorResultBean BunkerSurveyorResultBean = new BunkerSurveyorResultBean();
		BunkerSurveyorResultBean.setDataList(BunkerSurveyorService.getlistfromBunkerRate());
		BunkerSurveyorResultBean.setSuccess(true);
		return BunkerSurveyorResultBean;
	}
	
	@RequestMapping(value = "/saveremarks", method = RequestMethod.POST)
	public @ResponseBody BunkerSurveyorResultBean saveRemarks(@RequestBody BunkerSurveyorResultBean objChequeDepositCollectionBean, HttpServletRequest request, HttpServletResponse response)
	{
		BunkerSurveyorResultBean objresultBean = new BunkerSurveyorResultBean();
		boolean isSuccess  = false;
		try
		{
			isSuccess = BunkerSurveyorService.saveremarks(objChequeDepositCollectionBean,request,response);
			objresultBean.setSuccess(isSuccess);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return objresultBean;
	}
	//@RequestMapping("/updatesurveylist , method = RequestMethod.POST")
	@RequestMapping(value = "/updatesurveylist", method = RequestMethod.POST)

	public @ResponseBody List<BunkerSurveyorBean> getList(@RequestBody BunkerSurveyorBean list) throws CustomException {
		List<BunkerSurveyorBean> bean = new ArrayList<>();

		try {
			bean = BunkerSurveyorService.getTenderList1(list);

		} catch (Exception e) {
			
			throw new CustomException();
		}

		return bean;
	}
	@RequestMapping("/add")
	public @ResponseBody BunkerSurveyorBean addTender(@RequestBody BunkerSurveyorBean BunkerSurveyorBean) throws Exception {
		boolean isAdded = false;
		BunkerSurveyorBean  bean = new BunkerSurveyorBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = BunkerSurveyorService.addTender(BunkerSurveyorBean, userId);
		return bean;
	}

	
	@RequestMapping("/edit")
	public @ResponseBody BunkerSurveyorResultBean getTenderCalendar(@RequestParam("bunkerCode")
	String tenderCalendarId) throws Exception {
		BunkerSurveyorResultBean BunkerSurveyorResultBean = new BunkerSurveyorResultBean();
		BunkerSurveyorResultBean = BunkerSurveyorService.getTenderCalendar(tenderCalendarId);
		BunkerSurveyorResultBean.setSuccess(true);
		return BunkerSurveyorResultBean;
	}
	
	@RequestMapping("/editRateReq")
	public @ResponseBody BunkerSurveyorResultBean geteditRateReq(@RequestParam("bunkerCode")
	String tenderCalendarId) throws Exception {
		BunkerSurveyorResultBean BunkerSurveyorResultBean = new BunkerSurveyorResultBean();
		BunkerSurveyorResultBean = BunkerSurveyorService.geteditRateReq(tenderCalendarId);
		BunkerSurveyorResultBean.setSuccess(true);
		return BunkerSurveyorResultBean;
	}
	

	@RequestMapping("/fetchDetails")
	public @ResponseBody BunkerSurveyorResultBean getTender(@RequestParam("bunkerconfNumber") String tenderCalendarId) throws Exception {
		BunkerSurveyorResultBean BunkerSurveyorResultBean = new BunkerSurveyorResultBean();
		BunkerSurveyorResultBean = BunkerSurveyorService.getTender(tenderCalendarId);
		BunkerSurveyorResultBean.setSuccess(true);
		return BunkerSurveyorResultBean;
	}

	@RequestMapping("/getPODetails")
	public @ResponseBody BunkerSurveyorResultBean getPODetails(@RequestParam("bunkerconfNumber") String tenderCalendarId, @RequestParam("surveyCode") String surveyCode) throws Exception {
		BunkerSurveyorResultBean BunkerSurveyorResultBean = new BunkerSurveyorResultBean();
		BunkerSurveyorResultBean = BunkerSurveyorService.getPODetails(tenderCalendarId, surveyCode);
		BunkerSurveyorResultBean.setSuccess(true);
		return BunkerSurveyorResultBean;
	}
	
	@RequestMapping("/update")
	public @ResponseBody BunkerSurveyorBean updateTenderCalendar(@RequestBody BunkerSurveyorBean BunkerSurveyorBean) throws Exception {
		boolean isAdded = false;
		BunkerSurveyorBean bean = new BunkerSurveyorBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = BunkerSurveyorService.updateTenderCalendar(BunkerSurveyorBean, userId);
		return bean;
	}
	
	@RequestMapping("/updateFromRateReq")
	public @ResponseBody BunkerSurveyorBean updateFromRateReq(@RequestBody BunkerSurveyorBean BunkerSurveyorBean) throws Exception {
		boolean isAdded = false;
		BunkerSurveyorBean bean = new BunkerSurveyorBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = BunkerSurveyorService.updateFromRateReq(BunkerSurveyorBean, userId);
		return bean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody BunkerSurveyorBean deleteTenderCalendar(@RequestBody String tenderCalendarId) throws Exception {
		BunkerSurveyorBean bean = new BunkerSurveyorBean();
		bean = BunkerSurveyorService.deleteTenderCalendar(tenderCalendarId);
		return bean;
	}
	
	@RequestMapping("/deleteRateReq")
	public @ResponseBody BunkerSurveyorBean deleteRateReq(@RequestBody String bunkerConfID) throws Exception {
		BunkerSurveyorBean bean = new BunkerSurveyorBean();
		bean = BunkerSurveyorService.deleteRateReq(bunkerConfID);
		return bean;
	}
	
	@RequestMapping("/getsurveyor")
	public @ResponseBody BunkerSurveyorResultBean getSurveyor(@RequestParam("port") String port) throws CustomException {
	//	@RequestParam("port") String port
		BunkerSurveyorResultBean commonUtilityResultBean = new BunkerSurveyorResultBean();

		try {
			commonUtilityResultBean.setlCommonUtilityBean(BunkerSurveyorService.getSurveyor(port));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
		e.printStackTrace();
		}

		return commonUtilityResultBean;
	}
	@RequestMapping("/getsurveyorfee")
	public @ResponseBody BunkerSurveyorResultBean getSurveyorFee(@RequestParam("surveyor") String surveyor ,@RequestParam("type") String type) throws CustomException {
	//	@RequestParam("port") String port
		BunkerSurveyorResultBean commonUtilityResultBean = new BunkerSurveyorResultBean();

		try {
			commonUtilityResultBean.setlCommonUtilityBean(BunkerSurveyorService.getSurveyorFee(surveyor, type));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
		e.printStackTrace();
		}

		return commonUtilityResultBean;
	}
	
	@RequestMapping("/getsurveyorlist")
	public @ResponseBody BunkerSurveyorResultBean getSurveyorList() throws CustomException {
	//	@RequestParam("port") String port
		BunkerSurveyorResultBean commonUtilityResultBean = new BunkerSurveyorResultBean();

		try {
			commonUtilityResultBean.setlCommonUtilityBean(BunkerSurveyorService.getSurveyorList());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
		e.printStackTrace();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/getbunkerno")
	public @ResponseBody BunkerSurveyorResultBean getSector(@RequestParam("voyage") String voyage) throws CustomException {
		BunkerSurveyorResultBean commonUtilityResultBean = new BunkerSurveyorResultBean();

		try {
			commonUtilityResultBean.setlCommonUtilityBean(BunkerSurveyorService.getSector(voyage));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
		e.printStackTrace();
		}

		return commonUtilityResultBean;
	}
	

	@RequestMapping("/saveuploadfile")
	public @ResponseBody QuotationResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("surveyorNo") String surveyorNo, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean= new QuotationResultBean();
		try {
			 
			String filepath = ConfigurationProps.quotationFilesPath+"/"+surveyorNo;
			String fileName = FileNameUtil.sanitize(file.getOriginalFilename()).replaceAll("[^A-Za-z0-9]","");
			fileName = fileName.replaceAll("\\s", "");
			if (FileNameUtil.sanitize(file.getOriginalFilename()).toLowerCase().contains(".pdf")) {
				fileName = fileName.replace("pdf", "");
				fileName = fileName + ".pdf";
			} else if (FileNameUtil.sanitize(file.getOriginalFilename()).toLowerCase().contains(".msg")) {
				fileName = fileName.replace("msg", "");
				fileName = fileName + ".msg";
			}
			String path = filepath+"/"+ fileName;

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			BunkerSurveyorService.insertFiles(surveyorNo, fileName,filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
 	@RequestMapping("/exportBunkerValues")
	public @ResponseBody BunkerSurveyorResultBean exportValues() {
		BunkerSurveyorResultBean bean = new BunkerSurveyorResultBean();
		String exportFilesPath=ConfigurationProps.exportFilesPath;
		try {
			bean.setDataList(BunkerSurveyorService.getTenderList());
			if (bean.getDataList().size() > 0) {
				String fName = "/BunkerSurveyorConfirmation.xls";
				String fileName = exportFilesPath + fName;
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("List", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Surveyor Code","Invoice No","Vessel","Voyage","Port","Date","Surveyor","Surveyor Type","Surveyor Fee","Surveyor Currency","Bunker Confirmation","PO Status");
					Context context = new Context();
					context.putVar("bunkerList", bean.getDataList());
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers,bean.getDataList(),"porefNo,inv,vessel,voyage,port,surveyorDate,surveyor,type,surveyFee,currencyCode,bunkerconfNumber,remarks", os);
					bean.setSuccess(true);
				} catch (Exception e) {
					bean.setSuccess(false);
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return bean;
	}

	@RequestMapping("/voyageList")
	public @ResponseBody List getVoyageList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = BunkerSurveyorService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}
	
	@RequestMapping("/sendMailToBunkerSurveyor")
	public @ResponseBody BunkerSurveyorResultBean sendMailToBunkerSurveyor(@RequestParam("bunkerConfRefNo") String bunkerConfRefNo,
			HttpServletRequest request) throws CustomException {
		BunkerSurveyorResultBean objBunkerRateResultBean = null;
		ServletContext context = request.getServletContext();
		try {
			objBunkerRateResultBean = new BunkerSurveyorResultBean();
			objBunkerRateResultBean = BunkerSurveyorService.sendMailToBunkerSupplier(bunkerConfRefNo, context);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objBunkerRateResultBean;
	}
	
}
