package com.feedertech.operation.report.voyageReport;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/voyageReport")
public class VoyageReportController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyageReportController.class);

	@Autowired
	private VoyageReportService objVoyageReportService;

	@RequestMapping("/getLineChart")
	public @ResponseBody VoyageReportResultBean getLineChart() throws CustomException {
		VoyageReportResultBean objBean = new VoyageReportResultBean();

		try {
			VoyageReport report = new VoyageReport();
			objBean.setlVoyageReport(objVoyageReportService.getLineChart(report));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
}
