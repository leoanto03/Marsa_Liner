package com.feedertech.salesmktg.pricing.oneOffDirectRateReport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;

@Controller
@RequestMapping(value = "app/oneOffRateReport")
public class OneOffRateReportController {
	
	@Autowired
	OneOffRateReportService oneOffRateReportServ;
	
	@RequestMapping("/generateExcel")
	public @ResponseBody OneOffRateReportResultBean excelExport(@RequestBody OneOffRateReportBean oneOffBean) {
		OneOffRateReportResultBean bean =new OneOffRateReportResultBean();
		
		try {
			oneOffRateReportServ.excelExport(ConfigurationProps.exportFilesPath,oneOffBean);
			bean.setSuccess(true);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

}
