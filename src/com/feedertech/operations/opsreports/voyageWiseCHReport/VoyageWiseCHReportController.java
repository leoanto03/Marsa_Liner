package com.feedertech.operations.opsreports.voyageWiseCHReport;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.operation.report.voyageCosting.VoyageCostingResultBean;

@Controller
@RequestMapping(value = "voyageWiseCH")
public class VoyageWiseCHReportController {

	@Autowired
	VoyageWiseCHReportService voyCHReport;

	@RequestMapping(value = "/excelexport")
	public @ResponseBody VoyageWiseCHReportResultBean excelexport(@RequestParam("fromDate") String fromDate,
			@RequestParam("toDate") String toDate, @RequestParam("service") String service, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		VoyageWiseCHReportResultBean objVoyageCostingResultBean = new VoyageWiseCHReportResultBean();
		boolean checkstatus = false;
		
		try {

			checkstatus = voyCHReport.excelexport(ConfigurationProps.exportFilesPath, fromDate,
					toDate, service);
		
			objVoyageCostingResultBean.setSuccess(checkstatus);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objVoyageCostingResultBean;
	}

}
