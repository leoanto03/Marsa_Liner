package com.feedertech.operation.report.monthendreport;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/monthendreport")
public class MonthEndReportController {

	@Autowired
	MonthEndReportService monthEndReportService;

	@Autowired
	ServletContext context;
	 
	@RequestMapping("/importFile")
	public @ResponseBody MonthEndReportResultBean uploadFile(MultipartFile file, String filename,String vesselCode, HttpServletRequest request) throws CustomException {
		MonthEndReportResultBean monthEndReportRB = new MonthEndReportResultBean();
		try {
			//monthEndReportService.mapXmlandExcelColumn(file, "monthendreport.xml",MonthEndReportDtl.class.getName());
			//List<ExcelReportHeaderBean> hdrList = XmlDomParserForExcel.getReportHeader(context, "monthendreport.xml");
			System.out.println(filename);
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					System.out.println(fileName);
					monthEndReportRB = monthEndReportService.uploadFile(file, ConfigurationProps.exportFilesPath+filename, vesselCode);
				} else {
					monthEndReportRB.setSuccess(false);
					monthEndReportRB.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				monthEndReportRB.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			monthEndReportRB.setSuccess(false);
			monthEndReportRB.setMessage("Unable to upload data" +e.getMessage());
		}
		return monthEndReportRB;
	}
	
	@RequestMapping("/importFileWithVessel")
	public @ResponseBody MonthEndReportResultBean uploadFileWithVessel(MultipartFile file, String filename,String vesselCode, HttpServletRequest request) throws CustomException {
		MonthEndReportResultBean monthEndReportRB = new MonthEndReportResultBean();
		try {
			//monthEndReportService.mapXmlandExcelColumn(file, "monthendreport.xml",MonthEndReportDtl.class.getName());
			//List<ExcelReportHeaderBean> hdrList = XmlDomParserForExcel.getReportHeader(context, "monthendreport.xml");
			System.out.println(filename);
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					System.out.println(fileName);
					monthEndReportRB = monthEndReportService.uploadFileWithVessel(file, ConfigurationProps.exportFilesPath+filename, vesselCode);
				} else {
					monthEndReportRB.setSuccess(false);
					monthEndReportRB.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				monthEndReportRB.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			monthEndReportRB.setSuccess(false);
			monthEndReportRB.setMessage("Unable to upload data" +e.getMessage());
		}
		return monthEndReportRB;
	}
	
	@RequestMapping("/vesselList")
	public @ResponseBody MonthEndReportResultBean getVesselList() throws CustomException {
		MonthEndReportResultBean monthEndReportResultBean = null;
		try {
			monthEndReportResultBean = monthEndReportService.getVesselList();
		} catch (Exception e) {
			throw new CustomException();
		}
		return monthEndReportResultBean;
	}
	
	
	@RequestMapping("/allvesselList")
	public @ResponseBody MonthEndReportResultBean getallVesselList() throws CustomException {
		MonthEndReportResultBean monthEndReportResultBean = null;
		try {
			monthEndReportResultBean = monthEndReportService.getallVesselList();
		} catch (Exception e) {
			throw new CustomException();
		}
		return monthEndReportResultBean;
	}
	
	@RequestMapping("/monthEndReportList")
	public @ResponseBody MonthEndReportResultBean getMonthEndReportList(@RequestBody String vesselCode) throws CustomException {
		MonthEndReportResultBean monthEndReportResultBean = null;
		try {
			monthEndReportResultBean = monthEndReportService.getMonthEndReportDtl(vesselCode);
		//	monthEndReportResultBean.setTemplateId(ReportConstants.MonthEndReportVessel.valueOf(vesselCode).getTemplateId());
		} catch (Exception e) {
			throw new CustomException();
		}
		return monthEndReportResultBean;
	}
	
	@RequestMapping("/allMonthEndReportList")
	public @ResponseBody MonthEndReportResultBean getAllMonthEndReportList() throws CustomException {
		MonthEndReportResultBean monthEndReportResultBean = null;
		try {
			monthEndReportResultBean = monthEndReportService.getAllMonthEndReportDtl();
		} catch (Exception e) {
			throw new CustomException();
		}
		return monthEndReportResultBean;
	}
	
	@RequestMapping("/firstChart")
	public @ResponseBody MonthEndReportResultBean vesselColChart(@RequestBody MonthEndReportResultBean resBean) throws CustomException {
		MonthEndReportResultBean monthEndReportResultBean = null;
		try {
			monthEndReportResultBean = monthEndReportService.vesselColChart(resBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return monthEndReportResultBean;
	}
	
	@RequestMapping("/SecondChart")
	public @ResponseBody MonthEndReportResultBean SecondChart(@RequestBody MonthEndReportResultBean resBean) throws CustomException {
		MonthEndReportResultBean monthEndReportResultBean = null;
		try {
			monthEndReportResultBean = monthEndReportService.SecondChart(resBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return monthEndReportResultBean;
	}
	
	
	
	@RequestMapping("/savemonthendreport")
	public @ResponseBody MonthEndReportResultBean savemonthendreport(@RequestBody MonthEndReportDtl resBean) throws CustomException {
		MonthEndReportResultBean monthEndReportDtl = null;
		List<MonthEndReportDtl> dtl = new ArrayList<MonthEndReportDtl>();
		dtl.add(resBean);
		try {
			monthEndReportDtl = monthEndReportService.savemonthendreport(dtl);
		} catch (Exception e) {
			throw new CustomException();
		}
		return monthEndReportDtl;
	}
	
	
	@RequestMapping("/updatemonthendreport")
	public @ResponseBody MonthEndReportResultBean updatemonthendreport(@RequestBody MonthEndReportDtl resBean) throws CustomException {
		MonthEndReportResultBean monthEndReportDtl = null;
		List<MonthEndReportDtl> dtl = new ArrayList<MonthEndReportDtl>();
		dtl.add(resBean);
		try {
			monthEndReportDtl = monthEndReportService.updatemonthendreport(dtl);
		} catch (Exception e) {
			throw new CustomException();
		}
		return monthEndReportDtl;
	}
	
	@RequestMapping("/filterList")
	public @ResponseBody MonthEndReportResultBean filterList (){
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		try{
			resultBean = monthEndReportService.filterList();
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping("/getMonthList")
	public @ResponseBody MonthEndReportResultBean monthList (@RequestBody  MonthEndReportResultBean resBean){
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		try{
			resultBean = monthEndReportService.getMonthList(resBean.getYear());
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody MonthEndReportResultBean deleteMonthEndReportDtl (@RequestBody Integer monthEndReportDtlId){
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		try{
			boolean isSuccess = monthEndReportService.deleteMonthEndReportDtl(monthEndReportDtlId);
			resultBean.setSuccess(isSuccess);
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping("/getmonthEndReportDtlsEdit")
	public @ResponseBody MonthEndReportResultBean getmonthEndReportDtlsEdit (@RequestParam("monthEndReportDtlId") Integer monthEndReportDtlId){
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		try{
			resultBean = monthEndReportService.getmonthEndReportDtlsEdit(monthEndReportDtlId);
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
}
