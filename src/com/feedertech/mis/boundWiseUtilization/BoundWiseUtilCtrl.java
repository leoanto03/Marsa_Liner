package com.feedertech.mis.boundWiseUtilization;

import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;

@Controller
@RequestMapping(value = "app/bwiseUtil")
public class BoundWiseUtilCtrl {

	@Autowired
	BoundWiseUtilService bWiseService;

	@RequestMapping("/generateExcelReport")
	public @ResponseBody BoundWiseUtilResultBean generateExcelReport(@RequestBody BoundWiseUtilBean Bean, HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		BoundWiseUtilResultBean objresultBean = new BoundWiseUtilResultBean();
		//System.out.println(java.time.LocalTime.now());    
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			Bean.setNumber(number);
			bWiseService.generateExcelReport(Bean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("BoundWise_Utilization_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		//	System.out.println(java.time.LocalTime.now());    
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objresultBean;
	}

}
