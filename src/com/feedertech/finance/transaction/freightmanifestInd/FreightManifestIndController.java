package com.feedertech.finance.transaction.freightmanifestInd;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.reports.freightReport.FreightReportBean;
import com.feedertech.salesmktg.reports.freightReport.FreightReportResultBean;

@Controller
@RequestMapping(value = "app/freightManifestInd")
public class FreightManifestIndController {

	@Autowired
	FreightManifestIndService FMIService;
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody FreightReportIndResultBean viewExcelReport(@RequestBody FreightReportIndBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		FreightReportIndResultBean rBean = new FreightReportIndResultBean();
		try {
			rBean = FMIService.viewExcelReport(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	
}
