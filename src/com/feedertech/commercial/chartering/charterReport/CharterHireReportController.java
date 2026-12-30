package com.feedertech.commercial.chartering.charterReport;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.salesmktg.reportBuilder.ReportBuilderService;

@Controller
@RequestMapping(value = "commerical/chartering/reportBuilder")
public class CharterHireReportController {

	@Autowired
	private CharterHireReportService objCharterHireReportService;
	@Autowired
	private ReportBuilderService objReportBuilderService;

	@Autowired
	ServletContext context;

	@RequestMapping("/getVesselData")
	public @ResponseBody CharterHireReportResultBean getVesselData(@RequestParam("formCode") String formCode) throws CustomException {
		CharterHireReportResultBean objBean = new CharterHireReportResultBean();
		try {
			objBean.setHeaderList(XmlDomParser.getReportHeader(context, "charterHireReportBuilder.xml"));
			objBean.setListActiveVessel(objCharterHireReportService.getVesselData(formCode));
			objBean.setListAllVessel(objCharterHireReportService.getAllVesselData(formCode));
			objBean.setListCharter(objCharterHireReportService.getCharterData(formCode));
			objBean.setGroupHeaderList(XmlDomParser.getReportHeader(context, "charterHireReportBuilderGroup.xml"));
			objBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/viewReport")
	public @ResponseBody CharterHireReportResultBean viewReport(@RequestBody CharterHireReportBean reportBuilderBean) throws CustomException {
		CharterHireReportResultBean objBean = new CharterHireReportResultBean();
		try {
			objBean.setlReportBuilderBean(objCharterHireReportService.viewReport(reportBuilderBean));
			System.out.println("Report List Size::" + objBean.getlReportBuilderBean().size());
			objBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}

		return objBean;
	}
	
	@RequestMapping("/activeVessels")
	public @ResponseBody CharterHireReportResultBean activeVessels(@RequestParam String type) throws CustomException, InterruptedException {
		CharterHireReportResultBean resBean = new CharterHireReportResultBean();
		try{
			resBean.setlReportBuilderBean(objCharterHireReportService.activeVessels(type));
			resBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return resBean;
	
	}
	
	@RequestMapping("/redeliveredVessels")
	public @ResponseBody CharterHireReportResultBean redeliveredVessels(@RequestParam String type) throws CustomException, InterruptedException {
		CharterHireReportResultBean resBean = new CharterHireReportResultBean();
		try{
			resBean.setlReportBuilderBean(objCharterHireReportService.redeliveredVessels(type));
			resBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return resBean;
	
	}
}
