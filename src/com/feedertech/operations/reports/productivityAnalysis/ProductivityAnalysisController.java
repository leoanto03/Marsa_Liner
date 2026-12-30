package com.feedertech.operations.reports.productivityAnalysis;

import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/productivityAnalysis")
public class ProductivityAnalysisController {

	@Autowired
	private ProductivityAnalysisService prodAnalysisService;

	@RequestMapping("/generateExcelReport")
	public @ResponseBody ProductivityAnalysisResultBean generateExcelReport(@RequestBody ProductivityAnalysisBean Bean, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		ProductivityAnalysisResultBean objresultBean = new ProductivityAnalysisResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			Bean.setNumber(number);
			prodAnalysisService.generateExcelReport(Bean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("Productivity_Analysis_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objresultBean;
	}

	@RequestMapping("/weekYear")
	public @ResponseBody ProductivityAnalysisResultBean getWeekYearList() throws CustomException {
		ProductivityAnalysisResultBean objresultBean = new ProductivityAnalysisResultBean();
		try {

			objresultBean = prodAnalysisService.getWeekYearList();
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objresultBean;
	}

}
